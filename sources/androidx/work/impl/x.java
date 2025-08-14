package androidx.work.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.a0;
import androidx.work.g;
import androidx.work.p;
import androidx.work.s;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import s3.d;

public class x extends androidx.work.x {

    /* renamed from: j  reason: collision with root package name */
    private static final String f7707j = p.i("WorkContinuationImpl");

    /* renamed from: a  reason: collision with root package name */
    private final e0 f7708a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7709b;

    /* renamed from: c  reason: collision with root package name */
    private final g f7710c;

    /* renamed from: d  reason: collision with root package name */
    private final List<? extends a0> f7711d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f7712e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f7713f;

    /* renamed from: g  reason: collision with root package name */
    private final List<x> f7714g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7715h;

    /* renamed from: i  reason: collision with root package name */
    private s f7716i;

    public x(@NonNull e0 e0Var, @NonNull List<? extends a0> list) {
        this(e0Var, (String) null, g.KEEP, list, (List<x>) null);
    }

    private static boolean i(@NonNull x xVar, @NonNull Set<String> set) {
        set.addAll(xVar.c());
        Set<String> l10 = l(xVar);
        for (String contains : set) {
            if (l10.contains(contains)) {
                return true;
            }
        }
        List<x> e10 = xVar.e();
        if (e10 != null && !e10.isEmpty()) {
            for (x i10 : e10) {
                if (i(i10, set)) {
                    return true;
                }
            }
        }
        set.removeAll(xVar.c());
        return false;
    }

    @NonNull
    public static Set<String> l(@NonNull x xVar) {
        HashSet hashSet = new HashSet();
        List<x> e10 = xVar.e();
        if (e10 != null && !e10.isEmpty()) {
            for (x c10 : e10) {
                hashSet.addAll(c10.c());
            }
        }
        return hashSet;
    }

    @NonNull
    public s a() {
        if (!this.f7715h) {
            d dVar = new d(this);
            this.f7708a.s().c(dVar);
            this.f7716i = dVar.d();
        } else {
            p e10 = p.e();
            String str = f7707j;
            e10.k(str, "Already enqueued work ids (" + TextUtils.join(", ", this.f7712e) + ")");
        }
        return this.f7716i;
    }

    @NonNull
    public g b() {
        return this.f7710c;
    }

    @NonNull
    public List<String> c() {
        return this.f7712e;
    }

    @Nullable
    public String d() {
        return this.f7709b;
    }

    @Nullable
    public List<x> e() {
        return this.f7714g;
    }

    @NonNull
    public List<? extends a0> f() {
        return this.f7711d;
    }

    @NonNull
    public e0 g() {
        return this.f7708a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f7715h;
    }

    public void k() {
        this.f7715h = true;
    }

    public x(@NonNull e0 e0Var, @Nullable String str, @NonNull g gVar, @NonNull List<? extends a0> list) {
        this(e0Var, str, gVar, list, (List<x>) null);
    }

    public x(@NonNull e0 e0Var, @Nullable String str, @NonNull g gVar, @NonNull List<? extends a0> list, @Nullable List<x> list2) {
        this.f7708a = e0Var;
        this.f7709b = str;
        this.f7710c = gVar;
        this.f7711d = list;
        this.f7714g = list2;
        this.f7712e = new ArrayList(list.size());
        this.f7713f = new ArrayList();
        if (list2 != null) {
            for (x xVar : list2) {
                this.f7713f.addAll(xVar.f7713f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String b10 = ((a0) list.get(i10)).b();
            this.f7712e.add(b10);
            this.f7713f.add(b10);
        }
    }
}
