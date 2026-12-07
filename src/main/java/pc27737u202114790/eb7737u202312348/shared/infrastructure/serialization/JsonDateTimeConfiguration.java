package pc27737u202114790.eb7737u202312348.shared.infrastructure.serialization;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;
import tools.jackson.databind.module.SimpleModule;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

/**
 * Configures the JSON representation of local date-time values used by the API.
 *
 * @author BL4Z3K4D
 */
@Configuration
public class JsonDateTimeConfiguration {

    private static final DateTimeFormatter API_DATE_TIME_FORMATTER = DateTimeFormatter
            .ofPattern("uuuu-MM-dd HH:mm:ss", Locale.ROOT)
            .withResolverStyle(ResolverStyle.STRICT);

    /**
     * Applies the required API date-time string format without adding JSON concerns to domain types.
     *
     * @return the Jackson mapper customizer
     */
    @Bean
    public JsonMapperBuilderCustomizer localDateTimeJsonFormatCustomizer() {
        return builder -> builder.addModule(new SimpleModule("local-date-time-json-format")
                .addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(API_DATE_TIME_FORMATTER))
                .addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(API_DATE_TIME_FORMATTER)));
    }
}
