package jb;

import gb.e3;
import gb.f3;
import java.util.ArrayList;
import java.util.HashMap;
import o7.e;

public final /* synthetic */ class c implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f26257a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f26258b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HashMap f26259c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f26260d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f3 f26261e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f26262f;

    public /* synthetic */ c(k kVar, ArrayList arrayList, HashMap hashMap, String str, f3 f3Var, boolean z10) {
        this.f26257a = kVar;
        this.f26258b = arrayList;
        this.f26259c = hashMap;
        this.f26260d = str;
        this.f26261e = f3Var;
        this.f26262f = z10;
    }

    public final void onResult(Object obj) {
        this.f26257a.I(this.f26258b, this.f26259c, this.f26260d, this.f26261e, this.f26262f, (e3) obj);
    }
}
