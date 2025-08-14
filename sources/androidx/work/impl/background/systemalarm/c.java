package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.model.a;
import androidx.work.p;
import java.util.ArrayList;
import java.util.List;
import o3.e;
import r3.u;

class c {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7433e = p.i("ConstraintsCmdHandler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7434a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7435b;

    /* renamed from: c  reason: collision with root package name */
    private final g f7436c;

    /* renamed from: d  reason: collision with root package name */
    private final e f7437d;

    c(@NonNull Context context, int i10, @NonNull g gVar) {
        this.f7434a = context;
        this.f7435b = i10;
        this.f7436c = gVar;
        this.f7437d = new e(gVar.g().q(), (o3.c) null);
    }

    /* access modifiers changed from: package-private */
    public void a() {
        List<a> f10 = this.f7436c.g().r().i().f();
        ConstraintProxy.a(this.f7434a, f10);
        this.f7437d.a(f10);
        ArrayList<a> arrayList = new ArrayList<>(f10.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (a next : f10) {
            String str = next.f7609a;
            if (currentTimeMillis >= next.c() && (!next.h() || this.f7437d.d(str))) {
                arrayList.add(next);
            }
        }
        for (a aVar : arrayList) {
            String str2 = aVar.f7609a;
            Intent b10 = b.b(this.f7434a, u.a(aVar));
            p e10 = p.e();
            String str3 = f7433e;
            e10.a(str3, "Creating a delay_met command for workSpec with id (" + str2 + ")");
            this.f7436c.f().a().execute(new g.b(this.f7436c, b10, this.f7435b));
        }
        this.f7437d.reset();
    }
}
