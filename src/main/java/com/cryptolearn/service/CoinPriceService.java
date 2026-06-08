package com.cryptolearn.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class CoinPriceService {
    public Double getPrice(String symbol) {

    Map<String, Double> prices =
            getAllPrices();

    return prices.getOrDefault(
            symbol.toUpperCase(),
            0.0
    );
}

    public Map<String, Double> getAllPrices() {

        try {

            String url =
                    "https://api.coingecko.com/api/v3/simple/price"
                    + "?ids=bitcoin,ethereum,tether,"
                    + "binancecoin,ripple,usd-coin,"
                    + "solana,tron,dogecoin,cardano"
                    + "&vs_currencies=inr";

            HttpHeaders headers =
                    new HttpHeaders();

            headers.set(
                    "User-Agent",
                    "Mozilla/5.0"
            );

            HttpEntity<String> entity =
                    new HttpEntity<>(headers);

            RestTemplate restTemplate =
                    new RestTemplate();

            ResponseEntity<Map> responseEntity =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            entity,
                            Map.class
                    );

            Map response =
                    responseEntity.getBody();

            Map<String, Double> prices =
                    new HashMap<>();

            prices.put(
                    "BTC",
                extractPrice(response, "bitcoin")
            );

            prices.put(
                    "ETH",
                extractPrice(response, "ethereum")
            );

            prices.put(
                    "USDT",
                extractPrice(response, "tether")
            );

            prices.put(
                    "BNB",
                extractPrice(response, "binancecoin")
            );

            prices.put(
                    "XRP",
                extractPrice(response, "ripple")
            );

            prices.put(
                    "USDC",
                extractPrice(response, "usd-coin")
            );

            prices.put(
                    "SOL",
                extractPrice(response, "solana")
            );

            prices.put(
                    "TRX",
                extractPrice(response, "tron")
            );

            prices.put(
                    "DOGE",
                extractPrice(response, "dogecoin")
            );

            prices.put(
                    "ADA",
                extractPrice(response, "cardano")
            );

            return prices;

        } catch (Exception e) {

            e.printStackTrace();

            return new HashMap<>();
        }
    }

    private Double extractPrice(
            Map response,
            String coinId
    ) {

        if (response == null ||
                response.get(coinId) == null) {

            return 0.0;
        }

        Map coinData =
                (Map) response.get(coinId);

        return ((Number)
                coinData.get("inr"))
                .doubleValue();
    }
}