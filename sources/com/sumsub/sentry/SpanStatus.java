package com.sumsub.sentry;

import com.google.android.gms.wallet.WalletConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.util.PlatformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\r\u000eB\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007j\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/sumsub/sentry/SpanStatus;", "", "", "httpStatusCode", "", "matches", "minHttpStatusCode", "I", "maxHttpStatusCode", "<init>", "(Ljava/lang/String;II)V", "(Ljava/lang/String;III)V", "Companion", "a", "b", "OK", "CANCELLED", "INTERNAL_ERROR", "UNKNOWN", "UNKNOWN_ERROR", "INVALID_ARGUMENT", "DEADLINE_EXCEEDED", "NOT_FOUND", "ALREADY_EXISTS", "PERMISSION_DENIED", "RESOURCE_EXHAUSTED", "FAILED_PRECONDITION", "ABORTED", "OUT_OF_RANGE", "UNIMPLEMENTED", "UNAVAILABLE", "DATA_LOSS", "UNAUTHENTICATED", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public enum SpanStatus {
    OK(200, 299),
    CANCELLED(499),
    INTERNAL_ERROR(500),
    UNKNOWN(500),
    UNKNOWN_ERROR(500),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(504),
    NOT_FOUND(WalletConstants.ERROR_CODE_INVALID_PARAMETERS),
    ALREADY_EXISTS(WalletConstants.ERROR_CODE_BUYER_ACCOUNT_ERROR),
    PERMISSION_DENIED(403),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(400),
    ABORTED(WalletConstants.ERROR_CODE_BUYER_ACCOUNT_ERROR),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(501),
    UNAVAILABLE(503),
    DATA_LOSS(500),
    UNAUTHENTICATED(401);
    
    @NotNull
    public static final b Companion = null;
    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SpanStatus.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/SpanStatus;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<SpanStatus> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32724a = null;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32725b = null;

        static {
            f32724a = new a();
            d0 d0Var = new d0("com.sumsub.sentry.SpanStatus", 18);
            d0Var.k(mpsrvConstants.PYRBEButtonNameOk, false);
            d0Var.k("cancelled", false);
            d0Var.k("internal_error", false);
            d0Var.k(PlatformUtils.UNKNOWN, false);
            d0Var.k("unknown_error", false);
            d0Var.k("invalid_argument", false);
            d0Var.k("deadline_exceeded", false);
            d0Var.k("not_found", false);
            d0Var.k("already_exists", false);
            d0Var.k("permission_denied", false);
            d0Var.k("resource_exhausted", false);
            d0Var.k("failed_precondition", false);
            d0Var.k("aborted", false);
            d0Var.k("out_of_range", false);
            d0Var.k("unimplemented", false);
            d0Var.k("unavailable", false);
            d0Var.k("data_loss", false);
            d0Var.k("unauthenticated", false);
            f32725b = d0Var;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public SpanStatus deserialize(@NotNull e eVar) {
            return SpanStatus.values()[eVar.e(getDescriptor())];
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[0];
        }

        @NotNull
        public f getDescriptor() {
            return f32725b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull SpanStatus spanStatus) {
            fVar.k(getDescriptor(), spanStatus.ordinal());
        }
    }

    static {
        Companion = new b((DefaultConstructorMarker) null);
    }

    private SpanStatus(int i10) {
        this.minHttpStatusCode = i10;
        this.maxHttpStatusCode = i10;
    }

    /* access modifiers changed from: private */
    public final boolean matches(int i10) {
        return i10 <= this.maxHttpStatusCode && this.minHttpStatusCode <= i10;
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u001f\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0001¨\u0006\f"}, d2 = {"Lcom/sumsub/sentry/SpanStatus$b;", "", "", "httpStatusCode", "Lcom/sumsub/sentry/SpanStatus;", "a", "defaultStatus", "(Ljava/lang/Integer;Lcom/sumsub/sentry/SpanStatus;)Lcom/sumsub/sentry/SpanStatus;", "Lwn/c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SpanStatus a(int i10) {
            for (SpanStatus spanStatus : SpanStatus.values()) {
                if (spanStatus.matches(i10)) {
                    return spanStatus;
                }
            }
            return null;
        }

        @NotNull
        public final c<SpanStatus> serializer() {
            return a.f32724a;
        }

        @NotNull
        public final SpanStatus a(Integer num, @NotNull SpanStatus spanStatus) {
            SpanStatus a10 = num != null ? a(num.intValue()) : spanStatus;
            return a10 == null ? spanStatus : a10;
        }
    }

    private SpanStatus(int i10, int i11) {
        this.minHttpStatusCode = i10;
        this.maxHttpStatusCode = i11;
    }
}
