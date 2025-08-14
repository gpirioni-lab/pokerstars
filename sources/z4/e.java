package z4;

import androidx.annotation.NonNull;

public final class e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f16398a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f16399a;

        /* synthetic */ a(v vVar) {
        }

        @NonNull
        public e a() {
            String str = this.f16399a;
            if (str != null) {
                e eVar = new e((w) null);
                eVar.f16398a = str;
                return eVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f16399a = str;
            return this;
        }
    }

    /* synthetic */ e(w wVar) {
    }

    @NonNull
    public static a b() {
        return new a((v) null);
    }

    @NonNull
    public String a() {
        return this.f16398a;
    }
}
