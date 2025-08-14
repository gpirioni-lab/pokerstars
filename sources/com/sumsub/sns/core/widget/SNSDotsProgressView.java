package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.ExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J(\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSDotsProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "completePaint", "Landroid/graphics/Paint;", "dotPaint", "dotRadius", "minGap", "value", "progress", "getProgress", "()I", "setProgress", "(I)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "h", "oldw", "oldh", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSDotsProgressView extends View {
    @NotNull
    private final Paint completePaint;
    @NotNull
    private final Paint dotPaint;
    private int dotRadius;
    private int minGap;
    private int progress;

    public SNSDotsProgressView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSDotsProgressView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_DotsProgressViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSDotsProgressView : i11);
    }

    public final int getProgress() {
        return this.progress;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        int i10;
        Paint paint;
        super.onDraw(canvas);
        canvas.save();
        int width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / ((this.dotRadius * 2) + this.minGap);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2);
        if (width > 1) {
            i10 = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - ((this.dotRadius * width) * 2)) / (width - 1);
        } else {
            i10 = 0;
        }
        int paddingLeft = getPaddingLeft() + this.dotRadius;
        for (int i11 = 0; i11 < width; i11++) {
            if ((i11 * 100) / width >= this.progress) {
                paint = this.dotPaint;
            } else {
                paint = this.completePaint;
            }
            canvas.drawCircle((float) paddingLeft, (float) paddingTop, (float) this.dotRadius, paint);
            paddingLeft += (this.dotRadius * 2) + i10;
        }
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.dotRadius = m.d((i11 - getPaddingTop()) - getPaddingBottom(), 0) / 2;
    }

    public final void setProgress(int i10) {
        if (i10 != this.progress) {
            this.progress = i10;
            invalidate();
        }
    }

    public SNSDotsProgressView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.completePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        this.dotPaint = paint2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSDotsProgressView, i10, i11);
        paint2.setColor(ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSDotsProgressView_sns_dotsProgressDotBackgroundColor, 0));
        paint.setColor(ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSDotsProgressView_sns_dotsProgressDotCompleteColor, 0));
        this.minGap = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSDotsProgressView_sns_dotsProgressMinGap, 0);
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
    }
}
