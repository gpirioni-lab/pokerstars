package z4;

import androidx.annotation.NonNull;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final String f16402a;

    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f16403a;

        /* synthetic */ a(h0 h0Var) {
        }

        @NonNull
        public k a() {
            if (this.f16403a != null) {
                return new k(this, (i0) null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f16403a = str;
            return this;
        }
    }

    /* synthetic */ k(a aVar, i0 i0Var) {
        this.f16402a = aVar.f16403a;
    }

    @NonNull
    public static a a() {
        return new a((h0) null);
    }

    @NonNull
    public final String b() {
        return this.f16402a;
    }
}
