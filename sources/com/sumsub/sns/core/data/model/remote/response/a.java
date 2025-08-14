package com.sumsub.sns.core.data.model.remote.response;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000  2\u00020\u0001:\u0002\b\nB\u001f\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bB3\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001a\u0010\u001fJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J!\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\r\u001a\u00020\tHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u0012\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/a;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "token", "userId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getToken$annotations", "()V", "e", "getUserId$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class a {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33997a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33998b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/AccessTokenResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/a;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.model.remote.response.a$a  reason: collision with other inner class name */
    public static final class C0558a implements i0<a> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0558a f33999a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34000b;

        static {
            C0558a aVar = new C0558a();
            f33999a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.AccessTokenResponse", aVar, 2);
            pluginGeneratedSerialDescriptor.k("token", true);
            pluginGeneratedSerialDescriptor.k("userId", true);
            f34000b = pluginGeneratedSerialDescriptor;
        }

        private C0558a() {
        }

        @NotNull
        /* renamed from: a */
        public a deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            Object obj2;
            f descriptor = getDescriptor();
            c b10 = eVar.b(descriptor);
            if (b10.o()) {
                e2 e2Var = e2.f43502a;
                obj = b10.p(descriptor, 0, e2Var, null);
                obj2 = b10.p(descriptor, 1, e2Var, null);
                i10 = 3;
            } else {
                obj2 = null;
                Object obj3 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        obj3 = b10.p(descriptor, 0, e2.f43502a, obj3);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj2 = b10.p(descriptor, 1, e2.f43502a, obj2);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj3;
                i10 = i11;
            }
            b10.c(descriptor);
            return new a(i10, (String) obj, (String) obj2, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f34000b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull a aVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            a.a(aVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/a$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/a;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<a> serializer() {
            return C0558a.f33999a;
        }
    }

    public a() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ a(int i10, String str, String str2, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, C0558a.f33999a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33997a = null;
        } else {
            this.f33997a = str;
        }
        if ((i10 & 2) == 0) {
            this.f33998b = null;
        } else {
            this.f33998b = str2;
        }
    }

    public static /* synthetic */ a a(a aVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f33997a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f33998b;
        }
        return aVar.a(str, str2);
    }

    public static final void a(@NotNull a aVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || aVar.f33997a != null) {
            dVar.i(fVar, 0, e2.f43502a, aVar.f33997a);
        }
        if (dVar.z(fVar, 1) || aVar.f33998b != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 1, e2.f43502a, aVar.f33998b);
        }
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    @NotNull
    public final a a(String str, String str2) {
        return new a(str, str2);
    }

    public final String a() {
        return this.f33997a;
    }

    public final String b() {
        return this.f33998b;
    }

    public final String c() {
        return this.f33997a;
    }

    public final String e() {
        return this.f33998b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f33997a, aVar.f33997a) && Intrinsics.a(this.f33998b, aVar.f33998b);
    }

    public int hashCode() {
        String str = this.f33997a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33998b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "AccessTokenResponse(token=" + this.f33997a + ", userId=" + this.f33998b + ')';
    }

    public a(String str, String str2) {
        this.f33997a = str;
        this.f33998b = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
