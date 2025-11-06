package ru.d1scodancer.best_crud.entity.dto;

import org.springframework.format.annotation.DateTimeFormat;
import ru.d1scodancer.best_crud.entity.enums.NoteStatus;

import java.time.LocalDateTime;

public class NoteFilterDto {

    private String title;

    private String content;

    private NoteStatus status;

    private Integer minPriority;

    private Integer maxPriority;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdFrom;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdTo;

    public NoteFilterDto(String title, String content, NoteStatus status, Integer minPriority, Integer maxPriority, LocalDateTime createdFrom, LocalDateTime createdTo) {
        this.title = title;
        this.content = content;
        this.status = status;
        this.minPriority = minPriority;
        this.maxPriority = maxPriority;
        this.createdFrom = createdFrom;
        this.createdTo = createdTo;
    }

    public NoteFilterDto() {
    }

    public String getTitle() {
        return this.title;
    }

    public String getContent() {
        return this.content;
    }

    public NoteStatus getStatus() {
        return this.status;
    }

    public Integer getMinPriority() {
        return this.minPriority;
    }

    public Integer getMaxPriority() {
        return this.maxPriority;
    }

    public LocalDateTime getCreatedFrom() {
        return this.createdFrom;
    }

    public LocalDateTime getCreatedTo() {
        return this.createdTo;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setStatus(NoteStatus status) {
        this.status = status;
    }

    public void setMinPriority(Integer minPriority) {
        this.minPriority = minPriority;
    }

    public void setMaxPriority(Integer maxPriority) {
        this.maxPriority = maxPriority;
    }

    public void setCreatedFrom(LocalDateTime createdFrom) {
        this.createdFrom = createdFrom;
    }

    public void setCreatedTo(LocalDateTime createdTo) {
        this.createdTo = createdTo;
    }
}
