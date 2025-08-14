package d8;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.TextView;
import android.widget.Toast;
import sa.j0;
import y7.r;
import y7.y;

public class z {

    /* renamed from: a  reason: collision with root package name */
    private j0 f18368a;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18369a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                sa.a[] r0 = sa.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18369a = r0
                sa.a r1 = sa.a.NOT_ACTIVE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18369a     // Catch:{ NoSuchFieldError -> 0x001d }
                sa.a r1 = sa.a.NO_NETWORK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18369a     // Catch:{ NoSuchFieldError -> 0x0028 }
                sa.a r1 = sa.a.POST_SURVEY_IN_PROGRESS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: d8.z.a.<clinit>():void");
        }
    }

    public z(j0 j0Var) {
        this.f18368a = j0Var;
    }

    private boolean g(String str, Context context) {
        if (!this.f18368a.f28010a.p(str)) {
            s(context);
            return true;
        } else if (this.f18368a.f28013d.O0(str)) {
            return false;
        } else {
            p(context);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(String str, String str2, Context context, DialogInterface dialogInterface, int i10) {
        t(context, this.f18368a.p0(str, str2));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(String str, String str2, Context context, DialogInterface dialogInterface, int i10) {
        t(context, this.f18368a.q0(str, str2));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(String str, Context context, DialogInterface dialogInterface, int i10) {
        t(context, this.f18368a.t(str));
        dialogInterface.dismiss();
    }

    public static TextView n(Context context, int i10) {
        TextView textView = new TextView(new ContextThemeWrapper(context, y7.z.LpDialogWindowTitle), (AttributeSet) null, 0);
        int dimension = (int) context.getResources().getDimension(r.lp_alert_dialog_padding);
        textView.setPadding(dimension, dimension, dimension, 0);
        textView.setText(i10);
        return textView;
    }

    private void o(Context context) {
        Toast.makeText(context, y.lp_action_not_available_in_dialog_type_toast_message, 1).show();
    }

    private void p(Context context) {
        Toast.makeText(context, y.lp_no_action_not_available_toast_message, 1).show();
    }

    private void s(Context context) {
        Toast.makeText(context, y.G0, 1).show();
    }

    private void t(Context context, sa.a aVar) {
        if (aVar != null) {
            int i10 = a.f18369a[aVar.ordinal()];
            if (i10 == 1) {
                p(context);
            } else if (i10 == 2) {
                s(context);
            } else if (i10 == 3) {
                o(context);
            }
        }
    }

    public void q(Context context, String str, String str2) {
        if (!g(str2, context)) {
            new AlertDialog.Builder(context, y7.z.LpAlertDialogCustom).setCustomTitle(n(context, y.lp_dismiss_urgent_dialog_header)).setMessage(y.lp_dismiss_urgent_dialog_message).setPositiveButton(y.lp_ok, new v(this, str, str2, context)).setNegativeButton(y.lp_cancel, new w()).show();
        }
    }

    public void r(Context context, String str, String str2) {
        if (!g(str2, context)) {
            new AlertDialog.Builder(context, y7.z.LpAlertDialogCustom).setCustomTitle(n(context, y.lp_mark_as_urgent_dialog_header)).setMessage(y.lp_mark_as_urgent_dialog_message).setPositiveButton(y.lp_ok, new t(this, str, str2, context)).setNegativeButton(y.lp_cancel, new u()).show();
        }
    }

    public void u(Context context, String str) {
        if (!g(str, context)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context, y7.z.LpAlertDialogCustom);
            int i10 = y.lp_end_conversation;
            builder.setCustomTitle(n(context, i10)).setTitle(i10).setMessage(y.lp_mark_as_resolved_dialog_message).setPositiveButton(y.lp_end, new x(this, str, context)).setNegativeButton(y.lp_cancel, new y()).show();
        }
    }
}
