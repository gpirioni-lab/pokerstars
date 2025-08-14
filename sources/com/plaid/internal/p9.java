package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.v0;
import androidx.lifecycle.w;
import cl.n;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.t9;
import com.plaid.link.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import ln.m0;
import ln.o0;
import ln.y1;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/p9;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/t9;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class p9 extends fh<t9> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f23094f = 0;

    /* renamed from: e  reason: collision with root package name */
    public hd f23095e;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23096a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f23097b;

        static {
            int[] iArr = new int[t9.c.values().length];
            iArr[t9.c.BEFORE.ordinal()] = 1;
            iArr[t9.c.DURING.ordinal()] = 2;
            iArr[t9.c.AFTER.ordinal()] = 3;
            f23096a = iArr;
            int[] iArr2 = new int[OauthPane$OAuthPane.Rendering.Content.b.values().length];
            iArr2[OauthPane$OAuthPane.Rendering.Content.b.DETAIL_TEXT.ordinal()] = 1;
            iArr2[OauthPane$OAuthPane.Rendering.Content.b.DETAIL_ORDERED_LIST.ordinal()] = 2;
            iArr2[OauthPane$OAuthPane.Rendering.Content.b.DETAIL_NOT_SET.ordinal()] = 3;
            f23097b = iArr2;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.oauth.OAuthFragment$onViewCreated$1", f = "OAuthFragment.kt", l = {47}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23098a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ on.f<Pair<t9.c, OauthPane$OAuthPane.Rendering>> f23099b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ p9 f23100c;

        public static final class a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ p9 f23101a;

            public a(p9 p9Var) {
                this.f23101a = p9Var;
            }

            public Object emit(Object obj, d dVar) {
                Pair pair = (Pair) obj;
                int i10 = p9.f23094f;
                this.f23101a.a((t9.c) pair.c(), (OauthPane$OAuthPane.Rendering) pair.d());
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(on.f<? extends Pair<? extends t9.c, OauthPane$OAuthPane.Rendering>> fVar, p9 p9Var, d<? super b> dVar) {
            super(2, dVar);
            this.f23099b = fVar;
            this.f23100c = p9Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f23099b, this.f23100c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23099b, this.f23100c, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23098a;
            if (i10 == 0) {
                u.b(obj);
                on.f<Pair<t9.c, OauthPane$OAuthPane.Rendering>> fVar = this.f23099b;
                a aVar = new a(this.f23100c);
                this.f23098a = 1;
                if (fVar.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.oauth.OAuthFragment$onViewCreated$combinedFlow$1", f = "OAuthFragment.kt", l = {}, m = "invokeSuspend")
    public static final class c extends l implements n<t9.c, OauthPane$OAuthPane.Rendering, d<? super Pair<? extends t9.c, ? extends OauthPane$OAuthPane.Rendering>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f23102a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23103b;

        public c(d<? super c> dVar) {
            super(3, dVar);
        }

        public Object invoke(Object obj, Object obj2, Object obj3) {
            c cVar = new c((d) obj3);
            cVar.f23102a = (t9.c) obj;
            cVar.f23103b = (OauthPane$OAuthPane.Rendering) obj2;
            return cVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            return new Pair((t9.c) this.f23102a, (OauthPane$OAuthPane.Rendering) this.f23103b);
        }
    }

    public p9() {
        super(t9.class);
    }

    public nh a(lh lhVar, xa xaVar) {
        return new t9(lhVar, xaVar);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_oauth_fragment, viewGroup, false);
        int i10 = R.id.button_content;
        LinearLayout linearLayout = (LinearLayout) j3.b.a(inflate, i10);
        if (linearLayout != null) {
            i10 = R.id.content;
            TextView textView = (TextView) j3.b.a(inflate, i10);
            if (textView != null) {
                i10 = R.id.detailList;
                LinearLayout linearLayout2 = (LinearLayout) j3.b.a(inflate, i10);
                if (linearLayout2 != null) {
                    i10 = R.id.header;
                    TextView textView2 = (TextView) j3.b.a(inflate, i10);
                    if (textView2 != null) {
                        i10 = R.id.institution_right;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) j3.b.a(inflate, i10);
                        if (appCompatImageView != null) {
                            i10 = R.id.loading_dots;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) j3.b.a(inflate, i10);
                            if (appCompatImageView2 != null) {
                                i10 = R.id.plaid_navigation;
                                PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                                if (plaidNavigationBar != null) {
                                    i10 = R.id.primaryButton;
                                    PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) j3.b.a(inflate, i10);
                                    if (plaidPrimaryButton != null) {
                                        LinearLayout linearLayout3 = (LinearLayout) inflate;
                                        this.f23095e = new hd(linearLayout3, linearLayout, textView, linearLayout2, textView2, appCompatImageView, appCompatImageView2, plaidNavigationBar, plaidPrimaryButton);
                                        return linearLayout3;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(h.A(h.a(((t9) b()).f23305h), h.a(((t9) b()).f23306i), new c((d<? super c>) null)), this, (d<? super b>) null), 3, (Object) null);
    }

    public final void a(t9.c cVar, OauthPane$OAuthPane.Rendering rendering) {
        OauthPane$OAuthPane.Rendering.Content content;
        int i10;
        String str;
        Common$LocalizedString title;
        String str2;
        String str3;
        int i11 = a.f23096a[cVar.ordinal()];
        if (i11 == 1) {
            content = rendering.getBefore();
        } else if (i11 == 2) {
            content = rendering.getDuring();
        } else if (i11 == 3) {
            content = rendering.getAfter();
        } else {
            throw new r();
        }
        if (rendering.hasInstitution()) {
            hd hdVar = this.f23095e;
            if (hdVar == null) {
                hdVar = null;
            }
            p5.a((ImageView) hdVar.f22275e, rendering.getInstitution().getLogo());
        }
        if (content.hasHeader()) {
            hd hdVar2 = this.f23095e;
            if (hdVar2 == null) {
                hdVar2 = null;
            }
            TextView textView = hdVar2.f22274d;
            Common$LocalizedString header = content.getHeader();
            if (header == null) {
                str3 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str3 = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str3);
        }
        hd hdVar3 = this.f23095e;
        if (hdVar3 == null) {
            hdVar3 = null;
        }
        hdVar3.f22273c.removeAllViews();
        OauthPane$OAuthPane.Rendering.Content.b detailCase = content.getDetailCase();
        int i12 = detailCase == null ? -1 : a.f23097b[detailCase.ordinal()];
        if (i12 == 1) {
            hd hdVar4 = this.f23095e;
            if (hdVar4 == null) {
                hdVar4 = null;
            }
            TextView textView2 = hdVar4.f22272b;
            Common$LocalizedString detailText = content.getDetailText();
            if (detailText == null) {
                str2 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str2 = g9.a(detailText, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(textView2, str2);
        } else if (i12 == 2) {
            hd hdVar5 = this.f23095e;
            if (hdVar5 == null) {
                hdVar5 = null;
            }
            hdVar5.f22272b.setVisibility(8);
            OauthPane$OAuthPane.Rendering.Content.OrderedList detailOrderedList = content.getDetailOrderedList();
            List<Common$LocalizedString> itemsList = detailOrderedList == null ? null : detailOrderedList.getItemsList();
            if (itemsList == null) {
                itemsList = r.j();
            }
            IntRange k10 = r.k(itemsList);
            int d10 = k10.d();
            int e10 = k10.e();
            if (d10 <= e10) {
                while (true) {
                    int i13 = d10 + 1;
                    hd hdVar6 = this.f23095e;
                    if (hdVar6 == null) {
                        hdVar6 = null;
                    }
                    LinearLayout linearLayout = hdVar6.f22273c;
                    Common$LocalizedString common$LocalizedString = itemsList.get(d10);
                    LayoutInflater layoutInflater = getLayoutInflater();
                    hd hdVar7 = this.f23095e;
                    if (hdVar7 == null) {
                        hdVar7 = null;
                    }
                    jd a10 = jd.a(layoutInflater, hdVar7.f22273c, false);
                    a10.f22596d.setText(String.valueOf(i13));
                    TextView textView3 = a10.f22595c;
                    Resources resources3 = getResources();
                    Context context3 = getContext();
                    rf.a(textView3, g9.a(common$LocalizedString, resources3, context3 == null ? null : context3.getPackageName(), 0, 4));
                    a10.f22594b.setVisibility(8);
                    linearLayout.addView(a10.f22593a);
                    if (d10 == e10) {
                        break;
                    }
                    d10 = i13;
                }
            }
        } else if (i12 == 3) {
            hd hdVar8 = this.f23095e;
            if (hdVar8 == null) {
                hdVar8 = null;
            }
            hdVar8.f22272b.setVisibility(8);
        }
        if (content.hasButton()) {
            hd hdVar9 = this.f23095e;
            if (hdVar9 == null) {
                hdVar9 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = hdVar9.f22277g;
            Common$ButtonContent button = content.getButton();
            if (button == null || (title = button.getTitle()) == null) {
                str = null;
            } else {
                Resources resources4 = getResources();
                Context context4 = getContext();
                str = g9.a(title, resources4, context4 == null ? null : context4.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str);
            hd hdVar10 = this.f23095e;
            if (hdVar10 == null) {
                hdVar10 = null;
            }
            hdVar10.f22277g.setOnClickListener(new id.w(this));
        }
        int i14 = a.f23096a[cVar.ordinal()];
        if (i14 == 1) {
            i10 = R.drawable.plaid_loading_dots_top_animation;
        } else if (i14 == 2) {
            i10 = R.drawable.plaid_loading_dots_top_4;
        } else if (i14 == 3) {
            i10 = R.drawable.plaid_loading_dots_bottom_animation;
        } else {
            throw new r();
        }
        hd hdVar11 = this.f23095e;
        if (hdVar11 == null) {
            hdVar11 = null;
        }
        hdVar11.f22276f.setImageResource(i10);
        hd hdVar12 = this.f23095e;
        if (hdVar12 == null) {
            hdVar12 = null;
        }
        if (hdVar12.f22276f.getDrawable() instanceof Animatable) {
            hd hdVar13 = this.f23095e;
            Drawable drawable = (hdVar13 == null ? null : hdVar13).f22276f.getDrawable();
            if (drawable != null) {
                ((Animatable) drawable).start();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.Animatable");
        }
    }

    public static final void a(p9 p9Var, View view) {
        t9 t9Var = (t9) p9Var.b();
        Pane$PaneRendering pane$PaneRendering = t9Var.f23307j;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        OauthPane$OAuthPane.Rendering oauth = pane$PaneRendering.getOauth();
        t9Var.a(oauth);
        y1 unused = k.d(v0.a(t9Var), (CoroutineContext) null, (o0) null, new u9(t9Var, oauth, (d<? super u9>) null), 3, (Object) null);
    }
}
