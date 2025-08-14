package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.c;
import androidx.fragment.app.m;
import androidx.fragment.app.s;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import com.google.android.exoplayer2.ExoPlayer;

public class q extends m {
    final Handler I = new Handler(Looper.getMainLooper());
    final Runnable K = new a();
    k L;
    private int O;
    private int P;
    @Nullable
    private ImageView Q;
    @Nullable
    TextView R;

    class a implements Runnable {
        a() {
        }

        public void run() {
            q.this.C0();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            q.this.L.w0(true);
        }
    }

    class c implements e0<Integer> {
        c() {
        }

        /* renamed from: a */
        public void onChanged(Integer num) {
            q qVar = q.this;
            qVar.I.removeCallbacks(qVar.K);
            q.this.E0(num.intValue());
            q.this.F0(num.intValue());
            q qVar2 = q.this;
            qVar2.I.postDelayed(qVar2.K, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    class d implements e0<CharSequence> {
        d() {
        }

        /* renamed from: a */
        public void onChanged(CharSequence charSequence) {
            q qVar = q.this;
            qVar.I.removeCallbacks(qVar.K);
            q.this.G0(charSequence);
            q qVar2 = q.this;
            qVar2.I.postDelayed(qVar2.K, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    @RequiresApi
    private static class e {
        static void a(@NonNull Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    @RequiresApi
    private static class f {
        static int a() {
            return v.f1618a;
        }
    }

    private int A0(int i10) {
        Context context = getContext();
        s activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @NonNull
    static q B0() {
        return new q();
    }

    private boolean D0(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    private void y0() {
        s activity = getActivity();
        if (activity != null) {
            k kVar = (k) new x0(activity).a(k.class);
            this.L = kVar;
            kVar.O().observe(this, new c());
            this.L.M().observe(this, new d());
        }
    }

    private Drawable z0(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 == 0 && i11 == 1) {
            i12 = x.fingerprint_dialog_fp_icon;
        } else if (i10 == 1 && i11 == 2) {
            i12 = x.fingerprint_dialog_error;
        } else if (i10 == 2 && i11 == 1) {
            i12 = x.fingerprint_dialog_fp_icon;
        } else if (i10 != 1 || i11 != 3) {
            return null;
        } else {
            i12 = x.fingerprint_dialog_fp_icon;
        }
        return androidx.core.content.a.getDrawable(context, i12);
    }

    /* access modifiers changed from: package-private */
    public void C0() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
            return;
        }
        this.L.u0(1);
        this.L.s0(context.getString(a0.fingerprint_dialog_touch_sensor));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000b, code lost:
        r0 = r3.L.N();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void E0(int r4) {
        /*
            r3 = this;
            android.widget.ImageView r0 = r3.Q
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r0 < r1) goto L_0x002b
            androidx.biometric.k r0 = r3.L
            int r0 = r0.N()
            android.graphics.drawable.Drawable r1 = r3.z0(r0, r4)
            if (r1 != 0) goto L_0x0018
            return
        L_0x0018:
            android.widget.ImageView r2 = r3.Q
            r2.setImageDrawable(r1)
            boolean r0 = r3.D0(r0, r4)
            if (r0 == 0) goto L_0x0026
            androidx.biometric.q.e.a(r1)
        L_0x0026:
            androidx.biometric.k r0 = r3.L
            r0.t0(r4)
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.biometric.q.E0(int):void");
    }

    /* access modifiers changed from: package-private */
    public void F0(int i10) {
        boolean z10;
        int i11;
        TextView textView = this.R;
        if (textView != null) {
            if (i10 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i11 = this.O;
            } else {
                i11 = this.P;
            }
            textView.setTextColor(i11);
        }
    }

    /* access modifiers changed from: package-private */
    public void G0(@Nullable CharSequence charSequence) {
        TextView textView = this.R;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void onCancel(@NonNull DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.L.q0(true);
    }

    public void onCreate(@Nullable Bundle bundle) {
        int i10;
        super.onCreate(bundle);
        y0();
        if (Build.VERSION.SDK_INT >= 26) {
            this.O = A0(f.a());
        } else {
            Context context = getContext();
            if (context != null) {
                i10 = androidx.core.content.a.getColor(context, w.biometric_error_color);
            } else {
                i10 = 0;
            }
            this.O = i10;
        }
        this.P = A0(16842808);
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        CharSequence charSequence;
        c.a aVar = new c.a(requireContext());
        aVar.setTitle(this.L.T());
        View inflate = LayoutInflater.from(aVar.getContext()).inflate(z.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(y.fingerprint_subtitle);
        if (textView != null) {
            CharSequence S = this.L.S();
            if (TextUtils.isEmpty(S)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(S);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(y.fingerprint_description);
        if (textView2 != null) {
            CharSequence L2 = this.L.L();
            if (TextUtils.isEmpty(L2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(L2);
            }
        }
        this.Q = (ImageView) inflate.findViewById(y.fingerprint_icon);
        this.R = (TextView) inflate.findViewById(y.fingerprint_error);
        if (c.c(this.L.B())) {
            charSequence = getString(a0.confirm_device_credential_password);
        } else {
            charSequence = this.L.R();
        }
        aVar.setNegativeButton(charSequence, (DialogInterface.OnClickListener) new b());
        aVar.setView(inflate);
        androidx.appcompat.app.c create = aVar.create();
        create.setCanceledOnTouchOutside(false);
        return create;
    }

    public void onPause() {
        super.onPause();
        this.I.removeCallbacksAndMessages((Object) null);
    }

    public void onResume() {
        super.onResume();
        this.L.t0(0);
        this.L.u0(1);
        this.L.s0(getString(a0.fingerprint_dialog_touch_sensor));
    }
}
