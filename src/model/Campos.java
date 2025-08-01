package model;

import java.util.Map;

public record Campos(String result, String base_code, Map<String,Double>conversion_rates) {
}
