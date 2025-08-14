package sh;

import android.view.View;
import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import java.util.List;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f39731a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f39732b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PhoneNumberKit f39733c;

    public /* synthetic */ a(List list, boolean z10, PhoneNumberKit phoneNumberKit) {
        this.f39731a = list;
        this.f39732b = z10;
        this.f39733c = phoneNumberKit;
    }

    public final void onClick(View view) {
        PhoneNumberKit.m55attachToInput$lambda7(this.f39731a, this.f39732b, this.f39733c, view);
    }
}
