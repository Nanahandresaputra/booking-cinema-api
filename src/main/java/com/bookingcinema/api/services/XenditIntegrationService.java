package com.bookingcinema.api.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bookingcinema.api.config.XenditProperties;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.RequestXenditCreateInvoiceDto;
import com.bookingcinema.api.dto.external.xendit.responseXenditGetTransaction.ResponseXenditGetTransactionDto;
import com.bookingcinema.api.utils.WebClientTools;

import reactor.core.publisher.Mono;

@Service
public class XenditIntegrationService {

    private final WebClientTools webClientTools;
    private final XenditProperties xenditProperties;

    public XenditIntegrationService(WebClientTools webClientTools, XenditProperties xenditProperties) {
        this.webClientTools = webClientTools;
        this.xenditProperties = xenditProperties;
    }

    public Map<String, String> headers = new HashMap<String, String>();

    public Mono<ResponseXenditGetTransactionDto> getTransaction(String transactionId) {
        String url = xenditProperties.baseUrl + "/" + xenditProperties.urlPrefixV2 + "/" + transactionId;

        headers.put("Authorization", xenditProperties.username);

        return webClientTools.getData(url, ResponseXenditGetTransactionDto.class, headers);
    }

    public Mono<String> createInvoice(RequestXenditCreateInvoiceDto request) {
        String url = xenditProperties.baseUrl + "/" + xenditProperties.urlPrefixV2;

        headers.put("Authorization", xenditProperties.username);

        return webClientTools.postData(url, request, String.class, headers);
    }

}
