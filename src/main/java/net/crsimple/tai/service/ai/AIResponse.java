package net.crsimple.tai.service.ai;

import java.util.List;

public record AIResponse(String model_instance_id, List<AIStringOutput> output, String response_id) {
}
