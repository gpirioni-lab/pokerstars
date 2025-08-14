package a8;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.m;
import androidx.fragment.app.s;
import y7.y;
import y7.z;

public class g extends m {
    /* access modifiers changed from: private */
    public static /* synthetic */ void A0(DialogInterface dialogInterface, int i10) {
    }

    public static g z0() {
        return new g();
    }

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext(), z.LpAlertDialogCustom);
        s activity = getActivity();
        int i10 = y.lp_new_unauth_user_dialog_title;
        return builder.setCustomTitle(d8.z.n(activity, i10)).setTitle(i10).setMessage(y.lp_new_unauth_user_dialog_message).setPositiveButton(y.lp_new_unauth_user_dialog_positive_button, new f()).create();
    }
}
