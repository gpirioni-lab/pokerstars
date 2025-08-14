package r6;

import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.util.h;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface c {
    Class<?> as() default Void.class;

    Class<?> builder() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends h> contentConverter() default h.a.class;

    Class<? extends f> contentUsing() default f.a.class;

    Class<? extends h> converter() default h.a.class;

    Class<?> keyAs() default Void.class;

    Class<? extends i> keyUsing() default i.a.class;

    Class<? extends f> using() default f.a.class;
}
