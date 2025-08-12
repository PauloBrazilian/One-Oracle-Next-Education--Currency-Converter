package ONE_CC.model;

import lombok.*;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Coin {
    private String base_code;
    private Map<String, Double> conversion_rates;
}

