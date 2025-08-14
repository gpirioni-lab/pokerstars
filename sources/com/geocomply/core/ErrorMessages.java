package com.geocomply.core;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.logging.type.LogSeverity;

public final class ErrorMessages {
    private static int CancelReason = 0;
    public static SparseArray<String[]> DEFAULT_ERROR_MESSAGES = null;
    public static long getCode = 0;
    private static int valueOf = 1;
    public static long values;

    static {
        char c10;
        values();
        Object[] objArr = new Object[1];
        BuildConfig("객", (ViewConfiguration.getScrollBarSize() >> 8) + 21031, objArr);
        String intern = ((String) objArr[0]).intern();
        SparseArray<String[]> sparseArray = new SparseArray<>();
        DEFAULT_ERROR_MESSAGES = sparseArray;
        Object[] objArr2 = new Object[1];
        BuildConfig("걸„듲ू鴩ᆙ竒캠䌌", Process.getGidForName("") + 35934, objArr2);
        sparseArray.append(LogSeverity.CRITICAL_VALUE, new String[]{((String) objArr2[0]).intern(), intern});
        SparseArray<String[]> sparseArray2 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr3 = new Object[1];
        BuildConfig("걣즱柫鶝㮏処쿺旺菛㧃圧쵼欪脕㼉啾業蝏㵍媾", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 26098, objArr3);
        sparseArray2.append(602, new String[]{((String) objArr3[0]).intern(), intern});
        SparseArray<String[]> sparseArray3 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr4 = new Object[1];
        getCode("柠枳?ꇛ۠କ惘煽龭꧴示韃뇎愕迪륓槠蜨腿?凇뽍", ViewConfiguration.getKeyRepeatTimeout() >> 16, objArr4);
        sparseArray3.append(603, new String[]{((String) objArr4[0]).intern(), intern});
        SparseArray<String[]> sparseArray4 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr5 = new Object[1];
        getCode("ࡱ࠲鰾ᨯ㈇䡼鐞䀩豱堚蒩ﻓ僴벖웾棝", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), objArr5);
        sparseArray4.append(604, new String[]{((String) objArr5[0]).intern(), intern});
        SparseArray<String[]> sparseArray5 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr6 = new Object[1];
        getCode("ㅢㄱь稩擢똯颚채줾爗邱쐇섒橿裵??抧耝퓘토媊렳", ViewConfiguration.getTapTimeout() >> 16, objArr6);
        sparseArray5.append(605, new String[]{((String) objArr6[0]).intern(), intern});
        SparseArray<String[]> sparseArray6 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr7 = new Object[1];
        getCode("鋈銁匮ⵊ拮줐麌덯檌╵隶뭶拴㴝軩ꌛ竞㗟蘇ꮦ爎෫븨鏃䩡ֈ", ViewConfiguration.getMaximumFlingVelocity() >> 16, objArr7);
        sparseArray6.append(606, new String[]{((String) objArr7[0]).intern(), intern});
        SparseArray<String[]> sparseArray7 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr8 = new Object[1];
        getCode("蘮虻䩂㐦撆ﰻ飳虐繲㰘郕踏瘗③袇阱湶ⲣ聦黄曫ᒆ롆ꚥ床᳹뀹꺸嚰Ӌꧧ", -1 - Process.getGidForName(""), objArr8);
        sparseArray7.append(607, new String[]{((String) objArr8[0]).intern(), intern});
        SparseArray<String[]> sparseArray8 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr9 = new Object[1];
        getCode("邡郭釹ኛ냵쪎棧駛슓悙膡ﺌ?碼襠툊灳녕칋", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, objArr9);
        sparseArray8.append(608, new String[]{((String) objArr9[0]).intern(), intern});
        SparseArray<String[]> sparseArray9 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr10 = new Object[1];
        BuildConfig("걤瘝ƕ꣹ệꔣ챜᭶ꉇ쥘឴뺖엻沯믂숴椟끿?晒", TextUtils.getTrimmedLength("") + 22247, objArr10);
        sparseArray9.append(609, new String[]{((String) objArr10[0]).intern(), intern});
        SparseArray<String[]> sparseArray10 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr11 = new Object[1];
        BuildConfig("걬☔룏㋖蕪ἡ釵殱︀烐쪄崮휳ꧽ⎢똟ࣘ芇ᕻ", (ViewConfiguration.getJumpTapTimeout() >> 16) + 35401, objArr11);
        sparseArray10.append(610, new String[]{((String) objArr11[0]).intern(), intern});
        SparseArray<String[]> sparseArray11 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr12 = new Object[1];
        BuildConfig("걢梔◚뽨箴ヴ촠詅䝟Ζ?锢剽溿⮙봆穪㚷蠵䔘ɖ?鯮倢浽⦰ꏐ砟㔭軰䬵\b?馒囝ጫ⠼ꆋ结㬎販䧸ٴ쌆顕哙ᇔ⸢Ꞵ粎㧋덕", 50377 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr12);
        sparseArray11.append(611, new String[]{((String) objArr12[0]).intern(), intern});
        SparseArray<String[]> sparseArray12 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr13 = new Object[1];
        BuildConfig("걪軕쮖☶ş揢帒뢬鯇킲㌘涺䢛꭮薏썀㷸᠌窿唠", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8861, objArr13);
        sparseArray12.append(614, new String[]{((String) objArr13[0]).intern(), intern});
        SparseArray<String[]> sparseArray13 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr14 = new Object[1];
        BuildConfig("걽鞷?᾽䎸螥쮤྽玺랴ﮨ㿸掷Ʇ⿼Ꮊ垰鮢?ε䞣讣", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 15359, objArr14);
        sparseArray13.append(615, new String[]{((String) objArr14[0]).intern(), intern});
        SparseArray<String[]> sparseArray14 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr15 = new Object[1];
        getCode("≊∍靰䋯릪뺔쏓?齂뛳쮼퉶蜮껲폤쩡迲ꘑ?슃럜鸾﫬뾨陇Ꞁ辞", Color.argb(0, 0, 0, 0), objArr15);
        sparseArray14.append(616, new String[]{((String) objArr15[0]).intern(), intern});
        SparseArray<String[]> sparseArray15 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr16 = new Object[1];
        getCode("擉撍?꒞궱Ɲ凓篪鲂겦妭玸铸듇䆹殑賐밐䥖挫萇萴煱嬃뱧豌礘匕둝", ViewConfiguration.getFadingEdgeLength() >> 16, objArr16);
        sparseArray15.append(617, new String[]{((String) objArr16[0]).intern(), intern});
        SparseArray<String[]> sparseArray16 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr17 = new Object[1];
        getCode("쐵쑥䙿㠙ꭰ튽圅꣚㰽〄弢ꂏ㐀⡂䝦뢺ⰹ₄俜끪Ⓟᢜ矤衭Გკ羌耽ᒪࣰ昚駗", Color.red(0), objArr17);
        sparseArray16.append(618, new String[]{((String) objArr17[0]).intern(), intern});
        SparseArray<String[]> sparseArray17 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr18 = new Object[1];
        getCode("废廌蔢ﭜ㷉粵솼ۙꛃ즀຃꺫퇙ᚲ뚉?Ṋ빑?♹蘸펗⸶踜쮫", KeyEvent.keyCodeFromString(""), objArr18);
        sparseArray17.append(630, new String[]{((String) objArr18[0]).intern(), intern});
        SparseArray<String[]> sparseArray18 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr19 = new Object[1];
        getCode("臐膙歹ᔝﮕ誾ߥ禗ᴹྉ燥Ռឝ構කὭ感㖽✁큩奫㶋⼭?兓◢㛳쇜䢭ⰿ", View.getDefaultSize(0, 0), objArr19);
        sparseArray18.append(631, new String[]{((String) objArr19[0]).intern(), intern});
        SparseArray<String[]> sparseArray19 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr20 = new Object[1];
        getCode("闽閿띵줓楕ꦁ锴폺涡섨鴆?旅?蕘쎜綥톓趰쭤甼떍䵑", MotionEvent.axisFromString("") + 1, objArr20);
        sparseArray19.append(632, new String[]{((String) objArr20[0]).intern(), intern});
        SparseArray<String[]> sparseArray20 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr21 = new Object[1];
        getCode("ꭺꬻ୒甶ꓟ矺墯ඖ匽紉傇֜孎敧䢛᷺䍭涤䁳ᔟ䮯喈砛⴫珀巴瀣╞篆䗭", Color.blue(0), objArr21);
        sparseArray20.append(633, new String[]{((String) objArr21[0]).intern(), intern});
        SparseArray<String[]> sparseArray21 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr22 = new Object[1];
        BuildConfig("걤莘⏝ጭ䌃덫튀˭狆ꈶ鉉쉛ㆹ憈凨臒", 12251 - Drawable.resolveOpacity(0, 0), objArr22);
        sparseArray21.append(635, new String[]{((String) objArr22[0]).intern(), intern});
        SparseArray<String[]> sparseArray22 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr23 = new Object[1];
        BuildConfig("걽?䬲抰ᨦ蘦ㆩ뷧⤬啓삅䳝摐韝ϐ輂㭘Ꚅ틅幠즥痼浱飢ӯ뀫㱿꿮?䜂纔ᘙ艇෈", 29629 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr23);
        sparseArray22.append(637, new String[]{((String) objArr23[0]).intern(), intern});
        SparseArray<String[]> sparseArray23 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr24 = new Object[1];
        getCode("휄흆올롊跞᧒熿掩⽘끱禍毠✼ꡖ懊珙㼎ꃃ椻笷㟗飯儅䌂྿郞奬䭛ހ裶䂽劮ṽ腠䢆媁ᘠ賂", TextUtils.indexOf("", "", 0), objArr24);
        sparseArray23.append(638, new String[]{((String) objArr24[0]).intern(), intern});
        SparseArray<String[]> sparseArray24 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr25 = new Object[1];
        getCode("ᙀᘒ秢ލ㘴쩁醒྾숨駚ៜ?膱﹕Ἁ틋褚✦녯", View.resolveSizeAndState(0, 0, 0), objArr25);
        sparseArray24.append(639, new String[]{((String) objArr25[0]).intern(), intern});
        SparseArray<String[]> sparseArray25 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr26 = new Object[1];
        BuildConfig("걤탠唝?廍썫䞛쑸䥽췛爲箧", 31908 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr26);
        sparseArray25.append(640, new String[]{((String) objArr26[0]).intern(), intern});
        SparseArray<String[]> sparseArray26 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr27 = new Object[1];
        BuildConfig("걾?䆮좊瞜ﻫ斫ᯜ舧ळ뀓㼌꘰⵪呁쌝䩈羹淆", 30450 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), objArr27);
        sparseArray26.append(643, new String[]{((String) objArr27[0]).intern(), intern});
        SparseArray<String[]> sparseArray27 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr28 = new Object[1];
        getCode("⼭⽨뿎솪䯎㸅랽䑲흫즙뿒䰰?퇵꟞吞윦?꼫峠쾭霔擘齡沊ﾮ蚯略", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), objArr28);
        sparseArray27.append(644, new String[]{((String) objArr28[0]).intern(), intern});
        SparseArray<String[]> sparseArray28 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr29 = new Object[1];
        getCode("籚簓ᯯ斋읛顇㬹萞涴㌃豥症⬟鑋紞⎤視鲔䔢ᯏ슺ꓳ䵏Ꮵ쫎계唵ਞ팙딋峭Ȝ?뵣⒋", KeyEvent.getMaxKeyCode() >> 16, objArr29);
        sparseArray28.append(645, new String[]{((String) objArr29[0]).intern(), intern});
        SparseArray<String[]> sparseArray29 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr30 = new Object[1];
        BuildConfig("걺㧄蝴沒都䀊ⷩ뭿瑂쇰꽉㒝舥栘䌏⢸뛟᱘眘?ꫦは鷡欖廌␧놽἟犕", 38299 - ExpandableListView.getPackedPositionGroup(0), objArr30);
        sparseArray29.append(646, new String[]{((String) objArr30[0]).intern(), intern});
        SparseArray<String[]> sparseArray30 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr31 = new Object[1];
        BuildConfig("걵㽫詷ᔬ獿?ꤕ㐐蜽ሷﵴ䣀?ꚗ㇧鳰濿犯䖈킔ꎮ໱", 37643 - KeyEvent.normalizeMetaState(0), objArr31);
        sparseArray30.append(650, new String[]{((String) objArr31[0]).intern(), intern});
        SparseArray<String[]> sparseArray31 = DEFAULT_ERROR_MESSAGES;
        Object[] objArr32 = new Object[1];
        BuildConfig("걤ꙺ렩닧蒥齙鄟ﶢ쩸?훮⢥⍃㔖࿄Ǆᑮ湸怽竲䲤䝛夑厜ꖴ롪뉚葸黳邫ﴟ즁?혾⡻⋒㒩ཀྵĖᯍ涄怈穰䰵䛳墰卮ꔕ뿍뇀葬鹷逺ﲨ줁쏔햚⠊∋㐻໭æ᭽洘柞秂䱆䘃堥勬꒤뽫넇讚鶍遅ﰽ좧썮한", (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 2616, objArr32);
        sparseArray31.append(651, new String[]{((String) objArr32[0]).intern(), intern});
        int i10 = CancelReason + 35;
        valueOf = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = '2';
        } else {
            c10 = 27;
        }
        if (c10 == '2') {
            try {
                throw null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.core.ErrorMessages.BuildConfig(java.lang.String, int, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.geocomply.internal.OneTimeWorkRequest.values
            monitor-enter(r0)
            long r1 = values     // Catch:{ all -> 0x0046 }
            char[] r8 = com.geocomply.internal.OneTimeWorkRequest.CancelReason(r1, r8, r9)     // Catch:{ all -> 0x0046 }
            r9 = 4
            com.geocomply.internal.OneTimeWorkRequest.getCode = r9     // Catch:{ all -> 0x0046 }
        L_0x0014:
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            if (r1 >= r2) goto L_0x003a
            int r1 = r1 + -4
            com.geocomply.internal.OneTimeWorkRequest.CancelReason = r1     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            char r2 = r8[r1]     // Catch:{ all -> 0x0046 }
            int r3 = r1 % 4
            char r3 = r8[r3]     // Catch:{ all -> 0x0046 }
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x0046 }
            int r4 = com.geocomply.internal.OneTimeWorkRequest.CancelReason     // Catch:{ all -> 0x0046 }
            long r4 = (long) r4     // Catch:{ all -> 0x0046 }
            long r6 = values     // Catch:{ all -> 0x0046 }
            long r4 = r4 * r6
            long r2 = r2 ^ r4
            int r3 = (int) r2     // Catch:{ all -> 0x0046 }
            char r2 = (char) r3     // Catch:{ all -> 0x0046 }
            r8[r1] = r2     // Catch:{ all -> 0x0046 }
            int r1 = com.geocomply.internal.OneTimeWorkRequest.getCode     // Catch:{ all -> 0x0046 }
            int r1 = r1 + 1
            com.geocomply.internal.OneTimeWorkRequest.getCode = r1     // Catch:{ all -> 0x0046 }
            goto L_0x0014
        L_0x003a:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0046 }
            int r2 = r8.length     // Catch:{ all -> 0x0046 }
            int r2 = r2 - r9
            r1.<init>(r8, r9, r2)     // Catch:{ all -> 0x0046 }
            monitor-exit(r0)     // Catch:{ all -> 0x0046 }
            r8 = 0
            r10[r8] = r1
            return
        L_0x0046:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.core.ErrorMessages.getCode(java.lang.String, int, java.lang.Object[]):void");
    }

    static void values() {
        getCode = -6506739397125624787L;
        values = -4922746066059100662L;
    }
}
