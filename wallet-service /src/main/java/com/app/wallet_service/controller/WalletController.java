package com.app.wallet_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    private Map<String, Integer> wallets = new HashMap<>();

    // Credit Wallet
    @PostMapping("/credit")
    public String credit(@RequestBody Map<String, String> body) {

        String bookingId = body.get("booking_id");

        wallets.put(
                bookingId,
                wallets.getOrDefault(bookingId, 0) + 100
        );

        return "Wallet credited for booking " + bookingId;
    }

    // Check Balance
    @GetMapping("/{id}")
    public Integer getBalance(@PathVariable String id) {
        return wallets.getOrDefault(id, 0);
    }
}
