package a8;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import y7.y;
import y7.z;

public class c extends DialogFragment {
    public static c c(String str) {
        c cVar = new c();
        Bundle bundle = new Bundle();
        bundle.putString("target_id", str);
        cVar.setArguments(bundle);
        return cVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(DialogInterface dialogInterface, int i10) {
    }

    public Dialog onCreateDialog(Bundle bundle) {
        return new AlertDialog.Builder(getActivity(), z.LpAlertDialogCustom).setTitle(y.lp_clear_history_dialog_title).setMessage(y.lp_clear_history_dialog_message).setPositiveButton(y.lp_clear_history_dialog_positive_button, new a(getArguments().getString("target_id"))).setNegativeButton(y.lp_cancel, new b()).create();
    }
}
