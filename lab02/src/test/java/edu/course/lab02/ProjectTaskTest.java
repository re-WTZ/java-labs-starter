package edu.course.lab02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


public class ProjectTaskTest {

    @Test
    public void TrueCreateTask() {
        ProjectTask task = new ProjectTask("1", "Написать тесты", 12);

        assertEquals("1", task.getId());
        assertEquals("Написать тесты", task.getTitle());
        assertEquals(TaskStatus.NEW, task.getStatus());
        assertEquals(12, task.getEstimatedHours());
        assertFalse(task.isCompleted(), "Задача должна быть активной");
    }

    @Test
    public void IdNotNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask(null, "Проверить тесты", 6);
        }, "Id не может быть null");
    }

    @Test
    public void IdNotEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask("", "Проверить тесты", 6);
        }, "Id не может быть пустым");
    }

    @Test
    public void TitleNotNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask("2", null, 6);
        }, "Название не может быть null");
    }

    @Test
    public void TitleNotEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask("2", "", 6);
        }, "Название не может быть пустым");
    }

    // Тест StatusNotNull удален, так как статус больше не передается в конструктор

    @Test
    public void EstimatedHoursNotNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask("2", "Проверить тесты", -1);
        }, "Оценка времени не может быть отрицательным");
    }

    @Test
    public void ChangeStatusNotNull() {
        ProjectTask task = new ProjectTask("2", "Проверить тесты", 6);
        assertThrows(IllegalArgumentException.class, () -> {
            task.changeStatus(null);
        }, "Нельзя изменить статус на null");
    }

    @Test
    public void EstimatedHoursPositive() {
        ProjectTask task = new ProjectTask("2", "Проверить тесты", 6);

        assertThrows(IllegalArgumentException.class, () -> {
            task.increaseEstimate(0);
        }, "Нельзя добавить 0 часов");

        assertThrows(IllegalArgumentException.class, () -> {
            task.increaseEstimate(-3);
        }, "Нельзя добавить отрицательное количество часов");
    }

    @Test
    public void StateNotModifiedUncontrolled() {
        ProjectTask task = new ProjectTask("3", "Изменить статус", 4);

        task.changeStatus(TaskStatus.IN_PROCESS);
        task.increaseEstimate(2);

        assertEquals(TaskStatus.IN_PROCESS, task.getStatus());
        assertEquals(6, task.getEstimatedHours());

        int hours = task.getEstimatedHours();
        hours = 322;

        assertEquals(6, task.getEstimatedHours());

        assertFalse(task.isCompleted());
        task.changeStatus(TaskStatus.DONE);
        assertTrue(task.isCompleted());
    }


}