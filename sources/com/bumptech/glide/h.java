package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import j6.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import r5.j;
import r5.k;
import s5.e;
import u5.i;
import u5.t;
import u5.v;
import y5.n;
import y5.o;
import y5.p;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final p f8871a;

    /* renamed from: b  reason: collision with root package name */
    private final j6.a f8872b;

    /* renamed from: c  reason: collision with root package name */
    private final j6.e f8873c;

    /* renamed from: d  reason: collision with root package name */
    private final f f8874d;

    /* renamed from: e  reason: collision with root package name */
    private final s5.f f8875e;

    /* renamed from: f  reason: collision with root package name */
    private final g6.f f8876f;

    /* renamed from: g  reason: collision with root package name */
    private final j6.b f8877g;

    /* renamed from: h  reason: collision with root package name */
    private final j6.d f8878h = new j6.d();

    /* renamed from: i  reason: collision with root package name */
    private final j6.c f8879i = new j6.c();

    /* renamed from: j  reason: collision with root package name */
    private final androidx.core.util.f<List<Throwable>> f8880j;

    public static class a extends RuntimeException {
        public a(@NonNull String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(@NonNull Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }

        public c(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public h() {
        androidx.core.util.f<List<Throwable>> e10 = o6.a.e();
        this.f8880j = e10;
        this.f8871a = new p(e10);
        this.f8872b = new j6.a();
        this.f8873c = new j6.e();
        this.f8874d = new f();
        this.f8875e = new s5.f();
        this.f8876f = new g6.f();
        this.f8877g = new j6.b();
        r(Arrays.asList(new String[]{"Gif", "Bitmap", "BitmapDrawable"}));
    }

    @NonNull
    private <Data, TResource, Transcode> List<i<Data, TResource, Transcode>> f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class next : this.f8873c.d(cls, cls2)) {
            for (Class next2 : this.f8876f.b(next, cls3)) {
                arrayList.add(new i(cls, next, next2, this.f8873c.b(cls, next), this.f8876f.a(next, next2), this.f8880j));
            }
        }
        return arrayList;
    }

    @NonNull
    public <Data, TResource> h a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull j<Data, TResource> jVar) {
        e("legacy_append", cls, cls2, jVar);
        return this;
    }

    @NonNull
    public <Model, Data> h b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<Model, Data> oVar) {
        this.f8871a.a(cls, cls2, oVar);
        return this;
    }

    @NonNull
    public <Data> h c(@NonNull Class<Data> cls, @NonNull r5.d<Data> dVar) {
        this.f8872b.a(cls, dVar);
        return this;
    }

    @NonNull
    public <TResource> h d(@NonNull Class<TResource> cls, @NonNull k<TResource> kVar) {
        this.f8874d.a(cls, kVar);
        return this;
    }

    @NonNull
    public <Data, TResource> h e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull j<Data, TResource> jVar) {
        this.f8873c.a(str, jVar, cls, cls2);
        return this;
    }

    @NonNull
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> b10 = this.f8877g.b();
        if (!b10.isEmpty()) {
            return b10;
        }
        throw new b();
    }

    @Nullable
    public <Data, TResource, Transcode> t<Data, TResource, Transcode> h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        t<Data, TResource, Transcode> a10 = this.f8879i.a(cls, cls2, cls3);
        if (this.f8879i.c(a10)) {
            return null;
        }
        if (a10 == null) {
            List<i<Data, TResource, Transcode>> f10 = f(cls, cls2, cls3);
            if (f10.isEmpty()) {
                a10 = null;
            } else {
                a10 = new t<>(cls, cls2, cls3, f10, this.f8880j);
            }
            this.f8879i.d(cls, cls2, cls3, a10);
        }
        return a10;
    }

    @NonNull
    public <Model> List<n<Model, ?>> i(@NonNull Model model) {
        List<n<Model, ?>> d10 = this.f8871a.d(model);
        if (!d10.isEmpty()) {
            return d10;
        }
        throw new c(model);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> a10 = this.f8878h.a(cls, cls2, cls3);
        if (a10 == null) {
            a10 = new ArrayList<>();
            for (Class<?> d10 : this.f8871a.c(cls)) {
                for (Class next : this.f8873c.d(d10, cls2)) {
                    if (!this.f8876f.b(next, cls3).isEmpty() && !a10.contains(next)) {
                        a10.add(next);
                    }
                }
            }
            this.f8878h.b(cls, cls2, cls3, Collections.unmodifiableList(a10));
        }
        return a10;
    }

    @NonNull
    public <X> k<X> k(@NonNull v<X> vVar) throws d {
        k<X> b10 = this.f8874d.b(vVar.b());
        if (b10 != null) {
            return b10;
        }
        throw new d(vVar.b());
    }

    @NonNull
    public <X> s5.e<X> l(@NonNull X x10) {
        return this.f8875e.a(x10);
    }

    @NonNull
    public <X> r5.d<X> m(@NonNull X x10) throws e {
        r5.d<X> b10 = this.f8872b.b(x10.getClass());
        if (b10 != null) {
            return b10;
        }
        throw new e(x10.getClass());
    }

    public boolean n(@NonNull v<?> vVar) {
        return this.f8874d.b(vVar.b()) != null;
    }

    @NonNull
    public h o(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f8877g.a(imageHeaderParser);
        return this;
    }

    @NonNull
    public <TResource, Transcode> h p(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull g6.e<TResource, Transcode> eVar) {
        this.f8876f.c(cls, cls2, eVar);
        return this;
    }

    @NonNull
    public h q(@NonNull e.a<?> aVar) {
        this.f8875e.b(aVar);
        return this;
    }

    @NonNull
    public final h r(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        this.f8873c.e(arrayList);
        return this;
    }
}
