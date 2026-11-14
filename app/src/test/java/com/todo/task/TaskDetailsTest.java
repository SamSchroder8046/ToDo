package com.todo.task;

import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.data.binder.Binder;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskDetailsTest {

    @Test
    void bindingNewTaskWithNoDueDateDoesNotThrow() {
        var dueField = new DateTimePicker("Task Due");
        var binder = new Binder<TaskDetails>();
        binder.forField(dueField).asRequired("Enter date and time when the task is due")
                .bind(TaskDetails::getDatetimeDue, TaskDetails::setDatetimeDue);
        var task = new TaskDetails();

        assertDoesNotThrow(() -> binder.setBean(task));
        assertNull(dueField.getValue());
        assertFalse(binder.writeBeanIfValid(task));
    }

    @Test
    void bindingDueDateAndClearingFieldPreservesRequiredValidation() {
        var dueField = new DateTimePicker("Task Due");
        var binder = new Binder<TaskDetails>();
        binder.forField(dueField).asRequired("Enter date and time when the task is due")
                .bind(TaskDetails::getDatetimeDue, TaskDetails::setDatetimeDue);
        var task = new TaskDetails();
        var dueDate = LocalDateTime.of(2025, 7, 15, 12, 30);

        binder.setBean(task);
        dueField.setValue(dueDate);

        assertEquals(dueDate, task.getDatetimeDue());
        assertTrue(binder.writeBeanIfValid(task));

        dueField.setValue(null);

        assertNull(dueField.getValue());
        assertFalse(binder.writeBeanIfValid(task));
    }

    @Test
    void nullDueDatesAreHandledByAllConversionMethods() {
        var task = new TaskDetails();

        assertNull(task.getDatetimeDue());
        assertNull(task.getDatetimeDue("America/New_York"));

        task.setDatetimeDue(LocalDateTime.of(2025, 1, 15, 12, 30));
        task.setDatetimeDue(null);
        assertNull(task.getTimestampDue());

        task.setDatetimeDue(LocalDateTime.of(2025, 1, 15, 12, 30), "America/New_York");
        task.setDatetimeDue(null, "America/New_York");
        assertNull(task.getTimestampDue());
    }

    @Test
    void defaultZoneConversionUsesLondonWinterAndSummerOffsets() {
        var task = new TaskDetails();
        var winterDate = LocalDateTime.of(2025, 1, 15, 12, 30);
        var summerDate = LocalDateTime.of(2025, 7, 15, 12, 30);

        task.setDatetimeDue(winterDate);
        assertEquals(winterDate, task.getDatetimeDue());
        assertEquals(ZoneOffset.UTC, task.getTimestampDue().getOffset());

        task.setDatetimeDue(summerDate);
        assertEquals(summerDate, task.getDatetimeDue());
        assertEquals(ZoneOffset.ofHours(1), task.getTimestampDue().getOffset());
    }

    @Test
    void explicitZoneConversionPreservesTheLocalDateTime() {
        var task = new TaskDetails();
        var dueDate = LocalDateTime.of(2025, 7, 15, 12, 30);
        var zoneId = "America/New_York";

        task.setDatetimeDue(dueDate, zoneId);

        assertEquals(dueDate, task.getDatetimeDue(zoneId));
        assertEquals(ZoneOffset.ofHours(-4), task.getTimestampDue().getOffset());
        assertEquals(dueDate.atZone(ZoneId.of(zoneId)).toOffsetDateTime(), task.getTimestampDue());
    }
}
