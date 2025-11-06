package ru.d1scodancer.best_crud.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NoteResponseDto {

    private Long id;

    private String title;

    private String content;

    private Integer priority;

    private String status;

    private LocalDateTime createdAt;
}
