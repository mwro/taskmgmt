package com.example.taskmgmt.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;
import org.hibernate.envers.Audited;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Audited
@Data
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
public class Task {

	@Id
	@UuidGenerator
	@Column(columnDefinition = "uuid")
	private UUID id;
	@NotNull(message = "Title cannot be null!")
	private String title;
	private String description;
	@Enumerated(value = EnumType.STRING)
	private TaskStatus status = TaskStatus.PENDING;
	@CreatedDate
	@Column(updatable = false)
	private LocalDateTime createdAt;
	@LastModifiedDate
	private LocalDateTime updatedAt;
}
