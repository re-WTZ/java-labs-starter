package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Test;

class TaskPrioritizerTest {

    @Test
    void shouldChooseTaskWithLessEstimatedHours() {
        TaskPrioritizer prioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        ProjectTask task1 = new ProjectTask(
                "1", "Long task", TaskStatus.TODO, 8
        );

        ProjectTask task2 = new ProjectTask(
                "2", "Short task", TaskStatus.TODO, 2
        );

        ProjectTask result =
                prioritizer.getMoreImportant(task1, task2);

        assertSame(task2, result);
    }

    @Test
    void shouldChooseTaskAccordingToSelectedPolicy() {
        ProjectTask task1 = new ProjectTask(
                "1", "In progress task", TaskStatus.IN_PROGRESS, 10
        );

        ProjectTask task2 = new ProjectTask(
                "2", "Todo task", TaskStatus.TODO, 1
        );

        TaskPrioritizer effortPrioritizer =
                new TaskPrioritizer(new EffortPriorityPolicy());

        TaskPrioritizer statusPrioritizer =
                new TaskPrioritizer(new StatusPriorityPolicy());

        assertSame(task2,
                effortPrioritizer.getMoreImportant(task1, task2));

        assertSame(task1,
                statusPrioritizer.getMoreImportant(task1, task2));
    }
}