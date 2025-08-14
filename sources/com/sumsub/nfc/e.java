package com.sumsub.nfc;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"T", "", "retryCount", "delayBeforeRetryMs", "Lkotlin/Function0;", "action", "a", "(IILkotlin/jvm/functions/Function0;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class e {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.nfc.RunWithRetryKt", f = "RunWithRetry.kt", l = {20}, m = "runWithRetry")
    static final class a<T> extends d {

        /* renamed from: a  reason: collision with root package name */
        int f32684a;

        /* renamed from: b  reason: collision with root package name */
        int f32685b;

        /* renamed from: c  reason: collision with root package name */
        int f32686c;

        /* renamed from: d  reason: collision with root package name */
        Object f32687d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f32688e;

        /* renamed from: f  reason: collision with root package name */
        int f32689f;

        a(kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32688e = obj;
            this.f32689f |= Integer.MIN_VALUE;
            return e.a(0, 0, (Function0) null, this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object a(int r7, int r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<? extends T> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r10) {
        /*
            boolean r0 = r10 instanceof com.sumsub.nfc.e.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.sumsub.nfc.e$a r0 = (com.sumsub.nfc.e.a) r0
            int r1 = r0.f32689f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f32689f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.nfc.e$a r0 = new com.sumsub.nfc.e$a
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.f32688e
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f32689f
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            int r7 = r0.f32686c
            int r8 = r0.f32685b
            int r9 = r0.f32684a
            java.lang.Object r2 = r0.f32687d
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            sk.u.b(r10)
            r10 = r2
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0063
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            sk.u.b(r10)
            r10 = 0
            if (r7 < 0) goto L_0x0069
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = 0
        L_0x0049:
            java.lang.Object r7 = r10.invoke()     // Catch:{ all -> 0x004e }
            return r7
        L_0x004e:
            r2 = move-exception
            if (r7 == r8) goto L_0x0068
            long r4 = (long) r9
            r0.f32687d = r10
            r0.f32684a = r8
            r0.f32685b = r9
            r0.f32686c = r7
            r0.f32689f = r3
            java.lang.Object r2 = ln.w0.a(r4, r0)
            if (r2 != r1) goto L_0x0063
            return r1
        L_0x0063:
            if (r7 == r8) goto L_0x0069
            int r7 = r7 + 1
            goto L_0x0049
        L_0x0068:
            throw r2
        L_0x0069:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Impossible state"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.nfc.e.a(int, int, kotlin.jvm.functions.Function0, kotlin.coroutines.d):java.lang.Object");
    }
}
