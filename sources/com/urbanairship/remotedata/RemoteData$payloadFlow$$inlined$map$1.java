package com.urbanairship.remotedata;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import on.f;
import on.g;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
public final class RemoteData$payloadFlow$$inlined$map$1 implements f<List<? extends RemoteDataPayload>> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f37878a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ RemoteData f37879b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ List f37880c;

    public RemoteData$payloadFlow$$inlined$map$1(f fVar, RemoteData remoteData, List list) {
        this.f37878a = fVar;
        this.f37879b = remoteData;
        this.f37880c = list;
    }

    public Object collect(@NotNull final g gVar, @NotNull d dVar) {
        f fVar = this.f37878a;
        final RemoteData remoteData = this.f37879b;
        final List list = this.f37880c;
        Object collect = fVar.collect(new g() {
            /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x0060 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.urbanairship.remotedata.RemoteData$payloadFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r8
                    com.urbanairship.remotedata.RemoteData$payloadFlow$$inlined$map$1$2$1 r0 = (com.urbanairship.remotedata.RemoteData$payloadFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.f37885r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f37885r = r1
                    goto L_0x0018
                L_0x0013:
                    com.urbanairship.remotedata.RemoteData$payloadFlow$$inlined$map$1$2$1 r0 = new com.urbanairship.remotedata.RemoteData$payloadFlow$$inlined$map$1$2$1
                    r0.<init>(r6, r8)
                L_0x0018:
                    java.lang.Object r8 = r0.f37884q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f37885r
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L_0x003c
                    if (r2 == r4) goto L_0x0034
                    if (r2 != r3) goto L_0x002c
                    sk.u.b(r8)
                    goto L_0x0061
                L_0x002c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x0034:
                    java.lang.Object r7 = r0.f37886s
                    on.g r7 = (on.g) r7
                    sk.u.b(r8)
                    goto L_0x0055
                L_0x003c:
                    sk.u.b(r8)
                    on.g r8 = r5
                    kotlin.Pair r7 = (kotlin.Pair) r7
                    com.urbanairship.remotedata.RemoteData r7 = r2
                    java.util.List r2 = r3
                    r0.f37886s = r8
                    r0.f37885r = r4
                    java.lang.Object r7 = r7.payloads((java.util.List<java.lang.String>) r2, (kotlin.coroutines.d<? super java.util.List<com.urbanairship.remotedata.RemoteDataPayload>>) r0)
                    if (r7 != r1) goto L_0x0052
                    return r1
                L_0x0052:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L_0x0055:
                    r2 = 0
                    r0.f37886s = r2
                    r0.f37885r = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L_0x0061
                    return r1
                L_0x0061:
                    kotlin.Unit r7 = kotlin.Unit.f39065a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData$payloadFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }, dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }
}
