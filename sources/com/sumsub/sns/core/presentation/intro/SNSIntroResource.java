package com.sumsub.sns.core.presentation.intro;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J/\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroResource;", "", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroScreenInfo;", "buildIntroViewInfo", "", "step", "scene", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroResource$Label;", "label", "documentType", "formatResourceId$idensic_mobile_sdk_ui_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/presentation/intro/SNSIntroResource$Label;Ljava/lang/String;)Ljava/lang/String;", "formatResourceId", "<init>", "()V", "Label", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSIntroResource {
    @NotNull
    public static final SNSIntroResource INSTANCE = new SNSIntroResource();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroResource$Label;", "", "(Ljava/lang/String;I)V", "title", "subtitle", "header", "text", "doHeader", "doText", "dontHeader", "dontText", "action_continue", "image", "doImage", "dontImage", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Label {
        title,
        subtitle,
        header,
        text,
        doHeader,
        doText,
        dontHeader,
        dontText,
        action_continue,
        image,
        doImage,
        dontImage
    }

    private SNSIntroResource() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a1  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.sumsub.sns.core.presentation.intro.SNSIntroScreenInfo buildIntroViewInfo(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.intro.SNSStepInfo r12, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.dynamic.b.c r13) {
        /*
            r11 = this;
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r0 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.action_continue
            java.lang.String r7 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r0)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r0 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.title
            java.lang.String r2 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r0)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r0 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.subtitle
            java.lang.String r3 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r0)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r0 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.header
            java.lang.String r0 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r0)
            int r1 = r0.length()
            r4 = 1
            r5 = 0
            if (r1 <= 0) goto L_0x0022
            r1 = 1
            goto L_0x0023
        L_0x0022:
            r1 = 0
        L_0x0023:
            if (r1 == 0) goto L_0x0049
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.doHeader
            java.lang.String r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r1)
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0033
            r1 = 1
            goto L_0x0034
        L_0x0033:
            r1 = 0
        L_0x0034:
            if (r1 == 0) goto L_0x0049
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.dontHeader
            java.lang.String r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r1)
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0044
            r1 = 1
            goto L_0x0045
        L_0x0044:
            r1 = 0
        L_0x0045:
            if (r1 == 0) goto L_0x0049
            r1 = 1
            goto L_0x004a
        L_0x0049:
            r1 = 0
        L_0x004a:
            r6 = 0
            if (r1 == 0) goto L_0x004e
            goto L_0x004f
        L_0x004e:
            r0 = r6
        L_0x004f:
            if (r0 == 0) goto L_0x0064
            com.sumsub.sns.core.presentation.intro.SNSIntroItem r1 = new com.sumsub.sns.core.presentation.intro.SNSIntroItem
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r8 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.text
            java.lang.String r8 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r8)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r9 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.image
            java.lang.String r9 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r9)
            r1.<init>(r0, r8, r9)
            r0 = r1
            goto L_0x0065
        L_0x0064:
            r0 = r6
        L_0x0065:
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.doHeader
            java.lang.String r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r1)
            int r8 = r1.length()
            if (r8 <= 0) goto L_0x0073
            r8 = 1
            goto L_0x0074
        L_0x0073:
            r8 = 0
        L_0x0074:
            if (r8 == 0) goto L_0x0077
            goto L_0x0078
        L_0x0077:
            r1 = r6
        L_0x0078:
            if (r1 == 0) goto L_0x008c
            com.sumsub.sns.core.presentation.intro.SNSIntroItem r8 = new com.sumsub.sns.core.presentation.intro.SNSIntroItem
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r9 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.doText
            java.lang.String r9 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r9)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r10 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.doImage
            java.lang.String r10 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r10)
            r8.<init>(r1, r9, r10)
            goto L_0x008d
        L_0x008c:
            r8 = r6
        L_0x008d:
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.dontHeader
            java.lang.String r1 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r1)
            int r9 = r1.length()
            if (r9 <= 0) goto L_0x009a
            goto L_0x009b
        L_0x009a:
            r4 = 0
        L_0x009b:
            if (r4 == 0) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r1 = r6
        L_0x009f:
            if (r1 == 0) goto L_0x00b3
            com.sumsub.sns.core.presentation.intro.SNSIntroItem r4 = new com.sumsub.sns.core.presentation.intro.SNSIntroItem
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r5 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.dontText
            java.lang.String r5 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r5)
            com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label r6 = com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label.dontImage
            java.lang.String r12 = com.sumsub.sns.core.presentation.intro.SNSIntroResourceKt.getLabelResource(r13, r12, r6)
            r4.<init>(r1, r5, r12)
            r6 = r4
        L_0x00b3:
            com.sumsub.sns.core.presentation.intro.SNSIntroScreenInfo r12 = new com.sumsub.sns.core.presentation.intro.SNSIntroScreenInfo
            r1 = r12
            r4 = r0
            r5 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.intro.SNSIntroResource.buildIntroViewInfo(com.sumsub.sns.core.presentation.intro.SNSStepInfo, com.sumsub.sns.core.data.source.dynamic.b$c):com.sumsub.sns.core.presentation.intro.SNSIntroScreenInfo");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0045, code lost:
        if (r6 == null) goto L_0x0047;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String formatResourceId$idensic_mobile_sdk_ui_release(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.intro.SNSIntroResource.Label r8, @org.jetbrains.annotations.NotNull java.lang.String r9) {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r6
            r6 = 1
            r2[r6] = r7
            r7 = 2
            java.lang.String r4 = "instructions"
            r2[r7] = r4
            java.lang.String r7 = r8.name()
            r8 = 3
            r2[r8] = r7
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r8 = "sns_step_%s_%s_%s_%s"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            r0.append(r7)
            int r7 = r9.length()
            if (r7 <= 0) goto L_0x002e
            r3 = 1
        L_0x002e:
            if (r3 == 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r9 = 0
        L_0x0032:
            if (r9 == 0) goto L_0x0047
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "::"
            r6.append(r7)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            if (r6 != 0) goto L_0x0049
        L_0x0047:
            java.lang.String r6 = ""
        L_0x0049:
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.intro.SNSIntroResource.formatResourceId$idensic_mobile_sdk_ui_release(java.lang.String, java.lang.String, com.sumsub.sns.core.presentation.intro.SNSIntroResource$Label, java.lang.String):java.lang.String");
    }
}
