package com.sumsub.sns.presentation.utils;

import com.sumsub.sns.core.common.w0;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.domain.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001ac\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/sequences/Sequence;", "Lcom/sumsub/sns/core/data/model/h;", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "Lcom/sumsub/sns/core/common/w0;", "tinValidator", "Lcom/sumsub/sns/domain/c;", "resources", "", "isStateRequired", "validatePhone", "Lkotlin/Function1;", "", "valueForField", "", "Lcom/sumsub/sns/domain/b;", "a", "(Lkotlin/sequences/Sequence;Lcom/sumsub/sns/core/data/source/dynamic/b$c;Lcom/sumsub/sns/core/common/w0;Lcom/sumsub/sns/domain/c;ZLjava/lang/Boolean;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class c {

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h;", "item", "Lcom/sumsub/sns/domain/b;", "a", "(Lcom/sumsub/sns/core/data/model/h;)Lcom/sumsub/sns/domain/b;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<h, b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1<String, String> f36163a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w0 f36164b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f36165c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b.c f36166d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ h f36167e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f36168f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ com.sumsub.sns.domain.c f36169g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f36170h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ h f36171i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ String f36172j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ Boolean f36173k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function1<? super String, String> function1, w0 w0Var, String str, b.c cVar, h hVar, boolean z10, com.sumsub.sns.domain.c cVar2, String str2, h hVar2, String str3, Boolean bool) {
            super(1);
            this.f36163a = function1;
            this.f36164b = w0Var;
            this.f36165c = str;
            this.f36166d = cVar;
            this.f36167e = hVar;
            this.f36168f = z10;
            this.f36169g = cVar2;
            this.f36170h = str2;
            this.f36171i = hVar2;
            this.f36172j = str3;
            this.f36173k = bool;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
            if (r5 != false) goto L_0x0033;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ad, code lost:
            if (r6 != false) goto L_0x00af;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x0126, code lost:
            if (r5 != false) goto L_0x0128;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.sumsub.sns.domain.b invoke(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.h r9) {
            /*
                r8 = this;
                boolean r0 = r9 instanceof com.sumsub.sns.core.data.model.h.d
                r1 = 0
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L_0x005c
                r4 = r9
                com.sumsub.sns.core.data.model.h$d r4 = (com.sumsub.sns.core.data.model.h.d) r4
                com.sumsub.sns.core.data.model.FieldName r5 = r4.q()
                com.sumsub.sns.core.data.model.FieldName r6 = com.sumsub.sns.core.data.model.FieldName.tin
                if (r5 != r6) goto L_0x005c
                boolean r5 = r4.A()
                if (r5 != 0) goto L_0x0033
                kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> r5 = r8.f36163a
                com.sumsub.sns.core.data.model.FieldName r6 = r4.q()
                java.lang.String r6 = r6.getValue()
                java.lang.Object r5 = r5.invoke(r6)
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                int r5 = r5.length()
                if (r5 <= 0) goto L_0x0030
                r5 = 1
                goto L_0x0031
            L_0x0030:
                r5 = 0
            L_0x0031:
                if (r5 == 0) goto L_0x005c
            L_0x0033:
                com.sumsub.sns.core.common.w0 r5 = r8.f36164b
                kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> r6 = r8.f36163a
                com.sumsub.sns.core.data.model.FieldName r4 = r4.q()
                java.lang.String r4 = r4.getValue()
                java.lang.Object r4 = r6.invoke(r4)
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String r6 = r8.f36165c
                boolean r4 = r5.a(r4, r6)
                if (r4 != 0) goto L_0x005c
                com.sumsub.sns.domain.b r1 = new com.sumsub.sns.domain.b
                com.sumsub.sns.core.data.source.dynamic.b$c r0 = r8.f36166d
                java.lang.String r2 = "sns_data_error_fieldIsMalformed"
                java.lang.String r0 = r0.a((java.lang.String) r2)
                r1.<init>(r9, r0)
                goto L_0x0168
            L_0x005c:
                java.lang.String r4 = "sns_data_error_fieldIsRequired"
                if (r0 == 0) goto L_0x00d7
                r5 = r9
                com.sumsub.sns.core.data.model.h$d r5 = (com.sumsub.sns.core.data.model.h.d) r5
                com.sumsub.sns.core.data.model.FieldName r6 = r5.q()
                com.sumsub.sns.core.data.model.FieldName r7 = com.sumsub.sns.core.data.model.FieldName.state
                if (r6 != r7) goto L_0x00d7
                boolean r6 = r5.A()
                if (r6 != 0) goto L_0x00af
                com.sumsub.sns.core.data.model.h r6 = r8.f36167e
                boolean r7 = r6 instanceof com.sumsub.sns.core.data.model.h.d
                if (r7 == 0) goto L_0x007a
                com.sumsub.sns.core.data.model.h$d r6 = (com.sumsub.sns.core.data.model.h.d) r6
                goto L_0x007b
            L_0x007a:
                r6 = r1
            L_0x007b:
                if (r6 == 0) goto L_0x0085
                boolean r6 = r6.A()
                if (r6 != r3) goto L_0x0085
                r6 = 1
                goto L_0x0086
            L_0x0085:
                r6 = 0
            L_0x0086:
                if (r6 == 0) goto L_0x00d7
                boolean r6 = r8.f36168f
                if (r6 == 0) goto L_0x00d7
                com.sumsub.sns.domain.c r6 = r8.f36169g
                if (r6 == 0) goto L_0x00ac
                com.sumsub.sns.core.data.model.e r6 = r6.f()
                if (r6 == 0) goto L_0x00ac
                java.util.Map r6 = r6.t()
                if (r6 == 0) goto L_0x00ac
                java.lang.String r7 = r8.f36170h
                java.lang.Object r6 = r6.get(r7)
                java.util.Map r6 = (java.util.Map) r6
                if (r6 == 0) goto L_0x00ac
                boolean r6 = r6.isEmpty()
                r6 = r6 ^ r3
                goto L_0x00ad
            L_0x00ac:
                r6 = 0
            L_0x00ad:
                if (r6 == 0) goto L_0x00d7
            L_0x00af:
                kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> r6 = r8.f36163a
                com.sumsub.sns.core.data.model.FieldName r5 = r5.q()
                java.lang.String r5 = r5.getValue()
                java.lang.Object r5 = r6.invoke(r5)
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                int r5 = r5.length()
                if (r5 != 0) goto L_0x00c7
                r5 = 1
                goto L_0x00c8
            L_0x00c7:
                r5 = 0
            L_0x00c8:
                if (r5 == 0) goto L_0x00d7
                com.sumsub.sns.domain.b r1 = new com.sumsub.sns.domain.b
                com.sumsub.sns.core.data.source.dynamic.b$c r0 = r8.f36166d
                java.lang.String r0 = r0.a((java.lang.String) r4)
                r1.<init>(r9, r0)
                goto L_0x0168
            L_0x00d7:
                if (r0 == 0) goto L_0x014d
                r0 = r9
                com.sumsub.sns.core.data.model.h$d r0 = (com.sumsub.sns.core.data.model.h.d) r0
                com.sumsub.sns.core.data.model.FieldName r5 = r0.q()
                com.sumsub.sns.core.data.model.FieldName r6 = com.sumsub.sns.core.data.model.FieldName.stateOfBirth
                if (r5 != r6) goto L_0x014d
                boolean r5 = r0.A()
                if (r5 != 0) goto L_0x0128
                com.sumsub.sns.core.data.model.h r5 = r8.f36171i
                boolean r6 = r5 instanceof com.sumsub.sns.core.data.model.h.d
                if (r6 == 0) goto L_0x00f3
                com.sumsub.sns.core.data.model.h$d r5 = (com.sumsub.sns.core.data.model.h.d) r5
                goto L_0x00f4
            L_0x00f3:
                r5 = r1
            L_0x00f4:
                if (r5 == 0) goto L_0x00fe
                boolean r5 = r5.A()
                if (r5 != r3) goto L_0x00fe
                r5 = 1
                goto L_0x00ff
            L_0x00fe:
                r5 = 0
            L_0x00ff:
                if (r5 == 0) goto L_0x014d
                boolean r5 = r8.f36168f
                if (r5 == 0) goto L_0x014d
                com.sumsub.sns.domain.c r5 = r8.f36169g
                if (r5 == 0) goto L_0x0125
                com.sumsub.sns.core.data.model.e r5 = r5.f()
                if (r5 == 0) goto L_0x0125
                java.util.Map r5 = r5.t()
                if (r5 == 0) goto L_0x0125
                java.lang.String r6 = r8.f36172j
                java.lang.Object r5 = r5.get(r6)
                java.util.Map r5 = (java.util.Map) r5
                if (r5 == 0) goto L_0x0125
                boolean r5 = r5.isEmpty()
                r5 = r5 ^ r3
                goto L_0x0126
            L_0x0125:
                r5 = 0
            L_0x0126:
                if (r5 == 0) goto L_0x014d
            L_0x0128:
                kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> r5 = r8.f36163a
                com.sumsub.sns.core.data.model.FieldName r0 = r0.q()
                java.lang.String r0 = r0.getValue()
                java.lang.Object r0 = r5.invoke(r0)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                int r0 = r0.length()
                if (r0 != 0) goto L_0x013f
                r2 = 1
            L_0x013f:
                if (r2 == 0) goto L_0x014d
                com.sumsub.sns.domain.b r1 = new com.sumsub.sns.domain.b
                com.sumsub.sns.core.data.source.dynamic.b$c r0 = r8.f36166d
                java.lang.String r0 = r0.a((java.lang.String) r4)
                r1.<init>(r9, r0)
                goto L_0x0168
            L_0x014d:
                kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> r0 = r8.f36163a
                java.lang.String r2 = r9.b()
                java.lang.Object r0 = r0.invoke(r2)
                java.lang.String r0 = (java.lang.String) r0
                com.sumsub.sns.core.data.source.dynamic.b$c r2 = r8.f36166d
                java.lang.Boolean r3 = r8.f36173k
                java.lang.String r0 = com.sumsub.sns.presentation.utils.e.a((com.sumsub.sns.core.data.model.h) r9, (java.lang.String) r0, (com.sumsub.sns.core.data.source.dynamic.b.c) r2, (java.lang.Boolean) r3)
                if (r0 == 0) goto L_0x0168
                com.sumsub.sns.domain.b r1 = new com.sumsub.sns.domain.b
                r1.<init>(r9, r0)
            L_0x0168:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.utils.c.a.invoke(com.sumsub.sns.core.data.model.h):com.sumsub.sns.domain.b");
        }
    }

    public static /* synthetic */ List a(Sequence sequence, b.c cVar, w0 w0Var, com.sumsub.sns.domain.c cVar2, boolean z10, Boolean bool, Function1 function1, int i10, Object obj) {
        boolean z11 = (i10 & 8) != 0 ? false : z10;
        if ((i10 & 16) != 0) {
            bool = Boolean.FALSE;
        }
        return a(sequence, cVar, w0Var, cVar2, z11, bool, function1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0077, code lost:
        if (r0 != null) goto L_0x008c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x00b4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0102 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x012b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0166  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<com.sumsub.sns.domain.b> a(@org.jetbrains.annotations.NotNull kotlin.sequences.Sequence<? extends com.sumsub.sns.core.data.model.h> r15, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.dynamic.b.c r16, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.common.w0 r17, com.sumsub.sns.domain.c r18, boolean r19, java.lang.Boolean r20, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> r21) {
        /*
            r1 = r21
            java.util.Iterator r0 = r15.iterator()
        L_0x0006:
            boolean r2 = r0.hasNext()
            r3 = 0
            r12 = 1
            r13 = 0
            if (r2 == 0) goto L_0x002a
            java.lang.Object r2 = r0.next()
            r4 = r2
            com.sumsub.sns.core.data.model.h r4 = (com.sumsub.sns.core.data.model.h) r4
            boolean r5 = r4 instanceof com.sumsub.sns.core.data.model.h.d
            if (r5 == 0) goto L_0x0026
            com.sumsub.sns.core.data.model.h$d r4 = (com.sumsub.sns.core.data.model.h.d) r4
            com.sumsub.sns.core.data.model.FieldName r4 = r4.q()
            com.sumsub.sns.core.data.model.FieldName r5 = com.sumsub.sns.core.data.model.FieldName.country
            if (r4 != r5) goto L_0x0026
            r4 = 1
            goto L_0x0027
        L_0x0026:
            r4 = 0
        L_0x0027:
            if (r4 == 0) goto L_0x0006
            goto L_0x002b
        L_0x002a:
            r2 = r13
        L_0x002b:
            r5 = r2
            com.sumsub.sns.core.data.model.h r5 = (com.sumsub.sns.core.data.model.h) r5
            java.util.Iterator r0 = r15.iterator()
        L_0x0032:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0053
            java.lang.Object r2 = r0.next()
            r4 = r2
            com.sumsub.sns.core.data.model.h r4 = (com.sumsub.sns.core.data.model.h) r4
            boolean r6 = r4 instanceof com.sumsub.sns.core.data.model.h.d
            if (r6 == 0) goto L_0x004f
            com.sumsub.sns.core.data.model.h$d r4 = (com.sumsub.sns.core.data.model.h.d) r4
            com.sumsub.sns.core.data.model.FieldName r4 = r4.q()
            com.sumsub.sns.core.data.model.FieldName r6 = com.sumsub.sns.core.data.model.FieldName.country
            if (r4 != r6) goto L_0x004f
            r4 = 1
            goto L_0x0050
        L_0x004f:
            r4 = 0
        L_0x0050:
            if (r4 == 0) goto L_0x0032
            goto L_0x0054
        L_0x0053:
            r2 = r13
        L_0x0054:
            com.sumsub.sns.core.data.model.h r2 = (com.sumsub.sns.core.data.model.h) r2
            if (r2 == 0) goto L_0x007a
            com.sumsub.sns.core.data.model.h$d r2 = (com.sumsub.sns.core.data.model.h.d) r2
            com.sumsub.sns.core.data.model.FieldName r0 = r2.q()
            java.lang.String r0 = r0.getValue()
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x007a
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0072
            r2 = 1
            goto L_0x0073
        L_0x0072:
            r2 = 0
        L_0x0073:
            if (r2 == 0) goto L_0x0076
            goto L_0x0077
        L_0x0076:
            r0 = r13
        L_0x0077:
            if (r0 == 0) goto L_0x007a
            goto L_0x008c
        L_0x007a:
            if (r18 == 0) goto L_0x008e
            com.sumsub.sns.core.data.model.g r0 = r18.g()
            if (r0 == 0) goto L_0x008e
            com.sumsub.sns.core.data.model.g$a r0 = r0.A()
            if (r0 == 0) goto L_0x008e
            java.lang.String r0 = r0.o()
        L_0x008c:
            r8 = r0
            goto L_0x008f
        L_0x008e:
            r8 = r13
        L_0x008f:
            java.util.Iterator r0 = r15.iterator()
        L_0x0093:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00b4
            java.lang.Object r2 = r0.next()
            r4 = r2
            com.sumsub.sns.core.data.model.h r4 = (com.sumsub.sns.core.data.model.h) r4
            boolean r6 = r4 instanceof com.sumsub.sns.core.data.model.h.d
            if (r6 == 0) goto L_0x00b0
            com.sumsub.sns.core.data.model.h$d r4 = (com.sumsub.sns.core.data.model.h.d) r4
            com.sumsub.sns.core.data.model.FieldName r4 = r4.q()
            com.sumsub.sns.core.data.model.FieldName r6 = com.sumsub.sns.core.data.model.FieldName.taxResidenceCountry
            if (r4 != r6) goto L_0x00b0
            r4 = 1
            goto L_0x00b1
        L_0x00b0:
            r4 = 0
        L_0x00b1:
            if (r4 == 0) goto L_0x0093
            goto L_0x00b5
        L_0x00b4:
            r2 = r13
        L_0x00b5:
            com.sumsub.sns.core.data.model.h r2 = (com.sumsub.sns.core.data.model.h) r2
            if (r2 == 0) goto L_0x00dc
            com.sumsub.sns.core.data.model.h$d r2 = (com.sumsub.sns.core.data.model.h.d) r2
            com.sumsub.sns.core.data.model.FieldName r0 = r2.q()
            java.lang.String r0 = r0.getValue()
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x00dc
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x00d3
            r2 = 1
            goto L_0x00d4
        L_0x00d3:
            r2 = 0
        L_0x00d4:
            if (r2 == 0) goto L_0x00d7
            goto L_0x00d8
        L_0x00d7:
            r0 = r13
        L_0x00d8:
            if (r0 == 0) goto L_0x00dc
            r4 = r0
            goto L_0x00dd
        L_0x00dc:
            r4 = r8
        L_0x00dd:
            java.util.Iterator r0 = r15.iterator()
        L_0x00e1:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0102
            java.lang.Object r2 = r0.next()
            r6 = r2
            com.sumsub.sns.core.data.model.h r6 = (com.sumsub.sns.core.data.model.h) r6
            boolean r7 = r6 instanceof com.sumsub.sns.core.data.model.h.d
            if (r7 == 0) goto L_0x00fe
            com.sumsub.sns.core.data.model.h$d r6 = (com.sumsub.sns.core.data.model.h.d) r6
            com.sumsub.sns.core.data.model.FieldName r6 = r6.q()
            com.sumsub.sns.core.data.model.FieldName r7 = com.sumsub.sns.core.data.model.FieldName.countryOfBirth
            if (r6 != r7) goto L_0x00fe
            r6 = 1
            goto L_0x00ff
        L_0x00fe:
            r6 = 0
        L_0x00ff:
            if (r6 == 0) goto L_0x00e1
            goto L_0x0103
        L_0x0102:
            r2 = r13
        L_0x0103:
            r9 = r2
            com.sumsub.sns.core.data.model.h r9 = (com.sumsub.sns.core.data.model.h) r9
            java.util.Iterator r0 = r15.iterator()
        L_0x010a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x012b
            java.lang.Object r2 = r0.next()
            r6 = r2
            com.sumsub.sns.core.data.model.h r6 = (com.sumsub.sns.core.data.model.h) r6
            boolean r7 = r6 instanceof com.sumsub.sns.core.data.model.h.d
            if (r7 == 0) goto L_0x0127
            com.sumsub.sns.core.data.model.h$d r6 = (com.sumsub.sns.core.data.model.h.d) r6
            com.sumsub.sns.core.data.model.FieldName r6 = r6.q()
            com.sumsub.sns.core.data.model.FieldName r7 = com.sumsub.sns.core.data.model.FieldName.countryOfBirth
            if (r6 != r7) goto L_0x0127
            r6 = 1
            goto L_0x0128
        L_0x0127:
            r6 = 0
        L_0x0128:
            if (r6 == 0) goto L_0x010a
            goto L_0x012c
        L_0x012b:
            r2 = r13
        L_0x012c:
            com.sumsub.sns.core.data.model.h r2 = (com.sumsub.sns.core.data.model.h) r2
            if (r2 == 0) goto L_0x0142
            com.sumsub.sns.core.data.model.h$d r2 = (com.sumsub.sns.core.data.model.h.d) r2
            com.sumsub.sns.core.data.model.FieldName r0 = r2.q()
            java.lang.String r0 = r0.getValue()
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r10 = r0
            goto L_0x0143
        L_0x0142:
            r10 = r13
        L_0x0143:
            com.sumsub.sns.presentation.utils.c$a r14 = new com.sumsub.sns.presentation.utils.c$a
            r0 = r14
            r1 = r21
            r2 = r17
            r3 = r4
            r4 = r16
            r6 = r19
            r7 = r18
            r11 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = r15
            kotlin.sequences.Sequence r0 = kotlin.sequences.q.C(r15, r14)
            java.util.List r0 = kotlin.sequences.q.I(r0)
            boolean r1 = r0.isEmpty()
            r1 = r1 ^ r12
            if (r1 == 0) goto L_0x0167
            r13 = r0
        L_0x0167:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.utils.c.a(kotlin.sequences.Sequence, com.sumsub.sns.core.data.source.dynamic.b$c, com.sumsub.sns.core.common.w0, com.sumsub.sns.domain.c, boolean, java.lang.Boolean, kotlin.jvm.functions.Function1):java.util.List");
    }
}
