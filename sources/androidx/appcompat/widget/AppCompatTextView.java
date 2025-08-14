package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.i;
import androidx.core.text.h;
import androidx.core.widget.l0;
import androidx.core.widget.t;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class AppCompatTextView extends TextView implements l0, androidx.core.widget.b {
    private final e mBackgroundTintHelper;
    @NonNull
    private m mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    @Nullable
    private Future<h> mPrecomputedTextFuture;
    @Nullable
    private a mSuperCaller;
    private final t0 mTextClassifierHelper;
    private final u0 mTextHelper;

    private interface a {
        void a(int[] iArr, int i10);

        void b(int i10);

        int c();

        int d();

        int[] e();

        TextClassifier f();

        int g();

        void h(@Nullable TextClassifier textClassifier);

        void i(int i10);

        int j();

        void k(int i10);

        void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13);
    }

    @RequiresApi
    class b implements a {
        b() {
        }

        public void a(int[] iArr, int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public void b(int i10) {
        }

        public int c() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        public int d() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        public int[] e() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        public TextClassifier f() {
            return AppCompatTextView.super.getTextClassifier();
        }

        public int g() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        public void h(@Nullable TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        public void i(int i10) {
        }

        public int j() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        public void k(int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i10);
        }

        public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }
    }

    @RequiresApi
    class c extends b {
        c() {
            super();
        }

        public void b(int i10) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i10);
        }

        public void i(int i10) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i10);
        }
    }

    public AppCompatTextView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private void consumeTextFutureAndSetBlocking() {
        Future<h> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                t.o(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @NonNull
    private m getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new m(this);
        }
        return this.mEmojiTextViewHelper;
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            eVar.b();
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.b();
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (u2.f1519b) {
            return getSuperCaller().g();
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            return u0Var.e();
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (u2.f1519b) {
            return getSuperCaller().d();
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            return u0Var.f();
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (u2.f1519b) {
            return getSuperCaller().j();
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            return u0Var.g();
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (u2.f1519b) {
            return getSuperCaller().e();
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            return u0Var.h();
        }
        return new int[0];
    }

    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (!u2.f1519b) {
            u0 u0Var = this.mTextHelper;
            if (u0Var != null) {
                return u0Var.i();
            }
            return 0;
        } else if (getSuperCaller().c() == 1) {
            return 1;
        } else {
            return 0;
        }
    }

    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return t.r(super.getCustomSelectionActionModeCallback());
    }

    public int getFirstBaselineToTopHeight() {
        return t.b(this);
    }

    public int getLastBaselineToBottomHeight() {
        return t.c(this);
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    public a getSuperCaller() {
        if (this.mSuperCaller == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                this.mSuperCaller = new c();
            } else if (i10 >= 26) {
                this.mSuperCaller = new b();
            }
        }
        return this.mSuperCaller;
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Nullable
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.j();
    }

    @Nullable
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.k();
    }

    public CharSequence getText() {
        consumeTextFutureAndSetBlocking();
        return super.getText();
    }

    @RequiresApi
    @NonNull
    public TextClassifier getTextClassifier() {
        t0 t0Var;
        if (Build.VERSION.SDK_INT >= 28 || (t0Var = this.mTextClassifierHelper) == null) {
            return getSuperCaller().f();
        }
        return t0Var.a();
    }

    @NonNull
    public h.a getTextMetricsParamsCompat() {
        return t.g(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.r(this, onCreateInputConnection, editorInfo);
        return n.a(onCreateInputConnection, editorInfo, this);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.o(z10, i10, i11, i12, i13);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        consumeTextFutureAndSetBlocking();
        super.onMeasure(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10;
        super.onTextChanged(charSequence, i10, i11, i12);
        u0 u0Var = this.mTextHelper;
        if (u0Var == null || u2.f1519b || !u0Var.l()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.mTextHelper.c();
        }
    }

    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (u2.f1519b) {
            getSuperCaller().setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.t(i10, i11, i12, i13);
        }
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i10) throws IllegalArgumentException {
        if (u2.f1519b) {
            getSuperCaller().a(iArr, i10);
            return;
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.u(iArr, i10);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (u2.f1519b) {
            getSuperCaller().k(i10);
            return;
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.v(i10);
        }
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            eVar.g(i10);
        }
    }

    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.p();
        }
    }

    @RequiresApi
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.p();
        }
    }

    @RequiresApi
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.p();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.p();
        }
    }

    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(t.s(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().i(i10);
        } else {
            t.l(this, i10);
        }
    }

    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i10);
        } else {
            t.m(this, i10);
        }
    }

    public void setLineHeight(int i10) {
        t.n(this, i10);
    }

    public void setPrecomputedText(@NonNull h hVar) {
        t.o(this, hVar);
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        e eVar = this.mBackgroundTintHelper;
        if (eVar != null) {
            eVar.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.mTextHelper.w(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.mTextHelper.x(mode);
        this.mTextHelper.b();
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.q(context, i10);
        }
    }

    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        t0 t0Var;
        if (Build.VERSION.SDK_INT >= 28 || (t0Var = this.mTextClassifierHelper) == null) {
            getSuperCaller().h(textClassifier);
        } else {
            t0Var.b(textClassifier);
        }
    }

    public void setTextFuture(@Nullable Future<h> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull h.a aVar) {
        t.q(this, aVar);
    }

    public void setTextSize(int i10, float f10) {
        if (u2.f1519b) {
            super.setTextSize(i10, f10);
            return;
        }
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.A(i10, f10);
        }
    }

    public void setTypeface(@Nullable Typeface typeface, int i10) {
        if (!this.mIsSetTypefaceProcessing) {
            Typeface typeface2 = null;
            if (typeface != null && i10 > 0) {
                typeface2 = i.a(getContext(), typeface, i10);
            }
            this.mIsSetTypefaceProcessing = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i10);
            } finally {
                this.mIsSetTypefaceProcessing = false;
            }
        }
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(f2.b(context), attributeSet, i10);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        d2.a(this, getContext());
        e eVar = new e(this);
        this.mBackgroundTintHelper = eVar;
        eVar.e(attributeSet, i10);
        u0 u0Var = new u0(this);
        this.mTextHelper = u0Var;
        u0Var.m(attributeSet, i10);
        u0Var.b();
        this.mTextClassifierHelper = new t0(this);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @RequiresApi
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b10 = i10 != 0 ? d0.a.b(context, i10) : null;
        Drawable b11 = i11 != 0 ? d0.a.b(context, i11) : null;
        Drawable b12 = i12 != 0 ? d0.a.b(context, i12) : null;
        if (i13 != 0) {
            drawable = d0.a.b(context, i13);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(b10, b11, b12, drawable);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.p();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b10 = i10 != 0 ? d0.a.b(context, i10) : null;
        Drawable b11 = i11 != 0 ? d0.a.b(context, i11) : null;
        Drawable b12 = i12 != 0 ? d0.a.b(context, i12) : null;
        if (i13 != 0) {
            drawable = d0.a.b(context, i13);
        }
        setCompoundDrawablesWithIntrinsicBounds(b10, b11, b12, drawable);
        u0 u0Var = this.mTextHelper;
        if (u0Var != null) {
            u0Var.p();
        }
    }
}
