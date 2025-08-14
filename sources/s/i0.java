package s;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import m.i;
import m.k;
import org.jetbrains.annotations.NotNull;
import r.c;
import r.x;
import t.d;
import x.g;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$BG\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0018\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0014¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bH\u0016R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "Landroidx/recyclerview/widget/o;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "", "getItemCount", "holder", "position", "onBindViewHolder", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lkotlin/Function1;", "", "onItemClicked", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function2;", "", "onItemToggleCheckedChange", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class i0 extends o<i, a> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final k f14372f;

    /* renamed from: g  reason: collision with root package name */
    public final OTConfiguration f14373g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final Function2<String, Boolean, Unit> f14374h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final Function1<String, Unit> f14375i;

    /* renamed from: j  reason: collision with root package name */
    public LayoutInflater f14376j;

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0002R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "", "isLastItem", "", "bind", "configureColors", "configurePoweredByLogo", "configureSwitchToggle", "isOn", "setToggleColor", "Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;", "Lkotlin/Function1;", "", "onItemClicked", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function2;", "onItemToggleCheckedChange", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final g f14377d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final k f14378e;

        /* renamed from: f  reason: collision with root package name */
        public final OTConfiguration f14379f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public final Function2<String, Boolean, Unit> f14380g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public final Function1<String, Unit> f14381h;

        public a(@NotNull g gVar, @NotNull k kVar, OTConfiguration oTConfiguration, @NotNull Function2<? super String, ? super Boolean, Unit> function2, @NotNull Function1<? super String, Unit> function1) {
            super(gVar.a());
            this.f14377d = gVar;
            this.f14378e = kVar;
            this.f14379f = oTConfiguration;
            this.f14380g = function2;
            this.f14381h = function1;
        }

        public static final void o(a aVar, i iVar, View view) {
            aVar.f14381h.invoke(iVar.f12194a);
        }

        public static final void p(a aVar, i iVar, CompoundButton compoundButton, boolean z10) {
            aVar.f14380g.invoke(iVar.f12194a, Boolean.valueOf(z10));
            aVar.q(z10);
        }

        public final void m(i iVar) {
            SwitchCompat switchCompat = this.f14377d.f16064d;
            switchCompat.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            int ordinal = iVar.f12196c.ordinal();
            if (ordinal == 0) {
                switchCompat.setChecked(true);
                q(true);
            } else if (ordinal == 1) {
                switchCompat.setChecked(false);
                q(false);
            } else if (ordinal == 2) {
                switchCompat.setVisibility(8);
            }
            switchCompat.setOnCheckedChangeListener(new h0(this, iVar));
            switchCompat.setContentDescription(this.f14378e.f12219q);
        }

        public final void n(i iVar, boolean z10) {
            int i10;
            int i11;
            int i12;
            int i13;
            g gVar = this.f14377d;
            RelativeLayout relativeLayout = gVar.f16068h;
            boolean z11 = !z10;
            int i14 = 0;
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            relativeLayout.setVisibility(i10);
            View view = gVar.f16066f;
            if (z11) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            SwitchCompat switchCompat = gVar.f16064d;
            if (z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            switchCompat.setVisibility(i12);
            SwitchCompat switchCompat2 = gVar.f16062b;
            if (z11) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            switchCompat2.setVisibility(i13);
            TextView textView = gVar.f16067g;
            if (!z10) {
                i14 = 8;
            }
            textView.setVisibility(i14);
            if (z10 || iVar == null) {
                TextView textView2 = this.f14377d.f16067g;
                x xVar = this.f14378e.f12224v;
                if (xVar == null || !xVar.f14135i) {
                    textView2.setVisibility(8);
                    return;
                }
                c cVar = xVar.f14138l;
                textView2.setTextColor(Color.parseColor(cVar.f14001c));
                d.h(textView2, cVar.f13999a.f14060b);
                d.d(textView2, cVar.f13999a, this.f14379f);
                return;
            }
            gVar.f16065e.setText(iVar.f12195b);
            gVar.f16065e.setLabelFor(fd.d.switchButton);
            gVar.f16062b.setVisibility(8);
            gVar.f16068h.setOnClickListener((View.OnClickListener) null);
            gVar.f16068h.setOnClickListener(new g0(this, iVar));
            g gVar2 = this.f14377d;
            d.b(gVar2.f16065e, this.f14378e.f12213k, (String) null, (OTConfiguration) null, false, 6);
            e.x.C(gVar2.f16063c, this.f14378e.f12225w);
            e.x.l(gVar2.f16066f, this.f14378e.f12207e);
            m(iVar);
        }

        public final void q(boolean z10) {
            String str;
            SwitchCompat switchCompat = this.f14377d.f16064d;
            if (z10) {
                str = this.f14378e.f12209g;
            } else {
                str = this.f14378e.f12210h;
            }
            e.x.q(switchCompat, this.f14378e.f12208f, str);
        }
    }

    public i0(@NotNull k kVar, OTConfiguration oTConfiguration, @NotNull Function2<? super String, ? super Boolean, Unit> function2, @NotNull Function1<? super String, Unit> function1) {
        super(new k0());
        this.f14372f = kVar;
        this.f14373g = oTConfiguration;
        this.f14374h = function2;
        this.f14375i = function1;
    }

    /* renamed from: E */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        i iVar = (i) z.k0(getCurrentList(), i10);
        boolean z10 = true;
        if (i10 != getItemCount() - 1) {
            z10 = false;
        }
        aVar.n(iVar, z10);
    }

    public int getItemCount() {
        return getCurrentList().size() + 1;
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f14376j = LayoutInflater.from(recyclerView.getContext());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0045, code lost:
        r0 = fd.d.view3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.recyclerview.widget.RecyclerView.f0 onCreateViewHolder(android.view.ViewGroup r13, int r14) {
        /*
            r12 = this;
            s.i0$a r14 = new s.i0$a
            android.view.LayoutInflater r0 = r12.f14376j
            if (r0 != 0) goto L_0x0007
            r0 = 0
        L_0x0007:
            int r1 = fd.e.ot_vendors_list_item
            r2 = 0
            android.view.View r13 = r0.inflate(r1, r13, r2)
            int r0 = fd.d.legit_int_switchButton
            android.view.View r1 = r13.findViewById(r0)
            r4 = r1
            androidx.appcompat.widget.SwitchCompat r4 = (androidx.appcompat.widget.SwitchCompat) r4
            if (r4 == 0) goto L_0x0079
            int r0 = fd.d.show_more
            android.view.View r1 = r13.findViewById(r0)
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = fd.d.switchButton
            android.view.View r1 = r13.findViewById(r0)
            r6 = r1
            androidx.appcompat.widget.SwitchCompat r6 = (androidx.appcompat.widget.SwitchCompat) r6
            if (r6 == 0) goto L_0x0079
            int r0 = fd.d.vendor_name
            android.view.View r1 = r13.findViewById(r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = fd.d.vendors_privacy_notice
            android.view.View r1 = r13.findViewById(r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0079
            int r0 = fd.d.view3
            android.view.View r9 = r13.findViewById(r0)
            if (r9 == 0) goto L_0x0079
            int r0 = fd.d.view_powered_by_logo
            android.view.View r1 = r13.findViewById(r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = fd.d.vl_items
            android.view.View r1 = r13.findViewById(r0)
            r11 = r1
            android.widget.RelativeLayout r11 = (android.widget.RelativeLayout) r11
            if (r11 == 0) goto L_0x0079
            x.g r1 = new x.g
            r3 = r13
            android.widget.RelativeLayout r3 = (android.widget.RelativeLayout) r3
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            m.k r2 = r12.f14372f
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r3 = r12.f14373g
            kotlin.jvm.functions.Function2<java.lang.String, java.lang.Boolean, kotlin.Unit> r4 = r12.f14374h
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r12.f14375i
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            return r14
        L_0x0079:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r0)
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r0 = "Missing required view with ID: "
            java.lang.String r13 = r0.concat(r13)
            r14.<init>(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: s.i0.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$f0");
    }
}
