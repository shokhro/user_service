package school.faang.user_service.dto.event;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import school.faang.user_service.entity.event.EventType;

import java.time.LocalDateTime;

public record CreateEventDto(
        @NotBlank String title,
        @NotBlank String description,
        LocalDateTime startDate,
        LocalDateTime endDate,
        @NotNull EventType type
) {
}
