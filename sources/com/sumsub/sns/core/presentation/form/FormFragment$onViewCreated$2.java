package com.sumsub.sns.core.presentation.form;

import android.os.Bundle;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "state", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.presentation.form.FormFragment$onViewCreated$2", f = "FormFragment.kt", l = {}, m = "invokeSuspend")
final class FormFragment$onViewCreated$2 extends l implements Function2<HostViewModel.FormViewState, d<? super Unit>, Object> {
    final /* synthetic */ Bundle $savedInstanceState;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FormFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FormFragment$onViewCreated$2(FormFragment formFragment, Bundle bundle, d<? super FormFragment$onViewCreated$2> dVar) {
        super(2, dVar);
        this.this$0 = formFragment;
        this.$savedInstanceState = bundle;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        FormFragment$onViewCreated$2 formFragment$onViewCreated$2 = new FormFragment$onViewCreated$2(this.this$0, this.$savedInstanceState, dVar);
        formFragment$onViewCreated$2.L$0 = obj;
        return formFragment$onViewCreated$2;
    }

    public final Object invoke(@NotNull HostViewModel.FormViewState formViewState, d<? super Unit> dVar) {
        return ((FormFragment$onViewCreated$2) create(formViewState, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            this.this$0.handleFormStateUpdated((HostViewModel.FormViewState) this.L$0, this.$savedInstanceState);
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
