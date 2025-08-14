package com.plaid.internal;

import com.plaid.internal.core.ui_components.PlaidInput;
import com.plaid.link.R;
import kotlin.Pair;

public final class jc {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f22592a;

        static {
            int[] iArr = new int[t2.values().length];
            iArr[t2.TEXT_INPUT_TYPE_UNKNOWN.ordinal()] = 1;
            iArr[t2.TEXT_INPUT_TYPE_TEXT.ordinal()] = 2;
            iArr[t2.TEXT_INPUT_TYPE_NUMERIC.ordinal()] = 3;
            iArr[t2.TEXT_INPUT_TYPE_CURRENCY.ordinal()] = 4;
            iArr[t2.TEXT_INPUT_TYPE_MICRODEPOSIT.ordinal()] = 5;
            iArr[t2.TEXT_INPUT_TYPE_EMAIL.ordinal()] = 6;
            iArr[t2.TEXT_INPUT_TYPE_DATE.ordinal()] = 7;
            f22592a = iArr;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x018c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.ui_components.PlaidInput r14, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r15) {
        /*
            int r0 = r14.getVisibility()
            r1 = 8
            r2 = 0
            if (r0 != r1) goto L_0x000a
            return r2
        L_0x000a:
            int r0 = com.plaid.link.R.id.plaid_input_validation
            java.lang.Object r0 = r14.getTag(r0)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation) r0
            if (r0 != 0) goto L_0x0015
            return r2
        L_0x0015:
            java.lang.String r14 = r14.getText()
            java.lang.String r14 = java.lang.String.valueOf(r14)
            java.util.regex.Pattern r3 = com.plaid.internal.pf.f23115a
            java.util.List r0 = r0.getRulesList()
            java.util.Iterator r0 = r0.iterator()
        L_0x0027:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x018d
            java.lang.Object r3 = r0.next()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule r3 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation.Rule) r3
            boolean r4 = r3.hasDisplayError()
            if (r4 == 0) goto L_0x003e
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = r3.getDisplayError()
            goto L_0x004e
        L_0x003e:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString$a r4 = com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString.newBuilder()
            java.lang.String r5 = "client_side_validation_error"
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString$a r4 = r4.a(r5)
            com.google.protobuf.GeneratedMessageLite r4 = r4.build()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString) r4
        L_0x004e:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule$b r5 = r3.getValidationCase()
            if (r5 != 0) goto L_0x0056
            r5 = -1
            goto L_0x005e
        L_0x0056:
            int[] r6 = com.plaid.internal.pf.a.f23116a
            int r5 = r5.ordinal()
            r5 = r6[r5]
        L_0x005e:
            r6 = 0
            r7 = 1
            if (r5 == r7) goto L_0x0163
            r8 = 2
            if (r5 == r8) goto L_0x015a
            r9 = 3
            if (r5 == r9) goto L_0x0151
            r10 = 4
            if (r5 == r10) goto L_0x0135
            r11 = 5
            if (r5 == r11) goto L_0x0082
            com.plaid.internal.xd$a r5 = com.plaid.internal.xd.f23627a
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r9 = "We do not support this input validator: "
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.i(r9, r3)
            r8[r6] = r3
            java.lang.String r3 = "TextInputValidation"
            com.plaid.internal.xd.a.b((com.plaid.internal.xd.a) r5, (java.lang.String) r3, (java.lang.Object[]) r8, (boolean) r6, (int) r10)
        L_0x007f:
            r6 = 1
            goto L_0x018a
        L_0x0082:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule$RoutingNumber r3 = r3.getRouting()
            if (r3 == 0) goto L_0x018a
            java.util.regex.Pattern r3 = com.plaid.internal.pf.f23115a
            java.util.regex.Matcher r3 = r3.matcher(r14)
            boolean r3 = r3.matches()
            if (r3 != 0) goto L_0x0096
            goto L_0x018a
        L_0x0096:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ IllegalArgumentException -> 0x00b8 }
            int r5 = r14.length()     // Catch:{ IllegalArgumentException -> 0x00b8 }
            r3.<init>(r5)     // Catch:{ IllegalArgumentException -> 0x00b8 }
            r5 = 0
        L_0x00a0:
            int r12 = r14.length()     // Catch:{ IllegalArgumentException -> 0x00b8 }
            if (r5 >= r12) goto L_0x00c8
            char r12 = r14.charAt(r5)     // Catch:{ IllegalArgumentException -> 0x00b8 }
            int r5 = r5 + 1
            int r12 = kotlin.text.a.e(r12)     // Catch:{ IllegalArgumentException -> 0x00b8 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ IllegalArgumentException -> 0x00b8 }
            r3.add(r12)     // Catch:{ IllegalArgumentException -> 0x00b8 }
            goto L_0x00a0
        L_0x00b8:
            r3 = move-exception
            com.plaid.internal.xd$a r5 = com.plaid.internal.xd.f23627a
            java.lang.Object[] r12 = new java.lang.Object[r7]
            r12[r6] = r3
            java.lang.String r3 = "Failed to parse routing number's character as a digit"
            com.plaid.internal.xd.a.b((com.plaid.internal.xd.a) r5, (java.lang.String) r3, (java.lang.Object[]) r12, (boolean) r6, (int) r10)
            java.util.List r3 = kotlin.collections.r.j()
        L_0x00c8:
            java.lang.Object r5 = r3.get(r6)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Object r12 = r3.get(r9)
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            int r12 = r12 + r5
            r5 = 6
            java.lang.Object r5 = r3.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r5 = r5 + r12
            java.lang.Object r12 = r3.get(r7)
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.Object r10 = r3.get(r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r10 = r10 + r12
            r12 = 7
            java.lang.Object r13 = r3.get(r12)
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            int r13 = r13 + r10
            java.lang.Object r8 = r3.get(r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r10 = r3.get(r11)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r10 = r10 + r8
            java.lang.Object r3 = r3.get(r1)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r3 = r3 + r10
            int r5 = r5 * 3
            int r13 = r13 * 7
            int r13 = r13 + r5
            int r13 = r13 + r3
            int r13 = r13 % 10
            if (r13 != 0) goto L_0x018a
            goto L_0x0188
        L_0x0135:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule$Equality r3 = r3.getEquality()
            java.lang.String r5 = r3.getOtherTextInputId()
            boolean r5 = r15.containsKey(r5)
            if (r5 != 0) goto L_0x0144
            goto L_0x018a
        L_0x0144:
            java.lang.String r3 = r3.getOtherTextInputId()
            java.lang.Object r3 = r15.get(r3)
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r3, r14)
            goto L_0x018a
        L_0x0151:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule$Regex r3 = r3.getRegex()
            boolean r6 = com.plaid.internal.pf.a((java.lang.String) r14, (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common.TextInputValidation.Rule.Regex) r3)
            goto L_0x018a
        L_0x015a:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule$Value r3 = r3.getValue()
            boolean r6 = com.plaid.internal.pf.a((java.lang.String) r14, (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common.TextInputValidation.Rule.Value) r3)
            goto L_0x018a
        L_0x0163:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation$Rule$Length r3 = r3.getLength()
            int r5 = r3.getMaximum()
            if (r5 != 0) goto L_0x0178
            int r5 = r14.length()
            int r3 = r3.getMinimum()
            if (r5 < r3) goto L_0x018a
            goto L_0x0188
        L_0x0178:
            int r5 = r3.getMinimum()
            int r3 = r3.getMaximum()
            int r8 = r14.length()
            if (r5 > r8) goto L_0x018a
            if (r8 > r3) goto L_0x018a
        L_0x0188:
            goto L_0x007f
        L_0x018a:
            if (r6 != 0) goto L_0x0027
            r2 = r4
        L_0x018d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.jc.a(com.plaid.internal.core.ui_components.PlaidInput, java.util.Map):com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString");
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.ui_components.PlaidInput r7, com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInput r8) {
        /*
            if (r8 != 0) goto L_0x0008
            r8 = 8
            r7.setVisibility(r8)
            return
        L_0x0008:
            r0 = 0
            r7.setVisibility(r0)
            int r1 = com.plaid.link.R.id.plaid_input_id
            java.lang.String r2 = r8.getId()
            r7.setTag(r1, r2)
            boolean r1 = r8.hasValidation()
            if (r1 == 0) goto L_0x0024
            int r1 = com.plaid.link.R.id.plaid_input_validation
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInputValidation r2 = r8.getValidation()
            r7.setTag(r1, r2)
        L_0x0024:
            boolean r1 = r8.hasEncryption()
            if (r1 == 0) goto L_0x0033
            int r1 = com.plaid.link.R.id.plaid_input_encryption
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata r2 = r8.getEncryption()
            r7.setTag(r1, r2)
        L_0x0033:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r1 = r8.getLabel()
            r2 = 4
            r3 = 0
            if (r1 != 0) goto L_0x003d
            r1 = r3
            goto L_0x0051
        L_0x003d:
            android.content.res.Resources r4 = r7.getResources()
            android.content.Context r5 = r7.getContext()
            if (r5 != 0) goto L_0x0049
            r5 = r3
            goto L_0x004d
        L_0x0049:
            java.lang.String r5 = r5.getPackageName()
        L_0x004d:
            java.lang.String r1 = com.plaid.internal.g9.a(r1, r4, r5, r0, r2)
        L_0x0051:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = r8.getPlaceholder()
            if (r4 != 0) goto L_0x0059
            r4 = r3
            goto L_0x006d
        L_0x0059:
            android.content.res.Resources r5 = r7.getResources()
            android.content.Context r6 = r7.getContext()
            if (r6 != 0) goto L_0x0065
            r6 = r3
            goto L_0x0069
        L_0x0065:
            java.lang.String r6 = r6.getPackageName()
        L_0x0069:
            java.lang.String r4 = com.plaid.internal.g9.a(r4, r5, r6, r0, r2)
        L_0x006d:
            r5 = 1
            if (r1 != 0) goto L_0x0071
            goto L_0x007a
        L_0x0071:
            boolean r6 = kotlin.text.r.E(r1)
            r6 = r6 ^ r5
            if (r6 != r5) goto L_0x007a
            r6 = 1
            goto L_0x007b
        L_0x007a:
            r6 = 0
        L_0x007b:
            if (r6 == 0) goto L_0x0090
            if (r4 != 0) goto L_0x0080
            goto L_0x0089
        L_0x0080:
            boolean r6 = kotlin.text.r.E(r4)
            r6 = r6 ^ r5
            if (r6 != r5) goto L_0x0089
            r6 = 1
            goto L_0x008a
        L_0x0089:
            r6 = 0
        L_0x008a:
            if (r6 == 0) goto L_0x0090
            r7.setLabel(r1)
            goto L_0x00b3
        L_0x0090:
            if (r1 == 0) goto L_0x009b
            int r6 = r1.length()
            if (r6 != 0) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            r6 = 0
            goto L_0x009c
        L_0x009b:
            r6 = 1
        L_0x009c:
            if (r6 == 0) goto L_0x00a2
            r7.setLabel(r4)
            goto L_0x00b3
        L_0x00a2:
            if (r4 == 0) goto L_0x00ad
            int r4 = r4.length()
            if (r4 != 0) goto L_0x00ab
            goto L_0x00ad
        L_0x00ab:
            r4 = 0
            goto L_0x00ae
        L_0x00ad:
            r4 = 1
        L_0x00ae:
            if (r4 == 0) goto L_0x00b3
            r7.setLabel(r1)
        L_0x00b3:
            boolean r1 = r8.hasPrefilledText()
            if (r1 == 0) goto L_0x00d6
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r1 = r8.getPrefilledText()
            if (r1 != 0) goto L_0x00c0
            goto L_0x00d3
        L_0x00c0:
            android.content.res.Resources r4 = r7.getResources()
            android.content.Context r6 = r7.getContext()
            if (r6 != 0) goto L_0x00cb
            goto L_0x00cf
        L_0x00cb:
            java.lang.String r3 = r6.getPackageName()
        L_0x00cf:
            java.lang.String r3 = com.plaid.internal.g9.a(r1, r4, r3, r0, r2)
        L_0x00d3:
            r7.setText(r3)
        L_0x00d6:
            com.plaid.internal.t2 r0 = r8.getType()
            boolean r8 = r8.getSecure()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            if (r0 != 0) goto L_0x00e6
            r0 = -1
            goto L_0x00ee
        L_0x00e6:
            int[] r1 = com.plaid.internal.jc.a.f22592a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L_0x00ee:
            r1 = 3
            if (r0 == r1) goto L_0x0106
            if (r0 == r2) goto L_0x0103
            r1 = 5
            if (r0 == r1) goto L_0x0103
            r1 = 6
            if (r0 == r1) goto L_0x0100
            r1 = 7
            if (r0 == r1) goto L_0x00fd
            goto L_0x0107
        L_0x00fd:
            r5 = 16
            goto L_0x0107
        L_0x0100:
            r5 = 32
            goto L_0x0107
        L_0x0103:
            r5 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0107
        L_0x0106:
            r5 = 2
        L_0x0107:
            if (r8 == 0) goto L_0x0111
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0111
            r5 = r5 | 128(0x80, float:1.794E-43)
        L_0x0111:
            r7.setInputType(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.jc.a(com.plaid.internal.core.ui_components.PlaidInput, com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInput):void");
    }

    public static final Pair<String, String> a(PlaidInput plaidInput) {
        if (plaidInput == null || plaidInput.getVisibility() == 8) {
            return null;
        }
        return new Pair<>(plaidInput.getTag(R.id.plaid_input_id).toString(), String.valueOf(plaidInput.getText()));
    }
}
