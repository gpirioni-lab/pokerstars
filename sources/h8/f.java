package h8;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.widget.ImageView;
import android.widget.TextView;
import g7.b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import r7.a;
import sa.n0;
import u7.c;
import y7.q;
import y7.s;
import y7.y;
import y7.z;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a8\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t\u001a \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u001a\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¨\u0006\u0010"}, d2 = {"", "brandId", "", "requestCode", "permission", "Lg7/b;", "permissionType", "", "shouldDisplayPermissionDialog", "Landroid/app/Activity;", "activity", "", "b", "value", "c", "d", "messaging_ui_release"}, k = 2, mv = {1, 6, 0})
public final class f {
    public static final void b(@NotNull String str, int i10, @NotNull String str2, b bVar, boolean z10, @NotNull Activity activity) {
        c cVar = c.f17176a;
        cVar.a("PermissionUtils", "handleNotGrantedPermission= " + str + " requestCode= " + i10 + " permission =" + str2 + " permissionType= " + bVar + " shouldDisplayPermissionDialog= " + z10);
        if (bVar == null) {
            cVar.p("PermissionUtils", "handleNotGrantedPermission: permissionType was not set");
            return;
        }
        try {
            boolean z11 = false;
            if (androidx.core.app.b.j(activity, str2)) {
                cVar.a("PermissionUtils", "User pressed deny button without checking 'Don't ask again' box");
                n0.b().a().f28021l.w(bVar, false);
                if (z10) {
                    c(i10, false, str);
                    return;
                }
                return;
            }
            cVar.a("PermissionUtils", "User pressed 'deny' with flag 'do not show this again' or just pressed to access the gallery anytime afterwards");
            n0.b().a().f28021l.w(bVar, true);
            if (Build.VERSION.SDK_INT >= 23) {
                z11 = activity.shouldShowRequestPermissionRationale(str2);
            }
            cVar.a("PermissionUtils", " showRationale= " + z11 + " shouldDisplayPermissionDialog= " + z10);
            if (!z11 && z10) {
                cVar.a("PermissionUtils", "Propose user to go to settings and allow permission if user denied it twice or CHECKED don't ask again. Not really best practice.");
                d(i10, activity);
            } else if (!z10) {
                c(i10, true, str);
            }
        } catch (Exception e10) {
            c.f17176a.e("PermissionUtils", a.ERR_000000E9, "onRequestPermissionsResult: Failed to validate permission states ", e10);
        }
    }

    private static final void c(int i10, boolean z10, String str) {
        c cVar = c.f17176a;
        cVar.a("PermissionUtils", "setPermissionDialogDisplayStatus() requestCode " + i10 + " value= " + z10 + " brandId= " + str);
        if (i10 == 2) {
            w7.b.e().k("pref_camera_permission_dialog_status", str, z10);
        } else if (i10 == 3) {
            w7.b.e().k("pref_record_permission_dialog_status", str, z10);
        }
    }

    private static final void d(int i10, Activity activity) {
        String str;
        int i11;
        String str2;
        String string = activity.getString(y.lp_enable_permission_dialog_title);
        String string2 = activity.getString(y.lp_permission_dialog_go_to_settings_message);
        if (i10 == 2) {
            String string3 = activity.getString(y.lp_camera_permission_dialog_title);
            s0 s0Var = s0.f39155a;
            str2 = String.format(string, Arrays.copyOf(new Object[]{string3}, 1));
            str = activity.getString(y.lp_enable_camera_permission_dialog_message) + ' ' + String.format(string2, Arrays.copyOf(new Object[]{string3}, 1));
            i11 = s.lpmessaging_ui_ic_camera;
        } else if (i10 == 3) {
            String string4 = activity.getString(y.lp_microphone_permission_dialog_title);
            s0 s0Var2 = s0.f39155a;
            str2 = String.format(string, Arrays.copyOf(new Object[]{string4}, 1));
            str = activity.getString(y.lp_enable_microphone_permission_dialog_message) + ' ' + String.format(string2, Arrays.copyOf(new Object[]{string4}, 1));
            i11 = s.lpinfra_ui_ic_mic;
        } else {
            return;
        }
        try {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(i11);
            imageView.setColorFilter(androidx.core.content.a.getColor(activity, q.lp_blue), PorterDuff.Mode.SRC_IN);
            TextView textView = new TextView(activity);
            textView.setText(str);
            textView.setTextColor(androidx.core.content.a.getColor(activity, q.lp_alert_dialog_title_description_color));
            textView.setPadding(50, 50, 50, 0);
            textView.setGravity(17);
            new AlertDialog.Builder(activity, z.LpAlertDialogCustom).setIcon(imageView.getDrawable()).setTitle(str2).setView(textView).setCancelable(false).setPositiveButton(activity.getString(y.lp_permission_dialog_settings_button), new e(activity)).setNegativeButton(activity.getString(y.lp_permission_dialog_cancel_button), (DialogInterface.OnClickListener) null).show();
        } catch (Exception e10) {
            c.f17176a.e("PermissionUtils", a.ERR_000000F0, "Failed to display permission dialog.", e10);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(Activity activity, DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", activity.getPackageName(), (String) null));
        activity.startActivity(intent);
    }
}
