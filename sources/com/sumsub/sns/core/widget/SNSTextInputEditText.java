package com.sumsub.sns.core.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.google.android.material.textfield.TextInputEditText;
import com.sumsub.log.c;
import com.sumsub.sns.core.R$attr;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wg.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0007*\u0001,\u0018\u0000 M2\u00020\u0001:\u0003MNOB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u001c\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u00104\u001a\u00020\u0007H\u0002J\u001c\u00105\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u00106\u001a\u00020\u0007H\u0002J\b\u00107\u001a\u00020\nH\u0016J\u0012\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;H\u0016J\u0018\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0007H\u0014J\u0012\u0010?\u001a\u00020/2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010@\u001a\u00020/H\u0002J\u0010\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0007H\u0002J\u001a\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001b\u0010G\u001a\u00020/*\u0002012\b\u0010H\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0002\u0010JJ\u0018\u0010K\u001a\u00020/*\u0004\u0018\u0001012\b\b\u0002\u0010L\u001a\u00020\nH\u0002R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012`\u0013X\u000e¢\u0006\u0002\n\u0000R4\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00152\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0015@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0011j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e`\u0013X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\n8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0012\u0010%\u001a\u00060&j\u0002`'X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0010\u0010+\u001a\u00020,X\u0004¢\u0006\u0004\n\u0002\u0010-¨\u0006P"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextInputEditText;", "Lcom/google/android/material/textfield/TextInputEditText;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isSelectionChanging", "", "isTextChangingAfter", "isTextChangingBefore", "lastRaw", "", "mask", "maskSymbolPositions", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "value", "", "masks", "getMasks", "()Ljava/util/List;", "setMasks", "(Ljava/util/List;)V", "masksCleared", "masksEnabled", "getMasksEnabled", "()Z", "onFocusRequestListener", "Lcom/sumsub/sns/core/widget/SNSTextInputEditText$OnFocusRequestListener;", "getOnFocusRequestListener", "()Lcom/sumsub/sns/core/widget/SNSTextInputEditText$OnFocusRequestListener;", "setOnFocusRequestListener", "(Lcom/sumsub/sns/core/widget/SNSTextInputEditText$OnFocusRequestListener;)V", "raw", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "rawText", "getRawText", "()Ljava/lang/String;", "textWatcher", "com/sumsub/sns/core/widget/SNSTextInputEditText$textWatcher$1", "Lcom/sumsub/sns/core/widget/SNSTextInputEditText$textWatcher$1;", "applyMask", "", "s", "Landroid/text/Editable;", "getMaskSymbolsCount", "maxLength", "getRemovedSymbolsCount", "getSpecialSymbolsInMaskedTextCount", "getStartingPosition", "isSuggestionsEnabled", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onSelectionChanged", "selStart", "selEnd", "prepareMask", "prepareMasks", "prevValidCharPosition", "start", "requestFocus", "direction", "previouslyFocusedRect", "Landroid/graphics/Rect;", "appendMaskChar", "char", "", "(Landroid/text/Editable;Ljava/lang/Character;)V", "removeHintSpans", "clear", "Companion", "MyInputConnectionWrapper", "OnFocusRequestListener", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSTextInputEditText extends TextInputEditText {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Character[] maskSymbols = {'#', '?', '*'};
    private boolean isSelectionChanging;
    /* access modifiers changed from: private */
    public boolean isTextChangingAfter;
    /* access modifiers changed from: private */
    public boolean isTextChangingBefore;
    /* access modifiers changed from: private */
    @NotNull
    public String lastRaw;
    /* access modifiers changed from: private */
    public String mask;
    /* access modifiers changed from: private */
    @NotNull
    public HashMap<String, int[]> maskSymbolPositions;
    private List<String> masks;
    /* access modifiers changed from: private */
    @NotNull
    public HashMap<String, String> masksCleared;
    private OnFocusRequestListener onFocusRequestListener;
    /* access modifiers changed from: private */
    @NotNull
    public StringBuilder raw;
    @NotNull
    private final SNSTextInputEditText$textWatcher$1 textWatcher;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001f\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0013J\f\u0010\u0014\u001a\u00020\b*\u00020\u0005H\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextInputEditText$Companion;", "", "()V", "maskSymbols", "", "", "[Ljava/lang/Character;", "checkSymbolIsMaskPart", "", "symbol", "maskCharToPlaceholder", "maskMatches", "text", "", "mask", "", "modifyCharRegister", "maskChar", "char", "(Ljava/lang/Character;C)C", "isUpperCaseMaskChar", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final boolean checkSymbolIsMaskPart(char c10) {
            return m.z(SNSTextInputEditText.maskSymbols, Character.valueOf(c10)) || Character.isLetterOrDigit(c10);
        }

        private final boolean isUpperCaseMaskChar(char c10) {
            return c10 == '?' || Character.isUpperCase(c10);
        }

        /* access modifiers changed from: private */
        public final char maskCharToPlaceholder(char c10) {
            if (c10 == '#') {
                return '0';
            }
            if (c10 == '?' || c10 == '*') {
                return 'A';
            }
            return c10;
        }

        /* access modifiers changed from: private */
        public final boolean maskMatches(CharSequence charSequence, String str) {
            boolean z10;
            boolean z11;
            if (str == null) {
                return false;
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequence.length()) {
                char charAt = charSequence.charAt(i10);
                int i12 = i11 + 1;
                if (i11 >= str.length()) {
                    return true;
                }
                char charAt2 = str.charAt(i11);
                if (charAt2 == '#') {
                    z10 = Character.isDigit(charAt);
                } else {
                    if (charAt2 == '?' || charAt2 == '*') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        z10 = Character.isLetter(charAt);
                    } else {
                        z10 = a.f(charAt, charAt2, true);
                    }
                }
                if (!z10) {
                    return false;
                }
                i10++;
                i11 = i12;
            }
            return true;
        }

        /* access modifiers changed from: private */
        public final char modifyCharRegister(Character ch2, char c10) {
            boolean z10;
            boolean z11 = false;
            if (ch2 == null || !isUpperCaseMaskChar(ch2.charValue())) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return Character.toUpperCase(c10);
            }
            if (ch2 != null && Character.isLowerCase(ch2.charValue())) {
                z11 = true;
            }
            if (z11) {
                return Character.toLowerCase(c10);
            }
            return c10;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextInputEditText$MyInputConnectionWrapper;", "Landroid/view/inputmethod/InputConnectionWrapper;", "target", "Landroid/view/inputmethod/InputConnection;", "mutable", "", "(Lcom/sumsub/sns/core/widget/SNSTextInputEditText;Landroid/view/inputmethod/InputConnection;Z)V", "deleteSurroundingText", "beforeLength", "", "afterLength", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class MyInputConnectionWrapper extends InputConnectionWrapper {
        public MyInputConnectionWrapper(@NotNull InputConnection inputConnection, boolean z10) {
            super(inputConnection, z10);
        }

        public boolean deleteSurroundingText(int i10, int i11) {
            boolean z10;
            if (SNSTextInputEditText.this.raw.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return super.deleteSurroundingText(i10, i11);
            }
            a.c(com.sumsub.log.a.f32454a, c.a(SNSTextInputEditText.this), "Delete event return", (Throwable) null, 4, (Object) null);
            SNSTextInputEditText.this.setText((CharSequence) null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextInputEditText$OnFocusRequestListener;", "", "onFocusRequested", "", "direction", "", "previouslyFocusedRect", "Landroid/graphics/Rect;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnFocusRequestListener {
        void onFocusRequested(int i10, Rect rect);
    }

    public SNSTextInputEditText(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSTextInputEditText(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$attr.sns_TextInputEditTextStyle : i10);
    }

    private final void appendMaskChar(Editable editable, Character ch2) {
        if (ch2 != null) {
            editable.append(Companion.maskCharToPlaceholder(ch2.charValue()));
            editable.setSpan(new ForegroundColorSpan(getCurrentHintTextColor()), editable.length() - 1, editable.length(), 0);
        }
    }

    /* access modifiers changed from: private */
    public final void applyMask(Editable editable) {
        char[] cArr;
        Character ch2;
        Character ch3;
        Character ch4;
        if (getMasksEnabled()) {
            int i10 = 0;
            if (this.mask != null) {
                if (editable != null) {
                    removeHintSpans$default(this, editable, false, 1, (Object) null);
                }
                String str = this.mask;
                if (str != null) {
                    cArr = str.toCharArray();
                } else {
                    cArr = null;
                }
                int[] iArr = this.maskSymbolPositions.get(this.mask);
                if (iArr != null) {
                    int length = iArr.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i10 < length) {
                        int i13 = iArr[i10];
                        int i14 = i11 + 1;
                        if (i13 < 0) {
                            if (editable != null) {
                                if (cArr != null) {
                                    ch4 = Character.valueOf(cArr[i11]);
                                } else {
                                    ch4 = null;
                                }
                                appendMaskChar(editable, ch4);
                            }
                        } else if (i13 < this.raw.length()) {
                            Companion companion = Companion;
                            if (cArr != null) {
                                ch3 = Character.valueOf(cArr[i11]);
                            } else {
                                ch3 = null;
                            }
                            char access$modifyCharRegister = companion.modifyCharRegister(ch3, this.raw.charAt(i13));
                            if (editable != null) {
                                editable.append(access$modifyCharRegister);
                            }
                            i12++;
                        } else if (editable != null) {
                            if (cArr != null) {
                                ch2 = Character.valueOf(cArr[i11]);
                            } else {
                                ch2 = null;
                            }
                            appendMaskChar(editable, ch2);
                        }
                        i10++;
                        i11 = i14;
                    }
                    i10 = i12;
                }
                int length2 = this.raw.length();
                while (i10 < length2) {
                    if (editable != null) {
                        editable.append(this.raw.charAt(i10));
                    }
                    i10++;
                }
            } else if (editable != null) {
                removeHintSpans(editable, false);
            }
        }
    }

    private final int getMaskSymbolsCount(int i10, String str) {
        int[] iArr = this.maskSymbolPositions.get(str);
        int i11 = 0;
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i12 = 0;
        while (i11 < length && i11 != i10) {
            if (iArr[i11] >= 0) {
                i12++;
            }
            i11++;
        }
        if (i10 > i12) {
            return i10 - getSpecialSymbolsInMaskedTextCount(i10, str);
        }
        return i12;
    }

    static /* synthetic */ int getMaskSymbolsCount$default(SNSTextInputEditText sNSTextInputEditText, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = sNSTextInputEditText.mask;
        }
        return sNSTextInputEditText.getMaskSymbolsCount(i10, str);
    }

    /* access modifiers changed from: private */
    public final boolean getMasksEnabled() {
        List<String> list = this.masks;
        return list != null && (list.isEmpty() ^ true);
    }

    /* access modifiers changed from: private */
    public final int getRemovedSymbolsCount() {
        return this.lastRaw.length() - this.raw.length();
    }

    private final int getSpecialSymbolsInMaskedTextCount(int i10, String str) {
        int[] iArr;
        int i11 = 0;
        if (i10 <= 0 || (iArr = this.maskSymbolPositions.get(str)) == null) {
            return 0;
        }
        int length = this.raw.length();
        int length2 = iArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length2 && i11 != i10 && i12 != length) {
            if (iArr[i11] < 0) {
                i13++;
            } else {
                i12++;
            }
            i11++;
        }
        return i13;
    }

    static /* synthetic */ int getSpecialSymbolsInMaskedTextCount$default(SNSTextInputEditText sNSTextInputEditText, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = sNSTextInputEditText.mask;
        }
        return sNSTextInputEditText.getSpecialSymbolsInMaskedTextCount(i10, str);
    }

    /* access modifiers changed from: private */
    public final int getStartingPosition() {
        boolean z10;
        boolean z11;
        int[] iArr = this.maskSymbolPositions.get(this.mask);
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            z10 = true;
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (iArr[i10] >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                break;
            }
            i10++;
        }
        Integer valueOf = Integer.valueOf(i10);
        if (valueOf.intValue() < 0) {
            z10 = false;
        }
        if (!z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public final void prepareMask(String str) {
        if (!Intrinsics.a(this.mask, str)) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            a.c(aVar, a10, "prepareMask " + str, (Throwable) null, 4, (Object) null);
            this.mask = str;
        }
    }

    private final void prepareMasks() {
        String str;
        List<String> list = this.masks;
        if (list != null) {
            int i10 = 0;
            for (T next : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                String str2 = (String) next;
                this.maskSymbolPositions.put(str2, new int[str2.length()]);
                StringBuilder sb2 = new StringBuilder();
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i12 < str2.length()) {
                    char charAt = str2.charAt(i12);
                    int i15 = i13 + 1;
                    if (Companion.checkSymbolIsMaskPart(charAt)) {
                        sb2.append(charAt);
                        int[] iArr = this.maskSymbolPositions.get(str2);
                        if (iArr != null) {
                            iArr[i13] = i14;
                        }
                        i14++;
                    } else {
                        int[] iArr2 = this.maskSymbolPositions.get(str2);
                        if (iArr2 != null) {
                            iArr2[i13] = -1;
                        }
                    }
                    i12++;
                    i13 = i15;
                }
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = c.a(this);
                a.c(aVar, a10, "Mask " + str2 + " cleared " + sb2, (Throwable) null, 4, (Object) null);
                this.masksCleared.put(str2, sb2.toString());
                i10 = i11;
            }
        }
        List<String> list2 = this.masks;
        if (list2 != null) {
            str = (String) z.k0(list2, 0);
        } else {
            str = null;
        }
        prepareMask(str);
    }

    /* access modifiers changed from: private */
    public final int prevValidCharPosition(int i10) {
        Integer L;
        if (i10 < 0) {
            return 0;
        }
        int[] iArr = this.maskSymbolPositions.get(this.mask);
        if (iArr == null || (L = m.L(iArr, i10)) == null) {
            return i10 - getSpecialSymbolsInMaskedTextCount$default(this, i10, (String) null, 2, (Object) null);
        }
        int intValue = L.intValue();
        if (intValue < 0) {
            return prevValidCharPosition(i10 - 1);
        }
        return intValue;
    }

    private final void removeHintSpans(Editable editable, boolean z10) {
        if (editable != null) {
            if (z10) {
                editable.clear();
            }
            for (Object obj : editable.getSpans(0, editable.length(), ForegroundColorSpan.class)) {
                editable.removeSpan((ForegroundColorSpan) obj);
            }
        }
    }

    static /* synthetic */ void removeHintSpans$default(SNSTextInputEditText sNSTextInputEditText, Editable editable, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        sNSTextInputEditText.removeHintSpans(editable, z10);
    }

    public final List<String> getMasks() {
        return this.masks;
    }

    public final OnFocusRequestListener getOnFocusRequestListener() {
        return this.onFocusRequestListener;
    }

    @NotNull
    public final String getRawText() {
        return (!getMasksEnabled() || this.mask == null) ? String.valueOf(getText()) : this.raw.toString();
    }

    public boolean isSuggestionsEnabled() {
        if (getMasksEnabled()) {
            return false;
        }
        return super.isSuggestionsEnabled();
    }

    public InputConnection onCreateInputConnection(@NotNull EditorInfo editorInfo) {
        if (!getMasksEnabled()) {
            return super.onCreateInputConnection(editorInfo);
        }
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        return new MyInputConnectionWrapper(onCreateInputConnection, true);
    }

    /* access modifiers changed from: protected */
    public void onSelectionChanged(int i10, int i11) {
        if (!this.isTextChangingAfter && !this.isTextChangingBefore && !this.isSelectionChanging && getMasksEnabled()) {
            super.onSelectionChanged(i10, i11);
            int[] iArr = this.maskSymbolPositions.get(this.mask);
            if (iArr != null) {
                int length = this.raw.length() + getSpecialSymbolsInMaskedTextCount$default(this, i10, (String) null, 2, (Object) null);
                int length2 = this.raw.length() + getSpecialSymbolsInMaskedTextCount$default(this, i11, (String) null, 2, (Object) null);
                int startingPosition = getStartingPosition();
                int max = Math.max(startingPosition, Math.min(length, i10));
                int max2 = Math.max(startingPosition, Math.min(length2, i11));
                while (max < iArr.length && iArr[max] < 0) {
                    max++;
                }
                while (max2 < iArr.length && iArr[max2] < 0) {
                    max2++;
                }
                this.isSelectionChanging = true;
                setSelection(max, max2);
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = c.a(this);
                a.c(aVar, a10, "onSelectionChanged, selStart=" + i10 + ", selEnd=" + i11 + ", start=" + max + ", end=" + max2, (Throwable) null, 4, (Object) null);
                this.isSelectionChanging = false;
            }
        }
    }

    public boolean requestFocus(int i10, Rect rect) {
        OnFocusRequestListener onFocusRequestListener2 = this.onFocusRequestListener;
        if (onFocusRequestListener2 != null) {
            onFocusRequestListener2.onFocusRequested(i10, rect);
        }
        return super.requestFocus(i10, rect);
    }

    public final void setMasks(List<String> list) {
        this.masks = list;
        boolean z10 = true;
        if (list == null || !(!list.isEmpty())) {
            z10 = false;
        }
        if (z10) {
            Typeface typeface = getTypeface();
            setInputType(524432);
            setFilters(new InputFilter[0]);
            setTypeface(typeface);
        }
        prepareMasks();
    }

    public final void setOnFocusRequestListener(OnFocusRequestListener onFocusRequestListener2) {
        this.onFocusRequestListener = onFocusRequestListener2;
    }

    public SNSTextInputEditText(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.masksCleared = new HashMap<>();
        this.maskSymbolPositions = new HashMap<>();
        this.raw = new StringBuilder();
        this.lastRaw = "";
        SNSTextInputEditText$textWatcher$1 sNSTextInputEditText$textWatcher$1 = new SNSTextInputEditText$textWatcher$1(this);
        this.textWatcher = sNSTextInputEditText$textWatcher$1;
        addTextChangedListener(sNSTextInputEditText$textWatcher$1);
    }
}
