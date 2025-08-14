package we;

import android.text.format.DateFormat;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpsrv.SignUpInfo;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.VectorRegionDescription;
import java.util.Date;
import java.util.Locale;
import le.k0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class j1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final j1 f28696a = new j1();

    private j1() {
    }

    public static /* synthetic */ void b(j1 j1Var, String str, String str2, String str3, boolean z10, String str4, boolean z11, Date date, Long l10, String str5, int i10, Object obj) {
        int i11 = i10;
        j1Var.a(str, str2, str3, z10, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? true : z11, (i11 & 64) != 0 ? null : date, (i11 & 128) != 0 ? null : l10, (i11 & 256) != 0 ? null : str5);
    }

    private final SignUpInfo c(String str, String str2, String str3, boolean z10, String str4, Date date, Long l10, String str5) {
        boolean z11;
        SignUpInfo signUpInfo = new SignUpInfo();
        signUpInfo.setUserId(str);
        signUpInfo.setPassword(str2);
        signUpInfo.setEmail(str3);
        String c10 = MfRAMService.R1().q2().c();
        Locale locale = Locale.ROOT;
        signUpInfo.setCountryCode(c10.toUpperCase(locale));
        if (date != null) {
            signUpInfo.setDateOfBirthDay(Long.parseLong(p1.B(DateFormat.format("dd", date))));
            signUpInfo.setDateOfBirthMonth(Long.parseLong(p1.B(DateFormat.format("MM", date))));
            signUpInfo.setDateOfBirthYear(Long.parseLong(p1.B(DateFormat.format("yyyy", date))));
        }
        if (l10 != null) {
            signUpInfo.setNationalDocumentType(l10.longValue());
        }
        if (str5 != null) {
            signUpInfo.setNationalDocument(str5);
        }
        k0 u22 = MfRAMService.R1().u2();
        if (u22 != null) {
            signUpInfo.setStateCode(s.C0(u22.a(), q.f39874p0.c().j0()).toUpperCase(locale));
        }
        if (signUpInfo.getStateCode().length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            VectorRegionDescription regions = Translation.regions(signUpInfo.getCountryCode());
            if (regions.size() == 1) {
                signUpInfo.setStateCode(regions.get(0).getRegionCode());
            }
        }
        signUpInfo.setSubcribeToOffers(z10);
        signUpInfo.setPromoCode(str4);
        return signUpInfo;
    }

    public final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10, @NotNull String str4, boolean z11, Date date, Long l10, String str5) {
        boolean z12 = z11;
        MfRAMService.R1().h1(c(str, str2, str3, z10, str4, date, l10, str5), z11);
    }
}
