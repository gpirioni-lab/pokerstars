package ze;

import android.view.View;
import com.pokerstars.casinog.views.MfCountryPickerView;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfCountryPickerView f40892a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0 f40893b;

    public /* synthetic */ s(MfCountryPickerView mfCountryPickerView, Function0 function0) {
        this.f40892a = mfCountryPickerView;
        this.f40893b = function0;
    }

    public final void onClick(View view) {
        MfCountryPickerView.m(this.f40892a, this.f40893b, view);
    }
}
