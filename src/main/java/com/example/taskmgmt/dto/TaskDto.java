package com.example.taskmgmt.dto;

import org.springframework.validation.annotation.Validated;

import com.example.taskmgmt.model.TaskStatus;
import com.example.taskmgmt.validation.EnumConstraint;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;

import jakarta.validation.Valid;
import lombok.Getter;

@Validated
@Valid
@Getter
public class TaskDto {

	private UpdatedField<String> title = UpdatedField.unchanged();
	private UpdatedField<String> description = UpdatedField.unchanged();
	private UpdatedField<TaskStatus> status = UpdatedField.unchanged();

	@JsonSetter(nulls = Nulls.SET)
	public void setTitle(String title) {
		this.title = UpdatedField.of(title);
	}

	@JsonSetter(nulls = Nulls.SET)
	public void setDescription(String description) {
		this.description = UpdatedField.of(description);
	}

	@JsonSetter(nulls = Nulls.FAIL)
	@Valid
	@Validated
	public void setStatus(@EnumConstraint(enumClazz = TaskStatus.class) String status) {
		this.status = UpdatedField.of(TaskStatus.valueOf(status));
	}

}
