package school.faang.user_service.dto.event;

import jakarta.validation.constraints.Positive;
import school.faang.user_service.entity.event.EventType;

public record EventFilterDto(
        String titleContains,
        String descriptionContains,
        @Positive Long ownerId,
        @Positive Long participantId,
        EventType type
) {
}
