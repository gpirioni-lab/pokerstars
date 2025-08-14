package nn;

import com.google.common.primitives.Longs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.reflect.g;
import ln.o;
import org.jetbrains.annotations.NotNull;
import qn.h0;

public final class c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i<Object> f44168a = new i(-1, (i) null, (b) null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f44169b = k0.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, (Object) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final int f44170c = k0.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, (Object) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final h0 f44171d = new h0("BUFFERED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final h0 f44172e = new h0("SHOULD_BUFFER");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final h0 f44173f = new h0("S_RESUMING_BY_RCV");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final h0 f44174g = new h0("RESUMING_BY_EB");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final h0 f44175h = new h0("POISONED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final h0 f44176i = new h0("DONE_RCV");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final h0 f44177j = new h0("INTERRUPTED_SEND");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final h0 f44178k = new h0("INTERRUPTED_RCV");
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final h0 f44179l = new h0("CHANNEL_CLOSED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final h0 f44180m = new h0("SUSPEND");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final h0 f44181n = new h0("SUSPEND_NO_WAITER");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final h0 f44182o = new h0("FAILED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final h0 f44183p = new h0("NO_RECEIVE_RESULT");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final h0 f44184q = new h0("CLOSE_HANDLER_CLOSED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final h0 f44185r = new h0("CLOSE_HANDLER_INVOKED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final h0 f44186s = new h0("NO_CLOSE_CAUSE");

    /* synthetic */ class a extends p implements Function2<Long, i<E>, i<E>> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f44187a = new a();

        a() {
            super(2, c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return j(((Number) obj).longValue(), (i) obj2);
        }

        @NotNull
        public final i<E> j(long j10, @NotNull i<E> iVar) {
            return c.x(j10, iVar);
        }
    }

    /* access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 != Integer.MAX_VALUE) {
            return (long) i10;
        }
        return Long.MAX_VALUE;
    }

    /* access modifiers changed from: private */
    public static final <T> boolean B(o<? super T> oVar, T t10, Function1<? super Throwable, Unit> function1) {
        Object r10 = oVar.r(t10, (Object) null, function1);
        if (r10 == null) {
            return false;
        }
        oVar.w(r10);
        return true;
    }

    static /* synthetic */ boolean C(o oVar, Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        return B(oVar, obj, function1);
    }

    /* access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        return (z10 ? Longs.MAX_POWER_OF_TWO : 0) + j10;
    }

    /* access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* access modifiers changed from: private */
    public static final <E> i<E> x(long j10, i<E> iVar) {
        return new i(j10, iVar, iVar.u(), 0);
    }

    @NotNull
    public static final <E> g<i<E>> y() {
        return a.f44187a;
    }

    @NotNull
    public static final h0 z() {
        return f44179l;
    }
}
