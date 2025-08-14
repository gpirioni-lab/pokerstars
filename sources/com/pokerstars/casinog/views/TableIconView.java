package com.pokerstars.casinog.views;

import ae.k4;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mppoker.PKRCardRank;
import com.pokerstars.mppoker.PKRCardSuit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class TableIconView extends FrameLayout {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final b f30674d = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final m<Bitmap> f30675e = o.a(a.f30679l);

    /* renamed from: a  reason: collision with root package name */
    private SpriteImageView[] f30676a;

    /* renamed from: b  reason: collision with root package name */
    private k4 f30677b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f30678c;

    static final class a extends t implements Function0<Bitmap> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f30679l = new a();

        a() {
            super(0);
        }

        /* renamed from: b */
        public final Bitmap invoke() {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            return BitmapFactory.decodeResource(f0.y0().getResources(), k1.cards_spritesheet, options);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bitmap a() {
            return (Bitmap) TableIconView.f30675e.getValue();
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30680a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.pokerstars.mppoker.PKRCardSuit[] r0 = com.pokerstars.mppoker.PKRCardSuit.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRCardSuit r1 = com.pokerstars.mppoker.PKRCardSuit.PKRC_Clubs     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mppoker.PKRCardSuit r1 = com.pokerstars.mppoker.PKRCardSuit.PKRC_Diamonds     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mppoker.PKRCardSuit r1 = com.pokerstars.mppoker.PKRCardSuit.PKRC_Hearts     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mppoker.PKRCardSuit r1 = com.pokerstars.mppoker.PKRCardSuit.PKRC_Spades     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f30680a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.TableIconView.c.<clinit>():void");
        }
    }

    public TableIconView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context);
    }

    private final int c(PKRCardRank pKRCardRank) {
        if (pKRCardRank.ordinal() == 13) {
            return 0;
        }
        return pKRCardRank.ordinal();
    }

    private final int d(PKRCardSuit pKRCardSuit) {
        int i10 = c.f30680a[pKRCardSuit.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        if (this.f30678c) {
                            return 7;
                        }
                        return 3;
                    }
                } else if (this.f30678c) {
                    return 6;
                } else {
                    return 2;
                }
            } else if (this.f30678c) {
                return 5;
            } else {
                return 1;
            }
        } else if (this.f30678c) {
            return 4;
        } else {
            return 0;
        }
        return 4;
    }

    private final void e(Context context) {
        this.f30677b = k4.b(LayoutInflater.from(context), this, true);
        SpriteImageView[] spriteImageViewArr = new SpriteImageView[6];
        this.f30676a = spriteImageViewArr;
        k4 k4Var = this.f30677b;
        k4 k4Var2 = null;
        if (k4Var == null) {
            k4Var = null;
        }
        spriteImageViewArr[0] = k4Var.f19782c;
        SpriteImageView[] spriteImageViewArr2 = this.f30676a;
        if (spriteImageViewArr2 == null) {
            spriteImageViewArr2 = null;
        }
        k4 k4Var3 = this.f30677b;
        if (k4Var3 == null) {
            k4Var3 = null;
        }
        spriteImageViewArr2[1] = k4Var3.f19783d;
        SpriteImageView[] spriteImageViewArr3 = this.f30676a;
        if (spriteImageViewArr3 == null) {
            spriteImageViewArr3 = null;
        }
        k4 k4Var4 = this.f30677b;
        if (k4Var4 == null) {
            k4Var4 = null;
        }
        spriteImageViewArr3[2] = k4Var4.f19784e;
        SpriteImageView[] spriteImageViewArr4 = this.f30676a;
        if (spriteImageViewArr4 == null) {
            spriteImageViewArr4 = null;
        }
        k4 k4Var5 = this.f30677b;
        if (k4Var5 == null) {
            k4Var5 = null;
        }
        spriteImageViewArr4[3] = k4Var5.f19785f;
        SpriteImageView[] spriteImageViewArr5 = this.f30676a;
        if (spriteImageViewArr5 == null) {
            spriteImageViewArr5 = null;
        }
        k4 k4Var6 = this.f30677b;
        if (k4Var6 == null) {
            k4Var6 = null;
        }
        spriteImageViewArr5[4] = k4Var6.f19786g;
        SpriteImageView[] spriteImageViewArr6 = this.f30676a;
        if (spriteImageViewArr6 == null) {
            spriteImageViewArr6 = null;
        }
        k4 k4Var7 = this.f30677b;
        if (k4Var7 != null) {
            k4Var2 = k4Var7;
        }
        spriteImageViewArr6[5] = k4Var2.f19787h;
        d.K(this, w1.L(y7.e().h("table_icon_style")));
    }

    /* JADX WARNING: Removed duplicated region for block: B:133:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x01bd A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0108  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(@org.jetbrains.annotations.NotNull vf.b r23, boolean r24) {
        /*
            r22 = this;
            r0 = r22
            int r1 = ld.k1.ic_app_pokerstars
            byte r2 = r23.b()
            r3 = 7
            r4 = 1
            r5 = 0
            if (r2 != r3) goto L_0x000f
            r2 = 1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            if (r2 == 0) goto L_0x0022
            java.util.List r6 = r23.c()
            if (r6 == 0) goto L_0x001d
            int r6 = r6.size()
            goto L_0x001e
        L_0x001d:
            r6 = 0
        L_0x001e:
            if (r6 == r3) goto L_0x0022
            r3 = 1
            goto L_0x0023
        L_0x0022:
            r3 = 0
        L_0x0023:
            r6 = 3
            if (r2 == 0) goto L_0x0028
            r7 = 3
            goto L_0x002c
        L_0x0028:
            byte r7 = r23.b()
        L_0x002c:
            r8 = 0
            if (r2 == 0) goto L_0x0030
            goto L_0x0036
        L_0x0030:
            com.pokerstars.casinog.views.SpriteImageView[] r6 = r0.f30676a
            if (r6 != 0) goto L_0x0035
            r6 = r8
        L_0x0035:
            int r6 = r6.length
        L_0x0036:
            if (r7 <= 0) goto L_0x003a
            r9 = 1
            goto L_0x003b
        L_0x003a:
            r9 = 0
        L_0x003b:
            if (r9 == 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r7 = 0
        L_0x003f:
            vf.b0 r10 = vf.b0.f40106c
            java.lang.String r11 = "fourcolordeck"
            r12 = 2
            boolean r10 = vf.b0.p(r10, r11, r5, r12, r8)
            r0.f30678c = r10
            ae.k4 r10 = r0.f30677b
            if (r10 != 0) goto L_0x004f
            r10 = r8
        L_0x004f:
            android.widget.ImageView r10 = r10.f19788i
            if (r9 != 0) goto L_0x005a
            java.lang.String r11 = r23.m(r24)
            we.o0.i(r10, r11, r1)
        L_0x005a:
            r1 = 8
            if (r9 == 0) goto L_0x0061
            r11 = 8
            goto L_0x0062
        L_0x0061:
            r11 = 0
        L_0x0062:
            r10.setVisibility(r11)
            ae.k4 r10 = r0.f30677b
            if (r10 != 0) goto L_0x006a
            r10 = r8
        L_0x006a:
            android.widget.RelativeLayout r10 = r10.f19790k
            if (r9 == 0) goto L_0x0070
            r11 = 0
            goto L_0x0072
        L_0x0070:
            r11 = 8
        L_0x0072:
            r10.setVisibility(r11)
            java.util.List r10 = r23.c()
            if (r10 == 0) goto L_0x00a0
            boolean r11 = r10.isEmpty()
            r11 = r11 ^ r4
            if (r11 == 0) goto L_0x00a0
            java.lang.Object r11 = r10.get(r5)
            com.pokerstars.mppoker.GameManager$Card r11 = (com.pokerstars.mppoker.GameManager.Card) r11
            com.pokerstars.mppoker.PKRCardState r11 = r11.getState()
            com.pokerstars.mppoker.PKRCardState r13 = com.pokerstars.mppoker.PKRCardState.PKRCS_Folded
            if (r11 == r13) goto L_0x009e
            java.lang.Object r10 = r10.get(r5)
            com.pokerstars.mppoker.GameManager$Card r10 = (com.pokerstars.mppoker.GameManager.Card) r10
            com.pokerstars.mppoker.PKRCardState r10 = r10.getState()
            com.pokerstars.mppoker.PKRCardState r11 = com.pokerstars.mppoker.PKRCardState.PKRCS_FoldedButShown
            if (r10 != r11) goto L_0x00a0
        L_0x009e:
            r10 = 1
            goto L_0x00a1
        L_0x00a0:
            r10 = 0
        L_0x00a1:
            ae.k4 r11 = r0.f30677b
            if (r11 != 0) goto L_0x00a6
            r11 = r8
        L_0x00a6:
            android.widget.ImageView r11 = r11.f19789j
            r10 = r10 ^ r4
            r11.setEnabled(r10)
            boolean r10 = r23.w()
            if (r10 == 0) goto L_0x00e4
            boolean r10 = we.g0.z()
            if (r10 == 0) goto L_0x00e4
            boolean r10 = we.g0.D()
            if (r10 == 0) goto L_0x00e4
            if (r24 != 0) goto L_0x00e4
            com.pokerstars.mppoker.GameItem r10 = r23.j()
            if (r10 == 0) goto L_0x00cb
            com.pokerstars.mppoker.PKRGameType r11 = r10.getGameType()
            goto L_0x00cc
        L_0x00cb:
            r11 = r8
        L_0x00cc:
            com.pokerstars.mppoker.PKRGameType r13 = com.pokerstars.mppoker.PKRGameType.PKRG_HORSE
            if (r11 != r13) goto L_0x00d7
            byte r11 = r23.b()
            if (r11 > r12) goto L_0x00d7
            goto L_0x00e4
        L_0x00d7:
            if (r10 == 0) goto L_0x00de
            com.pokerstars.mppoker.PKRGameType r10 = r10.getGameType()
            goto L_0x00df
        L_0x00de:
            r10 = r8
        L_0x00df:
            java.lang.String r10 = vf.e0.b(r10)
            goto L_0x00e5
        L_0x00e4:
            r10 = r8
        L_0x00e5:
            if (r10 == 0) goto L_0x0108
            ae.k4 r2 = r0.f30677b
            if (r2 != 0) goto L_0x00ec
            r2 = r8
        L_0x00ec:
            android.widget.TextView r2 = r2.f19792m
            r2.setText(r10)
            r2.setVisibility(r5)
            com.pokerstars.casinog.views.SpriteImageView[] r2 = r0.f30676a
            if (r2 != 0) goto L_0x00f9
            goto L_0x00fa
        L_0x00f9:
            r8 = r2
        L_0x00fa:
            int r2 = r8.length
        L_0x00fb:
            if (r5 >= r2) goto L_0x01c4
            r3 = r8[r5]
            if (r3 != 0) goto L_0x0102
            goto L_0x0105
        L_0x0102:
            r3.setVisibility(r1)
        L_0x0105:
            int r5 = r5 + 1
            goto L_0x00fb
        L_0x0108:
            ae.k4 r10 = r0.f30677b
            if (r10 != 0) goto L_0x010d
            r10 = r8
        L_0x010d:
            android.widget.TextView r10 = r10.f19792m
            r10.setVisibility(r1)
            com.pokerstars.casinog.views.SpriteImageView[] r10 = r0.f30676a
            if (r10 != 0) goto L_0x0117
            r10 = r8
        L_0x0117:
            int r10 = r10.length
            r11 = 0
        L_0x0119:
            if (r11 >= r10) goto L_0x01c4
            com.pokerstars.casinog.views.SpriteImageView[] r12 = r0.f30676a
            if (r12 != 0) goto L_0x0120
            r12 = r8
        L_0x0120:
            r12 = r12[r11]
            if (r12 == 0) goto L_0x01bd
            if (r11 >= r7) goto L_0x0128
            r13 = 1
            goto L_0x0129
        L_0x0128:
            r13 = 0
        L_0x0129:
            if (r13 == 0) goto L_0x012d
            r14 = 0
            goto L_0x012f
        L_0x012d:
            r14 = 8
        L_0x012f:
            r12.setVisibility(r14)
            if (r13 == 0) goto L_0x01ba
            if (r9 == 0) goto L_0x01b6
            r12.setImageDrawable(r8)
            java.util.List r13 = r23.c()
            if (r13 == 0) goto L_0x019a
            int r14 = r13.size()
            if (r11 >= r14) goto L_0x019a
            if (r2 == 0) goto L_0x015b
            int r14 = r6 + -1
            if (r11 != r14) goto L_0x015b
            if (r3 == 0) goto L_0x014f
            r13 = r8
            goto L_0x0161
        L_0x014f:
            int r14 = r13.size()
            int r14 = r14 - r4
            java.lang.Object r13 = r13.get(r14)
            com.pokerstars.mppoker.GameManager$Card r13 = (com.pokerstars.mppoker.GameManager.Card) r13
            goto L_0x0161
        L_0x015b:
            java.lang.Object r13 = r13.get(r11)
            com.pokerstars.mppoker.GameManager$Card r13 = (com.pokerstars.mppoker.GameManager.Card) r13
        L_0x0161:
            if (r13 == 0) goto L_0x019a
            com.pokerstars.mppoker.PKRCardRank r14 = r13.getRank()
            com.pokerstars.mppoker.PKRCardSuit r15 = r13.getSuit()
            com.pokerstars.mppoker.PKRCardState r1 = r13.getState()
            com.pokerstars.mppoker.PKRCardState r4 = com.pokerstars.mppoker.PKRCardState.PKRCS_Folded
            if (r1 == r4) goto L_0x017f
            com.pokerstars.mppoker.PKRCardState r1 = r13.getState()
            com.pokerstars.mppoker.PKRCardState r4 = com.pokerstars.mppoker.PKRCardState.PKRCS_FoldedButShown
            if (r1 != r4) goto L_0x017c
            goto L_0x017f
        L_0x017c:
            r19 = 0
            goto L_0x0181
        L_0x017f:
            r19 = 1
        L_0x0181:
            com.pokerstars.casinog.views.TableIconView$b r1 = f30674d
            android.graphics.Bitmap r1 = r1.a()
            int r17 = r0.c(r14)
            int r18 = r0.d(r15)
            r15 = 14
            r16 = 8
            r13 = r12
            r14 = r1
            r13.g(r14, r15, r16, r17, r18, r19)
            r1 = 1
            goto L_0x019b
        L_0x019a:
            r1 = 0
        L_0x019b:
            if (r1 != 0) goto L_0x01bd
            com.pokerstars.casinog.views.TableIconView$b r1 = f30674d
            android.graphics.Bitmap r14 = r1.a()
            r17 = 13
            r18 = 7
            r19 = 0
            r20 = 32
            r21 = 0
            r15 = 14
            r16 = 8
            r13 = r12
            com.pokerstars.casinog.views.SpriteImageView.h(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L_0x01bd
        L_0x01b6:
            r12.c()
            goto L_0x01bd
        L_0x01ba:
            r12.c()
        L_0x01bd:
            int r11 = r11 + 1
            r1 = 8
            r4 = 1
            goto L_0x0119
        L_0x01c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.TableIconView.b(vf.b, boolean):void");
    }
}
