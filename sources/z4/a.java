package z4;

import androidx.annotation.NonNull;

public final class a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f16394a;

    /* renamed from: z4.a$a  reason: collision with other inner class name */
    public static final class C0230a {

        /* renamed from: a  reason: collision with root package name */
        private String f16395a;

        /* synthetic */ C0230a(l lVar) {
        }

        @NonNull
        public a a() {
            String str = this.f16395a;
            if (str != null) {
                a aVar = new a((z) null);
                aVar.f16394a = str;
                return aVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public C0230a b(@NonNull String str) {
            this.f16395a = str;
            return this;
        }
    }

    /* synthetic */ a(z zVar) {
    }

    @NonNull
    public static C0230a b() {
        return new C0230a((l) null);
    }

    @NonNull
    public String a() {
        return this.f16394a;
    }
}
