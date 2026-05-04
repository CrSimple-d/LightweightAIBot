package net.crsimple.tai.service.ai;

public record AIStringOutput(String content) implements AIOutput {

    @Override
    public String type() {
        return "message";
    }
}
