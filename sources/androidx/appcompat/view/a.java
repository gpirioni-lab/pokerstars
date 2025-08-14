package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import c0.b;
import c0.d;
import c0.j;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private Context f747a;

    private a(Context context) {
        this.f747a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f747a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f747a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f747a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 > 480 && i11 > 640) {
            return 4;
        }
        if (i10 >= 360) {
            return 3;
        }
        return 2;
    }

    public int e() {
        return this.f747a.getResources().getDimensionPixelSize(d.f8245b);
    }

    public int f() {
        TypedArray obtainStyledAttributes = this.f747a.obtainStyledAttributes((AttributeSet) null, j.f8351a, c0.a.f8211c, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(j.f8398j, 0);
        Resources resources = this.f747a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(d.f8244a));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f747a.getResources().getBoolean(b.f8235a);
    }

    public boolean h() {
        return true;
    }
}
