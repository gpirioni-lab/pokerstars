package md;

import android.content.DialogInterface;
import com.pokerstars.casinog.activities.ActivityExternalHolder;

public final /* synthetic */ class a implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActivityExternalHolder f27091a;

    public /* synthetic */ a(ActivityExternalHolder activityExternalHolder) {
        this.f27091a = activityExternalHolder;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        ActivityExternalHolder.C(this.f27091a, dialogInterface);
    }
}
