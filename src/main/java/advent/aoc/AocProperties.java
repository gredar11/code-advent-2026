package advent.aoc;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "aoc")
public record AocProperties(int year, String inputsDir, String session, String userAgent) {
}
