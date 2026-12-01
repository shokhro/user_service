package school.faang.user_service.service.event;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import school.faang.user_service.config.context.UserContext;
import school.faang.user_service.dto.event.CreateEventDto;
import school.faang.user_service.dto.event.EventDto;
import school.faang.user_service.dto.event.EventFilterDto;
import school.faang.user_service.dto.event.UpdateEventDto;
import school.faang.user_service.entity.User;
import school.faang.user_service.entity.event.Event;
import school.faang.user_service.exception.ForbiddenException;
import school.faang.user_service.mapper.EventMapper;
import school.faang.user_service.repository.UserRepository;
import school.faang.user_service.repository.event.EventRepository;
import school.faang.user_service.validator.event.EventValidator;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final EventValidator eventValidator;
    private final EventMapper eventMapper;
    private final UserContext userContext;

    @Override
    public EventDto create(CreateEventDto eventDto) {
        Event event = eventMapper.toEvent(eventDto);
        Event savedEvent = eventRepository.save(event);
        savedEvent.setOwner(findOwner());
        log.info("Called create event, owner id={}", userContext.getUserId());
        return eventMapper.toEventDto(savedEvent);
    }

    @Override
    public EventDto update(long eventId, UpdateEventDto eventDto) {
        Event oldEvent = findEvent(eventId);
        eventValidator.validateUpdate(oldEvent);
        eventMapper.update(eventDto, oldEvent);
        Event savedEvent = eventRepository.save(oldEvent);
        log.info("Called update event, event id={}", eventId);
        return eventMapper.toEventDto(savedEvent);
    }

    @Override
    public List<EventDto> getByFilter(EventFilterDto filterDto) {
        
        return List.of();
    }

    private User findOwner() {
        long ownerId = userContext.getUserId();
        return userRepository
                .findById(ownerId)
                .orElseThrow(() ->
                        new EntityNotFoundException("User with id " + ownerId + " not found"));
    }

    private Event findEvent(long eventId) {
        return eventRepository
                .findById(eventId)
                .orElseThrow(() ->
                        new ForbiddenException("Event with id=" + eventId + " not found"));
    }
}
