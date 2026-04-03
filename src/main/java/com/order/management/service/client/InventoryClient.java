package com.order.management.service.client;

import com.order.management.service.client.model.InventoryResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate;

    private static final String IMS_BASE_URL = "http://localhost:8081";

    public InventoryClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // 🔥 CM will detect this API call
    public InventoryResponse getInventory(String itemId) {

        String url = IMS_BASE_URL + "/inventory/" + itemId;

        return restTemplate.getForObject(url, InventoryResponse.class);
    }
}
