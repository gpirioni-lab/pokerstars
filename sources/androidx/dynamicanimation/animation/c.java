package androidx.dynamicanimation.animation;

import android.util.FloatProperty;
import androidx.annotation.RequiresApi;

public abstract class c<T> {
    final String mPropertyName;

    static class a extends c<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FloatProperty f5306a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, FloatProperty floatProperty) {
            super(str);
            this.f5306a = floatProperty;
        }

        public float getValue(T t10) {
            return ((Float) this.f5306a.get(t10)).floatValue();
        }

        public void setValue(T t10, float f10) {
            this.f5306a.setValue(t10, f10);
        }
    }

    public c(String str) {
        this.mPropertyName = str;
    }

    @RequiresApi
    public static <T> c<T> createFloatPropertyCompat(FloatProperty floatProperty) {
        return new a(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(T t10);

    public abstract void setValue(T t10, float f10);
}
