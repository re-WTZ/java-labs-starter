package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Задача не может быть null");
        }

        TaskStatus status = task.getStatus();

        if (status == null) {
            throw new IllegalArgumentException("Статус не может быть null");
        }

        return switch (status) {
            case IN_PROGRESS -> 3;
            case TODO -> 2;
            case DONE -> 1;
        };
    }
}