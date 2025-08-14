package md;

import android.content.DialogInterface;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;

public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageBoxFragment.AlertScreenButton f27093a;

    public /* synthetic */ c(MessageBoxFragment.AlertScreenButton alertScreenButton) {
        this.f27093a = alertScreenButton;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        ActivityExternalHolder.b.a.c(this.f27093a, dialogInterface, i10);
    }
}
