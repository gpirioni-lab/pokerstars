package androidx.work.impl;

import java.util.ArrayList;
import java.util.concurrent.Callable;

public final /* synthetic */ class p implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f7641a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f7642b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f7643c;

    public /* synthetic */ p(r rVar, ArrayList arrayList, String str) {
        this.f7641a = rVar;
        this.f7642b = arrayList;
        this.f7643c = str;
    }

    public final Object call() {
        return this.f7641a.m(this.f7642b, this.f7643c);
    }
}
