package ru.d1scodancer.best_crud.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.d1scodancer.best_crud.entity.dto.NoteFilterDto;
import ru.d1scodancer.best_crud.entity.dto.NoteRequestDto;
import ru.d1scodancer.best_crud.entity.dto.NoteResponseDto;

public interface NoteService {

    NoteResponseDto getNote(Long id);

    NoteResponseDto createNote(NoteRequestDto noteRequestDto);

    NoteResponseDto updateNode(Long id, NoteRequestDto noteRequestDto);

    NoteResponseDto safeDeleteNote(Long id);

    Page<NoteResponseDto> getFilteredNotes(NoteFilterDto noteFilterDto, Pageable pageable);
}
