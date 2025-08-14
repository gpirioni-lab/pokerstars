package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class f2 extends ContextWrapper {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f1283c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static ArrayList<WeakReference<f2>> f1284d;

    /* renamed from: a  reason: collision with root package name */
    private final Resources f1285a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources.Theme f1286b;

    private f2(@NonNull Context context) {
        super(context);
        if (t2.d()) {
            t2 t2Var = new t2(this, context.getResources());
            this.f1285a = t2Var;
            Resources.Theme newTheme = t2Var.newTheme();
            this.f1286b = newTheme;
            newTheme.setTo(context.getTheme());
            return;
        }
        this.f1285a = new h2(this, context.getResources());
        this.f1286b = null;
    }

    private static boolean a(@NonNull Context context) {
        if ((context instanceof f2) || (context.getResources() instanceof h2) || (context.getResources() instanceof t2) || !t2.d()) {
            return false;
        }
        return true;
    }

    public static Context b(@NonNull Context context) {
        f2 f2Var;
        if (!a(context)) {
            return context;
        }
        synchronized (f1283c) {
            ArrayList<WeakReference<f2>> arrayList = f1284d;
            if (arrayList == null) {
                f1284d = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference weakReference = f1284d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1284d.remove(size);
                    }
                }
                for (int size2 = f1284d.size() - 1; size2 >= 0; size2--) {
                    WeakReference weakReference2 = f1284d.get(size2);
                    if (weakReference2 != null) {
                        f2Var = (f2) weakReference2.get();
                    } else {
                        f2Var = null;
                    }
                    if (f2Var != null && f2Var.getBaseContext() == context) {
                        return f2Var;
                    }
                }
            }
            f2 f2Var2 = new f2(context);
            f1284d.add(new WeakReference(f2Var2));
            return f2Var2;
        }
    }

    public AssetManager getAssets() {
        return this.f1285a.getAssets();
    }

    public Resources getResources() {
        return this.f1285a;
    }

    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1286b;
        return theme == null ? super.getTheme() : theme;
    }

    public void setTheme(int i10) {
        Resources.Theme theme = this.f1286b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
