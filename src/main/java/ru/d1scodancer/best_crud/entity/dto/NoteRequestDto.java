package ru.d1scodancer.best_crud.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NoteRequestDto {

    @Length(max = 128)
    private String title;

    @Length(max = 2048)
    private String content;

    @Range(min = 1, max = 5)
    private Integer priority;
}
