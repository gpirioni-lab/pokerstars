package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ig.c;
import ig.f;
import ig.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ug.b;

public class b0 implements b {

    /* renamed from: a  reason: collision with root package name */
    Map<String, Object> f39497a;

    /* renamed from: b  reason: collision with root package name */
    String f39498b;

    /* renamed from: c  reason: collision with root package name */
    String f39499c;

    /* renamed from: d  reason: collision with root package name */
    UUID f39500d = UUID.randomUUID();

    /* renamed from: e  reason: collision with root package name */
    long f39501e = System.currentTimeMillis();

    /* renamed from: f  reason: collision with root package name */
    Long f39502f;

    /* renamed from: g  reason: collision with root package name */
    List<tg.b> f39503g;

    /* renamed from: h  reason: collision with root package name */
    d0 f39504h;

    /* renamed from: i  reason: collision with root package name */
    boolean f39505i;

    /* renamed from: j  reason: collision with root package name */
    boolean f39506j;

    public b0(@NonNull f fVar, @Nullable d0 d0Var) {
        this.f39503g = new ArrayList(fVar.c());
        this.f39502f = fVar.a();
        this.f39497a = new HashMap(fVar.e());
        if (d0Var != null) {
            this.f39504h = d0Var;
        } else {
            this.f39504h = new c0();
        }
        this.f39506j = fVar instanceof j;
        if (fVar instanceof ig.b) {
            this.f39499c = ((ig.b) fVar).h();
            this.f39505i = true;
            return;
        }
        this.f39498b = ((c) fVar).h();
        this.f39505i = false;
    }

    public boolean a(@NonNull Map<String, Object> map) {
        boolean z10 = true;
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            if (this.f39497a.get(str) == null) {
                this.f39497a.put(str, next.getValue());
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Nullable
    public String b() {
        return this.f39498b;
    }

    @NonNull
    public d0 getState() {
        return this.f39504h;
    }
}
