package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.ClampedCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.Shapeable;
import v1.a;

public class MaskableFrameLayout extends FrameLayout implements Maskable, Shapeable {
    private final RectF maskRect;
    private float maskXPercentage;
    private final MaskableDelegate maskableDelegate;
    @Nullable
    private OnMaskChangedListener onMaskChangedListener;
    @Nullable
    private Boolean savedForceCompatClippingEnabled;
    @NonNull
    private ShapeAppearanceModel shapeAppearanceModel;

    private static abstract class MaskableDelegate {
        boolean forceCompatClippingEnabled;
        RectF maskBounds;
        @Nullable
        ShapeAppearanceModel shapeAppearanceModel;
        final Path shapePath;

        private MaskableDelegate() {
            this.forceCompatClippingEnabled = false;
            this.maskBounds = new RectF();
            this.shapePath = new Path();
        }

        private void updateShapePath() {
            if (!this.maskBounds.isEmpty() && this.shapeAppearanceModel != null) {
                ShapeAppearancePathProvider.getInstance().calculatePath(this.shapeAppearanceModel, 1.0f, this.maskBounds, this.shapePath);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void invalidateClippingMethod(View view);

        /* access modifiers changed from: package-private */
        public boolean isForceCompatClippingEnabled() {
            return this.forceCompatClippingEnabled;
        }

        /* access modifiers changed from: package-private */
        public void maybeClip(Canvas canvas, CanvasCompat.CanvasOperation canvasOperation) {
            if (!shouldUseCompatClipping() || this.shapePath.isEmpty()) {
                canvasOperation.run(canvas);
                return;
            }
            canvas.save();
            canvas.clipPath(this.shapePath);
            canvasOperation.run(canvas);
            canvas.restore();
        }

        /* access modifiers changed from: package-private */
        public void onMaskChanged(View view, RectF rectF) {
            this.maskBounds = rectF;
            updateShapePath();
            invalidateClippingMethod(view);
        }

        /* access modifiers changed from: package-private */
        public void onShapeAppearanceChanged(View view, @NonNull ShapeAppearanceModel shapeAppearanceModel2) {
            this.shapeAppearanceModel = shapeAppearanceModel2;
            updateShapePath();
            invalidateClippingMethod(view);
        }

        /* access modifiers changed from: package-private */
        public void setForceCompatClippingEnabled(View view, boolean z10) {
            if (z10 != this.forceCompatClippingEnabled) {
                this.forceCompatClippingEnabled = z10;
                invalidateClippingMethod(view);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract boolean shouldUseCompatClipping();
    }

    private static class MaskableDelegateV14 extends MaskableDelegate {
        private MaskableDelegateV14() {
            super();
        }

        /* access modifiers changed from: package-private */
        public void invalidateClippingMethod(View view) {
            if (this.shapeAppearanceModel != null && !this.maskBounds.isEmpty() && shouldUseCompatClipping()) {
                view.invalidate();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean shouldUseCompatClipping() {
            return true;
        }
    }

    @RequiresApi
    private static class MaskableDelegateV22 extends MaskableDelegate {
        private boolean isShapeRoundRect = false;

        MaskableDelegateV22(View view) {
            super();
            initMaskOutlineProvider(view);
        }

        /* access modifiers changed from: private */
        public float getCornerRadiusFromShapeAppearance(@NonNull ShapeAppearanceModel shapeAppearanceModel, @NonNull RectF rectF) {
            return shapeAppearanceModel.getTopRightCornerSize().getCornerSize(rectF);
        }

        private void initMaskOutlineProvider(View view) {
            view.setOutlineProvider(new ViewOutlineProvider() {
                public void getOutline(View view, Outline outline) {
                    MaskableDelegateV22 maskableDelegateV22 = MaskableDelegateV22.this;
                    if (maskableDelegateV22.shapeAppearanceModel != null && !maskableDelegateV22.maskBounds.isEmpty()) {
                        MaskableDelegateV22 maskableDelegateV222 = MaskableDelegateV22.this;
                        RectF rectF = maskableDelegateV222.maskBounds;
                        outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, maskableDelegateV222.getCornerRadiusFromShapeAppearance(maskableDelegateV222.shapeAppearanceModel, rectF));
                    }
                }
            });
        }

        private void updateIsShapeRoundRect() {
            ShapeAppearanceModel shapeAppearanceModel;
            if (!this.maskBounds.isEmpty() && (shapeAppearanceModel = this.shapeAppearanceModel) != null) {
                this.isShapeRoundRect = shapeAppearanceModel.isRoundRect(this.maskBounds);
            }
        }

        /* access modifiers changed from: package-private */
        public void invalidateClippingMethod(View view) {
            updateIsShapeRoundRect();
            view.setClipToOutline(!shouldUseCompatClipping());
            if (shouldUseCompatClipping()) {
                view.invalidate();
            } else {
                view.invalidateOutline();
            }
        }

        public boolean shouldUseCompatClipping() {
            return !this.isShapeRoundRect || this.forceCompatClippingEnabled;
        }
    }

    @RequiresApi
    private static class MaskableDelegateV33 extends MaskableDelegate {
        MaskableDelegateV33(View view) {
            super();
            initMaskOutlineProvider(view);
        }

        private void initMaskOutlineProvider(View view) {
            view.setOutlineProvider(new ViewOutlineProvider() {
                public void getOutline(View view, Outline outline) {
                    if (!MaskableDelegateV33.this.shapePath.isEmpty()) {
                        outline.setPath(MaskableDelegateV33.this.shapePath);
                    }
                }
            });
        }

        /* access modifiers changed from: package-private */
        public void invalidateClippingMethod(View view) {
            view.setClipToOutline(!shouldUseCompatClipping());
            if (shouldUseCompatClipping()) {
                view.invalidate();
            } else {
                view.invalidateOutline();
            }
        }

        public boolean shouldUseCompatClipping() {
            return this.forceCompatClippingEnabled;
        }
    }

    public MaskableFrameLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private MaskableDelegate createMaskableDelegate() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return new MaskableDelegateV33(this);
        }
        if (i10 >= 22) {
            return new MaskableDelegateV22(this);
        }
        return new MaskableDelegateV14();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchDraw$1(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CornerSize lambda$setShapeAppearanceModel$0(CornerSize cornerSize) {
        if (cornerSize instanceof AbsoluteCornerSize) {
            return ClampedCornerSize.createFromCornerSize((AbsoluteCornerSize) cornerSize);
        }
        return cornerSize;
    }

    private void onMaskChanged() {
        if (getWidth() != 0) {
            float lerp = AnimationUtils.lerp(0.0f, ((float) getWidth()) / 2.0f, 0.0f, 1.0f, this.maskXPercentage);
            this.maskRect.set(lerp, 0.0f, ((float) getWidth()) - lerp, (float) getHeight());
            this.maskableDelegate.onMaskChanged(this, this.maskRect);
            OnMaskChangedListener onMaskChangedListener2 = this.onMaskChangedListener;
            if (onMaskChangedListener2 != null) {
                onMaskChangedListener2.onMaskChanged(this.maskRect);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        this.maskableDelegate.maybeClip(canvas, new a(this));
    }

    @NonNull
    public RectF getMaskRectF() {
        return this.maskRect;
    }

    public float getMaskXPercentage() {
        return this.maskXPercentage;
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.savedForceCompatClippingEnabled;
        if (bool != null) {
            this.maskableDelegate.setForceCompatClippingEnabled(this, bool.booleanValue());
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.savedForceCompatClippingEnabled = Boolean.valueOf(this.maskableDelegate.isForceCompatClippingEnabled());
        this.maskableDelegate.setForceCompatClippingEnabled(this, true);
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        onMaskChanged();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.maskRect.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.maskRect.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @VisibleForTesting
    public void setForceCompatClipping(boolean z10) {
        this.maskableDelegate.setForceCompatClippingEnabled(this, z10);
    }

    public void setMaskXPercentage(float f10) {
        float a10 = a.a(f10, 0.0f, 1.0f);
        if (this.maskXPercentage != a10) {
            this.maskXPercentage = a10;
            onMaskChanged();
        }
    }

    public void setOnMaskChangedListener(@Nullable OnMaskChangedListener onMaskChangedListener2) {
        this.onMaskChangedListener = onMaskChangedListener2;
    }

    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel2) {
        ShapeAppearanceModel withTransformedCornerSizes = shapeAppearanceModel2.withTransformedCornerSizes(new b());
        this.shapeAppearanceModel = withTransformedCornerSizes;
        this.maskableDelegate.onShapeAppearanceChanged(this, withTransformedCornerSizes);
    }

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.maskXPercentage = 0.0f;
        this.maskRect = new RectF();
        this.maskableDelegate = createMaskableDelegate();
        this.savedForceCompatClippingEnabled = null;
        setShapeAppearanceModel(ShapeAppearanceModel.builder(context, attributeSet, i10, 0, 0).build());
    }
}
