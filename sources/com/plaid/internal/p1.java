package com.plaid.internal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.link.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/p1;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/s1;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class p1 extends fh<s1> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f23014f = 0;

    /* renamed from: e  reason: collision with root package name */
    public pb f23015e;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23016a;

        static {
            int[] iArr = new int[ChallengePaneOuterClass$ChallengePane.Rendering.b.values().length];
            iArr[ChallengePaneOuterClass$ChallengePane.Rendering.b.RECAPTCHA.ordinal()] = 1;
            iArr[ChallengePaneOuterClass$ChallengePane.Rendering.b.JAVA_SCRIPT.ordinal()] = 2;
            iArr[ChallengePaneOuterClass$ChallengePane.Rendering.b.CHALLENGE_NOT_SET.ordinal()] = 3;
            f23016a = iArr;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.challenge.ChallengeFragment$onViewCreated$1", f = "ChallengeFragment.kt", l = {52}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23017a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ p1 f23018b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ p1 f23019a;

            public a(p1 p1Var) {
                this.f23019a = p1Var;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.plaid.internal.pb} */
            /* JADX WARNING: type inference failed for: r5v0 */
            /* JADX WARNING: type inference failed for: r5v2 */
            /* JADX WARNING: type inference failed for: r5v3, types: [wn.i, wn.q] */
            /* JADX WARNING: type inference failed for: r5v4 */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.lang.Object emit(java.lang.Object r24, kotlin.coroutines.d r25) {
                /*
                    r23 = this;
                    java.lang.Class<java.lang.String> r0 = java.lang.String.class
                    r1 = r24
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering r1 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane.Rendering) r1
                    r2 = r23
                    com.plaid.internal.p1 r3 = r2.f23019a
                    com.plaid.internal.pb r4 = r3.f23015e
                    r5 = 0
                    if (r4 != 0) goto L_0x0010
                    r4 = r5
                L_0x0010:
                    com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem r4 = r4.f23109d
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedInstitution r6 = r1.getInstitution()
                    com.plaid.internal.kc.a(r4, r6)
                    com.plaid.internal.pb r4 = r3.f23015e
                    if (r4 != 0) goto L_0x001e
                    r4 = r5
                L_0x001e:
                    android.widget.TextView r4 = r4.f23108c
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r6 = r1.getHeader()
                    r7 = 4
                    r8 = 0
                    if (r6 != 0) goto L_0x002a
                    r6 = r5
                    goto L_0x003e
                L_0x002a:
                    android.content.res.Resources r9 = r3.getResources()
                    android.content.Context r10 = r3.getContext()
                    if (r10 != 0) goto L_0x0036
                    r10 = r5
                    goto L_0x003a
                L_0x0036:
                    java.lang.String r10 = r10.getPackageName()
                L_0x003a:
                    java.lang.String r6 = com.plaid.internal.g9.a(r6, r9, r10, r8, r7)
                L_0x003e:
                    com.plaid.internal.rf.a(r4, r6)
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering$b r4 = r1.getChallengeCase()
                    if (r4 != 0) goto L_0x0049
                    r4 = -1
                    goto L_0x0051
                L_0x0049:
                    int[] r6 = com.plaid.internal.p1.a.f23016a
                    int r4 = r4.ordinal()
                    r4 = r6[r4]
                L_0x0051:
                    r6 = 8192(0x2000, float:1.14794E-41)
                    r9 = 1
                    if (r4 == r9) goto L_0x0181
                    r10 = 2
                    if (r4 == r10) goto L_0x0064
                    r0 = 3
                    if (r4 == r0) goto L_0x005e
                    goto L_0x01eb
                L_0x005e:
                    sk.s r0 = new sk.s
                    r0.<init>(r5, r9, r5)
                    throw r0
                L_0x0064:
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering$JavaScriptChallenge r1 = r1.getJavaScript()
                    com.plaid.internal.pb r4 = r3.f23015e
                    if (r4 != 0) goto L_0x006d
                    r4 = r5
                L_0x006d:
                    android.webkit.WebView r4 = r4.f23107b
                    android.webkit.WebSettings r4 = r4.getSettings()
                    r4.setJavaScriptEnabled(r9)
                    android.content.res.Resources r4 = r3.getResources()
                    int r9 = com.plaid.link.R.raw.plaid_javascript_challenge
                    java.io.InputStream r4 = r4.openRawResource(r9)
                    java.nio.charset.Charset r9 = kotlin.text.b.f43366b
                    java.io.InputStreamReader r10 = new java.io.InputStreamReader
                    r10.<init>(r4, r9)
                    boolean r4 = r10 instanceof java.io.BufferedReader
                    if (r4 == 0) goto L_0x008e
                    java.io.BufferedReader r10 = (java.io.BufferedReader) r10
                    goto L_0x0094
                L_0x008e:
                    java.io.BufferedReader r4 = new java.io.BufferedReader
                    r4.<init>(r10, r6)
                    r10 = r4
                L_0x0094:
                    java.lang.String r11 = al.m.f(r10)     // Catch:{ all -> 0x0178 }
                    al.c.a(r10, r5)
                    java.util.Map r4 = r1.getLocalizedStrings()
                    java.util.Set r4 = r4.entrySet()
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r9 = 10
                    int r9 = kotlin.collections.s.u(r4, r9)
                    r6.<init>(r9)
                    java.util.Iterator r4 = r4.iterator()
                L_0x00b2:
                    boolean r9 = r4.hasNext()
                    if (r9 == 0) goto L_0x00eb
                    java.lang.Object r9 = r4.next()
                    java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                    java.lang.Object r10 = r9.getKey()
                    java.lang.Object r9 = r9.getValue()
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r9 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString) r9
                    if (r9 != 0) goto L_0x00cb
                    goto L_0x00e1
                L_0x00cb:
                    android.content.res.Resources r12 = r3.getResources()
                    android.content.Context r13 = r3.getContext()
                    if (r13 != 0) goto L_0x00d7
                    r13 = r5
                    goto L_0x00db
                L_0x00d7:
                    java.lang.String r13 = r13.getPackageName()
                L_0x00db:
                    java.lang.String r9 = com.plaid.internal.g9.a(r9, r12, r13, r8, r7)
                    if (r9 != 0) goto L_0x00e3
                L_0x00e1:
                    java.lang.String r9 = ""
                L_0x00e3:
                    kotlin.Pair r9 = sk.y.a(r10, r9)
                    r6.add(r9)
                    goto L_0x00b2
                L_0x00eb:
                    java.util.Map r4 = kotlin.collections.n0.t(r6)
                    com.plaid.internal.pb r6 = r3.f23015e
                    if (r6 != 0) goto L_0x00f4
                    r6 = r5
                L_0x00f4:
                    android.webkit.WebView r6 = r6.f23107b
                    com.plaid.internal.nh r3 = r3.b()
                    com.plaid.internal.s1 r3 = (com.plaid.internal.s1) r3
                    r3.getClass()
                    java.lang.String r14 = r1.getChallengeHash()
                    r15 = 0
                    r16 = 4
                    r17 = 0
                    java.lang.String r12 = "link/challenge/<HASH>"
                    java.lang.String r13 = "<HASH>"
                    java.lang.String r7 = kotlin.text.r.L(r12, r13, r14, r15, r16, r17)
                    com.plaid.internal.gc r8 = r3.f23238i
                    if (r8 == 0) goto L_0x0115
                    goto L_0x0116
                L_0x0115:
                    r8 = r5
                L_0x0116:
                    java.lang.String r8 = r8.c()
                    java.lang.String r13 = kotlin.jvm.internal.Intrinsics.i(r8, r7)
                    r14 = 0
                    r15 = 4
                    r16 = 0
                    java.lang.String r12 = "<CHALLENGE>"
                    java.lang.String r17 = kotlin.text.r.L(r11, r12, r13, r14, r15, r16)
                    java.lang.String r19 = r1.getInitializationOptionsJson()
                    r20 = 0
                    r21 = 4
                    r22 = 0
                    java.lang.String r18 = "<INITIALIZATION_OPTIONS>"
                    java.lang.String r7 = kotlin.text.r.L(r17, r18, r19, r20, r21, r22)
                    zn.a r1 = r3.f23237h
                    if (r1 == 0) goto L_0x013d
                    r5 = r1
                L_0x013d:
                    bo.d r1 = r5.a()
                    kotlin.reflect.KTypeProjection$a r3 = kotlin.reflect.KTypeProjection.f39176c
                    kotlin.reflect.p r8 = kotlin.jvm.internal.n0.n(r0)
                    kotlin.reflect.KTypeProjection r8 = r3.d(r8)
                    kotlin.reflect.p r0 = kotlin.jvm.internal.n0.n(r0)
                    kotlin.reflect.KTypeProjection r0 = r3.d(r0)
                    java.lang.Class<java.util.Map> r3 = java.util.Map.class
                    kotlin.reflect.p r0 = kotlin.jvm.internal.n0.p(r3, r8, r0)
                    wn.c r0 = wn.n.c(r1, r0)
                    java.lang.String r9 = r5.c(r0, r4)
                    r10 = 0
                    r11 = 4
                    r12 = 0
                    java.lang.String r8 = "<PROTO_TRANSLATIONS>"
                    java.lang.String r14 = kotlin.text.r.L(r7, r8, r9, r10, r11, r12)
                    r17 = 0
                    java.lang.String r13 = "https://cdn.plaid.com"
                    java.lang.String r15 = "text/html"
                    java.lang.String r16 = "UTF-8"
                    r12 = r6
                    r12.loadDataWithBaseURL(r13, r14, r15, r16, r17)
                    goto L_0x01eb
                L_0x0178:
                    r0 = move-exception
                    r1 = r0
                    throw r1     // Catch:{ all -> 0x017b }
                L_0x017b:
                    r0 = move-exception
                    r3 = r0
                    al.c.a(r10, r1)
                    throw r3
                L_0x0181:
                    com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering$RecaptchaChallenge r0 = r1.getRecaptcha()
                    android.content.res.Resources r1 = r3.getResources()
                    int r4 = com.plaid.link.R.raw.plaid_recaptcha
                    java.io.InputStream r1 = r1.openRawResource(r4)
                    java.nio.charset.Charset r4 = kotlin.text.b.f43366b
                    java.io.InputStreamReader r7 = new java.io.InputStreamReader
                    r7.<init>(r1, r4)
                    boolean r1 = r7 instanceof java.io.BufferedReader
                    if (r1 == 0) goto L_0x019d
                    java.io.BufferedReader r7 = (java.io.BufferedReader) r7
                    goto L_0x01a3
                L_0x019d:
                    java.io.BufferedReader r1 = new java.io.BufferedReader
                    r1.<init>(r7, r6)
                    r7 = r1
                L_0x01a3:
                    java.lang.String r10 = al.m.f(r7)     // Catch:{ all -> 0x01f1 }
                    al.c.a(r7, r5)
                    java.lang.String r12 = r0.getSitekey()
                    r13 = 0
                    r14 = 4
                    r15 = 0
                    java.lang.String r11 = "<SITE_KEY>"
                    java.lang.String r18 = kotlin.text.r.L(r10, r11, r12, r13, r14, r15)
                    com.plaid.internal.pb r0 = r3.f23015e
                    if (r0 != 0) goto L_0x01bc
                    goto L_0x01bd
                L_0x01bc:
                    r5 = r0
                L_0x01bd:
                    android.webkit.WebView r0 = r5.f23107b
                    android.webkit.WebSettings r1 = r0.getSettings()
                    r1.setJavaScriptEnabled(r9)
                    com.plaid.internal.ke r1 = new com.plaid.internal.ke
                    com.plaid.internal.nh r3 = r3.b()
                    com.plaid.internal.s1 r3 = (com.plaid.internal.s1) r3
                    r1.<init>(r3)
                    java.lang.String r3 = "RecaptchaJSListener"
                    r0.addJavascriptInterface(r1, r3)
                    r21 = 0
                    java.lang.String r17 = "https://cdn.plaid.com"
                    java.lang.String r19 = "text/html"
                    java.lang.String r20 = "UTF-8"
                    r16 = r0
                    r16.loadDataWithBaseURL(r17, r18, r19, r20, r21)
                    com.plaid.internal.q1 r1 = new com.plaid.internal.q1
                    r1.<init>(r0)
                    r0.setWebViewClient(r1)
                L_0x01eb:
                    kotlin.Unit r0 = kotlin.Unit.f39065a
                    java.lang.Object unused = vk.d.f()
                    return r0
                L_0x01f1:
                    r0 = move-exception
                    r1 = r0
                    throw r1     // Catch:{ all -> 0x01f4 }
                L_0x01f4:
                    r0 = move-exception
                    r3 = r0
                    al.c.a(r7, r1)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p1.b.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof g) || !(obj instanceof m)) {
                    return false;
                }
                return Intrinsics.a(getFunctionDelegate(), ((m) obj).getFunctionDelegate());
            }

            @NotNull
            public final sk.g<?> getFunctionDelegate() {
                return new kotlin.jvm.internal.a(2, this.f23019a, p1.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ChallengePaneOuterClass$ChallengePane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(p1 p1Var, d<? super b> dVar) {
            super(2, dVar);
            this.f23018b = p1Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f23018b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23018b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23017a;
            if (i10 == 0) {
                u.b(obj);
                p1 p1Var = this.f23018b;
                int i11 = p1.f23014f;
                b0<ChallengePaneOuterClass$ChallengePane.Rendering> a10 = h.a(((s1) p1Var.b()).f23240k);
                a aVar = new a(this.f23018b);
                this.f23017a = 1;
                if (a10.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                u.b(obj);
            }
            throw new i();
        }
    }

    public p1() {
        super(s1.class);
    }

    public nh a(lh lhVar, xa xaVar) {
        return new s1(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_challenge_fragment, viewGroup, false);
        int i10 = R.id.challenge_webview;
        WebView webView = (WebView) j3.b.a(inflate, i10);
        if (webView != null) {
            i10 = R.id.header;
            TextView textView = (TextView) j3.b.a(inflate, i10);
            if (textView != null) {
                i10 = R.id.plaid_institution;
                PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) j3.b.a(inflate, i10);
                if (plaidInstitutionHeaderItem != null) {
                    i10 = R.id.plaid_navigation;
                    PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                    if (plaidNavigationBar != null) {
                        LinearLayout linearLayout = (LinearLayout) inflate;
                        this.f23015e = new pb(linearLayout, webView, textView, plaidInstitutionHeaderItem, plaidNavigationBar);
                        return linearLayout;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(this, (d<? super b>) null), 3, (Object) null);
    }
}
