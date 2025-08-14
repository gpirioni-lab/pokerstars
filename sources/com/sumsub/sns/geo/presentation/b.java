package com.sumsub.sns.geo.presentation;

import com.sumsub.sns.core.data.model.FieldName;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a6\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0003H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0000H\u0002¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/geo/presentation/a;", "Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", "countriesData", "", "", "countryStates", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "a", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class b {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f35016a;

        static {
            int[] iArr = new int[FieldName.values().length];
            iArr[FieldName.country.ordinal()] = 1;
            iArr[FieldName.town.ordinal()] = 2;
            iArr[FieldName.street.ordinal()] = 3;
            iArr[FieldName.subStreet.ordinal()] = 4;
            iArr[FieldName.postCode.ordinal()] = 5;
            iArr[FieldName.flatNumber.ordinal()] = 6;
            iArr[FieldName.buildingNumber.ordinal()] = 7;
            iArr[FieldName.state.ordinal()] = 8;
            f35016a = iArr;
        }
    }

    /* JADX WARNING: type inference failed for: r20v0, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r4v11, types: [java.util.Collection, java.util.ArrayList] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.presentation.form.model.FormItem a(@org.jetbrains.annotations.NotNull com.sumsub.sns.geo.presentation.a r23, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.model.CountriesData r24, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>> r25) {
        /*
            com.sumsub.sns.core.data.source.applicant.remote.g r2 = a(r23)
            com.sumsub.sns.core.data.model.h$d r0 = r23.g()
            com.sumsub.sns.core.data.model.FieldName r0 = r0.q()
            int[] r1 = com.sumsub.sns.geo.presentation.b.a.f35016a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r3 = 1
            r4 = 0
            switch(r0) {
                case 1: goto L_0x012f;
                case 2: goto L_0x00fb;
                case 3: goto L_0x00d8;
                case 4: goto L_0x00d8;
                case 5: goto L_0x00d8;
                case 6: goto L_0x00d8;
                case 7: goto L_0x00d8;
                case 8: goto L_0x001c;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x0169
        L_0x001c:
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x0028
            java.lang.String r0 = r0.toString()
            r8 = r0
            goto L_0x0029
        L_0x0028:
            r8 = r4
        L_0x0029:
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x0038
            boolean r0 = kotlin.text.r.E(r0)
            if (r0 == 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r9 = 0
            goto L_0x0039
        L_0x0038:
            r9 = 1
        L_0x0039:
            java.lang.CharSequence r10 = r23.f()
            com.sumsub.sns.core.data.model.h$d r0 = r23.g()
            com.sumsub.sns.core.data.model.FieldName r0 = r0.q()
            java.lang.String r12 = r0.getValue()
            java.lang.CharSequence r0 = r23.i()
            if (r0 == 0) goto L_0x0055
            java.lang.String r0 = r0.toString()
            r13 = r0
            goto L_0x0056
        L_0x0055:
            r13 = r4
        L_0x0056:
            java.lang.CharSequence r0 = r23.h()
            if (r0 == 0) goto L_0x0062
            java.lang.String r0 = r0.toString()
            r14 = r0
            goto L_0x0063
        L_0x0062:
            r14 = r4
        L_0x0063:
            r15 = 0
            com.sumsub.sns.core.data.model.h$d r0 = r23.g()
            boolean r0 = r0.A()
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r0)
            r17 = 0
            r18 = 0
            r19 = 0
            com.sumsub.sns.core.domain.b r0 = r24.getCountriesData()
            java.lang.String r0 = r0.i()
            if (r0 != 0) goto L_0x0082
            java.lang.String r0 = ""
        L_0x0082:
            r1 = r25
            java.lang.Object r0 = r1.get(r0)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x00c2
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto L_0x00c2
            java.util.ArrayList r4 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.s.u(r0, r1)
            r4.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x00a1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00c2
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.sumsub.sns.core.data.source.applicant.remote.m r2 = new com.sumsub.sns.core.data.source.applicant.remote.m
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r2.<init>(r3, r1)
            r4.add(r2)
            goto L_0x00a1
        L_0x00c2:
            r20 = r4
            com.sumsub.sns.core.data.source.applicant.remote.g r6 = new com.sumsub.sns.core.data.source.applicant.remote.g
            r21 = 232(0xe8, float:3.25E-43)
            r22 = 0
            r11 = r6
            r11.<init>((java.lang.String) r12, (java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.Boolean) r16, (java.lang.String) r17, (java.lang.String) r18, (java.lang.String) r19, (java.util.List) r20, (int) r21, (kotlin.jvm.internal.DefaultConstructorMarker) r22)
            com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown r4 = new com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown
            java.lang.String r7 = "geo+poa"
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10)
            goto L_0x0169
        L_0x00d8:
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x00e4
            java.lang.String r0 = r0.toString()
            r3 = r0
            goto L_0x00e5
        L_0x00e4:
            r3 = r4
        L_0x00e5:
            java.lang.CharSequence r5 = r23.f()
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r4 = 0
            r6 = 0
            r7 = 40
            r8 = 0
            java.lang.String r10 = "geo+poa"
            r0 = r9
            r1 = r2
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
        L_0x00f8:
            r4 = r9
            goto L_0x0169
        L_0x00fb:
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x0106
            java.lang.String r0 = r0.toString()
            r4 = r0
        L_0x0106:
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x0115
            boolean r0 = kotlin.text.r.E(r0)
            if (r0 == 0) goto L_0x0113
            goto L_0x0115
        L_0x0113:
            r5 = 0
            goto L_0x0116
        L_0x0115:
            r5 = 1
        L_0x0116:
            java.lang.CharSequence r6 = r23.f()
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            r7 = 0
            r8 = 32
            r10 = 0
            java.lang.String r3 = "geo+poa"
            r0 = r9
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x00f8
        L_0x012f:
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r7 = new com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect
            com.sumsub.sns.core.domain.b r0 = r24.getCountriesData()
            java.util.Map r0 = r0.h()
            if (r0 != 0) goto L_0x013f
            java.util.Map r0 = kotlin.collections.n0.i()
        L_0x013f:
            r5 = r0
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x014b
            java.lang.String r0 = r0.toString()
            r4 = r0
        L_0x014b:
            java.lang.CharSequence r0 = r23.j()
            if (r0 == 0) goto L_0x015a
            boolean r0 = kotlin.text.r.E(r0)
            if (r0 == 0) goto L_0x0158
            goto L_0x015a
        L_0x0158:
            r6 = 0
            goto L_0x015b
        L_0x015a:
            r6 = 1
        L_0x015b:
            java.lang.CharSequence r8 = r23.f()
            java.lang.String r1 = "geo+poa"
            r0 = r7
            r3 = r5
            r5 = r6
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r4 = r7
        L_0x0169:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.geo.presentation.b.a(com.sumsub.sns.geo.presentation.a, com.sumsub.sns.core.presentation.form.model.CountriesData, java.util.Map):com.sumsub.sns.core.presentation.form.model.FormItem");
    }

    private static final g a(a aVar) {
        String b10 = aVar.g().b();
        CharSequence i10 = aVar.i();
        String obj = i10 != null ? i10.toString() : null;
        CharSequence h10 = aVar.h();
        return new g(b10, obj, h10 != null ? h10.toString() : null, (String) null, Boolean.valueOf(aVar.g().A()), "android_tetxt_cap_words", (String) null, (String) null, (List) null, 456, (DefaultConstructorMarker) null);
    }
}
