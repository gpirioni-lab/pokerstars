package com.google.android.gms.internal.gtm;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.zzr;
import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;

final class zzfg extends zzbu {
    /* access modifiers changed from: private */
    public static final byte[] zza = "\n".getBytes();
    private final String zzb = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", new Object[]{"GoogleAnalytics", zzbv.zza, Build.VERSION.RELEASE, zzfu.zzd(Locale.getDefault()), Build.MODEL, Build.ID});
    private final zzfq zzc;

    zzfg(zzbx zzbx) {
        super(zzbx);
        this.zzc = new zzfq(zzbx.zzr());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: java.net.HttpURLConnection} */
    /* JADX WARNING: type inference failed for: r4v1, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r4v2, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r4v5 */
    /* JADX WARNING: type inference failed for: r4v6 */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071 A[SYNTHETIC, Splitter:B:28:0x0071] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082 A[SYNTHETIC, Splitter:B:35:0x0082] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zzg(java.net.URL r4, byte[] r5, int r6) {
        /*
            r3 = this;
            java.lang.String r6 = "Error closing http post connection output stream"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            int r0 = r5.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "POST bytes, url"
            r3.zzG(r2, r1, r4)
            boolean r1 = com.google.android.gms.internal.gtm.zzbt.zzU()
            if (r1 == 0) goto L_0x0022
            java.lang.String r1 = new java.lang.String
            r1.<init>(r5)
            java.lang.String r2 = "Post payload\n"
            r3.zzO(r2, r1)
        L_0x0022:
            r1 = 0
            java.net.HttpURLConnection r4 = r3.zzb(r4)     // Catch:{ IOException -> 0x0068, all -> 0x0065 }
            r2 = 1
            r4.setDoOutput(r2)     // Catch:{ IOException -> 0x0063 }
            r4.setFixedLengthStreamingMode(r0)     // Catch:{ IOException -> 0x0063 }
            r4.connect()     // Catch:{ IOException -> 0x0063 }
            java.io.OutputStream r1 = r4.getOutputStream()     // Catch:{ IOException -> 0x0063 }
            r1.write(r5)     // Catch:{ IOException -> 0x0063 }
            r3.zzk(r4)     // Catch:{ IOException -> 0x0063 }
            int r5 = r4.getResponseCode()     // Catch:{ IOException -> 0x0063 }
            r0 = 200(0xc8, float:2.8E-43)
            if (r5 != r0) goto L_0x004c
            com.google.android.gms.internal.gtm.zzbs r5 = r3.zzs()     // Catch:{ IOException -> 0x0063 }
            r5.zzi()     // Catch:{ IOException -> 0x0063 }
            r5 = 200(0xc8, float:2.8E-43)
        L_0x004c:
            java.lang.String r0 = "POST status"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch:{ IOException -> 0x0063 }
            r3.zzF(r0, r2)     // Catch:{ IOException -> 0x0063 }
            r1.close()     // Catch:{ IOException -> 0x0059 }
            goto L_0x005d
        L_0x0059:
            r0 = move-exception
            r3.zzJ(r6, r0)
        L_0x005d:
            r4.disconnect()
            return r5
        L_0x0061:
            r5 = move-exception
            goto L_0x0080
        L_0x0063:
            r5 = move-exception
            goto L_0x006a
        L_0x0065:
            r5 = move-exception
            r4 = r1
            goto L_0x0080
        L_0x0068:
            r5 = move-exception
            r4 = r1
        L_0x006a:
            java.lang.String r0 = "Network POST connection error"
            r3.zzR(r0, r5)     // Catch:{ all -> 0x0061 }
            if (r1 == 0) goto L_0x0079
            r1.close()     // Catch:{ IOException -> 0x0075 }
            goto L_0x0079
        L_0x0075:
            r5 = move-exception
            r3.zzJ(r6, r5)
        L_0x0079:
            if (r4 == 0) goto L_0x007e
            r4.disconnect()
        L_0x007e:
            r4 = 0
            return r4
        L_0x0080:
            if (r1 == 0) goto L_0x008a
            r1.close()     // Catch:{ IOException -> 0x0086 }
            goto L_0x008a
        L_0x0086:
            r0 = move-exception
            r3.zzJ(r6, r0)
        L_0x008a:
            if (r4 == 0) goto L_0x008f
            r4.disconnect()
        L_0x008f:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzfg.zzg(java.net.URL, byte[], int):int");
    }

    private final URL zzh() {
        zzw();
        String zzi = zzcv.zzi();
        zzw();
        try {
            return new URL(zzi.concat((String) zzew.zzt.zzb()));
        } catch (MalformedURLException e10) {
            zzJ("Error trying to parse the hardcoded host url", e10);
            return null;
        }
    }

    private final URL zzi(zzez zzez) {
        String str;
        if (zzez.zzh()) {
            zzw();
            String zzi = zzcv.zzi();
            zzw();
            str = zzi.concat(zzcv.zzj());
        } else {
            zzw();
            String zzk = zzcv.zzk();
            zzw();
            str = zzk.concat(zzcv.zzj());
        }
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            zzJ("Error trying to parse the hardcoded host url", e10);
            return null;
        }
    }

    private final URL zzj(zzez zzez, String str) {
        String str2;
        if (zzez.zzh()) {
            zzw();
            String zzi = zzcv.zzi();
            zzw();
            str2 = zzi + zzcv.zzj() + "?" + str;
        } else {
            zzw();
            String zzk = zzcv.zzk();
            zzw();
            str2 = zzk + zzcv.zzj() + "?" + str;
        }
        try {
            return new URL(str2);
        } catch (MalformedURLException e10) {
            zzJ("Error trying to parse the hardcoded host url", e10);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x001f A[SYNTHETIC, Splitter:B:18:0x001f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzk(java.net.HttpURLConnection r4) throws java.io.IOException {
        /*
            r3 = this;
            java.lang.String r0 = "Error closing http connection input stream"
            java.io.InputStream r4 = r4.getInputStream()     // Catch:{ all -> 0x001b }
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch:{ all -> 0x0019 }
        L_0x000a:
            int r2 = r4.read(r1)     // Catch:{ all -> 0x0019 }
            if (r2 > 0) goto L_0x000a
            r4.close()     // Catch:{ IOException -> 0x0014 }
            return
        L_0x0014:
            r4 = move-exception
            r3.zzJ(r0, r4)
            return
        L_0x0019:
            r1 = move-exception
            goto L_0x001d
        L_0x001b:
            r1 = move-exception
            r4 = 0
        L_0x001d:
            if (r4 == 0) goto L_0x0027
            r4.close()     // Catch:{ IOException -> 0x0023 }
            goto L_0x0027
        L_0x0023:
            r4 = move-exception
            r3.zzJ(r0, r4)
        L_0x0027:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzfg.zzk(java.net.HttpURLConnection):void");
    }

    private static final void zzl(StringBuilder sb2, String str, String str2) throws UnsupportedEncodingException {
        if (sb2.length() != 0) {
            sb2.append('&');
        }
        sb2.append(URLEncoder.encode(str, WebComponentsConstants.UTF_8));
        sb2.append('=');
        sb2.append(URLEncoder.encode(str2, WebComponentsConstants.UTF_8));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final String zza(zzez zzez, boolean z10) {
        String str;
        Preconditions.checkNotNull(zzez);
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry entry : zzez.zzg().entrySet()) {
                String str2 = (String) entry.getKey();
                if (!"ht".equals(str2) && !"qt".equals(str2) && !"AppUID".equals(str2) && !"z".equals(str2) && !"_gmsv".equals(str2)) {
                    zzl(sb2, str2, (String) entry.getValue());
                }
            }
            zzl(sb2, "ht", String.valueOf(zzez.zzd()));
            zzl(sb2, "qt", String.valueOf(zzC().currentTimeMillis() - zzez.zzd()));
            zzw();
            if (z10) {
                long zzc2 = zzez.zzc();
                if (zzc2 != 0) {
                    str = String.valueOf(zzc2);
                } else {
                    str = String.valueOf(zzez.zzb());
                }
                zzl(sb2, "z", str);
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e10) {
            zzJ("Failed to encode name or value", e10);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final HttpURLConnection zzb(URL url) throws IOException {
        URLConnection openConnection = url.openConnection();
        if (openConnection instanceof HttpURLConnection) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setDefaultUseCaches(false);
            zzw();
            httpURLConnection.setConnectTimeout(((Integer) zzew.zzE.zzb()).intValue());
            zzw();
            httpURLConnection.setReadTimeout(((Integer) zzew.zzF.zzb()).intValue());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", this.zzb);
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        }
        throw new IOException("Failed to obtain http connection");
    }

    /* JADX WARNING: Removed duplicated region for block: B:132:0x02b3  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x02ba  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x031d A[EDGE_INSN: B:157:0x031d->B:150:0x031d ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01b8 A[SYNTHETIC, Splitter:B:73:0x01b8] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01ce A[SYNTHETIC, Splitter:B:84:0x01ce] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d9  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x021b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List zzc(java.util.List r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r2 = "Error closing http compressed post connection output stream"
            com.google.android.gms.analytics.zzr.zzh()
            r19.zzV()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r20)
            com.google.android.gms.internal.gtm.zzcv r0 = r19.zzw()
            java.util.Set r0 = r0.zza()
            boolean r0 = r0.isEmpty()
            r3 = 1
            if (r0 != 0) goto L_0x0089
            com.google.android.gms.internal.gtm.zzfq r0 = r1.zzc
            r19.zzw()
            com.google.android.gms.internal.gtm.zzev r5 = com.google.android.gms.internal.gtm.zzew.zzC
            java.lang.Object r5 = r5.zzb()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            long r5 = (long) r5
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r7
            boolean r0 = r0.zzc(r5)
            if (r0 != 0) goto L_0x0039
            goto L_0x0089
        L_0x0039:
            r19.zzw()
            com.google.android.gms.internal.gtm.zzev r0 = com.google.android.gms.internal.gtm.zzew.zzv
            java.lang.Object r0 = r0.zzb()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r5 = "BATCH_BY_SESSION"
            boolean r5 = r5.equalsIgnoreCase(r0)
            if (r5 == 0) goto L_0x004e
        L_0x004c:
            r0 = 1
            goto L_0x0073
        L_0x004e:
            java.lang.String r5 = "BATCH_BY_TIME"
            boolean r5 = r5.equalsIgnoreCase(r0)
            if (r5 == 0) goto L_0x0057
            goto L_0x004c
        L_0x0057:
            java.lang.String r5 = "BATCH_BY_BRUTE_FORCE"
            boolean r5 = r5.equalsIgnoreCase(r0)
            if (r5 == 0) goto L_0x0060
            goto L_0x004c
        L_0x0060:
            java.lang.String r5 = "BATCH_BY_COUNT"
            boolean r5 = r5.equalsIgnoreCase(r0)
            if (r5 == 0) goto L_0x0069
            goto L_0x004c
        L_0x0069:
            java.lang.String r5 = "BATCH_BY_SIZE"
            boolean r0 = r5.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0072
            goto L_0x004c
        L_0x0072:
            r0 = 0
        L_0x0073:
            r19.zzw()
            com.google.android.gms.internal.gtm.zzev r5 = com.google.android.gms.internal.gtm.zzew.zzw
            java.lang.Object r5 = r5.zzb()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "GZIP"
            boolean r5 = r6.equalsIgnoreCase(r5)
            if (r3 == r5) goto L_0x0087
            goto L_0x008a
        L_0x0087:
            r5 = 1
            goto L_0x008b
        L_0x0089:
            r0 = 0
        L_0x008a:
            r5 = 0
        L_0x008b:
            r6 = 200(0xc8, float:2.8E-43)
            if (r0 == 0) goto L_0x021b
            boolean r0 = r20.isEmpty()
            r0 = r0 ^ r3
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            int r8 = r20.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r9 = "Uploading batched hits. compression, count"
            r1.zzP(r9, r0, r8)
            com.google.android.gms.internal.gtm.zzff r8 = new com.google.android.gms.internal.gtm.zzff
            r8.<init>(r1)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r0 = r20.iterator()
            r10 = 0
        L_0x00b7:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x00dc
            java.lang.Object r11 = r0.next()
            com.google.android.gms.internal.gtm.zzez r11 = (com.google.android.gms.internal.gtm.zzez) r11
            boolean r12 = r8.zzb(r11)
            if (r12 != 0) goto L_0x00ca
            goto L_0x00dc
        L_0x00ca:
            long r12 = r11.zzb()
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            r9.add(r12)
            if (r10 > 0) goto L_0x00b7
            int r10 = r11.zza()
            goto L_0x00b7
        L_0x00dc:
            int r0 = r8.zza()
            if (r0 != 0) goto L_0x00e4
            goto L_0x021a
        L_0x00e4:
            java.net.URL r0 = r19.zzh()
            if (r0 != 0) goto L_0x00f5
            java.lang.String r0 = "Failed to build batching endpoint url"
            r1.zzI(r0)
            java.util.List r9 = java.util.Collections.emptyList()
            goto L_0x021a
        L_0x00f5:
            if (r5 == 0) goto L_0x01dd
            byte[] r5 = r8.zzc()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r10.<init>()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            java.util.zip.GZIPOutputStream r11 = new java.util.zip.GZIPOutputStream     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r11.<init>(r10)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r11.write(r5)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r11.close()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r10.close()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            byte[] r10 = r10.toByteArray()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            java.lang.String r11 = "POST compressed size, ratio %, url"
            int r12 = r10.length     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            long r14 = (long) r12     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            int r7 = r5.length     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r17 = 100
            long r14 = r14 * r17
            long r3 = (long) r7     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            long r14 = r14 / r3
            java.lang.Long r3 = java.lang.Long.valueOf(r14)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r1.zzH(r11, r13, r3, r0)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            if (r12 <= r7) goto L_0x0139
            java.lang.String r3 = "Compressed payload is larger then uncompressed. compressed, uncompressed"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r1.zzS(r3, r13, r4)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
        L_0x0139:
            boolean r3 = com.google.android.gms.internal.gtm.zzbt.zzU()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            if (r3 == 0) goto L_0x015a
            java.lang.String r3 = "Post payload"
            java.lang.String r4 = new java.lang.String     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r4.<init>(r5)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r5.<init>()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            java.lang.String r7 = "\n"
            r5.append(r7)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r5.append(r4)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            java.lang.String r4 = r5.toString()     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r1.zzO(r3, r4)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
        L_0x015a:
            java.net.HttpURLConnection r3 = r1.zzb(r0)     // Catch:{ IOException -> 0x01ae, all -> 0x01a8 }
            r0 = 1
            r3.setDoOutput(r0)     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r4 = "gzip"
            r3.addRequestProperty(r0, r4)     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r3.setFixedLengthStreamingMode(r12)     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r3.connect()     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            java.io.OutputStream r4 = r3.getOutputStream()     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r4.write(r10)     // Catch:{ IOException -> 0x019e, all -> 0x0199 }
            r4.close()     // Catch:{ IOException -> 0x019e, all -> 0x0199 }
            r1.zzk(r3)     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            int r0 = r3.getResponseCode()     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            if (r0 != r6) goto L_0x018b
            com.google.android.gms.internal.gtm.zzbs r0 = r19.zzs()     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r0.zzi()     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r0 = 200(0xc8, float:2.8E-43)
        L_0x018b:
            java.lang.String r4 = "POST status"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r1.zzF(r4, r5)     // Catch:{ IOException -> 0x01a6, all -> 0x01a1 }
            r3.disconnect()
            r4 = r0
            goto L_0x01e5
        L_0x0199:
            r0 = move-exception
            r16 = r3
            r7 = r4
            goto L_0x01cb
        L_0x019e:
            r0 = move-exception
            r7 = r4
            goto L_0x01b1
        L_0x01a1:
            r0 = move-exception
            r16 = r3
            r7 = 0
            goto L_0x01cb
        L_0x01a6:
            r0 = move-exception
            goto L_0x01b0
        L_0x01a8:
            r0 = move-exception
            r3 = r0
            r7 = 0
            r16 = 0
            goto L_0x01cc
        L_0x01ae:
            r0 = move-exception
            r3 = 0
        L_0x01b0:
            r7 = 0
        L_0x01b1:
            java.lang.String r4 = "Network compressed POST connection error"
            r1.zzR(r4, r0)     // Catch:{ all -> 0x01c8 }
            if (r7 == 0) goto L_0x01c1
            r7.close()     // Catch:{ IOException -> 0x01bc }
            goto L_0x01c1
        L_0x01bc:
            r0 = move-exception
            r4 = r0
            r1.zzJ(r2, r4)
        L_0x01c1:
            if (r3 == 0) goto L_0x01c6
            r3.disconnect()
        L_0x01c6:
            r4 = 0
            goto L_0x01e5
        L_0x01c8:
            r0 = move-exception
            r16 = r3
        L_0x01cb:
            r3 = r0
        L_0x01cc:
            if (r7 == 0) goto L_0x01d7
            r7.close()     // Catch:{ IOException -> 0x01d2 }
            goto L_0x01d7
        L_0x01d2:
            r0 = move-exception
            r4 = r0
            r1.zzJ(r2, r4)
        L_0x01d7:
            if (r16 == 0) goto L_0x01dc
            r16.disconnect()
        L_0x01dc:
            throw r3
        L_0x01dd:
            byte[] r2 = r8.zzc()
            int r4 = r1.zzg(r0, r2, r10)
        L_0x01e5:
            if (r4 != r6) goto L_0x01f5
            int r0 = r8.zza()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "Batched upload completed. Hits batched"
            r1.zzO(r2, r0)
            goto L_0x021a
        L_0x01f5:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r2 = "Network error uploading hits. status code"
            r1.zzO(r2, r0)
            com.google.android.gms.internal.gtm.zzcv r2 = r19.zzw()
            java.util.Set r2 = r2.zza()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x0216
            java.lang.String r0 = "Server instructed the client to stop batching"
            r1.zzQ(r0)
            com.google.android.gms.internal.gtm.zzfq r0 = r1.zzc
            r0.zzb()
        L_0x0216:
            java.util.List r9 = java.util.Collections.emptyList()
        L_0x021a:
            return r9
        L_0x021b:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = r20.size()
            r2.<init>(r0)
            java.util.Iterator r0 = r20.iterator()
        L_0x0228:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x031d
            java.lang.Object r3 = r0.next()
            com.google.android.gms.internal.gtm.zzez r3 = (com.google.android.gms.internal.gtm.zzez) r3
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)
            boolean r4 = r3.zzh()
            r5 = 1
            r4 = r4 ^ r5
            java.lang.String r4 = r1.zza(r3, r4)
            if (r4 != 0) goto L_0x024f
            com.google.android.gms.internal.gtm.zzfd r4 = r19.zzz()
            java.lang.String r7 = "Error formatting hit for upload"
            r4.zzb(r3, r7)
        L_0x024c:
            r4 = 0
            goto L_0x0305
        L_0x024f:
            r19.zzw()
            com.google.android.gms.internal.gtm.zzev r7 = com.google.android.gms.internal.gtm.zzew.zzu
            java.lang.Object r7 = r7.zzb()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            int r8 = r4.length()
            if (r8 > r7) goto L_0x02be
            java.net.URL r4 = r1.zzj(r3, r4)
            if (r4 != 0) goto L_0x0271
            java.lang.String r0 = "Failed to build collect GET endpoint url"
            r1.zzI(r0)
            goto L_0x031d
        L_0x0271:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            java.lang.String r7 = "GET request"
            r1.zzF(r7, r4)
            java.net.HttpURLConnection r4 = r1.zzb(r4)     // Catch:{ IOException -> 0x02aa, all -> 0x02a7 }
            r4.connect()     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            r1.zzk(r4)     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            int r7 = r4.getResponseCode()     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            if (r7 != r6) goto L_0x0292
            com.google.android.gms.internal.gtm.zzbs r7 = r19.zzs()     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            r7.zzi()     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            r7 = 200(0xc8, float:2.8E-43)
        L_0x0292:
            java.lang.String r8 = "GET status"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            r1.zzF(r8, r9)     // Catch:{ IOException -> 0x02a4, all -> 0x02a1 }
            r4.disconnect()
            if (r7 != r6) goto L_0x031d
            goto L_0x024c
        L_0x02a1:
            r0 = move-exception
            r7 = r4
            goto L_0x02b8
        L_0x02a4:
            r0 = move-exception
            r7 = r4
            goto L_0x02ac
        L_0x02a7:
            r0 = move-exception
            r7 = 0
            goto L_0x02b8
        L_0x02aa:
            r0 = move-exception
            r7 = 0
        L_0x02ac:
            java.lang.String r3 = "Network GET connection error"
            r1.zzR(r3, r0)     // Catch:{ all -> 0x02b7 }
            if (r7 == 0) goto L_0x031d
            r7.disconnect()
            goto L_0x031d
        L_0x02b7:
            r0 = move-exception
        L_0x02b8:
            if (r7 == 0) goto L_0x02bd
            r7.disconnect()
        L_0x02bd:
            throw r0
        L_0x02be:
            r4 = 0
            java.lang.String r7 = r1.zza(r3, r4)
            if (r7 != 0) goto L_0x02cf
            com.google.android.gms.internal.gtm.zzfd r7 = r19.zzz()
            java.lang.String r8 = "Error formatting hit for POST upload"
            r7.zzb(r3, r8)
            goto L_0x0305
        L_0x02cf:
            byte[] r7 = r7.getBytes()
            int r8 = r7.length
            r19.zzw()
            com.google.android.gms.internal.gtm.zzev r9 = com.google.android.gms.internal.gtm.zzew.zzz
            java.lang.Object r9 = r9.zzb()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            if (r8 <= r9) goto L_0x02ef
            com.google.android.gms.internal.gtm.zzfd r7 = r19.zzz()
            java.lang.String r8 = "Hit payload exceeds size limit"
            r7.zzb(r3, r8)
            goto L_0x0305
        L_0x02ef:
            java.net.URL r8 = r1.zzi(r3)
            if (r8 != 0) goto L_0x02fb
            java.lang.String r0 = "Failed to build collect POST endpoint url"
            r1.zzI(r0)
            goto L_0x031d
        L_0x02fb:
            int r9 = r3.zza()
            int r7 = r1.zzg(r8, r7, r9)
            if (r7 != r6) goto L_0x031d
        L_0x0305:
            long r7 = r3.zzb()
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            r2.add(r3)
            int r3 = r2.size()
            r19.zzw()
            int r7 = com.google.android.gms.internal.gtm.zzcv.zzh()
            if (r3 < r7) goto L_0x0228
        L_0x031d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzfg.zzc(java.util.List):java.util.List");
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        zzO("Network initialized. User agent", this.zzb);
    }

    public final boolean zze() {
        NetworkInfo networkInfo;
        zzr.zzh();
        zzV();
        try {
            networkInfo = ((ConnectivityManager) zzo().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        zzN("No network connectivity");
        return false;
    }
}
