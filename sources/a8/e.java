package a8;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import y7.y;
import y7.z;

public class e extends DialogFragment {
    public static e b() {
        e eVar = new e();
        eVar.setArguments(new Bundle());
        return eVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(DialogInterface dialogInterface, int i10) {
    }

    public Dialog onCreateDialog(Bundle bundle) {
        return new AlertDialog.Builder(getActivity(), z.LpAlertDialogCustom).setTitle(y.lp_clear_history_dialog_title).setMessage(y.lp_end_conversation_first).setPositiveButton(y.lp_ok, new d()).create();
    }
}
