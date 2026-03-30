package com.example.taskmgmt.validation;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Component;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class EnumValidator implements ConstraintValidator<EnumConstraint, String> {

	private Set<String> values;

	@Override
	public void initialize(EnumConstraint constraintAnnotation) {
		ConstraintValidator.super.initialize(constraintAnnotation);
		values = Stream.of(constraintAnnotation.enumClazz().getEnumConstants())
				.map(Enum::name)
				.collect(Collectors.toSet());
	}

	@Override
	public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
		return values.contains(s);
	}
}
