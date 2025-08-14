package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.google.android.gms.wallet.WalletConstants;
import com.pokerstars.casinog.fragments.i5;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import com.pokerstars.mpsrv.Translation;
import hf.i;
import hf.u0;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m f31354a = new m();

    private m() {
    }

    private final String b(String str, int i10, String str2) {
        if (!b2.k("loss-limit-patch", false, false, 4, (Object) null)) {
            return c(i10, str2);
        }
        String r10 = z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTCLI_The_daily_allowance_resets_eve_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r12 = z2.r("TXTCLI_If_you_have_any_questionsX_ple_ELL_13", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return k.f("\n                " + r10 + "\n                " + r11 + "\n                " + r12 + "\n                ");
    }

    private final PYRGeoLocationError d(int i10) {
        switch (i10) {
            case 312:
                return PYRGeoLocationError.PYRGLE_OutsideAllowedArea;
            case 313:
                return PYRGeoLocationError.PYRGLE_UnknownLocation;
            case 314:
                return PYRGeoLocationError.PYRGLE_ForbiddenSoftware;
            case 315:
                return PYRGeoLocationError.PYRGLE_Proxy;
            case 316:
                return PYRGeoLocationError.PYRGLE_InExclusionBoundary;
            default:
                return null;
        }
    }

    private final String e(String str, int i10, String str2) {
        if (!b2.k("loss-limit-patch", false, false, 4, (Object) null)) {
            return c(i10, str2);
        }
        String r10 = z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTCLI_You_have_already_exceeded_your_ELL_4", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r12 = z2.r("TXTCLI_This_means_you_may_no_longer_b_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r13 = z2.r("TXTCLI_The_allowance_resets_on_the_fi_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r14 = z2.r("TXTCLI_Please_note_that_it_takes_a_mi_ELL", "7", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        String r15 = z2.r("TXTCLI_If_you_have_any_questionsX_ple_ELL_4", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return k.f("\n                " + r10 + "\n                " + r11 + "\n                " + r12 + "\n                " + r13 + "\n                " + r14 + "\n                " + r15 + "\n                ");
    }

    /* access modifiers changed from: private */
    public static final void g() {
        i.j().g((Fragment) null, u0.I("sn.rmf"));
    }

    private final String h(String str, int i10, String str2) {
        if (!b2.k("loss-limit-patch", false, false, 4, (Object) null)) {
            return c(i10, str2);
        }
        String r10 = z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTCLI_The_weekly_allowance_resets_ea_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r12 = z2.r("TXTCLI_You_can_view_and_change_your_l_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r13 = z2.r("TXTCLI_If_you_have_any_questionsX_ple_ELL_13", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return k.f("\n                " + r10 + "\n                " + r11 + "\n                " + r12 + "\n                " + r13 + "\n                ");
    }

    public final String c(int i10, @NotNull String str) {
        boolean z10;
        String l10 = o9.n().l(i10);
        if (l10 == null || r.E(l10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return l10;
        }
        String valueOf = String.valueOf(i10);
        return Translation.translate("TXTCLI_Internal_Error_XN0_N1XX_Please_ELL", valueOf, "GAME-" + str);
    }

    public final String f(int i10, @NotNull String str, Fragment fragment) {
        boolean z10;
        i5 i02;
        if (i10 == 206) {
            return z2.r("TXTCLI_Your_PokerStars_account_has_be_ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (i10 == 210) {
            return z2.r("TXTCLI_Real_money_casino_games_are_no_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (i10 == 211) {
            String l10 = o9.n().l(i10);
            if (l10 == null || r.E(l10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            p1.l(l10, MfRAMService.R1().z1(""));
            return null;
        } else if (i10 == 300) {
            return z2.r("TXTCLI_Your_account_is_currently_unde_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            if (i10 == 301) {
                return z2.r("TXTMOB_Please_note_that_you_have_exha_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            switch (i10) {
                case 200:
                    return z2.r("TXTCLI_WeXre_sorryX_casino_games_are__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                case 201:
                    if (fragment != null) {
                        g3.f(fragment, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
                    }
                    i.H(new l());
                    return null;
                case 202:
                    return z2.r("TXTCLI_Real_money_casino_games_are_no_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                case 203:
                    return null;
                default:
                    switch (i10) {
                        case 309:
                            String r10 = z2.r("TXTCLI_You_reached_the_buy_in_limit_y_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r11 = z2.r("TXTMOB_If_you_wish_to_increase_this_l_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r12 = z2.r("TXTMOB_For_more_information_please_co_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            return k.f("\n     " + r10 + "\n\n     " + r11 + "\n\n     " + r12 + "\n     ");
                        case 310:
                            return z2.r("TXTCLI_Please_note_that_you_have_exha_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                        case 311:
                            String r13 = z2.r("TXTCLI_SorryX_we_have_been_unable_to__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r14 = z2.r("TXTCLI_For_more_information_please_vi_ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r15 = z2.r("TXTCLI_If_you_continue_to_receive_thi_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r16 = z2.r("TXTCLI_Under_New_Jersey_state_law_we__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r17 = z2.r("TXTCLI_We_have_detected_that_you_are__ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            return k.f("\n     " + r13 + "\n\n     " + r14 + "\n\n     " + r15 + "\n\n\n     " + r16 + "\n     " + r17 + "\n     ");
                        case 312:
                        case 313:
                        case 314:
                        case 315:
                            PYRGeoLocationError d10 = d(i10);
                            if (d10 == null || (i02 = i5.i0()) == null) {
                                return null;
                            }
                            i02.onGeoLocationError(d10, "");
                            return null;
                        case 316:
                            String r18 = z2.r("TXTCLI_Please_wait_while_we_verify_yo_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            String r19 = z2.r("TXTACL_Please_try_again_in_a_momentX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                            return k.f("\n     " + r18 + "\n     " + r19 + "\n     ");
                        case 317:
                            return b("TXTCLI_This_action_exceeds_your_daily_ELL", i10, str);
                        case 318:
                            return h("TXTCLI_This_action_exceeds_your_weekl_ELL", i10, str);
                        case 319:
                            return e("TXTCLI_This_action_exceeds_your_month_ELL", i10, str);
                        default:
                            switch (i10) {
                                case WalletConstants.ERROR_CODE_INVALID_PARAMETERS:
                                    String r20 = z2.r("TXTACL_Please_reduce_your_betX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                    return z2.r(k.f("\n    i18n.TXTACL_The_bet_amount_you_requested_e_ELL\n    " + r20 + "\n    "), (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                case WalletConstants.ERROR_CODE_MERCHANT_ACCOUNT_ERROR:
                                    return z2.r("TXTACL_The_minimum_bet_required_for_t_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                case WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED:
                                    return z2.r("TXTCLI_Your_account_has_been_randomly_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                default:
                                    return c(i10, str);
                            }
                    }
            }
        }
    }
}
