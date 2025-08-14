package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.HashSet;
import java.util.List;
import z4.d0;
import z4.e0;
import z4.f0;
import z4.g0;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final zzu f8694a;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public zzu f8695a;

        /* synthetic */ a(d0 d0Var) {
        }

        @NonNull
        public g a() {
            return new g(this, (g0) null);
        }

        @NonNull
        public a b(@NonNull List<b> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (b next : list) {
                if (!"play_pass_subs".equals(next.c())) {
                    hashSet.add(next.c());
                }
            }
            if (hashSet.size() <= 1) {
                this.f8695a = zzu.zzj(list);
                return this;
            }
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f8696a;

        /* renamed from: b  reason: collision with root package name */
        private final String f8697b;

        public static class a {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public String f8698a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public String f8699b;

            /* synthetic */ a(e0 e0Var) {
            }

            @NonNull
            public b a() {
                if ("first_party".equals(this.f8699b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                } else if (this.f8698a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                } else if (this.f8699b != null) {
                    return new b(this, (f0) null);
                } else {
                    throw new IllegalArgumentException("Product type must be provided.");
                }
            }

            @NonNull
            public a b(@NonNull String str) {
                this.f8698a = str;
                return this;
            }

            @NonNull
            public a c(@NonNull String str) {
                this.f8699b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, f0 f0Var) {
            this.f8696a = aVar.f8698a;
            this.f8697b = aVar.f8699b;
        }

        @NonNull
        public static a a() {
            return new a((e0) null);
        }

        @NonNull
        public final String b() {
            return this.f8696a;
        }

        @NonNull
        public final String c() {
            return this.f8697b;
        }
    }

    /* synthetic */ g(a aVar, g0 g0Var) {
        this.f8694a = aVar.f8695a;
    }

    @NonNull
    public static a a() {
        return new a((d0) null);
    }

    public final zzu b() {
        return this.f8694a;
    }

    @NonNull
    public final String c() {
        return ((b) this.f8694a.get(0)).c();
    }
}
