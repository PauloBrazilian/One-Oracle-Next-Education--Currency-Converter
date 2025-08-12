package ONE_CC.service;

import ONE_CC.model.Coin;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CoinService {

    private final RestTemplate restTemplate;

    @Value("${api.url}")
    private String apiUrl;

    public CoinService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public double convert(String from, String to, double amount) {
        String url = apiUrl + "/latest/" + from;
        Coin coin = restTemplate.getForObject(url, Coin.class);

        if (coin != null && coin.getConversion_rates() != null) {
            Double rate = coin.getConversion_rates().get(to);
            if (rate != null) {
                return amount * rate;
            }
        }
        throw new RuntimeException("Conversão não encontrada");
    }
}
