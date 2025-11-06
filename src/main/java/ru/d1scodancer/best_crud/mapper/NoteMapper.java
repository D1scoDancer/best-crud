package ru.d1scodancer.best_crud.mapper;

import org.mapstruct.Mapper;
import ru.d1scodancer.best_crud.entity.Note;
import ru.d1scodancer.best_crud.entity.dto.NoteRequestDto;
import ru.d1scodancer.best_crud.entity.dto.NoteResponseDto;

@Mapper(componentModel = "SPRING")
public interface NoteMapper {

    NoteResponseDto fromEntityToResponse(Note note);

    Note fromRequestToEntity(NoteRequestDto noteRequestDto);
}
