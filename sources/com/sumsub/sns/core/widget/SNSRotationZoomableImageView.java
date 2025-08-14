package com.sumsub.sns.core.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.n0;
import androidx.dynamicanimation.animation.b;
import androidx.dynamicanimation.animation.d;
import com.plaid.internal.f;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.j0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u00015\u0018\u0000 j2\u00020\u0001:\u0003jklB'\b\u0007\u0012\u0006\u0010d\u001a\u00020c\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010e\u0012\b\b\u0002\u0010g\u001a\u00020\n¢\u0006\u0004\bh\u0010iJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0014J\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\bJ\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0004J\u0018\u0010\u0019\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u001a\u001a\u00020\bJ\b\u0010\u001b\u001a\u00020\bH\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\b\u0010\u001d\u001a\u00020\bH\u0002J\u0012\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0002J\u0012\u0010 \u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0002J\u0012\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u0012H\u0002J\u0012\u0010#\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u0012H\u0002J\b\u0010$\u001a\u00020\u0012H\u0002J\b\u0010%\u001a\u00020\u0012H\u0002J\b\u0010&\u001a\u00020\bH\u0002J\b\u0010'\u001a\u00020\bH\u0002J \u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H\u0002J\u0018\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\nH\u0002R$\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00128\u0002@BX\u000e¢\u0006\f\n\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00101R\u0014\u00106\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u00101R\u0016\u0010H\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u00101R\u0016\u0010I\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u00101R\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0016\u0010M\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u00101R\u0014\u0010O\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u00101R\u0016\u0010U\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u00101R\u0016\u0010V\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bX\u0010W\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0011\u0010_\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020\u00128BX\u0004¢\u0006\u0006\u001a\u0004\b`\u0010a¨\u0006m"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "Landroid/graphics/drawable/Drawable;", "drawable", "", "setImageDrawable", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "computeScroll", "onDetachedFromWindow", "rotateCW", "rotateCCW", "", "angle", "exact", "rotate", "Landroid/graphics/Bitmap;", "bm", "rotationDegrees", "setImageBitmapWithRotation", "clearImage", "reduceClipping", "getFitScale", "finishScale", "scale", "canTranslateX", "canTranslateY", "scaleFactor", "getDrawableScaledWidth", "getDrawableScaledHeight", "getDrawableWidth", "getDrawableHeight", "computeViewPort", "updateMatrix", "scaleTo", "drawableCenterEndX", "drawableCenterEndY", "animateScale", "velocityX", "velocityY", "fling", "value", "rotationAngle", "F", "setRotationAngle", "(F)V", "targetAngle", "com/sumsub/sns/core/widget/SNSRotationZoomableImageView$rotationPositionHolder$1", "rotationPositionHolder", "Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView$rotationPositionHolder$1;", "Landroidx/dynamicanimation/animation/d;", "rotationAnimation", "Landroidx/dynamicanimation/animation/d;", "Landroid/animation/ValueAnimator;", "scaleAnimation", "Landroid/animation/ValueAnimator;", "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/view/GestureDetector;", "Landroid/graphics/Matrix;", "mtrx", "Landroid/graphics/Matrix;", "Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView$TouchMode;", "touchMode", "Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView$TouchMode;", "touchStartDistance", "touchStartX", "touchStartY", "pointerId1", "I", "pointerId2", "currentScale", "Landroid/graphics/RectF;", "viewPort", "Landroid/graphics/RectF;", "Landroid/widget/Scroller;", "scroller", "Landroid/widget/Scroller;", "lastViewPortCenterX", "lastViewPortCenterY", "lastViewPortCenterSaved", "Z", "zoomEnabled", "getZoomEnabled", "()Z", "setZoomEnabled", "(Z)V", "getRotation", "()I", "rotation", "getMinScale", "()F", "minScale", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "GestureListener", "TouchMode", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSRotationZoomableImageView extends AppCompatImageView {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public float currentScale;
    @NotNull
    private final GestureDetector gestureDetector;
    private boolean lastViewPortCenterSaved;
    private float lastViewPortCenterX;
    private float lastViewPortCenterY;
    @NotNull
    private final Matrix mtrx;
    private int pointerId1;
    private int pointerId2;
    /* access modifiers changed from: private */
    public float rotationAngle;
    @NotNull
    private final d rotationAnimation;
    @NotNull
    private final SNSRotationZoomableImageView$rotationPositionHolder$1 rotationPositionHolder;
    private ValueAnimator scaleAnimation;
    /* access modifiers changed from: private */
    @NotNull
    public final Scroller scroller;
    private float targetAngle;
    @NotNull
    private TouchMode touchMode;
    private float touchStartDistance;
    private float touchStartX;
    private float touchStartY;
    /* access modifiers changed from: private */
    @NotNull
    public final RectF viewPort;
    private boolean zoomEnabled;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView$Companion;", "", "()V", "ANIMATION_MULTIPLIER", "", "MAX_SCALE", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "(Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView;)V", "onDoubleTap", "", "e", "Landroid/view/MotionEvent;", "onFling", "e1", "e2", "velocityX", "", "velocityY", "onSingleTapConfirmed", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        public boolean onDoubleTap(@NotNull MotionEvent motionEvent) {
            SNSRotationZoomableImageView.this.scroller.forceFinished(true);
            if (SNSRotationZoomableImageView.this.currentScale > SNSRotationZoomableImageView.this.getFitScale()) {
                SNSRotationZoomableImageView sNSRotationZoomableImageView = SNSRotationZoomableImageView.this;
                sNSRotationZoomableImageView.animateScale(sNSRotationZoomableImageView.getFitScale(), ((float) SNSRotationZoomableImageView.this.getWidth()) / 2.0f, ((float) SNSRotationZoomableImageView.this.getHeight()) / 2.0f);
            } else {
                SNSRotationZoomableImageView.this.computeViewPort();
                float x10 = motionEvent.getX(0) - SNSRotationZoomableImageView.this.viewPort.centerX();
                SNSRotationZoomableImageView.this.animateScale(2.6666667f, SNSRotationZoomableImageView.this.viewPort.centerX() - (x10 * 2.6666667f), SNSRotationZoomableImageView.this.viewPort.centerY() - ((motionEvent.getY(0) - SNSRotationZoomableImageView.this.viewPort.centerY()) * 2.6666667f));
            }
            return super.onDoubleTap(motionEvent);
        }

        public boolean onFling(@NotNull MotionEvent motionEvent, @NotNull MotionEvent motionEvent2, float f10, float f11) {
            SNSRotationZoomableImageView.this.fling((int) f10, (int) f11);
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }

        public boolean onSingleTapConfirmed(@NotNull MotionEvent motionEvent) {
            SNSRotationZoomableImageView.this.performClick();
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSRotationZoomableImageView$TouchMode;", "", "(Ljava/lang/String;I)V", "NONE", "DRAG", "ZOOM", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private enum TouchMode {
        NONE,
        DRAG,
        ZOOM
    }

    public SNSRotationZoomableImageView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSRotationZoomableImageView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$attr.sns_RotationZoomableImageViewStyle : i10);
    }

    /* access modifiers changed from: private */
    public final void animateScale(float f10, float f11, float f12) {
        ValueAnimator valueAnimator = this.scaleAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f13 = this.currentScale;
        float f14 = f10 - f13;
        float centerX = f11 - this.viewPort.centerX();
        float centerY = f12 - this.viewPort.centerY();
        j0 j0Var = new j0();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(250);
        ofFloat.setInterpolator(new DecelerateInterpolator(2.0f));
        ofFloat.addUpdateListener(new r(f13, f14, this, j0Var, centerX, centerY));
        ofFloat.start();
        this.scaleAnimation = ofFloat;
    }

    /* access modifiers changed from: private */
    /* renamed from: animateScale$lambda-7$lambda-6  reason: not valid java name */
    public static final void m41animateScale$lambda7$lambda6(float f10, float f11, SNSRotationZoomableImageView sNSRotationZoomableImageView, j0 j0Var, float f12, float f13, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f14 = f10 + (f11 * floatValue);
        float f15 = f14 / sNSRotationZoomableImageView.currentScale;
        sNSRotationZoomableImageView.mtrx.postScale(f15, f15, sNSRotationZoomableImageView.viewPort.centerX(), sNSRotationZoomableImageView.viewPort.centerY());
        float f16 = floatValue - j0Var.f39144a;
        sNSRotationZoomableImageView.mtrx.postTranslate(f12 * f16, f16 * f13);
        sNSRotationZoomableImageView.currentScale = f14;
        j0Var.f39144a = floatValue;
        sNSRotationZoomableImageView.reduceClipping();
    }

    private final boolean canTranslateX(float f10) {
        boolean z10;
        boolean z11;
        if (f10 <= 4.0f) {
            if (this.targetAngle % ((float) f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE) == 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 ? getDrawableScaledHeight(f10) <= ((float) getHeight()) : getDrawableScaledWidth(f10) <= ((float) getWidth())) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean canTranslateX$default(SNSRotationZoomableImageView sNSRotationZoomableImageView, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = sNSRotationZoomableImageView.currentScale;
        }
        return sNSRotationZoomableImageView.canTranslateX(f10);
    }

    private final boolean canTranslateY(float f10) {
        boolean z10;
        boolean z11;
        if (f10 <= 4.0f) {
            if (this.targetAngle % ((float) f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE) == 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 ? getDrawableScaledWidth(f10) <= ((float) getWidth()) : getDrawableScaledHeight(f10) <= ((float) getHeight())) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean canTranslateY$default(SNSRotationZoomableImageView sNSRotationZoomableImageView, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = sNSRotationZoomableImageView.currentScale;
        }
        return sNSRotationZoomableImageView.canTranslateY(f10);
    }

    /* access modifiers changed from: private */
    public final void computeViewPort() {
        RectF rectF = this.viewPort;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getDrawableWidth();
        rectF.bottom = getDrawableHeight();
        this.mtrx.mapRect(this.viewPort);
    }

    private final void finishScale() {
        if (this.currentScale < getMinScale()) {
            this.scroller.forceFinished(true);
            animateScale(getFitScale(), ((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f);
        } else if (this.currentScale > 4.0f) {
            this.scroller.forceFinished(true);
            this.lastViewPortCenterSaved = false;
            animateScale(4.0f, this.lastViewPortCenterX, this.lastViewPortCenterY);
        }
    }

    /* access modifiers changed from: private */
    public final void fling(int i10, int i11) {
        this.scroller.forceFinished(true);
        RectF rectF = this.viewPort;
        float f10 = rectF.left;
        this.touchStartX = f10;
        float f11 = rectF.top;
        this.touchStartY = f11;
        this.scroller.fling((int) f10, (int) f11, i10, i11, getWidth() - ((int) this.viewPort.width()), 0, getHeight() - ((int) this.viewPort.height()), 0);
        n0.m0(this);
    }

    private final float getDrawableHeight() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            return (float) drawable.getIntrinsicHeight();
        }
        return 0.0f;
    }

    private final float getDrawableScaledHeight(float f10) {
        return getDrawableHeight() * f10;
    }

    private final float getDrawableScaledWidth(float f10) {
        return getDrawableWidth() * f10;
    }

    private final float getDrawableWidth() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            return (float) drawable.getIntrinsicWidth();
        }
        return 0.0f;
    }

    /* access modifiers changed from: private */
    public final float getFitScale() {
        boolean z10;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 1.0f;
        }
        float intrinsicWidth = (float) drawable.getIntrinsicWidth();
        float intrinsicHeight = (float) drawable.getIntrinsicHeight();
        if (this.targetAngle % ((float) f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE) == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return Math.min(((float) getWidth()) / intrinsicWidth, ((float) getHeight()) / intrinsicHeight);
        }
        return Math.min(((float) getWidth()) / intrinsicHeight, ((float) getHeight()) / intrinsicWidth);
    }

    private final float getMinScale() {
        return getFitScale();
    }

    private final void reduceClipping() {
        boolean z10;
        computeViewPort();
        if (this.viewPort.width() > ((float) getWidth())) {
            RectF rectF = this.viewPort;
            if (rectF.left > 0.0f && rectF.right > ((float) getWidth())) {
                this.mtrx.postTranslate(-this.viewPort.left, 0.0f);
            }
            if (this.viewPort.right < ((float) getWidth()) && this.viewPort.left < 0.0f) {
                this.mtrx.postTranslate(((float) getWidth()) - this.viewPort.right, 0.0f);
            }
        }
        if (this.viewPort.height() > ((float) getHeight())) {
            RectF rectF2 = this.viewPort;
            if (rectF2.top > 0.0f && rectF2.bottom > ((float) getHeight())) {
                this.mtrx.postTranslate(0.0f, -this.viewPort.top);
            }
            if (this.viewPort.bottom < ((float) getHeight()) && this.viewPort.top < 0.0f) {
                this.mtrx.postTranslate(0.0f, ((float) getHeight()) - this.viewPort.bottom);
            }
        }
        boolean z11 = true;
        if (this.viewPort.width() < ((float) getWidth())) {
            float width = (((float) getWidth()) / 2.0f) - this.viewPort.centerX();
            if (width == 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                this.mtrx.postTranslate(width, 0.0f);
            }
        }
        if (this.viewPort.height() < ((float) getHeight())) {
            float height = (((float) getHeight()) / 2.0f) - this.viewPort.centerY();
            if (height != 0.0f) {
                z11 = false;
            }
            if (!z11) {
                this.mtrx.postTranslate(0.0f, height);
            }
        }
        updateMatrix();
    }

    public static /* synthetic */ void rotate$default(SNSRotationZoomableImageView sNSRotationZoomableImageView, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        sNSRotationZoomableImageView.rotate(f10, z10);
    }

    /* access modifiers changed from: private */
    /* renamed from: rotationAnimation$lambda-3$lambda-2  reason: not valid java name */
    public static final void m42rotationAnimation$lambda3$lambda2(SNSRotationZoomableImageView sNSRotationZoomableImageView, b bVar, boolean z10, float f10, float f11) {
        float f12 = (float) 360;
        float f13 = sNSRotationZoomableImageView.targetAngle % f12;
        if (f13 < 0.0f) {
            f13 += f12;
        }
        sNSRotationZoomableImageView.setRotationAngle(f13);
        sNSRotationZoomableImageView.targetAngle = f13;
    }

    /* access modifiers changed from: private */
    public final void setRotationAngle(float f10) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            this.rotationAngle = f10;
            float intrinsicWidth = (float) drawable.getIntrinsicWidth();
            float intrinsicHeight = (float) drawable.getIntrinsicHeight();
            Matrix matrix = this.mtrx;
            float f11 = intrinsicWidth / 2.0f;
            float f12 = intrinsicHeight / 2.0f;
            matrix.setRotate(f10, f11, f12);
            float fitScale = getFitScale();
            matrix.postScale(fitScale, fitScale, f11, f12);
            float f13 = (float) 2;
            matrix.postTranslate((-(intrinsicWidth - ((float) getWidth()))) / f13, (-(intrinsicHeight - ((float) getHeight()))) / f13);
            this.currentScale = fitScale;
            updateMatrix();
        }
    }

    private final void updateMatrix() {
        setImageMatrix(this.mtrx);
        computeViewPort();
    }

    public final void clearImage() {
        setImageResource(17170445);
        this.rotationAnimation.c();
        ValueAnimator valueAnimator = this.scaleAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.scaleAnimation = null;
    }

    public void computeScroll() {
        super.computeScroll();
        if (this.scroller.computeScrollOffset()) {
            int currX = this.scroller.getCurrX();
            int currY = this.scroller.getCurrY();
            float f10 = (float) currX;
            float f11 = f10 - this.touchStartX;
            float f12 = (float) currY;
            float f13 = f12 - this.touchStartY;
            Matrix matrix = this.mtrx;
            if (!canTranslateX$default(this, 0.0f, 1, (Object) null)) {
                f11 = 0.0f;
            }
            if (!canTranslateY$default(this, 0.0f, 1, (Object) null)) {
                f13 = 0.0f;
            }
            matrix.postTranslate(f11, f13);
            this.touchStartX = f10;
            this.touchStartY = f12;
            reduceClipping();
            n0.m0(this);
        }
    }

    public final int getRotation() {
        return (int) this.targetAngle;
    }

    public final boolean getZoomEnabled() {
        return this.zoomEnabled;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.scaleAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.scaleAnimation = null;
        this.rotationAnimation.c();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.currentScale = getFitScale();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0023, code lost:
        if (r0 != 6) goto L_0x0122;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            r13 = this;
            boolean r0 = r13.zoomEnabled
            if (r0 == 0) goto L_0x019d
            if (r14 != 0) goto L_0x0008
            goto L_0x019d
        L_0x0008:
            android.view.GestureDetector r0 = r13.gestureDetector
            r0.onTouchEvent(r14)
            int r0 = r14.getActionMasked()
            r1 = 2
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L_0x012f
            if (r0 == r4) goto L_0x0127
            if (r0 == r1) goto L_0x002c
            r5 = 3
            if (r0 == r5) goto L_0x0027
            r5 = 5
            if (r0 == r5) goto L_0x012f
            r1 = 6
            if (r0 == r1) goto L_0x0027
            goto L_0x0122
        L_0x0027:
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r14 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.NONE
            r13.touchMode = r14
            return r4
        L_0x002c:
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r0 = r13.touchMode
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r1 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.DRAG
            r5 = 0
            if (r0 != r1) goto L_0x0066
            float r0 = r14.getX(r3)
            float r1 = r13.touchStartX
            float r0 = r0 - r1
            float r1 = r14.getY(r3)
            float r2 = r13.touchStartY
            float r1 = r1 - r2
            android.graphics.Matrix r2 = r13.mtrx
            r6 = 0
            boolean r7 = canTranslateX$default(r13, r5, r4, r6)
            if (r7 == 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r0 = 0
        L_0x004c:
            boolean r6 = canTranslateY$default(r13, r5, r4, r6)
            if (r6 == 0) goto L_0x0053
            r5 = r1
        L_0x0053:
            r2.postTranslate(r0, r5)
            float r0 = r14.getX(r3)
            r13.touchStartX = r0
            float r14 = r14.getY(r3)
            r13.touchStartY = r14
            r13.reduceClipping()
            return r4
        L_0x0066:
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r1 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.ZOOM
            if (r0 != r1) goto L_0x0122
            int r0 = r13.pointerId1
            int r0 = r14.findPointerIndex(r0)
            int r1 = r13.pointerId2
            int r1 = r14.findPointerIndex(r1)
            if (r0 < 0) goto L_0x011d
            if (r1 >= 0) goto L_0x007c
            goto L_0x011d
        L_0x007c:
            float r3 = r14.getX(r1)
            float r6 = r14.getX(r0)
            float r3 = r3 - r6
            double r6 = (double) r3
            float r3 = r14.getY(r1)
            float r8 = r14.getY(r0)
            float r3 = r3 - r8
            double r8 = (double) r3
            double r6 = java.lang.Math.hypot(r6, r8)
            float r3 = (float) r6
            float r6 = r13.touchStartDistance
            float r6 = r3 / r6
            float r7 = r14.getX(r0)
            float r8 = r14.getX(r1)
            float r7 = r7 + r8
            float r7 = r7 / r2
            float r0 = r14.getY(r0)
            float r14 = r14.getY(r1)
            float r0 = r0 + r14
            float r0 = r0 / r2
            float r14 = r13.touchStartX
            float r14 = r7 - r14
            float r1 = r13.touchStartY
            float r1 = r0 - r1
            float r8 = r13.currentScale
            float r8 = r8 * r6
            boolean r8 = r13.canTranslateX(r8)
            float r9 = r13.currentScale
            float r9 = r9 * r6
            boolean r9 = r13.canTranslateY(r9)
            float r10 = r13.currentScale
            float r10 = r10 * r6
            r11 = 1082130432(0x40800000, float:4.0)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L_0x00e5
            boolean r10 = r13.lastViewPortCenterSaved
            if (r10 != 0) goto L_0x00e5
            android.graphics.RectF r10 = r13.viewPort
            float r10 = r10.centerX()
            r13.lastViewPortCenterX = r10
            android.graphics.RectF r10 = r13.viewPort
            float r10 = r10.centerY()
            r13.lastViewPortCenterY = r10
            r13.lastViewPortCenterSaved = r4
        L_0x00e5:
            android.graphics.Matrix r10 = r13.mtrx
            if (r8 == 0) goto L_0x00ec
            float r11 = r13.touchStartX
            goto L_0x00f2
        L_0x00ec:
            int r11 = r13.getWidth()
            float r11 = (float) r11
            float r11 = r11 / r2
        L_0x00f2:
            if (r9 == 0) goto L_0x00f7
            float r2 = r13.touchStartY
            goto L_0x00fe
        L_0x00f7:
            int r12 = r13.getHeight()
            float r12 = (float) r12
            float r2 = r12 / r2
        L_0x00fe:
            r10.postScale(r6, r6, r11, r2)
            android.graphics.Matrix r2 = r13.mtrx
            if (r8 == 0) goto L_0x0106
            goto L_0x0107
        L_0x0106:
            r14 = 0
        L_0x0107:
            if (r9 == 0) goto L_0x010a
            r5 = r1
        L_0x010a:
            r2.postTranslate(r14, r5)
            float r14 = r13.currentScale
            float r14 = r14 * r6
            r13.currentScale = r14
            r13.touchStartDistance = r3
            r13.touchStartX = r7
            r13.touchStartY = r0
            r13.reduceClipping()
            return r4
        L_0x011d:
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r14 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.NONE
            r13.touchMode = r14
            return r3
        L_0x0122:
            boolean r14 = super.onTouchEvent(r14)
            return r14
        L_0x0127:
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r14 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.NONE
            r13.touchMode = r14
            r13.finishScale()
            return r4
        L_0x012f:
            android.widget.Scroller r0 = r13.scroller
            r0.forceFinished(r4)
            int r0 = r14.getPointerCount()
            if (r0 != r1) goto L_0x0182
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r0 = r13.touchMode
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r1 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.ZOOM
            if (r0 == r1) goto L_0x0182
            r13.touchMode = r1
            int r0 = r14.getPointerId(r3)
            r13.pointerId1 = r0
            int r0 = r14.getPointerId(r4)
            r13.pointerId2 = r0
            float r0 = r14.getX(r4)
            float r1 = r14.getX(r3)
            float r0 = r0 - r1
            double r0 = (double) r0
            float r5 = r14.getY(r4)
            float r6 = r14.getY(r3)
            float r5 = r5 - r6
            double r5 = (double) r5
            double r0 = java.lang.Math.hypot(r0, r5)
            float r0 = (float) r0
            r13.touchStartDistance = r0
            float r0 = r14.getX(r3)
            float r1 = r14.getX(r4)
            float r0 = r0 + r1
            float r0 = r0 / r2
            r13.touchStartX = r0
            float r0 = r14.getY(r3)
            float r14 = r14.getY(r4)
            float r0 = r0 + r14
            float r0 = r0 / r2
            r13.touchStartY = r0
            goto L_0x019c
        L_0x0182:
            int r0 = r14.getPointerCount()
            if (r0 != r4) goto L_0x019c
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r0 = r13.touchMode
            com.sumsub.sns.core.widget.SNSRotationZoomableImageView$TouchMode r1 = com.sumsub.sns.core.widget.SNSRotationZoomableImageView.TouchMode.DRAG
            if (r0 == r1) goto L_0x019c
            r13.touchMode = r1
            float r0 = r14.getX(r3)
            r13.touchStartX = r0
            float r14 = r14.getY(r3)
            r13.touchStartY = r14
        L_0x019c:
            return r4
        L_0x019d:
            boolean r14 = super.onTouchEvent(r14)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.SNSRotationZoomableImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void rotate(float f10, boolean z10) {
        this.scroller.forceFinished(true);
        if (z10) {
            this.targetAngle = f10;
        } else {
            this.targetAngle += f10;
        }
        this.rotationAnimation.r(this.targetAngle * 1000.0f);
    }

    public final void rotateCCW() {
        rotate$default(this, -90.0f, false, 2, (Object) null);
    }

    public final void rotateCW() {
        rotate$default(this, 90.0f, false, 2, (Object) null);
    }

    public final void setImageBitmapWithRotation(Bitmap bitmap, int i10) {
        setImageBitmap(bitmap);
        float f10 = (float) i10;
        this.targetAngle = f10;
        this.rotationAnimation.r(f10 * 1000.0f);
        this.rotationAnimation.x();
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.targetAngle = 0.0f;
        this.rotationAnimation.r(0.0f);
        this.rotationAnimation.x();
    }

    public final void setZoomEnabled(boolean z10) {
        this.zoomEnabled = z10;
    }

    public SNSRotationZoomableImageView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        SNSRotationZoomableImageView$rotationPositionHolder$1 sNSRotationZoomableImageView$rotationPositionHolder$1 = new SNSRotationZoomableImageView$rotationPositionHolder$1(this);
        this.rotationPositionHolder = sNSRotationZoomableImageView$rotationPositionHolder$1;
        d dVar = new d(this, sNSRotationZoomableImageView$rotationPositionHolder$1, 0.0f);
        dVar.t().d(1.0f);
        dVar.t().f(1500.0f);
        dVar.b(new q(this));
        this.rotationAnimation = dVar;
        this.gestureDetector = new GestureDetector(context, new GestureListener());
        Matrix matrix = new Matrix();
        matrix.setTranslate(1.0f, 1.0f);
        matrix.setScale(1.0f, 1.0f);
        this.mtrx = matrix;
        this.touchMode = TouchMode.NONE;
        this.currentScale = 1.0f;
        this.viewPort = new RectF();
        this.scroller = new Scroller(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSRotationZoomableImageView, i10, 0);
        this.zoomEnabled = obtainStyledAttributes.getBoolean(R$styleable.SNSRotationZoomableImageView_sns_zoomEnabled, false);
        obtainStyledAttributes.recycle();
        setScaleType(ImageView.ScaleType.MATRIX);
        updateMatrix();
    }
}
