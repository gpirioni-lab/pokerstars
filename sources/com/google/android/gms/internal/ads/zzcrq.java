package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.zzt;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import org.json.JSONObject;

public final class zzcrq extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    private final Context zza;
    private View zzb;

    private zzcrq(Context context) {
        super(context);
        this.zza = context;
    }

    public static zzcrq zza(Context context, View view, zzfbe zzfbe) {
        Resources resources;
        DisplayMetrics displayMetrics;
        zzcrq zzcrq = new zzcrq(context);
        if (!(zzfbe.zzv.isEmpty() || (resources = zzcrq.zza.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null)) {
            zzfbf zzfbf = (zzfbf) zzfbe.zzv.get(0);
            float f10 = displayMetrics.density;
            zzcrq.setLayoutParams(new FrameLayout.LayoutParams((int) (((float) zzfbf.zza) * f10), (int) (((float) zzfbf.zzb) * f10)));
        }
        zzcrq.zzb = view;
        zzcrq.addView(view);
        zzt.zzx();
        zzcba.zzb(zzcrq, zzcrq);
        zzt.zzx();
        zzcba.zza(zzcrq, zzcrq);
        JSONObject jSONObject = zzfbe.zzai;
        RelativeLayout relativeLayout = new RelativeLayout(zzcrq.zza);
        JSONObject optJSONObject = jSONObject.optJSONObject("header");
        if (optJSONObject != null) {
            zzcrq.zzc(optJSONObject, relativeLayout, 10);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("footer");
        if (optJSONObject2 != null) {
            zzcrq.zzc(optJSONObject2, relativeLayout, 12);
        }
        zzcrq.addView(relativeLayout);
        return zzcrq;
    }

    private final int zzb(double d10) {
        zzay.zzb();
        return zzbzt.zzx(this.zza, (int) d10);
    }

    private final void zzc(JSONObject jSONObject, RelativeLayout relativeLayout, int i10) {
        TextView textView = new TextView(this.zza);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        int zzb2 = zzb(jSONObject.optDouble(StyleConstants.PropertyNames.PADDING, 0.0d));
        textView.setPadding(0, zzb2, 0, zzb2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, zzb(jSONObject.optDouble("height", 15.0d)));
        layoutParams.addRule(i10);
        relativeLayout.addView(textView, layoutParams);
    }

    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY((float) (-iArr[1]));
    }

    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY((float) (-iArr[1]));
    }
}
