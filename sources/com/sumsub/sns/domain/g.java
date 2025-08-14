package com.sumsub.sns.domain;

import android.nfc.tech.IsoDep;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0003\u0005\u0017\u001cB\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002Ja\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rHBø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/domain/g;", "", "", "mrtdDataFilesToRead", "Lcom/sumsub/nfc/a;", "a", "applicantId", "country", "idDocType", "Landroid/nfc/tech/IsoDep;", "tag", "seed", "imageId", "Lkotlin/Function1;", "", "", "progressCallback", "Lcom/sumsub/sns/domain/g$b;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/nfc/tech/IsoDep;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "b", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/b;Lcom/sumsub/sns/core/data/source/common/a;)V", "c", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f34898c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.applicant.b f34899a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.common.a f34900b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/domain/g$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/domain/g$b;", "", "<init>", "()V", "a", "b", "Lcom/sumsub/sns/domain/g$b$a;", "Lcom/sumsub/sns/domain/g$b$b;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {

        @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0010\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001b\u0010\u0010\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/domain/g$b$a;", "Lcom/sumsub/sns/domain/g$b;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "Ljava/lang/Exception;", "b", "()Ljava/lang/Exception;", "e", "<init>", "(Ljava/lang/Exception;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final Exception f34901a;

            public a(@NotNull Exception exc) {
                super((DefaultConstructorMarker) null);
                this.f34901a = exc;
            }

            @NotNull
            public final Exception b() {
                return this.f34901a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f34901a, ((a) obj).f34901a);
            }

            public int hashCode() {
                return this.f34901a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(e=" + this.f34901a + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/domain/g$b$b;", "Lcom/sumsub/sns/domain/g$b;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.domain.g$b$b  reason: collision with other inner class name */
        public static final class C0588b extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0588b f34902a = new C0588b();

            private C0588b() {
                super((DefaultConstructorMarker) null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/domain/g$c;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends Exception {
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/sumsub/sns/domain/g$b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.domain.ReadMRTDUseCase$invoke$2", f = "ReadMRTDUseCase.kt", l = {36, 46}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super b>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34903a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IsoDep f34904b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f34905c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g f34906d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f34907e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f34908f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f34909g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f34910h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ String f34911i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ String f34912j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(IsoDep isoDep, String str, g gVar, String str2, Function1<? super Integer, Unit> function1, String str3, String str4, String str5, String str6, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f34904b = isoDep;
            this.f34905c = str;
            this.f34906d = gVar;
            this.f34907e = str2;
            this.f34908f = function1;
            this.f34909g = str3;
            this.f34910h = str4;
            this.f34911i = str5;
            this.f34912j = str6;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super b> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f34904b, this.f34905c, this.f34906d, this.f34907e, this.f34908f, this.f34909g, this.f34910h, this.f34911i, this.f34912j, dVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x008a A[Catch:{ Exception -> 0x00ab }] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x008b A[Catch:{ Exception -> 0x00ab }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r11.f34903a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x001e
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r12)     // Catch:{ Exception -> 0x00ab }
                goto L_0x0082
            L_0x0012:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x001a:
                sk.u.b(r12)     // Catch:{ Exception -> 0x00ab }
                goto L_0x0041
            L_0x001e:
                sk.u.b(r12)
                com.sumsub.nfc.d r12 = new com.sumsub.nfc.d     // Catch:{ Exception -> 0x00ab }
                android.nfc.tech.IsoDep r1 = r11.f34904b     // Catch:{ Exception -> 0x00ab }
                java.lang.String r4 = r11.f34905c     // Catch:{ Exception -> 0x00ab }
                byte[] r4 = com.sumsub.sns.core.common.v0.a((java.lang.String) r4)     // Catch:{ Exception -> 0x00ab }
                com.sumsub.sns.domain.g r5 = r11.f34906d     // Catch:{ Exception -> 0x00ab }
                java.lang.String r6 = r11.f34907e     // Catch:{ Exception -> 0x00ab }
                com.sumsub.nfc.a r5 = r5.a((java.lang.String) r6)     // Catch:{ Exception -> 0x00ab }
                r12.<init>(r1, r4, r5)     // Catch:{ Exception -> 0x00ab }
                kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r11.f34908f     // Catch:{ Exception -> 0x00ab }
                r11.f34903a = r3     // Catch:{ Exception -> 0x00ab }
                java.lang.Object r12 = r12.a((kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>) r1, (kotlin.coroutines.d<? super com.sumsub.nfc.NfcResult>) r11)     // Catch:{ Exception -> 0x00ab }
                if (r12 != r0) goto L_0x0041
                return r0
            L_0x0041:
                com.sumsub.nfc.NfcResult r12 = (com.sumsub.nfc.NfcResult) r12     // Catch:{ Exception -> 0x00ab }
                java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ Exception -> 0x00ab }
                r9.<init>()     // Catch:{ Exception -> 0x00ab }
                boolean r1 = r12 instanceof com.sumsub.nfc.NfcResult.a     // Catch:{ Exception -> 0x00ab }
                if (r1 == 0) goto L_0x00a0
                com.sumsub.nfc.NfcResult$a r12 = (com.sumsub.nfc.NfcResult.a) r12     // Catch:{ Exception -> 0x00ab }
                java.util.List r12 = r12.b()     // Catch:{ Exception -> 0x00ab }
                java.util.Iterator r12 = r12.iterator()     // Catch:{ Exception -> 0x00ab }
            L_0x0056:
                boolean r1 = r12.hasNext()     // Catch:{ Exception -> 0x00ab }
                if (r1 == 0) goto L_0x006a
                java.lang.Object r1 = r12.next()     // Catch:{ Exception -> 0x00ab }
                byte[] r1 = (byte[]) r1     // Catch:{ Exception -> 0x00ab }
                java.lang.String r1 = android.util.Base64.encodeToString(r1, r2)     // Catch:{ Exception -> 0x00ab }
                r9.add(r1)     // Catch:{ Exception -> 0x00ab }
                goto L_0x0056
            L_0x006a:
                com.sumsub.sns.domain.g r12 = r11.f34906d     // Catch:{ Exception -> 0x00ab }
                com.sumsub.sns.core.data.source.applicant.b r4 = r12.f34899a     // Catch:{ Exception -> 0x00ab }
                java.lang.String r5 = r11.f34909g     // Catch:{ Exception -> 0x00ab }
                java.lang.String r6 = r11.f34910h     // Catch:{ Exception -> 0x00ab }
                java.lang.String r7 = r11.f34911i     // Catch:{ Exception -> 0x00ab }
                java.lang.String r8 = r11.f34912j     // Catch:{ Exception -> 0x00ab }
                r11.f34903a = r2     // Catch:{ Exception -> 0x00ab }
                r10 = r11
                java.lang.Object r12 = r4.a((java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.util.List<java.lang.String>) r9, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.applicant.remote.e>) r10)     // Catch:{ Exception -> 0x00ab }
                if (r12 != r0) goto L_0x0082
                return r0
            L_0x0082:
                com.sumsub.sns.core.data.source.applicant.remote.e r12 = (com.sumsub.sns.core.data.source.applicant.remote.e) r12     // Catch:{ Exception -> 0x00ab }
                java.lang.Integer r12 = r12.k()     // Catch:{ Exception -> 0x00ab }
                if (r12 != 0) goto L_0x008b
                goto L_0x0094
            L_0x008b:
                int r12 = r12.intValue()     // Catch:{ Exception -> 0x00ab }
                if (r12 != r3) goto L_0x0094
                com.sumsub.sns.domain.g$b$b r12 = com.sumsub.sns.domain.g.b.C0588b.f34902a     // Catch:{ Exception -> 0x00ab }
                goto L_0x009f
            L_0x0094:
                com.sumsub.sns.domain.g$b$a r12 = new com.sumsub.sns.domain.g$b$a     // Catch:{ Exception -> 0x00ab }
                com.sumsub.sns.core.data.model.SNSException$Unknown r0 = new com.sumsub.sns.core.data.model.SNSException$Unknown     // Catch:{ Exception -> 0x00ab }
                r1 = 0
                r0.<init>(r1, r3, r1)     // Catch:{ Exception -> 0x00ab }
                r12.<init>(r0)     // Catch:{ Exception -> 0x00ab }
            L_0x009f:
                return r12
            L_0x00a0:
                com.sumsub.sns.domain.g$b$a r12 = new com.sumsub.sns.domain.g$b$a     // Catch:{ Exception -> 0x00ab }
                com.sumsub.sns.domain.g$c r0 = new com.sumsub.sns.domain.g$c     // Catch:{ Exception -> 0x00ab }
                r0.<init>()     // Catch:{ Exception -> 0x00ab }
                r12.<init>(r0)     // Catch:{ Exception -> 0x00ab }
                return r12
            L_0x00ab:
                r12 = move-exception
                com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
                java.lang.String r1 = r12.getMessage()
                if (r1 != 0) goto L_0x00b6
                java.lang.String r1 = ""
            L_0x00b6:
                java.lang.String r2 = "ReadMRTDUseCase"
                r0.e(r2, r1, r12)
                com.sumsub.sns.domain.g$b$a r0 = new com.sumsub.sns.domain.g$b$a
                com.sumsub.sns.domain.g r1 = r11.f34906d
                com.sumsub.sns.core.data.source.common.a r1 = r1.f34900b
                java.lang.Exception r12 = com.sumsub.sns.core.domain.base.d.a(r1, r12)
                r0.<init>(r12)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.g.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g(@NotNull com.sumsub.sns.core.data.source.applicant.b bVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar) {
        this.f34899a = bVar;
        this.f34900b = aVar;
    }

    public final Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull IsoDep isoDep, @NotNull String str4, String str5, @NotNull String str6, @NotNull Function1<? super Integer, Unit> function1, @NotNull kotlin.coroutines.d<? super b> dVar) {
        return i.g(c1.b(), new d(isoDep, str4, this, str5, function1, str, str6, str2, str3, (kotlin.coroutines.d<? super d>) null), dVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        if (r7 == null) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.sumsub.nfc.a a(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            if (r7 == 0) goto L_0x000d
            com.sumsub.nfc.d$b r3 = com.sumsub.nfc.d.f32639d     // Catch:{ Exception -> 0x0025 }
            java.util.List r7 = r3.a(r7)     // Catch:{ Exception -> 0x0025 }
            if (r7 != 0) goto L_0x0011
        L_0x000d:
            java.util.List r7 = kotlin.collections.r.j()     // Catch:{ Exception -> 0x0025 }
        L_0x0011:
            boolean r3 = r7.isEmpty()     // Catch:{ Exception -> 0x0025 }
            r4 = 1
            r3 = r3 ^ r4
            if (r3 == 0) goto L_0x001f
            com.sumsub.nfc.a r3 = new com.sumsub.nfc.a     // Catch:{ Exception -> 0x0025 }
            r3.<init>(r1, r7, r4, r2)     // Catch:{ Exception -> 0x0025 }
            goto L_0x0034
        L_0x001f:
            com.sumsub.nfc.a r3 = new com.sumsub.nfc.a     // Catch:{ Exception -> 0x0025 }
            r3.<init>(r1, r2, r0, r2)     // Catch:{ Exception -> 0x0025 }
            goto L_0x0034
        L_0x0025:
            r7 = move-exception
            com.sumsub.nfc.b r3 = com.sumsub.nfc.b.f32631a
            java.lang.String r4 = "ReadMRTDUseCase"
            java.lang.String r5 = "Failed to parse server config"
            r3.a(r4, r5, r7)
            com.sumsub.nfc.a r3 = new com.sumsub.nfc.a
            r3.<init>(r1, r2, r0, r2)
        L_0x0034:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.g.a(java.lang.String):com.sumsub.nfc.a");
    }
}
