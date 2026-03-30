package com.example.taskmgmt.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy=EnumValidator.class)
public @interface EnumConstraint {
	Class<? extends Enum<?>> enumClazz();
	String message() default "must be any of enum {enum}";
	Class<?>[] groups() default {};
	Class<? extends Payload>[] payload() default {};
}