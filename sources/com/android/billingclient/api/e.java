package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzb;
import z4.u;

public final class e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f8646a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f8647b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f8648a;

        /* renamed from: b  reason: collision with root package name */
        private String f8649b = "";

        /* synthetic */ a(u uVar) {
        }

        @NonNull
        public e a() {
            e eVar = new e();
            eVar.f8646a = this.f8648a;
            eVar.f8647b = this.f8649b;
            return eVar;
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f8649b = str;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f8648a = i10;
            return this;
        }
    }

    @NonNull
    public static a c() {
        return new a((u) null);
    }

    @NonNull
    public String a() {
        return this.f8647b;
    }

    public int b() {
        return this.f8646a;
    }

    @NonNull
    public String toString() {
        String zzg = zzb.zzg(this.f8646a);
        String str = this.f8647b;
        return "Response Code: " + zzg + ", Debug Message: " + str;
    }
}
