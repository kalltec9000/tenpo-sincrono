package com.tenpo.sincrono.proxy;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class PercentageServiceClient {
    //mockeando la llamada a un servicio externos
    private final RestTemplate rest = new RestTemplate();
    @Cacheable(value = "percentage", key = "#num1 + '_' + #num2")
    public double fetchPercentage(double num1,double num2) {
        double min =Math.min(num1,num2);
        double max=Math.max(num1,num2);
        if ((min/max) < 0.95) {
            return 10.0; // valor fijo de ejemplo
        } else {
            throw new RestClientException("external service failed");
        }
    }
}
