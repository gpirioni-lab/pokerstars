package we;

import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.casinog.views.MfSelectionView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class v1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v1 f28794a = new v1();

    public static final class a extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f28795a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f28796b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f28797c;

        a(EditText editText, float f10, float f11) {
            this.f28795a = editText;
            this.f28796b = f10;
            this.f28797c = f11;
        }

        public void a(@NotNull String str) {
            v1.f28794a.f(this.f28795a, str, this.f28796b, this.f28797c);
        }
    }

    public static final class b extends View.AccessibilityDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f28798a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2<Integer, Integer, Unit> f28799b;

        b(EditText editText, Function2<? super Integer, ? super Integer, Unit> function2) {
            this.f28798a = editText;
            this.f28799b = function2;
        }

        public void sendAccessibilityEvent(@NotNull View view, int i10) {
            super.sendAccessibilityEvent(view, i10);
            if (i10 == 8192) {
                EditText editText = this.f28798a;
                this.f28799b.invoke(Integer.valueOf(editText.getSelectionStart()), Integer.valueOf(editText.getSelectionEnd()));
            }
        }
    }

    private v1() {
    }

    /* access modifiers changed from: private */
    public final void f(EditText editText, String str, float f10, float f11) {
        float d10 = c.d(editText.getTextSize() * (((float) editText.getWidth()) / Layout.getDesiredWidth(str, new TextPaint(editText.getPaint()))) * 0.95f);
        if (d10 > f10 && d10 < f11) {
            f11 = d10;
        }
        editText.setTextSize(0, f11);
    }

    public static /* synthetic */ void i(v1 v1Var, String str, TextInputLayout textInputLayout, TextInputEditText textInputEditText, Function0 function0, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function0 = null;
        }
        v1Var.h(str, textInputLayout, textInputEditText, function0);
    }

    /* access modifiers changed from: private */
    public static final void j(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void k(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void l(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void e(@NotNull EditText editText) {
        float textSize = editText.getTextSize();
        editText.addTextChangedListener(new a(editText, 0.4f * textSize, textSize));
    }

    public final void g(MfSelectionView mfSelectionView) {
        if (mfSelectionView != null) {
            mfSelectionView.setFocusable(false);
            mfSelectionView.setEnabled(false);
            mfSelectionView.setAlpha(0.5f);
        }
    }

    public final void h(String str, TextInputLayout textInputLayout, TextInputEditText textInputEditText, Function0<Unit> function0) {
        if (textInputEditText != null) {
            textInputEditText.setFocusable(false);
            textInputEditText.setAlpha(0.3f);
            textInputEditText.setInputType(0);
            if (str != null) {
                textInputEditText.setText(str);
            }
            textInputEditText.setOnClickListener(new s1(function0));
        }
        if (textInputLayout != null) {
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setOnClickListener(new t1(function0));
            textInputLayout.setEndIconOnClickListener(new u1(function0));
        }
    }

    public final void m(String str, @NotNull TextInputLayout textInputLayout, @NotNull TextInputEditText textInputEditText, Function0<Unit> function0) {
        if (p1.u(str)) {
            h(str, textInputLayout, textInputEditText, function0);
        }
    }

    public final void n(@NotNull EditText editText) {
        editText.setClickable(false);
        editText.setLongClickable(false);
        editText.setFocusable(false);
        editText.setFocusableInTouchMode(false);
        editText.setInputType(0);
        editText.setSingleLine();
    }

    public final void o(@NotNull EditText editText) {
        editText.setSelection(editText.length());
    }

    public final void p(@NotNull EditText editText, @NotNull Function2<? super Integer, ? super Integer, Unit> function2) {
        editText.setAccessibilityDelegate(new b(editText, function2));
    }

    public final void q(@NotNull EditText editText) {
        editText.setText(editText.getText().toString());
    }

    public final void r(TextInputLayout textInputLayout, TextInputEditText textInputEditText) {
        if (textInputEditText != null) {
            textInputEditText.setFocusableInTouchMode(true);
            textInputEditText.setFocusable(true);
            textInputEditText.setAlpha(1.0f);
            textInputEditText.setInputType(1);
            textInputEditText.setOnClickListener((View.OnClickListener) null);
        }
        if (textInputLayout != null) {
            textInputLayout.setEndIconVisible(false);
            textInputLayout.setOnClickListener((View.OnClickListener) null);
            textInputLayout.setEndIconOnClickListener((View.OnClickListener) null);
        }
    }

    public final void s(MfSelectionView mfSelectionView) {
        if (mfSelectionView != null) {
            mfSelectionView.setFocusable(true);
            mfSelectionView.setEnabled(true);
            mfSelectionView.setAlpha(1.0f);
            mfSelectionView.setOnClickListener((View.OnClickListener) null);
        }
    }
}
