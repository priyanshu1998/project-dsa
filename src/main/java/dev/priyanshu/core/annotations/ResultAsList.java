package dev.priyanshu.core.annotations;

import com.fasterxml.jackson.annotation.JsonValue;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@JsonValue
// IMP: the annotated field (i.e the variable must me named `data`)
public @interface ResultAsList {}
