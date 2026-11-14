package com.todo.task;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;

public class AddTaskDialog extends Dialog {

    private final TaskForm form;

    public AddTaskDialog() {
        // Create components
        form = new TaskForm();
        var saveButton = new Button("Save");
        saveButton.addThemeVariants(ButtonVariant.PRIMARY);
        var cancelButton = new Button("Cancel");

        // Layout dialog
        setHeaderTitle("Add Task");
        add(form);
        getFooter().add(cancelButton, saveButton);
    }
}
