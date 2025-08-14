package r6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface e {

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f14277a;

        /* renamed from: b  reason: collision with root package name */
        public final String f14278b;

        public a(e eVar) {
            this(eVar.buildMethodName(), eVar.withPrefix());
        }

        public a(String str, String str2) {
            this.f14277a = str;
            this.f14278b = str2;
        }
    }

    String buildMethodName() default "build";

    String withPrefix() default "with";
}
