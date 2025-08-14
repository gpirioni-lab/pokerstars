package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import z4.a0;
import z4.c;
import z4.d;
import z4.e;
import z4.f;
import z4.h;
import z4.i;
import z4.j;
import z4.k;
import z4.m0;
import z4.y;

public abstract class b {

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private volatile q f8581a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f8582b;

        /* renamed from: c  reason: collision with root package name */
        private volatile j f8583c;

        /* renamed from: d  reason: collision with root package name */
        private volatile c f8584d;

        /* synthetic */ a(Context context, m0 m0Var) {
            this.f8582b = context;
        }

        @NonNull
        public b a() {
            if (this.f8582b == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            } else if (this.f8583c == null) {
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            } else if (this.f8581a == null) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            } else if (this.f8583c == null && this.f8584d != null) {
                throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling Alternative Billing.");
            } else if (this.f8583c != null) {
                return new c((String) null, this.f8581a, this.f8582b, this.f8583c, this.f8584d, (l) null);
            } else {
                return new c((String) null, this.f8581a, this.f8582b, (y) null, (l) null);
            }
        }

        @NonNull
        public a b() {
            p pVar = new p((a0) null);
            pVar.a();
            this.f8581a = pVar.b();
            return this;
        }

        @NonNull
        public a c(@NonNull j jVar) {
            this.f8583c = jVar;
            return this;
        }
    }

    @NonNull
    public static a f(@NonNull Context context) {
        return new a(context, (m0) null);
    }

    public abstract void a(@NonNull z4.a aVar, @NonNull z4.b bVar);

    public abstract void b(@NonNull e eVar, @NonNull f fVar);

    public abstract void c();

    public abstract boolean d();

    @NonNull
    public abstract e e(@NonNull Activity activity, @NonNull d dVar);

    public abstract void g(@NonNull g gVar, @NonNull h hVar);

    public abstract void h(@NonNull k kVar, @NonNull i iVar);

    public abstract void i(@NonNull d dVar);
}
