package com.urbanairship.remotedata;

import com.urbanairship.remotedata.RemoteDataProvider;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import on.f;
import on.g;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
public final class RemoteData$refresh$$inlined$filter$2 implements f<List<RemoteDataProvider.RefreshResult>> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f37896a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Set f37897b;

    public RemoteData$refresh$$inlined$filter$2(f fVar, Set set) {
        this.f37896a = fVar;
        this.f37897b = set;
    }

    public Object collect(@NotNull final g gVar, @NotNull d dVar) {
        f fVar = this.f37896a;
        final Set set = this.f37897b;
        Object collect = fVar.collect(new g() {
            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.urbanairship.remotedata.RemoteData$refresh$$inlined$filter$2.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r7
                    com.urbanairship.remotedata.RemoteData$refresh$$inlined$filter$2$2$1 r0 = (com.urbanairship.remotedata.RemoteData$refresh$$inlined$filter$2.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.f37901r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f37901r = r1
                    goto L_0x0018
                L_0x0013:
                    com.urbanairship.remotedata.RemoteData$refresh$$inlined$filter$2$2$1 r0 = new com.urbanairship.remotedata.RemoteData$refresh$$inlined$filter$2$2$1
                    r0.<init>(r5, r7)
                L_0x0018:
                    java.lang.Object r7 = r0.f37900q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f37901r
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r7)
                    goto L_0x0053
                L_0x0029:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x0031:
                    sk.u.b(r7)
                    on.g r7 = r4
                    r2 = r6
                    java.util.List r2 = (java.util.List) r2
                    int r2 = r2.size()
                    java.util.Set r4 = r2
                    int r4 = r4.size()
                    if (r2 != r4) goto L_0x0047
                    r2 = 1
                    goto L_0x0048
                L_0x0047:
                    r2 = 0
                L_0x0048:
                    if (r2 == 0) goto L_0x0053
                    r0.f37901r = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L_0x0053
                    return r1
                L_0x0053:
                    kotlin.Unit r6 = kotlin.Unit.f39065a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData$refresh$$inlined$filter$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }, dVar);
        if (collect == d.f()) {
            return collect;
        }
        return Unit.f39065a;
    }
}
