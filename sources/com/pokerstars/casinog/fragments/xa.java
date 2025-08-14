package com.pokerstars.casinog.fragments;

import android.text.TextUtils;
import android.text.style.CharacterStyle;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.g0;
import we.p1;

public interface xa {

    public static final class a {
        public static List<Long> a(@NotNull xa xaVar, String str, @NotNull e1 e1Var, long j10, long j11) {
            String[] b32;
            boolean z10;
            if (str == null || (b32 = MfLobbyService.n1().b3(str)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(b32.length);
            for (String bigDecimal : b32) {
                arrayList.add(Long.valueOf(new BigDecimal(bigDecimal).scaleByPowerOfTen(e1Var.getPow()).longValue()));
            }
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            for (Object next : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                long longValue = ((Number) next).longValue();
                if (1 + j10 > longValue || longValue >= j11) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    arrayList2.add(next);
                }
                i10 = i11;
            }
            SortedSet S = y.S(arrayList2);
            if (!S.isEmpty()) {
                if (j10 < ((Number) S.first()).longValue()) {
                    S.add(Long.valueOf(j10));
                }
                if (((Number) S.last()).longValue() < j11) {
                    S.add(Long.valueOf(j11));
                }
            }
            return z.T0(S);
        }

        @NotNull
        public static JsonObject b(@NotNull xa xaVar, String str) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("d", "sn.branded.filter");
            jsonObject.addProperty("uuid", "action-sn-show");
            jsonObject.addProperty("category_id", str);
            jsonObject.addProperty("mode", y6.b.ADAPT.f31848id);
            return jsonObject;
        }

        @NotNull
        public static CharSequence c(@NotNull xa xaVar, @NotNull String str, long j10, @NotNull e1 e1Var, @NotNull JsonObject jsonObject, boolean z10) {
            CharSequence charSequence;
            JsonObject jsonObject2 = jsonObject;
            String r10 = z2.r("TXTCLI_Freeroll", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            d dVar = d.f30691a;
            CharSequence d10 = p1.d(r10, dVar.b0(w1.u(jsonObject2, "label")));
            Set<CharacterStyle> b02 = dVar.b0(w1.u(jsonObject2, "secondaryLabel"));
            Set<CharacterStyle> b03 = dVar.b0(w1.u(jsonObject2, "integers"));
            Set<CharacterStyle> b04 = dVar.b0(w1.u(jsonObject2, "decimals"));
            CharSequence[] charSequenceArr = new CharSequence[2];
            if (g0.F()) {
                String r11 = z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                charSequence = p1.d(r11 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, b02);
            } else {
                charSequence = "";
            }
            charSequenceArr[0] = charSequence;
            if (j10 != 0 || z10) {
                d10 = f1.k(f1.f31151a, j10, e1Var, 2, 1, b03, b04, (q) null, false, 192, (Object) null);
            }
            charSequenceArr[1] = d10;
            return TextUtils.concat(charSequenceArr);
        }

        public static /* synthetic */ CharSequence d(xa xaVar, String str, long j10, e1 e1Var, JsonObject jsonObject, boolean z10, int i10, Object obj) {
            if (obj == null) {
                return xaVar.q(str, j10, e1Var, jsonObject, (i10 & 16) != 0 ? false : z10);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValueText");
        }
    }

    @NotNull
    CharSequence q(@NotNull String str, long j10, @NotNull e1 e1Var, @NotNull JsonObject jsonObject, boolean z10);
}
