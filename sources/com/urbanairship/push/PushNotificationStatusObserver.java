package com.urbanairship.push;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.c1;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import on.g;
import on.l0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/urbanairship/push/PushNotificationStatusObserver;", "", "Lcom/urbanairship/push/PushNotificationStatus;", "status", "", "update", "Lln/m0;", "a", "Lln/m0;", "listenerScope", "Lon/x;", "b", "Lon/x;", "_pushNotificationStatusFlow", "Lon/l0;", "c", "Lon/l0;", "getPushNotificationStatusFlow", "()Lon/l0;", "pushNotificationStatusFlow", "", "Lcom/urbanairship/push/PushNotificationStatusListener;", "d", "Ljava/util/List;", "getChangeListeners", "()Ljava/util/List;", "changeListeners", "", "e", "Z", "initialStateSkipped", "initialValue", "Lln/j0;", "listenerDispatcher", "<init>", "(Lcom/urbanairship/push/PushNotificationStatus;Lln/j0;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class PushNotificationStatusObserver {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m0 f37540a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final x<PushNotificationStatus> f37541b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final l0<PushNotificationStatus> f37542c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<PushNotificationStatusListener> f37543d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f37544e;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.push.PushNotificationStatusObserver$1", f = "PushNotificationStatusObserver.kt", l = {31}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37545q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ PushNotificationStatusObserver f37546r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ PushNotificationStatus f37547s;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/urbanairship/push/PushNotificationStatus;", "status", "", "b", "(Lcom/urbanairship/push/PushNotificationStatus;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.urbanairship.push.PushNotificationStatusObserver$a$a  reason: collision with other inner class name */
        static final class C0652a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ PushNotificationStatusObserver f37548a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ PushNotificationStatus f37549b;

            C0652a(PushNotificationStatusObserver pushNotificationStatusObserver, PushNotificationStatus pushNotificationStatus) {
                this.f37548a = pushNotificationStatusObserver;
                this.f37549b = pushNotificationStatus;
            }

            /* renamed from: b */
            public final Object emit(@NotNull PushNotificationStatus pushNotificationStatus, @NotNull d<? super Unit> dVar) {
                if (this.f37548a.f37544e || !Intrinsics.a(pushNotificationStatus, this.f37549b)) {
                    for (PushNotificationStatusListener onChange : this.f37548a.getChangeListeners()) {
                        onChange.onChange(pushNotificationStatus);
                    }
                    this.f37548a.f37544e = true;
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(PushNotificationStatusObserver pushNotificationStatusObserver, PushNotificationStatus pushNotificationStatus, d<? super a> dVar) {
            super(2, dVar);
            this.f37546r = pushNotificationStatusObserver;
            this.f37547s = pushNotificationStatus;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f37546r, this.f37547s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37545q;
            if (i10 == 0) {
                u.b(obj);
                l0<PushNotificationStatus> pushNotificationStatusFlow = this.f37546r.getPushNotificationStatusFlow();
                C0652a aVar = new C0652a(this.f37546r, this.f37547s);
                this.f37545q = 1;
                if (pushNotificationStatusFlow.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                u.b(obj);
            }
            throw new i();
        }
    }

    public PushNotificationStatusObserver(@NotNull PushNotificationStatus pushNotificationStatus) {
        this(pushNotificationStatus, (j0) null, 2, (DefaultConstructorMarker) null);
    }

    public PushNotificationStatusObserver(@NotNull PushNotificationStatus pushNotificationStatus, @NotNull j0 j0Var) {
        m0 a10 = n0.a(j0Var.plus(v2.b((y1) null, 1, (Object) null)));
        this.f37540a = a10;
        x<PushNotificationStatus> a11 = on.n0.a(pushNotificationStatus);
        this.f37541b = a11;
        this.f37542c = a11;
        this.f37543d = new CopyOnWriteArrayList();
        y1 unused = k.d(a10, (CoroutineContext) null, (o0) null, new a(this, pushNotificationStatus, (d<? super a>) null), 3, (Object) null);
    }

    @NotNull
    public final List<PushNotificationStatusListener> getChangeListeners() {
        return this.f37543d;
    }

    @NotNull
    public final l0<PushNotificationStatus> getPushNotificationStatusFlow() {
        return this.f37542c;
    }

    public final void update(@NotNull PushNotificationStatus pushNotificationStatus) {
        this.f37541b.a(pushNotificationStatus);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PushNotificationStatusObserver(PushNotificationStatus pushNotificationStatus, j0 j0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(pushNotificationStatus, (i10 & 2) != 0 ? c1.c() : j0Var);
    }
}
