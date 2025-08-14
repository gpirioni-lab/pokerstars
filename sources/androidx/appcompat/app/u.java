package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.Map;

class u {

    /* renamed from: a  reason: collision with root package name */
    private static Field f680a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f681b;

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f682c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f683d;

    /* renamed from: e  reason: collision with root package name */
    private static Field f684e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f685f;

    /* renamed from: g  reason: collision with root package name */
    private static Field f686g;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f687h;

    @RequiresApi
    static class a {
        static void a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    static void a(@NonNull Resources resources) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            if (i10 >= 24) {
                d(resources);
            } else if (i10 >= 23) {
                c(resources);
            } else {
                b(resources);
            }
        }
    }

    @RequiresApi
    private static void b(@NonNull Resources resources) {
        if (!f681b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f680a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e10);
            }
            f681b = true;
        }
        Field field = f680a;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e11);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    @RequiresApi
    private static void c(@NonNull Resources resources) {
        if (!f681b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f680a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e10);
            }
            f681b = true;
        }
        Object obj = null;
        Field field = f680a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e11);
            }
        }
        if (obj != null) {
            e(obj);
        }
    }

    @RequiresApi
    private static void d(@NonNull Resources resources) {
        Object obj;
        if (!f687h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f686g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e10);
            }
            f687h = true;
        }
        Field field = f686g;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e11);
                obj = null;
            }
            if (obj != null) {
                if (!f681b) {
                    try {
                        Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                        f680a = declaredField2;
                        declaredField2.setAccessible(true);
                    } catch (NoSuchFieldException e12) {
                        Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
                    }
                    f681b = true;
                }
                Field field2 = f680a;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e13) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
                    }
                }
                if (obj2 != null) {
                    e(obj2);
                }
            }
        }
    }

    @RequiresApi
    private static void e(@NonNull Object obj) {
        if (!f683d) {
            try {
                f682c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e10) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e10);
            }
            f683d = true;
        }
        Class<?> cls = f682c;
        if (cls != null) {
            if (!f685f) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f684e = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e11) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e11);
                }
                f685f = true;
            }
            Field field = f684e;
            if (field != null) {
                LongSparseArray longSparseArray = null;
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e12) {
                    Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e12);
                }
                if (longSparseArray != null) {
                    a.a(longSparseArray);
                }
            }
        }
    }
}
