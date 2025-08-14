package com.sumsub.sns.core.data.source.common;

import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.u;
import com.sumsub.sns.core.data.listener.SNSStateChangedHandler;
import com.sumsub.sns.core.data.model.SNSSDKState;
import com.sumsub.sns.core.data.model.g;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import on.h;
import on.l0;
import on.n0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.y;
import wn.n;

@Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b3\u00104J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\fJ\u0010\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0013\u0010\u0010\u001a\u00020\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0011J#\u0010\u0007\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR$\u0010 \u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0007\u0010\u001e\"\u0004\b\u0007\u0010\u001fR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\"\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0$8\u0016X\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0010\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"Lcom/sumsub/sns/core/data/source/common/c;", "Lcom/sumsub/sns/core/data/source/common/a;", "", "id", "", "force", "Lcom/sumsub/sns/core/data/model/a;", "a", "(Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "applicantId", "language", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "state", "Ljava/util/Locale;", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/b;", "agreement", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/common/b;", "Lcom/sumsub/sns/core/data/source/common/b;", "remote", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "selectedCountry", "Lon/x;", "Lon/x;", "_sdkStateFlow", "Lon/l0;", "d", "Lon/l0;", "()Lon/l0;", "sdkStateFlow", "e", "Lcom/sumsub/sns/core/data/model/a;", "action", "f", "Ljava/util/Map;", "clientIntegrationSettings", "Lzn/a;", "g", "Lzn/a;", "json", "<init>", "(Lcom/sumsub/sns/core/data/source/common/b;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f34293a;

    /* renamed from: b  reason: collision with root package name */
    private String f34294b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final x<SNSSDKState> f34295c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final l0<SNSSDKState> f34296d;

    /* renamed from: e  reason: collision with root package name */
    private com.sumsub.sns.core.data.model.a f34297e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, ? extends Object> f34298f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final zn.a f34299g = u.a();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.data.source.common.RealCommonRepository", f = "RealCommonRepository.kt", l = {33}, m = "getActionById")
    static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34300a;

        /* renamed from: b  reason: collision with root package name */
        Object f34301b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34302c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f34303d;

        /* renamed from: e  reason: collision with root package name */
        int f34304e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c cVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f34303d = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34302c = obj;
            this.f34304e |= Integer.MIN_VALUE;
            return this.f34303d.a((String) null, false, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.a>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.data.source.common.RealCommonRepository", f = "RealCommonRepository.kt", l = {70}, m = "getClientIntegrationSettings")
    static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        Object f34305a;

        /* renamed from: b  reason: collision with root package name */
        Object f34306b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34307c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f34308d;

        /* renamed from: e  reason: collision with root package name */
        int f34309e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c cVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f34308d = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34307c = obj;
            this.f34309e |= Integer.MIN_VALUE;
            return this.f34308d.a((kotlin.coroutines.d<? super Map<String, ? extends Object>>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.data.source.common.RealCommonRepository", f = "RealCommonRepository.kt", l = {76}, m = "postAgreement")
    /* renamed from: com.sumsub.sns.core.data.source.common.c$c  reason: collision with other inner class name */
    static final class C0572c extends d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34310a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34311b;

        /* renamed from: c  reason: collision with root package name */
        int f34312c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0572c(c cVar, kotlin.coroutines.d<? super C0572c> dVar) {
            super(dVar);
            this.f34311b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34310a = obj;
            this.f34312c |= Integer.MIN_VALUE;
            return this.f34311b.a((g) null, (com.sumsub.sns.core.data.model.b) null, (kotlin.coroutines.d<? super g>) this);
        }
    }

    public c(@NotNull b bVar) {
        this.f34293a = bVar;
        x<SNSSDKState> a10 = n0.a(null);
        this.f34295c = a10;
        this.f34296d = h.b(a10);
    }

    public String a() {
        return this.f34294b;
    }

    @NotNull
    /* renamed from: c */
    public l0<SNSSDKState> b() {
        return this.f34296d;
    }

    public void a(String str) {
        this.f34294b = str;
    }

    public Object c(@NotNull kotlin.coroutines.d<? super Locale> dVar) {
        return b0.f33428a.getLocale();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r11, boolean r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.a> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.sumsub.sns.core.data.source.common.c.a
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.sumsub.sns.core.data.source.common.c$a r0 = (com.sumsub.sns.core.data.source.common.c.a) r0
            int r1 = r0.f34304e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34304e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.common.c$a r0 = new com.sumsub.sns.core.data.source.common.c$a
            r0.<init>(r10, r13)
        L_0x0018:
            java.lang.Object r13 = r0.f34302c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34304e
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r11 = r0.f34301b
            com.sumsub.sns.core.data.source.common.c r11 = (com.sumsub.sns.core.data.source.common.c) r11
            java.lang.Object r12 = r0.f34300a
            com.sumsub.sns.core.data.source.common.c r12 = (com.sumsub.sns.core.data.source.common.c) r12
            sk.u.b(r13)
            goto L_0x007b
        L_0x0031:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0039:
            sk.u.b(r13)
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.String r5 = com.sumsub.log.c.a(r10)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r2 = "Trying to get an action("
            r13.append(r2)
            r13.append(r11)
            java.lang.String r2 = "). Force flag is "
            r13.append(r2)
            r13.append(r12)
            java.lang.String r6 = r13.toString()
            r7 = 0
            r8 = 4
            r9 = 0
            wg.a.a(r4, r5, r6, r7, r8, r9)
            com.sumsub.sns.core.data.model.a r13 = r10.f34297e
            if (r13 == 0) goto L_0x006a
            if (r12 == 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r12 = r10
            goto L_0x0083
        L_0x006a:
            com.sumsub.sns.core.data.source.common.b r12 = r10.f34293a
            r0.f34300a = r10
            r0.f34301b = r10
            r0.f34304e = r3
            java.lang.Object r13 = r12.b(r11, r0)
            if (r13 != r1) goto L_0x0079
            return r1
        L_0x0079:
            r11 = r10
            r12 = r11
        L_0x007b:
            com.sumsub.sns.core.data.model.remote.f r13 = (com.sumsub.sns.core.data.model.remote.f) r13
            com.sumsub.sns.core.data.model.a r13 = com.sumsub.sns.core.data.model.remote.g.a((com.sumsub.sns.core.data.model.remote.f) r13)
            r11.f34297e = r13
        L_0x0083:
            com.sumsub.sns.core.data.model.a r11 = r12.f34297e
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.common.c.a(java.lang.String, boolean, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Class<String> cls = String.class;
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.a(aVar, a10, "Set language " + str2 + " for applicant " + str, (Throwable) null, 4, (Object) null);
        zn.a aVar2 = this.f34299g;
        Map l10 = n0.l(y.a(TtmlNode.ATTR_ID, str), y.a("lang", str2));
        bo.d a11 = aVar2.a();
        KTypeProjection.a aVar3 = KTypeProjection.f39176c;
        Object a12 = this.f34293a.a(RequestBody.Companion.create(aVar2.c(n.c(a11, kotlin.jvm.internal.n0.p(Map.class, aVar3.d(kotlin.jvm.internal.n0.n(cls)), aVar3.d(kotlin.jvm.internal.n0.n(cls)))), l10), MediaType.Companion.parse("application/json; charset=utf-8")), (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.response.d>) dVar);
        return a12 == d.f() ? a12 : Unit.f39065a;
    }

    public void a(@NotNull SNSSDKState sNSSDKState) {
        SNSSDKState value = this.f34295c.getValue();
        if (!Intrinsics.a(value, sNSSDKState)) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = com.sumsub.log.c.a(this);
            wg.a.a(aVar, a10, "The SDK state was changed: " + value + " -> " + sNSSDKState, (Throwable) null, 4, (Object) null);
            if (value != null) {
                try {
                    SNSStateChangedHandler stateChangedHandler = b0.f33428a.getStateChangedHandler();
                    if (stateChangedHandler != null) {
                        stateChangedHandler.onStateChanged(value, sNSSDKState);
                    }
                } catch (Exception e10) {
                    com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                    String a11 = com.sumsub.log.c.a(this);
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    aVar2.e(a11, message, e10);
                }
            }
            b0.f33428a.a(sNSSDKState);
            this.f34295c.setValue(sNSSDKState);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.sumsub.sns.core.data.source.common.c.b
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.sumsub.sns.core.data.source.common.c$b r0 = (com.sumsub.sns.core.data.source.common.c.b) r0
            int r1 = r0.f34309e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34309e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.common.c$b r0 = new com.sumsub.sns.core.data.source.common.c$b
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f34307c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34309e
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r1 = r0.f34306b
            com.sumsub.sns.core.data.source.common.c r1 = (com.sumsub.sns.core.data.source.common.c) r1
            java.lang.Object r0 = r0.f34305a
            com.sumsub.sns.core.data.source.common.c r0 = (com.sumsub.sns.core.data.source.common.c) r0
            sk.u.b(r5)
            goto L_0x0051
        L_0x0031:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0039:
            sk.u.b(r5)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r5 = r4.f34298f
            if (r5 != 0) goto L_0x0056
            com.sumsub.sns.core.data.source.common.b r5 = r4.f34293a
            r0.f34305a = r4
            r0.f34306b = r4
            r0.f34309e = r3
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L_0x004f
            return r1
        L_0x004f:
            r0 = r4
            r1 = r0
        L_0x0051:
            java.util.Map r5 = (java.util.Map) r5
            r1.f34298f = r5
            goto L_0x0057
        L_0x0056:
            r0 = r4
        L_0x0057:
            java.util.Map<java.lang.String, ? extends java.lang.Object> r5 = r0.f34298f
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.common.c.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.g r5, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.b r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.core.data.source.common.c.C0572c
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.core.data.source.common.c$c r0 = (com.sumsub.sns.core.data.source.common.c.C0572c) r0
            int r1 = r0.f34312c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34312c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.common.c$c r0 = new com.sumsub.sns.core.data.source.common.c$c
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f34310a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34312c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r7)
            com.sumsub.sns.core.data.source.common.b r7 = r4.f34293a
            java.lang.String r5 = r5.z()
            r0.f34312c = r3
            java.lang.Object r7 = r7.a((java.lang.String) r5, (com.sumsub.sns.core.data.model.b) r6, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.response.d.c.C0561d>) r0)
            if (r7 != r1) goto L_0x0043
            return r1
        L_0x0043:
            com.sumsub.sns.core.data.model.remote.response.d$c$d r7 = (com.sumsub.sns.core.data.model.remote.response.d.c.C0561d) r7
            com.sumsub.sns.core.data.model.g r5 = com.sumsub.sns.core.data.model.remote.response.e.a((com.sumsub.sns.core.data.model.remote.response.d.c.C0561d) r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.common.c.a(com.sumsub.sns.core.data.model.g, com.sumsub.sns.core.data.model.b, kotlin.coroutines.d):java.lang.Object");
    }
}
