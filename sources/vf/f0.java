package vf;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.VectorInt64;
import com.pokerstars.mppoker.VectorString;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.p1;

public final class f0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f0 f40194a = new f0();

    /* renamed from: b  reason: collision with root package name */
    private static final NumberFormat f40195b = NumberFormat.getIntegerInstance();

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40196a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f40197b;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r3 = 2
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f40196a = r0
                com.pokerstars.mpsrv.PYRLicense[] r0 = com.pokerstars.mpsrv.PYRLicense.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRLicense r2 = com.pokerstars.mpsrv.PYRLicense.PYRL_FR     // Catch:{ NoSuchFieldError -> 0x002a }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                f40197b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.f0.a.<clinit>():void");
        }
    }

    private f0() {
    }

    private final CharSequence a(String str, CharSequence charSequence, JsonObject jsonObject) {
        boolean z10;
        boolean z11;
        StringBuilder sb2;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (charSequence == null || charSequence.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                Set<CharacterStyle> b02 = d.f30691a.b0(w1.u(jsonObject, "label"));
                boolean I = w1.I(jsonObject.get("twoLines"), false);
                if (I) {
                    sb2.append(str);
                    str = " \n";
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                }
                sb2.append(str);
                SpannableString d10 = p1.d(sb2.toString(), b02);
                if (I) {
                    return TextUtils.concat(new CharSequence[]{d10, charSequence});
                }
                return TextUtils.concat(new CharSequence[]{charSequence, d10});
            }
        }
        return null;
    }

    public static /* synthetic */ CharSequence f(f0 f0Var, PKRGameItemType pKRGameItemType, long j10, long j11, long j12, long j13, String str, long j14, VectorString vectorString, long j15, JsonObject jsonObject, int i10, int i11, Object obj) {
        return f0Var.e(pKRGameItemType, j10, j11, j12, j13, str, j14, vectorString, j15, jsonObject, (i11 & 1024) != 0 ? 1 : i10);
    }

    public static /* synthetic */ CharSequence m(f0 f0Var, VectorInt64 vectorInt64, String str, JsonObject jsonObject, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return f0Var.k(vectorInt64, str, jsonObject, z10);
    }

    private final CharSequence n(JsonObject jsonObject) {
        Set<CharacterStyle> b02 = d.f30691a.b0(w1.u(jsonObject, "integers"));
        SpannableString spannableString = new SpannableString(" / ");
        p1.e(b02, spannableString, 0, spannableString.length());
        return spannableString;
    }

    private final boolean p(PKRGameItemType pKRGameItemType) {
        int i10 = a.f40196a[pKRGameItemType.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    private final boolean q(long j10) {
        return e0.f40137a.y((int) j10).contains("ticketorbuyin");
    }

    private final boolean r(PKRGameItemType pKRGameItemType) {
        return !p(pKRGameItemType);
    }

    @NotNull
    public final CharSequence b(long j10, @NotNull e1 e1Var, int i10, @NotNull JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject;
        d dVar = d.f30691a;
        return f1.k(f1.f31151a, j10, e1Var, 2, i10, dVar.b0(w1.u(jsonObject2, "integers")), dVar.b0(w1.u(jsonObject2, "decimals")), (q) null, false, 192, (Object) null);
    }

    public final CharSequence c(long j10, @NotNull VectorInt64 vectorInt64, @NotNull String str, @NotNull JsonObject jsonObject) {
        String str2;
        int i10;
        JsonObject jsonObject2 = jsonObject;
        CharSequence charSequence = null;
        int i11 = (0 > j10 ? 1 : (0 == j10 ? 0 : -1));
        if (i11 < 0) {
            str2 = z2.r("TXTCLI_Ante", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str2 = null;
        }
        e1 a10 = e1.Companion.a(str);
        if (a10.isReal()) {
            i10 = 0;
        } else {
            i10 = 2;
        }
        if (!vectorInt64.isEmpty()) {
            CharSequence b10 = b(((Number) z.h0(vectorInt64)).longValue(), a10, i10, jsonObject);
            if (vectorInt64.size() > 1) {
                Set<CharacterStyle> b02 = d.f30691a.b0(w1.u(jsonObject2, "integers"));
                charSequence = TextUtils.concat(new CharSequence[]{b10, p1.d(" ‒ ", b02), b(((Number) z.t0(vectorInt64)).longValue(), a10, i10, jsonObject)});
            } else {
                charSequence = b10;
                return a(str2, charSequence, jsonObject2);
            }
        } else if (i11 < 0) {
            charSequence = b(j10, a10, i10, jsonObject);
        }
        return a(str2, charSequence, jsonObject2);
    }

    public final CharSequence d(long j10, @NotNull String str, @NotNull JsonObject jsonObject) {
        int i10;
        e1 a10 = e1.Companion.a(str);
        String r10 = z2.r("TXTMOB_Button_Blind", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        if (a10.isReal()) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        return a(r10, b(j10, a10, i10, jsonObject), jsonObject);
    }

    public final CharSequence e(@NotNull PKRGameItemType pKRGameItemType, long j10, long j11, long j12, long j13, @NotNull String str, long j14, @NotNull VectorString vectorString, long j15, @NotNull JsonObject jsonObject, int i10) {
        JsonObject jsonObject2 = jsonObject;
        Set<CharacterStyle> b02 = d.f30691a.b0(w1.u(jsonObject2, "integers"));
        boolean q10 = q(j15);
        e1 a10 = e1.Companion.a(str);
        boolean z10 = p(pKRGameItemType) && j10 != j11;
        boolean z11 = r(pKRGameItemType) && (vectorString.isEmpty() ^ true);
        boolean z12 = j13 + ((j14 > 0 ? 1 : (j14 == 0 ? 0 : -1)) > 0 ? j14 : j10) == 0;
        SpannableString spannableString = null;
        if (z11) {
            if (!z12 && !q10) {
                spannableString = p1.d("🎟️", b02);
            } else if (z12) {
                spannableString = p1.d("🎟️", b02);
            }
        }
        String r10 = z2.r("TXTCLI_Buy_In", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        long j16 = j10 + j13;
        ArrayList arrayList = new ArrayList();
        if (pKRGameItemType == PKRGameItemType.PKRIT_ProgressivePlus) {
            if (j12 > j16) {
                r10 = z2.r("TXTCLI_Value", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                j16 = j12;
            }
            arrayList.add(b(j16, a10, i10, jsonObject));
        } else if (spannableString != null) {
            if (0 < j10 && !q10) {
                arrayList.add(b(j16, a10, i10, jsonObject));
                arrayList.add(p1.d("+", b02));
            }
            arrayList.add(spannableString);
        } else if (0 < j10) {
            CharSequence b10 = b(j16, a10, i10, jsonObject);
            arrayList.add(b10);
            if (z10 && 0 < j11) {
                arrayList.add(p1.d("-", b02));
                CharSequence b11 = b(j11 + j13, a10, i10, jsonObject);
                if (a10.isReal() && s.R0(b11, b10.charAt(0), false)) {
                    b11 = b11.subSequence(1, b11.length());
                }
                arrayList.add(b11);
            }
        } else if (0 < j14) {
            arrayList.add(f1.p(f1.f31151a, j14, b02, false, 4, (Object) null));
        } else {
            arrayList.add(p1.d(z2.r("TXTCLI_Freeroll", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), b02));
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        return a(r10, TextUtils.concat((CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length)), jsonObject2);
    }

    @NotNull
    public final String g() {
        if (b2.h("withPPPKickOffPromoImages")) {
            return "TXTCLI_Kick_Off";
        }
        if (a.f40197b[MfRAMService.R1().w2().getLicense().ordinal()] == 1) {
            return "TXTCLI_La_Course";
        }
        return "TXTHHY_Grand_Tour";
    }

    public final CharSequence h(long j10, long j11, boolean z10, @NotNull JsonObject jsonObject) {
        String str;
        long j12 = j10;
        long j13 = j11;
        JsonObject jsonObject2 = jsonObject;
        Set<CharacterStyle> b02 = d.f30691a.b0(w1.u(jsonObject2, "integers"));
        String r10 = z2.r("TXTCLI_Players", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        if (j13 == 2) {
            str = z2.r("TXTMOB_Heads_Up", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            NumberFormat numberFormat = f40195b;
            String format = numberFormat.format(j13);
            if (z10) {
                boolean z11 = false;
                if (1 <= j12 && j12 < j13) {
                    z11 = true;
                }
                if (z11) {
                    str = numberFormat.format(j12) + " - " + format;
                }
            }
            str = format;
        }
        return a(r10, p1.d(str, b02), jsonObject2);
    }

    public final CharSequence i(long j10, @NotNull JsonObject jsonObject) {
        return j(f40195b.format(j10), jsonObject);
    }

    public final CharSequence j(@NotNull String str, @NotNull JsonObject jsonObject) {
        return a(z2.r("TXTCLI_Players", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), p1.d(str, d.f30691a.b0(w1.u(jsonObject, "integers"))), jsonObject);
    }

    public final CharSequence k(@NotNull VectorInt64 vectorInt64, @NotNull String str, @NotNull JsonObject jsonObject, boolean z10) {
        int i10;
        JsonObject jsonObject2 = jsonObject;
        ArrayList arrayList = new ArrayList();
        e1 a10 = e1.Companion.a(str);
        if (a10.isReal()) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        int i11 = 0;
        for (Object next : vectorInt64) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            f0 f0Var = f40194a;
            arrayList.add(f0Var.b(((Long) next).longValue(), a10, i10, jsonObject));
            if (i11 < vectorInt64.size() - 1) {
                arrayList.add(f0Var.n(jsonObject2));
            }
            i11 = i12;
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        CharSequence concat = TextUtils.concat((CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length));
        if (z10) {
            return a(z2.r("TXTCLI_Stakes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), concat, jsonObject2);
        }
        return concat;
    }

    public final CharSequence l(@NotNull List<String> list, @NotNull String str, @NotNull JsonObject jsonObject, boolean z10) {
        VectorInt64 vectorInt64 = new VectorInt64();
        for (String parseLong : list) {
            vectorInt64.add(Long.valueOf(Long.parseLong(parseLong)));
        }
        return k(vectorInt64, str, jsonObject, z10);
    }

    public final CharSequence o(long j10, long j11, @NotNull String str, @NotNull JsonObject jsonObject) {
        VectorInt64 vectorInt64 = new VectorInt64();
        vectorInt64.add(Long.valueOf(j10));
        vectorInt64.add(Long.valueOf(j11));
        return m(this, vectorInt64, str, jsonObject, false, 8, (Object) null);
    }

    public final CharSequence s(@NotNull GameItem gameItem, @NotNull String str, @NotNull JsonObject jsonObject) {
        if (gameItem.getIsButtonBlind()) {
            return d(gameItem.getHiBet(), str, jsonObject);
        }
        return k(gameItem.getBlinds(), str, jsonObject, true);
    }

    public final CharSequence t(@NotNull f fVar, @NotNull String str, @NotNull JsonObject jsonObject) {
        if (fVar.U()) {
            return d(fVar.q(), str, jsonObject);
        }
        return l(fVar.d(), str, jsonObject, true);
    }
}
