package com.sumsub.sns.core.presentation.form.model;

import com.sumsub.sns.core.presentation.form.FieldId;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tJB\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002J(\u0010\u0012\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0002¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator;", "", "()V", "checkConditions", "Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator$CheckResult;", "items", "", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "valueCache", "Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator$ItemValueCache;", "isShouldBeVisible", "", "item", "invisibleSections", "", "", "invisibleItems", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "findItem", "sectionId", "itemId", "CheckResult", "ItemValueCache", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConditionValidator {
    @NotNull
    public static final ConditionValidator INSTANCE = new ConditionValidator();

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0003HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator$CheckResult;", "", "", "", "component1", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "component2", "toString", "", "hashCode", "other", "", "equals", "illegalSectionIds", "Ljava/util/Set;", "getIllegalSectionIds", "()Ljava/util/Set;", "illegalItemIds", "getIllegalItemIds", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class CheckResult {
        @NotNull
        private final Set<FieldId> illegalItemIds;
        @NotNull
        private final Set<String> illegalSectionIds;

        public CheckResult(@NotNull Set<String> set, @NotNull Set<FieldId> set2) {
            this.illegalSectionIds = set;
            this.illegalItemIds = set2;
        }

        @NotNull
        public final Set<String> component1() {
            return this.illegalSectionIds;
        }

        @NotNull
        public final Set<FieldId> component2() {
            return this.illegalItemIds;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CheckResult)) {
                return false;
            }
            CheckResult checkResult = (CheckResult) obj;
            return Intrinsics.a(this.illegalSectionIds, checkResult.illegalSectionIds) && Intrinsics.a(this.illegalItemIds, checkResult.illegalItemIds);
        }

        @NotNull
        public final Set<FieldId> getIllegalItemIds() {
            return this.illegalItemIds;
        }

        @NotNull
        public final Set<String> getIllegalSectionIds() {
            return this.illegalSectionIds;
        }

        public int hashCode() {
            return (this.illegalSectionIds.hashCode() * 31) + this.illegalItemIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckResult(illegalSectionIds=" + this.illegalSectionIds + ", illegalItemIds=" + this.illegalItemIds + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J \u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator$ItemValueCache;", "", "valueFor", "", "sectionId", "itemId", "valuesFor", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface ItemValueCache {
        String valueFor(@NotNull String str, @NotNull String str2);

        List<String> valuesFor(@NotNull String str, @NotNull String str2);
    }

    private ConditionValidator() {
    }

    private final FormItem findItem(List<? extends FormItem> list, String str, String str2) {
        T t10;
        boolean z10;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            FormItem formItem = (FormItem) t10;
            if (!Intrinsics.a(formItem.getSectionId(), str) || !Intrinsics.a(formItem.getItem().p(), str2)) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (FormItem) t10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0092, code lost:
        if (r5 != false) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e8, code lost:
        if (r10 != false) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0119, code lost:
        if (r5 == false) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0145, code lost:
        if (r5 == false) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0179, code lost:
        if (r5 == false) goto L_0x017c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean isShouldBeVisible(com.sumsub.sns.core.presentation.form.model.FormItem r17, java.util.List<? extends com.sumsub.sns.core.presentation.form.model.FormItem> r18, java.util.Set<java.lang.String> r19, java.util.Set<com.sumsub.sns.core.presentation.form.FieldId> r20, com.sumsub.sns.core.presentation.form.model.ConditionValidator.ItemValueCache r21) {
        /*
            r16 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = r17.getCondition()
            r6 = 1
            if (r4 == 0) goto L_0x001c
            int r4 = r4.length()
            if (r4 <= 0) goto L_0x0017
            r4 = 1
            goto L_0x0018
        L_0x0017:
            r4 = 0
        L_0x0018:
            if (r4 != r6) goto L_0x001c
            r4 = 1
            goto L_0x001d
        L_0x001c:
            r4 = 0
        L_0x001d:
            if (r4 == 0) goto L_0x01c7
            java.lang.String r4 = r17.getCondition()
            java.lang.String r7 = r17.getCondition()
            java.util.List r7 = com.sumsub.sns.core.presentation.form.model.ConditionsKt.parseStatements(r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r9 = kotlin.collections.s.u(r7, r9)
            r8.<init>(r9)
            java.util.Iterator r7 = r7.iterator()
            r9 = r4
        L_0x003b:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L_0x01b0
            java.lang.Object r4 = r7.next()
            com.sumsub.sns.core.presentation.form.model.CheckCondition r4 = (com.sumsub.sns.core.presentation.form.model.CheckCondition) r4
            com.sumsub.sns.core.presentation.form.model.ConditionValidator r10 = INSTANCE
            java.lang.String r11 = r4.getSectionId()
            java.lang.String r12 = r4.getItemId()
            com.sumsub.sns.core.presentation.form.model.FormItem r11 = r10.findItem(r0, r11, r12)
            java.lang.String r12 = ""
            r13 = 0
            if (r11 == 0) goto L_0x0095
            java.lang.String r14 = r11.getSectionId()
            if (r14 != 0) goto L_0x0061
            r14 = r12
        L_0x0061:
            com.sumsub.sns.core.data.source.applicant.remote.g r11 = r11.getItem()
            java.lang.String r11 = r11.p()
            if (r11 != 0) goto L_0x006c
            r11 = r12
        L_0x006c:
            java.lang.String r11 = r3.valueFor(r14, r11)
            if (r11 == 0) goto L_0x0095
            com.sumsub.sns.core.presentation.form.FieldId r14 = new com.sumsub.sns.core.presentation.form.FieldId
            java.lang.String r15 = r4.getSectionId()
            java.lang.String r5 = r4.getItemId()
            r14.<init>(r15, r5)
            boolean r5 = r2.contains(r14)
            if (r5 != 0) goto L_0x0091
            java.lang.String r5 = r4.getSectionId()
            boolean r5 = r1.contains(r5)
            if (r5 != 0) goto L_0x0091
            r5 = 1
            goto L_0x0092
        L_0x0091:
            r5 = 0
        L_0x0092:
            if (r5 == 0) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r11 = r13
        L_0x0096:
            java.lang.String r5 = r4.getSectionId()
            java.lang.String r14 = r4.getItemId()
            com.sumsub.sns.core.presentation.form.model.FormItem r5 = r10.findItem(r0, r5, r14)
            if (r5 == 0) goto L_0x00eb
            java.lang.String r10 = r5.getSectionId()
            if (r10 != 0) goto L_0x00ab
            r10 = r12
        L_0x00ab:
            com.sumsub.sns.core.data.source.applicant.remote.g r5 = r5.getItem()
            java.lang.String r5 = r5.p()
            if (r5 != 0) goto L_0x00b6
            goto L_0x00b7
        L_0x00b6:
            r12 = r5
        L_0x00b7:
            java.util.List r5 = r3.valuesFor(r10, r12)
            if (r5 == 0) goto L_0x00eb
            boolean r10 = r5.isEmpty()
            r10 = r10 ^ r6
            if (r10 == 0) goto L_0x00c5
            goto L_0x00c6
        L_0x00c5:
            r5 = r13
        L_0x00c6:
            if (r5 == 0) goto L_0x00eb
            com.sumsub.sns.core.presentation.form.FieldId r10 = new com.sumsub.sns.core.presentation.form.FieldId
            java.lang.String r12 = r4.getSectionId()
            java.lang.String r14 = r4.getItemId()
            r10.<init>(r12, r14)
            boolean r10 = r2.contains(r10)
            if (r10 != 0) goto L_0x00e7
            java.lang.String r10 = r4.getSectionId()
            boolean r10 = r1.contains(r10)
            if (r10 != 0) goto L_0x00e7
            r10 = 1
            goto L_0x00e8
        L_0x00e7:
            r10 = 0
        L_0x00e8:
            if (r10 == 0) goto L_0x00eb
            goto L_0x00ec
        L_0x00eb:
            r5 = r13
        L_0x00ec:
            boolean r10 = r4 instanceof com.sumsub.sns.core.presentation.form.model.CheckCondition.EqualCheck
            if (r10 == 0) goto L_0x011d
            r10 = r4
            com.sumsub.sns.core.presentation.form.model.CheckCondition$EqualCheck r10 = (com.sumsub.sns.core.presentation.form.model.CheckCondition.EqualCheck) r10
            java.lang.String r12 = r10.getOptionShouldBeEqualCheck()
            java.lang.CharSequence r12 = kotlin.text.s.n1(r12)
            java.lang.String r12 = r12.toString()
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r12)
            if (r5 == 0) goto L_0x0116
            java.lang.String r10 = r10.getOptionShouldBeEqualCheck()
            java.lang.CharSequence r10 = kotlin.text.s.n1(r10)
            java.lang.String r10 = r10.toString()
            boolean r5 = r5.contains(r10)
            goto L_0x0117
        L_0x0116:
            r5 = 0
        L_0x0117:
            if (r11 != 0) goto L_0x017e
            if (r5 == 0) goto L_0x017c
            goto L_0x017e
        L_0x011d:
            boolean r10 = r4 instanceof com.sumsub.sns.core.presentation.form.model.CheckCondition.ExistsCheck
            if (r10 == 0) goto L_0x0148
            if (r11 == 0) goto L_0x012c
            int r10 = r11.length()
            if (r10 != 0) goto L_0x012a
            goto L_0x012c
        L_0x012a:
            r10 = 0
            goto L_0x012d
        L_0x012c:
            r10 = 1
        L_0x012d:
            if (r10 != 0) goto L_0x0139
            java.lang.String r10 = "false"
            boolean r10 = kotlin.jvm.internal.Intrinsics.a(r11, r10)
            if (r10 != 0) goto L_0x0139
            r10 = 1
            goto L_0x013a
        L_0x0139:
            r10 = 0
        L_0x013a:
            if (r5 == 0) goto L_0x0142
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r6
            goto L_0x0143
        L_0x0142:
            r5 = 0
        L_0x0143:
            if (r10 != 0) goto L_0x017e
            if (r5 == 0) goto L_0x017c
            goto L_0x017e
        L_0x0148:
            boolean r10 = r4 instanceof com.sumsub.sns.core.presentation.form.model.CheckCondition.NotEqualCheck
            if (r10 == 0) goto L_0x01aa
            r10 = r4
            com.sumsub.sns.core.presentation.form.model.CheckCondition$NotEqualCheck r10 = (com.sumsub.sns.core.presentation.form.model.CheckCondition.NotEqualCheck) r10
            java.lang.String r12 = r10.getOptionShouldNotBeEqualCheck()
            java.lang.CharSequence r12 = kotlin.text.s.n1(r12)
            java.lang.String r12 = r12.toString()
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r12)
            r11 = r11 ^ r6
            if (r5 == 0) goto L_0x0176
            java.lang.String r10 = r10.getOptionShouldNotBeEqualCheck()
            java.lang.CharSequence r10 = kotlin.text.s.n1(r10)
            java.lang.String r10 = r10.toString()
            boolean r5 = r5.contains(r10)
            if (r5 != 0) goto L_0x0176
            r5 = 1
            goto L_0x0177
        L_0x0176:
            r5 = 0
        L_0x0177:
            if (r11 != 0) goto L_0x017e
            if (r5 == 0) goto L_0x017c
            goto L_0x017e
        L_0x017c:
            r5 = 0
            goto L_0x017f
        L_0x017e:
            r5 = 1
        L_0x017f:
            if (r9 == 0) goto L_0x01a2
            java.lang.String r10 = r4.getConditionalPart()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r11 = 32
            r4.append(r11)
            r4.append(r5)
            r4.append(r11)
            java.lang.String r11 = r4.toString()
            r12 = 0
            r13 = 4
            r14 = 0
            java.lang.String r4 = kotlin.text.r.L(r9, r10, r11, r12, r13, r14)
            r9 = r4
            goto L_0x01a3
        L_0x01a2:
            r9 = r13
        L_0x01a3:
            kotlin.Unit r4 = kotlin.Unit.f39065a
            r8.add(r4)
            goto L_0x003b
        L_0x01aa:
            sk.r r0 = new sk.r
            r0.<init>()
            throw r0
        L_0x01b0:
            com.sumsub.sns.core.presentation.form.model.PolishNotationSolver r0 = new com.sumsub.sns.core.presentation.form.model.PolishNotationSolver
            r0.<init>()
            if (r9 == 0) goto L_0x01c1
            java.lang.CharSequence r1 = kotlin.text.s.n1(r9)
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L_0x01c3
        L_0x01c1:
            java.lang.String r1 = "true"
        L_0x01c3:
            boolean r6 = r0.polishCalculate(r1)
        L_0x01c7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.ConditionValidator.isShouldBeVisible(com.sumsub.sns.core.presentation.form.model.FormItem, java.util.List, java.util.Set, java.util.Set, com.sumsub.sns.core.presentation.form.model.ConditionValidator$ItemValueCache):boolean");
    }

    @NotNull
    public final CheckResult checkConditions(@NotNull List<? extends FormItem> list, @NotNull ItemValueCache itemValueCache) {
        boolean z10;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<FormItem.Section> arrayList = new ArrayList<>();
        for (T next : list) {
            if (next instanceof FormItem.Section) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z11 = true;
            if (!it.hasNext()) {
                break;
            }
            T next2 = it.next();
            if (((FormItem) next2).getItem().p() == null) {
                z11 = false;
            }
            if (z11) {
                arrayList2.add(next2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object next3 : arrayList2) {
            String sectionId = ((FormItem) next3).getSectionId();
            Object obj = linkedHashMap.get(sectionId);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(sectionId, obj);
            }
            ((List) obj).add(next3);
        }
        for (FormItem.Section section : arrayList) {
            List<FormItem> list2 = (List) linkedHashMap.get(section.getSectionId());
            if (!(list2 == null || (r14 = list2.iterator()) == null)) {
                for (FormItem formItem : list2) {
                    ConditionValidator conditionValidator = INSTANCE;
                    if (!conditionValidator.isShouldBeVisible(section, list, linkedHashSet2, linkedHashSet, itemValueCache)) {
                        String sectionId2 = formItem.getSectionId();
                        if (sectionId2 != null) {
                            linkedHashSet2.add(sectionId2);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (FormItem formItem2 : list2) {
                            FieldId fieldId = new FieldId(formItem2.getSectionId(), formItem2.getItem().p());
                            if (fieldId.getSectionId() == null || fieldId.getItemId() == null) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            if (!z10) {
                                fieldId = null;
                            }
                            if (fieldId != null) {
                                arrayList3.add(fieldId);
                            }
                        }
                        linkedHashSet.addAll(arrayList3);
                    } else if (!(conditionValidator.isShouldBeVisible(formItem, list, linkedHashSet2, linkedHashSet, itemValueCache) || formItem.getSectionId() == null || formItem.getItem().p() == null)) {
                        linkedHashSet.add(new FieldId(formItem.getSectionId(), formItem.getItem().p()));
                    }
                }
            }
        }
        return new CheckResult(linkedHashSet2, linkedHashSet);
    }
}
