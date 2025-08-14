package com.sumsub.sns.domain;

import android.content.Context;
import android.provider.Settings;
import com.sumsub.sns.core.analytics.SdkEvent;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.f0;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.FlowType;
import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\n\rB7\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)B\u0011\b\u0016\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b(\u0010,J\b\u0010\u0005\u001a\u00020\u0004H\u0002J+\u0010\n\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\r\u0010\"R\u001b\u0010%\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u0011\u0010\"\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lcom/sumsub/sns/domain/f;", "Lcom/sumsub/sns/core/domain/base/b;", "Lcom/sumsub/sns/domain/f$b;", "Lcom/sumsub/sns/domain/f$a;", "", "d", "params", "Lcom/sumsub/sns/core/domain/model/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Lcom/sumsub/sns/domain/f$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/content/Context;", "b", "Landroid/content/Context;", "context", "Lcom/sumsub/sns/core/data/source/settings/b;", "c", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/log/a;", "Lcom/sumsub/sns/core/data/source/log/a;", "logRepository", "Lcom/sumsub/sns/core/data/source/analythic/a;", "e", "Lcom/sumsub/sns/core/data/source/analythic/a;", "analyticRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "f", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "", "g", "Lsk/m;", "()Z", "isRooted1", "h", "isRooted2", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Landroid/content/Context;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/log/a;Lcom/sumsub/sns/core/data/source/analythic/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "Lcom/sumsub/sns/core/a;", "serviceLocator", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class f extends com.sumsub.sns.core.domain.base.b<b, a> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Context f34878b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.settings.b f34879c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.log.a f34880d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.analythic.a f34881e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.dynamic.b f34882f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final m f34883g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final m f34884h;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/domain/f$a;", "", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/domain/f$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/e;", "a", "Lcom/sumsub/sns/core/data/model/e;", "c", "()Lcom/sumsub/sns/core/data/model/e;", "config", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "d", "()Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "<init>", "(Lcom/sumsub/sns/core/data/model/e;Lcom/sumsub/sns/core/data/source/dynamic/b$c;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final com.sumsub.sns.core.data.model.e f34885a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final b.c f34886b;

        public b(@NotNull com.sumsub.sns.core.data.model.e eVar, @NotNull b.c cVar) {
            this.f34885a = eVar;
            this.f34886b = cVar;
        }

        @NotNull
        public final com.sumsub.sns.core.data.model.e c() {
            return this.f34885a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f34885a, bVar.f34885a) && Intrinsics.a(this.f34886b, bVar.f34886b);
        }

        public int hashCode() {
            return (this.f34885a.hashCode() * 31) + this.f34886b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(config=" + this.f34885a + ", strings=" + this.f34886b + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f34887a;

        static {
            int[] iArr = new int[FlowType.values().length];
            iArr[FlowType.Standalone.ordinal()] = 1;
            iArr[FlowType.Module.ordinal()] = 2;
            iArr[FlowType.Actions.ordinal()] = 3;
            f34887a = iArr;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f34888a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(f fVar) {
            super(0);
            this.f34888a = fVar;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke() {
            return Boolean.valueOf(new f0(this.f34888a.f34878b).b());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f34889a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(f fVar) {
            super(0);
            this.f34889a = fVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
            if (r0 != false) goto L_0x0025;
         */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r3 = this;
                com.sumsub.sns.core.common.f r0 = new com.sumsub.sns.core.common.f
                r0.<init>()
                com.sumsub.sns.core.common.g0 r1 = new com.sumsub.sns.core.common.g0
                com.sumsub.sns.domain.f r2 = r3.f34889a
                android.content.Context r2 = r2.f34878b
                r1.<init>(r2, r0)
                boolean r1 = r1.f()
                r2 = 0
                if (r1 != 0) goto L_0x0025
                java.lang.Boolean r0 = r0.f()
                if (r0 == 0) goto L_0x0022
                boolean r0 = r0.booleanValue()
                goto L_0x0023
            L_0x0022:
                r0 = 0
            L_0x0023:
                if (r0 == 0) goto L_0x0026
            L_0x0025:
                r2 = 1
            L_0x0026:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.f.e.invoke():java.lang.Boolean");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.domain.PrepareSDKUseCase", f = "PrepareSDKUseCase.kt", l = {72, 82, 99, 112, 119, 122, 156}, m = "run")
    /* renamed from: com.sumsub.sns.domain.f$f  reason: collision with other inner class name */
    static final class C0587f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34890a;

        /* renamed from: b  reason: collision with root package name */
        Object f34891b;

        /* renamed from: c  reason: collision with root package name */
        Object f34892c;

        /* renamed from: d  reason: collision with root package name */
        Object f34893d;

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f34894e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ f f34895f;

        /* renamed from: g  reason: collision with root package name */
        int f34896g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0587f(f fVar, kotlin.coroutines.d<? super C0587f> dVar) {
            super(dVar);
            this.f34895f = fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34894e = obj;
            this.f34896g |= Integer.MIN_VALUE;
            return this.f34895f.b((a) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/DocumentType;", "it", "", "a", "(Lcom/sumsub/sns/core/data/model/DocumentType;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
    static final class g extends t implements Function1<DocumentType, CharSequence> {

        /* renamed from: a  reason: collision with root package name */
        public static final g f34897a = new g();

        g() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull DocumentType documentType) {
            return documentType.c();
        }
    }

    public f(@NotNull Context context, @NotNull com.sumsub.sns.core.data.source.common.a aVar, @NotNull com.sumsub.sns.core.data.source.settings.b bVar, @NotNull com.sumsub.sns.core.data.source.log.a aVar2, @NotNull com.sumsub.sns.core.data.source.analythic.a aVar3, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar2) {
        super(aVar);
        this.f34878b = context;
        this.f34879c = bVar;
        this.f34880d = aVar2;
        this.f34881e = aVar3;
        this.f34882f = bVar2;
        this.f34883g = o.a(new d(this));
        this.f34884h = o.a(new e(this));
    }

    private final boolean c() {
        return ((Boolean) this.f34884h.getValue()).booleanValue();
    }

    private final void d() {
        boolean z10;
        boolean z11;
        if (b() || c()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (Settings.System.getInt(this.f34878b.getContentResolver(), "always_finish_activities", 0) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(SdkEvent.Init).a((Map<String, ? extends Object>) n0.m(y.a("isDKAEnabled", Boolean.valueOf(z11)), y.a("isRooted", Boolean.valueOf(z10)), y.a("isVideoIdentAvailable", Boolean.valueOf(b0.f33428a.isModuleAvailable("com.sumsub.sns.videoident.SNSVideoIdent"))))), false, 1, (Object) null);
    }

    private final boolean b() {
        return ((Boolean) this.f34883g.getValue()).booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0276, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0277, code lost:
        r4 = (com.sumsub.sns.core.data.source.dynamic.b.c) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0280, code lost:
        if (com.sumsub.sns.core.common.b0.f33428a.getSupportItems() != null) goto L_0x03a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0282, code lost:
        r0 = r10.a();
        r2.f34890a = r10;
        r2.f34891b = r9;
        r2.f34892c = r5;
        r2.f34893d = r4;
        r2.f34896g = 6;
        r0 = r0.a((kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0295, code lost:
        if (r0 != r3) goto L_0x0298;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0297, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0298, code lost:
        r0 = (java.util.Map) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x029a, code lost:
        if (r0 == null) goto L_0x0346;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x029c, code lost:
        r6 = kotlin.text.s.N0("supportEmail", new char[]{(char) 47}, false, 0, 6, (java.lang.Object) null);
        r7 = new kotlin.jvm.internal.m0();
        r7.f39149a = r0;
        r0 = hl.m.r(0, r6.size() - 1).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02ca, code lost:
        if (r0.hasNext() == false) goto L_0x0331;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x02cc, code lost:
        r11 = ((java.util.Map) r7.f39149a).get(r6.get(((kotlin.collections.h0) r0).nextInt()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02e1, code lost:
        if ((r11 instanceof java.util.Map) == false) goto L_0x02e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x02e3, code lost:
        r11 = (java.util.Map) r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x02e6, code lost:
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x02e7, code lost:
        if (r11 == null) goto L_0x0347;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x02e9, code lost:
        r12 = new java.util.ArrayList();
        r11 = r11.entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x02fa, code lost:
        if (r11.hasNext() == false) goto L_0x0327;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x02fc, code lost:
        r13 = (java.util.Map.Entry) r11.next();
        r14 = r13.getKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0308, code lost:
        if ((r14 instanceof java.lang.String) != false) goto L_0x030b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x030a, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x030b, code lost:
        r14 = (java.lang.String) r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x030d, code lost:
        if (r14 != null) goto L_0x0310;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0310, code lost:
        r13 = r13.getValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0316, code lost:
        if ((r13 instanceof java.lang.Object) != false) goto L_0x0319;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0318, code lost:
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0319, code lost:
        if (r13 != null) goto L_0x031d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x031b, code lost:
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x031d, code lost:
        r13 = sk.y.a(r14, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0321, code lost:
        if (r13 == null) goto L_0x02f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0323, code lost:
        r12.add(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0327, code lost:
        r11 = kotlin.collections.n0.t(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x032b, code lost:
        if (r11 != null) goto L_0x032e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x032e, code lost:
        r7.f39149a = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0331, code lost:
        r0 = ((java.util.Map) r7.f39149a).get(kotlin.collections.z.v0(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x033f, code lost:
        if ((r0 instanceof java.lang.String) != false) goto L_0x0342;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0341, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0342, code lost:
        r15 = (java.lang.String) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0347, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0348, code lost:
        r0 = com.sumsub.sns.core.common.b0.f33428a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x034a, code lost:
        if (r15 == null) goto L_0x0355;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0350, code lost:
        if (kotlin.text.r.E(r15) == false) goto L_0x0353;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0353, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0355, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0356, code lost:
        if (r6 == false) goto L_0x037e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0358, code lost:
        r16 = new com.sumsub.sns.core.data.model.SNSSupportItem(r4.a("sns_support_URL_title"), r4.a("sns_support_URL_description"), com.sumsub.sns.core.data.model.SNSSupportItem.Type.Url, "https://support.sumsub.com/hc/", (android.graphics.drawable.Drawable) null, com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.MAIL.getImageName(), (kotlin.jvm.functions.Function1) null, 80, (kotlin.jvm.internal.DefaultConstructorMarker) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x037e, code lost:
        r11 = new com.sumsub.sns.core.data.model.SNSSupportItem(r4.a("sns_support_EMAIL_title"), r4.a("sns_support_EMAIL_description"), com.sumsub.sns.core.data.model.SNSSupportItem.Type.Email, r15, (android.graphics.drawable.Drawable) null, com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.MAIL.getImageName(), (kotlin.jvm.functions.Function1) null, 80, (kotlin.jvm.internal.DefaultConstructorMarker) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x03a0, code lost:
        r0.setSupportItems(kotlin.collections.q.e(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03a7, code lost:
        r9.a(r5.r());
        r10.f34879c.c(r5.r());
        r10.a().a((com.sumsub.sns.core.data.model.SNSSDKState) com.sumsub.sns.core.data.model.SNSSDKState.Ready.INSTANCE);
        wg.a.a(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(r10), "SDK got the following data: Config is " + r5 + ", Flow type is " + r5.x(), (java.lang.Throwable) null, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03f5, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x03fe, code lost:
        throw new com.sumsub.sns.core.data.model.SNSApplicantNotFoundException((java.lang.String) null, 1, (kotlin.jvm.internal.DefaultConstructorMarker) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:?, code lost:
        return new com.sumsub.sns.core.domain.model.a.b(new com.sumsub.sns.domain.f.b(r5, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0065, code lost:
        r5 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r0 = (com.sumsub.sns.core.data.model.e) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ec, code lost:
        if (r0.r().length() != 0) goto L_0x00f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ee, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f0, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00f1, code lost:
        if (r10 != false) goto L_0x03f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f3, code lost:
        r10 = r0.y();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00f7, code lost:
        if (r10 == null) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f9, code lost:
        com.sumsub.sns.core.analytics.b.f33346a.a(com.sumsub.sns.core.analytics.GlobalStatePayload.IdDocSetType, r10);
        r10 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0102, code lost:
        r10 = com.sumsub.sns.domain.f.c.f34887a[r0.x().ordinal()];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x010f, code lost:
        if (r10 == 1) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0111, code lost:
        if (r10 == 2) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0113, code lost:
        if (r10 != 3) goto L_0x0135;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0115, code lost:
        r5 = r9.a();
        r10 = r0.p();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011d, code lost:
        if (r10 != null) goto L_0x0121;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x011f, code lost:
        r10 = "<unknown>";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0121, code lost:
        r2.f34890a = r9;
        r2.f34891b = r4;
        r2.f34892c = r0;
        r2.f34896g = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x012e, code lost:
        if (r5.a(r10, true, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.a>) r2) != r3) goto L_0x0131;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0130, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0131, code lost:
        r5 = r4;
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014f, code lost:
        throw new java.lang.IllegalArgumentException("Unknown flow type " + r0.x());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0150, code lost:
        r10 = r9.f34882f;
        r12 = r0.r();
        r2.f34890a = r9;
        r2.f34891b = r4;
        r2.f34892c = r0;
        r2.f34896g = 2;
        r10 = r10.a(r12, true, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0162, code lost:
        if (r10 != r3) goto L_0x0165;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0164, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0165, code lost:
        r27 = r4;
        r4 = r0;
        r0 = r10;
        r10 = r9;
        r9 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        r0 = (com.sumsub.sns.core.data.model.g) r0;
        r11 = r0.H().l();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0176, code lost:
        if (r11 == null) goto L_0x0182;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0178, code lost:
        com.sumsub.sns.core.analytics.b.f33346a.a(com.sumsub.sns.core.analytics.GlobalStatePayload.LevelName, r11);
        r11 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0182, code lost:
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0183, code lost:
        if (r11 != null) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0185, code lost:
        com.sumsub.sns.core.analytics.b.f33346a.a(com.sumsub.sns.core.analytics.GlobalStatePayload.LevelName);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x018c, code lost:
        r11 = r0.A();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0190, code lost:
        if (r11 == null) goto L_0x01a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0192, code lost:
        r11 = r11.o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0196, code lost:
        if (r11 == null) goto L_0x01a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0198, code lost:
        com.sumsub.sns.core.analytics.b.f33346a.a(com.sumsub.sns.core.analytics.GlobalStatePayload.Country, r11);
        r11 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01a2, code lost:
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01a3, code lost:
        if (r11 != null) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01a5, code lost:
        com.sumsub.sns.core.analytics.b.f33346a.a(com.sumsub.sns.core.analytics.GlobalStatePayload.Country);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01ac, code lost:
        r11 = r0.G().g();
        r12 = new java.util.ArrayList();
        r11 = r11.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01c1, code lost:
        if (r11.hasNext() == false) goto L_0x01dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01c3, code lost:
        r13 = ((com.sumsub.sns.core.data.model.g.c.a) r11.next()).m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01d2, code lost:
        if ((!r13.l()) == false) goto L_0x01d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01d5, code lost:
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01d6, code lost:
        if (r13 == null) goto L_0x01bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01d8, code lost:
        r12.add(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01dc, code lost:
        r10.f34879c.b(r0.x());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01ea, code lost:
        if ((!r12.isEmpty()) == false) goto L_0x0265;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01ec, code lost:
        r0 = r10.f34879c.d();
        r11 = r10.f34880d;
        r15 = com.sumsub.sns.core.data.model.LogType.Warn;
        r13 = new java.lang.StringBuilder();
        r13.append("Unknown idDocSetType type: ");
        r6 = r13;
        r7 = r15;
        r6.append(kotlin.collections.z.r0(r12, (java.lang.CharSequence) null, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, com.sumsub.sns.domain.f.g.f34897a, 31, (java.lang.Object) null));
        new com.sumsub.sns.core.data.model.LogParams((java.lang.String) null, "", (java.lang.String) null, "PrepareSDKUseCase.kt", r0, r6.toString(), (java.lang.String) null, "", 65, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        r2.f34890a = r10;
        r2.f34891b = r9;
        r2.f34892c = r4;
        r2.f34896g = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x025e, code lost:
        if (r11.a(r7, r8, r2) != r3) goto L_0x0261;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0260, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0261, code lost:
        r5 = r9;
        r9 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0263, code lost:
        r10 = r9;
        r9 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0265, code lost:
        r0 = r10.f34882f;
        r2.f34890a = r10;
        r2.f34891b = r9;
        r2.f34892c = r4;
        r2.f34896g = 5;
        r0 = r0.a(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0274, code lost:
        if (r0 != r3) goto L_0x0065;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:12:0x0048, B:30:0x008d] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d A[ExcHandler: Exception (e java.lang.Exception), PHI: r10 
      PHI: (r10v35 com.sumsub.sns.domain.f) = (r10v8 com.sumsub.sns.domain.f), (r10v30 com.sumsub.sns.domain.f), (r10v30 com.sumsub.sns.domain.f), (r10v37 com.sumsub.sns.domain.f), (r10v37 com.sumsub.sns.domain.f) binds: [B:67:0x016c, B:30:0x008d, B:31:?, B:12:0x0048, B:13:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:12:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0405  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0412  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull com.sumsub.sns.domain.f.a r29, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.domain.model.a<? extends java.lang.Exception, com.sumsub.sns.domain.f.b>> r30) {
        /*
            r28 = this;
            r1 = r28
            r0 = r30
            boolean r2 = r0 instanceof com.sumsub.sns.domain.f.C0587f
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.sumsub.sns.domain.f$f r2 = (com.sumsub.sns.domain.f.C0587f) r2
            int r3 = r2.f34896g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f34896g = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.domain.f$f r2 = new com.sumsub.sns.domain.f$f
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.f34894e
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f34896g
            r5 = 3
            r6 = 0
            r7 = 1
            r8 = 0
            switch(r4) {
                case 0: goto L_0x009e;
                case 1: goto L_0x0092;
                case 2: goto L_0x0081;
                case 3: goto L_0x0070;
                case 4: goto L_0x0070;
                case 5: goto L_0x0054;
                case 6: goto L_0x0038;
                case 7: goto L_0x0033;
                default: goto L_0x002b;
            }
        L_0x002b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0033:
            sk.u.b(r0)
            goto L_0x0439
        L_0x0038:
            java.lang.Object r4 = r2.f34893d
            com.sumsub.sns.core.data.source.dynamic.b$c r4 = (com.sumsub.sns.core.data.source.dynamic.b.c) r4
            java.lang.Object r5 = r2.f34892c
            com.sumsub.sns.core.data.model.e r5 = (com.sumsub.sns.core.data.model.e) r5
            java.lang.Object r9 = r2.f34891b
            com.sumsub.sns.core.common.v r9 = (com.sumsub.sns.core.common.v) r9
            java.lang.Object r10 = r2.f34890a
            com.sumsub.sns.domain.f r10 = (com.sumsub.sns.domain.f) r10
            sk.u.b(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x0050, Exception -> 0x004d }
            goto L_0x0298
        L_0x004d:
            r0 = move-exception
            goto L_0x0401
        L_0x0050:
            r0 = move-exception
            r4 = r8
            goto L_0x0427
        L_0x0054:
            java.lang.Object r4 = r2.f34892c
            com.sumsub.sns.core.data.model.e r4 = (com.sumsub.sns.core.data.model.e) r4
            java.lang.Object r5 = r2.f34891b
            com.sumsub.sns.core.common.v r5 = (com.sumsub.sns.core.common.v) r5
            java.lang.Object r9 = r2.f34890a
            com.sumsub.sns.domain.f r9 = (com.sumsub.sns.domain.f) r9
            sk.u.b(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r10 = r9
            r9 = r5
        L_0x0065:
            r5 = r4
            goto L_0x0277
        L_0x0068:
            r0 = move-exception
            r10 = r9
            goto L_0x0401
        L_0x006c:
            r0 = move-exception
            r10 = r9
            goto L_0x0426
        L_0x0070:
            java.lang.Object r4 = r2.f34892c
            com.sumsub.sns.core.data.model.e r4 = (com.sumsub.sns.core.data.model.e) r4
            java.lang.Object r5 = r2.f34891b
            com.sumsub.sns.core.common.v r5 = (com.sumsub.sns.core.common.v) r5
            java.lang.Object r9 = r2.f34890a
            com.sumsub.sns.domain.f r9 = (com.sumsub.sns.domain.f) r9
            sk.u.b(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            goto L_0x0263
        L_0x0081:
            java.lang.Object r4 = r2.f34892c
            com.sumsub.sns.core.data.model.e r4 = (com.sumsub.sns.core.data.model.e) r4
            java.lang.Object r9 = r2.f34891b
            com.sumsub.sns.core.common.v r9 = (com.sumsub.sns.core.common.v) r9
            java.lang.Object r10 = r2.f34890a
            com.sumsub.sns.domain.f r10 = (com.sumsub.sns.domain.f) r10
            sk.u.b(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x016c
        L_0x0092:
            java.lang.Object r4 = r2.f34891b
            com.sumsub.sns.core.common.v r4 = (com.sumsub.sns.core.common.v) r4
            java.lang.Object r9 = r2.f34890a
            com.sumsub.sns.domain.f r9 = (com.sumsub.sns.domain.f) r9
            sk.u.b(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            goto L_0x00e2
        L_0x009e:
            sk.u.b(r0)
            com.sumsub.sns.core.analytics.b r0 = com.sumsub.sns.core.analytics.b.f33346a     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            com.sumsub.sns.core.data.source.analythic.a r4 = r1.f34881e     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r0.a((com.sumsub.sns.core.data.source.analythic.a) r4)     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r0.c()     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r28.d()     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            com.sumsub.sns.core.common.v r0 = new com.sumsub.sns.core.common.v     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            com.sumsub.sns.core.data.source.log.a r10 = r1.f34880d     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            java.lang.String r11 = "<UNKNOWN>"
            android.content.Context r4 = r1.f34878b     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            java.io.File r12 = r4.getCacheDir()     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r13 = 0
            r14 = 8
            r15 = 0
            r9 = r0
            r9.<init>(r10, r11, r12, r13, r14, r15)     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            com.sumsub.log.a r9 = com.sumsub.log.a.f32454a     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            com.sumsub.log.LoggerType r10 = com.sumsub.log.LoggerType.KIBANA     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r12 = 0
            r13 = 4
            r14 = 0
            r11 = r0
            com.sumsub.log.a.a(r9, r10, r11, r12, r13, r14)     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            com.sumsub.sns.core.data.source.dynamic.b r4 = r1.f34882f     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r2.f34890a = r1     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r2.f34891b = r0     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            r2.f34896g = r7     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            java.lang.Object r4 = ih.a.b(r4, r6, r2, r7, r8)     // Catch:{ SNSApplicantNotFoundException -> 0x0424, Exception -> 0x03ff }
            if (r4 != r3) goto L_0x00dc
            return r3
        L_0x00dc:
            r9 = r1
            r27 = r4
            r4 = r0
            r0 = r27
        L_0x00e2:
            com.sumsub.sns.core.data.model.e r0 = (com.sumsub.sns.core.data.model.e) r0     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.String r10 = r0.r()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            int r10 = r10.length()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            if (r10 != 0) goto L_0x00f0
            r10 = 1
            goto L_0x00f1
        L_0x00f0:
            r10 = 0
        L_0x00f1:
            if (r10 != 0) goto L_0x03f7
            java.lang.String r10 = r0.y()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            if (r10 == 0) goto L_0x0102
            com.sumsub.sns.core.analytics.b r11 = com.sumsub.sns.core.analytics.b.f33346a     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            com.sumsub.sns.core.analytics.GlobalStatePayload r12 = com.sumsub.sns.core.analytics.GlobalStatePayload.IdDocSetType     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r11.a((com.sumsub.sns.core.analytics.GlobalStatePayload) r12, (java.lang.String) r10)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            kotlin.Unit r10 = kotlin.Unit.f39065a     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
        L_0x0102:
            com.sumsub.sns.core.data.model.FlowType r10 = r0.x()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            int[] r11 = com.sumsub.sns.domain.f.c.f34887a     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            int r10 = r10.ordinal()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r10 = r11[r10]     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r11 = 2
            if (r10 == r7) goto L_0x0150
            if (r10 == r11) goto L_0x0150
            if (r10 != r5) goto L_0x0135
            com.sumsub.sns.core.data.source.common.a r5 = r9.a()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.String r10 = r0.p()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            if (r10 != 0) goto L_0x0121
            java.lang.String r10 = "<unknown>"
        L_0x0121:
            r2.f34890a = r9     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r2.f34891b = r4     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r2.f34892c = r0     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r11 = 4
            r2.f34896g = r11     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.Object r5 = r5.a((java.lang.String) r10, (boolean) r7, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.a>) r2)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            if (r5 != r3) goto L_0x0131
            return r3
        L_0x0131:
            r5 = r4
            r4 = r0
            goto L_0x0263
        L_0x0135:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r5.<init>()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.String r6 = "Unknown flow type "
            r5.append(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            com.sumsub.sns.core.data.model.FlowType r0 = r0.x()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r5.append(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.String r0 = r5.toString()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r4.<init>(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            throw r4     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
        L_0x0150:
            com.sumsub.sns.core.data.source.dynamic.b r10 = r9.f34882f     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.String r12 = r0.r()     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r2.f34890a = r9     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r2.f34891b = r4     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r2.f34892c = r0     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r2.f34896g = r11     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            java.lang.Object r10 = r10.a(r12, r7, r2)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            if (r10 != r3) goto L_0x0165
            return r3
        L_0x0165:
            r27 = r4
            r4 = r0
            r0 = r10
            r10 = r9
            r9 = r27
        L_0x016c:
            com.sumsub.sns.core.data.model.g r0 = (com.sumsub.sns.core.data.model.g) r0     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.g$d r11 = r0.H()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r11 = r11.l()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r11 == 0) goto L_0x0182
            com.sumsub.sns.core.analytics.b r12 = com.sumsub.sns.core.analytics.b.f33346a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.analytics.GlobalStatePayload r13 = com.sumsub.sns.core.analytics.GlobalStatePayload.LevelName     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r12.a((com.sumsub.sns.core.analytics.GlobalStatePayload) r13, (java.lang.String) r11)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            kotlin.Unit r11 = kotlin.Unit.f39065a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x0183
        L_0x0182:
            r11 = r8
        L_0x0183:
            if (r11 != 0) goto L_0x018c
            com.sumsub.sns.core.analytics.b r11 = com.sumsub.sns.core.analytics.b.f33346a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.analytics.GlobalStatePayload r12 = com.sumsub.sns.core.analytics.GlobalStatePayload.LevelName     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r11.a((com.sumsub.sns.core.analytics.GlobalStatePayload) r12)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x018c:
            com.sumsub.sns.core.data.model.g$a r11 = r0.A()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r11 == 0) goto L_0x01a2
            java.lang.String r11 = r11.o()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r11 == 0) goto L_0x01a2
            com.sumsub.sns.core.analytics.b r12 = com.sumsub.sns.core.analytics.b.f33346a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.analytics.GlobalStatePayload r13 = com.sumsub.sns.core.analytics.GlobalStatePayload.Country     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r12.a((com.sumsub.sns.core.analytics.GlobalStatePayload) r13, (java.lang.String) r11)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            kotlin.Unit r11 = kotlin.Unit.f39065a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x01a3
        L_0x01a2:
            r11 = r8
        L_0x01a3:
            if (r11 != 0) goto L_0x01ac
            com.sumsub.sns.core.analytics.b r11 = com.sumsub.sns.core.analytics.b.f33346a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.analytics.GlobalStatePayload r12 = com.sumsub.sns.core.analytics.GlobalStatePayload.Country     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r11.a((com.sumsub.sns.core.analytics.GlobalStatePayload) r12)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x01ac:
            com.sumsub.sns.core.data.model.g$c r11 = r0.G()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.List r11 = r11.g()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r12.<init>()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x01bd:
            boolean r13 = r11.hasNext()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r13 == 0) goto L_0x01dc
            java.lang.Object r13 = r11.next()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.g$c$a r13 = (com.sumsub.sns.core.data.model.g.c.a) r13     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.DocumentType r13 = r13.m()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            boolean r14 = r13.l()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r14 = r14 ^ r7
            if (r14 == 0) goto L_0x01d5
            goto L_0x01d6
        L_0x01d5:
            r13 = r8
        L_0x01d6:
            if (r13 == 0) goto L_0x01bd
            r12.add(r13)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x01bd
        L_0x01dc:
            com.sumsub.sns.core.data.source.settings.b r11 = r10.f34879c     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r0 = r0.x()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r11.b(r0)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            boolean r0 = r12.isEmpty()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x0265
            com.sumsub.sns.core.data.source.settings.b r0 = r10.f34879c     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r0 = r0.d()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.source.log.a r11 = r10.f34880d     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.LogType r15 = com.sumsub.sns.core.data.model.LogType.Warn     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.LogParams r14 = new com.sumsub.sns.core.data.model.LogParams     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r21 = 0
            java.lang.String r22 = ""
            r23 = 0
            java.lang.String r24 = "PrepareSDKUseCase.kt"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r13.<init>()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r8 = "Unknown idDocSetType type: "
            r13.append(r8)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r8 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            com.sumsub.sns.domain.f$g r20 = com.sumsub.sns.domain.f.g.f34897a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r25 = 31
            r26 = 0
            r6 = r13
            r13 = r8
            r8 = r14
            r14 = r16
            r7 = r15
            r15 = r17
            r16 = r18
            r17 = r19
            r18 = r20
            r19 = r25
            r20 = r26
            java.lang.String r12 = kotlin.collections.z.r0(r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r6.append(r12)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r19 = r6.toString()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r20 = 0
            java.lang.String r6 = ""
            r12 = 65
            r25 = 0
            r13 = r8
            r14 = r21
            r15 = r22
            r16 = r23
            r17 = r24
            r18 = r0
            r21 = r6
            r22 = r12
            r23 = r25
            r13.<init>((java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (java.lang.String) r17, (java.lang.String) r18, (java.lang.String) r19, (java.lang.String) r20, (java.lang.String) r21, (int) r22, (kotlin.jvm.internal.DefaultConstructorMarker) r23)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34890a = r10     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34891b = r9     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34892c = r4     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34896g = r5     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r0 = r11.a(r7, r8, r2)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r0 != r3) goto L_0x0261
            return r3
        L_0x0261:
            r5 = r9
            r9 = r10
        L_0x0263:
            r10 = r9
            r9 = r5
        L_0x0265:
            com.sumsub.sns.core.data.source.dynamic.b r0 = r10.f34882f     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34890a = r10     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34891b = r9     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34892c = r4     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r5 = 5
            r2.f34896g = r5     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r0 = r0.a(r2)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r0 != r3) goto L_0x0065
            return r3
        L_0x0277:
            r4 = r0
            com.sumsub.sns.core.data.source.dynamic.b$c r4 = (com.sumsub.sns.core.data.source.dynamic.b.c) r4     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.common.b0 r0 = com.sumsub.sns.core.common.b0.f33428a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.List r0 = r0.getSupportItems()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r0 != 0) goto L_0x03a7
            com.sumsub.sns.core.data.source.common.a r0 = r10.a()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34890a = r10     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34891b = r9     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34892c = r5     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r2.f34893d = r4     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r6 = 6
            r2.f34896g = r6     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r0 = r0.a((kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>) r2)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r0 != r3) goto L_0x0298
            return r3
        L_0x0298:
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r0 == 0) goto L_0x0346
            java.lang.String r11 = "supportEmail"
            r6 = 47
            r7 = 1
            char[] r12 = new char[r7]     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            char r6 = (char) r6     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r7 = 0
            r12[r7] = r6     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r13 = 0
            r14 = 0
            r15 = 6
            r16 = 0
            java.util.List r6 = kotlin.text.s.N0(r11, r12, r13, r14, r15, r16)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r7.<init>()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r7.f39149a = r0     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            int r0 = r6.size()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r8 = 1
            int r0 = r0 - r8
            r8 = 0
            kotlin.ranges.IntRange r0 = hl.m.r(r8, r0)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x02c6:
            boolean r11 = r0.hasNext()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r11 == 0) goto L_0x0331
            r11 = r0
            kotlin.collections.h0 r11 = (kotlin.collections.h0) r11     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            int r11 = r11.nextInt()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            T r12 = r7.f39149a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Map r12 = (java.util.Map) r12     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r11 = r6.get(r11)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r11 = r12.get(r11)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            boolean r12 = r11 instanceof java.util.Map     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r12 == 0) goto L_0x02e6
            java.util.Map r11 = (java.util.Map) r11     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x02e7
        L_0x02e6:
            r11 = 0
        L_0x02e7:
            if (r11 == 0) goto L_0x0347
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r12.<init>()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Set r11 = r11.entrySet()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x02f6:
            boolean r13 = r11.hasNext()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r13 == 0) goto L_0x0327
            java.lang.Object r13 = r11.next()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r14 = r13.getKey()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            boolean r15 = r14 instanceof java.lang.String     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r15 != 0) goto L_0x030b
            r14 = 0
        L_0x030b:
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r14 != 0) goto L_0x0310
            goto L_0x031b
        L_0x0310:
            java.lang.Object r13 = r13.getValue()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            boolean r15 = r13 instanceof java.lang.Object     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r15 != 0) goto L_0x0319
            r13 = 0
        L_0x0319:
            if (r13 != 0) goto L_0x031d
        L_0x031b:
            r13 = 0
            goto L_0x0321
        L_0x031d:
            kotlin.Pair r13 = sk.y.a(r14, r13)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x0321:
            if (r13 == 0) goto L_0x02f6
            r12.add(r13)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x02f6
        L_0x0327:
            java.util.Map r11 = kotlin.collections.n0.t(r12)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r11 != 0) goto L_0x032e
            goto L_0x0347
        L_0x032e:
            r7.f39149a = r11     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x02c6
        L_0x0331:
            T r0 = r7.f39149a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r6 = kotlin.collections.z.v0(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            boolean r6 = r0 instanceof java.lang.String     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r6 != 0) goto L_0x0342
            r0 = 0
        L_0x0342:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r15 = r0
            goto L_0x0348
        L_0x0346:
            r8 = 0
        L_0x0347:
            r15 = 0
        L_0x0348:
            com.sumsub.sns.core.common.b0 r0 = com.sumsub.sns.core.common.b0.f33428a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r15 == 0) goto L_0x0355
            boolean r6 = kotlin.text.r.E(r15)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            if (r6 == 0) goto L_0x0353
            goto L_0x0355
        L_0x0353:
            r6 = 0
            goto L_0x0356
        L_0x0355:
            r6 = 1
        L_0x0356:
            if (r6 == 0) goto L_0x037e
            com.sumsub.sns.core.data.model.SNSSupportItem r6 = new com.sumsub.sns.core.data.model.SNSSupportItem     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r7 = "sns_support_URL_title"
            java.lang.String r17 = r4.a((java.lang.String) r7)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r7 = "sns_support_URL_description"
            java.lang.String r18 = r4.a((java.lang.String) r7)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.SNSSupportItem$Type r19 = com.sumsub.sns.core.data.model.SNSSupportItem.Type.Url     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r20 = "https://support.sumsub.com/hc/"
            r21 = 0
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r7 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.MAIL     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r22 = r7.getImageName()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r23 = 0
            r24 = 80
            r25 = 0
            r16 = r6
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x03a0
        L_0x037e:
            com.sumsub.sns.core.data.model.SNSSupportItem r6 = new com.sumsub.sns.core.data.model.SNSSupportItem     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r7 = "sns_support_EMAIL_title"
            java.lang.String r12 = r4.a((java.lang.String) r7)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r7 = "sns_support_EMAIL_description"
            java.lang.String r13 = r4.a((java.lang.String) r7)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.SNSSupportItem$Type r14 = com.sumsub.sns.core.data.model.SNSSupportItem.Type.Email     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r16 = 0
            com.sumsub.sns.core.data.listener.SNSIconHandler$SNSCommonIcons r7 = com.sumsub.sns.core.data.listener.SNSIconHandler.SNSCommonIcons.MAIL     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r17 = r7.getImageName()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r18 = 0
            r19 = 80
            r20 = 0
            r11 = r6
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x03a0:
            java.util.List r6 = kotlin.collections.q.e(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.setSupportItems(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
        L_0x03a7:
            java.lang.String r0 = r5.r()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r9.a((java.lang.String) r0)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.source.settings.b r0 = r10.f34879c     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r6 = r5.r()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.c(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.source.common.a r0 = r10.a()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.SNSSDKState$Ready r6 = com.sumsub.sns.core.data.model.SNSSDKState.Ready.INSTANCE     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.a((com.sumsub.sns.core.data.model.SNSSDKState) r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.log.a r11 = com.sumsub.log.a.f32454a     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r12 = com.sumsub.log.c.a(r10)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.<init>()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r6 = "SDK got the following data: Config is "
            r0.append(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.append(r5)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r6 = ", Flow type is "
            r0.append(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.data.model.FlowType r6 = r5.x()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.append(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            java.lang.String r13 = r0.toString()     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r14 = 0
            r15 = 4
            r16 = 0
            wg.a.a(r11, r12, r13, r14, r15, r16)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.core.domain.model.a$b r0 = new com.sumsub.sns.core.domain.model.a$b     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            com.sumsub.sns.domain.f$b r6 = new com.sumsub.sns.domain.f$b     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r6.<init>(r5, r4)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            r0.<init>(r6)     // Catch:{ SNSApplicantNotFoundException -> 0x03f5, Exception -> 0x004d }
            goto L_0x043f
        L_0x03f5:
            r0 = move-exception
            goto L_0x0426
        L_0x03f7:
            com.sumsub.sns.core.data.model.SNSApplicantNotFoundException r0 = new com.sumsub.sns.core.data.model.SNSApplicantNotFoundException     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            r4 = 1
            r5 = 0
            r0.<init>(r5, r4, r5)     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
            throw r0     // Catch:{ SNSApplicantNotFoundException -> 0x006c, Exception -> 0x0068 }
        L_0x03ff:
            r0 = move-exception
            r10 = r1
        L_0x0401:
            boolean r2 = r0 instanceof com.sumsub.sns.core.data.model.SNSInvalidParametersException
            if (r2 == 0) goto L_0x0412
            com.sumsub.sns.core.data.model.SNSSDKState$Failed$InvalidParameters r2 = new com.sumsub.sns.core.data.model.SNSSDKState$Failed$InvalidParameters
            r3 = r0
            com.sumsub.sns.core.data.model.SNSInvalidParametersException r3 = (com.sumsub.sns.core.data.model.SNSInvalidParametersException) r3
            java.util.List r3 = r3.getMessages()
            r2.<init>(r3)
            goto L_0x0417
        L_0x0412:
            com.sumsub.sns.core.data.model.SNSSDKState$Failed$InitialLoadingFailed r2 = new com.sumsub.sns.core.data.model.SNSSDKState$Failed$InitialLoadingFailed
            r2.<init>(r0)
        L_0x0417:
            com.sumsub.sns.core.data.source.common.a r3 = r10.a()
            r3.a((com.sumsub.sns.core.data.model.SNSSDKState) r2)
            com.sumsub.sns.core.domain.model.a$a r2 = new com.sumsub.sns.core.domain.model.a$a
            r2.<init>(r0)
            goto L_0x043e
        L_0x0424:
            r0 = move-exception
            r10 = r1
        L_0x0426:
            r4 = 0
        L_0x0427:
            r2.f34890a = r4
            r2.f34891b = r4
            r2.f34892c = r4
            r2.f34893d = r4
            r4 = 7
            r2.f34896g = r4
            java.lang.Object r0 = r10.a((java.lang.Exception) r0, (kotlin.coroutines.d<? super java.lang.Exception>) r2)
            if (r0 != r3) goto L_0x0439
            return r3
        L_0x0439:
            com.sumsub.sns.core.domain.model.a$a r2 = new com.sumsub.sns.core.domain.model.a$a
            r2.<init>(r0)
        L_0x043e:
            r0 = r2
        L_0x043f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.f.b(com.sumsub.sns.domain.f$a, kotlin.coroutines.d):java.lang.Object");
    }

    public f(@NotNull com.sumsub.sns.core.a aVar) {
        this(aVar.g(), aVar.k(), aVar.w(), aVar.q(), aVar.c(), aVar.m());
    }
}
