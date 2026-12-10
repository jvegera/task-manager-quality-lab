package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/** Разбирает строковое представление приоритета задачи без зависимости от локали. */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строку в {@link TaskPriority} или возвращает {@code null}, если параметр не задан.
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
