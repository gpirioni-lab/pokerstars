package com.sumsub.sns.core.widget.autocompletePhone.bottomsheet;

import android.widget.EditText;
import androidx.fragment.app.s;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.a;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.BaseActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog$onViewCreated$2", f = "SNSPickerDialog.kt", l = {185}, m = "invokeSuspend")
final class SNSPickerDialog$onViewCreated$2 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ TextInputLayout $searchEditLayout;
    int label;
    final /* synthetic */ SNSPickerDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSPickerDialog$onViewCreated$2(SNSPickerDialog sNSPickerDialog, TextInputLayout textInputLayout, d<? super SNSPickerDialog$onViewCreated$2> dVar) {
        super(2, dVar);
        this.this$0 = sNSPickerDialog;
        this.$searchEditLayout = textInputLayout;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSPickerDialog$onViewCreated$2(this.this$0, this.$searchEditLayout, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSPickerDialog$onViewCreated$2) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        BaseActivity baseActivity;
        a serviceLocator;
        b m10;
        Object f10 = d.f();
        int i10 = this.label;
        EditText editText = null;
        if (i10 == 0) {
            u.b(obj);
            s requireActivity = this.this$0.requireActivity();
            if (requireActivity instanceof BaseActivity) {
                baseActivity = (BaseActivity) requireActivity;
            } else {
                baseActivity = null;
            }
            if (!(baseActivity == null || (serviceLocator = baseActivity.getServiceLocator()) == null || (m10 = serviceLocator.m()) == null)) {
                this.label = 1;
                obj = m10.a(this);
                if (obj == f10) {
                    return f10;
                }
            }
            return Unit.f39065a;
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.c cVar = (b.c) obj;
        if (cVar != null) {
            TextInputLayout textInputLayout = this.$searchEditLayout;
            if (textInputLayout != null) {
                editText = textInputLayout.getEditText();
            }
            if (editText != null) {
                editText.setHint(cVar.a("sns_general_search_placeholder"));
            }
        }
        return Unit.f39065a;
    }
}
