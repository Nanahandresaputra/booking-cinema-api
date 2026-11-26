package com.bookingcinema.api.services;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bookingcinema.api.constant.ConstantValue;
import com.bookingcinema.api.dto.external.xendit.requestWebhookPaymentLink.RequestWebhookPaymentLinkDto;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.RequestXenditCreateInvoiceDto;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditCustomerInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditFeesInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditItemInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditMetaDataInfo;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.XenditMetaTicketBreakdown;
import com.bookingcinema.api.dto.external.xendit.responseXenditCreateInvoice.ResponseXenditCreateInvoiceDto;
import com.bookingcinema.api.dto.request.RequestProcessOrderDto;
import com.bookingcinema.api.entity.BookedSeatEntity;
import com.bookingcinema.api.entity.MovieSchedulesEntity;
import com.bookingcinema.api.entity.OrderItemsEntity;
import com.bookingcinema.api.entity.OrdersEntity;
import com.bookingcinema.api.entity.PaymentMethodEntity;
import com.bookingcinema.api.entity.UserEntity;
import com.bookingcinema.api.exception.ResourceNotFoundException;
import com.bookingcinema.api.repository.BookedSeatRepository;
import com.bookingcinema.api.repository.FeePlatformRepository;
import com.bookingcinema.api.repository.MovieScheduleRepository;
import com.bookingcinema.api.repository.OrderItemRepository;
import com.bookingcinema.api.repository.OrdersRepository;
import com.bookingcinema.api.repository.PaymentMethodRepository;
import com.bookingcinema.api.repository.UserRepository;
import com.bookingcinema.api.types.ParserJwtUserType;
import com.bookingcinema.api.utils.GenerateTxt;
import com.bookingcinema.api.utils.JwtDecoderTools;

@Service
public class OrderService {
        private final BookedSeatServiceBulk bookedSeatServiceBulk;
        private final MovieScheduleRepository movieScheduleRepository;
        private final PaymentMethodRepository paymentMethodRepository;
        private final BookedSeatRepository bookedSeatRepository;
        private final XenditIntegrationService xenditIntegrationService;
        private final FeePlatformRepository feePlatformRepository;
        private final GenerateTxt generateTxt;
        private final JwtDecoderTools jwtDecoderTools;
        private final OrdersRepository ordersRepository;
        private final OrderItemRepository orderItemRepository;
        private final UserRepository userRepository;

        private static final Logger log = LoggerFactory.getLogger(OrderService.class);

        public OrderService(BookedSeatServiceBulk bookedSeatServiceBulk,
                        PaymentMethodRepository paymentMethodRepository,
                        MovieScheduleRepository movieScheduleRepository,
                        XenditIntegrationService xenditIntegrationService,
                        GenerateTxt generateTxt, BookedSeatRepository bookedSeatRepository,
                        OrdersRepository ordersRepository,
                        JwtDecoderTools jwtDecoderTools,
                        UserRepository userRepository,
                        OrderItemRepository orderItemRepository,
                        FeePlatformRepository feePlatformRepository) {
                this.bookedSeatServiceBulk = bookedSeatServiceBulk;
                this.movieScheduleRepository = movieScheduleRepository;
                this.paymentMethodRepository = paymentMethodRepository;
                this.xenditIntegrationService = xenditIntegrationService;
                this.generateTxt = generateTxt;
                this.bookedSeatRepository = bookedSeatRepository;
                this.feePlatformRepository = feePlatformRepository;
                this.jwtDecoderTools = jwtDecoderTools;
                this.ordersRepository = ordersRepository;
                this.orderItemRepository = orderItemRepository;
                this.userRepository = userRepository;
        }

        @Transactional
        public ResponseXenditCreateInvoiceDto processOrder(String movieScheduleId, RequestProcessOrderDto request) {

                // get payment method datas
                @SuppressWarnings("null")
                List<String> paymentMethodDatas = paymentMethodRepository.findAllByIsActive(true).stream()
                                .map(PaymentMethodEntity::getCode).toList();

                List<BookedSeatEntity> bookedSeatData = bookedSeatRepository
                                .findSelectedSeatForBulkUpdate(movieScheduleId, request.getBookedSeatId());

                List<XenditItemInfo> xenditItems = bookedSeatData.stream().map(item -> XenditItemInfo.builder()
                                .name(item.getSeatLayout().getNumberSeat())
                                .quantity(1)
                                .price(item.getMovieSchedule().getPrice())
                                .build()).toList();

                List<XenditFeesInfo> orderFees = feePlatformRepository.findAllByIsActive(true).stream()
                                .map(feeData -> XenditFeesInfo.builder()
                                                .type(feeData.getName())
                                                .value(feeData.getFee())
                                                .build())
                                .toList();

                ParserJwtUserType parserJwtUser = jwtDecoderTools.decodeJwtUser();

                XenditCustomerInfo customerInfo = XenditCustomerInfo.builder()
                                .givenNames(parserJwtUser.getName())
                                .email(parserJwtUser.getEmail())
                                .build();

                Integer totalPrice = xenditItems.stream().mapToInt(item -> item.getPrice()).sum();
                Integer totalFee = orderFees.stream().mapToInt(item -> item.getValue()).sum();
                Integer xenditSetAmount = totalFee + totalPrice;
                XenditMetaDataInfo metaDataInfo = XenditMetaDataInfo.builder()
                                .movieScheduleId(movieScheduleId)
                                .cinema(bookedSeatData.get(0).getMovieSchedule().getStudio().getCinema().getName())
                                .studio(bookedSeatData.get(0).getMovieSchedule().getStudio().getType())
                                .movie(bookedSeatData.get(0).getMovieSchedule().getMovie().getName())
                                .schedule(bookedSeatData.get(0).getMovieSchedule().getDateSchedule() + " "
                                                + bookedSeatData.get(0).getMovieSchedule().getTimeSchedule())
                                .ticketBreakdown(bookedSeatData.stream()
                                                .map(bookedSeat -> XenditMetaTicketBreakdown.builder()
                                                                .bookedSeatId(bookedSeat.getId())
                                                                .numberSeat(bookedSeat.getSeatLayout().getNumberSeat())
                                                                .build())
                                                .toList())
                                .build();

                // Request to Xendit api
                RequestXenditCreateInvoiceDto requestXenditCreateInvoiceDto = new RequestXenditCreateInvoiceDto();
                requestXenditCreateInvoiceDto.setExternalId(generateTxt.bookingCode());
                requestXenditCreateInvoiceDto.setAmount(xenditSetAmount);
                requestXenditCreateInvoiceDto.setCustomer(customerInfo);
                requestXenditCreateInvoiceDto.setCurrency("IDR");
                requestXenditCreateInvoiceDto.setFees(orderFees);
                requestXenditCreateInvoiceDto.setPaymentMethods(paymentMethodDatas);
                requestXenditCreateInvoiceDto.setItems(xenditItems);
                requestXenditCreateInvoiceDto.setMetaData(metaDataInfo);

                ResponseXenditCreateInvoiceDto respXenditCreateInvoice = new ResponseXenditCreateInvoiceDto();

                ResponseEntity<ResponseXenditCreateInvoiceDto> resp = xenditIntegrationService
                                .createInvoice(requestXenditCreateInvoiceDto).block();

                if (resp == null || !resp.getStatusCode().is2xxSuccessful()) {
                        throw new RuntimeException("Failed to create Xendit invoice");
                }

                MovieSchedulesEntity movieScheduleData = movieScheduleRepository
                                .findById(movieScheduleId)
                                .orElseThrow(ResourceNotFoundException::new);

                bookedSeatServiceBulk.updateBulkStatusBookedSeat(
                                movieScheduleData,
                                ConstantValue.BOOKED_SEAT_STATUS.ONSELECT.getValue(),
                                Optional.ofNullable(request.getBookedSeatId()));

                ResponseXenditCreateInvoiceDto respData = resp.getBody();

                log.info("resp data ---------> {}", respData);

                respXenditCreateInvoice.setId(respData.getId());
                respXenditCreateInvoice.setExternalId(respData.getExternalId());
                respXenditCreateInvoice.setAmount(respData.getAmount());
                respXenditCreateInvoice.setStatus(respData.getStatus());
                respXenditCreateInvoice.setMerchantName(respData.getMerchantName());
                respXenditCreateInvoice.setMerchantProfilePictureUrl(respData.getMerchantProfilePictureUrl());
                respXenditCreateInvoice.setDescription(respData.getDescription());
                respXenditCreateInvoice.setExpiryDate(respData.getExpiryDate());
                respXenditCreateInvoice.setInvoiceUrl(respData.getInvoiceUrl());
                respXenditCreateInvoice.setCreated(respData.getCreated());
                respXenditCreateInvoice.setUpdated(respData.getUpdated());
                respXenditCreateInvoice.setCurrency(respData.getCurrency());
                respXenditCreateInvoice.setItems(respData.getItems());
                respXenditCreateInvoice.setFees(respData.getFees());
                respXenditCreateInvoice.setCustomer(respData.getCustomer());
                respXenditCreateInvoice.setMetaData(respData.getMetaData());

                return respXenditCreateInvoice;
        }

        @Transactional
        public void xenditWebHookPayout(RequestWebhookPaymentLinkDto request) {

                if (request.getStatus().equals("PAID") || request.getStatus().equals("SETTLED")) {
                        xenditIntegrationService.getInvoice(request.getId()).subscribe(resp -> {

                                if (resp.getStatusCode().value() == HttpStatus.OK.value()) {
                                        ResponseXenditCreateInvoiceDto respData = resp.getBody();

                                        UserEntity userData = userRepository
                                                        .findByEmail(respData.getCustomer().getEmail())
                                                        .orElseThrow(ResourceNotFoundException::new);

                                        MovieSchedulesEntity movieScheduleData = movieScheduleRepository
                                                        .findById(respData.getMetaData().getMovieScheduleId())
                                                        .orElseThrow(ResourceNotFoundException::new);

                                        PaymentMethodEntity paymentMethodData = paymentMethodRepository
                                                        .findByCode(respData.getPaymentChannel())
                                                        .orElseThrow(ResourceNotFoundException::new);

                                        @SuppressWarnings("null")
                                        List<String> bookedSeatSuccess = respData.getMetaData().getTicketBreakdown()
                                                        .stream()
                                                        .map(XenditMetaTicketBreakdown::getBookedSeatId)
                                                        .toList();

                                        OrdersEntity ordersEntity = new OrdersEntity();
                                        ordersEntity.setCode(respData.getExternalId());
                                        ordersEntity.setGrandTotal(respData.getAmount());
                                        ordersEntity.setPaymentMethod(paymentMethodData);
                                        ordersEntity.setMovieSchedule(movieScheduleData);
                                        ordersEntity.setUser(userData);
                                        ordersEntity.setStatus(ConstantValue.ORDER_STATUS.SUCCESS.getValue());

                                        List<OrderItemsEntity> orderItemsEntities = bookedSeatSuccess.stream()
                                                        .map(bookedSeat -> {
                                                                BookedSeatEntity bookedSeatEntity = bookedSeatRepository
                                                                                .findById(bookedSeat)
                                                                                .orElseThrow(ResourceNotFoundException::new);
                                                                OrderItemsEntity orderItemsEntity = new OrderItemsEntity();
                                                                orderItemsEntity.setOrder(ordersEntity);
                                                                orderItemsEntity.setBookedSeat(bookedSeatEntity);

                                                                return orderItemsEntity;
                                                        }).toList();

                                        ordersRepository.save(ordersEntity);

                                        orderItemRepository.saveAll(orderItemsEntities);

                                        bookedSeatServiceBulk.updateBulkStatusBookedSeat(movieScheduleData,
                                                        ConstantValue.BOOKED_SEAT_STATUS.BOOKED.getValue(),
                                                        Optional.ofNullable(bookedSeatSuccess));
                                }

                        });
                }
        }

}
