package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class TaskPriorityParser {

    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
//        return TaskPriority.valueOf(rawValue.trim().toUpperCase());
//                } catch (IllegalArgumentException ex) {
//                    // намеренно пустой catch: исходная причина теряется
//        return TaskPriority.NORMAL;
//        в try было так
    }
}
