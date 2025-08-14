package we;

import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import we.i1;

public final class f0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f0 f28664a = new f0();

    private f0() {
    }

    private final void f(String str, boolean z10, String str2, boolean z11, boolean z12, boolean z13, String str3, List<? extends MessageBoxFragment.AlertScreenButton> list, String str4, String str5, String str6, Navigator.DialogPriority dialogPriority, Function0<Unit> function0) {
        o7 o7Var = new o7();
        o7.b bVar = new o7.b();
        bVar.t(z10);
        bVar.setTitle(str2);
        bVar.n(str);
        bVar.s(z12);
        bVar.setButtons(list);
        bVar.p(str3);
        bVar.k(z13);
        bVar.q(z11);
        bVar.m(true);
        bVar.o(function0);
        bVar.setAutoDismissOnLogout(true);
        bVar.setScreenName(str5);
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, o7Var.W0(bVar, str4), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class<? extends BaseActivityImpl>) null, (Object) null);
        presentationRequest.setPriority(dialogPriority);
        presentationRequest.setParentFragmentTag(str6);
        g3.w(presentationRequest);
    }

    static /* synthetic */ void g(f0 f0Var, String str, boolean z10, String str2, boolean z11, boolean z12, boolean z13, String str3, List list, String str4, String str5, String str6, Navigator.DialogPriority dialogPriority, Function0 function0, int i10, Object obj) {
        boolean z14;
        String str7;
        boolean z15;
        boolean z16;
        boolean z17;
        ArrayList arrayList;
        String str8;
        String str9;
        String str10;
        Navigator.DialogPriority dialogPriority2;
        Function0 function02;
        int i11 = i10;
        if ((i11 & 2) != 0) {
            z14 = false;
        } else {
            z14 = z10;
        }
        if ((i11 & 4) != 0) {
            str7 = "";
        } else {
            str7 = str2;
        }
        if ((i11 & 8) != 0) {
            z15 = false;
        } else {
            z15 = z11;
        }
        if ((i11 & 16) != 0) {
            z16 = true;
        } else {
            z16 = z12;
        }
        if ((i11 & 32) != 0) {
            z17 = true;
        } else {
            z17 = z13;
        }
        if ((i11 & 128) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = list;
        }
        if ((i11 & 256) != 0) {
            str8 = null;
        } else {
            str8 = str4;
        }
        if ((i11 & 512) != 0) {
            str9 = "";
        } else {
            str9 = str5;
        }
        if ((i11 & 1024) != 0) {
            str10 = null;
        } else {
            str10 = str6;
        }
        if ((i11 & 2048) != 0) {
            dialogPriority2 = Navigator.DialogPriority.REGULAR;
        } else {
            dialogPriority2 = dialogPriority;
        }
        if ((i11 & 4096) != 0) {
            function02 = null;
        } else {
            function02 = function0;
        }
        f0Var.f(str, z14, str7, z15, z16, z17, str3, arrayList, str8, str9, str10, dialogPriority2, function02);
    }

    public static /* synthetic */ void i(f0 f0Var, String str, String str2, MessageBoxFragment.AlertScreenButton alertScreenButton, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        f0Var.h(str, str2, alertScreenButton, str3);
    }

    public static /* synthetic */ void k(f0 f0Var, String str, boolean z10, String str2, boolean z11, boolean z12, String str3, String str4, Navigator.DialogPriority dialogPriority, int i10, Object obj) {
        boolean z13;
        String str5;
        boolean z14;
        boolean z15;
        Navigator.DialogPriority dialogPriority2;
        int i11 = i10;
        if ((i11 & 2) != 0) {
            z13 = false;
        } else {
            z13 = z10;
        }
        if ((i11 & 4) != 0) {
            str5 = "";
        } else {
            str5 = str2;
        }
        if ((i11 & 8) != 0) {
            z14 = true;
        } else {
            z14 = z11;
        }
        if ((i11 & 16) != 0) {
            z15 = false;
        } else {
            z15 = z12;
        }
        if ((i11 & 128) != 0) {
            dialogPriority2 = Navigator.DialogPriority.REGULAR;
        } else {
            dialogPriority2 = dialogPriority;
        }
        f0Var.j(str, z13, str5, z14, z15, str3, str4, dialogPriority2);
    }

    public static /* synthetic */ void m(f0 f0Var, String str, boolean z10, String str2, boolean z11, boolean z12, String str3, List list, int i10, Object obj) {
        f0Var.l(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? false : z12, str3, list);
    }

    public static /* synthetic */ void o(f0 f0Var, String str, String str2, List list, Function0 function0, boolean z10, String str3, int i10, Object obj) {
        String str4;
        String str5;
        ArrayList arrayList;
        Function0 function02;
        boolean z11;
        if ((i10 & 1) != 0) {
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i10 & 2) != 0) {
            str5 = z2.r("TXTMOB_In_order_to_change_this_inform_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str5 = str2;
        }
        if ((i10 & 4) != 0) {
            arrayList = r.f(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, (Runnable) null));
        } else {
            arrayList = list;
        }
        if ((i10 & 8) != 0) {
            function02 = null;
        } else {
            function02 = function0;
        }
        if ((i10 & 16) != 0) {
            z11 = true;
        } else {
            z11 = z10;
        }
        f0Var.n(str4, str5, arrayList, function02, z11, str3);
    }

    /* access modifiers changed from: private */
    public static final void q(i1.a aVar) {
        aVar.a();
    }

    /* access modifiers changed from: private */
    public static final void r(i1.a aVar) {
        aVar.b();
    }

    /* access modifiers changed from: private */
    public static final void t(i1.a aVar) {
        aVar.c();
    }

    /* access modifiers changed from: private */
    public static final void u(i1.a aVar) {
        aVar.a();
    }

    /* access modifiers changed from: private */
    public static final void v(i1.a aVar) {
        aVar.b();
    }

    public final void h(@NotNull String str, @NotNull String str2, @NotNull MessageBoxFragment.AlertScreenButton alertScreenButton, String str3) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(alertScreenButton);
        if (str2.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        g(this, str, z10, str2, false, false, false, "@r2d-alert-dialog-style", arrayList, (String) null, (String) null, str3, (Navigator.DialogPriority) null, (Function0) null, 6912, (Object) null);
    }

    public final void j(@NotNull String str, boolean z10, @NotNull String str2, boolean z11, boolean z12, @NotNull String str3, String str4, @NotNull Navigator.DialogPriority dialogPriority) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, (Runnable) null));
        g(this, str, z10, str2, z12, z11, true, str3, arrayList, (String) null, (String) null, str4, dialogPriority, (Function0) null, 4864, (Object) null);
    }

    public final void l(@NotNull String str, boolean z10, @NotNull String str2, boolean z11, boolean z12, @NotNull String str3, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list) {
        g(this, str, z10, str2, z12, z11, true, str3, list, (String) null, (String) null, (String) null, (Navigator.DialogPriority) null, (Function0) null, 7936, (Object) null);
    }

    public final void n(String str, @NotNull String str2, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list, Function0<Unit> function0, boolean z10, String str3) {
        boolean z11;
        String str4;
        if (str == null || str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            str4 = str;
        } else {
            str4 = "";
        }
        g(this, str2, !z11, str4, false, false, z10, "@r2d-locked-dialog-style", list, (String) null, (String) null, str3, (Navigator.DialogPriority) null, function0, 2840, (Object) null);
    }

    public final void p(@NotNull i1.a aVar, String str) {
        i1.a aVar2 = aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTWCL_Continue_to_deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), WebComponentsConstants.DEPOSIT, new d0(aVar2)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Explore_PokerStars", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "explorePokerStars", new e0(aVar2)));
        g(this, z2.r("TXTWCL_Make_your_first_deposit_and_cl_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true, z2.r("TXTWCL_Deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, false, true, "@r2d-verify-my-account-dialog-style", arrayList, "end-rmf-dialog-tag", "sn.r2d.rmf-end", str, (Navigator.DialogPriority) null, (Function0) null, 6144, (Object) null);
    }

    public final void s(@NotNull i1.a aVar, String str) {
        String str2;
        String str3;
        i1.a aVar2 = aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Verify_My_Account", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "verifyMyAccount", new a0(aVar2)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTWCL_Deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), WebComponentsConstants.DEPOSIT, new b0(aVar2)));
        j4 j4Var = j4.f31247a;
        boolean B = j4Var.B();
        if (!j4Var.C()) {
            arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Explore_PokerStars", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "explorePokerStars", new c0(aVar2)));
        }
        if (B) {
            str2 = "r2d-verify-my-account-default-deposit-dialog-style";
        } else {
            str2 = "@r2d-verify-my-account-dialog-style";
        }
        String str4 = str2;
        if (j4Var.B()) {
            str3 = "TXTMOB_Congratulations_2";
        } else {
            str3 = "TXTCLI_Verify_My_Account";
        }
        String r10 = z2.r(str3, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        if (j4Var.B()) {
            sb2.append(z2.r("TXTWCL_Your_details_have_been_savedX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sb2.append(' ');
            sb2.append(z2.r("TXTMOB_Verify_your_identity_within_30_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sb2.append(' ');
            sb2.append(z2.r("TXTWCL_You_can_do_so_by_providing_a_v_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        } else {
            sb2.append(z2.r("TXTMOB_YouXre_currently_using_an_unve_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sb2.append(10);
            sb2.append(10);
            sb2.append(z2.r("TXTMOB_Verify_your_identity_within_30_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sb2.append(10);
        }
        g(this, sb2.toString(), true, r10, false, false, true, str4, arrayList, "verify-my-account-dialog-tag", "sn.r2d.verify-account", str, (Navigator.DialogPriority) null, (Function0) null, 6144, (Object) null);
    }
}
