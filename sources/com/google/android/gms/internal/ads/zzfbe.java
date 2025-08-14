package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzs;
import java.util.List;
import org.json.JSONObject;

public final class zzfbe {
    public final String zzA;
    public final zzbwy zzB;
    public final String zzC;
    public final JSONObject zzD;
    public final JSONObject zzE;
    public final String zzF;
    public final String zzG;
    public final String zzH;
    public final String zzI;
    public final String zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final int zzR;
    public final int zzS;
    public final boolean zzT;
    public final boolean zzU;
    public final String zzV;
    public final zzfcd zzW;
    public final boolean zzX;
    public final boolean zzY;
    public final int zzZ;
    public final List zza;
    public final String zzaa;
    public final int zzab;
    public final String zzac;
    public final boolean zzad;
    public final zzbsi zzae;
    @Nullable
    public final zzs zzaf;
    public final String zzag;
    public final boolean zzah;
    public final JSONObject zzai;
    public final boolean zzaj;
    public final JSONObject zzak;
    public final boolean zzal;
    @Nullable
    public final String zzam;
    public final boolean zzan;
    public final String zzao;
    public final String zzap;
    public final String zzaq;
    public final boolean zzar;
    public final int zzas;
    public final int zzb;
    public final List zzc;
    public final List zzd;
    public final List zze;
    public final int zzf;
    public final List zzg;
    public final List zzh;
    public final List zzi;
    public final List zzj;
    public final String zzk;
    public final String zzl;
    @Nullable
    public final zzbvp zzm;
    public final List zzn;
    public final List zzo;
    public final List zzp;
    public final List zzq;
    public final int zzr;
    public final List zzs;
    @Nullable
    public final zzfbk zzt;
    public final List zzu;
    public final List zzv;
    public final JSONObject zzw;
    public final String zzx;
    public final String zzy;
    public final String zzz;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x06da, code lost:
        r10 = r79;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x0845, code lost:
        r10 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x0847, code lost:
        r9 = r77;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    zzfbe(android.util.JsonReader r79) throws java.lang.IllegalStateException, java.io.IOException, org.json.JSONException, java.lang.NumberFormatException {
        /*
            r78 = this;
            r0 = r78
            r78.<init>()
            java.util.List r1 = java.util.Collections.emptyList()
            java.util.List r2 = java.util.Collections.emptyList()
            java.util.List r3 = java.util.Collections.emptyList()
            java.util.List r4 = java.util.Collections.emptyList()
            java.util.List r5 = java.util.Collections.emptyList()
            java.util.List r6 = java.util.Collections.emptyList()
            java.util.List r7 = java.util.Collections.emptyList()
            java.util.List r8 = java.util.Collections.emptyList()
            java.util.List r9 = java.util.Collections.emptyList()
            java.util.List r10 = java.util.Collections.emptyList()
            java.util.List r11 = java.util.Collections.emptyList()
            java.util.List r12 = java.util.Collections.emptyList()
            java.util.List r13 = java.util.Collections.emptyList()
            java.util.List r14 = java.util.Collections.emptyList()
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>()
            org.json.JSONObject r16 = new org.json.JSONObject
            r16.<init>()
            org.json.JSONObject r17 = new org.json.JSONObject
            r17.<init>()
            org.json.JSONObject r18 = new org.json.JSONObject
            r18.<init>()
            org.json.JSONObject r19 = new org.json.JSONObject
            r19.<init>()
            org.json.JSONObject r20 = new org.json.JSONObject
            r20.<init>()
            com.google.android.gms.internal.ads.zzfud r21 = com.google.android.gms.internal.ads.zzfud.zzl()
            r79.beginObject()
            r22 = -1
            r23 = 0
            java.lang.String r24 = ""
            r25 = 0
            r26 = r16
            r27 = r17
            r28 = r18
            r29 = r19
            r30 = r20
            r31 = r21
            r19 = r23
            r32 = r19
            r33 = r32
            r34 = r33
            r35 = r34
            r37 = r24
            r38 = r37
            r39 = r38
            r40 = r39
            r41 = r40
            r52 = r41
            r56 = r52
            r58 = r56
            r60 = r58
            r62 = r60
            r63 = r62
            r64 = r63
            r65 = r64
            r66 = r65
            r71 = r66
            r72 = r71
            r73 = r72
            r36 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = -1
            r50 = 0
            r51 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r57 = -1
            r59 = 0
            r61 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r74 = 0
            r75 = 0
            r21 = r11
            r20 = r12
            r18 = r13
            r17 = r14
            r16 = r15
            r15 = r35
            r11 = r73
            r12 = r11
            r13 = 0
            r14 = 0
        L_0x00e1:
            boolean r23 = r79.hasNext()
            if (r23 == 0) goto L_0x084b
            java.lang.String r23 = r79.nextName()
            if (r23 != 0) goto L_0x00f0
            r76 = r24
            goto L_0x00f2
        L_0x00f0:
            r76 = r23
        L_0x00f2:
            int r23 = r76.hashCode()
            switch(r23) {
                case -2138196627: goto L_0x05f0;
                case -1980587809: goto L_0x05df;
                case -1965512151: goto L_0x05ce;
                case -1871425831: goto L_0x05bd;
                case -1843156475: goto L_0x05ac;
                case -1812055556: goto L_0x059b;
                case -1776946669: goto L_0x0589;
                case -1662989631: goto L_0x0577;
                case -1620470467: goto L_0x0565;
                case -1550155393: goto L_0x0553;
                case -1440104884: goto L_0x0541;
                case -1439500848: goto L_0x052f;
                case -1428969291: goto L_0x051d;
                case -1406227629: goto L_0x050b;
                case -1403779768: goto L_0x04f9;
                case -1375413093: goto L_0x04e7;
                case -1360811658: goto L_0x04d5;
                case -1306015996: goto L_0x04c3;
                case -1303332046: goto L_0x04b1;
                case -1289032093: goto L_0x049f;
                case -1240082064: goto L_0x048d;
                case -1234181075: goto L_0x047b;
                case -1168140544: goto L_0x0469;
                case -1152230954: goto L_0x0458;
                case -1146534047: goto L_0x0446;
                case -1115838944: goto L_0x0434;
                case -1081936678: goto L_0x0422;
                case -1078050970: goto L_0x0410;
                case -1051269058: goto L_0x03fe;
                case -982608540: goto L_0x03ec;
                case -972056451: goto L_0x03da;
                case -776859333: goto L_0x03c9;
                case -544216775: goto L_0x03b7;
                case -437057161: goto L_0x03a6;
                case -404433734: goto L_0x0394;
                case -404326515: goto L_0x0382;
                case -397704715: goto L_0x0370;
                case -388807511: goto L_0x035e;
                case -369773488: goto L_0x034c;
                case -213449460: goto L_0x033a;
                case -213424028: goto L_0x0328;
                case -180214626: goto L_0x0316;
                case -154616268: goto L_0x0304;
                case -29338502: goto L_0x02f2;
                case 3107: goto L_0x02e0;
                case 3355: goto L_0x02ce;
                case 3076010: goto L_0x02bc;
                case 37109963: goto L_0x02aa;
                case 63195984: goto L_0x0298;
                case 107433883: goto L_0x0286;
                case 230323073: goto L_0x0275;
                case 418392395: goto L_0x0263;
                case 542250332: goto L_0x0251;
                case 549176928: goto L_0x023f;
                case 597473788: goto L_0x022d;
                case 754887508: goto L_0x021b;
                case 791122864: goto L_0x020a;
                case 1010584092: goto L_0x01f8;
                case 1100650276: goto L_0x01e6;
                case 1141602460: goto L_0x01d4;
                case 1186014765: goto L_0x01c2;
                case 1321720943: goto L_0x01b0;
                case 1437255331: goto L_0x019e;
                case 1637553475: goto L_0x018c;
                case 1638957285: goto L_0x017b;
                case 1686319423: goto L_0x0169;
                case 1688341040: goto L_0x0158;
                case 1799285870: goto L_0x0146;
                case 1839650832: goto L_0x0135;
                case 1875425491: goto L_0x0123;
                case 2068142375: goto L_0x0111;
                case 2072888499: goto L_0x00ff;
                default: goto L_0x00f9;
            }
        L_0x00f9:
            r77 = r9
            r23 = r10
            goto L_0x0601
        L_0x00ff:
            r23 = r10
            java.lang.String r10 = "manual_tracking_urls"
            r77 = r9
            r9 = r76
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 15
            goto L_0x0602
        L_0x0111:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "rule_line_external_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 52
            goto L_0x0602
        L_0x0123:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_analytics_logging_enabled"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 42
            goto L_0x0602
        L_0x0135:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "renderers"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 0
            goto L_0x0602
        L_0x0146:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "use_third_party_container_height"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 48
            goto L_0x0602
        L_0x0158:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "video_reward_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 7
            goto L_0x0602
        L_0x0169:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_network_class_name"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 55
            goto L_0x0602
        L_0x017b:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "video_start_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 6
            goto L_0x0602
        L_0x018c:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "bid_response"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 40
            goto L_0x0602
        L_0x019e:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_source_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 58
            goto L_0x0602
        L_0x01b0:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "allow_pub_owned_ad_view"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 31
            goto L_0x0602
        L_0x01c2:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "cache_hit_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 66
            goto L_0x0602
        L_0x01d4:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "adapter_response_info_key"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 56
            goto L_0x0602
        L_0x01e6:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "rewards"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 11
            goto L_0x0602
        L_0x01f8:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "transaction_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 9
            goto L_0x0602
        L_0x020a:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "impression_type"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 5
            goto L_0x0602
        L_0x021b:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "container_sizes"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 17
            goto L_0x0602
        L_0x022d:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "debug_dialog_string"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 27
            goto L_0x0602
        L_0x023f:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "presentation_error_timeout_ms"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 16
            goto L_0x0602
        L_0x0251:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "consent_form_action_identifier"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 71
            goto L_0x0602
        L_0x0263:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_closable_area_disabled"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 36
            goto L_0x0602
        L_0x0275:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_load_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 4
            goto L_0x0602
        L_0x0286:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "qdata"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 24
            goto L_0x0602
        L_0x0298:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "render_test_label"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 33
            goto L_0x0602
        L_0x02aa:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "request_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 68
            goto L_0x0602
        L_0x02bc:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "data"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 22
            goto L_0x0602
        L_0x02ce:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 23
            goto L_0x0602
        L_0x02e0:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 18
            goto L_0x0602
        L_0x02f2:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "allow_custom_click_gesture"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 32
            goto L_0x0602
        L_0x0304:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_offline_ad"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 61
            goto L_0x0602
        L_0x0316:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "native_required_asset_viewability"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 63
            goto L_0x0602
        L_0x0328:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "watermark"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 46
            goto L_0x0602
        L_0x033a:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "force_disable_hardware_acceleration"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 65
            goto L_0x0602
        L_0x034c:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_close_button_enabled"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 50
            goto L_0x0602
        L_0x035e:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "content_url"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 64
            goto L_0x0602
        L_0x0370:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_close_time_ms"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 45
            goto L_0x0602
        L_0x0382:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "render_timeout_ms"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 38
            goto L_0x0602
        L_0x0394:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "rtb_native_required_assets"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 62
            goto L_0x0602
        L_0x03a6:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "imp_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 3
            goto L_0x0602
        L_0x03b7:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "safe_browsing"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 26
            goto L_0x0602
        L_0x03c9:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "click_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 2
            goto L_0x0602
        L_0x03da:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_source_instance_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 60
            goto L_0x0602
        L_0x03ec:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "valid_from_timestamp"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 10
            goto L_0x0602
        L_0x03fe:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "active_view"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 25
            goto L_0x0602
        L_0x0410:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "video_complete_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 8
            goto L_0x0602
        L_0x0422:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "allocation_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 21
            goto L_0x0602
        L_0x0434:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "fill_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 12
            goto L_0x0602
        L_0x0446:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_scroll_aware"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 43
            goto L_0x0602
        L_0x0458:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_type"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 1
            goto L_0x0602
        L_0x0469:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "presentation_error_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 14
            goto L_0x0602
        L_0x047b:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "allow_pub_rendered_attribution"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 30
            goto L_0x0602
        L_0x048d:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_event_value"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 51
            goto L_0x0602
        L_0x049f:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "extras"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 29
            goto L_0x0602
        L_0x04b1:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "test_mode_enabled"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 34
            goto L_0x0602
        L_0x04c3:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "adapters"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 20
            goto L_0x0602
        L_0x04d5:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_sizes"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 19
            goto L_0x0602
        L_0x04e7:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_cover"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 54
            goto L_0x0602
        L_0x04f9:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "showable_impression_type"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 44
            goto L_0x0602
        L_0x050b:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "buffer_click_url_as_ready_to_ping"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 67
            goto L_0x0602
        L_0x051d:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "enable_omid"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 39
            goto L_0x0602
        L_0x052f:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "orientation"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 37
            goto L_0x0602
        L_0x0541:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_custom_close_blocked"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 35
            goto L_0x0602
        L_0x0553:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "nofill_urls"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 13
            goto L_0x0602
        L_0x0565:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "backend_query_id"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 47
            goto L_0x0602
        L_0x0577:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_interscroller"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 53
            goto L_0x0602
        L_0x0589:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_source_name"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 57
            goto L_0x0602
        L_0x059b:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "play_prewarm_options"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 49
            goto L_0x0602
        L_0x05ac:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "is_consent"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 70
            goto L_0x0602
        L_0x05bd:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "recursive_server_response_data"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 69
            goto L_0x0602
        L_0x05ce:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "omid_settings"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 41
            goto L_0x0602
        L_0x05df:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "debug_signals"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 28
            goto L_0x0602
        L_0x05f0:
            r77 = r9
            r23 = r10
            r9 = r76
            java.lang.String r10 = "ad_source_instance_name"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0601
            r9 = 59
            goto L_0x0602
        L_0x0601:
            r9 = -1
        L_0x0602:
            switch(r9) {
                case 0: goto L_0x083f;
                case 1: goto L_0x0834;
                case 2: goto L_0x082d;
                case 3: goto L_0x0826;
                case 4: goto L_0x081f;
                case 5: goto L_0x0814;
                case 6: goto L_0x080d;
                case 7: goto L_0x0806;
                case 8: goto L_0x07ff;
                case 9: goto L_0x07f8;
                case 10: goto L_0x07f1;
                case 11: goto L_0x07e6;
                case 12: goto L_0x07de;
                case 13: goto L_0x07d4;
                case 14: goto L_0x07cb;
                case 15: goto L_0x07c3;
                case 16: goto L_0x07bb;
                case 17: goto L_0x07b3;
                case 18: goto L_0x07a8;
                case 19: goto L_0x07a2;
                case 20: goto L_0x079c;
                case 21: goto L_0x0796;
                case 22: goto L_0x0790;
                case 23: goto L_0x078a;
                case 24: goto L_0x0784;
                case 25: goto L_0x077a;
                case 26: goto L_0x0770;
                case 27: goto L_0x076a;
                case 28: goto L_0x0764;
                case 29: goto L_0x075e;
                case 30: goto L_0x0758;
                case 31: goto L_0x0752;
                case 32: goto L_0x074c;
                case 33: goto L_0x0746;
                case 34: goto L_0x0740;
                case 35: goto L_0x073a;
                case 36: goto L_0x0734;
                case 37: goto L_0x072a;
                case 38: goto L_0x0724;
                case 39: goto L_0x071e;
                case 40: goto L_0x0718;
                case 41: goto L_0x0712;
                case 42: goto L_0x070c;
                case 43: goto L_0x0706;
                case 44: goto L_0x0700;
                case 45: goto L_0x06fa;
                case 46: goto L_0x06f4;
                case 47: goto L_0x06ee;
                case 48: goto L_0x06e8;
                case 49: goto L_0x06de;
                case 50: goto L_0x06d7;
                case 51: goto L_0x06cd;
                case 52: goto L_0x06c7;
                case 53: goto L_0x06c1;
                case 54: goto L_0x06bb;
                case 55: goto L_0x06b5;
                case 56: goto L_0x06af;
                case 57: goto L_0x0697;
                case 58: goto L_0x067f;
                case 59: goto L_0x0667;
                case 60: goto L_0x064e;
                case 61: goto L_0x0648;
                case 62: goto L_0x0642;
                case 63: goto L_0x063c;
                case 64: goto L_0x0636;
                case 65: goto L_0x0630;
                case 66: goto L_0x062a;
                case 67: goto L_0x0624;
                case 68: goto L_0x061e;
                case 69: goto L_0x0618;
                case 70: goto L_0x0612;
                case 71: goto L_0x060c;
                default: goto L_0x0605;
            }
        L_0x0605:
            r10 = r79
            r79.skipValue()
            goto L_0x0845
        L_0x060c:
            int r75 = r79.nextInt()
            goto L_0x0845
        L_0x0612:
            boolean r74 = r79.nextBoolean()
            goto L_0x0845
        L_0x0618:
            java.lang.String r72 = r79.nextString()
            goto L_0x0845
        L_0x061e:
            java.lang.String r71 = r79.nextString()
            goto L_0x0845
        L_0x0624:
            boolean r70 = r79.nextBoolean()
            goto L_0x0845
        L_0x062a:
            java.util.List r31 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x0630:
            boolean r69 = r79.nextBoolean()
            goto L_0x0845
        L_0x0636:
            java.lang.String r35 = r79.nextString()
            goto L_0x0845
        L_0x063c:
            boolean r68 = r79.nextBoolean()
            goto L_0x0845
        L_0x0642:
            org.json.JSONObject r30 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            goto L_0x0845
        L_0x0648:
            boolean r67 = r79.nextBoolean()
            goto L_0x0845
        L_0x064e:
            com.google.android.gms.internal.ads.zzbbj r9 = com.google.android.gms.internal.ads.zzbbr.zzgG
            java.lang.Object r9 = r9.zzl()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x0662
            java.lang.String r66 = r79.nextString()
            goto L_0x0845
        L_0x0662:
            r79.skipValue()
            goto L_0x06da
        L_0x0667:
            com.google.android.gms.internal.ads.zzbbj r9 = com.google.android.gms.internal.ads.zzbbr.zzgG
            java.lang.Object r9 = r9.zzl()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x067b
            java.lang.String r65 = r79.nextString()
            goto L_0x0845
        L_0x067b:
            r79.skipValue()
            goto L_0x06da
        L_0x067f:
            com.google.android.gms.internal.ads.zzbbj r9 = com.google.android.gms.internal.ads.zzbbr.zzgG
            java.lang.Object r9 = r9.zzl()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x0693
            java.lang.String r64 = r79.nextString()
            goto L_0x0845
        L_0x0693:
            r79.skipValue()
            goto L_0x06da
        L_0x0697:
            com.google.android.gms.internal.ads.zzbbj r9 = com.google.android.gms.internal.ads.zzbbr.zzgG
            java.lang.Object r9 = r9.zzl()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x06ab
            java.lang.String r63 = r79.nextString()
            goto L_0x0845
        L_0x06ab:
            r79.skipValue()
            goto L_0x06da
        L_0x06af:
            java.lang.String r73 = r79.nextString()
            goto L_0x0845
        L_0x06b5:
            java.lang.String r62 = r79.nextString()
            goto L_0x0845
        L_0x06bb:
            org.json.JSONObject r29 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            goto L_0x0845
        L_0x06c1:
            boolean r61 = r79.nextBoolean()
            goto L_0x0845
        L_0x06c7:
            java.lang.String r60 = r79.nextString()
            goto L_0x0845
        L_0x06cd:
            org.json.JSONObject r9 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            com.google.android.gms.ads.internal.client.zzs r34 = com.google.android.gms.ads.internal.client.zzs.zza(r9)
            goto L_0x0845
        L_0x06d7:
            r79.nextBoolean()
        L_0x06da:
            r10 = r79
            goto L_0x0845
        L_0x06de:
            org.json.JSONObject r9 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            com.google.android.gms.internal.ads.zzbsi r33 = com.google.android.gms.internal.ads.zzbsi.zza(r9)
            goto L_0x0845
        L_0x06e8:
            boolean r59 = r79.nextBoolean()
            goto L_0x0845
        L_0x06ee:
            java.lang.String r58 = r79.nextString()
            goto L_0x0845
        L_0x06f4:
            java.lang.String r56 = r79.nextString()
            goto L_0x0845
        L_0x06fa:
            int r57 = r79.nextInt()
            goto L_0x0845
        L_0x0700:
            int r55 = r79.nextInt()
            goto L_0x0845
        L_0x0706:
            boolean r54 = r79.nextBoolean()
            goto L_0x0845
        L_0x070c:
            boolean r53 = r79.nextBoolean()
            goto L_0x0845
        L_0x0712:
            org.json.JSONObject r28 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            goto L_0x0845
        L_0x0718:
            java.lang.String r52 = r79.nextString()
            goto L_0x0845
        L_0x071e:
            boolean r51 = r79.nextBoolean()
            goto L_0x0845
        L_0x0724:
            int r50 = r79.nextInt()
            goto L_0x0845
        L_0x072a:
            java.lang.String r9 = r79.nextString()
            int r49 = zzd(r9)
            goto L_0x0845
        L_0x0734:
            boolean r48 = r79.nextBoolean()
            goto L_0x0845
        L_0x073a:
            boolean r47 = r79.nextBoolean()
            goto L_0x0845
        L_0x0740:
            boolean r46 = r79.nextBoolean()
            goto L_0x0845
        L_0x0746:
            boolean r45 = r79.nextBoolean()
            goto L_0x0845
        L_0x074c:
            boolean r44 = r79.nextBoolean()
            goto L_0x0845
        L_0x0752:
            boolean r43 = r79.nextBoolean()
            goto L_0x0845
        L_0x0758:
            boolean r42 = r79.nextBoolean()
            goto L_0x0845
        L_0x075e:
            org.json.JSONObject r27 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            goto L_0x0845
        L_0x0764:
            org.json.JSONObject r26 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            goto L_0x0845
        L_0x076a:
            java.lang.String r41 = r79.nextString()
            goto L_0x0845
        L_0x0770:
            org.json.JSONObject r9 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            com.google.android.gms.internal.ads.zzbwy r32 = com.google.android.gms.internal.ads.zzbwy.zza(r9)
            goto L_0x0845
        L_0x077a:
            org.json.JSONObject r9 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            java.lang.String r40 = r9.toString()
            goto L_0x0845
        L_0x0784:
            java.lang.String r39 = r79.nextString()
            goto L_0x0845
        L_0x078a:
            java.lang.String r38 = r79.nextString()
            goto L_0x0845
        L_0x0790:
            org.json.JSONObject r16 = com.google.android.gms.ads.internal.util.zzbu.zzh(r79)
            goto L_0x0845
        L_0x0796:
            java.lang.String r37 = r79.nextString()
            goto L_0x0845
        L_0x079c:
            java.util.List r18 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x07a2:
            java.util.List r17 = com.google.android.gms.internal.ads.zzfbf.zza(r79)
            goto L_0x0845
        L_0x07a8:
            com.google.android.gms.internal.ads.zzfbk r9 = new com.google.android.gms.internal.ads.zzfbk
            r10 = r79
            r9.<init>(r10)
            r19 = r9
            goto L_0x0845
        L_0x07b3:
            r10 = r79
            java.util.List r20 = com.google.android.gms.internal.ads.zzfbf.zza(r79)
            goto L_0x0845
        L_0x07bb:
            r10 = r79
            int r36 = r79.nextInt()
            goto L_0x0845
        L_0x07c3:
            r10 = r79
            java.util.List r21 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x07cb:
            r10 = r79
            java.util.List r9 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            r10 = r9
            goto L_0x0847
        L_0x07d4:
            r10 = r79
            java.util.List r9 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            r10 = r23
            goto L_0x00e1
        L_0x07de:
            r10 = r79
            java.util.List r8 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x07e6:
            r10 = r79
            org.json.JSONArray r9 = com.google.android.gms.ads.internal.util.zzbu.zze(r79)
            com.google.android.gms.internal.ads.zzbvp r15 = com.google.android.gms.internal.ads.zzbvp.zza(r9)
            goto L_0x0845
        L_0x07f1:
            r10 = r79
            java.lang.String r11 = r79.nextString()
            goto L_0x0845
        L_0x07f8:
            r10 = r79
            java.lang.String r12 = r79.nextString()
            goto L_0x0845
        L_0x07ff:
            r10 = r79
            java.util.List r7 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x0806:
            r10 = r79
            java.util.List r6 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x080d:
            r10 = r79
            java.util.List r5 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x0814:
            r10 = r79
            int r9 = r79.nextInt()
            int r14 = zzc(r9)
            goto L_0x0845
        L_0x081f:
            r10 = r79
            java.util.List r4 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x0826:
            r10 = r79
            java.util.List r3 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x082d:
            r10 = r79
            java.util.List r2 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
            goto L_0x0845
        L_0x0834:
            r10 = r79
            java.lang.String r9 = r79.nextString()
            int r13 = zzb(r9)
            goto L_0x0845
        L_0x083f:
            r10 = r79
            java.util.List r1 = com.google.android.gms.ads.internal.util.zzbu.zzd(r79)
        L_0x0845:
            r10 = r23
        L_0x0847:
            r9 = r77
            goto L_0x00e1
        L_0x084b:
            r77 = r9
            r23 = r10
            r10 = r79
            r79.endObject()
            r0.zza = r1
            r0.zzb = r13
            r0.zzc = r2
            r0.zzd = r3
            r0.zzg = r4
            r0.zzf = r14
            r0.zzh = r5
            r0.zzi = r6
            r0.zzj = r7
            r0.zzk = r12
            r0.zzl = r11
            r0.zzm = r15
            r0.zzn = r8
            r0.zzo = r9
            r9 = r23
            r0.zzp = r9
            r11 = r21
            r0.zzq = r11
            r1 = r36
            r0.zzr = r1
            r12 = r20
            r0.zzs = r12
            r9 = r19
            r0.zzt = r9
            r13 = r18
            r0.zzu = r13
            r14 = r17
            r0.zzv = r14
            r1 = r37
            r0.zzx = r1
            r15 = r16
            r0.zzw = r15
            r1 = r38
            r0.zzy = r1
            r1 = r39
            r0.zzz = r1
            r1 = r40
            r0.zzA = r1
            r1 = r32
            r0.zzB = r1
            r1 = r41
            r0.zzC = r1
            r1 = r26
            r0.zzD = r1
            r1 = r27
            r0.zzE = r1
            r1 = r42
            r0.zzK = r1
            r1 = r43
            r0.zzL = r1
            r1 = r44
            r0.zzM = r1
            r1 = r45
            r0.zzN = r1
            r1 = r46
            r0.zzO = r1
            r1 = r47
            r0.zzP = r1
            r1 = r48
            r0.zzQ = r1
            r1 = r49
            r0.zzR = r1
            r1 = r50
            r0.zzS = r1
            r1 = r51
            r0.zzU = r1
            r1 = r52
            r0.zzV = r1
            com.google.android.gms.internal.ads.zzfcd r1 = new com.google.android.gms.internal.ads.zzfcd
            r2 = r28
            r1.<init>(r2)
            r0.zzW = r1
            r1 = r53
            r0.zzX = r1
            r1 = r54
            r0.zzY = r1
            r1 = r55
            r0.zzZ = r1
            r1 = r56
            r0.zzaa = r1
            r1 = r57
            r0.zzab = r1
            r1 = r58
            r0.zzac = r1
            r1 = r59
            r0.zzad = r1
            r1 = r33
            r0.zzae = r1
            r1 = r34
            r0.zzaf = r1
            r1 = r60
            r0.zzag = r1
            r1 = r61
            r0.zzah = r1
            r1 = r29
            r0.zzai = r1
            r1 = r62
            r0.zzF = r1
            r1 = r63
            r0.zzG = r1
            r1 = r64
            r0.zzH = r1
            r1 = r65
            r0.zzI = r1
            r1 = r66
            r0.zzJ = r1
            r1 = r67
            r0.zzaj = r1
            r1 = r30
            r0.zzak = r1
            r1 = r68
            r0.zzal = r1
            r1 = r35
            r0.zzam = r1
            r1 = r69
            r0.zzan = r1
            r1 = r31
            r0.zze = r1
            r1 = r70
            r0.zzT = r1
            r1 = r71
            r0.zzao = r1
            r1 = r72
            r0.zzap = r1
            r1 = r73
            r0.zzaq = r1
            r1 = r74
            r0.zzar = r1
            r1 = r75
            r0.zzas = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbe.<init>(android.util.JsonReader):void");
    }

    public static String zza(int i10) {
        switch (i10) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    private static int zzb(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if ("interstitial".equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if ("native".equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str)) {
            return 6;
        }
        if ("rewarded_interstitial".equals(str)) {
            return 7;
        }
        return 0;
    }

    private static int zzc(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            return i10;
        }
        return 0;
    }

    private static final int zzd(String str) {
        if ("landscape".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("portrait".equalsIgnoreCase(str)) {
            return 7;
        }
        return -1;
    }
}
