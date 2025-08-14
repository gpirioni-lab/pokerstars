package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class o0 {

    /* renamed from: a  reason: collision with root package name */
    private static Method f6994a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f6995b;

    /* renamed from: c  reason: collision with root package name */
    private static Field f6996c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f6997d;

    o0() {
    }

    @SuppressLint({"PrivateApi"})
    private void b() {
        if (!f6995b) {
            Class<View> cls = View.class;
            try {
                Class cls2 = Integer.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("setFrame", new Class[]{cls2, cls2, cls2, cls2});
                f6994a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e10) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e10);
            }
            f6995b = true;
        }
    }

    public void a(@NonNull View view) {
        throw null;
    }

    public float c(@NonNull View view) {
        throw null;
    }

    public void d(@NonNull View view) {
        throw null;
    }

    public void e(@NonNull View view, int i10, int i11, int i12, int i13) {
        b();
        Method method = f6994a;
        if (method != null) {
            try {
                method.invoke(view, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    public void f(@NonNull View view, float f10) {
        throw null;
    }

    public void g(@NonNull View view, int i10) {
        if (!f6997d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f6996c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f6997d = true;
        }
        Field field = f6996c;
        if (field != null) {
            try {
                f6996c.setInt(view, i10 | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void h(@NonNull View view, @NonNull Matrix matrix) {
        throw null;
    }

    public void i(@NonNull View view, @NonNull Matrix matrix) {
        throw null;
    }
}
