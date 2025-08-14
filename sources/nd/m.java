package nd;

import ae.y;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mppoker.PKRHgMemberRole;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import vf.e;
import we.o0;

public final class m extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<HomeGamesProvider.HgClubInfo> f27341f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final vf.c f27342g = new c(this);

    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final y f27343d;

        public a(@NotNull y yVar) {
            super(yVar.b());
            this.f27343d = yVar;
            d.K(this.itemView, w1.L(y7.e().h("pkr-myclubs-item-style")));
        }

        @NotNull
        public final y m() {
            return this.f27343d;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f27344a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.pokerstars.mppoker.PKRHgMemberRole[] r0 = com.pokerstars.mppoker.PKRHgMemberRole.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleFounder     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleAdmin     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleMember     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleObserver     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleGuest     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleApplied     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.pokerstars.mppoker.PKRHgMemberRole r1 = com.pokerstars.mppoker.PKRHgMemberRole.PKReHrMemberRoleSuspended     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f27344a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: nd.m.b.<clinit>():void");
        }
    }

    public static final class c implements vf.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f27345a;

        c(m mVar) {
            this.f27345a = mVar;
        }

        public void a() {
            this.f27345a.notifyDataSetChanged();
        }

        public void b(@NotNull Error error) {
            this.f27345a.K(error.getMessage());
        }

        public void c(long j10) {
            this.f27345a.notifyDataSetChanged();
        }
    }

    public m(@NotNull List<? extends HomeGamesProvider.HgClubInfo> list) {
        this.f27341f = list;
    }

    /* access modifiers changed from: private */
    public static final void I(y yVar, m mVar, View view) {
        if (!xf.d.n()) {
            mVar.L(yVar.f20333k.getText().toString(), Long.parseLong(yVar.f20330h.getText().toString()));
        }
    }

    /* access modifiers changed from: private */
    public final void K(String str) {
        MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_OK"), mpsrvConstants.PYRBEButtonNameOk, (Runnable) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(alertScreenButton);
        g3.B(b8.K0(new b8(), (String) null, str, true, arrayList, Boolean.FALSE, 0, 32, (Object) null), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 8, (Object) null);
    }

    private final void L(String str, long j10) {
        MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Remove"), "remove", new l(this, j10));
        MessageBoxFragment.AlertScreenButton alertScreenButton2 = new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_DonXt_remove"), "dontRemove", (Runnable) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(alertScreenButton);
        arrayList.add(alertScreenButton2);
        g3.B(b8.K0(new b8(), str, z2.r("TXTCLI_Are_you_sure_you_want_to_be_pe_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true, arrayList, Boolean.FALSE, 0, 32, (Object) null), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 8, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void M(m mVar, long j10) {
        HomeGamesProvider e10 = e.f40132a.e(mVar.f27342g);
        if (e10 != null) {
            e10.leaveHomeClub(j10);
        }
    }

    /* renamed from: H */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        int i11;
        String str = "";
        HomeGamesProvider.HgClubInfo hgClubInfo = this.f27341f.get(i10);
        y m10 = aVar.m();
        if (hgClubInfo.getClubImageId() != 0) {
            o0.s(o0.f28741a, m10.f20326d, MfRAMService.R1().Q1(hgClubInfo.getClubImageId()), k1.ic_group, (Function1) null, 0, false, false, 120, (Object) null);
        }
        m10.f20333k.setText(hgClubInfo.getClubName());
        m10.f20332j.setText(String.valueOf(hgClubInfo.getNbMembers()));
        TextView textView = m10.f20335m;
        try {
            PKRHgMemberRole roleForUser = hgClubInfo.getRoleForUser();
            if (roleForUser == null) {
                i11 = -1;
            } else {
                i11 = b.f27344a[roleForUser.ordinal()];
            }
            switch (i11) {
                case 1:
                    str = z2.r("TXTCLI_Manager", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
                case 2:
                    str = z2.r("TXTCLI_Admin", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
                case 3:
                    str = z2.r("TXTCLI_Member", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
                case 4:
                    str = z2.r("TXTCLI_Observer", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
                case 5:
                    str = z2.r("TXTCLI_Guest", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
                case 6:
                    str = z2.r("TXTCLI_Applied__forApplication", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
                case 7:
                    str = z2.r("TXTCLI_Suspended", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    break;
            }
        } catch (IllegalArgumentException unused) {
        }
        textView.setText(str);
        m10.f20330h.setText(String.valueOf(hgClubInfo.getClubId()));
        ConstraintLayout constraintLayout = m10.f20327e;
        if (hgClubInfo.getCanLeave()) {
            constraintLayout.setOnClickListener(new k(m10, this));
        }
    }

    @NotNull
    /* renamed from: J */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new a(y.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        return this.f27341f.size();
    }
}
