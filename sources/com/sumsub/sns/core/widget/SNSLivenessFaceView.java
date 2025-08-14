package com.sumsub.sns.core.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.dynamicanimation.animation.b;
import androidx.dynamicanimation.animation.d;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u00014\u0018\u0000 y2\u00020\u0001:\u0003yz{B1\b\u0007\u0012\u0006\u0010r\u001a\u00020q\u0012\n\b\u0002\u0010t\u001a\u0004\u0018\u00010s\u0012\b\b\u0002\u0010u\u001a\u00020\b\u0012\b\b\u0002\u0010v\u001a\u00020\b¢\u0006\u0004\bw\u0010xJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0014J(\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0014J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0002H\u0002R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R$\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0002@BX\u000e¢\u0006\f\n\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!\"\u0004\b*\u0010+R(\u0010-\u001a\u0004\u0018\u00010,2\b\u0010#\u001a\u0004\u0018\u00010,8\u0002@BX\u000e¢\u0006\f\n\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00105\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010A\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0002@BX\u000e¢\u0006\f\n\u0004\bA\u0010%\"\u0004\bB\u0010'R\u001c\u0010D\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\bD\u0010E\u0012\u0004\bF\u0010GR\u001c\u0010H\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\bH\u0010%\u0012\u0004\bI\u0010GR\u001c\u0010J\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\bJ\u0010%\u0012\u0004\bK\u0010GR\u001a\u0010M\u001a\u00020L8\u0002X\u0004¢\u0006\f\n\u0004\bM\u0010N\u0012\u0004\bO\u0010GR\u0014\u0010Q\u001a\u00020P8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020P8\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u0010RR$\u0010T\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0002@BX\u000e¢\u0006\f\n\u0004\bT\u0010%\"\u0004\bU\u0010'R\u001a\u0010V\u001a\u00020P8\u0002X\u0004¢\u0006\f\n\u0004\bV\u0010R\u0012\u0004\bW\u0010GR\u0014\u0010Y\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010[\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010ZR\u0014\u0010\\\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0014\u0010]\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010ZR\u0014\u0010^\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010ZR\u0014\u0010_\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010ZR\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u00102R\u0016\u0010a\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u00102R\u0016\u0010b\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u00102R\u0014\u0010c\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\bc\u00102R\u0014\u0010d\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\bd\u00102R$\u0010f\u001a\u00020e2\u0006\u0010#\u001a\u00020e8\u0002@BX\u000e¢\u0006\f\n\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0011\u0010m\u001a\u00020j8F¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010o\u001a\u00020n8BX\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006|"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSLivenessFaceView;", "Landroid/view/View;", "", "setRecognizingState", "setFaceDetectedState", "setFaceAnalyzingState", "setScanCompleteState", "onDetachedFromWindow", "", "w", "h", "oldw", "oldh", "onSizeChanged", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "color", "setOverlayColor", "setFaceRecognizedColor", "setFaceMarkerActiveColor", "setFaceMarkerInActiveColor", "drawRecognizingCircle", "drawMarkers", "drawRecognizingArc", "updateOverlay", "Landroid/graphics/RectF;", "helperRectF", "Landroid/graphics/RectF;", "getHelperRectF", "()Landroid/graphics/RectF;", "", "value", "recognizingFactor", "F", "setRecognizingFactor", "(F)V", "faceRectangle", "getFaceRectangle", "setFaceRectangle", "(Landroid/graphics/RectF;)V", "Landroid/graphics/Bitmap;", "bgBitmap", "Landroid/graphics/Bitmap;", "setBgBitmap", "(Landroid/graphics/Bitmap;)V", "maxRadius", "I", "focusRadius", "com/sumsub/sns/core/widget/SNSLivenessFaceView$radiusHolder$1", "radiusHolder", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$radiusHolder$1;", "Landroidx/dynamicanimation/animation/d;", "radiusAnimation", "Landroidx/dynamicanimation/animation/d;", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceStateListener;", "stateListener", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceStateListener;", "getStateListener", "()Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceStateListener;", "setStateListener", "(Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceStateListener;)V", "detectingFactor", "setDetectingFactor", "", "detectingAnimationSpeed", "J", "getDetectingAnimationSpeed$annotations", "()V", "detectingArc1RotationAngle", "getDetectingArc1RotationAngle$annotations", "detectingArc2RotationAngle", "getDetectingArc2RotationAngle$annotations", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "updater", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "getUpdater$annotations", "Landroid/animation/ValueAnimator;", "recognizingAnimationDirect", "Landroid/animation/ValueAnimator;", "recognizingAnimationInDirect", "progressRotationAngle", "setProgressRotationAngle", "progressRotationAnimator", "getProgressRotationAnimator$annotations", "Landroid/graphics/Paint;", "mFaceProgressMarkerPaint", "Landroid/graphics/Paint;", "mFaceDetectionCirclePaint", "mFaceCutCirclePaint", "mFaceScanCompletePaint", "mFaceRecognizingPaint", "mFaceRectanglePaint", "mColorFaceMarkerActive", "mColorFaceMarkerInActive", "mColorOverlay", "mMarkerSize", "mMarkerPadding", "Lkotlin/ranges/IntRange;", "progressRange", "Lkotlin/ranges/IntRange;", "setProgressRange", "(Lkotlin/ranges/IntRange;)V", "Landroid/graphics/Rect;", "getFaceCapturingRect", "()Landroid/graphics/Rect;", "faceCapturingRect", "", "isAnalyzing", "()Z", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Companion", "SNSFaceStateListener", "SNSFaceViewState", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSLivenessFaceView extends View {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private Bitmap bgBitmap;
    private long detectingAnimationSpeed;
    private float detectingArc1RotationAngle;
    private float detectingArc2RotationAngle;
    private float detectingFactor;
    private RectF faceRectangle;
    private int focusRadius;
    @NotNull
    private final RectF helperRectF;
    private int mColorFaceMarkerActive;
    private int mColorFaceMarkerInActive;
    private int mColorOverlay;
    @NotNull
    private final Paint mFaceCutCirclePaint;
    @NotNull
    private final Paint mFaceDetectionCirclePaint;
    @NotNull
    private final Paint mFaceProgressMarkerPaint;
    @NotNull
    private final Paint mFaceRecognizingPaint;
    @NotNull
    private final Paint mFaceRectanglePaint;
    @NotNull
    private final Paint mFaceScanCompletePaint;
    private final int mMarkerPadding;
    private final int mMarkerSize;
    private int maxRadius;
    @NotNull
    private IntRange progressRange;
    private float progressRotationAngle;
    @NotNull
    private final ValueAnimator progressRotationAnimator;
    @NotNull
    private final d radiusAnimation;
    @NotNull
    private final SNSLivenessFaceView$radiusHolder$1 radiusHolder;
    /* access modifiers changed from: private */
    @NotNull
    public final ValueAnimator recognizingAnimationDirect;
    /* access modifiers changed from: private */
    @NotNull
    public final ValueAnimator recognizingAnimationInDirect;
    /* access modifiers changed from: private */
    public float recognizingFactor;
    private SNSFaceStateListener stateListener;
    @NotNull
    private final ValueAnimator.AnimatorUpdateListener updater;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$Companion;", "", "()V", "ANIMATION_MULTIPLIER", "", "ANIMATION_SPEED", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceStateListener;", "", "onState", "", "state", "Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceViewState;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface SNSFaceStateListener {
        void onState(@NotNull SNSFaceViewState sNSFaceViewState);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSLivenessFaceView$SNSFaceViewState;", "", "(Ljava/lang/String;I)V", "Recognizing", "Recognized", "Analyzing", "Complete", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SNSFaceViewState {
        Recognizing,
        Recognized,
        Analyzing,
        Complete
    }

    public SNSLivenessFaceView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSLivenessFaceView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_ProofaceViewStyle : i10, (i12 & 8) != 0 ? R$style.SNSProofaceViewStyle : i11);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00e7 A[LOOP:0: B:10:0x0079->B:22:0x00e7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00f4 A[EDGE_INSN: B:24:0x00f4->B:23:0x00f4 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void drawMarkers(android.graphics.Canvas r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = 1
            float r2 = (float) r1
            float r3 = r0.recognizingFactor
            r4 = -1109309522(0xffffffffbde147ae, float:-0.11)
            r5 = 1038174126(0x3de147ae, float:0.11)
            float r3 = hl.m.i(r3, r4, r5)
            r4 = 10
            float r4 = (float) r4
            float r3 = r3 * r4
            float r3 = java.lang.Math.abs(r3)
            float r2 = r2 - r3
            r3 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x00f7
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0027
            goto L_0x00f7
        L_0x0027:
            int r3 = r0.mMarkerSize
            float r3 = (float) r3
            float r3 = r3 * r2
            int r2 = r0.focusRadius
            float r4 = (float) r2
            int r5 = r0.maxRadius
            int r5 = r5 - r2
            float r2 = (float) r5
            float r5 = r0.recognizingFactor
            float r2 = r2 * r5
            float r4 = r4 - r2
            int r2 = r0.mMarkerPadding
            float r2 = (float) r2
            float r4 = r4 + r2
            android.graphics.Rect r2 = r22.getFaceCapturingRect()
            int r2 = r2.centerX()
            float r2 = (float) r2
            android.graphics.Rect r5 = r22.getFaceCapturingRect()
            int r5 = r5.centerY()
            float r5 = (float) r5
            r23.save()
            float r6 = r0.progressRotationAngle
            r13 = r23
            r13.rotate(r6, r2, r5)
            r6 = 360(0x168, float:5.04E-43)
            r14 = 0
            kotlin.ranges.IntRange r6 = hl.m.r(r14, r6)
            r7 = 4
            kotlin.ranges.a r6 = hl.m.q(r6, r7)
            int r7 = r6.d()
            int r15 = r6.e()
            int r6 = r6.f()
            if (r6 <= 0) goto L_0x0074
            if (r7 <= r15) goto L_0x0078
        L_0x0074:
            if (r6 >= 0) goto L_0x00f4
            if (r15 > r7) goto L_0x00f4
        L_0x0078:
            r12 = r7
        L_0x0079:
            double r7 = (double) r12
            double r7 = java.lang.Math.toRadians(r7)
            float r7 = (float) r7
            double r8 = (double) r2
            double r10 = (double) r4
            r16 = r2
            double r1 = (double) r7
            double r17 = java.lang.Math.sin(r1)
            double r17 = r17 * r10
            r19 = r15
            double r14 = r8 + r17
            float r14 = (float) r14
            r15 = r6
            double r6 = (double) r5
            double r17 = java.lang.Math.cos(r1)
            double r10 = r10 * r17
            double r10 = r6 - r10
            float r10 = (float) r10
            float r11 = r4 + r3
            r17 = r3
            r18 = r4
            double r3 = (double) r11
            double r20 = java.lang.Math.sin(r1)
            double r20 = r20 * r3
            double r8 = r8 + r20
            float r11 = (float) r8
            double r1 = java.lang.Math.cos(r1)
            double r3 = r3 * r1
            double r6 = r6 - r3
            float r1 = (float) r6
            android.graphics.Paint r2 = r0.mFaceProgressMarkerPaint
            boolean r3 = r22.isAnalyzing()
            if (r3 != 0) goto L_0x00d1
            kotlin.ranges.IntRange r3 = r0.progressRange
            int r4 = r3.d()
            int r3 = r3.e()
            if (r12 > r3) goto L_0x00ca
            if (r4 > r12) goto L_0x00ca
            r3 = 1
            goto L_0x00cb
        L_0x00ca:
            r3 = 0
        L_0x00cb:
            if (r3 == 0) goto L_0x00ce
            goto L_0x00d1
        L_0x00ce:
            int r3 = r0.mColorFaceMarkerInActive
            goto L_0x00d3
        L_0x00d1:
            int r3 = r0.mColorFaceMarkerActive
        L_0x00d3:
            r2.setColor(r3)
            android.graphics.Paint r2 = r0.mFaceProgressMarkerPaint
            r7 = r23
            r8 = r14
            r9 = r10
            r10 = r11
            r11 = r1
            r1 = r12
            r12 = r2
            r7.drawLine(r8, r9, r10, r11, r12)
            r2 = r19
            if (r1 == r2) goto L_0x00f4
            int r12 = r1 + r15
            r6 = r15
            r3 = r17
            r4 = r18
            r1 = 1
            r14 = 0
            r15 = r2
            r2 = r16
            goto L_0x0079
        L_0x00f4:
            r23.restore()
        L_0x00f7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.SNSLivenessFaceView.drawMarkers(android.graphics.Canvas):void");
    }

    private final void drawRecognizingArc(Canvas canvas) {
        this.helperRectF.set(getFaceCapturingRect());
        float f10 = 0.0f;
        this.helperRectF.inset(0.0f, ((((float) 1) - Math.abs(this.detectingFactor)) * this.helperRectF.height()) / ((float) 2));
        if (this.detectingFactor > 0.0f) {
            f10 = 180.0f;
        }
        canvas.save();
        canvas.rotate(this.detectingArc1RotationAngle, this.helperRectF.centerX(), this.helperRectF.centerY());
        float f11 = f10;
        canvas.drawArc(this.helperRectF, f11, 180.0f, false, this.mFaceRecognizingPaint);
        canvas.rotate((-this.detectingArc1RotationAngle) - this.detectingArc2RotationAngle, this.helperRectF.centerX(), this.helperRectF.centerY());
        canvas.drawArc(this.helperRectF, f11, 180.0f, false, this.mFaceRecognizingPaint);
        canvas.restore();
    }

    private final void drawRecognizingCircle(Canvas canvas) {
        float f10;
        float centerX = (float) getFaceCapturingRect().centerX();
        float centerY = (float) getFaceCapturingRect().centerY();
        float f11 = this.recognizingFactor;
        if (f11 < 0.0f) {
            f10 = ((float) getFaceCapturingRect().width()) / 2.0f;
        } else {
            f10 = ((float) this.focusRadius) * (((float) 1) - f11);
        }
        Bitmap bitmap = this.bgBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        if (isAnalyzing()) {
            canvas.drawCircle(centerX, centerY, f10, this.mFaceScanCompletePaint);
        } else {
            canvas.drawCircle(centerX, centerY, f10, this.mFaceDetectionCirclePaint);
        }
    }

    private static /* synthetic */ void getDetectingAnimationSpeed$annotations() {
    }

    private static /* synthetic */ void getDetectingArc1RotationAngle$annotations() {
    }

    private static /* synthetic */ void getDetectingArc2RotationAngle$annotations() {
    }

    private static /* synthetic */ void getProgressRotationAnimator$annotations() {
    }

    private static /* synthetic */ void getUpdater$annotations() {
    }

    /* access modifiers changed from: private */
    public final boolean isAnalyzing() {
        return ((this.recognizingFactor > 0.0f ? 1 : (this.recognizingFactor == 0.0f ? 0 : -1)) == 0) && Intrinsics.a(this.progressRange, IntRange.f39170e.a());
    }

    /* access modifiers changed from: private */
    /* renamed from: progressRotationAnimator$lambda-8$lambda-7  reason: not valid java name */
    public static final void m38progressRotationAnimator$lambda8$lambda7(SNSLivenessFaceView sNSLivenessFaceView, ValueAnimator valueAnimator) {
        sNSLivenessFaceView.setProgressRotationAngle(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* access modifiers changed from: private */
    /* renamed from: radiusAnimation$lambda-1$lambda-0  reason: not valid java name */
    public static final void m39radiusAnimation$lambda1$lambda0(SNSLivenessFaceView sNSLivenessFaceView, b bVar, boolean z10, float f10, float f11) {
        boolean z11;
        SNSFaceViewState sNSFaceViewState;
        SNSFaceStateListener sNSFaceStateListener = sNSLivenessFaceView.stateListener;
        if (sNSFaceStateListener != null) {
            float f12 = sNSLivenessFaceView.recognizingFactor;
            boolean z12 = true;
            if (f12 == 0.0f) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (f12 != 1.0f) {
                    z12 = false;
                }
                if (z12) {
                    sNSFaceViewState = SNSFaceViewState.Complete;
                } else {
                    sNSFaceViewState = SNSFaceViewState.Recognizing;
                }
            } else if (sNSLivenessFaceView.isAnalyzing()) {
                sNSFaceViewState = SNSFaceViewState.Analyzing;
            } else {
                sNSFaceViewState = SNSFaceViewState.Recognized;
            }
            sNSFaceStateListener.onState(sNSFaceViewState);
        }
    }

    private final void setBgBitmap(Bitmap bitmap) {
        this.bgBitmap = bitmap;
        updateOverlay();
        invalidate();
    }

    private final void setDetectingFactor(float f10) {
        boolean z10;
        if (this.detectingFactor == f10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.detectingFactor = f10;
            postInvalidateOnAnimation();
        }
    }

    private final void setFaceMarkerActiveColor(int i10) {
        this.mColorFaceMarkerActive = i10;
    }

    private final void setFaceMarkerInActiveColor(int i10) {
        this.mColorFaceMarkerInActive = i10;
    }

    private final void setFaceRecognizedColor(int i10) {
        this.mFaceRecognizingPaint.setColor(i10);
        this.mFaceDetectionCirclePaint.setColor(i10);
        invalidate();
    }

    private final void setOverlayColor(int i10) {
        this.mColorOverlay = i10;
        invalidate();
    }

    private final void setProgressRange(IntRange intRange) {
        if (!Intrinsics.a(intRange, this.progressRange)) {
            this.progressRange = intRange;
            postInvalidateOnAnimation();
        }
    }

    private final void setProgressRotationAngle(float f10) {
        boolean z10;
        if (f10 == this.progressRotationAngle) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.progressRotationAngle = f10;
            postInvalidateOnAnimation();
        }
    }

    /* access modifiers changed from: private */
    public final void setRecognizingFactor(float f10) {
        boolean z10;
        if (this.recognizingFactor == f10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.recognizingFactor = m.i(f10, -1.0f, 1.0f);
            updateOverlay();
            postInvalidate();
        }
    }

    private final void updateOverlay() {
        float f10;
        float centerX = (float) getFaceCapturingRect().centerX();
        float centerY = (float) getFaceCapturingRect().centerY();
        float f11 = this.recognizingFactor;
        if (f11 < 0.0f) {
            f10 = ((float) getFaceCapturingRect().width()) / 2.0f;
        } else {
            f10 = ((float) this.focusRadius) * (((float) 1) - f11);
        }
        Bitmap bitmap = this.bgBitmap;
        if (bitmap != null) {
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(this.mColorOverlay);
            canvas.drawCircle(centerX, centerY, f10, this.mFaceCutCirclePaint);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: updater$lambda-2  reason: not valid java name */
    public static final void m40updater$lambda2(SNSLivenessFaceView sNSLivenessFaceView, ValueAnimator valueAnimator) {
        sNSLivenessFaceView.setDetectingFactor(((Float) valueAnimator.getAnimatedValue()).floatValue());
        sNSLivenessFaceView.detectingArc1RotationAngle += Math.abs(sNSLivenessFaceView.detectingFactor) * 0.3f;
        sNSLivenessFaceView.detectingArc2RotationAngle += Math.abs(sNSLivenessFaceView.detectingFactor) * 0.5f;
    }

    @NotNull
    public final Rect getFaceCapturingRect() {
        int g10 = m.g((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom()) - (((this.mMarkerPadding * 2) + (this.mMarkerSize * 2)) + ((int) this.mFaceProgressMarkerPaint.getStrokeWidth()));
        int width = ((((getWidth() - getPaddingLeft()) - getPaddingRight()) - g10) / 2) + getPaddingLeft();
        int height = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - g10) / 2) + getPaddingTop();
        return new Rect(width, height, width + g10, g10 + height);
    }

    public final RectF getFaceRectangle() {
        return this.faceRectangle;
    }

    @NotNull
    public final RectF getHelperRectF() {
        return this.helperRectF;
    }

    public final SNSFaceStateListener getStateListener() {
        return this.stateListener;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.radiusAnimation.c();
        this.recognizingAnimationDirect.cancel();
        this.recognizingAnimationInDirect.cancel();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        boolean z10;
        RectF rectF;
        super.onDraw(canvas);
        canvas.save();
        drawRecognizingCircle(canvas);
        if (isAnalyzing()) {
            drawMarkers(canvas);
        }
        if (this.recognizingFactor == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !isAnalyzing()) {
            drawRecognizingArc(canvas);
        }
        if (this.recognizingFactor < 0.0f && (rectF = this.faceRectangle) != null) {
            canvas.drawRect(rectF, this.mFaceRectanglePaint);
        }
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int g10 = m.g((View.MeasureSpec.getSize(i10) - getPaddingStart()) - getPaddingEnd(), (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom());
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingStart() + g10 + getPaddingEnd(), 1073741824), View.MeasureSpec.makeMeasureSpec(g10 + getPaddingTop() + getPaddingBottom(), 1073741824));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        boolean z10;
        Bitmap bitmap;
        super.onSizeChanged(i10, i11, i12, i13);
        Rect faceCapturingRect = getFaceCapturingRect();
        float d10 = (float) m.d(faceCapturingRect.centerX(), i10 - faceCapturingRect.centerX());
        float d11 = (float) m.d(faceCapturingRect.centerY(), i11 - faceCapturingRect.centerY());
        this.maxRadius = (int) ((float) Math.sqrt((double) ((d10 * d10) + (d11 * d11))));
        this.focusRadius = getFaceCapturingRect().width() / 2;
        Bitmap bitmap2 = this.bgBitmap;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 && (bitmap = this.bgBitmap) != null) {
            bitmap.recycle();
        }
        setBgBitmap(Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888));
    }

    public final void setFaceAnalyzingState() {
        this.radiusAnimation.r(0.0f);
        setProgressRange(IntRange.f39170e.a());
        this.recognizingAnimationDirect.cancel();
        this.recognizingAnimationInDirect.cancel();
        if (!this.progressRotationAnimator.isStarted()) {
            this.progressRotationAnimator.start();
        }
    }

    public final void setFaceDetectedState() {
        this.radiusAnimation.r(0.0f);
        if (!this.recognizingAnimationDirect.isStarted() && !this.recognizingAnimationInDirect.isStarted()) {
            this.recognizingAnimationDirect.start();
            this.recognizingAnimationInDirect.cancel();
        }
        setProgressRange(new IntRange(0, 360));
        if (!this.progressRotationAnimator.isStarted()) {
            this.progressRotationAnimator.start();
        }
    }

    public final void setFaceRectangle(RectF rectF) {
        if (!Intrinsics.a(rectF, this.faceRectangle)) {
            this.faceRectangle = rectF;
            postInvalidate();
        }
    }

    public final void setRecognizingState() {
        this.radiusAnimation.r(-1000.0f);
        setProgressRange(IntRange.f39170e.a());
        this.recognizingAnimationDirect.cancel();
        this.recognizingAnimationInDirect.cancel();
        this.progressRotationAnimator.cancel();
    }

    public final void setScanCompleteState() {
        this.radiusAnimation.r(1000.0f);
        setProgressRange(IntRange.f39170e.a());
        this.recognizingAnimationDirect.cancel();
        this.recognizingAnimationInDirect.cancel();
        this.progressRotationAnimator.cancel();
    }

    public final void setStateListener(SNSFaceStateListener sNSFaceStateListener) {
        this.stateListener = sNSFaceStateListener;
    }

    public SNSLivenessFaceView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        Integer color;
        Integer color2;
        Integer color3;
        this.helperRectF = new RectF();
        this.recognizingFactor = -1.0f;
        SNSLivenessFaceView$radiusHolder$1 sNSLivenessFaceView$radiusHolder$1 = new SNSLivenessFaceView$radiusHolder$1(this);
        this.radiusHolder = sNSLivenessFaceView$radiusHolder$1;
        d dVar = new d(this, sNSLivenessFaceView$radiusHolder$1, this.recognizingFactor);
        dVar.t().d(0.75f);
        dVar.t().f(200.0f);
        dVar.l(-1000.0f);
        dVar.k(1000.0f);
        dVar.b(new n(this));
        this.radiusAnimation = dVar;
        this.detectingFactor = -1.0f;
        this.detectingAnimationSpeed = 1000;
        this.detectingArc1RotationAngle = 25.0f;
        this.detectingArc2RotationAngle = 25.0f;
        o oVar = new o(this);
        this.updater = oVar;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{-1.0f, 1.0f});
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(this.detectingAnimationSpeed);
        ofFloat.addUpdateListener(oVar);
        ofFloat.addListener(new SNSLivenessFaceView$recognizingAnimationDirect$lambda4$$inlined$doOnEnd$1(this));
        this.recognizingAnimationDirect = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{1.0f, -1.0f});
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.setDuration(this.detectingAnimationSpeed);
        ofFloat2.addUpdateListener(oVar);
        ofFloat2.addListener(new SNSLivenessFaceView$recognizingAnimationInDirect$lambda6$$inlined$doOnEnd$1(this));
        this.recognizingAnimationInDirect = ofFloat2;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{0.0f, 4.0f});
        ofFloat3.setDuration(this.detectingAnimationSpeed);
        ofFloat3.setInterpolator(new LinearInterpolator());
        ofFloat3.addUpdateListener(new p(this));
        ofFloat3.setRepeatCount(-1);
        this.progressRotationAnimator = ofFloat3;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.mFaceProgressMarkerPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.mFaceDetectionCirclePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.mFaceCutCirclePaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mFaceScanCompletePaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        this.mFaceRecognizingPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setColor(-65281);
        paint6.setStrokeWidth((float) h.a(2));
        this.mFaceRectanglePaint = paint6;
        this.progressRange = IntRange.f39170e.a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSLivenessFaceView, i10, i11);
        this.mColorFaceMarkerActive = ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSLivenessFaceView_sns_ProofaceMarkerActiveColor, -65281);
        this.mColorFaceMarkerInActive = ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSLivenessFaceView_sns_ProofaceMarkerInActiveColor, -65281);
        paint.setStrokeWidth(obtainStyledAttributes.getDimension(R$styleable.SNSLivenessFaceView_sns_ProofaceMarkerStroke, 0.0f));
        paint2.setStrokeWidth(paint.getStrokeWidth());
        this.mMarkerSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSLivenessFaceView_sns_ProofaceMarkerSize, 0);
        this.mMarkerPadding = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSLivenessFaceView_sns_ProofaceMarkerPadding, 0);
        this.mColorOverlay = ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSLivenessFaceView_sns_ProofaceOverlayColor, -1);
        paint4.setColor(ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSLivenessFaceView_sns_ProofaceCompleteOverlayColor, -1));
        paint5.setColor(ExtensionsKt.getStyledColor(obtainStyledAttributes, R$styleable.SNSLivenessFaceView_sns_ProofaceRecognizingColor, -1));
        paint2.setColor(paint5.getColor());
        paint5.setStrokeWidth(obtainStyledAttributes.getDimension(R$styleable.SNSLivenessFaceView_sns_ProofaceRecognizingStroke, 0.0f));
        this.detectingAnimationSpeed = (long) obtainStyledAttributes.getInt(R$styleable.SNSLivenessFaceView_sns_ProofaceRecognizingAnimationSpeed, 1000);
        int i12 = R$styleable.SNSLivenessFaceView_android_padding;
        if (obtainStyledAttributes.hasValue(i12)) {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(i12, 0);
            setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        } else {
            setPadding(obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSLivenessFaceView_android_paddingLeft, getPaddingLeft()), obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSLivenessFaceView_android_paddingTop, getPaddingTop()), obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSLivenessFaceView_android_paddingRight, getPaddingRight()), obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSLivenessFaceView_android_paddingBottom, getPaddingBottom()));
        }
        obtainStyledAttributes.recycle();
        paint.setColor(this.mColorFaceMarkerActive);
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        SNSColorElement sNSColorElement = SNSColorElement.BACKGROUND_COMMON;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color3 = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) == null)) {
            setOverlayColor(color3.intValue());
        }
        SNSColorElement sNSColorElement2 = SNSColorElement.CONTENT_SUCCESS;
        com.sumsub.sns.core.theme.d customTheme2 = themeHelper.getCustomTheme();
        if (!(customTheme2 == null || (color2 = themeHelper.getColor(customTheme2, sNSColorElement2, themeHelper.isDarkTheme(this))) == null)) {
            int intValue = color2.intValue();
            setFaceRecognizedColor(intValue);
            setFaceMarkerActiveColor(intValue);
        }
        SNSColorElement sNSColorElement3 = SNSColorElement.CONTENT_WEAK;
        com.sumsub.sns.core.theme.d customTheme3 = themeHelper.getCustomTheme();
        if (customTheme3 != null && (color = themeHelper.getColor(customTheme3, sNSColorElement3, themeHelper.isDarkTheme(this))) != null) {
            setFaceMarkerInActiveColor(color.intValue());
        }
    }
}
