package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.b;
import com.bumptech.glide.request.e;
import java.util.List;
import java.util.Map;
import k6.f;
import k6.i;
import u5.k;
import v5.b;

public class d extends ContextWrapper {
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    static final k<?, ?> f8860k = new a();

    /* renamed from: a  reason: collision with root package name */
    private final b f8861a;

    /* renamed from: b  reason: collision with root package name */
    private final h f8862b;

    /* renamed from: c  reason: collision with root package name */
    private final f f8863c;

    /* renamed from: d  reason: collision with root package name */
    private final b.a f8864d;

    /* renamed from: e  reason: collision with root package name */
    private final List<e<Object>> f8865e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Class<?>, k<?, ?>> f8866f;

    /* renamed from: g  reason: collision with root package name */
    private final k f8867g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f8868h;

    /* renamed from: i  reason: collision with root package name */
    private final int f8869i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private com.bumptech.glide.request.f f8870j;

    public d(@NonNull Context context, @NonNull v5.b bVar, @NonNull h hVar, @NonNull f fVar, @NonNull b.a aVar, @NonNull Map<Class<?>, k<?, ?>> map, @NonNull List<e<Object>> list, @NonNull k kVar, boolean z10, int i10) {
        super(context.getApplicationContext());
        this.f8861a = bVar;
        this.f8862b = hVar;
        this.f8863c = fVar;
        this.f8864d = aVar;
        this.f8865e = list;
        this.f8866f = map;
        this.f8867g = kVar;
        this.f8868h = z10;
        this.f8869i = i10;
    }

    @NonNull
    public <X> i<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f8863c.a(imageView, cls);
    }

    @NonNull
    public v5.b b() {
        return this.f8861a;
    }

    public List<e<Object>> c() {
        return this.f8865e;
    }

    public synchronized com.bumptech.glide.request.f d() {
        if (this.f8870j == null) {
            this.f8870j = (com.bumptech.glide.request.f) this.f8864d.build().M();
        }
        return this.f8870j;
    }

    @NonNull
    public <T> k<?, T> e(@NonNull Class<T> cls) {
        k<?, T> kVar = this.f8866f.get(cls);
        if (kVar == null) {
            for (Map.Entry next : this.f8866f.entrySet()) {
                if (((Class) next.getKey()).isAssignableFrom(cls)) {
                    kVar = (k) next.getValue();
                }
            }
        }
        if (kVar == null) {
            return f8860k;
        }
        return kVar;
    }

    @NonNull
    public k f() {
        return this.f8867g;
    }

    public int g() {
        return this.f8869i;
    }

    @NonNull
    public h h() {
        return this.f8862b;
    }

    public boolean i() {
        return this.f8868h;
    }
}
