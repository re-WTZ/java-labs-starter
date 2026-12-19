package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class StatusPriorityPolicyTest {

    @Test
    void shouldGiveHigherPriorityToInProgressTask() {
        StatusPriorityPolicy policy = new StatusPriorityPolicy();

        ProjectTask inProgressTask = new ProjectTask(
                "1", "Task 1", TaskStatus.IN_PROGRESS, 5
        );

        ProjectTask todoTask = new ProjectTask(
                "2", "Task 2", TaskStatus.TODO, 5
        );

        int inProgressPriority =
                policy.calculatePriority(inProgressTask);

        int todoPriority =
                policy.calculatePriority(todoTask);

        assertTrue(inProgressPriority > todoPriority);
    }

    @Test
    void shouldGiveLowestPriorityToDoneTask() {
        StatusPriorityPolicy policy = new StatusPriorityPolicy();

        ProjectTask doneTask = new ProjectTask(
                "1", "Completed task", TaskStatus.DONE, 5
        );

        assertEquals(1, policy.calculatePriority(doneTask));
    }
}