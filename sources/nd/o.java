package nd;

import ae.z;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRTournVariants;
import com.pokerstars.mpsrv.Configuration;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i0;
import ld.f1;
import le.h;
import org.jetbrains.annotations.NotNull;
import vf.f;
import vf.f0;
import we.u;
import zf.p;

public final class o extends RecyclerView.h<b> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final a f27355f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final boolean f27356g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private List<h> f27357h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f27358i;

    public interface a {
        void a(@NotNull String str, @NotNull f fVar, boolean z10, boolean z11);
    }

    public static class b extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final z f27359d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final JsonObject f27360e;

        /* renamed from: f  reason: collision with root package name */
        private CountDownTimer f27361f;

        /* renamed from: g  reason: collision with root package name */
        private t9 f27362g;

        public b(@NotNull z zVar) {
            super(zVar.b());
            this.f27359d = zVar;
            JsonObject L = w1.L(y7.e().h("control_center_game_button_style"));
            this.f27360e = L;
            p.f40970e.f(L, true, false);
            com.pokerstars.casinog.views.d.K(this.itemView, L);
        }

        @NotNull
        public final z m() {
            return this.f27359d;
        }

        @NotNull
        public final JsonObject n() {
            return this.f27360e;
        }

        public final t9 o() {
            return this.f27362g;
        }

        public final CountDownTimer p() {
            return this.f27361f;
        }

        public final void q(t9 t9Var) {
            this.f27362g = t9Var;
        }

        public final void r(CountDownTimer countDownTimer) {
            this.f27361f = countDownTimer;
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f27363a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f27364b;

        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|20|21|22|23|24|25|27) */
        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|27) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0055 */
        static {
            /*
                com.pokerstars.mppoker.PKRTournStatus[] r0 = com.pokerstars.mppoker.PKRTournStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRTournStatus r2 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRTournStatus r3 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_RegistrationPaused     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.pokerstars.mppoker.PKRTournStatus r4 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Started     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f27363a = r0
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRGameItemType r4 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament     // Catch:{ NoSuchFieldError -> 0x004c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004c }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004c }
            L_0x004c:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x0055 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0055 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0055 }
            L_0x0055:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus     // Catch:{ NoSuchFieldError -> 0x005e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                f27364b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: nd.o.c.<clinit>():void");
        }
    }

    public static final class d extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f27365a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f27366b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ o f27367c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(long j10, b bVar, f fVar, o oVar, long j11) {
            super(j11, j10);
            this.f27365a = bVar;
            this.f27366b = fVar;
            this.f27367c = oVar;
        }

        public void onFinish() {
            this.f27365a.m().f20368i.clearAnimation();
            this.f27365a.m().f20372m.setVisibility(8);
        }

        public void onTick(long j10) {
            this.f27365a.m().f20374o.setText(we.w1.Y(we.w1.f28803a, this.f27366b.O(), false, false, 6, (Object) null));
            if (this.f27366b.O() - Configuration.getServerTime() < 720 && this.f27367c.f27356g) {
                ImageView imageView = this.f27365a.m().f20368i;
                imageView.startAnimation(AnimationUtils.loadAnimation(imageView.getContext(), f1.bounce));
            }
        }
    }

    public static final class e implements t9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f27368a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f27369b;

        e(f fVar, b bVar) {
            this.f27368a = fVar;
            this.f27369b = bVar;
        }

        public void F() {
            this.f27369b.m().f20374o.setText(we.w1.O(Configuration.getServerTime() - this.f27368a.O()));
        }
    }

    public o(@NotNull a aVar, boolean z10) {
        this.f27355f = aVar;
        this.f27356g = z10;
        this.f27357h = new ArrayList();
        this.f27358i = "- - -";
    }

    private final String G(PKRGameItemType pKRGameItemType, long j10) {
        String str;
        switch (c.f27364b[pKRGameItemType.ordinal()]) {
            case 1:
            case 2:
                str = "TXTMOB_Cash_Game";
                break;
            case 3:
                str = "TXTCLI_Sit_X_Go";
                break;
            case 4:
                str = "TXTCLI_Tournament";
                break;
            case 5:
                if (0 == (((long) PKRTournVariants.PKRTV_SpinAndGoMax.swigValue()) & j10)) {
                    if (0 == (j10 & ((long) PKRTournVariants.PKRTV_SpinAndGoFlash.swigValue()))) {
                        str = "TXTCLI_Spin_X_Go";
                        break;
                    } else {
                        str = "TXTMOB_Spin_X_Go_Flash";
                        break;
                    }
                } else {
                    str = "TXTMOB_Spin_X_Go_Max";
                    break;
                }
            case 6:
                str = f0.f40194a.g();
                break;
            default:
                str = "";
                break;
        }
        return z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void J(o oVar, String str, f fVar, i0 i0Var, i0 i0Var2, View view) {
        oVar.f27355f.a(str, fVar, i0Var.f39142a, i0Var2.f39142a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.CharSequence} */
    /* JADX WARNING: type inference failed for: r0v56, types: [java.lang.CharSequence] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: H */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull nd.o.b r37, int r38) {
        /*
            r36 = this;
            r8 = r36
            r9 = r37
            r10 = r38
            int r0 = ld.k1.ic_app_pokerstars
            com.google.gson.JsonObject r1 = r37.n()
            ae.z r2 = r37.m()
            android.widget.FrameLayout r2 = r2.f20370k
            r11 = 8
            r2.setVisibility(r11)
            android.os.CountDownTimer r2 = r37.p()
            if (r2 == 0) goto L_0x0020
            r2.cancel()
        L_0x0020:
            java.util.List<le.h> r2 = r8.f27357h
            java.lang.Object r2 = r2.get(r10)
            le.h r2 = (le.h) r2
            java.lang.String r12 = r2.b()
            java.util.List<le.h> r2 = r8.f27357h
            java.lang.Object r2 = r2.get(r10)
            le.h r2 = (le.h) r2
            vf.f r13 = r2.a()
            vf.t r2 = vf.t.f40507a
            vf.v r3 = new vf.v
            r14 = 1
            r3.<init>((vf.f) r13, (boolean) r14)
            r4 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r2 = r2.g(r3, r4)
            com.pokerstars.mf.y7 r3 = com.pokerstars.mf.y7.e()
            com.google.gson.JsonElement r2 = r3.h(r2)
            com.google.gson.JsonObject r2 = com.pokerstars.mf.w1.L(r2)
            java.lang.String r3 = "img"
            java.lang.String r2 = com.pokerstars.mf.w1.z(r2, r3)
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x005d
            r2 = r3
        L_0x005d:
            ae.z r4 = r37.m()
            android.widget.ImageView r4 = r4.f20369j
            we.o0.i(r4, r2, r0)
            r4.setClipToOutline(r14)
            com.pokerstars.mppoker.PKRGameItemType r0 = r13.m()
            if (r0 == 0) goto L_0x0080
            ae.z r2 = r37.m()
            android.widget.TextView r2 = r2.f20367h
            long r4 = r13.T()
            java.lang.String r0 = r8.G(r0, r4)
            r2.setText(r0)
        L_0x0080:
            boolean r0 = r13.X()
            if (r0 == 0) goto L_0x008d
            com.pokerstars.mf.e1 r0 = com.pokerstars.mf.e1.PLAY
            java.lang.String r0 = r0.getCode()
            goto L_0x0091
        L_0x008d:
            java.lang.String r0 = r13.h()
        L_0x0091:
            com.pokerstars.mppoker.PKRGameItemType r2 = r13.m()
            if (r2 == 0) goto L_0x00e6
            boolean r2 = vf.e0.B(r2)
            if (r2 == 0) goto L_0x00af
            java.lang.String r2 = "stakes"
            com.google.gson.JsonObject r1 = com.pokerstars.mf.w1.u(r1, r2)
            vf.f0 r2 = vf.f0.f40194a
            java.lang.CharSequence r0 = r2.t(r13, r0, r1)
            r35 = r3
            r3 = r0
            r0 = r35
            goto L_0x00e3
        L_0x00af:
            java.lang.String r2 = "buyin"
            com.google.gson.JsonObject r31 = com.pokerstars.mf.w1.u(r1, r2)
            vf.f0 r15 = vf.f0.f40194a
            com.pokerstars.mppoker.PKRGameItemType r16 = r13.m()
            long r17 = r13.z()
            long r19 = r13.v()
            long r21 = r13.a()
            long r23 = r13.K()
            long r26 = r13.l()
            com.pokerstars.mppoker.VectorString r28 = r13.Q()
            long r29 = r13.T()
            r32 = 0
            r33 = 1024(0x400, float:1.435E-42)
            r34 = 0
            r25 = r0
            java.lang.CharSequence r0 = vf.f0.f(r15, r16, r17, r19, r21, r23, r25, r26, r28, r29, r31, r32, r33, r34)
        L_0x00e3:
            r6 = r0
            r15 = r3
            goto L_0x00e8
        L_0x00e6:
            r6 = r3
            r15 = r6
        L_0x00e8:
            ae.z r0 = r37.m()
            android.widget.RelativeLayout r1 = r0.f20371l
            r1.setVisibility(r11)
            android.widget.RelativeLayout r1 = r0.f20372m
            r7 = 0
            r1.setVisibility(r7)
            android.widget.TextView r1 = r0.f20374o
            java.lang.String r2 = r8.f27358i
            r1.setText(r2)
            android.widget.ImageView r0 = r0.f20368i
            r0.clearAnimation()
            com.pokerstars.mppoker.PKRTournStatus r0 = r13.S()
            if (r0 != 0) goto L_0x010b
            r0 = -1
            goto L_0x0113
        L_0x010b:
            int[] r1 = nd.o.c.f27363a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L_0x0113:
            if (r0 == r14) goto L_0x0162
            r1 = 2
            if (r0 == r1) goto L_0x0142
            r1 = 3
            if (r0 == r1) goto L_0x0139
            ae.z r0 = r37.m()
            android.widget.TextView r0 = r0.f20374o
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 62
            r23 = 0
            java.lang.String r16 = "TXTCLI_Registering"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            r0.setText(r1)
            goto L_0x015f
        L_0x0139:
            nd.o$e r0 = new nd.o$e
            r0.<init>(r13, r9)
            r9.q(r0)
            goto L_0x015f
        L_0x0142:
            ae.z r0 = r37.m()
            android.widget.TextView r0 = r0.f20374o
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 62
            r23 = 0
            java.lang.String r16 = "TXTCLI_Paused"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r16, r17, r18, r19, r20, r21, r22, r23)
            r0.setText(r1)
        L_0x015f:
            r11 = r6
            goto L_0x01e7
        L_0x0162:
            long r0 = r13.O()
            long r2 = com.pokerstars.mpsrv.Configuration.getServerTime()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x018b
            r1 = 1000(0x3e8, double:4.94E-321)
            long r16 = r13.O()
            nd.o$d r18 = new nd.o$d
            r0 = r18
            r3 = r37
            r4 = r13
            r5 = r36
            r11 = r6
            r6 = r16
            r0.<init>(r1, r3, r4, r5, r6)
            android.os.CountDownTimer r0 = r18.start()
            r9.r(r0)
            goto L_0x01e7
        L_0x018b:
            r11 = r6
            ae.z r0 = r37.m()
            android.widget.TextView r0 = r0.f20374o
            com.pokerstars.mppoker.PKRGameItemType r1 = r13.m()
            com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo
            if (r1 != r2) goto L_0x01d0
            long r1 = r13.j()
            long r3 = r13.B()
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x01bb
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 62
            r28 = 0
            java.lang.String r21 = "TXTCLI_Running"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r21, r22, r23, r24, r25, r26, r27, r28)
            goto L_0x01e4
        L_0x01bb:
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 62
            r28 = 0
            java.lang.String r21 = "TXTCLI_Registering"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r21, r22, r23, r24, r25, r26, r27, r28)
            goto L_0x01e4
        L_0x01d0:
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 62
            r28 = 0
            java.lang.String r21 = "TXTCLI_Running"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r21, r22, r23, r24, r25, r26, r27, r28)
        L_0x01e4:
            r0.setText(r1)
        L_0x01e7:
            we.i2 r0 = we.i2.f28687a
            ae.z r1 = r37.m()
            android.widget.TextView r1 = r1.f20364e
            r0.r(r1, r15)
            ae.z r1 = r37.m()
            android.widget.TextView r1 = r1.f20365f
            r0.r(r1, r11)
            long r0 = r13.O()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0213
            long r0 = r13.O()
            long r4 = com.pokerstars.mpsrv.Configuration.getServerTime()
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x0213
            r7 = 1
            goto L_0x0214
        L_0x0213:
            r7 = 0
        L_0x0214:
            long r0 = r13.O()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x023a
            long r0 = r13.j()
            long r2 = r13.B()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x023a
            com.pokerstars.mppoker.PKRTournStatus r0 = r13.S()
            com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_SeatsAvail
            if (r0 == r1) goto L_0x023a
            com.pokerstars.mppoker.PKRTournStatus r0 = r13.S()
            com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Started
            if (r0 == r1) goto L_0x023a
            r0 = 1
            goto L_0x023b
        L_0x023a:
            r0 = 0
        L_0x023b:
            com.pokerstars.mppoker.PKRGameItemType r1 = r13.m()
            com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo
            if (r1 != r2) goto L_0x0254
            long r1 = r13.j()
            short r3 = r13.A()
            long r3 = (long) r3
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0252
            if (r7 != 0) goto L_0x0254
        L_0x0252:
            r1 = 1
            goto L_0x0255
        L_0x0254:
            r1 = 0
        L_0x0255:
            com.pokerstars.mppoker.PKRTableBuyInType r2 = r13.e()
            com.pokerstars.mppoker.PKRTableBuyInType r3 = com.pokerstars.mppoker.PKRTableBuyInType.PKRTBT_SeatFinder
            if (r2 != r3) goto L_0x026e
            long r2 = r13.j()
            short r4 = r13.A()
            long r4 = (long) r4
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x026c
            if (r7 != 0) goto L_0x026e
        L_0x026c:
            r7 = 1
            goto L_0x026f
        L_0x026e:
            r7 = 0
        L_0x026f:
            kotlin.jvm.internal.i0 r4 = new kotlin.jvm.internal.i0
            r4.<init>()
            r4.f39142a = r14
            kotlin.jvm.internal.i0 r5 = new kotlin.jvm.internal.i0
            r5.<init>()
            r5.f39142a = r14
            ae.z r2 = r37.m()
            android.widget.Button r6 = r2.f20361b
            long r2 = r13.O()
            long r15 = com.pokerstars.mpsrv.Configuration.getServerTime()
            int r11 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r11 >= 0) goto L_0x02ff
            if (r1 != 0) goto L_0x02ca
            if (r0 != 0) goto L_0x02ca
            if (r7 == 0) goto L_0x0296
            goto L_0x02ca
        L_0x0296:
            android.content.Context r0 = r6.getContext()
            int r1 = ld.j1.black
            int r0 = androidx.core.content.a.getColor(r0, r1)
            r6.setTextColor(r0)
            android.content.Context r0 = r6.getContext()
            int r1 = ld.k1.btn_menu_white_bgnd_pill
            android.graphics.drawable.Drawable r0 = androidx.core.content.a.getDrawable(r0, r1)
            r6.setBackground(r0)
            r0 = 0
            r4.f39142a = r0
            r5.f39142a = r0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 62
            r28 = 0
            java.lang.String r21 = "TXTCLI_Take_Your_Seat"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r21, r22, r23, r24, r25, r26, r27, r28)
            goto L_0x02fd
        L_0x02ca:
            android.content.Context r0 = r6.getContext()
            int r1 = ld.j1.text_white_black_selector
            int r0 = androidx.core.content.a.getColor(r0, r1)
            r6.setTextColor(r0)
            android.content.Context r0 = r6.getContext()
            int r1 = ld.k1.btn_grey_black_pill
            android.graphics.drawable.Drawable r0 = androidx.core.content.a.getDrawable(r0, r1)
            r6.setBackground(r0)
            if (r7 == 0) goto L_0x02e9
            r0 = 0
            r4.f39142a = r0
        L_0x02e9:
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 62
            r28 = 0
            java.lang.String r21 = "TXTCLI_Unregister"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r21, r22, r23, r24, r25, r26, r27, r28)
        L_0x02fd:
            r7 = 0
            goto L_0x0330
        L_0x02ff:
            r7 = 0
            r5.f39142a = r7
            android.content.Context r0 = r6.getContext()
            int r1 = ld.j1.text_white_black_selector
            int r0 = androidx.core.content.a.getColor(r0, r1)
            r6.setTextColor(r0)
            android.content.Context r0 = r6.getContext()
            int r1 = ld.k1.btn_grey_black_pill
            android.graphics.drawable.Drawable r0 = androidx.core.content.a.getDrawable(r0, r1)
            r6.setBackground(r0)
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 62
            r27 = 0
            java.lang.String r20 = "TXTCLI_Unregister"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r20, r21, r22, r23, r24, r25, r26, r27)
        L_0x0330:
            r6.setText(r0)
            nd.n r11 = new nd.n
            r0 = r11
            r1 = r36
            r2 = r12
            r3 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.setOnClickListener(r11)
            com.pokerstars.mf.t9 r0 = r37.o()
            if (r0 == 0) goto L_0x034b
            com.pokerstars.mf.c8 r1 = com.pokerstars.mf.c8.f31045a
            r1.b(r0)
        L_0x034b:
            ae.z r0 = r37.m()
            android.view.View r0 = r0.f20375p
            java.util.List<le.h> r1 = r8.f27357h
            int r1 = r1.size()
            int r1 = r1 - r14
            if (r1 == r10) goto L_0x035c
            r11 = 0
            goto L_0x035e
        L_0x035c:
            r11 = 8
        L_0x035e:
            r0.setVisibility(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nd.o.onBindViewHolder(nd.o$b, int):void");
    }

    /* renamed from: I */
    public void onBindViewHolder(@NotNull b bVar, int i10, @NotNull List<Object> list) {
        super.onBindViewHolder(bVar, i10, list);
    }

    @NotNull
    /* renamed from: K */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new b(z.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    /* renamed from: L */
    public void onViewRecycled(@NotNull b bVar) {
        super.onViewRecycled(bVar);
        CountDownTimer p10 = bVar.p();
        if (p10 != null) {
            p10.cancel();
        }
        t9 o10 = bVar.o();
        if (o10 != null) {
            c8.f31045a.d(o10);
        }
    }

    public final void M(@NotNull List<h> list) {
        androidx.recyclerview.widget.h.b(new u(this.f27357h, list)).c(this);
        this.f27357h.clear();
        this.f27357h.addAll(list);
    }

    public int getItemCount() {
        return this.f27357h.size();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(a aVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i10 & 2) != 0 ? false : z10);
    }
}
