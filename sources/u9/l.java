package u9;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import ca.b;
import ea.e;
import ea.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.z;
import w9.c;
import w9.d;

@Metadata(bv = {}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 42\u00020\u0001:\u0001\u0015B-\u0012\u0006\u0010$\u001a\u00020 \u0012\b\u0010)\u001a\u0004\u0018\u00010%\u0012\b\u0010,\u001a\u0004\u0018\u00010*\u0012\b\u00101\u001a\u0004\u0018\u00010-¢\u0006\u0004\b2\u00103J\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R(\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010)\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010,\u001a\u0004\u0018\u00010*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010+R\u0019\u00101\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100¨\u00065"}, d2 = {"Lu9/l;", "Lea/f;", "Lw9/c;", "Landroid/view/ViewGroup;", "viewGroup", "", "b", "Landroidx/constraintlayout/widget/ConstraintLayout;", "structuredContentContainer", "", "e", "Lorg/json/JSONObject;", "jsonObject", "d", "", "c", "Lba/c;", "structuredContentLog", "f", "", "percent", "a", "Lw9/d;", "<set-?>", "Lw9/d;", "getStructuredContentElement", "()Lw9/d;", "structuredContentElement", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getMStructuredContentContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "mStructuredContentContainer", "Landroid/content/Context;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lca/a;", "Lca/a;", "getGlobalListener", "()Lca/a;", "globalListener", "Lca/b;", "Lca/b;", "quickRepliesActionClickListener", "Lea/e;", "Lea/e;", "getStructuredContentContainerOperations", "()Lea/e;", "structuredContentContainerOperations", "<init>", "(Landroid/content/Context;Lca/a;Lca/b;Lea/e;)V", "g", "lp_structured_content_release"}, k = 1, mv = {1, 4, 0})
public final class l implements f {

    /* renamed from: g  reason: collision with root package name */
    public static final a f28469g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private d f28470a;

    /* renamed from: b  reason: collision with root package name */
    private ConstraintLayout f28471b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f28472c;

    /* renamed from: d  reason: collision with root package name */
    private final ca.a f28473d;

    /* renamed from: e  reason: collision with root package name */
    private final b f28474e;

    /* renamed from: f  reason: collision with root package name */
    private final e f28475f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lu9/l$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "lp_structured_content_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public l(@NotNull Context context, ca.a aVar, b bVar, e eVar) {
        this.f28472c = context;
        this.f28473d = aVar;
        this.f28474e = bVar;
        this.f28475f = eVar;
    }

    private final String b(@NotNull c cVar, ViewGroup viewGroup) {
        CharSequence charSequence = "";
        if (cVar instanceof y9.a) {
            int size = ((y9.a) cVar).g().size();
            if (size < 1) {
                Context context = this.f28472c;
                int i10 = j.lp_sc_single_element;
                Object[] objArr = new Object[1];
                CharSequence contentDescription = viewGroup.getContentDescription();
                if (contentDescription != null) {
                    charSequence = contentDescription;
                }
                objArr[0] = charSequence;
                return context.getString(i10, objArr);
            }
            return this.f28472c.getString(j.lp_sc_plural_elements, new Object[]{Integer.valueOf(size)});
        }
        Context context2 = this.f28472c;
        int i11 = j.lp_sc_single_element;
        Object[] objArr2 = new Object[1];
        CharSequence contentDescription2 = viewGroup.getContentDescription();
        if (contentDescription2 != null) {
            charSequence = contentDescription2;
        }
        objArr2[0] = charSequence;
        return context2.getString(i11, objArr2);
    }

    public void a(float f10) {
        ViewGroup.LayoutParams layoutParams;
        ba.a.f20422b.d("StructuredContentHandler", "Setting up percent width of structured content container");
        ConstraintLayout constraintLayout = this.f28471b;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            ((ConstraintLayout.b) layoutParams).V = f10;
            ConstraintLayout constraintLayout2 = this.f28471b;
            if (constraintLayout2 != null) {
                constraintLayout2.requestLayout();
                return;
            }
            return;
        }
        throw new z("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public final boolean c(JSONObject jSONObject) {
        return z9.b.f28913a.a(jSONObject);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x005f A[Catch:{ Exception -> 0x0063 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(org.json.JSONObject r4) {
        /*
            r3 = this;
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.f28471b
            if (r0 == 0) goto L_0x007d
            z9.b$a r0 = z9.b.f28913a     // Catch:{ Exception -> 0x0063 }
            w9.d r4 = r0.b(r4)     // Catch:{ Exception -> 0x0063 }
            r3.f28470a = r4     // Catch:{ Exception -> 0x0063 }
            ea.j r4 = new ea.j     // Catch:{ Exception -> 0x0063 }
            android.content.Context r0 = r3.f28472c     // Catch:{ Exception -> 0x0063 }
            ca.a r1 = r3.f28473d     // Catch:{ Exception -> 0x0063 }
            ea.e r2 = r3.f28475f     // Catch:{ Exception -> 0x0063 }
            r4.<init>(r0, r1, r2, r3)     // Catch:{ Exception -> 0x0063 }
            ca.b r0 = r3.f28474e     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x001e
            r4.n(r0)     // Catch:{ Exception -> 0x0063 }
        L_0x001e:
            w9.d r0 = r3.f28470a     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x0025
            r0.a(r4)     // Catch:{ Exception -> 0x0063 }
        L_0x0025:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.f28471b     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x0030
            android.view.ViewGroup r1 = r4.G()     // Catch:{ Exception -> 0x0063 }
            r0.addView(r1)     // Catch:{ Exception -> 0x0063 }
        L_0x0030:
            ea.e r0 = r3.f28475f     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x0037
            r0.f()     // Catch:{ Exception -> 0x0063 }
        L_0x0037:
            w9.d r0 = r3.f28470a     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x0053
            ca.b r1 = r3.f28474e     // Catch:{ Exception -> 0x0063 }
            if (r1 != 0) goto L_0x0041
            r1 = 1
            goto L_0x0042
        L_0x0041:
            r1 = 0
        L_0x0042:
            if (r1 == 0) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r0 = 0
        L_0x0046:
            if (r0 == 0) goto L_0x0053
            android.view.ViewGroup r1 = r4.G()     // Catch:{ Exception -> 0x0063 }
            java.lang.String r0 = r3.b(r0, r1)     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x0053
            goto L_0x005b
        L_0x0053:
            android.view.ViewGroup r4 = r4.G()     // Catch:{ Exception -> 0x0063 }
            java.lang.CharSequence r0 = r4.getContentDescription()     // Catch:{ Exception -> 0x0063 }
        L_0x005b:
            androidx.constraintlayout.widget.ConstraintLayout r4 = r3.f28471b     // Catch:{ Exception -> 0x0063 }
            if (r4 == 0) goto L_0x007c
            r4.setContentDescription(r0)     // Catch:{ Exception -> 0x0063 }
            goto L_0x007c
        L_0x0063:
            r4 = move-exception
            ba.a r0 = ba.a.f20422b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to load structured content: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "StructuredContentHandler"
            r0.c(r1, r4)
        L_0x007c:
            return
        L_0x007d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot load Structured Content data. Missing layout container"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.l.d(org.json.JSONObject):void");
    }

    public final void e(ConstraintLayout constraintLayout) {
        this.f28471b = constraintLayout;
    }

    public final void f(@NotNull ba.c cVar) {
        ba.a.f20422b.a(cVar);
    }
}
