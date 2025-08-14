package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.RequiresApi;
import c0.i;

public class d extends ContextWrapper {

    /* renamed from: f  reason: collision with root package name */
    private static Configuration f750f;

    /* renamed from: a  reason: collision with root package name */
    private int f751a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f752b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f753c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f754d;

    /* renamed from: e  reason: collision with root package name */
    private Resources f755e;

    @RequiresApi
    static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d() {
        super((Context) null);
    }

    private Resources b() {
        if (this.f755e == null) {
            Configuration configuration = this.f754d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f755e = super.getResources();
            } else {
                this.f755e = a.a(this, this.f754d).getResources();
            }
        }
        return this.f755e;
    }

    private void d() {
        boolean z10;
        if (this.f752b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f752b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f752b.setTo(theme);
            }
        }
        f(this.f752b, this.f751a, z10);
    }

    @RequiresApi
    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f750f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f750f = configuration2;
        }
        return configuration.equals(f750f);
    }

    public void a(Configuration configuration) {
        if (this.f755e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f754d == null) {
            this.f754d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f751a;
    }

    /* access modifiers changed from: protected */
    public void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    public Resources getResources() {
        return b();
    }

    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f753c == null) {
            this.f753c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f753c;
    }

    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f752b;
        if (theme != null) {
            return theme;
        }
        if (this.f751a == 0) {
            this.f751a = i.f8350f;
        }
        d();
        return this.f752b;
    }

    public void setTheme(int i10) {
        if (this.f751a != i10) {
            this.f751a = i10;
            d();
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f751a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f752b = theme;
    }
}
