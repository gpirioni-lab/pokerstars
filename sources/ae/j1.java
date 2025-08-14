package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.navigation.NavigationView;
import com.pokerstars.casinog.views.MfTableRewardsWidgetView;
import com.pokerstars.casinog.views.TableViewHost;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class j1 implements a {
    @NonNull
    public final ConstraintLayout A;
    @NonNull
    public final ConstraintLayout B;
    @NonNull
    public final LinearLayout C;
    @NonNull
    public final TableViewHost D;
    @NonNull
    public final LinearLayout E;
    @NonNull
    public final TextView F;
    @NonNull
    public final TextView G;
    @NonNull
    public final ImageView H;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final DrawerLayout f19675a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19676b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f19677c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f19678d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageButton f19679e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f19680f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f19681g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f19682h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageButton f19683i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageButton f19684j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageButton f19685k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f19686l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageButton f19687m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Button f19688n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageButton f19689o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Button f19690p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageButton f19691q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageButton f19692r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final FrameLayout f19693s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final DrawerLayout f19694t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ViewPager2 f19695u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final MfTableRewardsWidgetView f19696v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final FrameLayout f19697w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final ConstraintLayout f19698x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final LinearLayout f19699y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final NavigationView f19700z;

    private j1(@NonNull DrawerLayout drawerLayout, @NonNull ImageView imageView, @NonNull Button button, @NonNull Button button2, @NonNull ImageButton imageButton, @NonNull ImageButton imageButton2, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView2, @NonNull ImageButton imageButton3, @NonNull ImageButton imageButton4, @NonNull ImageButton imageButton5, @NonNull Button button3, @NonNull ImageButton imageButton6, @NonNull Button button4, @NonNull ImageButton imageButton7, @NonNull Button button5, @NonNull ImageButton imageButton8, @NonNull ImageButton imageButton9, @NonNull FrameLayout frameLayout, @NonNull DrawerLayout drawerLayout2, @NonNull ViewPager2 viewPager2, @NonNull MfTableRewardsWidgetView mfTableRewardsWidgetView, @NonNull FrameLayout frameLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull NavigationView navigationView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull LinearLayout linearLayout2, @NonNull TableViewHost tableViewHost, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView3) {
        this.f19675a = drawerLayout;
        this.f19676b = imageView;
        this.f19677c = button;
        this.f19678d = button2;
        this.f19679e = imageButton;
        this.f19680f = imageButton2;
        this.f19681g = recyclerView;
        this.f19682h = imageView2;
        this.f19683i = imageButton3;
        this.f19684j = imageButton4;
        this.f19685k = imageButton5;
        this.f19686l = button3;
        this.f19687m = imageButton6;
        this.f19688n = button4;
        this.f19689o = imageButton7;
        this.f19690p = button5;
        this.f19691q = imageButton8;
        this.f19692r = imageButton9;
        this.f19693s = frameLayout;
        this.f19694t = drawerLayout2;
        this.f19695u = viewPager2;
        this.f19696v = mfTableRewardsWidgetView;
        this.f19697w = frameLayout2;
        this.f19698x = constraintLayout;
        this.f19699y = linearLayout;
        this.f19700z = navigationView;
        this.A = constraintLayout2;
        this.B = constraintLayout3;
        this.C = linearLayout2;
        this.D = tableViewHost;
        this.E = linearLayout3;
        this.F = textView;
        this.G = textView2;
        this.H = imageView3;
    }

    @NonNull
    public static j1 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.btnAddGame;
        ImageView imageView = (ImageView) b.a(view2, i10);
        if (imageView != null) {
            i10 = m1.btnAddon;
            Button button = (Button) b.a(view2, i10);
            if (button != null) {
                i10 = m1.btnCasino;
                Button button2 = (Button) b.a(view2, i10);
                if (button2 != null) {
                    i10 = m1.btnCasinoSmall;
                    ImageButton imageButton = (ImageButton) b.a(view2, i10);
                    if (imageButton != null) {
                        i10 = m1.btnChallenges;
                        ImageButton imageButton2 = (ImageButton) b.a(view2, i10);
                        if (imageButton2 != null) {
                            i10 = m1.btnGamesList;
                            RecyclerView recyclerView = (RecyclerView) b.a(view2, i10);
                            if (recyclerView != null) {
                                i10 = m1.btnMenu;
                                ImageView imageView2 = (ImageView) b.a(view2, i10);
                                if (imageView2 != null) {
                                    i10 = m1.btnMenuPortrait;
                                    ImageButton imageButton3 = (ImageButton) b.a(view2, i10);
                                    if (imageButton3 != null) {
                                        i10 = m1.btnPanic;
                                        ImageButton imageButton4 = (ImageButton) b.a(view2, i10);
                                        if (imageButton4 != null) {
                                            i10 = m1.btnPanicPortrait;
                                            ImageButton imageButton5 = (ImageButton) b.a(view2, i10);
                                            if (imageButton5 != null) {
                                                i10 = m1.btnPoker;
                                                Button button3 = (Button) b.a(view2, i10);
                                                if (button3 != null) {
                                                    i10 = m1.btnPokerSmall;
                                                    ImageButton imageButton6 = (ImageButton) b.a(view2, i10);
                                                    if (imageButton6 != null) {
                                                        i10 = m1.btnRebuy;
                                                        Button button4 = (Button) b.a(view2, i10);
                                                        if (button4 != null) {
                                                            i10 = m1.btnSessionSummary;
                                                            ImageButton imageButton7 = (ImageButton) b.a(view2, i10);
                                                            if (imageButton7 != null) {
                                                                i10 = m1.btnSports;
                                                                Button button5 = (Button) b.a(view2, i10);
                                                                if (button5 != null) {
                                                                    i10 = m1.btnSportsSmall;
                                                                    ImageButton imageButton8 = (ImageButton) b.a(view2, i10);
                                                                    if (imageButton8 != null) {
                                                                        i10 = m1.btnTheDeal;
                                                                        ImageButton imageButton9 = (ImageButton) b.a(view2, i10);
                                                                        if (imageButton9 != null) {
                                                                            i10 = m1.contentOverlayContainer;
                                                                            FrameLayout frameLayout = (FrameLayout) b.a(view2, i10);
                                                                            if (frameLayout != null) {
                                                                                DrawerLayout drawerLayout = (DrawerLayout) view2;
                                                                                i10 = m1.gamePager;
                                                                                ViewPager2 viewPager2 = (ViewPager2) b.a(view2, i10);
                                                                                if (viewPager2 != null) {
                                                                                    i10 = m1.gameRewardsWidget;
                                                                                    MfTableRewardsWidgetView mfTableRewardsWidgetView = (MfTableRewardsWidgetView) b.a(view2, i10);
                                                                                    if (mfTableRewardsWidgetView != null) {
                                                                                        i10 = m1.game_root_content_container;
                                                                                        FrameLayout frameLayout2 = (FrameLayout) b.a(view2, i10);
                                                                                        if (frameLayout2 != null) {
                                                                                            i10 = m1.game_root_top_panel_layout;
                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                                                                                            if (constraintLayout != null) {
                                                                                                i10 = m1.llBtnLayout;
                                                                                                LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
                                                                                                if (linearLayout != null) {
                                                                                                    i10 = m1.menuDrawer;
                                                                                                    NavigationView navigationView = (NavigationView) b.a(view2, i10);
                                                                                                    if (navigationView != null) {
                                                                                                        i10 = m1.panicBodyLayout;
                                                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view2, i10);
                                                                                                        if (constraintLayout2 != null) {
                                                                                                            i10 = m1.panicPortraitBodyLayout;
                                                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) b.a(view2, i10);
                                                                                                            if (constraintLayout3 != null) {
                                                                                                                i10 = m1.rightButtonsLayout;
                                                                                                                LinearLayout linearLayout2 = (LinearLayout) b.a(view2, i10);
                                                                                                                if (linearLayout2 != null) {
                                                                                                                    i10 = m1.tableViewHost;
                                                                                                                    TableViewHost tableViewHost = (TableViewHost) b.a(view2, i10);
                                                                                                                    if (tableViewHost != null) {
                                                                                                                        i10 = m1.top_container;
                                                                                                                        LinearLayout linearLayout3 = (LinearLayout) b.a(view2, i10);
                                                                                                                        if (linearLayout3 != null) {
                                                                                                                            i10 = m1.txtPanic;
                                                                                                                            TextView textView = (TextView) b.a(view2, i10);
                                                                                                                            if (textView != null) {
                                                                                                                                i10 = m1.txtPanicPortrait;
                                                                                                                                TextView textView2 = (TextView) b.a(view2, i10);
                                                                                                                                if (textView2 != null) {
                                                                                                                                    i10 = m1.viewExternalContent;
                                                                                                                                    ImageView imageView3 = (ImageView) b.a(view2, i10);
                                                                                                                                    if (imageView3 != null) {
                                                                                                                                        return new j1(drawerLayout, imageView, button, button2, imageButton, imageButton2, recyclerView, imageView2, imageButton3, imageButton4, imageButton5, button3, imageButton6, button4, imageButton7, button5, imageButton8, imageButton9, frameLayout, drawerLayout, viewPager2, mfTableRewardsWidgetView, frameLayout2, constraintLayout, linearLayout, navigationView, constraintLayout2, constraintLayout3, linearLayout2, tableViewHost, linearLayout3, textView, textView2, imageView3);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_mf_game_root, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public DrawerLayout b() {
        return this.f19675a;
    }
}
