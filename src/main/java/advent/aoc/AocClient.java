package advent.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
public class AocClient {
    private static final Logger logger = LoggerFactory.getLogger(AocClient.class);
    private final RestClient aocClient;

    AocClient(AocProperties props, RestClient.Builder builder) {
        if (props.session().isBlank()) {
            throw new IllegalArgumentException("session not set");
        }
        logger.info("year is {}", props.year());
        this.aocClient = builder
                .defaultHeader("User-Agent", props.userAgent())
                .defaultCookie("session", props.session())
                .baseUrl("https://adventofcode.com/%d".formatted(props.year()))
                .build();
    }

    public String getInput(int day) {
        try {
            var res = this.aocClient.get()
                    .uri("/day/{day}/input", day)
                    .retrieve()
                    .toEntity(String.class);
            return res.getBody();
        } catch (RestClientResponseException ex) {
            var code = ex.getStatusCode();
            if (code == HttpStatus.BAD_REQUEST || code == HttpStatus.FORBIDDEN || code == HttpStatus.UNAUTHORIZED) {
                throw new IllegalStateException("check your session", ex);
            }
            if (code == HttpStatus.NOT_FOUND) {
                // AoC answers 404 for a day whose puzzle hasn't opened yet
                throw new IllegalStateException("day %d isn't unlocked yet".formatted(day), ex);
            }
            throw ex;
        }
    }
}
