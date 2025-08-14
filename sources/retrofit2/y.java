package retrofit2;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.annotation.Annotation;

final class y implements x {

    /* renamed from: c  reason: collision with root package name */
    private static final x f46122c = new y();

    y() {
    }

    static Annotation[] a(Annotation[] annotationArr) {
        if (z.l(annotationArr, x.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[(annotationArr.length + 1)];
        annotationArr2[0] = f46122c;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    public Class<? extends Annotation> annotationType() {
        return x.class;
    }

    public boolean equals(Object obj) {
        return obj instanceof x;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + x.class.getName() + "()";
    }
}
