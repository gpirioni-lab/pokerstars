package com.sumsub.sns.core.widget.pincode;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.method.MovementMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$dimen;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 l2\u00020\u0001:\u0004mlnoB1\b\u0007\u0012\u0006\u0010e\u001a\u00020d\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010f\u0012\b\b\u0002\u0010h\u001a\u00020\u0002\u0012\b\b\u0002\u0010i\u001a\u00020\u0002¢\u0006\u0004\bj\u0010kJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0014J(\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0014J\"\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 H\u0014J\u0018\u0010%\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H\u0014J\u0010\u0010&\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010(\u001a\u00020'H\u0014J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0002H\u0016J\b\u0010+\u001a\u00020\u0004H\u0014J\b\u0010,\u001a\u00020\u0004H\u0014J\b\u0010-\u001a\u00020\nH\u0016R\u001c\u0010/\u001a\b\u0018\u00010.R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010:\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b?\u00106\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010L\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\bL\u00108\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\n8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bR\u00102\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR(\u0010[\u001a\u0004\u0018\u00010V2\b\u0010Q\u001a\u0004\u0018\u00010V8F@FX\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR(\u0010^\u001a\u0004\u0018\u00010V2\b\u0010Q\u001a\u0004\u0018\u00010V8F@FX\u000e¢\u0006\f\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010ZR(\u0010c\u001a\u0004\u0018\u00010\u00122\b\u0010Q\u001a\u0004\u0018\u00010\u00128F@FX\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006p"}, d2 = {"Lcom/sumsub/sns/core/widget/pincode/SNSPinView;", "Landroid/widget/EditText;", "", "maxLength", "", "setMaxLength", "moveSelectionToEnd", "Landroid/graphics/Canvas;", "canvas", "drawPinView", "", "shouldBlink", "makeBlink", "suspendBlink", "resumeBlink", "showCursor", "invalidateCursor", "disableSelectionMenu", "", "radius", "setCornerSize", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "text", "start", "lengthBefore", "lengthAfter", "onTextChanged", "focused", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "selStart", "selEnd", "onSelectionChanged", "onDraw", "Landroid/text/method/MovementMethod;", "getDefaultMovementMethod", "screenState", "onScreenStateChanged", "onAttachedToWindow", "onDetachedFromWindow", "isSuggestionsEnabled", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView$Blink;", "mBlink", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView$Blink;", "isCursorVisible", "Z", "drawCursor", "Landroid/graphics/drawable/Drawable;", "cursorDrawable", "Landroid/graphics/drawable/Drawable;", "itemSpacing", "I", "itemPadding", "rect", "Landroid/graphics/Rect;", "Lcom/google/android/material/shape/ShapeAppearanceModel;", "shapeAppearance", "Lcom/google/android/material/shape/ShapeAppearanceModel;", "itemBackground", "getItemBackground", "()Landroid/graphics/drawable/Drawable;", "setItemBackground", "(Landroid/graphics/drawable/Drawable;)V", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;", "onTextCompleteListener", "Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;", "getOnTextCompleteListener", "()Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;", "setOnTextCompleteListener", "(Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;)V", "count", "itemCount", "getItemCount", "()I", "setItemCount", "(I)V", "value", "isError", "()Z", "setError", "(Z)V", "Landroid/content/res/ColorStateList;", "getBoxBackgroundColor", "()Landroid/content/res/ColorStateList;", "setBoxBackgroundColor", "(Landroid/content/res/ColorStateList;)V", "boxBackgroundColor", "getBoxStrokeColor", "setBoxStrokeColor", "boxStrokeColor", "getBoxStrokeWidth", "()Ljava/lang/Float;", "setBoxStrokeWidth", "(Ljava/lang/Float;)V", "boxStrokeWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Companion", "Blink", "DefaultActionModeCallback", "OnTextCompleteListener", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"AppCompatCustomView"})
public final class SNSPinView extends EditText {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private static final int[] ERROR_STATE = {R$attr.sns_stateRejected};
    @NotNull
    private static final int[] HIGHLIGHT_STATE = {16842913};
    @NotNull
    private static final InputFilter[] NO_FILTERS = new InputFilter[0];
    private Drawable cursorDrawable;
    /* access modifiers changed from: private */
    public boolean drawCursor;
    private boolean isCursorVisible;
    private boolean isError;
    private Drawable itemBackground;
    private int itemCount;
    private int itemPadding;
    private int itemSpacing;
    private Blink mBlink;
    private OnTextCompleteListener onTextCompleteListener;
    @NotNull
    private final Rect rect;
    @NotNull
    private final ShapeAppearanceModel shapeAppearance;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0006\u0010\b\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/widget/pincode/SNSPinView$Blink;", "Ljava/lang/Runnable;", "(Lcom/sumsub/sns/core/widget/pincode/SNSPinView;)V", "mCancelled", "", "cancel", "", "run", "uncancel", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class Blink implements Runnable {
        private boolean mCancelled;

        public Blink() {
        }

        public final void cancel() {
            if (!this.mCancelled) {
                SNSPinView.this.removeCallbacks(this);
                this.mCancelled = true;
            }
        }

        public void run() {
            if (!this.mCancelled) {
                SNSPinView.this.removeCallbacks(this);
                if (SNSPinView.this.shouldBlink()) {
                    SNSPinView sNSPinView = SNSPinView.this;
                    sNSPinView.invalidateCursor(!sNSPinView.drawCursor);
                    SNSPinView.this.postDelayed(this, 500);
                }
            }
        }

        public final void uncancel() {
            this.mCancelled = false;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/widget/pincode/SNSPinView$Companion;", "", "()V", "BLINK", "", "DEFAULT_COUNT", "ERROR_STATE", "", "HIGHLIGHT_STATE", "NO_FILTERS", "", "Landroid/text/InputFilter;", "[Landroid/text/InputFilter;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/widget/pincode/SNSPinView$DefaultActionModeCallback;", "Landroid/view/ActionMode$Callback;", "()V", "onActionItemClicked", "", "mode", "Landroid/view/ActionMode;", "item", "Landroid/view/MenuItem;", "onCreateActionMode", "menu", "Landroid/view/Menu;", "onDestroyActionMode", "", "onPrepareActionMode", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static class DefaultActionModeCallback implements ActionMode.Callback {
        public boolean onActionItemClicked(@NotNull ActionMode actionMode, @NotNull MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(@NotNull ActionMode actionMode, @NotNull Menu menu) {
            return false;
        }

        public void onDestroyActionMode(@NotNull ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(@NotNull ActionMode actionMode, @NotNull Menu menu) {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/widget/pincode/SNSPinView$OnTextCompleteListener;", "", "onTextComplete", "", "enteredText", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnTextCompleteListener {
        boolean onTextComplete(@NotNull String str);
    }

    public SNSPinView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSPinView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_pinViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSPinView : i11);
    }

    private final void disableSelectionMenu() {
        setCustomSelectionActionModeCallback(new DefaultActionModeCallback());
        if (Build.VERSION.SDK_INT >= 26) {
            setCustomInsertionActionModeCallback(new SNSPinView$disableSelectionMenu$1());
        }
    }

    private final void drawPinView(Canvas canvas) {
        int i10;
        boolean z10;
        int i11;
        Drawable drawable;
        int[] iArr;
        Canvas canvas2 = canvas;
        Editable text = getText();
        if (text != null) {
            i10 = text.length();
        } else {
            i10 = 0;
        }
        int d10 = m.d((getHeight() - getPaddingTop()) - getPaddingBottom(), 0);
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        int i12 = this.itemCount;
        int j10 = m.j((width - ((i12 - 1) * this.itemSpacing)) / i12, 0, d10);
        int paddingStart = getPaddingStart();
        int width2 = (getWidth() - getPaddingStart()) - getPaddingEnd();
        int i13 = this.itemCount;
        int i14 = paddingStart + (((width2 - (j10 * i13)) - ((i13 - 1) * this.itemSpacing)) / 2);
        int paddingTop = getPaddingTop() + ((((getHeight() - d10) - getPaddingTop()) - getPaddingBottom()) / 2);
        int i15 = this.itemCount;
        for (int i16 = 0; i16 < i15; i16++) {
            if (!isFocused() || i10 != i16) {
                z10 = false;
            } else {
                z10 = true;
            }
            int i17 = ((this.itemSpacing + j10) * i16) + i14;
            int i18 = i17 + j10;
            Drawable drawable2 = this.itemBackground;
            if (drawable2 != null) {
                if (this.isError) {
                    iArr = ERROR_STATE;
                } else if (z10) {
                    iArr = HIGHLIGHT_STATE;
                } else {
                    iArr = getDrawableState();
                }
                drawable2.setState(iArr);
                drawable2.setBounds(i17, paddingTop, i18, paddingTop + d10);
                canvas.save();
                drawable2.draw(canvas2);
                canvas.restore();
            }
            if (z10 && this.drawCursor && (drawable = this.cursorDrawable) != null) {
                int intrinsicWidth = (((i18 - i17) - drawable.getIntrinsicWidth()) / 2) + i17;
                int textSize = ((d10 - ((int) getTextSize())) / 2) + paddingTop;
                drawable.setBounds(intrinsicWidth, textSize, intrinsicWidth + drawable.getIntrinsicWidth(), ((int) getTextSize()) + textSize);
                canvas.save();
                drawable.draw(canvas2);
                canvas.restore();
            }
            Editable text2 = getText();
            if (text2 != null) {
                i11 = text2.length();
            } else {
                i11 = 0;
            }
            if (i16 < i11) {
                String obj = getText().subSequence(i16, i16 + 1).toString();
                getPaint().getTextBounds(obj, 0, 1, this.rect);
                float width3 = ((float) i17) + (((float) ((i18 - i17) - this.rect.width())) / 2.0f);
                float height = ((float) (paddingTop + d10)) - (((float) (d10 - this.rect.height())) / 2.0f);
                getPaint().setColor(getCurrentTextColor());
                canvas2.drawText(obj, width3, height, getPaint());
            }
        }
    }

    /* access modifiers changed from: private */
    public final void invalidateCursor(boolean z10) {
        if (this.drawCursor != z10) {
            this.drawCursor = z10;
            invalidate();
        }
    }

    private final void makeBlink() {
        if (shouldBlink()) {
            if (this.mBlink == null) {
                this.mBlink = new Blink();
            }
            removeCallbacks(this.mBlink);
            this.drawCursor = false;
            postDelayed(this.mBlink, 500);
            return;
        }
        Blink blink = this.mBlink;
        if (blink != null) {
            removeCallbacks(blink);
        }
    }

    private final void moveSelectionToEnd() {
        Editable text = getText();
        setSelection(text != null ? text.length() : 0);
    }

    private final void resumeBlink() {
        Blink blink = this.mBlink;
        if (blink != null) {
            blink.uncancel();
            makeBlink();
        }
    }

    private final void setMaxLength(int i10) {
        setFilters(i10 >= 0 ? new InputFilter[]{new InputFilter.LengthFilter(i10)} : NO_FILTERS);
    }

    /* access modifiers changed from: private */
    public final boolean shouldBlink() {
        return isCursorVisible() && isFocused();
    }

    private final void suspendBlink() {
        Blink blink = this.mBlink;
        if (blink != null) {
            blink.cancel();
            invalidateCursor(false);
        }
    }

    public final ColorStateList getBoxBackgroundColor() {
        Drawable drawable = this.itemBackground;
        MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
        if (materialShapeDrawable != null) {
            return materialShapeDrawable.getFillColor();
        }
        return null;
    }

    public final ColorStateList getBoxStrokeColor() {
        Drawable drawable = this.itemBackground;
        MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
        if (materialShapeDrawable != null) {
            return materialShapeDrawable.getStrokeColor();
        }
        return null;
    }

    public final Float getBoxStrokeWidth() {
        Drawable drawable = this.itemBackground;
        MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
        if (materialShapeDrawable != null) {
            return Float.valueOf(materialShapeDrawable.getStrokeWidth());
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public MovementMethod getDefaultMovementMethod() {
        return DefaultMovementMethod.INSTANCE;
    }

    public final Drawable getItemBackground() {
        return this.itemBackground;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public final OnTextCompleteListener getOnTextCompleteListener() {
        return this.onTextCompleteListener;
    }

    public boolean isSuggestionsEnabled() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        resumeBlink();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        suspendBlink();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        canvas.save();
        drawPinView(canvas);
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, Rect rect2) {
        super.onFocusChanged(z10, i10, rect2);
        if (z10) {
            moveSelectionToEnd();
            makeBlink();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        getPaint().getTextBounds("8", 0, 1, this.rect);
        int height = this.itemPadding + this.rect.height();
        int i12 = this.itemPadding;
        int i13 = height + i12;
        int width = i12 + this.rect.width() + this.itemPadding;
        int paddingTop = getPaddingTop() + i13 + getPaddingBottom();
        int paddingStart = getPaddingStart();
        int i14 = this.itemCount;
        setMeasuredDimension(View.resolveSizeAndState(paddingStart + (width * i14) + (this.itemSpacing * (i14 - 1)), i10, 0), View.resolveSizeAndState(paddingTop, i11, 0));
    }

    public void onScreenStateChanged(int i10) {
        super.onScreenStateChanged(i10);
        if (i10 == 0) {
            suspendBlink();
        } else if (i10 == 1) {
            resumeBlink();
        }
    }

    /* access modifiers changed from: protected */
    public void onSelectionChanged(int i10, int i11) {
        boolean z10;
        super.onSelectionChanged(i10, i11);
        Editable text = getText();
        if (text == null || i11 != text.length()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            moveSelectionToEnd();
        }
    }

    /* access modifiers changed from: protected */
    public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10;
        if (i10 != charSequence.length()) {
            moveSelectionToEnd();
        }
        makeBlink();
        if (charSequence.length() == this.itemCount) {
            OnTextCompleteListener onTextCompleteListener2 = this.onTextCompleteListener;
            if (onTextCompleteListener2 != null) {
                z10 = onTextCompleteListener2.onTextComplete(charSequence.toString());
            } else {
                z10 = false;
            }
            if (z10) {
                ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
            }
        }
    }

    public final void setBoxBackgroundColor(ColorStateList colorStateList) {
        Drawable drawable = this.itemBackground;
        MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setFillColor(colorStateList);
        }
    }

    public final void setBoxStrokeColor(ColorStateList colorStateList) {
        Drawable drawable = this.itemBackground;
        MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setStrokeColor(colorStateList);
        }
    }

    public final void setBoxStrokeWidth(Float f10) {
        if (f10 != null) {
            float floatValue = f10.floatValue();
            Drawable drawable = this.itemBackground;
            MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.setStrokeWidth(floatValue);
            }
        }
    }

    public final void setCornerSize(float f10) {
        Drawable drawable = this.itemBackground;
        MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setCornerSize(f10);
        }
    }

    public final void setError(boolean z10) {
        this.isError = z10;
        invalidate();
    }

    public final void setItemBackground(Drawable drawable) {
        this.itemBackground = drawable;
    }

    public final void setItemCount(int i10) {
        this.itemCount = i10;
        setMaxLength(i10);
        requestLayout();
    }

    public final void setOnTextCompleteListener(OnTextCompleteListener onTextCompleteListener2) {
        this.onTextCompleteListener = onTextCompleteListener2;
    }

    public SNSPinView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Float metricDimension;
        Float metricDimension2;
        Integer color;
        Integer color2;
        this.rect = new Rect();
        ShapeAppearanceModel build = ShapeAppearanceModel.builder(context, attributeSet, i10, i11).build();
        this.shapeAppearance = build;
        this.itemBackground = new MaterialShapeDrawable(build);
        this.itemCount = 6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSPinView, i10, i11);
        int i12 = R$styleable.SNSPinView_android_itemBackground;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.itemBackground = obtainStyledAttributes.getDrawable(i12);
        } else {
            int i13 = R$styleable.SNSPinView_boxBackgroundColor;
            if (obtainStyledAttributes.hasValue(i13)) {
                Drawable drawable = this.itemBackground;
                MaterialShapeDrawable materialShapeDrawable = drawable instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable : null;
                if (materialShapeDrawable != null) {
                    materialShapeDrawable.setFillColor(obtainStyledAttributes.getColorStateList(i13));
                }
            }
            int i14 = R$styleable.SNSPinView_boxStrokeColor;
            if (obtainStyledAttributes.hasValue(i14)) {
                Drawable drawable2 = this.itemBackground;
                MaterialShapeDrawable materialShapeDrawable2 = drawable2 instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable2 : null;
                if (materialShapeDrawable2 != null) {
                    materialShapeDrawable2.setStrokeColor(obtainStyledAttributes.getColorStateList(i14));
                }
            }
            int i15 = R$styleable.SNSPinView_boxStrokeWidth;
            if (obtainStyledAttributes.hasValue(i15)) {
                Drawable drawable3 = this.itemBackground;
                MaterialShapeDrawable materialShapeDrawable3 = drawable3 instanceof MaterialShapeDrawable ? (MaterialShapeDrawable) drawable3 : null;
                if (materialShapeDrawable3 != null) {
                    materialShapeDrawable3.setStrokeWidth(obtainStyledAttributes.getDimension(i15, 0.0f));
                }
            }
        }
        this.itemSpacing = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSPinView_sns_itemSpacing, getResources().getDimensionPixelSize(R$dimen.sns_pin_view_item_spacing));
        this.itemPadding = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSPinView_sns_itemPadding, getResources().getDimensionPixelSize(R$dimen.sns_pin_view_item_padding));
        this.isCursorVisible = obtainStyledAttributes.getBoolean(R$styleable.SNSPinView_android_cursorVisible, true);
        this.cursorDrawable = obtainStyledAttributes.getDrawable(R$styleable.SNSPinView_sns_cursorDrawable);
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        setTransformationMethod((TransformationMethod) null);
        disableSelectionMenu();
        setMaxLength(6);
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        themeHelper.applyTheme(this, SNSTypographyElement.HEADLINE1, SNSColorElement.FIELD_CONTENT);
        SNSColorElement sNSColorElement = SNSColorElement.FIELD_BACKGROUND;
        d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color2 = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) == null)) {
            setBoxBackgroundColor(ColorStateList.valueOf(color2.intValue()));
        }
        SNSColorElement sNSColorElement2 = SNSColorElement.FIELD_BORDER;
        d customTheme2 = themeHelper.getCustomTheme();
        if (!(customTheme2 == null || (color = themeHelper.getColor(customTheme2, sNSColorElement2, themeHelper.isDarkTheme(this))) == null)) {
            setBoxStrokeColor(ColorStateList.valueOf(color.intValue()));
        }
        SNSMetricElement sNSMetricElement = SNSMetricElement.FIELD_CORNER_RADIUS;
        d customTheme3 = themeHelper.getCustomTheme();
        if (!(customTheme3 == null || (metricDimension2 = themeHelper.getMetricDimension(customTheme3, sNSMetricElement)) == null)) {
            setCornerSize(metricDimension2.floatValue());
        }
        SNSMetricElement sNSMetricElement2 = SNSMetricElement.FIELD_BORDER_WIDTH;
        d customTheme4 = themeHelper.getCustomTheme();
        if (customTheme4 != null && (metricDimension = themeHelper.getMetricDimension(customTheme4, sNSMetricElement2)) != null) {
            setBoxStrokeWidth(Float.valueOf(metricDimension.floatValue()));
        }
    }
}
