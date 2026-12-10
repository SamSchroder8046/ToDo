package com.todo.task;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Table("TASKS")
public class TaskDetails {

    @Id
    private Long taskId;
    @Version
    private Long version;
    @NotBlank @Size(max = 500)
    private String description;
    @PastOrPresent
    private OffsetDateTime timestampCreated;
    private OffsetDateTime timestampDue;
    private boolean complete;

    public Long getTaskId() {
        return taskId;
    }

    public Long getVersion() {
        return version;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OffsetDateTime getTimestampCreated() {
        return timestampCreated;
    }

    public OffsetDateTime getTimestampDue() {
        return timestampDue;
    }

    public void setTimestampDue(OffsetDateTime timestampDue) {
        this.timestampDue = timestampDue;
    }

    public LocalDateTime getDatetimeDue() {
        OffsetDateTime timestampDue = getTimestampDue();
        if (timestampDue == null) {
            return null;
        }
        ZonedDateTime zonedDateTime = timestampDue.atZoneSameInstant(ZoneId.of("Europe/London")); // assumes user is in UK
        return zonedDateTime.toLocalDateTime();
    }

    public LocalDateTime getDatetimeDue(String zoneId) {
        OffsetDateTime timestampDue = getTimestampDue();
        if (timestampDue == null) {
            return null;
        }
        ZonedDateTime zonedDateTime = timestampDue.atZoneSameInstant(ZoneId.of(zoneId)); // assumes user is in UK
        return zonedDateTime.toLocalDateTime();
    }

    public void setDatetimeDue(LocalDateTime datetime) {
        if (datetime == null) {
            this.timestampDue = null;
            return;
        }
        ZonedDateTime zonedDateTime = datetime.atZone(ZoneId.of("Europe/London"));
        this.timestampDue = zonedDateTime.toOffsetDateTime();
    }

    public void setDatetimeDue(LocalDateTime datetime, String zoneId) {
        if (datetime == null) {
            this.timestampDue = null;
            return;
        }
        ZonedDateTime zonedDateTime = datetime.atZone(ZoneId.of(zoneId));
        this.timestampDue = zonedDateTime.toOffsetDateTime();
    }

    public boolean getComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }
}
