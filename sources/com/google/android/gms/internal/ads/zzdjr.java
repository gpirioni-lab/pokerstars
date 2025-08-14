package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;

public final /* synthetic */ class zzdjr implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ View zza;
    public final /* synthetic */ zzcfi zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ WindowManager.LayoutParams zzd;
    public final /* synthetic */ int zze;
    public final /* synthetic */ WindowManager zzf;

    public /* synthetic */ zzdjr(View view, zzcfi zzcfi, String str, WindowManager.LayoutParams layoutParams, int i10, WindowManager windowManager) {
        this.zza = view;
        this.zzb = zzcfi;
        this.zzc = str;
        this.zzd = layoutParams;
        this.zze = i10;
        this.zzf = windowManager;
    }

    public final void onScrollChanged() {
        View view = this.zza;
        zzcfi zzcfi = this.zzb;
        String str = this.zzc;
        WindowManager.LayoutParams layoutParams = this.zzd;
        int i10 = this.zze;
        WindowManager windowManager = this.zzf;
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect) && zzcfi.zzF().getWindowToken() != null) {
            if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str) || "2".equals(str)) {
                layoutParams.y = rect.bottom - i10;
            } else {
                layoutParams.y = rect.top - i10;
            }
            windowManager.updateViewLayout(zzcfi.zzF(), layoutParams);
        }
    }
}
