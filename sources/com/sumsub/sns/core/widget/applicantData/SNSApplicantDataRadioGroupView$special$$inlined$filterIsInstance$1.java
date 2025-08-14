package com.sumsub.sns.core.widget.applicantData;

import android.widget.RadioButton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SNSApplicantDataRadioGroupView$special$$inlined$filterIsInstance$1 extends t implements Function1<Object, Boolean> {
    public static final SNSApplicantDataRadioGroupView$special$$inlined$filterIsInstance$1 INSTANCE = new SNSApplicantDataRadioGroupView$special$$inlined$filterIsInstance$1();

    public SNSApplicantDataRadioGroupView$special$$inlined$filterIsInstance$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(obj instanceof RadioButton);
    }
}
