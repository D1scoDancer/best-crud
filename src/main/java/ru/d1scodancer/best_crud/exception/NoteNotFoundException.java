package ru.d1scodancer.best_crud.exception;

public class NoteNotFoundException extends RuntimeException {

    public NoteNotFoundException(Long id) {
        super("Не найдена запись с id: " + id);
    }
}
