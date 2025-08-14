package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.zza;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzbx;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

public final class zzdjc {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final zzg zzb;
    private final zzfca zzc;
    private final zzdih zzd;
    private final zzdic zze;
    @Nullable
    private final zzdjo zzf;
    @Nullable
    private final zzdjw zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbek zzj;
    private final zzdhz zzk;

    public zzdjc(zzg zzg2, zzfca zzfca, zzdih zzdih, zzdic zzdic, @Nullable zzdjo zzdjo, @Nullable zzdjw zzdjw, Executor executor, Executor executor2, zzdhz zzdhz) {
        this.zzb = zzg2;
        this.zzc = zzfca;
        this.zzj = zzfca.zzi;
        this.zzd = zzdih;
        this.zze = zzdic;
        this.zzf = zzdjo;
        this.zzg = zzdjw;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdhz;
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i10) {
        if (i10 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i10 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i10 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(@NonNull ViewGroup viewGroup, boolean z10) {
        View view;
        FrameLayout.LayoutParams layoutParams;
        if (z10) {
            view = this.zze.zzf();
        } else {
            view = this.zze.zzg();
        }
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdF)).booleanValue()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        }
        viewGroup.addView(view, layoutParams);
        return true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zza(ViewGroup viewGroup) {
        boolean z10;
        zzdic zzdic = this.zze;
        if (zzdic.zzf() != null) {
            if (viewGroup != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (zzdic.zzc() == 2 || zzdic.zzc() == 1) {
                this.zzb.zzJ(this.zzc.zzf, String.valueOf(zzdic.zzc()), z10);
            } else if (zzdic.zzc() == 6) {
                this.zzb.zzJ(this.zzc.zzf, "2", z10);
                this.zzb.zzJ(this.zzc.zzf, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, z10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzdjy zzdjy) {
        ViewGroup viewGroup;
        View view;
        ViewGroup viewGroup2;
        zzbet zza2;
        Drawable drawable;
        Context context = null;
        if (this.zzd.zzf() || this.zzd.zze()) {
            String[] strArr = {NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, "3011"};
            int i10 = 0;
            while (true) {
                if (i10 >= 2) {
                    break;
                }
                View zzg2 = zzdjy.zzg(strArr[i10]);
                if (zzg2 != null && (zzg2 instanceof ViewGroup)) {
                    viewGroup = (ViewGroup) zzg2;
                    break;
                }
                i10++;
            }
        }
        viewGroup = null;
        Context context2 = zzdjy.zzf().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdic zzdic = this.zze;
        if (zzdic.zze() != null) {
            view = zzdic.zze();
            zzbek zzbek = this.zzj;
            if (zzbek != null && viewGroup == null) {
                zzh(layoutParams, zzbek.zze);
                view.setLayoutParams(layoutParams);
            }
        } else if (!(zzdic.zzl() instanceof zzbef)) {
            view = null;
        } else {
            zzbef zzbef = (zzbef) zzdic.zzl();
            if (viewGroup == null) {
                zzh(layoutParams, zzbef.zzc());
            }
            zzbeg zzbeg = new zzbeg(context2, zzbef, layoutParams);
            zzbeg.setContentDescription((CharSequence) zzba.zzc().zzb(zzbbr.zzdD));
            view = zzbeg;
        }
        if (view != null) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view);
            } else {
                zza zza3 = new zza(zzdjy.zzf().getContext());
                zza3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zza3.addView(view);
                FrameLayout zzh2 = zzdjy.zzh();
                if (zzh2 != null) {
                    zzh2.addView(zza3);
                }
            }
            zzdjy.zzq(zzdjy.zzk(), view, true);
        }
        zzfud zzfud = zzdiy.zza;
        int size = zzfud.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                viewGroup2 = null;
                break;
            }
            View zzg3 = zzdjy.zzg((String) zzfud.get(i11));
            i11++;
            if (zzg3 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) zzg3;
                break;
            }
        }
        this.zzi.execute(new zzdiz(this, viewGroup2));
        if (viewGroup2 != null) {
            if (zzi(viewGroup2, true)) {
                zzdic zzdic2 = this.zze;
                if (zzdic2.zzs() != null) {
                    zzdic2.zzs().zzao(new zzdjb(zzdjy, viewGroup2));
                    return;
                }
                return;
            }
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjn)).booleanValue() || !zzi(viewGroup2, false)) {
                viewGroup2.removeAllViews();
                View zzf2 = zzdjy.zzf();
                if (zzf2 != null) {
                    context = zzf2.getContext();
                }
                if (context != null && (zza2 = this.zzk.zza()) != null) {
                    try {
                        IObjectWrapper zzi2 = zza2.zzi();
                        if (zzi2 != null && (drawable = (Drawable) ObjectWrapper.unwrap(zzi2)) != null) {
                            ImageView imageView = new ImageView(context);
                            imageView.setImageDrawable(drawable);
                            IObjectWrapper zzj2 = zzdjy.zzj();
                            if (zzj2 != null) {
                                if (((Boolean) zzba.zzc().zzb(zzbbr.zzga)).booleanValue()) {
                                    imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.unwrap(zzj2));
                                    imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                    viewGroup2.addView(imageView);
                                }
                            }
                            imageView.setScaleType(zza);
                            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            viewGroup2.addView(imageView);
                        }
                    } catch (RemoteException unused) {
                        zzcaa.zzj("Could not get main image drawable");
                    }
                }
            } else {
                zzdic zzdic3 = this.zze;
                if (zzdic3.zzq() != null) {
                    zzdic3.zzq().zzao(new zzdjb(zzdjy, viewGroup2));
                }
            }
        }
    }

    public final void zzc(@Nullable zzdjy zzdjy) {
        if (zzdjy != null && this.zzf != null && zzdjy.zzh() != null && this.zzd.zzg()) {
            try {
                zzdjy.zzh().addView(this.zzf.zza());
            } catch (zzcft e10) {
                zze.zzb("web view can not be obtained", e10);
            }
        }
    }

    public final void zzd(@Nullable zzdjy zzdjy) {
        if (zzdjy != null) {
            Context context = zzdjy.zzf().getContext();
            if (zzbx.zzh(context, this.zzd.zza)) {
                if (!(context instanceof Activity)) {
                    zzcaa.zze("Activity context is needed for policy validator.");
                } else if (this.zzg != null && zzdjy.zzh() != null) {
                    try {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        windowManager.addView(this.zzg.zza(zzdjy.zzh(), windowManager), zzbx.zzb());
                    } catch (zzcft e10) {
                        zze.zzb("web view can not be obtained", e10);
                    }
                }
            }
        }
    }

    public final void zze(zzdjy zzdjy) {
        this.zzh.execute(new zzdja(this, zzdjy));
    }

    public final boolean zzf(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    public final boolean zzg(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }
}
