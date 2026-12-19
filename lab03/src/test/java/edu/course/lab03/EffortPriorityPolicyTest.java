package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EffortPriorityPolicyTest {

    @Test
    void shouldGiveHigherPriorityToTaskWithLessEffort() {
        EffortPriorityPolicy policy = new EffortPriorityPolicy();

        ProjectTask shortTask = new ProjectTask(
                "1", "Short task", TaskStatus.TODO, 2
        );

        ProjectTask longTask = new ProjectTask(
                "2", "Long task", TaskStatus.TODO, 8
        );

        int shortPriority = policy.calculatePriority(shortTask);
        int longPriority = policy.calculatePriority(longTask);

        assertTrue(shortPriority > longPriority);
    }

    @Test
    void shouldCalculatePriorityBasedOnEstimatedHours() {
        EffortPriorityPolicy policy = new EffortPriorityPolicy();

        ProjectTask task = new ProjectTask(
                "1", "Test task", TaskStatus.TODO, 5
        );

        assertEquals(
                Integer.MAX_VALUE - 5,
                policy.calculatePriority(task)
        );
    }
}