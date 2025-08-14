package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.overlay.zzx;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.sumsub.sentry.a;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p9.c;

public final class zzbjc implements zzbir {
    @Nullable
    private final zzb zza;
    @Nullable
    private final zzdrh zzb;
    @Nullable
    private final zzfgo zzc;
    private final zzcaf zzd;
    @Nullable
    private final zzbqz zze;
    @Nullable
    private final zzech zzf;
    @Nullable
    private final zzcob zzg;
    private zzx zzh = null;
    private final zzfyo zzi = zzcan.zzf;

    public zzbjc(zzb zzb2, zzbqz zzbqz, zzech zzech, zzdrh zzdrh, zzfgo zzfgo, zzcob zzcob) {
        this.zza = zzb2;
        this.zze = zzbqz;
        this.zzf = zzech;
        this.zzb = zzdrh;
        this.zzc = zzfgo;
        this.zzd = new zzcaf((String) null);
        this.zzg = zzcob;
    }

    public static int zzb(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if (TtmlNode.TAG_P.equalsIgnoreCase(str)) {
            return 7;
        }
        if (CmcdHeadersFactory.STREAM_TYPE_LIVE.equalsIgnoreCase(str)) {
            return 6;
        }
        if (c.f27618a.equalsIgnoreCase(str)) {
            return 14;
        }
        return -1;
    }

    @VisibleForTesting
    static Uri zzc(Context context, zzaqx zzaqx, Uri uri, View view, @Nullable Activity activity) {
        if (zzaqx == null) {
            return uri;
        }
        try {
            if (zzaqx.zze(uri)) {
                return zzaqx.zza(uri, context, view, activity);
            }
            return uri;
        } catch (zzaqy unused) {
            return uri;
        } catch (Exception e10) {
            zzt.zzo().zzu(e10, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            return uri;
        }
    }

    @VisibleForTesting
    static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e10) {
            zzcaa.zzh("Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString())), e10);
        }
        return uri;
    }

    public static boolean zzf(Map map) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("custom_close"));
    }

    /* access modifiers changed from: private */
    public final void zzh(String str, zza zza2, Map map, String str2) {
        String str3;
        boolean z10;
        boolean z11;
        boolean z12;
        HashMap hashMap;
        String str4;
        String str5 = str;
        zza zza3 = zza2;
        Map map2 = map;
        String str6 = str2;
        zzcfi zzcfi = (zzcfi) zza3;
        zzfbe zzD = zzcfi.zzD();
        zzfbi zzP = zzcfi.zzP();
        boolean z13 = false;
        if (zzD == null || zzP == null) {
            str3 = "";
            z10 = false;
        } else {
            z10 = zzD.zzaj;
            str3 = zzP.zzb;
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjJ)).booleanValue() || !map2.containsKey("sc") || !((String) map2.get("sc")).equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ("expand".equalsIgnoreCase(str6)) {
            if (zzcfi.zzaA()) {
                zzcaa.zzj("Cannot expand WebView that is already expanded.");
                return;
            }
            zzk(false);
            ((zzcgn) zza3).zzaF(zzf(map), zzb(map), z11);
        } else if ("webapp".equalsIgnoreCase(str6)) {
            zzk(false);
            if (str5 != null) {
                ((zzcgn) zza3).zzaG(zzf(map), zzb(map), str5, z11);
            } else {
                ((zzcgn) zza3).zzaH(zzf(map), zzb(map), (String) map2.get("html"), (String) map2.get("baseurl"), z11);
            }
        } else if ("chrome_custom_tab".equalsIgnoreCase(str6)) {
            Context context = zzcfi.getContext();
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzer)).booleanValue()) {
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzex)).booleanValue()) {
                    zze.zza("User opt out chrome custom tab.");
                } else {
                    if (!((Boolean) zzba.zzc().zzb(zzbbr.zzev)).booleanValue()) {
                        z13 = true;
                    } else {
                        String str7 = (String) zzba.zzc().zzb(zzbbr.zzew);
                        if (!str7.isEmpty() && context != null) {
                            String packageName = context.getPackageName();
                            Iterator it = zzfrv.zzc(zzfqt.zzc(';')).zzd(str7).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((String) it.next()).equals(packageName)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            boolean zzg2 = zzbcs.zzg(zzcfi.getContext());
            if (z13) {
                if (!zzg2) {
                    zzm(4);
                } else {
                    zzk(true);
                    if (TextUtils.isEmpty(str)) {
                        zzcaa.zzj("Cannot open browser with null or empty url");
                        zzm(7);
                        return;
                    }
                    Uri zzd2 = zzd(zzc(zzcfi.getContext(), zzcfi.zzI(), Uri.parse(str), zzcfi.zzF(), zzcfi.zzi()));
                    if (!z10 || this.zzf == null || !zzl(zza3, zzcfi.getContext(), zzd2.toString(), str3)) {
                        this.zzh = new zzbiz(this);
                        ((zzcgn) zza3).zzaD(new zzc((String) null, zzd2.toString(), (String) null, (String) null, (String) null, (String) null, (String) null, (Intent) null, ObjectWrapper.wrap(this.zzh).asBinder(), true), z11);
                        return;
                    }
                    return;
                }
            }
            map2.put("use_first_package", mpsrvConstants.PYRC2LTrue);
            map2.put("use_running_process", mpsrvConstants.PYRC2LTrue);
            zzj(zza2, map, z10, str3, z11);
        } else if (a.f32726h.equalsIgnoreCase(str6) && mpsrvConstants.PYRC2LTrue.equalsIgnoreCase((String) map2.get("system_browser"))) {
            zzj(zza2, map, z10, str3, z11);
        } else if ("open_app".equalsIgnoreCase(str6)) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzhS)).booleanValue()) {
                zzk(true);
                String str8 = (String) map2.get(TtmlNode.TAG_P);
                if (str8 == null) {
                    zzcaa.zzj("Package name missing from open app action.");
                } else if (!z10 || this.zzf == null || !zzl(zza3, zzcfi.getContext(), str8, str3)) {
                    PackageManager packageManager = zzcfi.getContext().getPackageManager();
                    if (packageManager == null) {
                        zzcaa.zzj("Cannot get package manager from open app action.");
                        return;
                    }
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str8);
                    if (launchIntentForPackage != null) {
                        ((zzcgn) zza3).zzaD(new zzc(launchIntentForPackage, this.zzh), z11);
                    }
                }
            }
        } else {
            zzk(true);
            String str9 = (String) map2.get("intent_url");
            Intent intent = null;
            if (!TextUtils.isEmpty(str9)) {
                try {
                    intent = Intent.parseUri(str9, 0);
                } catch (URISyntaxException e10) {
                    zzcaa.zzh("Error parsing the url: ".concat(String.valueOf(str9)), e10);
                }
            }
            Intent intent2 = intent;
            if (!(intent2 == null || intent2.getData() == null)) {
                Uri data = intent2.getData();
                if (!Uri.EMPTY.equals(data)) {
                    Uri zzd3 = zzd(zzc(zzcfi.getContext(), zzcfi.zzI(), data, zzcfi.zzF(), zzcfi.zzi()));
                    if (!TextUtils.isEmpty(intent2.getType())) {
                        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhT)).booleanValue()) {
                            intent2.setDataAndType(zzd3, intent2.getType());
                        }
                    }
                    intent2.setData(zzd3);
                }
            }
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzih)).booleanValue() || !"intent_async".equalsIgnoreCase(str6) || !map2.containsKey("event_id")) {
                z12 = false;
            } else {
                z12 = true;
            }
            HashMap hashMap2 = new HashMap();
            if (z12) {
                hashMap = hashMap2;
                zzbja zzbja = r1;
                zzbja zzbja2 = new zzbja(this, z11, zza2, hashMap2, map);
                this.zzh = zzbja;
                z11 = false;
            } else {
                hashMap = hashMap2;
            }
            if (intent2 == null) {
                HashMap hashMap3 = hashMap;
                if (!TextUtils.isEmpty(str)) {
                    str4 = zzd(zzc(zzcfi.getContext(), zzcfi.zzI(), Uri.parse(str), zzcfi.zzF(), zzcfi.zzi())).toString();
                } else {
                    str4 = str;
                }
                if (!z10 || this.zzf == null || !zzl(zza3, zzcfi.getContext(), str4, str3)) {
                    ((zzcgn) zza3).zzaD(new zzc((String) map2.get(CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT), str4, (String) map2.get("m"), (String) map2.get(TtmlNode.TAG_P), (String) map2.get(c.f27618a), (String) map2.get("f"), (String) map2.get("e"), this.zzh), z11);
                } else if (z12) {
                    hashMap3.put((String) map2.get("event_id"), Boolean.TRUE);
                    ((zzbll) zza3).zzd("openIntentAsync", hashMap3);
                }
            } else if (!z10 || this.zzf == null || !zzl(zza3, zzcfi.getContext(), intent2.getData().toString(), str3)) {
                ((zzcgn) zza3).zzaD(new zzc(intent2, this.zzh), z11);
            } else if (z12) {
                HashMap hashMap4 = hashMap;
                hashMap4.put((String) map2.get("event_id"), Boolean.TRUE);
                ((zzbll) zza3).zzd("openIntentAsync", hashMap4);
            }
        }
    }

    private final void zzi(Context context, String str, String str2) {
        this.zzf.zzc(str);
        zzdrh zzdrh = this.zzb;
        if (zzdrh != null) {
            zzecs.zzc(context, zzdrh, this.zzc, this.zzf, str, "dialog_not_shown", zzfug.zze("dialog_not_shown_reason", str2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: android.net.Uri} */
    /* JADX WARNING: type inference failed for: r11v0 */
    /* JADX WARNING: type inference failed for: r11v1, types: [android.content.Intent] */
    /* JADX WARNING: type inference failed for: r11v4 */
    /* JADX WARNING: type inference failed for: r11v14 */
    /* JADX WARNING: type inference failed for: r11v15 */
    /* JADX WARNING: type inference failed for: r11v16 */
    /* JADX WARNING: type inference failed for: r11v17 */
    /* JADX WARNING: type inference failed for: r11v18 */
    /* JADX WARNING: type inference failed for: r11v19 */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00df, code lost:
        if (r3 == null) goto L_0x00e1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzj(com.google.android.gms.ads.internal.client.zza r18, java.util.Map r19, boolean r20, java.lang.String r21, boolean r22) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            r3 = 1
            r1.zzk(r3)
            r4 = r0
            com.google.android.gms.internal.ads.zzcfi r4 = (com.google.android.gms.internal.ads.zzcfi) r4
            android.content.Context r5 = r4.getContext()
            com.google.android.gms.internal.ads.zzaqx r6 = r4.zzI()
            android.view.View r7 = r4.zzF()
            java.lang.String r8 = "activity"
            java.lang.Object r8 = r5.getSystemService(r8)
            android.app.ActivityManager r8 = (android.app.ActivityManager) r8
            java.lang.String r9 = "u"
            java.lang.Object r9 = r2.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            boolean r10 = android.text.TextUtils.isEmpty(r9)
            r11 = 0
            if (r10 == 0) goto L_0x0032
            goto L_0x0134
        L_0x0032:
            android.net.Uri r9 = android.net.Uri.parse(r9)
            android.net.Uri r9 = zzc(r5, r6, r9, r7, r11)
            android.net.Uri r9 = zzd(r9)
            java.lang.String r10 = "use_first_package"
            java.lang.Object r10 = r2.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            boolean r10 = java.lang.Boolean.parseBoolean(r10)
            java.lang.String r12 = "use_running_process"
            java.lang.Object r12 = r2.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            boolean r12 = java.lang.Boolean.parseBoolean(r12)
            java.lang.String r13 = "use_custom_tabs"
            java.lang.Object r2 = r2.get(r13)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            if (r2 != 0) goto L_0x0078
            com.google.android.gms.internal.ads.zzbbj r2 = com.google.android.gms.internal.ads.zzbbr.zzep
            com.google.android.gms.internal.ads.zzbbp r14 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r14.zzb(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0077
            goto L_0x0078
        L_0x0077:
            r3 = 0
        L_0x0078:
            java.lang.String r2 = r9.getScheme()
            java.lang.String r14 = "http"
            boolean r2 = r14.equalsIgnoreCase(r2)
            java.lang.String r15 = "https"
            if (r2 == 0) goto L_0x0093
            android.net.Uri$Builder r2 = r9.buildUpon()
            android.net.Uri$Builder r2 = r2.scheme(r15)
            android.net.Uri r11 = r2.build()
            goto L_0x00a9
        L_0x0093:
            java.lang.String r2 = r9.getScheme()
            boolean r2 = r15.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x00a9
            android.net.Uri$Builder r2 = r9.buildUpon()
            android.net.Uri$Builder r2 = r2.scheme(r14)
            android.net.Uri r11 = r2.build()
        L_0x00a9:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.content.Intent r9 = com.google.android.gms.internal.ads.zzbjb.zza(r9, r5, r6, r7)
            android.content.Intent r11 = com.google.android.gms.internal.ads.zzbjb.zza(r11, r5, r6, r7)
            if (r3 == 0) goto L_0x00c4
            com.google.android.gms.ads.internal.zzt.zzp()
            com.google.android.gms.ads.internal.util.zzs.zzm(r5, r9)
            com.google.android.gms.ads.internal.zzt.zzp()
            com.google.android.gms.ads.internal.util.zzs.zzm(r5, r11)
        L_0x00c4:
            android.content.pm.ResolveInfo r3 = com.google.android.gms.internal.ads.zzbjb.zzd(r9, r2, r5, r6, r7)
            if (r3 == 0) goto L_0x00cf
            android.content.Intent r11 = com.google.android.gms.internal.ads.zzbjb.zzb(r9, r3, r5, r6, r7)
            goto L_0x0134
        L_0x00cf:
            if (r11 == 0) goto L_0x00e1
            android.content.pm.ResolveInfo r3 = com.google.android.gms.internal.ads.zzbjb.zzc(r11, r5, r6, r7)
            if (r3 == 0) goto L_0x00e1
            android.content.Intent r11 = com.google.android.gms.internal.ads.zzbjb.zzb(r9, r3, r5, r6, r7)
            android.content.pm.ResolveInfo r3 = com.google.android.gms.internal.ads.zzbjb.zzc(r11, r5, r6, r7)
            if (r3 != 0) goto L_0x0134
        L_0x00e1:
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x00e8
            goto L_0x0133
        L_0x00e8:
            if (r12 == 0) goto L_0x0125
            if (r8 == 0) goto L_0x0125
            java.util.List r3 = r8.getRunningAppProcesses()
            if (r3 == 0) goto L_0x0125
            int r8 = r2.size()
            r11 = 0
        L_0x00f7:
            if (r11 >= r8) goto L_0x0125
            java.lang.Object r12 = r2.get(r11)
            android.content.pm.ResolveInfo r12 = (android.content.pm.ResolveInfo) r12
            java.util.Iterator r14 = r3.iterator()
        L_0x0103:
            boolean r15 = r14.hasNext()
            int r16 = r11 + 1
            if (r15 == 0) goto L_0x0122
            java.lang.Object r15 = r14.next()
            android.app.ActivityManager$RunningAppProcessInfo r15 = (android.app.ActivityManager.RunningAppProcessInfo) r15
            java.lang.String r15 = r15.processName
            android.content.pm.ActivityInfo r13 = r12.activityInfo
            java.lang.String r13 = r13.packageName
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto L_0x0103
            android.content.Intent r11 = com.google.android.gms.internal.ads.zzbjb.zzb(r9, r12, r5, r6, r7)
            goto L_0x0134
        L_0x0122:
            r11 = r16
            goto L_0x00f7
        L_0x0125:
            if (r10 == 0) goto L_0x0133
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
            android.content.Intent r11 = com.google.android.gms.internal.ads.zzbjb.zzb(r9, r2, r5, r6, r7)
            goto L_0x0134
        L_0x0133:
            r11 = r9
        L_0x0134:
            if (r20 == 0) goto L_0x0152
            com.google.android.gms.internal.ads.zzech r2 = r1.zzf
            if (r2 == 0) goto L_0x0152
            if (r11 == 0) goto L_0x0152
            android.content.Context r2 = r4.getContext()
            android.net.Uri r3 = r11.getData()
            java.lang.String r3 = r3.toString()
            r4 = r21
            boolean r2 = r1.zzl(r0, r2, r3, r4)
            if (r2 != 0) goto L_0x0151
            goto L_0x0152
        L_0x0151:
            return
        L_0x0152:
            com.google.android.gms.internal.ads.zzcgn r0 = (com.google.android.gms.internal.ads.zzcgn) r0     // Catch:{ ActivityNotFoundException -> 0x0161 }
            com.google.android.gms.ads.internal.overlay.zzc r2 = new com.google.android.gms.ads.internal.overlay.zzc     // Catch:{ ActivityNotFoundException -> 0x0161 }
            com.google.android.gms.ads.internal.overlay.zzx r3 = r1.zzh     // Catch:{ ActivityNotFoundException -> 0x0161 }
            r2.<init>(r11, r3)     // Catch:{ ActivityNotFoundException -> 0x0161 }
            r3 = r22
            r0.zzaD(r2, r3)     // Catch:{ ActivityNotFoundException -> 0x0161 }
            return
        L_0x0161:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.google.android.gms.internal.ads.zzcaa.zzj(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbjc.zzj(com.google.android.gms.ads.internal.client.zza, java.util.Map, boolean, java.lang.String, boolean):void");
    }

    private final void zzk(boolean z10) {
        zzbqz zzbqz = this.zze;
        if (zzbqz != null) {
            zzbqz.zza(z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008d, code lost:
        if (r2 != false) goto L_0x0096;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean zzl(com.google.android.gms.ads.internal.client.zza r9, android.content.Context r10, java.lang.String r11, java.lang.String r12) {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.zzdrh r1 = r8.zzb
            if (r1 == 0) goto L_0x0014
            com.google.android.gms.internal.ads.zzfgo r2 = r8.zzc
            com.google.android.gms.internal.ads.zzech r3 = r8.zzf
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r5 = "offline_open"
            r0 = r10
            r4 = r12
            com.google.android.gms.internal.ads.zzecs.zzc(r0, r1, r2, r3, r4, r5, r6)
        L_0x0014:
            com.google.android.gms.internal.ads.zzbzj r0 = com.google.android.gms.ads.internal.zzt.zzo()
            boolean r0 = r0.zzx(r10)
            r1 = 0
            if (r0 == 0) goto L_0x0027
            com.google.android.gms.internal.ads.zzech r9 = r8.zzf
            com.google.android.gms.internal.ads.zzcaf r10 = r8.zzd
            r9.zzh(r10, r12)
            return r1
        L_0x0027:
            com.google.android.gms.ads.internal.zzt.zzp()
            com.google.android.gms.ads.internal.util.zzbr r0 = com.google.android.gms.ads.internal.util.zzs.zzw(r10)
            com.google.android.gms.ads.internal.zzt.zzp()
            androidx.core.app.e1 r2 = androidx.core.app.e1.d(r10)
            boolean r2 = r2.a()
            com.google.android.gms.ads.internal.util.zzaa r3 = com.google.android.gms.ads.internal.zzt.zzq()
            java.lang.String r4 = "offline_notification_channel"
            boolean r3 = r3.zzi(r10, r4)
            r4 = r9
            com.google.android.gms.internal.ads.zzcfi r4 = (com.google.android.gms.internal.ads.zzcfi) r4
            com.google.android.gms.ads.internal.overlay.zzl r5 = r4.zzL()
            r6 = 1
            if (r5 == 0) goto L_0x0055
            android.app.Activity r5 = r4.zzi()
            if (r5 != 0) goto L_0x0055
            r5 = 1
            goto L_0x0056
        L_0x0055:
            r5 = 0
        L_0x0056:
            if (r2 != 0) goto L_0x0096
            com.google.android.gms.ads.internal.zzt.zzp()
            androidx.core.app.e1 r2 = androidx.core.app.e1.d(r10)
            boolean r2 = r2.a()
            if (r2 == 0) goto L_0x0066
            goto L_0x0090
        L_0x0066:
            int r2 = android.os.Build.VERSION.SDK_INT
            r7 = 33
            if (r2 >= r7) goto L_0x007d
            com.google.android.gms.internal.ads.zzbbj r2 = com.google.android.gms.internal.ads.zzbbr.zzid
            com.google.android.gms.internal.ads.zzbbp r7 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r7.zzb(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            goto L_0x008d
        L_0x007d:
            com.google.android.gms.internal.ads.zzbbj r2 = com.google.android.gms.internal.ads.zzbbr.zzic
            com.google.android.gms.internal.ads.zzbbp r7 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r7.zzb(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
        L_0x008d:
            if (r2 == 0) goto L_0x0090
            goto L_0x0096
        L_0x0090:
            java.lang.String r9 = "notifications_disabled"
            r8.zzi(r10, r12, r9)
            return r1
        L_0x0096:
            if (r3 == 0) goto L_0x009e
            java.lang.String r9 = "notification_channel_disabled"
            r8.zzi(r10, r12, r9)
            return r1
        L_0x009e:
            if (r0 != 0) goto L_0x00a6
            java.lang.String r9 = "work_manager_unavailable"
            r8.zzi(r10, r12, r9)
            return r1
        L_0x00a6:
            if (r5 == 0) goto L_0x00ae
            java.lang.String r9 = "ad_no_activity"
            r8.zzi(r10, r12, r9)
            return r1
        L_0x00ae:
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzia
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r2.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x00c6
            java.lang.String r9 = "notification_flow_disabled"
            r8.zzi(r10, r12, r9)
            return r1
        L_0x00c6:
            com.google.android.gms.ads.internal.overlay.zzl r0 = r4.zzL()
            if (r0 == 0) goto L_0x00f6
            com.google.android.gms.internal.ads.zzect r0 = com.google.android.gms.internal.ads.zzecu.zze()
            android.app.Activity r2 = r4.zzi()
            r0.zza(r2)
            r2 = 0
            r0.zzb(r2)
            r0.zzc(r12)
            r0.zzd(r11)
            com.google.android.gms.internal.ads.zzecu r11 = r0.zze()
            com.google.android.gms.ads.internal.overlay.zzl r0 = r4.zzL()     // Catch:{ Exception -> 0x00ed }
            r0.zzf(r11)     // Catch:{ Exception -> 0x00ed }
            goto L_0x00fe
        L_0x00ed:
            r9 = move-exception
            java.lang.String r9 = r9.getMessage()
            r8.zzi(r10, r12, r9)
            return r1
        L_0x00f6:
            r10 = r9
            com.google.android.gms.internal.ads.zzcgn r10 = (com.google.android.gms.internal.ads.zzcgn) r10
            r0 = 14
            r10.zzaE(r12, r11, r0)
        L_0x00fe:
            r9.onAdClicked()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbjc.zzl(com.google.android.gms.ads.internal.client.zza, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    public final void zzm(int i10) {
        if (this.zzb != null) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue()) {
                zzfgo zzfgo = this.zzc;
                String zza2 = zzbcr.zza(i10);
                zzfgn zzb2 = zzfgn.zzb("cct_action");
                zzb2.zza("cct_open_status", zza2);
                zzfgo.zzb(zzb2);
                return;
            }
            zzdrg zza3 = this.zzb.zza();
            zza3.zzb("action", "cct_action");
            zza3.zzb("cct_open_status", zzbcr.zza(i10));
            zza3.zzg();
        }
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        ListenableFuture listenableFuture;
        zzcob zzcob;
        zza zza2 = (zza) obj;
        String zzc2 = zzbyh.zzc((String) map.get("u"), ((zzcfi) zza2).getContext(), true);
        String str = (String) map.get(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);
        if (str == null) {
            zzcaa.zzj("Action missing from an open GMSG.");
            return;
        }
        zzb zzb2 = this.zza;
        if (zzb2 == null || zzb2.zzc()) {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjo)).booleanValue() || (zzcob = this.zzg) == null) {
                listenableFuture = zzfye.zzh(zzc2);
            } else {
                listenableFuture = zzcob.zzc(zzc2, zzay.zze());
            }
            zzfye.zzr(listenableFuture, new zzbiy(this, zza2, map, str), this.zzi);
            return;
        }
        this.zza.zzb(zzc2);
    }
}
