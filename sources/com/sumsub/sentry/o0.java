package com.sumsub.sentry;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.n0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b@\u0018\u0000 \u00132\u00020\u0001:\u0002\n\rB\u0014\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0012B\u0014\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0004J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\u0001\u000f\u0001\u00020\u0002ø\u0001\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sentry/o0;", "", "", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Ljava/lang/String;)I", "other", "", "a", "(Ljava/lang/String;Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "value", "Ljava/util/UUID;", "uuid", "(Ljava/util/UUID;)Ljava/lang/String;", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class o0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f32942b = a(new UUID(0, 0));
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32943a;

    @Metadata(bv = {}, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\t\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012ø\u0001\u0002\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"com/sumsub/sentry/SpanId.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/o0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "(Lyn/e;)Ljava/lang/String;", "Lyn/f;", "encoder", "value", "", "(Lyn/f;Ljava/lang/String;)V", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<o0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32944a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32945b;

        static {
            a aVar = new a();
            f32944a = aVar;
            n0 n0Var = new n0("com.sumsub.sentry.SpanId", aVar);
            n0Var.k("value", true);
            f32945b = n0Var;
        }

        private a() {
        }

        @NotNull
        public String a(@NotNull e eVar) {
            return o0.b(eVar.q(getDescriptor()).A());
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{e2.f43502a};
        }

        public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
            return o0.a(a(eVar));
        }

        @NotNull
        public f getDescriptor() {
            return f32945b;
        }

        public /* bridge */ /* synthetic */ void serialize(yn.f fVar, Object obj) {
            a(fVar, ((o0) obj).c());
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        public void a(@NotNull yn.f fVar, @NotNull String str) {
            yn.f l10 = fVar.l(getDescriptor());
            if (l10 != null) {
                l10.G(str);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001ø\u0001\u0000R \u0010\u0005\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sentry/o0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/o0;", "serializer", "EMPTY_ID", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return o0.f32942b;
        }

        @NotNull
        public final c<o0> serializer() {
            return a.f32944a;
        }
    }

    private /* synthetic */ o0(String str) {
        this.f32943a = str;
    }

    public static final /* synthetic */ o0 a(String str) {
        return new o0(str);
    }

    public static boolean a(String str, Object obj) {
        return (obj instanceof o0) && Intrinsics.a(str, ((o0) obj).c());
    }

    public static final boolean a(String str, String str2) {
        return Intrinsics.a(str, str2);
    }

    @NotNull
    public static String b(@NotNull String str) {
        return str;
    }

    public static int c(String str) {
        return str.hashCode();
    }

    public static String d(String str) {
        return "SpanId(value=" + str + ')';
    }

    @NotNull
    public final String b() {
        return this.f32943a;
    }

    public final /* synthetic */ String c() {
        return this.f32943a;
    }

    public boolean equals(Object obj) {
        return a(this.f32943a, obj);
    }

    public int hashCode() {
        return c(this.f32943a);
    }

    public String toString() {
        return d(this.f32943a);
    }

    public static /* synthetic */ String a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            str = r.L(UUID.randomUUID().toString(), "-", "", false, 4, (Object) null).substring(0, 16);
        }
        return b(str);
    }

    @NotNull
    public static String a(@NotNull UUID uuid) {
        return b(r.L(uuid.toString(), "-", "", false, 4, (Object) null).substring(0, 16));
    }
}
