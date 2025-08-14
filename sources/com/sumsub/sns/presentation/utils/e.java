package com.sumsub.sns.presentation.utils;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a/\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\n2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0007\u0010\r\u001a/\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"", "country", "Lcom/sumsub/sns/core/data/model/e;", "config", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "Lcom/sumsub/sns/domain/j;", "a", "Lcom/sumsub/sns/core/data/model/h$c;", "value", "Lcom/sumsub/sns/core/data/model/h$d;", "", "validPhone", "(Lcom/sumsub/sns/core/data/model/h$d;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/dynamic/b$c;Ljava/lang/Boolean;)Ljava/lang/String;", "Lcom/sumsub/sns/core/data/model/h;", "(Lcom/sumsub/sns/core/data/model/h;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/dynamic/b$c;Ljava/lang/Boolean;)Ljava/lang/String;", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class e {

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<String, CharSequence> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f36174a = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull String str) {
            return str;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r3 = r27.C();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.domain.j a(@org.jetbrains.annotations.NotNull java.lang.String r26, com.sumsub.sns.core.data.model.e r27, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.dynamic.b.c r28) {
        /*
            r0 = r26
            r1 = r28
            r2 = 0
            if (r27 == 0) goto L_0x0014
            java.util.Map r3 = r27.C()
            if (r3 == 0) goto L_0x0014
            java.lang.Object r3 = r3.get(r0)
            com.sumsub.sns.core.data.model.remote.n r3 = (com.sumsub.sns.core.data.model.remote.n) r3
            goto L_0x0015
        L_0x0014:
            r3 = r2
        L_0x0015:
            java.lang.String r4 = "sns_data_%s_%s"
            r5 = 1
            r6 = 0
            java.lang.String r7 = "tin"
            r8 = 2
            if (r27 == 0) goto L_0x0034
            java.util.Map r9 = r27.s()
            if (r9 == 0) goto L_0x0034
            java.lang.Object r0 = r9.get(r0)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x0034
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x004a
        L_0x0034:
            kotlin.jvm.internal.s0 r0 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r0 = new java.lang.Object[r8]
            java.lang.String r9 = "field"
            r0[r6] = r9
            r0[r5] = r7
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r8)
            java.lang.String r0 = java.lang.String.format(r4, r0)
            java.lang.String r0 = r1.a((java.lang.String) r0)
        L_0x004a:
            java.lang.String r9 = ""
            if (r3 == 0) goto L_0x005d
            java.util.List r10 = r3.c()
            if (r10 == 0) goto L_0x005d
            java.lang.Object r10 = kotlin.collections.z.j0(r10)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r10 = r9
        L_0x005e:
            if (r3 == 0) goto L_0x00a1
            java.util.List r11 = r3.c()
            if (r11 == 0) goto L_0x00a1
            com.sumsub.sns.presentation.utils.e$a r17 = com.sumsub.sns.presentation.utils.e.a.f36174a
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 30
            r19 = 0
            java.lang.String r12 = ", "
            java.lang.String r22 = kotlin.collections.z.r0(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            if (r22 == 0) goto L_0x00a1
            kotlin.jvm.internal.s0 r11 = kotlin.jvm.internal.s0.f39155a
            java.lang.Object[] r11 = new java.lang.Object[r8]
            java.lang.String r12 = "hint"
            r11[r6] = r12
            r11[r5] = r7
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r11, r8)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            java.lang.String r20 = r1.a((java.lang.String) r4)
            if (r20 == 0) goto L_0x009d
            r23 = 0
            r24 = 4
            r25 = 0
            java.lang.String r21 = "{example}"
            java.lang.String r2 = kotlin.text.r.L(r20, r21, r22, r23, r24, r25)
        L_0x009d:
            if (r2 != 0) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r9 = r2
        L_0x00a1:
            com.sumsub.sns.domain.j r1 = new com.sumsub.sns.domain.j
            r1.<init>(r0, r3, r10, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.utils.e.a(java.lang.String, com.sumsub.sns.core.data.model.e, com.sumsub.sns.core.data.source.dynamic.b$c):com.sumsub.sns.domain.j");
    }

    private static final String a(h.c cVar, String str, b.c cVar2) {
        if ((!r.E(str)) || !cVar.k()) {
            return null;
        }
        return cVar2.a("sns_data_error_fieldIsRequired");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        if ((r7.length() == 0) == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if ((r0.length() > 0) != false) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.lang.String a(com.sumsub.sns.core.data.model.h.d r6, java.lang.String r7, com.sumsub.sns.core.data.source.dynamic.b.c r8, java.lang.Boolean r9) {
        /*
            com.sumsub.sns.core.data.model.o r0 = r6.k()
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0021
            java.util.Map r4 = r8.d()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r0 = com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt.getError(r0, r4, r7, r5)
            if (r0 == 0) goto L_0x0021
            int r4 = r0.length()
            if (r4 <= 0) goto L_0x001d
            r4 = 1
            goto L_0x001e
        L_0x001d:
            r4 = 0
        L_0x001e:
            if (r4 == 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            if (r0 != 0) goto L_0x00e9
            boolean r0 = r6.A()
            if (r0 == 0) goto L_0x0035
            int r0 = r7.length()
            if (r0 != 0) goto L_0x0032
            r0 = 1
            goto L_0x0033
        L_0x0032:
            r0 = 0
        L_0x0033:
            if (r0 != 0) goto L_0x004b
        L_0x0035:
            boolean r0 = r6.A()
            if (r0 == 0) goto L_0x0053
            com.sumsub.sns.core.data.model.FieldName r0 = r6.q()
            com.sumsub.sns.core.data.model.FieldName r4 = com.sumsub.sns.core.data.model.FieldName.phone
            if (r0 != r4) goto L_0x0053
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r9, r0)
            if (r0 == 0) goto L_0x0053
        L_0x004b:
            java.lang.String r6 = "sns_data_error_fieldIsRequired"
            java.lang.String r1 = r8.a((java.lang.String) r6)
            goto L_0x00ea
        L_0x0053:
            boolean r0 = r6.y()
            java.lang.String r4 = "sns_data_error_fieldIsMalformed"
            if (r0 == 0) goto L_0x0097
            int r0 = r7.length()
            if (r0 <= 0) goto L_0x0063
            r0 = 1
            goto L_0x0064
        L_0x0063:
            r0 = 0
        L_0x0064:
            if (r0 == 0) goto L_0x0097
            java.text.SimpleDateFormat r6 = new java.text.SimpleDateFormat     // Catch:{ Exception -> 0x0092 }
            java.lang.String r9 = "yyyy-MM-dd"
            java.util.Locale r0 = java.util.Locale.getDefault()     // Catch:{ Exception -> 0x0092 }
            r6.<init>(r9, r0)     // Catch:{ Exception -> 0x0092 }
            java.util.Date r6 = r6.parse(r7)     // Catch:{ Exception -> 0x0092 }
            if (r6 == 0) goto L_0x00ea
            java.util.Calendar r7 = java.util.Calendar.getInstance()     // Catch:{ Exception -> 0x0092 }
            java.util.Date r7 = r7.getTime()     // Catch:{ Exception -> 0x0092 }
            int r7 = r6.compareTo(r7)     // Catch:{ Exception -> 0x0092 }
            if (r7 < 0) goto L_0x0086
            r2 = 1
        L_0x0086:
            if (r2 == 0) goto L_0x0089
            goto L_0x008a
        L_0x0089:
            r6 = r1
        L_0x008a:
            if (r6 == 0) goto L_0x00ea
            java.lang.String r6 = r8.a((java.lang.String) r4)     // Catch:{ Exception -> 0x0092 }
            r1 = r6
            goto L_0x00ea
        L_0x0092:
            java.lang.String r1 = r8.a((java.lang.String) r4)
            goto L_0x00ea
        L_0x0097:
            com.sumsub.sns.core.data.model.FieldName r0 = r6.q()
            com.sumsub.sns.core.data.model.FieldName r5 = com.sumsub.sns.core.data.model.FieldName.email
            if (r0 != r5) goto L_0x00cb
            int r0 = r7.length()
            if (r0 <= 0) goto L_0x00a7
            r0 = 1
            goto L_0x00a8
        L_0x00a7:
            r0 = 0
        L_0x00a8:
            if (r0 == 0) goto L_0x00cb
            java.util.regex.Pattern r6 = android.util.Patterns.EMAIL_ADDRESS
            java.util.regex.Matcher r6 = r6.matcher(r7)
            boolean r6 = r6.matches()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            boolean r7 = r6.booleanValue()
            r7 = r7 ^ r3
            if (r7 == 0) goto L_0x00c0
            goto L_0x00c1
        L_0x00c0:
            r6 = r1
        L_0x00c1:
            if (r6 == 0) goto L_0x00ea
            r6.booleanValue()
            java.lang.String r1 = r8.a((java.lang.String) r4)
            goto L_0x00ea
        L_0x00cb:
            com.sumsub.sns.core.data.model.FieldName r6 = r6.q()
            com.sumsub.sns.core.data.model.FieldName r0 = com.sumsub.sns.core.data.model.FieldName.phone
            if (r6 != r0) goto L_0x00ea
            int r6 = r7.length()
            if (r6 <= 0) goto L_0x00da
            r2 = 1
        L_0x00da:
            if (r2 == 0) goto L_0x00ea
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r9, r6)
            if (r6 == 0) goto L_0x00ea
            java.lang.String r1 = r8.a((java.lang.String) r4)
            goto L_0x00ea
        L_0x00e9:
            r1 = r0
        L_0x00ea:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.utils.e.a(com.sumsub.sns.core.data.model.h$d, java.lang.String, com.sumsub.sns.core.data.source.dynamic.b$c, java.lang.Boolean):java.lang.String");
    }

    public static final String a(@NotNull h hVar, @NotNull String str, @NotNull b.c cVar, Boolean bool) {
        if (hVar instanceof h.d) {
            return a((h.d) hVar, str, cVar, bool);
        }
        if (hVar instanceof h.c) {
            return a((h.c) hVar, str, cVar);
        }
        if (hVar instanceof h.e) {
            return null;
        }
        throw new r();
    }
}
