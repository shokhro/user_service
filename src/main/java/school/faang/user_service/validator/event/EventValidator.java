package school.faang.user_service.validator.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import school.faang.user_service.config.context.UserContext;
import school.faang.user_service.entity.event.Event;
import school.faang.user_service.exception.ForbiddenException;

@Component
@RequiredArgsConstructor
public class EventValidator{
    private final UserContext userContext;

    public void validateUpdate(Event event) {
        if (userContext.getUserId() != event.getOwner().getId()) {
            throw new ForbiddenException("Only the author can modify the event");
        }
    }
}
