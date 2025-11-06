package ru.d1scodancer.best_crud.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import ru.d1scodancer.best_crud.entity.dto.NoteFilterDto;
import ru.d1scodancer.best_crud.entity.dto.NoteRequestDto;
import ru.d1scodancer.best_crud.entity.dto.NoteResponseDto;
import ru.d1scodancer.best_crud.service.NoteService;

@RestController
@RequestMapping("/api/v1/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public ResponseEntity<?> getPageSortedFiltered(Pageable pageable, NoteFilterDto noteFilterDto) {
        Page<NoteResponseDto> page = noteService.getFilteredNotes(noteFilterDto, pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteResponseDto> getNote(@PathVariable Long id) {
        NoteResponseDto note = noteService.getNote(id);
        return ResponseEntity.ok(note);
    }

    @PostMapping
    public ResponseEntity<NoteResponseDto> createNote(@Valid @RequestBody NoteRequestDto noteRequestDto,
                                                      UriComponentsBuilder uriBuilder) {
        NoteResponseDto note = noteService.createNote(noteRequestDto);
        return ResponseEntity.created(uriBuilder
                        .path("/api/v1/notes/{id}")
                        .buildAndExpand(note.getId())
                        .toUri())
                .body(note);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponseDto> updateNote(@PathVariable Long id, @Valid @RequestBody NoteRequestDto noteRequestDto) {
        NoteResponseDto note = noteService.updateNode(id, noteRequestDto);
        return ResponseEntity.ok(note);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<NoteResponseDto> safeDeleteNote(@PathVariable Long id) {
        NoteResponseDto note = noteService.safeDeleteNote(id);
        return ResponseEntity.ok(note);
    }
}
