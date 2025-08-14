package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class j1 {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f1323a = {16842912};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f1324b = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public static final Rect f1325c = new Rect();

    @RequiresApi
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final boolean f1326a;

        /* renamed from: b  reason: collision with root package name */
        private static final Method f1327b;

        /* renamed from: c  reason: collision with root package name */
        private static final Field f1328c;

        /* renamed from: d  reason: collision with root package name */
        private static final Field f1329d;

        /* renamed from: e  reason: collision with root package name */
        private static final Field f1330e;

        /* renamed from: f  reason: collision with root package name */
        private static final Field f1331f;

        /* JADX WARNING: Removed duplicated region for block: B:43:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0064  */
        static {
            /*
                r0 = 1
                r1 = 0
                r2 = 0
                java.lang.String r3 = "android.graphics.Insets"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ NoSuchMethodException -> 0x004e, ClassNotFoundException -> 0x0049, NoSuchFieldException -> 0x0044 }
                java.lang.Class<android.graphics.drawable.Drawable> r4 = android.graphics.drawable.Drawable.class
                java.lang.String r5 = "getOpticalInsets"
                java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ NoSuchMethodException -> 0x004e, ClassNotFoundException -> 0x0049, NoSuchFieldException -> 0x0044 }
                java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch:{ NoSuchMethodException -> 0x004e, ClassNotFoundException -> 0x0049, NoSuchFieldException -> 0x0044 }
                java.lang.String r5 = "left"
                java.lang.reflect.Field r5 = r3.getField(r5)     // Catch:{ NoSuchMethodException -> 0x0041, ClassNotFoundException -> 0x003e, NoSuchFieldException -> 0x003b }
                java.lang.String r6 = "top"
                java.lang.reflect.Field r6 = r3.getField(r6)     // Catch:{ NoSuchMethodException -> 0x0038, ClassNotFoundException -> 0x0035, NoSuchFieldException -> 0x0032 }
                java.lang.String r7 = "right"
                java.lang.reflect.Field r7 = r3.getField(r7)     // Catch:{ ClassNotFoundException | NoSuchFieldException | NoSuchMethodException -> 0x002f }
                java.lang.String r8 = "bottom"
                java.lang.reflect.Field r3 = r3.getField(r8)     // Catch:{ ClassNotFoundException | NoSuchFieldException | NoSuchMethodException -> 0x002d }
                r8 = 1
                goto L_0x0055
            L_0x002d:
                goto L_0x0053
            L_0x002f:
                r7 = r2
                goto L_0x0053
            L_0x0032:
                r6 = r2
                goto L_0x0052
            L_0x0035:
                r6 = r2
                goto L_0x0052
            L_0x0038:
                r6 = r2
                goto L_0x0052
            L_0x003b:
                r5 = r2
                goto L_0x0047
            L_0x003e:
                r5 = r2
                goto L_0x004c
            L_0x0041:
                r5 = r2
                goto L_0x0051
            L_0x0044:
                r4 = r2
                r5 = r4
            L_0x0047:
                r6 = r5
                goto L_0x0052
            L_0x0049:
                r4 = r2
                r5 = r4
            L_0x004c:
                r6 = r5
                goto L_0x0052
            L_0x004e:
                r4 = r2
                r5 = r4
            L_0x0051:
                r6 = r5
            L_0x0052:
                r7 = r6
            L_0x0053:
                r3 = r2
                r8 = 0
            L_0x0055:
                if (r8 == 0) goto L_0x0064
                f1327b = r4
                f1328c = r5
                f1329d = r6
                f1330e = r7
                f1331f = r3
                f1326a = r0
                goto L_0x0070
            L_0x0064:
                f1327b = r2
                f1328c = r2
                f1329d = r2
                f1330e = r2
                f1331f = r2
                f1326a = r1
            L_0x0070:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.j1.a.<clinit>():void");
        }

        @NonNull
        static Rect a(@NonNull Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f1326a) {
                try {
                    Object invoke = f1327b.invoke(drawable, new Object[0]);
                    if (invoke != null) {
                        return new Rect(f1328c.getInt(invoke), f1329d.getInt(invoke), f1330e.getInt(invoke), f1331f.getInt(invoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return j1.f1325c;
        }
    }

    @RequiresApi
    static class b {
        static Insets a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    public static boolean a(@NonNull Drawable drawable) {
        return true;
    }

    static void b(@NonNull Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            c(drawable);
        } else if (i10 >= 29 && i10 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            c(drawable);
        }
    }

    private static void c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f1323a);
        } else {
            drawable.setState(f1324b);
        }
        drawable.setState(state);
    }

    @NonNull
    public static Rect d(@NonNull Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.a(androidx.core.graphics.drawable.a.q(drawable));
        }
        Insets a10 = b.a(drawable);
        return new Rect(a10.left, a10.top, a10.right, a10.bottom);
    }

    public static PorterDuff.Mode e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
