package com.sumsub.sns.presentation.screen.questionnary.model;

import com.sumsub.sns.core.data.model.FieldType;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.data.source.applicant.remote.p;
import com.sumsub.sns.core.data.source.applicant.remote.r;
import com.sumsub.sns.core.data.source.applicant.remote.t;
import com.sumsub.sns.core.data.source.applicant.remote.w;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.CountriesData;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a8\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\u001a<\u0010\n\u001a\u0004\u0018\u00010\u000f*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", "countriesData", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "initialValues", "", "", "strings", "", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "a", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "sectionId", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "questionnaire", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class b {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f35982a;

        static {
            int[] iArr = new int[FieldType.values().length];
            iArr[FieldType.text.ordinal()] = 1;
            iArr[FieldType.textArea.ordinal()] = 2;
            iArr[FieldType.phone.ordinal()] = 3;
            iArr[FieldType.date.ordinal()] = 4;
            iArr[FieldType.dateTime.ordinal()] = 5;
            iArr[FieldType.bool.ordinal()] = 6;
            iArr[FieldType.select.ordinal()] = 7;
            iArr[FieldType.selectDropdown.ordinal()] = 8;
            iArr[FieldType.multiSelect.ordinal()] = 9;
            iArr[FieldType.countrySelect.ordinal()] = 10;
            iArr[FieldType.fileAttachment.ordinal()] = 11;
            iArr[FieldType.multiFileAttachments.ordinal()] = 12;
            f35982a = iArr;
        }
    }

    @NotNull
    public static final List<HostViewModel.Page> a(@NotNull r rVar, @NotNull CountriesData countriesData, t tVar, @NotNull Map<String, String> map) {
        p pVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        List<p> e10;
        T t10;
        ArrayList arrayList3 = new ArrayList();
        if (tVar == null || (e10 = tVar.e()) == null) {
            pVar = null;
        } else {
            Iterator<T> it = e10.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a(((p) t10).c(), rVar.o())) {
                    break;
                }
            }
            pVar = (p) t10;
        }
        List<w> u10 = rVar.u();
        if (u10 != null) {
            int i10 = 0;
            loop1:
            while (true) {
                arrayList2 = null;
                for (T next : u10) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        r.t();
                    }
                    w wVar = (w) next;
                    if (Intrinsics.a(wVar.l(), Boolean.TRUE)) {
                        if (arrayList2 != null) {
                            arrayList3.add(new HostViewModel.Page(arrayList3.size(), rVar.w(), rVar.m(), new ArrayList(arrayList2)));
                        }
                        i10 = i11;
                    } else {
                        g gVar = r8;
                        g gVar2 = new g((String) null, wVar.t(), wVar.n(), "section", Boolean.FALSE, (String) null, (String) null, wVar.h(), (List) null, 256, (DefaultConstructorMarker) null);
                        String p10 = wVar.p();
                        if (p10 == null) {
                            p10 = "sectionId";
                        }
                        FormItem.Section section = new FormItem.Section(gVar, p10);
                        section.setCondition(wVar.h());
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(section);
                        List<g> r10 = wVar.r();
                        if (r10 != null) {
                            for (g gVar3 : r10) {
                                String p11 = wVar.p();
                                if (p11 == null) {
                                    p11 = "";
                                }
                                FormItem a10 = a(gVar3, p11, countriesData, pVar, map);
                                if (a10 != null) {
                                    arrayList2.add(a10);
                                }
                            }
                        }
                        CountriesData countriesData2 = countriesData;
                        Map<String, String> map2 = map;
                        i10 = i11;
                    }
                }
                break loop1;
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            int size = arrayList3.size();
            String w10 = rVar.w();
            String m10 = rVar.m();
            List T0 = z.T0(arrayList);
            if (T0 == null) {
                T0 = r.j();
            }
            arrayList3.add(new HostViewModel.Page(size, w10, m10, new ArrayList(T0)));
        }
        return arrayList3;
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [com.sumsub.sns.core.presentation.form.model.FormItem] */
    /* JADX WARNING: type inference failed for: r9v1 */
    /* JADX WARNING: type inference failed for: r9v5 */
    /* JADX WARNING: type inference failed for: r0v31, types: [com.sumsub.sns.core.presentation.form.model.FormItem$Text] */
    /* JADX WARNING: type inference failed for: r0v32, types: [com.sumsub.sns.core.presentation.form.model.FormItem$TextArea] */
    /* JADX WARNING: type inference failed for: r0v33, types: [com.sumsub.sns.core.presentation.form.model.FormItem$Date] */
    /* JADX WARNING: type inference failed for: r0v34, types: [com.sumsub.sns.core.presentation.form.model.FormItem$DateTime] */
    /* JADX WARNING: type inference failed for: r0v35, types: [com.sumsub.sns.core.presentation.form.model.FormItem$Bool] */
    /* JADX WARNING: type inference failed for: r0v36, types: [com.sumsub.sns.core.presentation.form.model.FormItem$Select] */
    /* JADX WARNING: type inference failed for: r0v37, types: [com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown] */
    /* JADX WARNING: type inference failed for: r0v38, types: [com.sumsub.sns.core.presentation.form.model.FormItem$MultiSelect] */
    /* JADX WARNING: type inference failed for: r0v39, types: [com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect] */
    /* JADX WARNING: type inference failed for: r0v40, types: [com.sumsub.sns.core.presentation.form.model.FormItem$FileAttachment] */
    /* JADX WARNING: type inference failed for: r0v41, types: [com.sumsub.sns.core.presentation.form.model.FormItem$MultiFileAttachments] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0040, code lost:
        if (r3 == false) goto L_0x0042;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.presentation.form.model.FormItem a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.applicant.remote.g r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.model.CountriesData r26, com.sumsub.sns.core.data.source.applicant.remote.p r27, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r28) {
        /*
            r2 = r25
            r0 = r27
            r1 = r28
            com.sumsub.sns.core.data.model.FieldType r3 = com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt.typeEnum(r24)
            if (r3 != 0) goto L_0x000e
            r3 = -1
            goto L_0x0016
        L_0x000e:
            int[] r4 = com.sumsub.sns.presentation.screen.questionnary.model.b.a.f35982a
            int r3 = r3.ordinal()
            r3 = r4[r3]
        L_0x0016:
            java.lang.String r4 = "sns_quiestionnaire_action_addFile"
            r11 = 0
            switch(r3) {
                case -1: goto L_0x025a;
                case 0: goto L_0x001c;
                case 1: goto L_0x01f1;
                case 2: goto L_0x01d4;
                case 3: goto L_0x018f;
                case 4: goto L_0x0171;
                case 5: goto L_0x0154;
                case 6: goto L_0x0137;
                case 7: goto L_0x011a;
                case 8: goto L_0x00fc;
                case 9: goto L_0x00de;
                case 10: goto L_0x00b1;
                case 11: goto L_0x008d;
                case 12: goto L_0x0022;
                default: goto L_0x001c;
            }
        L_0x001c:
            sk.r r0 = new sk.r
            r0.<init>()
            throw r0
        L_0x0022:
            java.lang.Boolean r3 = r24.v()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r5)
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L_0x0042
            java.lang.String r3 = r24.n()
            if (r3 == 0) goto L_0x003f
            int r3 = r3.length()
            if (r3 != 0) goto L_0x003d
            goto L_0x003f
        L_0x003d:
            r3 = 0
            goto L_0x0040
        L_0x003f:
            r3 = 1
        L_0x0040:
            if (r3 != 0) goto L_0x0043
        L_0x0042:
            r5 = 1
        L_0x0043:
            if (r5 == 0) goto L_0x0048
            r3 = r24
            goto L_0x0049
        L_0x0048:
            r3 = r11
        L_0x0049:
            if (r3 != 0) goto L_0x0064
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 479(0x1df, float:6.71E-43)
            r23 = 0
            java.lang.String r18 = "min_value:1"
            r12 = r24
            com.sumsub.sns.core.data.source.applicant.remote.g r3 = com.sumsub.sns.core.data.source.applicant.remote.g.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
        L_0x0064:
            if (r0 == 0) goto L_0x0070
            java.lang.String r5 = r24.p()
            java.util.List r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.b(r0, r2, r5)
            r5 = r0
            goto L_0x0071
        L_0x0070:
            r5 = r11
        L_0x0071:
            java.lang.Object r0 = r1.get(r4)
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            com.sumsub.sns.core.presentation.form.model.FormItem$MultiFileAttachments r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$MultiFileAttachments
            r6 = 0
            r7 = 0
            r8 = 48
            r10 = 0
            r0 = r9
            r1 = r3
            r2 = r25
            r3 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x025b
        L_0x008d:
            com.sumsub.sns.core.presentation.form.model.FormItem$FileAttachment r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$FileAttachment
            if (r0 == 0) goto L_0x009b
            java.lang.String r3 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r3)
            r3 = r0
            goto L_0x009c
        L_0x009b:
            r3 = r11
        L_0x009c:
            java.lang.Object r0 = r1.get(r4)
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            r5 = 0
            r6 = 16
            r7 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x025b
        L_0x00b1:
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.util.Map r1 = r1.h()
            if (r1 != 0) goto L_0x00c1
            java.util.Map r1 = kotlin.collections.n0.i()
        L_0x00c1:
            r3 = r1
            if (r0 == 0) goto L_0x00ce
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r4 = r0
            goto L_0x00cf
        L_0x00ce:
            r4 = r11
        L_0x00cf:
            r5 = 1
            r6 = 0
            r7 = 32
            r8 = 0
            r0 = r9
            r1 = r25
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x025b
        L_0x00de:
            com.sumsub.sns.core.presentation.form.model.FormItem$MultiSelect r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$MultiSelect
            if (r0 == 0) goto L_0x00ec
            java.lang.String r1 = r24.p()
            java.util.List r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.b(r0, r2, r1)
            r3 = r0
            goto L_0x00ed
        L_0x00ec:
            r3 = r11
        L_0x00ed:
            r4 = 0
            r5 = 0
            r6 = 24
            r7 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x025b
        L_0x00fc:
            com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$SelectDropdown
            if (r0 == 0) goto L_0x010a
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r3 = r0
            goto L_0x010b
        L_0x010a:
            r3 = r11
        L_0x010b:
            r4 = 0
            r5 = 0
            r6 = 24
            r7 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x025b
        L_0x011a:
            com.sumsub.sns.core.presentation.form.model.FormItem$Select r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Select
            if (r0 == 0) goto L_0x0128
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r3 = r0
            goto L_0x0129
        L_0x0128:
            r3 = r11
        L_0x0129:
            r4 = 0
            r5 = 8
            r6 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L_0x025b
        L_0x0137:
            com.sumsub.sns.core.presentation.form.model.FormItem$Bool r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Bool
            if (r0 == 0) goto L_0x0145
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r3 = r0
            goto L_0x0146
        L_0x0145:
            r3 = r11
        L_0x0146:
            r4 = 0
            r5 = 8
            r6 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L_0x025b
        L_0x0154:
            com.sumsub.sns.core.presentation.form.model.FormItem$DateTime r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$DateTime
            if (r0 == 0) goto L_0x0162
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r3 = r0
            goto L_0x0163
        L_0x0162:
            r3 = r11
        L_0x0163:
            r4 = 0
            r5 = 8
            r6 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L_0x025b
        L_0x0171:
            com.sumsub.sns.core.presentation.form.model.FormItem$Date r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Date
            r3 = 0
            if (r0 == 0) goto L_0x0180
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r4 = r0
            goto L_0x0181
        L_0x0180:
            r4 = r11
        L_0x0181:
            r5 = 0
            r6 = 20
            r7 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x025b
        L_0x018f:
            com.sumsub.sns.core.presentation.form.model.FormItem$Phone r12 = new com.sumsub.sns.core.presentation.form.model.FormItem$Phone
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.util.Map r1 = r1.h()
            if (r1 != 0) goto L_0x019f
            java.util.Map r1 = kotlin.collections.n0.i()
        L_0x019f:
            r3 = r1
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.util.Map r1 = r1.k()
            if (r1 != 0) goto L_0x01ae
            java.util.Map r1 = kotlin.collections.n0.i()
        L_0x01ae:
            r4 = r1
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.lang.String r5 = r1.i()
            r6 = 0
            if (r0 == 0) goto L_0x01c4
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r7 = r0
            goto L_0x01c5
        L_0x01c4:
            r7 = r11
        L_0x01c5:
            r8 = 0
            r9 = 160(0xa0, float:2.24E-43)
            r10 = 0
            r0 = r12
            r1 = r25
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x01d1:
            r9 = r12
            goto L_0x025b
        L_0x01d4:
            com.sumsub.sns.core.presentation.form.model.FormItem$TextArea r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$TextArea
            if (r0 == 0) goto L_0x01e2
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r3 = r0
            goto L_0x01e3
        L_0x01e2:
            r3 = r11
        L_0x01e3:
            r4 = 0
            r5 = 8
            r6 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L_0x025b
        L_0x01f1:
            com.sumsub.sns.core.data.model.o r1 = com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt.getFieldFormat(r24)
            boolean r1 = r1 instanceof com.sumsub.sns.core.data.model.o.m
            if (r1 == 0) goto L_0x023c
            com.sumsub.sns.core.presentation.form.model.FormItem$Phone r12 = new com.sumsub.sns.core.presentation.form.model.FormItem$Phone
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.util.Map r1 = r1.h()
            if (r1 != 0) goto L_0x0209
            java.util.Map r1 = kotlin.collections.n0.i()
        L_0x0209:
            r3 = r1
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.util.Map r1 = r1.k()
            if (r1 != 0) goto L_0x0218
            java.util.Map r1 = kotlin.collections.n0.i()
        L_0x0218:
            r4 = r1
            com.sumsub.sns.core.domain.b r1 = r26.getCountriesData()
            java.lang.String r5 = r1.i()
            r6 = 0
            if (r0 == 0) goto L_0x022e
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r7 = r0
            goto L_0x022f
        L_0x022e:
            r7 = r11
        L_0x022f:
            r8 = 0
            r9 = 160(0xa0, float:2.24E-43)
            r10 = 0
            r0 = r12
            r1 = r25
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L_0x01d1
        L_0x023c:
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r9 = new com.sumsub.sns.core.presentation.form.model.FormItem$Text
            if (r0 == 0) goto L_0x024a
            java.lang.String r1 = r24.p()
            java.lang.String r0 = com.sumsub.sns.presentation.screen.questionnary.model.c.a(r0, r2, r1)
            r3 = r0
            goto L_0x024b
        L_0x024a:
            r3 = r11
        L_0x024b:
            r4 = 1
            r5 = 0
            r6 = 0
            r7 = 48
            r8 = 0
            r0 = r9
            r1 = r24
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x025b
        L_0x025a:
            r9 = r11
        L_0x025b:
            if (r9 == 0) goto L_0x0265
            java.lang.String r0 = r24.j()
            r9.setCondition(r0)
            r11 = r9
        L_0x0265:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.questionnary.model.b.a(com.sumsub.sns.core.data.source.applicant.remote.g, java.lang.String, com.sumsub.sns.core.presentation.form.model.CountriesData, com.sumsub.sns.core.data.source.applicant.remote.p, java.util.Map):com.sumsub.sns.core.presentation.form.model.FormItem");
    }
}
