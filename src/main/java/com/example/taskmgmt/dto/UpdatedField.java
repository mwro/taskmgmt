package com.example.taskmgmt.dto;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;

import lombok.Getter;

public final class UpdatedField<T> {
	private static final UpdatedField<?> UNCHANGED = new UpdatedField<>(null, false);

	private final T value;
	@Getter
	private final boolean updated;

	private UpdatedField(T value, boolean updated) {
		this.value = value;
		this.updated = updated;
	}

	public static <T> UpdatedField<T> of(T value) {
		return new UpdatedField<>(value, true);
	}

	public static <T> UpdatedField<T> unchanged() {
		return (UpdatedField<T>) UNCHANGED;
	}

	public T get() {
		if (!updated) {
			throw new NoSuchElementException("Field was not updated!");
		}
		return value;
	}

	public void ifProvided(Consumer<? super T> action) {
		Objects.requireNonNull(action);
		if (updated) {
			action.accept(value);
		}
	}

}
