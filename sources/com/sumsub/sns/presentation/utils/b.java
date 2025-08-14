package com.sumsub.sns.presentation.utils;

import com.plaid.internal.f;
import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.data.source.applicant.remote.m;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.domain.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0001\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0015H\u0002\u001aS\u0010\u0013\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u001d\u001a>\u0010\u0013\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0002\u001a\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0002¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$d;", "", "country", "Lcom/sumsub/sns/core/data/model/e;", "config", "Lcom/sumsub/sns/domain/c;", "applicantDataResources", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "Lkotlin/Function2;", "keyResolver", "", "fieldError", "", "shouldBeRequired", "Lkotlin/Function1;", "Lcom/sumsub/sns/core/data/model/FieldName;", "valueCache", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "a", "(Lcom/sumsub/sns/core/data/model/h$d;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/e;Lcom/sumsub/sns/domain/c;Lcom/sumsub/sns/core/data/source/dynamic/b$c;Lkotlin/jvm/functions/Function2;Ljava/lang/CharSequence;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "valueToTitleMap", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/m;", "options", "resolver", "forceRequired", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "(Lcom/sumsub/sns/core/data/model/h$d;Lcom/sumsub/sns/core/data/source/dynamic/b$c;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Boolean;)Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "format", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class b {

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "item", "name", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function2<String, String, String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b.c f36162a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b.c cVar) {
            super(2);
            this.f36162a = cVar;
        }

        /* renamed from: a */
        public final String invoke(@NotNull String str, String str2) {
            b.c cVar = this.f36162a;
            s0 s0Var = s0.f39155a;
            return cVar.a(String.format("sns_data_%s_%s", Arrays.copyOf(new Object[]{str, str2}, 2)));
        }
    }

    public static /* synthetic */ FormItem a(h.d dVar, String str, e eVar, c cVar, b.c cVar2, Function2 function2, CharSequence charSequence, Boolean bool, Function1 function1, int i10, Object obj) {
        int i11 = i10;
        return a(dVar, str, eVar, cVar, cVar2, (i11 & 16) != 0 ? null : function2, (i11 & 32) != 0 ? null : charSequence, (i11 & 64) != 0 ? Boolean.FALSE : bool, (i11 & 128) != 0 ? null : function1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c7  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.presentation.form.model.FormItem a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.h.d r26, java.lang.String r27, com.sumsub.sns.core.data.model.e r28, @org.jetbrains.annotations.NotNull com.sumsub.sns.domain.c r29, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.dynamic.b.c r30, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, java.lang.String> r31, java.lang.CharSequence r32, java.lang.Boolean r33, kotlin.jvm.functions.Function1<? super com.sumsub.sns.core.data.model.FieldName, java.lang.String> r34) {
        /*
            r6 = r26
            r7 = r27
            r1 = r30
            r0 = r33
            r2 = r34
            if (r31 != 0) goto L_0x0012
            com.sumsub.sns.presentation.utils.b$a r3 = new com.sumsub.sns.presentation.utils.b$a
            r3.<init>(r1)
            goto L_0x0014
        L_0x0012:
            r3 = r31
        L_0x0014:
            com.sumsub.sns.core.data.model.g r4 = r29.g()
            if (r2 == 0) goto L_0x0027
            com.sumsub.sns.core.data.model.FieldName r5 = com.sumsub.sns.core.data.model.FieldName.country
            java.lang.Object r5 = r2.invoke(r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r8 = r5
            goto L_0x0028
        L_0x0027:
            r8 = r7
        L_0x0028:
            java.util.Map r12 = r29.h()
            com.sumsub.ff.a r5 = com.sumsub.ff.a.f32415a
            com.sumsub.ff.core.a r5 = r5.c()
            boolean r5 = r5.g()
            if (r5 != 0) goto L_0x003e
            java.util.Map r5 = com.sumsub.sns.core.data.model.f.a((java.util.Map<java.lang.String, java.lang.String>) r12, (com.sumsub.sns.core.data.model.g) r4)
            r9 = r5
            goto L_0x003f
        L_0x003e:
            r9 = r12
        L_0x003f:
            if (r7 == 0) goto L_0x0049
            boolean r5 = r9.containsKey(r7)
            if (r5 == 0) goto L_0x0049
            r5 = r7
            goto L_0x004a
        L_0x0049:
            r5 = 0
        L_0x004a:
            java.lang.String r11 = ""
            if (r2 == 0) goto L_0x005b
            com.sumsub.sns.core.data.model.FieldName r13 = com.sumsub.sns.core.data.model.FieldName.taxResidenceCountry
            java.lang.Object r13 = r2.invoke(r13)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            r5 = r13
            goto L_0x006d
        L_0x005b:
            if (r2 == 0) goto L_0x0066
            com.sumsub.sns.core.data.model.FieldName r13 = com.sumsub.sns.core.data.model.FieldName.country
            java.lang.Object r13 = r2.invoke(r13)
            java.lang.String r13 = (java.lang.String) r13
            goto L_0x0067
        L_0x0066:
            r13 = 0
        L_0x0067:
            if (r13 != 0) goto L_0x0059
            if (r5 != 0) goto L_0x006d
            r13 = r11
            goto L_0x006e
        L_0x006d:
            r13 = r5
        L_0x006e:
            com.sumsub.sns.core.data.model.FieldName r5 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r14 = com.sumsub.sns.core.data.model.FieldName.country
            if (r5 != r14) goto L_0x0078
            r15 = r8
            goto L_0x0087
        L_0x0078:
            if (r2 == 0) goto L_0x0086
            com.sumsub.sns.core.data.model.FieldName r5 = r26.q()
            java.lang.Object r5 = r2.invoke(r5)
            java.lang.String r5 = (java.lang.String) r5
            r15 = r5
            goto L_0x0087
        L_0x0086:
            r15 = 0
        L_0x0087:
            java.util.Map r5 = r29.i()
            java.util.Map r10 = r29.j()
            r7 = r28
            com.sumsub.sns.domain.j r7 = com.sumsub.sns.presentation.utils.e.a((java.lang.String) r13, (com.sumsub.sns.core.data.model.e) r7, (com.sumsub.sns.core.data.source.dynamic.b.c) r1)
            r16 = r11
            com.sumsub.sns.core.data.model.FieldName r11 = r26.q()
            if (r11 != r14) goto L_0x00c7
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r15 = a(r0, r1, r2, r3, r4, r5)
            boolean r0 = r9.containsKey(r8)
            if (r0 == 0) goto L_0x00b1
            r17 = r8
            goto L_0x00b3
        L_0x00b1:
            r17 = 0
        L_0x00b3:
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect
            r18 = 0
            r20 = 16
            r21 = 0
            java.lang.String r14 = "appdata"
            r13 = r0
            r16 = r9
            r19 = r32
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
            goto L_0x0480
        L_0x00c7:
            com.sumsub.sns.core.data.model.FieldName r8 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r11 = com.sumsub.sns.core.data.model.FieldName.taxResidenceCountry
            if (r8 != r11) goto L_0x00f9
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r15 = a(r0, r1, r2, r3, r4, r5)
            boolean r0 = r9.containsKey(r13)
            if (r0 == 0) goto L_0x00e3
            r17 = r13
            goto L_0x00e5
        L_0x00e3:
            r17 = 0
        L_0x00e5:
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect
            r18 = 0
            r20 = 16
            r21 = 0
            java.lang.String r14 = "appdata"
            r13 = r0
            r16 = r9
            r19 = r32
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
            goto L_0x0480
        L_0x00f9:
            com.sumsub.sns.core.data.model.FieldName r8 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.gender
            if (r8 != r9) goto L_0x0132
            java.util.List r2 = a(r10)
            r4 = 0
            r5 = 8
            r7 = 0
            r0 = r26
            r1 = r30
            r6 = r7
            com.sumsub.sns.core.data.source.applicant.remote.g r18 = a(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = r10.get(r15)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x011d
            r20 = r16
            goto L_0x011f
        L_0x011d:
            r20 = r0
        L_0x011f:
            com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown
            r21 = 0
            r23 = 8
            r24 = 0
            java.lang.String r19 = "appdata"
            r17 = r0
            r22 = r32
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            goto L_0x0480
        L_0x0132:
            com.sumsub.sns.core.data.model.FieldName r8 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.email
            if (r8 != r9) goto L_0x0157
            java.lang.String r0 = "email"
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r6, r1, r0, r3)
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            java.lang.String r17 = "appdata"
            r8 = r15
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x0157:
            r8 = r15
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.phone
            if (r9 != r10) goto L_0x018d
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r2 = a(r0, r1, r2, r3, r4, r5)
            com.sumsub.sns.core.data.model.e r0 = r29.f()
            if (r0 == 0) goto L_0x0177
            java.util.Map r0 = r0.A()
            if (r0 != 0) goto L_0x017b
        L_0x0177:
            java.util.Map r0 = kotlin.collections.n0.i()
        L_0x017b:
            r4 = r0
            com.sumsub.sns.core.presentation.form.model.FormItem$Phone r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Phone
            r6 = 1
            java.lang.String r1 = "appdata"
            r0 = r9
            r3 = r12
            r5 = r27
            r7 = r8
            r8 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0480
        L_0x018d:
            boolean r9 = r26.y()
            if (r9 == 0) goto L_0x01b5
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r0 = a(r0, r1, r2, r3, r4, r5)
            com.sumsub.sns.core.presentation.form.model.FormItem$Date r1 = new com.sumsub.sns.core.presentation.form.model.FormItem$Date
            r2 = 1
            java.lang.String r3 = "appdata"
            r26 = r1
            r27 = r0
            r28 = r3
            r29 = r2
            r30 = r8
            r31 = r32
            r26.<init>(r27, r28, r29, r30, r31)
            r0 = r1
            goto L_0x0480
        L_0x01b5:
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.nationality
            if (r9 != r10) goto L_0x01db
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r7 = new com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r11 = a(r0, r1, r2, r3, r4, r5)
            r14 = 0
            r16 = 16
            r17 = 0
            java.lang.String r10 = "appdata"
            r9 = r7
            r13 = r8
            r15 = r32
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
        L_0x01d8:
            r0 = r7
            goto L_0x0480
        L_0x01db:
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.firstName
            java.lang.String r11 = "android_tetxt_cap_words"
            if (r9 == r10) goto L_0x0468
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.lastName
            if (r9 == r10) goto L_0x0468
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.middleName
            if (r9 != r10) goto L_0x01f7
            goto L_0x0468
        L_0x01f7:
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.street
            if (r9 == r10) goto L_0x044f
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.subStreet
            if (r9 == r10) goto L_0x044f
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.town
            if (r9 == r10) goto L_0x044f
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.placeOfBirth
            if (r9 == r10) goto L_0x044f
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.postCode
            if (r9 != r10) goto L_0x0221
            goto L_0x044f
        L_0x0221:
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.legalName
            if (r9 != r10) goto L_0x0243
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r6, r1, r11, r3)
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x0243:
            com.sumsub.sns.core.data.model.FieldName r9 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.tin
            r11 = 0
            r13 = 1
            if (r9 != r10) goto L_0x02d2
            com.sumsub.sns.core.data.model.FieldName r0 = r26.q()
            java.lang.String r15 = r0.getValue()
            java.lang.CharSequence r0 = r7.g()
            if (r0 == 0) goto L_0x0262
            java.lang.String r0 = r0.toString()
            r16 = r0
            goto L_0x0264
        L_0x0262:
            r16 = 0
        L_0x0264:
            java.lang.CharSequence r0 = r7.e()
            java.lang.String r17 = java.lang.String.valueOf(r0)
            java.lang.CharSequence r0 = r7.f()
            java.lang.String r21 = java.lang.String.valueOf(r0)
            boolean r0 = r26.A()
            com.sumsub.sns.core.data.source.applicant.remote.g r1 = new com.sumsub.sns.core.data.source.applicant.remote.g
            java.lang.Boolean r19 = java.lang.Boolean.valueOf(r0)
            r18 = 0
            r22 = 0
            r23 = 0
            r24 = 392(0x188, float:5.5E-43)
            r25 = 0
            java.lang.String r20 = "android_tetxt_cap_words"
            r14 = r1
            r14.<init>((java.lang.String) r15, (java.lang.String) r16, (java.lang.String) r17, (java.lang.String) r18, (java.lang.Boolean) r19, (java.lang.String) r20, (java.lang.String) r21, (java.lang.String) r22, (java.util.List) r23, (int) r24, (kotlin.jvm.internal.DefaultConstructorMarker) r25)
            java.util.List r0 = r26.o()
            if (r0 == 0) goto L_0x029d
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r13
            if (r0 != r13) goto L_0x029d
            r0 = 1
            goto L_0x029e
        L_0x029d:
            r0 = 0
        L_0x029e:
            if (r0 == 0) goto L_0x02a7
            java.util.List r10 = r26.o()
        L_0x02a4:
            r21 = r10
            goto L_0x02bc
        L_0x02a7:
            java.lang.String r0 = r26.m()
            if (r0 == 0) goto L_0x02ba
            java.lang.String[] r0 = new java.lang.String[r13]
            java.lang.String r2 = r26.m()
            r0[r11] = r2
            java.util.ArrayList r10 = kotlin.collections.r.f(r0)
            goto L_0x02a4
        L_0x02ba:
            r21 = 0
        L_0x02bc:
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r22 = 8
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r16 = r1
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x02d2:
            com.sumsub.sns.core.data.model.FieldName r7 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.countryOfBirth
            if (r7 != r9) goto L_0x02f7
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r7 = new com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r11 = a(r0, r1, r2, r3, r4, r5)
            r14 = 0
            r16 = 16
            r17 = 0
            java.lang.String r10 = "appdata"
            r9 = r7
            r13 = r8
            r15 = r32
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x01d8
        L_0x02f7:
            com.sumsub.sns.core.data.model.FieldName r7 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r10 = com.sumsub.sns.core.data.model.FieldName.stateOfBirth
            if (r7 != r10) goto L_0x037d
            if (r2 == 0) goto L_0x030c
            java.lang.Object r2 = r2.invoke(r9)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x030a
            goto L_0x030c
        L_0x030a:
            r10 = r2
            goto L_0x0314
        L_0x030c:
            if (r4 == 0) goto L_0x0313
            java.lang.String r10 = com.sumsub.sns.presentation.utils.g.a(r4, r9)
            goto L_0x0314
        L_0x0313:
            r10 = 0
        L_0x0314:
            java.lang.Object r2 = r5.get(r10)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto L_0x0320
            java.util.Map r2 = kotlin.collections.n0.i()
        L_0x0320:
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L_0x0347
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r0, r1, r2, r3, r4, r5)
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x0347:
            java.util.List r4 = a(r2)
            boolean r5 = r26.A()
            if (r5 != 0) goto L_0x0360
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r5)
            if (r0 == 0) goto L_0x0361
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ r13
            if (r0 == 0) goto L_0x0361
        L_0x0360:
            r11 = 1
        L_0x0361:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r6, r1, r4, r3, r0)
            com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown
            r19 = 0
            r21 = 8
            r22 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            goto L_0x0480
        L_0x037d:
            com.sumsub.sns.core.data.model.FieldName r7 = r26.q()
            com.sumsub.sns.core.data.model.FieldName r9 = com.sumsub.sns.core.data.model.FieldName.state
            if (r7 != r9) goto L_0x0403
            if (r2 == 0) goto L_0x0392
            java.lang.Object r2 = r2.invoke(r14)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x0390
            goto L_0x0392
        L_0x0390:
            r10 = r2
            goto L_0x039a
        L_0x0392:
            if (r4 == 0) goto L_0x0399
            java.lang.String r10 = com.sumsub.sns.presentation.utils.g.a(r4, r14)
            goto L_0x039a
        L_0x0399:
            r10 = 0
        L_0x039a:
            java.lang.Object r2 = r5.get(r10)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto L_0x03a6
            java.util.Map r2 = kotlin.collections.n0.i()
        L_0x03a6:
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L_0x03cd
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r0, r1, r2, r3, r4, r5)
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x03cd:
            java.util.List r4 = a(r2)
            boolean r5 = r26.A()
            if (r5 != 0) goto L_0x03e6
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r5)
            if (r0 == 0) goto L_0x03e7
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ r13
            if (r0 == 0) goto L_0x03e7
        L_0x03e6:
            r11 = 1
        L_0x03e7:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r6, r1, r4, r3, r0)
            com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown
            r19 = 0
            r21 = 8
            r22 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            goto L_0x0480
        L_0x0403:
            r2 = 0
            r4 = 2
            r5 = 0
            r0 = r26
            r1 = r30
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r0, r1, r2, r3, r4, r5)
            java.util.List r0 = r26.o()
            if (r0 == 0) goto L_0x041d
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r13
            if (r0 != r13) goto L_0x041d
            r0 = 1
            goto L_0x041e
        L_0x041d:
            r0 = 0
        L_0x041e:
            if (r0 == 0) goto L_0x0427
            java.util.List r10 = r26.o()
        L_0x0424:
            r21 = r10
            goto L_0x043c
        L_0x0427:
            java.lang.String r0 = r26.m()
            if (r0 == 0) goto L_0x043a
            java.lang.String[] r0 = new java.lang.String[r13]
            java.lang.String r1 = r26.m()
            r0[r11] = r1
            java.util.ArrayList r10 = kotlin.collections.r.f(r0)
            goto L_0x0424
        L_0x043a:
            r21 = 0
        L_0x043c:
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r22 = 8
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x044f:
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r6, r1, r11, r3)
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L_0x0480
        L_0x0468:
            com.sumsub.sns.core.data.source.applicant.remote.g r16 = a(r6, r1, r11, r3)
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r19 = 0
            r21 = 0
            r22 = 40
            r23 = 0
            java.lang.String r17 = "appdata"
            r15 = r0
            r18 = r8
            r20 = r32
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
        L_0x0480:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.utils.b.a(com.sumsub.sns.core.data.model.h$d, java.lang.String, com.sumsub.sns.core.data.model.e, com.sumsub.sns.domain.c, com.sumsub.sns.core.data.source.dynamic.b$c, kotlin.jvm.functions.Function2, java.lang.CharSequence, java.lang.Boolean, kotlin.jvm.functions.Function1):com.sumsub.sns.core.presentation.form.model.FormItem");
    }

    static /* synthetic */ g a(h.d dVar, b.c cVar, List list, Function2 function2, Boolean bool, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bool = null;
        }
        return a(dVar, cVar, list, function2, bool);
    }

    private static final g a(h.d dVar, b.c cVar, List<m> list, Function2<? super String, ? super String, String> function2, Boolean bool) {
        Function2<? super String, ? super String, String> function22 = function2;
        return new g(dVar.q().getValue(), function22.invoke("field", dVar.q().getValue()), function22.invoke("hint", dVar.q().getValue()), (String) null, Boolean.valueOf(bool != null ? bool.booleanValue() : dVar.A()), (String) null, a(dVar, cVar), (String) null, (List) list, (int) f.SDK_ASSET_ILLUSTRATION_CODE_ACCOUNT_VERIFICATION_VALUE, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ g a(h.d dVar, b.c cVar, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return a(dVar, cVar, str, function2);
    }

    private static final g a(h.d dVar, b.c cVar, String str, Function2<? super String, ? super String, String> function2) {
        return new g(dVar.b(), function2.invoke("field", dVar.q().getValue()), function2.invoke("hint", dVar.q().getValue()), (String) null, Boolean.valueOf(dVar.A()), str, a(dVar, cVar), (String) null, (List) null, 392, (DefaultConstructorMarker) null);
    }

    private static final String a(h.d dVar, b.c cVar) {
        String s10 = dVar.s();
        if (s10 != null) {
            return s10;
        }
        if (dVar.A()) {
            return cVar.a("sns_data_placeholder_required");
        }
        return cVar.a("sns_data_placeholder_optional");
    }

    private static final List<m> a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry next : map.entrySet()) {
            arrayList.add(new m((String) next.getKey(), (String) next.getValue()));
        }
        return arrayList;
    }
}
