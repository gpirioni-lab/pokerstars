package com.plaid.link;

import cl.n;
import com.plaid.internal.bc;
import com.plaid.internal.l4;
import com.plaid.internal.s5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.r1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "level", "", "tag", "", "message", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class Plaid$setPlogLevel$1 extends t implements n<Integer, String, String, Unit> {
    public static final Plaid$setPlogLevel$1 INSTANCE = new Plaid$setPlogLevel$1();

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    @f(c = "com.plaid.link.Plaid$setPlogLevel$1$1", f = "Plaid.kt", l = {210}, m = "invokeSuspend")
    /* renamed from: com.plaid.link.Plaid$setPlogLevel$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends l implements Function2<m0, d<? super Unit>, Object> {
        public int label;

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new AnonymousClass1(str2, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x00c4 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r31) {
            /*
                r30 = this;
                r0 = r30
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x001a
                if (r2 != r3) goto L_0x0012
                sk.u.b(r31)
                goto L_0x00c5
            L_0x0012:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x001a:
                sk.u.b(r31)
                com.plaid.internal.wb r2 = com.plaid.link.Plaid.getComponent$link_sdk_release()
                com.plaid.internal.l4 r2 = (com.plaid.internal.l4) r2
                com.plaid.internal.bc r2 = r2.i()
                java.lang.String r15 = r9
                r0.label = r3
                com.plaid.internal.o3 r14 = r2.f21536a
                com.plaid.internal.v3 r2 = r2.f21537b
                r2.getClass()
                java.util.UUID r4 = java.util.UUID.randomUUID()
                r2.f23426f = r4
                java.lang.String r5 = r4.toString()
                r8 = 0
                r9 = 4
                r10 = 0
                java.lang.String r6 = "-"
                java.lang.String r7 = ""
                java.lang.String r16 = kotlin.text.r.L(r5, r6, r7, r8, r9, r10)
                sk.m r4 = r2.f23427g
                java.lang.Object r4 = r4.getValue()
                java.text.SimpleDateFormat r4 = (java.text.SimpleDateFormat) r4
                java.util.Date r5 = new java.util.Date
                r5.<init>()
                java.lang.String r20 = r4.format(r5)
                com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel r26 = com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel.WARNING
                com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions r4 = r2.f23422b
                java.lang.String r27 = r4.getRelease()
                r4 = 2
                java.lang.String r5 = "com.plaid.internal.core.networking.models.NetworkException"
                r10 = 0
                r11 = 0
                boolean r4 = kotlin.text.s.W(r15, r5, r10, r4, r11)
                if (r4 == 0) goto L_0x0080
                java.lang.String r4 = "\n"
                java.lang.String[] r5 = new java.lang.String[]{r4}     // Catch:{ all -> 0x007f }
                r6 = 0
                r7 = 0
                r8 = 6
                r9 = 0
                r4 = r15
                java.util.List r4 = kotlin.text.s.O0(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x007f }
                java.util.List r3 = r4.subList(r10, r3)     // Catch:{ all -> 0x007f }
                goto L_0x0081
            L_0x007f:
            L_0x0080:
                r3 = r11
            L_0x0081:
                com.plaid.internal.s3 r4 = r2.f23423c
                java.lang.String r18 = r4.a()
                com.plaid.internal.core.crashreporting.internal.models.DebugMetaInterface r23 = r2.a()
                com.plaid.internal.core.crashreporting.internal.models.Crash r8 = new com.plaid.internal.core.crashreporting.internal.models.Crash
                r4 = r8
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r5 = 0
                r7 = r14
                r14 = r5
                r6 = r15
                r15 = r5
                r17 = 0
                r19 = 0
                r21 = 0
                r22 = 0
                r24 = 219120(0x357f0, float:3.07053E-40)
                r25 = 0
                r5 = r16
                r28 = r7
                r7 = r20
                r29 = r8
                r8 = r26
                r16 = r27
                r20 = r3
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r3 = r29
                com.plaid.internal.core.crashreporting.internal.models.Crash r2 = r2.a((com.plaid.internal.core.crashreporting.internal.models.Crash) r3)
                r3 = r28
                java.lang.Object r2 = r3.a((com.plaid.internal.core.crashreporting.internal.models.Crash) r2, (kotlin.coroutines.d<? super java.lang.Boolean>) r0)
                if (r2 != r1) goto L_0x00c5
                return r1
            L_0x00c5:
                kotlin.Unit r1 = kotlin.Unit.f39065a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.link.Plaid$setPlogLevel$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public Plaid$setPlogLevel$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(((Number) obj).intValue(), (String) obj2, (String) obj3);
        return Unit.f39065a;
    }

    public final void invoke(int i10, String str, @NotNull final String str2) {
        bc i11 = ((l4) Plaid.getComponent$link_sdk_release()).i();
        if (str == null) {
            str = "";
        }
        i11.a(new s5(str2, m0.f(y.a("tag", str)), i10));
        if (i10 == 6) {
            y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new AnonymousClass1((d<? super AnonymousClass1>) null), 3, (Object) null);
        }
    }
}
