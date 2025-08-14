package com.sumsub.sns.core.widget;

import android.text.TextWatcher;
import com.sumsub.log.a;
import com.sumsub.log.c;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/sumsub/sns/core/widget/SNSTextInputEditText$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSTextInputEditText$textWatcher$1 implements TextWatcher {
    final /* synthetic */ SNSTextInputEditText this$0;

    SNSTextInputEditText$textWatcher$1(SNSTextInputEditText sNSTextInputEditText) {
        this.this$0 = sNSTextInputEditText;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01cf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void afterTextChanged(android.text.Editable r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            com.sumsub.sns.core.widget.SNSTextInputEditText r2 = r0.this$0
            boolean r2 = r2.getMasksEnabled()
            if (r2 == 0) goto L_0x01d5
            com.sumsub.sns.core.widget.SNSTextInputEditText r2 = r0.this$0
            boolean r2 = r2.isTextChangingBefore
            if (r2 == 0) goto L_0x01d5
            com.sumsub.sns.core.widget.SNSTextInputEditText r2 = r0.this$0
            boolean r2 = r2.isTextChangingAfter
            if (r2 == 0) goto L_0x001e
            goto L_0x01d5
        L_0x001e:
            com.sumsub.sns.core.widget.SNSTextInputEditText r2 = r0.this$0
            int r2 = r2.getSelectionStart()
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a
            com.sumsub.sns.core.widget.SNSTextInputEditText r4 = r0.this$0
            java.lang.String r4 = com.sumsub.log.c.a(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "afterTextChanged, original s="
            r5.append(r6)
            r5.append(r1)
            java.lang.String r6 = ", selection="
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            r6 = 0
            r7 = 4
            r8 = 0
            wg.a.d(r3, r4, r5, r6, r7, r8)
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            r4 = 1
            r3.isTextChangingAfter = r4
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            r5 = 0
            r3.isTextChangingBefore = r5
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            java.lang.String r3 = r3.mask
            com.sumsub.sns.core.widget.SNSTextInputEditText r6 = r0.this$0
            java.util.List r6 = r6.getMasks()
            r7 = -1
            if (r6 == 0) goto L_0x0093
            com.sumsub.sns.core.widget.SNSTextInputEditText r8 = r0.this$0
            java.util.Iterator r6 = r6.iterator()
            r9 = 0
        L_0x006d:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto L_0x0093
            java.lang.Object r10 = r6.next()
            java.lang.String r10 = (java.lang.String) r10
            com.sumsub.sns.core.widget.SNSTextInputEditText$Companion r11 = com.sumsub.sns.core.widget.SNSTextInputEditText.Companion
            java.lang.StringBuilder r12 = r8.raw
            java.util.HashMap r13 = r8.masksCleared
            java.lang.Object r10 = r13.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            boolean r10 = r11.maskMatches(r12, r10)
            if (r10 == 0) goto L_0x0090
            goto L_0x0094
        L_0x0090:
            int r9 = r9 + 1
            goto L_0x006d
        L_0x0093:
            r9 = -1
        L_0x0094:
            r6 = 2
            r8 = 0
            if (r9 < 0) goto L_0x00ac
            com.sumsub.sns.core.widget.SNSTextInputEditText r10 = r0.this$0
            java.util.List r11 = r10.getMasks()
            if (r11 == 0) goto L_0x00a7
            java.lang.Object r9 = r11.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            goto L_0x00a8
        L_0x00a7:
            r9 = r8
        L_0x00a8:
            r10.prepareMask(r9)
            goto L_0x00bd
        L_0x00ac:
            com.sumsub.sns.core.widget.SNSTextInputEditText r9 = r0.this$0
            int r10 = r9.getRemovedSymbolsCount()
            int r10 = r10 + r2
            int r9 = com.sumsub.sns.core.widget.SNSTextInputEditText.getSpecialSymbolsInMaskedTextCount$default(r9, r10, r8, r6, r8)
            int r2 = r2 - r9
            com.sumsub.sns.core.widget.SNSTextInputEditText r9 = r0.this$0
            r9.prepareMask(r8)
        L_0x00bd:
            com.sumsub.sns.core.widget.SNSTextInputEditText r9 = r0.this$0
            int r9 = r9.getRemovedSymbolsCount()
            com.sumsub.sns.core.widget.SNSTextInputEditText r10 = r0.this$0
            java.util.HashMap r10 = r10.maskSymbolPositions
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            java.lang.String r11 = r11.mask
            java.lang.Object r10 = r10.get(r11)
            int[] r10 = (int[]) r10
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            java.lang.String r11 = r11.mask
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r3, r11)
            if (r11 != 0) goto L_0x00fd
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            java.lang.String r11 = r11.mask
            if (r11 != 0) goto L_0x00fd
            if (r1 == 0) goto L_0x00f0
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            com.sumsub.sns.core.widget.SNSTextInputEditText.removeHintSpans$default(r3, r1, r5, r4, r8)
        L_0x00f0:
            if (r1 == 0) goto L_0x019a
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            java.lang.StringBuilder r3 = r3.raw
            r1.append(r3)
            goto L_0x019a
        L_0x00fd:
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            java.lang.String r11 = r11.mask
            boolean r11 = kotlin.jvm.internal.Intrinsics.a(r3, r11)
            if (r11 != 0) goto L_0x0167
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            r11.applyMask(r1)
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            java.util.HashMap r11 = r11.maskSymbolPositions
            java.lang.Object r11 = r11.get(r3)
            int[] r11 = (int[]) r11
            if (r11 == 0) goto L_0x0132
            if (r9 <= 0) goto L_0x0120
            r12 = r9
            goto L_0x0121
        L_0x0120:
            r12 = 0
        L_0x0121:
            int r12 = r12 + r2
            int r13 = r11.length
            r15 = r2
            r14 = 0
        L_0x0125:
            if (r14 >= r13) goto L_0x0133
            if (r14 == r12) goto L_0x0133
            r16 = r11[r14]
            if (r16 >= 0) goto L_0x012f
            int r15 = r15 + -1
        L_0x012f:
            int r14 = r14 + 1
            goto L_0x0125
        L_0x0132:
            r15 = r2
        L_0x0133:
            if (r10 == 0) goto L_0x0165
            com.sumsub.sns.core.widget.SNSTextInputEditText r11 = r0.this$0
            int r12 = kotlin.collections.m.P(r10, r15)
            if (r9 > 0) goto L_0x013f
            if (r3 != 0) goto L_0x0163
        L_0x013f:
            int r3 = r12 - r9
            if (r12 == 0) goto L_0x0163
            if (r3 < 0) goto L_0x015d
            int r9 = r10.length
            if (r3 < r9) goto L_0x0149
            goto L_0x015d
        L_0x0149:
            r2 = r10[r3]
            if (r2 >= 0) goto L_0x0159
        L_0x014d:
            if (r7 >= r3) goto L_0x0163
            r2 = r10[r3]
            if (r2 <= 0) goto L_0x0156
            int r3 = r3 + r4
            r2 = r3
            goto L_0x019a
        L_0x0156:
            int r3 = r3 + -1
            goto L_0x014d
        L_0x0159:
            if (r12 >= 0) goto L_0x0163
            int r2 = r10.length
            goto L_0x019a
        L_0x015d:
            int r3 = com.sumsub.sns.core.widget.SNSTextInputEditText.getSpecialSymbolsInMaskedTextCount$default(r11, r2, r8, r6, r8)
            int r2 = r2 + r3
            goto L_0x019a
        L_0x0163:
            r2 = r12
            goto L_0x019a
        L_0x0165:
            r2 = r15
            goto L_0x019a
        L_0x0167:
            if (r9 <= 0) goto L_0x0195
            if (r10 == 0) goto L_0x0195
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            int r3 = r3.getStartingPosition()
            com.sumsub.sns.core.widget.SNSTextInputEditText r7 = r0.this$0
            java.lang.StringBuilder r7 = r7.raw
            int r7 = r7.length()
            com.sumsub.sns.core.widget.SNSTextInputEditText r9 = r0.this$0
            int r6 = com.sumsub.sns.core.widget.SNSTextInputEditText.getSpecialSymbolsInMaskedTextCount$default(r9, r2, r8, r6, r8)
            int r7 = r7 + r6
            if (r7 < r2) goto L_0x0185
            r4 = 0
        L_0x0185:
            if (r2 <= r3) goto L_0x0195
            int r6 = r2 + 1
            int r7 = r10.length
            if (r6 >= r7) goto L_0x0195
            int r6 = r2 + r4
            r6 = r10[r6]
            if (r6 >= 0) goto L_0x0195
            int r2 = r2 + -1
            goto L_0x0185
        L_0x0195:
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            r3.applyMask(r1)
        L_0x019a:
            com.sumsub.log.a r6 = com.sumsub.log.a.f32454a
            com.sumsub.sns.core.widget.SNSTextInputEditText r3 = r0.this$0
            java.lang.String r7 = com.sumsub.log.c.a(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "afterTextChanged, new s="
            r3.append(r4)
            r3.append(r1)
            java.lang.String r8 = r3.toString()
            r9 = 0
            r10 = 4
            r11 = 0
            wg.a.d(r6, r7, r8, r9, r10, r11)
            com.sumsub.sns.core.widget.SNSTextInputEditText r1 = r0.this$0
            r1.isTextChangingAfter = r5
            com.sumsub.sns.core.widget.SNSTextInputEditText r1 = r0.this$0
            int r1 = r1.length()
            if (r2 <= r1) goto L_0x01cc
            com.sumsub.sns.core.widget.SNSTextInputEditText r1 = r0.this$0
            int r2 = r1.length()
        L_0x01cc:
            if (r2 >= 0) goto L_0x01cf
            goto L_0x01d0
        L_0x01cf:
            r5 = r2
        L_0x01d0:
            com.sumsub.sns.core.widget.SNSTextInputEditText r1 = r0.this$0
            r1.setSelection(r5)
        L_0x01d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.SNSTextInputEditText$textWatcher$1.afterTextChanged(android.text.Editable):void");
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.this$0.getMasksEnabled() && !this.this$0.isTextChangingAfter) {
            a aVar = a.f32454a;
            String a10 = c.a(this.this$0);
            wg.a.d(aVar, a10, "beforeTextChanged, start=" + i10 + ", count=" + i11 + ", after=" + i12 + ", s=" + charSequence, (Throwable) null, 4, (Object) null);
            this.this$0.isTextChangingBefore = true;
        }
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        CharSequence subSequence;
        if (this.this$0.getMasksEnabled() && this.this$0.isTextChangingBefore && !this.this$0.isTextChangingAfter) {
            a aVar = a.f32454a;
            String a10 = c.a(this.this$0);
            wg.a.d(aVar, a10, "onTextChanged, start=" + i10 + ", before=" + i11 + ", count=" + i12 + ", s=" + charSequence, (Throwable) null, 4, (Object) null);
            if (this.this$0.mask != null) {
                SNSTextInputEditText sNSTextInputEditText = this.this$0;
                sNSTextInputEditText.lastRaw = sNSTextInputEditText.raw.toString();
                if (i12 > 0) {
                    if (charSequence != null && (subSequence = charSequence.subSequence(i10, i10 + i12)) != null) {
                        int maskSymbolsCount$default = SNSTextInputEditText.getMaskSymbolsCount$default(this.this$0, i10, (String) null, 2, (Object) null);
                        String a11 = c.a(this.this$0);
                        wg.a.d(aVar, a11, "onTextChanged, start=" + i10 + ", rawStart=" + maskSymbolsCount$default + ", addedText=" + subSequence, (Throwable) null, 4, (Object) null);
                        if (maskSymbolsCount$default > this.this$0.raw.length()) {
                            this.this$0.raw.append(subSequence);
                        } else {
                            int i13 = i12 + maskSymbolsCount$default;
                            if (this.this$0.raw.length() >= i13) {
                                this.this$0.raw.insert(maskSymbolsCount$default, subSequence);
                            } else {
                                this.this$0.raw.replace(maskSymbolsCount$default, i13, subSequence.toString());
                            }
                        }
                    } else {
                        return;
                    }
                } else if (i10 >= this.this$0.getStartingPosition()) {
                    int access$prevValidCharPosition = this.this$0.prevValidCharPosition(i10);
                    this.this$0.raw.delete(access$prevValidCharPosition, Math.min(i11 + access$prevValidCharPosition, this.this$0.raw.length()));
                }
            } else {
                StringBuilder unused = n.i(this.this$0.raw);
                this.this$0.raw.append(charSequence);
            }
            String a12 = c.a(this.this$0);
            wg.a.d(aVar, a12, "onTextChanged, RawText = " + this.this$0.raw, (Throwable) null, 4, (Object) null);
        }
    }
}
