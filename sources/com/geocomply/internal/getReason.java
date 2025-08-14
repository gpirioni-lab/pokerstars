package com.geocomply.internal;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.plaid.internal.f;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public final class getReason {
    private static int BuildConfig = 0;
    private static long CancelReason = -3976608150998395944L;
    private static long getCode = 9151505278066862034L;
    private static char[] valueOf = null;
    private static int values = 1;

    static {
        char[] cArr = new char[f.SDK_ASSET_ILLUSTRATION_EXIT_VALUE];
        // fill-array-data instruction
        cArr[0] = -30669;
        cArr[1] = -9252;
        cArr[2] = 12212;
        cArr[3] = 29585;
        cArr[4] = -14492;
        cArr[5] = 11118;
        cArr[6] = 32529;
        cArr[7] = -15626;
        cArr[8] = 5843;
        cArr[9] = 31360;
        cArr[10] = -12762;
        cArr[11] = 4701;
        cArr[12] = 26169;
        cArr[13] = -13854;
        cArr[14] = 7626;
        cArr[15] = 25019;
        cArr[16] = -19051;
        cArr[17] = 6490;
        cArr[18] = 27951;
        cArr[19] = -20208;
        cArr[20] = 1265;
        cArr[21] = 26862;
        cArr[22] = -17273;
        cArr[23] = 110;
        cArr[24] = 21574;
        cArr[25] = -18354;
        cArr[26] = 3061;
        cArr[27] = 24535;
        cArr[28] = -23631;
        cArr[29] = -2208;
        cArr[30] = 23367;
        cArr[31] = -20694;
        cArr[32] = -3325;
        cArr[33] = 18140;
        cArr[34] = -21853;
        cArr[35] = -290;
        cArr[36] = 17012;
        cArr[37] = -27093;
        cArr[38] = -1531;
        cArr[39] = 19967;
        cArr[40] = -28221;
        cArr[41] = -6755;
        cArr[42] = 18787;
        cArr[43] = -25314;
        cArr[44] = -7930;
        cArr[45] = 13551;
        cArr[46] = -26427;
        cArr[47] = -4939;
        cArr[48] = 12439;
        cArr[49] = -31671;
        cArr[50] = -6109;
        cArr[51] = 15454;
        cArr[52] = -28680;
        cArr[53] = -11345;
        cArr[54] = 10123;
        cArr[55] = -29829;
        cArr[56] = -8426;
        cArr[57] = 8967;
        cArr[58] = 30453;
        cArr[59] = -9570;
        cArr[60] = 11960;
        cArr[61] = 29281;
        cArr[62] = -14766;
        cArr[63] = 10878;
        cArr[64] = 32272;
        cArr[65] = -15935;
        cArr[66] = 5555;
        cArr[67] = 31120;
        cArr[68] = -12942;
        cArr[69] = 69;
        cArr[70] = 21418;
        cArr[71] = -22590;
        cArr[72] = -1049;
        cArr[73] = 20242;
        cArr[74] = -23784;
        cArr[75] = -2201;
        cArr[76] = 19072;
        cArr[77] = -24923;
        cArr[78] = -3338;
        cArr[79] = 18000;
        cArr[80] = -26069;
        cArr[81] = -4529;
        cArr[82] = 16788;
        cArr[83] = -27204;
        cArr[84] = -5683;
        cArr[85] = 15843;
        cArr[86] = -28372;
        cArr[87] = -6823;
        cArr[88] = 14694;
        cArr[89] = -29561;
        cArr[90] = -8040;
        cArr[91] = 13521;
        cArr[92] = -30696;
        cArr[93] = -9168;
        cArr[94] = 12363;
        cArr[95] = -31847;
        cArr[96] = -10321;
        cArr[97] = 11214;
        cArr[98] = 32537;
        cArr[99] = -11484;
        cArr[100] = 10077;
        cArr[101] = 31602;
        cArr[102] = -12611;
        cArr[103] = 8953;
        cArr[104] = 30438;
        cArr[105] = -13818;
        cArr[106] = 7767;
        cArr[107] = 29226;
        cArr[108] = -14904;
        cArr[109] = 6587;
        cArr[110] = 28072;
        cArr[111] = -16115;
        cArr[112] = -6931;
        cArr[113] = -18600;
        cArr[114] = 17205;
        cArr[115] = 7940;
        cArr[116] = 69;
        cArr[117] = 21418;
        cArr[118] = -22590;
        cArr[119] = -1049;
        cArr[120] = 20242;
        cArr[121] = -23784;
        cArr[122] = -2201;
        cArr[123] = 19072;
        cArr[124] = -24923;
        cArr[125] = -3338;
        cArr[126] = 18000;
        cArr[127] = -26065;
        cArr[128] = -4539;
        cArr[129] = 16780;
        cArr[130] = -27261;
        cArr[131] = -5695;
        cArr[132] = 15847;
        cArr[133] = -28362;
        cArr[134] = -6831;
        cArr[135] = 14716;
        cArr[136] = -29547;
        cArr[137] = -7990;
        cArr[138] = 13557;
        cArr[139] = -30674;
        cArr[140] = -9166;
        cArr[141] = 12407;
        cArr[142] = -31843;
        cArr[143] = -10359;
        cArr[144] = 11216;
        cArr[145] = 32531;
        cArr[146] = -11408;
        cArr[147] = 10058;
        cArr[148] = 31589;
        cArr[149] = -12613;
        cArr[150] = 8913;
        cArr[151] = 30461;
        cArr[152] = -13805;
        cArr[153] = 7773;
        cArr[154] = 29232;
        cArr[155] = -14933;
        cArr[156] = 6575;
        cArr[157] = 28150;
        cArr[158] = -16124;
        cArr[159] = 5421;
        cArr[160] = 26968;
        cArr[161] = -17268;
        cArr[162] = 4336;
        cArr[163] = 25793;
        cArr[164] = -18189;
        cArr[165] = 3192;
        cArr[166] = 24670;
        cArr[167] = -19331;
        cArr[168] = 1932;
        cArr[169] = 23508;
        cArr[170] = 2262;
        cArr[171] = 23353;
        cArr[172] = -20655;
        cArr[173] = -3212;
        cArr[174] = 18305;
        cArr[175] = -21621;
        cArr[176] = -12;
        cArr[177] = 16915;
        cArr[178] = -27082;
        cArr[179] = -1435;
        cArr[180] = 20163;
        cArr[181] = -27976;
        cArr[182] = -6436;
        cArr[183] = 18695;
        cArr[184] = -25297;
        cArr[185] = -7842;
        cArr[186] = 13680;
        cArr[187] = -26177;
        cArr[188] = -4662;
        cArr[189] = 12789;
        cArr[190] = -31724;
        cArr[191] = -6133;
        cArr[192] = 15460;
        cArr[193] = -32610;
        cArr[194] = -11097;
        cArr[195] = 14552;
        cArr[196] = -29942;
        cArr[197] = -8388;
        cArr[198] = 9053;
        cArr[199] = 30602;
        cArr[200] = -9289;
        cArr[201] = 12238;
        cArr[202] = 29665;
        cArr[203] = -14802;
        cArr[204] = 10853;
        cArr[205] = 32361;
        cArr[206] = -15716;
        cArr[207] = 5830;
        cArr[208] = 31443;
        cArr[209] = -13030;
        cArr[210] = 4400;
        cArr[211] = 25952;
        cArr[212] = -13950;
        cArr[213] = 7612;
        cArr[214] = 25046;
        cArr[215] = -19414;
        cArr[216] = 6193;
        cArr[217] = 27736;
        cArr[218] = -20357;
        cArr[219] = 1186;
        cArr[220] = 26837;
        cArr[221] = -17154;
        cArr[222] = 3898;
        cArr[223] = 21317;
        cArr[224] = -22683;
        cArr[225] = 2964;
        cArr[226] = 24553;
        cArr[227] = -23637;
        cArr[228] = -2536;
        cArr[229] = 23147;
        cArr[230] = -20914;
        valueOf = cArr;
    }

    @Nullable
    private static Certificate[] BuildConfig(JarFile jarFile, JarEntry jarEntry, byte[] bArr) {
        boolean z10;
        try {
            InputStream inputStream = jarFile.getInputStream(jarEntry);
            do {
                z10 = false;
            } while (inputStream.read(bArr, 0, bArr.length) != -1);
            int i10 = values + 59;
            BuildConfig = i10 % 128;
            int i11 = i10 % 2;
            inputStream.close();
            if (jarEntry != null) {
                Certificate[] certificates = jarEntry.getCertificates();
                int i12 = BuildConfig + 105;
                values = i12 % 128;
                if (i12 % 2 != 0) {
                    z10 = true;
                }
                if (z10) {
                    return certificates;
                }
                throw null;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0249, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x024a, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x024e, code lost:
        if (r1 != null) goto L_0x0250;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0250, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0251, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02ac, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02ad, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02b1, code lost:
        if (r1 != null) goto L_0x02b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02b3, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x02b4, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:78:0x020c, B:88:0x0275] */
    /* JADX WARNING: Multi-variable type inference failed */
    @android.annotation.SuppressLint({"PackageManagerGetSignatures"})
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] CancelReason(android.content.Context r17) {
        /*
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r2 = 3
            java.lang.String r3 = "valueOf"
            r4 = 0
            r5 = 2
            r6 = 0
            r7 = 1
            r8 = 0
            if (r17 != 0) goto L_0x0074
            int r0 = values
            int r0 = r0 + r2
            int r2 = r0 % 128
            BuildConfig = r2
            int r0 = r0 % r5
            int r0 = android.view.View.getDefaultSize(r8, r8)
            int r0 = 14503 - r0
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.String r9 = "ꞗ鼇훮่䔼벱⬫抏婣酴좜i䟅뺜ⷁ撱尅鏙쪹Ɂ秩낣⾽杗带闱쵗С箟덇↙ᤧ僌鞔콻ۂ綿딞⏿ᬥ勦覾섏㣧灝뜸♗ᴲ哈豝쌯㪑牨"
            BuildConfig((java.lang.String) r9, (int) r0, (java.lang.Object[]) r2)
            r0 = r2[r8]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ all -> 0x006b }
            r2[r7] = r0     // Catch:{ all -> 0x006b }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x006b }
            r2[r8] = r0     // Catch:{ all -> 0x006b }
            float r0 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x006b }
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r0 = 42 - r0
            int r4 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x006b }
            int r4 = 10024 - r4
            int r9 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x006b }
            int r9 = 12278 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x006b }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r9)     // Catch:{ all -> 0x006b }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x006b }
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x006b }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x006b }
            r4[r8] = r9     // Catch:{ all -> 0x006b }
            r4[r7] = r1     // Catch:{ all -> 0x006b }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x006b }
            r0.invoke(r6, r2)     // Catch:{ all -> 0x006b }
            int r0 = BuildConfig
            int r0 = r0 + 81
            int r1 = r0 % 128
            values = r1
            int r0 = r0 % r5
            if (r0 == 0) goto L_0x0067
            return r6
        L_0x0067:
            throw r6     // Catch:{ all -> 0x0068 }
        L_0x0068:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x006b:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0073
            throw r1
        L_0x0073:
            throw r0
        L_0x0074:
            android.content.pm.PackageManager r0 = r17.getPackageManager()
            r9 = 0
            java.lang.String r11 = ""
            if (r0 != 0) goto L_0x00e4
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r9)
            int r0 = r0 + 29527
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.String r4 = "ꞗ퓷䄎ﶸ櫼Ꭿ胛㴏꦳⚔匌쾩糕斮鋁ཡ뮥⣉ꕹ퇑仉ﭳ瞊ᅷ趖㨱띧⎁倯쵇禗挗龌త륛㗲ꈿ?䯱當ḓ譀ߣ됒ⅉ巊쨟䚿怄鲿৿虄㊶꿅?䢮엎牾"
            BuildConfig((java.lang.String) r4, (int) r0, (java.lang.Object[]) r2)
            r0 = r2[r8]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ all -> 0x00db }
            r2[r7] = r0     // Catch:{ all -> 0x00db }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00db }
            r2[r8] = r0     // Catch:{ all -> 0x00db }
            int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00db }
            int r0 = r0 >> 16
            int r0 = 41 - r0
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x00db }
            int r4 = r4 >> 16
            int r4 = 10024 - r4
            int r9 = android.os.Process.getGidForName(r11)     // Catch:{ all -> 0x00db }
            int r9 = r9 + 12279
            char r9 = (char) r9     // Catch:{ all -> 0x00db }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r9)     // Catch:{ all -> 0x00db }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00db }
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x00db }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x00db }
            r4[r8] = r9     // Catch:{ all -> 0x00db }
            r4[r7] = r1     // Catch:{ all -> 0x00db }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x00db }
            r0.invoke(r6, r2)     // Catch:{ all -> 0x00db }
            int r0 = BuildConfig
            int r0 = r0 + 41
            int r1 = r0 % 128
            values = r1
            int r0 = r0 % r5
            if (r0 != 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00d3:
            r8 = 1
        L_0x00d4:
            if (r8 != r7) goto L_0x00d7
            return r6
        L_0x00d7:
            throw r6     // Catch:{ all -> 0x00d8 }
        L_0x00d8:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x00db:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00e3
            throw r1
        L_0x00e3:
            throw r0
        L_0x00e4:
            float r12 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x02b5 }
            r13 = 64
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            int r12 = 64 - r12
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x02b5 }
            int r14 = r14 >> 16
            int r14 = 10065 - r14
            float r15 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ all -> 0x02b5 }
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            int r15 = 14514 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x02b5 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x02b5 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x02b5 }
            java.lang.String r14 = "CustomFields"
            java.lang.reflect.Method r12 = r12.getMethod(r14, r6)     // Catch:{ all -> 0x02b5 }
            java.lang.Object r12 = r12.invoke(r6, r6)     // Catch:{ all -> 0x02b5 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x02b5 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x02b5 }
            if (r12 == 0) goto L_0x0119
            r13 = 134217728(0x8000000, float:3.85186E-34)
        L_0x0119:
            java.lang.String r12 = r17.getPackageName()     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r12, r13)     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            if (r0 != 0) goto L_0x0174
            java.lang.String r0 = "ꞗ㴫銶栜춌ꍅ㣧鹷珯쥟꺜ш餹纱퐤ꦒ༁穽?땩ક䗟?끡ᖿ䂁☃믹ᅳ䱋⇁蛳᰼圓Ⲟ舟柢ﵹ劫⡦跜捋嶣㌮袑渪쎀女㻯鐯槓콒ꒌ㦵鼳璡쨔"
            r12 = 39563(0x9a8b, float:5.544E-41)
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r9)     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            int r13 = r13 + r12
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            BuildConfig((java.lang.String) r0, (int) r13, (java.lang.Object[]) r12)     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            r0 = r12[r8]     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            java.lang.String r0 = r0.intern()     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x016b }
            r12[r7] = r0     // Catch:{ all -> 0x016b }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x016b }
            r12[r8] = r0     // Catch:{ all -> 0x016b }
            int r0 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x016b }
            int r0 = r0 + 41
            int r13 = android.text.TextUtils.indexOf(r11, r11)     // Catch:{ all -> 0x016b }
            int r13 = 10024 - r13
            int r14 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x016b }
            int r14 = r14 + 12278
            char r14 = (char) r14     // Catch:{ all -> 0x016b }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r14)     // Catch:{ all -> 0x016b }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x016b }
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x016b }
            java.lang.Class r14 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x016b }
            r13[r8] = r14     // Catch:{ all -> 0x016b }
            r13[r7] = r1     // Catch:{ all -> 0x016b }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r13)     // Catch:{ all -> 0x016b }
            r0.invoke(r6, r12)     // Catch:{ all -> 0x016b }
            return r6
        L_0x016b:
            r0 = move-exception
            java.lang.Throwable r12 = r0.getCause()     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            if (r12 == 0) goto L_0x0173
            throw r12     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
        L_0x0173:
            throw r0     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
        L_0x0174:
            java.lang.String r12 = "ꞁそ䑅衺?恻둼఑們⠲簰耾퓌ᢂ곚Ӣ䣬鳰ₜ璌뢈쳭Ⴅ꒯㴉䅓镒?浫녽앣छ崓"
            int r13 = android.view.View.getDefaultSize(r8, r8)     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            int r13 = r13 + 19447
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            BuildConfig((java.lang.String) r12, (int) r13, (java.lang.Object[]) r14)     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            r12 = r14[r8]     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            java.lang.String r12 = r12.intern()     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x01d8 }
            r13[r7] = r12     // Catch:{ all -> 0x01d8 }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x01d8 }
            r13[r8] = r12     // Catch:{ all -> 0x01d8 }
            float r12 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x01d8 }
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            int r12 = r12 + 41
            int r14 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x01d8 }
            int r14 = r14 >> 16
            int r14 = r14 + 10024
            int r15 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x01d8 }
            int r15 = r15 >> 16
            int r15 = 12278 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x01d8 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x01d8 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x01d8 }
            java.lang.String r14 = "CancelReason"
            java.lang.Class[] r15 = new java.lang.Class[r5]     // Catch:{ all -> 0x01d8 }
            java.lang.Class r16 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x01d8 }
            r15[r8] = r16     // Catch:{ all -> 0x01d8 }
            r15[r7] = r1     // Catch:{ all -> 0x01d8 }
            java.lang.reflect.Method r12 = r12.getMethod(r14, r15)     // Catch:{ all -> 0x01d8 }
            r12.invoke(r6, r13)     // Catch:{ all -> 0x01d8 }
            java.lang.String[] r0 = values((android.content.pm.PackageInfo) r0)     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            int r1 = BuildConfig
            int r1 = r1 + 85
            int r2 = r1 % 128
            values = r2
            int r1 = r1 % r5
            if (r1 != 0) goto L_0x01d1
            r8 = 1
        L_0x01d1:
            if (r8 == r7) goto L_0x01d4
            return r0
        L_0x01d4:
            throw r6     // Catch:{ all -> 0x01d5 }
        L_0x01d5:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x01d8:
            r0 = move-exception
            java.lang.Throwable r12 = r0.getCause()     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
            if (r12 == 0) goto L_0x01e0
            throw r12     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
        L_0x01e0:
            throw r0     // Catch:{ NameNotFoundException -> 0x0252, Exception -> 0x01e1 }
        L_0x01e1:
            r0 = move-exception
            int r3 = android.view.View.MeasureSpec.getMode(r8)
            char r3 = (char) r3
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r9 = r9 >> 16
            int r9 = 69 - r9
            int r10 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r10 = r10 >> 16
            int r10 = r10 + 43
            java.lang.Object[] r11 = new java.lang.Object[r7]
            values(r3, r9, r10, r11)
            r3 = r11[r8]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            java.lang.Object[] r9 = new java.lang.Object[r7]
            java.lang.String r0 = r0.getMessage()
            r9[r8] = r0
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch:{ all -> 0x0249 }
            r0[r5] = r9     // Catch:{ all -> 0x0249 }
            r0[r7] = r3     // Catch:{ all -> 0x0249 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0249 }
            r0[r8] = r3     // Catch:{ all -> 0x0249 }
            float r3 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x0249 }
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r3 = r3 + 41
            int r4 = android.view.View.resolveSizeAndState(r8, r8, r8)     // Catch:{ all -> 0x0249 }
            int r4 = 10024 - r4
            int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x0249 }
            int r9 = r9 >> 22
            int r9 = 12278 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x0249 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r9)     // Catch:{ all -> 0x0249 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0249 }
            java.lang.String r4 = "values"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0249 }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0249 }
            r2[r8] = r9     // Catch:{ all -> 0x0249 }
            r2[r7] = r1     // Catch:{ all -> 0x0249 }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r2[r5] = r1     // Catch:{ all -> 0x0249 }
            java.lang.reflect.Method r1 = r3.getMethod(r4, r2)     // Catch:{ all -> 0x0249 }
            r1.invoke(r6, r0)     // Catch:{ all -> 0x0249 }
            return r6
        L_0x0249:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0251
            throw r1
        L_0x0251:
            throw r0
        L_0x0252:
            r0 = 34935(0x8877, float:4.8954E-41)
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            int r2 = r2 + r0
            char r0 = (char) r2
            int r2 = android.text.TextUtils.getOffsetBefore(r11, r8)
            long r12 = android.os.Process.getElapsedCpuTime()
            int r14 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            int r9 = 70 - r14
            java.lang.Object[] r10 = new java.lang.Object[r7]
            values(r0, r2, r9, r10)
            r0 = r10[r8]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ all -> 0x02ac }
            r2[r7] = r0     // Catch:{ all -> 0x02ac }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x02ac }
            r2[r8] = r0     // Catch:{ all -> 0x02ac }
            r0 = 48
            int r0 = android.text.TextUtils.indexOf(r11, r0)     // Catch:{ all -> 0x02ac }
            int r0 = r0 + 42
            float r9 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x02ac }
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            int r4 = 10025 - r4
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x02ac }
            int r9 = r9 >> 16
            int r9 = r9 + 12278
            char r9 = (char) r9     // Catch:{ all -> 0x02ac }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r9)     // Catch:{ all -> 0x02ac }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02ac }
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ all -> 0x02ac }
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x02ac }
            r4[r8] = r5     // Catch:{ all -> 0x02ac }
            r4[r7] = r1     // Catch:{ all -> 0x02ac }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x02ac }
            r0.invoke(r6, r2)     // Catch:{ all -> 0x02ac }
            return r6
        L_0x02ac:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02b4
            throw r1
        L_0x02b4:
            throw r0
        L_0x02b5:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02bd
            throw r1
        L_0x02bd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.CancelReason(android.content.Context):java.lang.String[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] getCode(android.content.Context r12, java.lang.String r13) {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            int r1 = BuildConfig
            int r1 = r1 + 85
            int r2 = r1 % 128
            values = r2
            r2 = 2
            int r1 = r1 % r2
            java.lang.String r3 = ""
            r4 = 0
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x00aa
            r1 = 12
            if (r12 == 0) goto L_0x001a
            r7 = 12
            goto L_0x001c
        L_0x001a:
            r7 = 49
        L_0x001c:
            if (r7 == r1) goto L_0x0078
            java.lang.String r12 = "ꞗ⾗럎㼘蝼໡雯ḻ湓編씣䵭풃岂Ⓟ갛㑭뮳ϫ謣ግ魥抈爩祐䆷즊凋?ꅕ⢠냝㠥耍ࡉ龑柅睔ﺺ䚉컉噙?ꖮⷡ딴㴙蕔ಛ钑ᰋ殴篁쌇䭂틩嫩∨ꨲ㉋릉Ǜ褢"
            r13 = 34870(0x8836, float:4.8863E-41)
            r1 = 48
            int r7 = android.text.TextUtils.indexOf(r3, r1)     // Catch:{ Exception -> 0x00ad }
            int r13 = r13 - r7
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x00ad }
            BuildConfig((java.lang.String) r12, (int) r13, (java.lang.Object[]) r7)     // Catch:{ Exception -> 0x00ad }
            r12 = r7[r6]     // Catch:{ Exception -> 0x00ad }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x00ad }
            java.lang.String r12 = r12.intern()     // Catch:{ Exception -> 0x00ad }
            java.lang.Object[] r13 = new java.lang.Object[r2]     // Catch:{ all -> 0x006f }
            r13[r5] = r12     // Catch:{ all -> 0x006f }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x006f }
            r13[r6] = r12     // Catch:{ all -> 0x006f }
            int r12 = android.text.TextUtils.indexOf(r3, r1, r6, r6)     // Catch:{ all -> 0x006f }
            int r12 = r12 + 42
            int r1 = android.view.View.MeasureSpec.getMode(r6)     // Catch:{ all -> 0x006f }
            int r1 = 10024 - r1
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)     // Catch:{ all -> 0x006f }
            r9 = 0
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r11 = r11 + 12279
            char r7 = (char) r11     // Catch:{ all -> 0x006f }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r1, r7)     // Catch:{ all -> 0x006f }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x006f }
            java.lang.String r1 = "valueOf"
            java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch:{ all -> 0x006f }
            java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x006f }
            r7[r6] = r8     // Catch:{ all -> 0x006f }
            r7[r5] = r0     // Catch:{ all -> 0x006f }
            java.lang.reflect.Method r12 = r12.getMethod(r1, r7)     // Catch:{ all -> 0x006f }
            r12.invoke(r4, r13)     // Catch:{ all -> 0x006f }
            goto L_0x0114
        L_0x006f:
            r12 = move-exception
            java.lang.Throwable r13 = r12.getCause()     // Catch:{ Exception -> 0x00ad }
            if (r13 == 0) goto L_0x0077
            throw r13     // Catch:{ Exception -> 0x00ad }
        L_0x0077:
            throw r12     // Catch:{ Exception -> 0x00ad }
        L_0x0078:
            android.content.pm.PackageManager r12 = r12.getPackageManager()     // Catch:{ Exception -> 0x00ad }
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x00ad }
            r7 = 28
            r8 = 67
            if (r1 < r7) goto L_0x0087
            r1 = 9
            goto L_0x0089
        L_0x0087:
            r1 = 67
        L_0x0089:
            if (r1 == r8) goto L_0x0097
            int r1 = BuildConfig
            int r1 = r1 + 85
            int r7 = r1 % 128
            values = r7
            int r1 = r1 % r2
            r1 = 134217728(0x8000000, float:3.85186E-34)
            goto L_0x0099
        L_0x0097:
            r1 = 64
        L_0x0099:
            android.content.pm.PackageInfo r13 = r12.getPackageInfo(r13, r1)     // Catch:{ Exception -> 0x00ad }
            android.content.pm.ApplicationInfo r13 = r13.applicationInfo     // Catch:{ Exception -> 0x00ad }
            java.lang.String r13 = r13.sourceDir     // Catch:{ Exception -> 0x00ad }
            android.content.pm.PackageInfo r12 = r12.getPackageArchiveInfo(r13, r1)     // Catch:{ Exception -> 0x00ad }
            java.lang.String[] r12 = values((android.content.pm.PackageInfo) r12)     // Catch:{ Exception -> 0x00ad }
            return r12
        L_0x00aa:
            throw r4     // Catch:{ all -> 0x00ab }
        L_0x00ab:
            r12 = move-exception
            throw r12
        L_0x00ad:
            r12 = move-exception
            int r13 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r13 = (byte) r13
            int r13 = r13 + 2196
            char r13 = (char) r13
            int r1 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = r1 + 170
            int r7 = android.view.KeyEvent.getDeadChar(r6, r6)
            int r7 = 61 - r7
            java.lang.Object[] r8 = new java.lang.Object[r5]
            values(r13, r1, r7, r8)
            r13 = r8[r6]
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r13 = r13.intern()
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r12 = r12.getMessage()
            r1[r6] = r12
            r12 = 3
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ all -> 0x0115 }
            r7[r2] = r1     // Catch:{ all -> 0x0115 }
            r7[r5] = r13     // Catch:{ all -> 0x0115 }
            java.lang.Boolean r13 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0115 }
            r7[r6] = r13     // Catch:{ all -> 0x0115 }
            int r13 = android.text.TextUtils.indexOf(r3, r3, r6)     // Catch:{ all -> 0x0115 }
            int r13 = r13 + 41
            int r1 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0115 }
            int r1 = r1 >> 8
            int r1 = r1 + 10024
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0115 }
            int r3 = r3 >> 24
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x0115 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r1, r3)     // Catch:{ all -> 0x0115 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0115 }
            java.lang.String r1 = "values"
            java.lang.Class[] r12 = new java.lang.Class[r12]     // Catch:{ all -> 0x0115 }
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0115 }
            r12[r6] = r3     // Catch:{ all -> 0x0115 }
            r12[r5] = r0     // Catch:{ all -> 0x0115 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r12[r2] = r0     // Catch:{ all -> 0x0115 }
            java.lang.reflect.Method r12 = r13.getMethod(r1, r12)     // Catch:{ all -> 0x0115 }
            r12.invoke(r4, r7)     // Catch:{ all -> 0x0115 }
        L_0x0114:
            return r4
        L_0x0115:
            r12 = move-exception
            java.lang.Throwable r13 = r12.getCause()
            if (r13 == 0) goto L_0x011d
            throw r13
        L_0x011d:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.getCode(android.content.Context, java.lang.String):java.lang.String[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.String[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x019d A[SYNTHETIC, Splitter:B:62:0x019d] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] values(android.content.pm.PackageInfo r13) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            r2 = 0
            r3 = 1
            r4 = 0
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x010d }
            int r5 = r5 >> 16
            int r5 = r5 + 64
            int r6 = android.view.View.combineMeasuredStates(r4, r4)     // Catch:{ all -> 0x010d }
            int r6 = r6 + 10065
            int r7 = android.view.KeyEvent.keyCodeFromString(r0)     // Catch:{ all -> 0x010d }
            int r7 = r7 + 14514
            char r7 = (char) r7     // Catch:{ all -> 0x010d }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r7)     // Catch:{ all -> 0x010d }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x010d }
            java.lang.String r6 = "CustomFields"
            java.lang.reflect.Method r5 = r5.getMethod(r6, r2)     // Catch:{ all -> 0x010d }
            java.lang.Object r5 = r5.invoke(r2, r2)     // Catch:{ all -> 0x010d }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x010d }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x010d }
            if (r5 == 0) goto L_0x0035
            r5 = 0
            goto L_0x0036
        L_0x0035:
            r5 = 1
        L_0x0036:
            if (r5 == 0) goto L_0x003b
            android.content.pm.Signature[] r13 = r13.signatures     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
            goto L_0x0048
        L_0x003b:
            int r5 = values
            int r5 = r5 + 119
            int r6 = r5 % 128
            BuildConfig = r6
            int r5 = r5 % r1
            android.content.pm.Signature[] r13 = CancelReason((android.content.pm.PackageInfo) r13)     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
        L_0x0048:
            if (r13 == 0) goto L_0x018f
            r13 = r13[r4]     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
            byte[] r13 = r13.toByteArray()     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
            r5.<init>(r13)     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
            r13 = 58549(0xe4b5, float:8.2045E-41)
            int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ Exception -> 0x010b }
            int r6 = r6 >> 16
            int r13 = r13 - r6
            char r13 = (char) r13     // Catch:{ Exception -> 0x010b }
            r6 = 48
            int r6 = android.text.TextUtils.lastIndexOf(r0, r6)     // Catch:{ Exception -> 0x010b }
            int r6 = r6 + 113
            r7 = -16777212(0xffffffffff000004, float:-1.7014126E38)
            int r8 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ Exception -> 0x010b }
            int r7 = r7 - r8
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x010b }
            values(r13, r6, r7, r8)     // Catch:{ Exception -> 0x010b }
            r13 = r8[r4]     // Catch:{ Exception -> 0x010b }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x010b }
            java.lang.String r13 = r13.intern()     // Catch:{ Exception -> 0x010b }
            java.security.cert.CertificateFactory r13 = java.security.cert.CertificateFactory.getInstance(r13)     // Catch:{ Exception -> 0x010b }
            java.security.cert.Certificate r13 = r13.generateCertificate(r5)     // Catch:{ Exception -> 0x010b }
            java.security.cert.X509Certificate r13 = (java.security.cert.X509Certificate) r13     // Catch:{ Exception -> 0x010b }
            java.lang.String r6 = r13.getSigAlgName()     // Catch:{ Exception -> 0x010b }
            java.lang.String r6 = r6.toLowerCase()     // Catch:{ Exception -> 0x010b }
            java.lang.String r7 = "ꞥ塼堨壯"
            r8 = 65479(0xffc7, float:9.1756E-41)
            int r9 = android.view.KeyEvent.normalizeMetaState(r4)     // Catch:{ Exception -> 0x010b }
            int r9 = r9 + r8
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x010b }
            BuildConfig((java.lang.String) r7, (int) r9, (java.lang.Object[]) r8)     // Catch:{ Exception -> 0x010b }
            r7 = r8[r4]     // Catch:{ Exception -> 0x010b }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x010b }
            java.lang.String r7 = r7.intern()     // Catch:{ Exception -> 0x010b }
            java.lang.String[] r6 = r6.split(r7)     // Catch:{ Exception -> 0x010b }
            r6 = r6[r4]     // Catch:{ Exception -> 0x010b }
            java.lang.String r6 = r6.toUpperCase()     // Catch:{ Exception -> 0x010b }
            java.security.MessageDigest r7 = java.security.MessageDigest.getInstance(r6)     // Catch:{ Exception -> 0x010b }
            byte[] r13 = r13.getEncoded()     // Catch:{ Exception -> 0x010b }
            byte[] r13 = r7.digest(r13)     // Catch:{ Exception -> 0x010b }
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x0102 }
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0102 }
            r7[r3] = r8     // Catch:{ all -> 0x0102 }
            r7[r4] = r13     // Catch:{ all -> 0x0102 }
            int r13 = android.text.TextUtils.indexOf(r0, r0, r4)     // Catch:{ all -> 0x0102 }
            int r13 = 59 - r13
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0102 }
            r10 = 0
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r8 = 10130 - r12
            int r0 = android.text.TextUtils.indexOf(r0, r0)     // Catch:{ all -> 0x0102 }
            char r0 = (char) r0     // Catch:{ all -> 0x0102 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r8, r0)     // Catch:{ all -> 0x0102 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0102 }
            java.lang.String r0 = "valueOf"
            java.lang.Class[] r8 = new java.lang.Class[r1]     // Catch:{ all -> 0x0102 }
            java.lang.Class<byte[]> r9 = byte[].class
            r8[r4] = r9     // Catch:{ all -> 0x0102 }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0102 }
            r8[r3] = r9     // Catch:{ all -> 0x0102 }
            java.lang.reflect.Method r13 = r13.getMethod(r0, r8)     // Catch:{ all -> 0x0102 }
            java.lang.Object r13 = r13.invoke(r2, r7)     // Catch:{ all -> 0x0102 }
            java.lang.String[] r0 = new java.lang.String[r1]     // Catch:{ Exception -> 0x010b }
            r0[r4] = r6     // Catch:{ Exception -> 0x010b }
            r0[r3] = r13     // Catch:{ Exception -> 0x010b }
            r5.close()     // Catch:{ IOException -> 0x00fd }
            goto L_0x0101
        L_0x00fd:
            r13 = move-exception
            r13.printStackTrace()
        L_0x0101:
            return r0
        L_0x0102:
            r13 = move-exception
            java.lang.Throwable r0 = r13.getCause()     // Catch:{ Exception -> 0x010b }
            if (r0 == 0) goto L_0x010a
            throw r0     // Catch:{ Exception -> 0x010b }
        L_0x010a:
            throw r13     // Catch:{ Exception -> 0x010b }
        L_0x010b:
            r13 = move-exception
            goto L_0x011b
        L_0x010d:
            r13 = move-exception
            java.lang.Throwable r0 = r13.getCause()     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
            if (r0 == 0) goto L_0x0115
            throw r0     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
        L_0x0115:
            throw r13     // Catch:{ Exception -> 0x0119, all -> 0x0116 }
        L_0x0116:
            r13 = move-exception
            goto L_0x019b
        L_0x0119:
            r13 = move-exception
            r5 = r2
        L_0x011b:
            int r0 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0199 }
            int r0 = r0 >> 16
            char r0 = (char) r0     // Catch:{ all -> 0x0199 }
            float r6 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0199 }
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r6 = r6 + 69
            int r8 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x0199 }
            int r8 = r8 + 43
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x0199 }
            values(r0, r6, r8, r9)     // Catch:{ all -> 0x0199 }
            r0 = r9[r4]     // Catch:{ all -> 0x0199 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0199 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0199 }
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0199 }
            java.lang.String r13 = r13.getMessage()     // Catch:{ all -> 0x0199 }
            r6[r4] = r13     // Catch:{ all -> 0x0199 }
            r13 = 3
            java.lang.Object[] r8 = new java.lang.Object[r13]     // Catch:{ all -> 0x0190 }
            r8[r1] = r6     // Catch:{ all -> 0x0190 }
            r8[r3] = r0     // Catch:{ all -> 0x0190 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0190 }
            r8[r4] = r0     // Catch:{ all -> 0x0190 }
            float r0 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0190 }
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            int r0 = 42 - r0
            int r6 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x0190 }
            int r6 = r6 + 10024
            int r7 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0190 }
            int r7 = r7 >> 16
            int r7 = r7 + 12278
            char r7 = (char) r7     // Catch:{ all -> 0x0190 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r6, r7)     // Catch:{ all -> 0x0190 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0190 }
            java.lang.String r6 = "values"
            java.lang.Class[] r13 = new java.lang.Class[r13]     // Catch:{ all -> 0x0190 }
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0190 }
            r13[r4] = r7     // Catch:{ all -> 0x0190 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r13[r3] = r4     // Catch:{ all -> 0x0190 }
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            r13[r1] = r3     // Catch:{ all -> 0x0190 }
            java.lang.reflect.Method r13 = r0.getMethod(r6, r13)     // Catch:{ all -> 0x0190 }
            r13.invoke(r2, r8)     // Catch:{ all -> 0x0190 }
            if (r5 == 0) goto L_0x018f
            r5.close()     // Catch:{ IOException -> 0x018b }
            goto L_0x018f
        L_0x018b:
            r13 = move-exception
            r13.printStackTrace()
        L_0x018f:
            return r2
        L_0x0190:
            r13 = move-exception
            java.lang.Throwable r0 = r13.getCause()     // Catch:{ all -> 0x0199 }
            if (r0 == 0) goto L_0x0198
            throw r0     // Catch:{ all -> 0x0199 }
        L_0x0198:
            throw r13     // Catch:{ all -> 0x0199 }
        L_0x0199:
            r13 = move-exception
            r2 = r5
        L_0x019b:
            if (r2 == 0) goto L_0x01a5
            r2.close()     // Catch:{ IOException -> 0x01a1 }
            goto L_0x01a5
        L_0x01a1:
            r0 = move-exception
            r0.printStackTrace()
        L_0x01a5:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.values(android.content.pm.PackageInfo):java.lang.String[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig(java.lang.String r7, int r8, java.lang.Object[] r9) {
        /*
            if (r7 == 0) goto L_0x0006
            char[] r7 = r7.toCharArray()
        L_0x0006:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.geocomply.internal.setInitialDelay.BuildConfig
            monitor-enter(r0)
            com.geocomply.internal.setInitialDelay.getCode = r8     // Catch:{ all -> 0x0037 }
            int r8 = r7.length     // Catch:{ all -> 0x0037 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x0037 }
            r1 = 0
            com.geocomply.internal.setInitialDelay.values = r1     // Catch:{ all -> 0x0037 }
        L_0x0013:
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r3 = r7.length     // Catch:{ all -> 0x0037 }
            if (r2 >= r3) goto L_0x002e
            char r3 = r7[r2]     // Catch:{ all -> 0x0037 }
            int r4 = com.geocomply.internal.setInitialDelay.getCode     // Catch:{ all -> 0x0037 }
            int r4 = r4 * r2
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0037 }
            long r5 = getCode     // Catch:{ all -> 0x0037 }
            long r3 = r3 ^ r5
            int r4 = (int) r3     // Catch:{ all -> 0x0037 }
            char r3 = (char) r4     // Catch:{ all -> 0x0037 }
            r8[r2] = r3     // Catch:{ all -> 0x0037 }
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r2 = r2 + 1
            com.geocomply.internal.setInitialDelay.values = r2     // Catch:{ all -> 0x0037 }
            goto L_0x0013
        L_0x002e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x0037 }
            r7.<init>(r8)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            r9[r1] = r7
            return
        L_0x0037:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.BuildConfig(java.lang.String, int, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r12 = r11.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0086, code lost:
        if (r12 != null) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0088, code lost:
        throw r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0089, code lost:
        throw r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x008a, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x008b, code lost:
        r5 = new java.lang.Object[1];
        BuildConfig("ꞗ鱕큊ᑢ䡴谻쀛Љ砟밡㐶棁곏⓬ᣡ峣邁풓࢑䳫肻쒴㥞絬녙⥰浲ꄐ?ᴢ儫闫짔ු䇡藀離㶄燚뗕ⷳ憩", android.view.View.resolveSize(0, 0) + 15349, r5);
        r12 = ((java.lang.String) r5[0]).intern();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r6 = new java.lang.Object[3];
        r6[2] = new java.lang.Object[]{r11.getMessage()};
        r6[1] = r12;
        r6[0] = java.lang.Boolean.FALSE;
        ((java.lang.Class) com.geocomply.client.getCode.CancelReason(42 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)), 10024 - (android.os.Process.myTid() >> 22), (char) (12278 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16)))).getMethod("values", new java.lang.Class[]{java.lang.Boolean.TYPE, r0, java.lang.Object[].class}).invoke((java.lang.Object) null, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00f3, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00f4, code lost:
        r12 = r11.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00f8, code lost:
        if (r12 != null) goto L_0x00fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00fa, code lost:
        throw r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00fb, code lost:
        throw r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0081, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:2:0x0008, B:6:0x0040] */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] CancelReason(android.content.Context r11, java.lang.String r12) {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1 = 0
            r2 = 2
            r3 = 1
            r4 = 0
            if (r11 == 0) goto L_0x001e
            android.content.pm.PackageManager r11 = r11.getPackageManager()     // Catch:{ Exception -> 0x008a }
            android.content.pm.PackageInfo r11 = r11.getPackageInfo(r12, r4)     // Catch:{ Exception -> 0x008a }
            java.io.File r12 = new java.io.File     // Catch:{ Exception -> 0x008a }
            android.content.pm.ApplicationInfo r11 = r11.applicationInfo     // Catch:{ Exception -> 0x008a }
            java.lang.String r11 = r11.sourceDir     // Catch:{ Exception -> 0x008a }
            r12.<init>(r11)     // Catch:{ Exception -> 0x008a }
            java.lang.String[] r11 = values((java.io.File) r12)     // Catch:{ Exception -> 0x008a }
            return r11
        L_0x001e:
            int r11 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x008a }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ Exception -> 0x008a }
            int r12 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ Exception -> 0x008a }
            int r12 = r12 >> 16
            int r12 = 116 - r12
            int r5 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ Exception -> 0x008a }
            int r5 = 54 - r5
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x008a }
            values(r11, r12, r5, r6)     // Catch:{ Exception -> 0x008a }
            r11 = r6[r4]     // Catch:{ Exception -> 0x008a }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x008a }
            java.lang.String r11 = r11.intern()     // Catch:{ Exception -> 0x008a }
            java.lang.Object[] r12 = new java.lang.Object[r2]     // Catch:{ all -> 0x0081 }
            r12[r3] = r11     // Catch:{ all -> 0x0081 }
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0081 }
            r12[r4] = r11     // Catch:{ all -> 0x0081 }
            int r11 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0081 }
            int r11 = r11 >> 16
            int r11 = r11 + 41
            float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0081 }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = 10024 - r5
            int r6 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x0081 }
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x0081 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r5, r6)     // Catch:{ all -> 0x0081 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0081 }
            java.lang.String r5 = "valueOf"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0081 }
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0081 }
            r6[r4] = r7     // Catch:{ all -> 0x0081 }
            r6[r3] = r0     // Catch:{ all -> 0x0081 }
            java.lang.reflect.Method r11 = r11.getMethod(r5, r6)     // Catch:{ all -> 0x0081 }
            r11.invoke(r1, r12)     // Catch:{ all -> 0x0081 }
            int r11 = values
            int r11 = r11 + 55
            int r12 = r11 % 128
            BuildConfig = r12
            int r11 = r11 % r2
            goto L_0x00e9
        L_0x0081:
            r11 = move-exception
            java.lang.Throwable r12 = r11.getCause()     // Catch:{ Exception -> 0x008a }
            if (r12 == 0) goto L_0x0089
            throw r12     // Catch:{ Exception -> 0x008a }
        L_0x0089:
            throw r11     // Catch:{ Exception -> 0x008a }
        L_0x008a:
            r11 = move-exception
            int r12 = android.view.View.resolveSize(r4, r4)
            int r12 = r12 + 15349
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r6 = "ꞗ鱕큊ᑢ䡴谻쀛Љ砟밡㐶棁곏⓬ᣡ峣邁풓࢑䳫肻쒴㥞絬녙⥰浲ꄐ?ᴢ儫闫짔ු䇡藀離㶄燚뗕ⷳ憩"
            BuildConfig((java.lang.String) r6, (int) r12, (java.lang.Object[]) r5)
            r12 = r5[r4]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r12 = r12.intern()
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r11 = r11.getMessage()
            r5[r4] = r11
            r11 = 3
            java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x00f3 }
            r6[r2] = r5     // Catch:{ all -> 0x00f3 }
            r6[r3] = r12     // Catch:{ all -> 0x00f3 }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00f3 }
            r6[r4] = r12     // Catch:{ all -> 0x00f3 }
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00f3 }
            r9 = 0
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r12 = 42 - r12
            int r5 = android.os.Process.myTid()     // Catch:{ all -> 0x00f3 }
            int r5 = r5 >> 22
            int r5 = 10024 - r5
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00f3 }
            int r7 = r7 >> 16
            int r7 = 12278 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x00f3 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r5, r7)     // Catch:{ all -> 0x00f3 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x00f3 }
            java.lang.String r5 = "values"
            java.lang.Class[] r11 = new java.lang.Class[r11]     // Catch:{ all -> 0x00f3 }
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x00f3 }
            r11[r4] = r7     // Catch:{ all -> 0x00f3 }
            r11[r3] = r0     // Catch:{ all -> 0x00f3 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r11[r2] = r0     // Catch:{ all -> 0x00f3 }
            java.lang.reflect.Method r11 = r12.getMethod(r5, r11)     // Catch:{ all -> 0x00f3 }
            r11.invoke(r1, r6)     // Catch:{ all -> 0x00f3 }
        L_0x00e9:
            int r11 = BuildConfig
            int r11 = r11 + 55
            int r12 = r11 % 128
            values = r12
            int r11 = r11 % r2
            return r1
        L_0x00f3:
            r11 = move-exception
            java.lang.Throwable r12 = r11.getCause()
            if (r12 == 0) goto L_0x00fb
            throw r12
        L_0x00fb:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.CancelReason(android.content.Context, java.lang.String):java.lang.String[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String[] values(java.io.File r9) throws java.io.IOException {
        /*
            java.util.jar.JarFile r0 = new java.util.jar.JarFile
            r0.<init>(r9)
            r9 = 0
            r1 = 2
            r2 = 1
            r3 = 0
            java.lang.String r4 = "ꞓ桓㡨졭頁ꠐ砬ࠖ?룭䣱ᢃ⢂製奚楠㥰"
            r5 = 53231(0xcfef, float:7.4593E-41)
            int r6 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x004a }
            int r6 = r6 >> 16
            int r5 = r5 - r6
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x004a }
            BuildConfig((java.lang.String) r4, (int) r5, (java.lang.Object[]) r6)     // Catch:{ Exception -> 0x004a }
            r4 = r6[r3]     // Catch:{ Exception -> 0x004a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x004a }
            java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x004a }
            java.util.jar.JarEntry r4 = r0.getJarEntry(r4)     // Catch:{ Exception -> 0x004a }
            r5 = 10240(0x2800, float:1.4349E-41)
            byte[] r5 = new byte[r5]     // Catch:{ Exception -> 0x004a }
            java.security.cert.Certificate[] r0 = BuildConfig((java.util.jar.JarFile) r0, (java.util.jar.JarEntry) r4, (byte[]) r5)     // Catch:{ Exception -> 0x004a }
            r4 = 94
            if (r0 == 0) goto L_0x0035
            r5 = 94
            goto L_0x0037
        L_0x0035:
            r5 = 31
        L_0x0037:
            if (r5 == r4) goto L_0x003a
            goto L_0x00ac
        L_0x003a:
            r0 = r0[r3]     // Catch:{ Exception -> 0x004a }
            java.lang.String[] r9 = values((java.security.cert.Certificate) r0)     // Catch:{ Exception -> 0x004a }
            int r0 = values
            int r0 = r0 + 113
            int r2 = r0 % 128
            BuildConfig = r2
            int r0 = r0 % r1
            goto L_0x00ac
        L_0x004a:
            r0 = move-exception
            r4 = 34301(0x85fd, float:4.8066E-41)
            float r5 = android.util.TypedValue.complexToFloat(r3)
            r6 = 0
            java.lang.String r7 = "ꞗ≝걚㙊끔㨃葋๑衟቙鰐普橧繤䉫챱噻큱娳␋긌⠞눴㰉蘚\u0010訚᐀鸄᠀氻瀴館䐱츘䠪툼屰⛚ꃇ⫟듌㺁룄˖賔ᛐ邌᪓溹"
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = r5 + r4
            java.lang.Object[] r4 = new java.lang.Object[r2]
            BuildConfig((java.lang.String) r7, (int) r5, (java.lang.Object[]) r4)
            r4 = r4[r3]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.Object[] r5 = new java.lang.Object[r2]
            java.lang.String r0 = r0.getMessage()
            r5[r3] = r0
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch:{ all -> 0x00b6 }
            r7[r1] = r5     // Catch:{ all -> 0x00b6 }
            r7[r2] = r4     // Catch:{ all -> 0x00b6 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00b6 }
            r7[r3] = r4     // Catch:{ all -> 0x00b6 }
            java.lang.String r4 = ""
            int r4 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x00b6 }
            int r4 = r4 + 41
            int r5 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x00b6 }
            int r5 = r5 + 10024
            float r8 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x00b6 }
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x00b6 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x00b6 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x00b6 }
            java.lang.String r5 = "values"
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch:{ all -> 0x00b6 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x00b6 }
            r0[r3] = r6     // Catch:{ all -> 0x00b6 }
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r0[r2] = r3     // Catch:{ all -> 0x00b6 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r0[r1] = r2     // Catch:{ all -> 0x00b6 }
            java.lang.reflect.Method r0 = r4.getMethod(r5, r0)     // Catch:{ all -> 0x00b6 }
            r0.invoke(r9, r7)     // Catch:{ all -> 0x00b6 }
        L_0x00ac:
            int r0 = values
            int r0 = r0 + 101
            int r2 = r0 % 128
            BuildConfig = r2
            int r0 = r0 % r1
            return r9
        L_0x00b6:
            r9 = move-exception
            java.lang.Throwable r0 = r9.getCause()
            if (r0 == 0) goto L_0x00be
            throw r0
        L_0x00be:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.values(java.io.File):java.lang.String[]");
    }

    @RequiresApi
    @Nullable
    private static Signature[] CancelReason(PackageInfo packageInfo) {
        boolean z10 = false;
        if (packageInfo != null) {
            int i10 = BuildConfig + 119;
            values = i10 % 128;
            if (i10 % 2 == 0) {
                z10 = true;
            }
            if (!z10) {
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo != null) {
                    if (!signingInfo.hasMultipleSigners()) {
                        return packageInfo.signingInfo.getSigningCertificateHistory();
                    }
                    int i11 = BuildConfig + 15;
                    values = i11 % 128;
                    int i12 = i11 % 2;
                    return packageInfo.signingInfo.getApkContentsSigners();
                }
            } else {
                SigningInfo signingInfo2 = packageInfo.signingInfo;
                throw null;
            }
        }
        int i13 = BuildConfig + 51;
        values = i13 % 128;
        int i14 = i13 % 2;
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.lang.String[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String[] values(java.security.cert.Certificate r12) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateEncodingException {
        /*
            java.lang.String r0 = ""
            boolean r1 = r12 instanceof java.security.cert.X509Certificate
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x000a
            r1 = 1
            goto L_0x000b
        L_0x000a:
            r1 = 0
        L_0x000b:
            r4 = 0
            r5 = 2
            if (r1 == r2) goto L_0x0102
            r1 = r12
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1     // Catch:{ Exception -> 0x0097 }
            java.lang.String r1 = r1.getSigAlgName()     // Catch:{ Exception -> 0x0097 }
            java.lang.String r6 = r1.toLowerCase()     // Catch:{ Exception -> 0x0097 }
            java.lang.String r7 = "ꞥ塼堨壯"
            r8 = 65479(0xffc7, float:9.1756E-41)
            int r9 = android.text.TextUtils.getOffsetAfter(r0, r3)     // Catch:{ Exception -> 0x0097 }
            int r8 = r8 - r9
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x0097 }
            BuildConfig((java.lang.String) r7, (int) r8, (java.lang.Object[]) r9)     // Catch:{ Exception -> 0x0097 }
            r7 = r9[r3]     // Catch:{ Exception -> 0x0097 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0097 }
            java.lang.String r7 = r7.intern()     // Catch:{ Exception -> 0x0097 }
            java.lang.String[] r6 = r6.split(r7)     // Catch:{ Exception -> 0x0097 }
            r6 = r6[r3]     // Catch:{ Exception -> 0x0097 }
            java.lang.String r6 = r6.toUpperCase()     // Catch:{ Exception -> 0x0097 }
            java.security.MessageDigest r6 = java.security.MessageDigest.getInstance(r6)     // Catch:{ Exception -> 0x0097 }
            byte[] r12 = r12.getEncoded()     // Catch:{ Exception -> 0x0097 }
            byte[] r12 = r6.digest(r12)     // Catch:{ Exception -> 0x0097 }
            java.lang.String[] r6 = new java.lang.String[r5]     // Catch:{ Exception -> 0x0097 }
            r6[r3] = r1     // Catch:{ Exception -> 0x0097 }
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ all -> 0x008e }
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x008e }
            r1[r2] = r7     // Catch:{ all -> 0x008e }
            r1[r3] = r12     // Catch:{ all -> 0x008e }
            int r12 = android.text.TextUtils.indexOf(r0, r0, r3)     // Catch:{ all -> 0x008e }
            int r12 = r12 + 59
            int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x008e }
            int r7 = r7 >> 16
            int r7 = 10129 - r7
            int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x008e }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x008e }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r7, r8)     // Catch:{ all -> 0x008e }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x008e }
            java.lang.String r7 = "valueOf"
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x008e }
            java.lang.Class<byte[]> r9 = byte[].class
            r8[r3] = r9     // Catch:{ all -> 0x008e }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x008e }
            r8[r2] = r9     // Catch:{ all -> 0x008e }
            java.lang.reflect.Method r12 = r12.getMethod(r7, r8)     // Catch:{ all -> 0x008e }
            java.lang.Object r12 = r12.invoke(r4, r1)     // Catch:{ all -> 0x008e }
            r6[r2] = r12     // Catch:{ Exception -> 0x0097 }
            int r12 = values
            int r12 = r12 + 87
            int r0 = r12 % 128
            BuildConfig = r0
            int r12 = r12 % r5
            return r6
        L_0x008e:
            r12 = move-exception
            java.lang.Throwable r1 = r12.getCause()     // Catch:{ Exception -> 0x0097 }
            if (r1 == 0) goto L_0x0096
            throw r1     // Catch:{ Exception -> 0x0097 }
        L_0x0096:
            throw r12     // Catch:{ Exception -> 0x0097 }
        L_0x0097:
            r12 = move-exception
            r1 = 57503(0xe09f, float:8.0579E-41)
            int r6 = android.view.View.resolveSize(r3, r3)
            int r1 = r1 - r6
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r7 = "ꞗ䜿暞٠◜쓩菣ꍏ䈫懄Ť⃉쾭軦깁䴩沕౱⯙쫹觾ꥎ䠆瞝ᝰ㛘햰铦둀又犿ሩㇼ텆龨뽯廗綰ᵇ㳱?הּ骋먢姛碵᠓߻✃외蔪꓈"
            BuildConfig((java.lang.String) r7, (int) r1, (java.lang.Object[]) r6)
            r1 = r6[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r12 = r12.getMessage()
            r6[r3] = r12
            r12 = 3
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ all -> 0x00f9 }
            r7[r5] = r6     // Catch:{ all -> 0x00f9 }
            r7[r2] = r1     // Catch:{ all -> 0x00f9 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00f9 }
            r7[r3] = r1     // Catch:{ all -> 0x00f9 }
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00f9 }
            int r1 = r1 >> 16
            int r1 = r1 + 41
            long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x00f9 }
            r10 = 0
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r6 = r6 + 10025
            int r0 = android.os.Process.getGidForName(r0)     // Catch:{ all -> 0x00f9 }
            int r0 = 12277 - r0
            char r0 = (char) r0     // Catch:{ all -> 0x00f9 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r1, r6, r0)     // Catch:{ all -> 0x00f9 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00f9 }
            java.lang.String r1 = "values"
            java.lang.Class[] r12 = new java.lang.Class[r12]     // Catch:{ all -> 0x00f9 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x00f9 }
            r12[r3] = r6     // Catch:{ all -> 0x00f9 }
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r12[r2] = r3     // Catch:{ all -> 0x00f9 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r12[r5] = r2     // Catch:{ all -> 0x00f9 }
            java.lang.reflect.Method r12 = r0.getMethod(r1, r12)     // Catch:{ all -> 0x00f9 }
            r12.invoke(r4, r7)     // Catch:{ all -> 0x00f9 }
            return r4
        L_0x00f9:
            r12 = move-exception
            java.lang.Throwable r0 = r12.getCause()
            if (r0 == 0) goto L_0x0101
            throw r0
        L_0x0101:
            throw r12
        L_0x0102:
            int r12 = BuildConfig
            int r12 = r12 + 115
            int r0 = r12 % 128
            values = r0
            int r12 = r12 % r5
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.getReason.values(java.security.cert.Certificate):java.lang.String[]");
    }

    private static void values(char c10, int i10, int i11, Object[] objArr) {
        String str;
        synchronized (cancelWorkContinuation.BuildConfig) {
            char[] cArr = new char[i11];
            cancelWorkContinuation.values = 0;
            while (true) {
                int i12 = cancelWorkContinuation.values;
                if (i12 < i11) {
                    cArr[i12] = (char) ((int) ((((long) valueOf[i10 + i12]) ^ (((long) i12) * CancelReason)) ^ ((long) c10)));
                    cancelWorkContinuation.values = i12 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        objArr[0] = str;
    }
}
