package ru.d1scodancer.best_crud.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.d1scodancer.best_crud.entity.Note;
import ru.d1scodancer.best_crud.entity.dto.NoteFilterDto;
import ru.d1scodancer.best_crud.entity.dto.NoteRequestDto;
import ru.d1scodancer.best_crud.entity.dto.NoteResponseDto;
import ru.d1scodancer.best_crud.entity.enums.NoteStatus;
import ru.d1scodancer.best_crud.exception.NoteNotFoundException;
import ru.d1scodancer.best_crud.mapper.NoteMapper;
import ru.d1scodancer.best_crud.repository.NoteRepository;
import ru.d1scodancer.best_crud.repository.NoteSpecifications;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final NoteMapper noteMapper;

    public NoteServiceImpl(NoteRepository noteRepository, NoteMapper noteMapper) {
        this.noteRepository = noteRepository;
        this.noteMapper = noteMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public NoteResponseDto getNote(Long id) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));
        return noteMapper.fromEntityToResponse(note);
    }

    @Override
    @Transactional
    public NoteResponseDto createNote(NoteRequestDto noteRequestDto) {
        Note note = noteMapper.fromRequestToEntity(noteRequestDto);
        Note saved = noteRepository.save(note);
        return noteMapper.fromEntityToResponse(saved);
    }

    @Override
    @Transactional
    public NoteResponseDto updateNode(Long id, NoteRequestDto noteRequestDto) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));

        note.setTitle(noteRequestDto.getTitle());
        note.setContent(noteRequestDto.getContent());
        note.setPriority(noteRequestDto.getPriority());

        return noteMapper.fromEntityToResponse(note);
    }

    @Override
    @Transactional
    public NoteResponseDto safeDeleteNote(Long id) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));
        note.setStatus(NoteStatus.ARCHIVED);
        return noteMapper.fromEntityToResponse(note);
    }

    @Override
    public Page<NoteResponseDto> getFilteredNotes(NoteFilterDto noteFilterDto, Pageable pageable) {
        Specification<Note> noteSpecification = NoteSpecifications.withFilter(noteFilterDto);
        return noteRepository.findAll(noteSpecification, pageable)
                .map(noteMapper::fromEntityToResponse);
    }
}
