package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.a;
import java.util.HashMap;
import java.util.HashSet;
import r1.c;

public abstract class d {

    /* renamed from: f  reason: collision with root package name */
    public static int f3269f = -1;

    /* renamed from: a  reason: collision with root package name */
    int f3270a;

    /* renamed from: b  reason: collision with root package name */
    int f3271b;

    /* renamed from: c  reason: collision with root package name */
    String f3272c = null;

    /* renamed from: d  reason: collision with root package name */
    protected int f3273d;

    /* renamed from: e  reason: collision with root package name */
    HashMap<String, a> f3274e;

    public d() {
        int i10 = f3269f;
        this.f3270a = i10;
        this.f3271b = i10;
    }

    public abstract void a(HashMap<String, c> hashMap);

    /* renamed from: b */
    public abstract d clone();

    public d c(d dVar) {
        this.f3270a = dVar.f3270a;
        this.f3271b = dVar.f3271b;
        this.f3272c = dVar.f3272c;
        this.f3273d = dVar.f3273d;
        this.f3274e = dVar.f3274e;
        return this;
    }

    /* access modifiers changed from: package-private */
    public abstract void d(HashSet<String> hashSet);

    /* access modifiers changed from: package-private */
    public abstract void e(Context context, AttributeSet attributeSet);

    public void f(HashMap<String, Integer> hashMap) {
    }

    public d g(int i10) {
        this.f3271b = i10;
        return this;
    }
}
