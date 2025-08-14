package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import ln.p;
import org.jetbrains.annotations.NotNull;
import x2.b;

@SuppressLint({"NewApi"})
public class i extends f {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final TopicsManager f6103b;

    @f(c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", f = "TopicsManagerImplCommon.kt", l = {22}, m = "getTopics$suspendImpl")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f6104q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f6105r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ i f6106s;

        /* renamed from: t  reason: collision with root package name */
        int f6107t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i iVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f6106s = iVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f6105r = obj;
            this.f6107t |= Integer.MIN_VALUE;
            return i.e(this.f6106s, (b) null, this);
        }
    }

    public i(@NotNull TopicsManager topicsManager) {
        this.f6103b = topicsManager;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object e(androidx.privacysandbox.ads.adservices.topics.i r4, androidx.privacysandbox.ads.adservices.topics.b r5, kotlin.coroutines.d<? super androidx.privacysandbox.ads.adservices.topics.c> r6) {
        /*
            boolean r0 = r6 instanceof androidx.privacysandbox.ads.adservices.topics.i.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            androidx.privacysandbox.ads.adservices.topics.i$a r0 = (androidx.privacysandbox.ads.adservices.topics.i.a) r0
            int r1 = r0.f6107t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6107t = r1
            goto L_0x0018
        L_0x0013:
            androidx.privacysandbox.ads.adservices.topics.i$a r0 = new androidx.privacysandbox.ads.adservices.topics.i$a
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f6105r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f6107t
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.f6104q
            androidx.privacysandbox.ads.adservices.topics.i r4 = (androidx.privacysandbox.ads.adservices.topics.i) r4
            sk.u.b(r6)
            goto L_0x0047
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            sk.u.b(r6)
            android.adservices.topics.GetTopicsRequest r5 = r4.c(r5)
            r0.f6104q = r4
            r0.f6107t = r3
            java.lang.Object r6 = r4.f(r5, r0)
            if (r6 != r1) goto L_0x0047
            return r1
        L_0x0047:
            android.adservices.topics.GetTopicsResponse r6 = (android.adservices.topics.GetTopicsResponse) r6
            androidx.privacysandbox.ads.adservices.topics.c r4 = r4.d(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.topics.i.e(androidx.privacysandbox.ads.adservices.topics.i, androidx.privacysandbox.ads.adservices.topics.b, kotlin.coroutines.d):java.lang.Object");
    }

    private final Object f(GetTopicsRequest getTopicsRequest, kotlin.coroutines.d<? super GetTopicsResponse> dVar) {
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        this.f6103b.getTopics(getTopicsRequest, new b(), androidx.core.os.p.a(pVar));
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        return z10;
    }

    public Object a(@NotNull b bVar, @NotNull kotlin.coroutines.d<? super c> dVar) {
        return e(this, bVar, dVar);
    }

    @NotNull
    public GetTopicsRequest c(@NotNull b bVar) {
        return new GetTopicsRequest.Builder().setAdsSdkName(bVar.a()).build();
    }

    @NotNull
    public final c d(@NotNull GetTopicsResponse getTopicsResponse) {
        ArrayList arrayList = new ArrayList();
        for (Topic topic : getTopicsResponse.getTopics()) {
            arrayList.add(new e(topic.getTaxonomyVersion(), topic.getModelVersion(), topic.getTopicId()));
        }
        return new c(arrayList);
    }
}
