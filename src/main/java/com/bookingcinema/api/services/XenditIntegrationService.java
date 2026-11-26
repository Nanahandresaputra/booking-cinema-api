package com.bookingcinema.api.services;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookingcinema.api.config.XenditProperties;
import com.bookingcinema.api.dto.external.xendit.requestXenditCreateInvoice.RequestXenditCreateInvoiceDto;
import com.bookingcinema.api.dto.external.xendit.responseXenditCreateInvoice.ResponseXenditCreateInvoiceDto;
import com.bookingcinema.api.utils.WebClientTools;

import reactor.core.publisher.Mono;

@Service
public class XenditIntegrationService {

    private final WebClientTools webClientTools;
    private final XenditProperties xenditProperties;
    private static final Logger log = LoggerFactory.getLogger(XenditIntegrationService.class);

    public XenditIntegrationService(WebClientTools webClientTools, XenditProperties xenditProperties) {
        this.webClientTools = webClientTools;
        this.xenditProperties = xenditProperties;
    }

    public Map<String, String> headers = new HashMap<String, String>();

    public Mono<ResponseEntity<ResponseXenditCreateInvoiceDto>> getInvoice(String invoiceId) {
        String url = xenditProperties.baseUrl + "/" + xenditProperties.urlPrefixV2 + "/"
                + xenditProperties.invoiceEndpoint + "/" + invoiceId;

        headers.put("Authorization", "Basic " + Base64.getEncoder().encodeToString(xenditProperties.username.getBytes(StandardCharsets.UTF_8)));

        return webClientTools.getData(url, ResponseXenditCreateInvoiceDto.class, headers);
    }

    public Mono<ResponseEntity<ResponseXenditCreateInvoiceDto>> createInvoice(RequestXenditCreateInvoiceDto request) {
        String url = xenditProperties.baseUrl + "/" + xenditProperties.urlPrefixV2 + "/"
                + xenditProperties.invoiceEndpoint;

        headers.put("Authorization", "Basic " + Base64.getEncoder().encodeToString(xenditProperties.username.getBytes(StandardCharsets.UTF_8)));

        return webClientTools.postData(url, request, ResponseXenditCreateInvoiceDto.class, headers);
                // .onErrorResume(null);
    }

}
