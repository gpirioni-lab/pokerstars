package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.b;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import h6.m;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import u5.k;
import v5.b;
import v5.d;
import v5.j;
import w5.a;
import w5.g;
import w5.h;
import w5.i;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, k<?, ?>> f8839a = new androidx.collection.a();

    /* renamed from: b  reason: collision with root package name */
    private k f8840b;

    /* renamed from: c  reason: collision with root package name */
    private d f8841c;

    /* renamed from: d  reason: collision with root package name */
    private b f8842d;

    /* renamed from: e  reason: collision with root package name */
    private h f8843e;

    /* renamed from: f  reason: collision with root package name */
    private x5.a f8844f;

    /* renamed from: g  reason: collision with root package name */
    private x5.a f8845g;

    /* renamed from: h  reason: collision with root package name */
    private a.C0217a f8846h;

    /* renamed from: i  reason: collision with root package name */
    private i f8847i;

    /* renamed from: j  reason: collision with root package name */
    private h6.d f8848j;

    /* renamed from: k  reason: collision with root package name */
    private int f8849k = 4;

    /* renamed from: l  reason: collision with root package name */
    private b.a f8850l = new a();
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private m.b f8851m;

    /* renamed from: n  reason: collision with root package name */
    private x5.a f8852n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f8853o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private List<e<Object>> f8854p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f8855q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f8856r;

    /* renamed from: s  reason: collision with root package name */
    private int f8857s = 700;

    /* renamed from: t  reason: collision with root package name */
    private int f8858t = 128;

    class a implements b.a {
        a() {
        }

        @NonNull
        public f build() {
            return new f();
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public b a(@NonNull Context context) {
        Context context2 = context;
        if (this.f8844f == null) {
            this.f8844f = x5.a.g();
        }
        if (this.f8845g == null) {
            this.f8845g = x5.a.e();
        }
        if (this.f8852n == null) {
            this.f8852n = x5.a.b();
        }
        if (this.f8847i == null) {
            this.f8847i = new i.a(context2).a();
        }
        if (this.f8848j == null) {
            this.f8848j = new h6.f();
        }
        if (this.f8841c == null) {
            int b10 = this.f8847i.b();
            if (b10 > 0) {
                this.f8841c = new j((long) b10);
            } else {
                this.f8841c = new v5.e();
            }
        }
        if (this.f8842d == null) {
            this.f8842d = new v5.i(this.f8847i.a());
        }
        if (this.f8843e == null) {
            this.f8843e = new g((long) this.f8847i.d());
        }
        if (this.f8846h == null) {
            this.f8846h = new w5.f(context2);
        }
        if (this.f8840b == null) {
            this.f8840b = new k(this.f8843e, this.f8846h, this.f8845g, this.f8844f, x5.a.i(), this.f8852n, this.f8853o);
        }
        List<e<Object>> list = this.f8854p;
        if (list == null) {
            this.f8854p = Collections.emptyList();
        } else {
            this.f8854p = Collections.unmodifiableList(list);
        }
        return new b(context, this.f8840b, this.f8843e, this.f8841c, this.f8842d, new m(this.f8851m), this.f8848j, this.f8849k, this.f8850l, this.f8839a, this.f8854p, this.f8855q, this.f8856r, this.f8857s, this.f8858t);
    }

    /* access modifiers changed from: package-private */
    public void b(@Nullable m.b bVar) {
        this.f8851m = bVar;
    }
}
