package m3;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

public class u {

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final x f12358a = new x(u.d().getWebkitToCompatConverter());
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static final v f12359a = u.a();
    }

    @NonNull
    static v a() {
        try {
            return new w((WebViewProviderFactoryBoundaryInterface) go.a.a(WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        } catch (ClassNotFoundException unused) {
            return new q();
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(e12);
        }
    }

    private static InvocationHandler b() throws IllegalAccessException, InvocationTargetException, ClassNotFoundException, NoSuchMethodException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, e()).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke((Object) null, new Object[0]);
    }

    @NonNull
    public static x c() {
        return a.f12358a;
    }

    @NonNull
    public static v d() {
        return b.f12359a;
    }

    @NonNull
    public static ClassLoader e() {
        if (Build.VERSION.SDK_INT >= 28) {
            return o.b();
        }
        return f().getClass().getClassLoader();
    }

    private static Object f() {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke((Object) null, new Object[0]);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }
}
