package school.faang.user_service.controller.event;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import school.faang.user_service.dto.event.CreateEventDto;
import school.faang.user_service.dto.event.EventDto;
import school.faang.user_service.dto.event.UpdateEventDto;
import school.faang.user_service.service.event.EventService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/events")
public class EventController {
    private final EventService eventService;

    @PostMapping
    public ResponseEntity<EventDto> create(@RequestBody @Valid CreateEventDto eventDto) {
        EventDto result = eventService.create(eventDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<EventDto> update(
            @PathVariable long eventId,
            @RequestBody @Valid UpdateEventDto eventDto
    ) {
        EventDto updatedEvent = eventService.update(eventId, eventDto);
        return ResponseEntity.status(HttpStatus.OK).body(updatedEvent);
    }
}
