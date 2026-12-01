package school.faang.user_service.dto.event;

import jakarta.validation.constraints.NotBlank;
import school.faang.user_service.entity.event.EventStatus;
import school.faang.user_service.entity.event.EventType;

import java.time.LocalDateTime;

public record UpdateEventDto(
        @NotBlank String title,
        @NotBlank String description,
        @NotBlank LocalDateTime startDate,
        @NotBlank LocalDateTime endDate,
        @NotBlank EventType type,
        @NotBlank EventStatus status
) {
}
