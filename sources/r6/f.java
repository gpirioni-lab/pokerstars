package r6;

import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.util.h;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface f {

    @Deprecated
    public enum a {
        ALWAYS,
        NON_NULL,
        NON_DEFAULT,
        NON_EMPTY,
        DEFAULT_INCLUSION
    }

    public enum b {
        DYNAMIC,
        STATIC,
        DEFAULT_TYPING
    }

    Class<?> as() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends h> contentConverter() default h.a.class;

    Class<? extends com.fasterxml.jackson.databind.h> contentUsing() default h.a.class;

    Class<? extends com.fasterxml.jackson.databind.util.h> converter() default h.a.class;

    @Deprecated
    a include() default a.DEFAULT_INCLUSION;

    Class<?> keyAs() default Void.class;

    Class<? extends com.fasterxml.jackson.databind.h> keyUsing() default h.a.class;

    Class<? extends com.fasterxml.jackson.databind.h> nullsUsing() default h.a.class;

    b typing() default b.DEFAULT_TYPING;

    Class<? extends com.fasterxml.jackson.databind.h> using() default h.a.class;
}
