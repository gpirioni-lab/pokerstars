package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.browser.customtabs.d;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.d0;
import androidx.lifecycle.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.UI.Helper.FragmentViewBindingDelegate;
import e.x;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import n.k;
import o2.a;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s.i0;
import s.p0;
import s.s0;
import sk.m;
import sk.q;
import sk.y;
import w.d;

@Metadata(bv = {}, d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001rB\u0007¢\u0006\u0004\bp\u0010qJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0017J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J(\u0010'\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0002J\b\u0010(\u001a\u00020\u0004H\u0002J \u0010,\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010+\u001a\u00020)H\u0002J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0002J\u0010\u0010/\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u00100\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u00101\u001a\u00020\u0004H\u0002J\u001c\u00104\u001a\u00020\u00042\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)02H\u0002J\u0010\u00105\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0015H\u0003J\b\u00108\u001a\u00020\u0004H\u0002J\b\u00109\u001a\u00020\u0004H\u0002J\b\u0010:\u001a\u00020\u0004H\u0002J\u000e\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;J\u0010\u0010>\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010?\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010@\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010C\u001a\u00020\u00042\b\u0010B\u001a\u0004\u0018\u00010AJ\u000e\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020DJ\b\u0010G\u001a\u00020\u0004H\u0002R\u001b\u0010M\u001a\u00020H8BX\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bh\u0010iR\u001b\u0010o\u001a\u00020j8BX\u0002¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n¨\u0006s"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/app/Dialog;", "onCreateDialog", "onDestroyView", "", "isChecked", "allowAllOnClick", "closeSearchView", "", "interactionCloseUi", "closeViews", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "configureAllConsentToggleColor", "configureAllowAllConsentTitle", "configureButtons", "configureFilterIcon", "isOn", "configureFilterIconColor", "configureLayouts", "configurePageHeader", "configureSearchViewColors", "Landroid/widget/Button;", "enabledButton", "disabledButtonOne", "disabledButtonTwo", "configureTabLayoutSelectedItem", "configureTabLayoutVisibility", "", "id", "vendorMode", "handleItemToggleCheckedChange", "vendorId", "handleOnItemClicked", "initAdapters", "initializeClickListeners", "initializeFragments", "", "selectedFilterMapGV", "initializePurposeListFragment", "initializeSearchView", "themeMode", "initializeViewModel", "onBackButtonClicked", "onFilterVendorsClicked", "onVendorsConfirmChoicesButtonClicked", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "setEventListener", "setGeneralVendorAdapter", "setGoogleAdapter", "setIabAdapter", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "listener", "setInteractionListener", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "setSearchQuery", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", "binding$delegate", "Lcom/onetrust/otpublishers/headless/UI/Helper/FragmentViewBindingDelegate;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", "binding", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "generalVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "googleVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "iabVendorAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "interactionListener", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPurposeListFragment;", "purposeListFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPurposeListFragment;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorsDetailsFragment;", "vendorsDetailsFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorsDetailsFragment;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTGeneralVendorsDetailsFragment;", "vendorsGeneralDetailsFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTGeneralVendorsDetailsFragment;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "viewModel$delegate", "Lsk/m;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "viewModel", "<init>", "()V", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class k2 extends BottomSheetDialogFragment {
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public static final a f15206f0 = new a();

    /* renamed from: g0  reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f15207g0 = {n0.j(new e0(k2.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0))};
    @NotNull
    public final FragmentViewBindingDelegate I = x.c(this, b.f15209a);
    @NotNull
    public final m K;
    public d.a L;
    public OTConfiguration O;
    @NotNull
    public final k P;
    public l.a Q;
    public OTPublishersHeadlessSDK R;
    public m0 S;
    public y2 T;
    public u X;
    public i0 Y;
    public s0 Z;

    /* renamed from: a0  reason: collision with root package name */
    public p0 f15208a0;

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment$Companion;", "", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "newInstance", "LOG_TAG", "Ljava/lang/String;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @NotNull
        public final k2 a(@NotNull String str, d.a aVar, OTConfiguration oTConfiguration) {
            Bundle a10 = androidx.core.os.d.a(y.a(OTFragmentTags.FRAGMENT_TAG, str));
            k2 k2Var = new k2();
            k2Var.setArguments(a10);
            k2Var.L = aVar;
            k2Var.O = oTConfiguration;
            return k2Var;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class b extends p implements Function1<View, x.c> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f15209a = new b();

        public b() {
            super(1, x.c.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e9, code lost:
            r1 = fd.d.view3;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object invoke(java.lang.Object r29) {
            /*
                r28 = this;
                r0 = r29
                android.view.View r0 = (android.view.View) r0
                int r1 = fd.d.H2
                android.view.View r2 = r0.findViewById(r1)
                java.lang.String r3 = "Missing required view with ID: "
                if (r2 == 0) goto L_0x0113
                int r1 = fd.d.VL_page_title
                android.view.View r4 = r2.findViewById(r1)
                r7 = r4
                android.widget.TextView r7 = (android.widget.TextView) r7
                if (r7 == 0) goto L_0x0101
                int r1 = fd.d.all_consent_toggle
                android.view.View r4 = r2.findViewById(r1)
                r8 = r4
                androidx.appcompat.widget.SwitchCompat r8 = (androidx.appcompat.widget.SwitchCompat) r8
                if (r8 == 0) goto L_0x0101
                int r1 = fd.d.all_leg_int_toggle
                android.view.View r4 = r2.findViewById(r1)
                r9 = r4
                androidx.appcompat.widget.SwitchCompat r9 = (androidx.appcompat.widget.SwitchCompat) r9
                if (r9 == 0) goto L_0x0101
                int r1 = fd.d.allow_all_toggle
                android.view.View r4 = r2.findViewById(r1)
                r10 = r4
                androidx.appcompat.widget.SwitchCompat r10 = (androidx.appcompat.widget.SwitchCompat) r10
                if (r10 == 0) goto L_0x0101
                int r1 = fd.d.back_from_vendorlist
                android.view.View r4 = r2.findViewById(r1)
                r11 = r4
                android.widget.ImageView r11 = (android.widget.ImageView) r11
                if (r11 == 0) goto L_0x0101
                int r1 = fd.d.button_general_vendors
                android.view.View r4 = r2.findViewById(r1)
                r12 = r4
                androidx.appcompat.widget.AppCompatButton r12 = (androidx.appcompat.widget.AppCompatButton) r12
                if (r12 == 0) goto L_0x0101
                int r1 = fd.d.button_google_vendors
                android.view.View r4 = r2.findViewById(r1)
                r13 = r4
                androidx.appcompat.widget.AppCompatButton r13 = (androidx.appcompat.widget.AppCompatButton) r13
                if (r13 == 0) goto L_0x0101
                int r1 = fd.d.button_iab_vendors
                android.view.View r4 = r2.findViewById(r1)
                r14 = r4
                androidx.appcompat.widget.AppCompatButton r14 = (androidx.appcompat.widget.AppCompatButton) r14
                if (r14 == 0) goto L_0x0101
                int r1 = fd.d.consent_text
                android.view.View r4 = r2.findViewById(r1)
                r15 = r4
                android.widget.TextView r15 = (android.widget.TextView) r15
                if (r15 == 0) goto L_0x0101
                int r1 = fd.d.filter_vendors
                android.view.View r4 = r2.findViewById(r1)
                r16 = r4
                android.widget.ImageView r16 = (android.widget.ImageView) r16
                if (r16 == 0) goto L_0x0101
                int r1 = fd.d.footer_layout
                android.view.View r4 = r2.findViewById(r1)
                r17 = r4
                android.widget.RelativeLayout r17 = (android.widget.RelativeLayout) r17
                if (r17 == 0) goto L_0x0101
                int r1 = fd.d.leg_int_text
                android.view.View r4 = r2.findViewById(r1)
                r18 = r4
                android.widget.TextView r18 = (android.widget.TextView) r18
                if (r18 == 0) goto L_0x0101
                int r1 = fd.d.rv_vendors_list
                android.view.View r4 = r2.findViewById(r1)
                r19 = r4
                androidx.recyclerview.widget.RecyclerView r19 = (androidx.recyclerview.widget.RecyclerView) r19
                if (r19 == 0) goto L_0x0101
                int r1 = fd.d.search_bar_layout
                android.view.View r4 = r2.findViewById(r1)
                r20 = r4
                android.widget.LinearLayout r20 = (android.widget.LinearLayout) r20
                if (r20 == 0) goto L_0x0101
                int r1 = fd.d.search_vendor
                android.view.View r4 = r2.findViewById(r1)
                r21 = r4
                androidx.appcompat.widget.SearchView r21 = (androidx.appcompat.widget.SearchView) r21
                if (r21 == 0) goto L_0x0101
                int r1 = fd.d.tab_layout
                android.view.View r4 = r2.findViewById(r1)
                r22 = r4
                androidx.cardview.widget.CardView r22 = (androidx.cardview.widget.CardView) r22
                if (r22 == 0) goto L_0x0101
                int r1 = fd.d.vendor_allow_all_title
                android.view.View r4 = r2.findViewById(r1)
                r23 = r4
                android.widget.TextView r23 = (android.widget.TextView) r23
                if (r23 == 0) goto L_0x0101
                int r1 = fd.d.vendors_confirm_choices_btn
                android.view.View r4 = r2.findViewById(r1)
                r24 = r4
                android.widget.Button r24 = (android.widget.Button) r24
                if (r24 == 0) goto L_0x0101
                r25 = r2
                android.widget.RelativeLayout r25 = (android.widget.RelativeLayout) r25
                int r1 = fd.d.view2
                android.view.View r26 = r2.findViewById(r1)
                if (r26 == 0) goto L_0x0101
                int r1 = fd.d.view3
                android.view.View r27 = r2.findViewById(r1)
                if (r27 == 0) goto L_0x0101
                x.h r1 = new x.h
                r5 = r1
                r6 = r25
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
                x.c r2 = new x.c
                androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
                r2.<init>(r0, r1)
                return r2
            L_0x0101:
                android.content.res.Resources r0 = r2.getResources()
                java.lang.String r0 = r0.getResourceName(r1)
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r0 = r3.concat(r0)
                r1.<init>(r0)
                throw r1
            L_0x0113:
                android.content.res.Resources r0 = r0.getResources()
                java.lang.String r0 = r0.getResourceName(r1)
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r0 = r3.concat(r0)
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: u.k2.b.invoke(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment$initializeSearchView$1$1", "Landroidx/appcompat/widget/SearchView$m;", "", "query", "", "b", "newText", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements SearchView.m {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k2 f15210a;

        public c(k2 k2Var) {
            this.f15210a = k2Var;
        }

        public boolean a(@NotNull String str) {
            boolean z10;
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                k2 k2Var = this.f15210a;
                a aVar = k2.f15206f0;
                k2Var.R0().b("");
            } else {
                k2 k2Var2 = this.f15210a;
                a aVar2 = k2.f15206f0;
                k2Var2.R0().b(str);
            }
            return false;
        }

        public boolean b(@NotNull String str) {
            k2 k2Var = this.f15210a;
            a aVar = k2.f15206f0;
            k2Var.R0().b(str);
            return false;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends t implements Function0<Fragment> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ Fragment f15211l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f15211l = fragment;
        }

        public Object invoke() {
            return this.f15211l;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/b1;", "invoke", "()Landroidx/lifecycle/b1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends t implements Function0<b1> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ Function0 f15212l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f15212l = function0;
        }

        public Object invoke() {
            return (b1) this.f15212l.invoke();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "invoke", "()Landroidx/lifecycle/a1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends t implements Function0<a1> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ m f15213l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(m mVar) {
            super(0);
            this.f15213l = mVar;
        }

        public Object invoke() {
            return x0.d(this.f15213l).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Lo2/a;", "invoke", "()Lo2/a;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class g extends t implements Function0<o2.a> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ m f15214l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(Function0 function0, m mVar) {
            super(0);
            this.f15214l = mVar;
        }

        public Object invoke() {
            b1 a10 = x0.d(this.f15214l);
            o2.a aVar = null;
            androidx.lifecycle.l lVar = a10 instanceof androidx.lifecycle.l ? (androidx.lifecycle.l) a10 : null;
            if (lVar != null) {
                aVar = lVar.getDefaultViewModelCreationExtras();
            }
            return aVar == null ? a.C0185a.f13160b : aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "invoke", "()Landroidx/lifecycle/x0$b;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class h extends t implements Function0<x0.b> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ k2 f15215l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(k2 k2Var) {
            super(0);
            this.f15215l = k2Var;
        }

        public Object invoke() {
            return new d.a(this.f15215l.requireActivity().getApplication());
        }
    }

    public k2() {
        h hVar = new h(this);
        m b10 = o.b(q.NONE, new e(new d(this)));
        this.K = androidx.fragment.app.x0.c(this, n0.b(w.d.class), new f(b10), new g((Function0) null, b10), hVar);
        this.P = new k();
    }

    public static final void D0(k2 k2Var) {
        k2Var.R0().f();
    }

    public static final void E0(k2 k2Var, DialogInterface dialogInterface) {
        r.y yVar;
        r.c cVar;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        k2Var.P.n(k2Var.requireActivity(), bottomSheetDialog);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        m.k value = k2Var.R0().P.getValue();
        if (!(value == null || (yVar = value.f12222t) == null || (cVar = yVar.f14153a) == null)) {
            bottomSheetDialog.setTitle((CharSequence) cVar.f14003e);
        }
        bottomSheetDialog.setOnKeyListener(new j2(k2Var));
    }

    public static final void F0(k2 k2Var, View view) {
        k2Var.P.v(new d.b(13), k2Var.L);
        k2Var.a(3);
    }

    public static final void G0(k2 k2Var, Boolean bool) {
        k2Var.y0().f16034b.f16071c.setChecked(bool.booleanValue());
    }

    public static final void H0(k2 k2Var, String str, boolean z10, String str2) {
        boolean z11;
        w.d R0 = k2Var.R0();
        R0.getClass();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = R0.L;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(str2, str, z10);
        }
        R0.E(str2, str, z10);
        d.b bVar = new d.b(15);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        bVar.f10793e = str2;
        k2Var.P.v(bVar, k2Var.L);
        k2Var.P.v(bVar, k2Var.L);
        if (z10) {
            w.d R02 = k2Var.R0();
            R02.getClass();
            OTVendorUtils oTVendorUtils = R02.O;
            if (oTVendorUtils != null) {
                oTVendorUtils.updateSelectAllButtonStatus(str2);
                return;
            }
            return;
        }
        w.d R03 = k2Var.R0();
        R03.getClass();
        if (Intrinsics.a(str2, OTVendorListMode.IAB)) {
            z11 = R03.I();
        } else if (Intrinsics.a(str2, OTVendorListMode.GOOGLE)) {
            z11 = R03.c();
        } else {
            z11 = R03.H();
        }
        if (z11) {
            k2Var.y0().f16034b.f16071c.setChecked(z10);
        }
    }

    public static final void I0(k2 k2Var, List list) {
        i0 i0Var = k2Var.Y;
        if (i0Var == null) {
            i0Var = null;
        }
        i0Var.submitList(list);
    }

    public static final void J0(k2 k2Var, Map map) {
        k2Var.R0().a(map);
        k2Var.Y0(!map.isEmpty(), (m.k) x.d(k2Var.R0().P));
    }

    public static final void K0(k2 k2Var, m.k kVar) {
        String str;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        int i12;
        x.h hVar = k2Var.y0().f16034b;
        r.l lVar = kVar.f12204b.f14036t;
        boolean z12 = false;
        if ((!k2Var.R0().J() || !k2Var.R0().I()) && (!(!((Map) x.d(k2Var.R0().T)).isEmpty()) || !k2Var.R0().H())) {
            k2Var.Y0(false, kVar);
            str = lVar.c();
        } else {
            hVar.f16076h.getDrawable().setTint(Color.parseColor(kVar.f12205c));
            k2Var.Y0(true, kVar);
            OTLogger.a(3, "VendorsList", "selectedFilterMap = " + ((Map) x.d(k2Var.R0().S)).size());
            str = lVar.b();
        }
        hVar.f16076h.setContentDescription(str + lVar.a());
        x.h hVar2 = k2Var.y0().f16034b;
        k2Var.P.p(hVar2.f16077i, k2Var.requireContext());
        OTConfiguration oTConfiguration = k2Var.O;
        int i13 = 4;
        int i14 = 8;
        if (oTConfiguration == null) {
            hVar2.f16082n.setVisibility(8);
            hVar2.f16077i.setVisibility(4);
        } else {
            boolean isShowConfirmMyChoice = oTConfiguration.isShowConfirmMyChoice();
            Button button = hVar2.f16082n;
            if (isShowConfirmMyChoice) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            button.setVisibility(i12);
            RelativeLayout relativeLayout = hVar2.f16077i;
            if (!(!isShowConfirmMyChoice)) {
                i13 = 0;
            }
            relativeLayout.setVisibility(i13);
        }
        String C = k2Var.R0().C();
        hVar2.f16083o.setBackgroundColor(Color.parseColor(C));
        hVar2.f16077i.setBackgroundColor(Color.parseColor(C));
        hVar2.f16084p.setBackgroundColor(Color.parseColor(kVar.f12207e));
        hVar2.f16078j.setLayoutManager(new LinearLayoutManager(k2Var.requireContext()));
        x.h hVar3 = k2Var.y0().f16034b;
        if (e.f.g(k2Var.R0().C.w())) {
            boolean z13 = k2Var.R0().C.z();
            boolean c10 = k2Var.R0().C.f11543b.c();
            CardView cardView = hVar3.f16080l;
            if (z13 || c10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            cardView.setVisibility(i10);
            AppCompatButton appCompatButton = hVar3.f16073e;
            if (c10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            appCompatButton.setVisibility(i11);
            AppCompatButton appCompatButton2 = hVar3.f16074f;
            if (z13) {
                i14 = 0;
            }
            appCompatButton2.setVisibility(i14);
        }
        k2Var.S0(kVar);
        k2Var.a1(kVar);
        x.h hVar4 = k2Var.y0().f16034b;
        String str2 = kVar.f12217o;
        if (str2 != null) {
            hVar4.f16075g.setText(str2);
        }
        hVar4.f16074f.setText(kVar.f12218p);
        hVar4.f16071c.setContentDescription(kVar.f12219q);
        hVar4.f16071c.setChecked(true);
        k2Var.P0(true, kVar);
        r.f fVar = kVar.f12211i;
        Button button2 = hVar4.f16082n;
        w.d R0 = k2Var.R0();
        String str3 = ((m.k) x.d(R0.P)).f12211i.f14038b;
        if (str3 == null || str3.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str4 = null;
        if (!(!z10)) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = ((m.k) x.d(R0.P)).f12221s;
        }
        String str5 = kVar.f12212j;
        OTConfiguration oTConfiguration2 = k2Var.O;
        r.m mVar = fVar.f14037a;
        x.o(button2, mVar, oTConfiguration2);
        button2.setText(fVar.a());
        t.d.h(button2, mVar.f14060b);
        String c11 = fVar.c();
        if (c11 == null || c11.length() == 0) {
            z12 = true;
        }
        if (!z12) {
            str4 = c11;
        }
        if (str4 != null) {
            str5 = str4;
        }
        x.m(button2, str5);
        k.k(button2.getContext(), button2, fVar, str3, fVar.f14040d);
        hVar4.f16072d.setColorFilter(Color.parseColor(kVar.f12220r), PorterDuff.Mode.SRC_IN);
        TextView textView = k2Var.y0().f16034b.f16070b;
        r.y yVar = kVar.f12222t;
        textView.setTextColor(Color.parseColor(yVar.f14153a.f14001c));
        t.d.h(textView, yVar.f14153a.f13999a.f14060b);
        t.d.d(textView, yVar.f14153a.f13999a, k2Var.O);
        textView.setText(yVar.f14153a.f14003e);
        textView.setBackgroundColor(Color.parseColor(k2Var.R0().C()));
        TextView textView2 = k2Var.y0().f16034b.f16081m;
        textView2.setBackgroundColor(Color.parseColor(k2Var.R0().C()));
        t.d.b(textView2, kVar.f12223u, kVar.f12214l, k2Var.O, false, 8);
        k2Var.Y = new i0(kVar, k2Var.O, new l2(k2Var), new m2(k2Var));
        if (k2Var.R0().C.z()) {
            k2Var.Z = new s0(kVar, k2Var.O, new n2(k2Var), new o2(k2Var));
        }
        if (k2Var.R0().C.f11543b.c()) {
            k2Var.y0().f16034b.f16073e.setText(new e.m(k2Var.requireContext()).b().f11018a);
            if (!e.f.g(k2Var.R0().C.w())) {
                k2Var.R0().c(OTVendorListMode.GENERAL);
            }
            k2Var.f15208a0 = new p0(kVar, k2Var.O, k2Var.R0().C.f11543b.d(), new p2(k2Var), new q2(k2Var));
        }
        w.d R02 = k2Var.R0();
        if (R02.H()) {
            k2Var.f1(kVar);
        } else if (R02.c()) {
            k2Var.h1(kVar);
        } else {
            k2Var.i1(kVar);
        }
    }

    public static final void L0(k2 k2Var, m.k kVar, View view) {
        k2Var.i1(kVar);
    }

    public static final void M0(k2 k2Var, m.k kVar, CompoundButton compoundButton, boolean z10) {
        OTLogger.a(3, "OneTrust", "onCreateViewSetOnCheckedChangeListener " + z10);
        k2Var.P0(z10, kVar);
    }

    public static final void N0(k2 k2Var, x.h hVar, View view) {
        boolean isChecked = hVar.f16071c.isChecked();
        w.d R0 = k2Var.R0();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = R0.L;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateAllVendorsConsentLocal((String) x.d(R0.Q), isChecked);
        }
        R0.f();
    }

    public static final void O0(w.d dVar, k2 k2Var, Map map) {
        if (dVar.I()) {
            k2Var.a((Map<String, String>) map);
        }
    }

    public static final boolean Q0(k2 k2Var, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        k2Var.P.v(new d.b(13), k2Var.L);
        k2Var.a(3);
        return true;
    }

    public static final void T0(k2 k2Var) {
        k2Var.R0().f();
    }

    public static final void U0(k2 k2Var, View view) {
        w.d R0 = k2Var.R0();
        R0.getClass();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = R0.L;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        k2Var.P.v(new d.b(14), k2Var.L);
        d.b bVar = new d.b(17);
        bVar.f10792d = OTConsentInteractionType.VENDOR_LIST_CONFIRM;
        k2Var.P.v(bVar, k2Var.L);
        k2Var.a(1);
    }

    public static final void V0(k2 k2Var, List list) {
        s0 s0Var = k2Var.Z;
        if (s0Var == null) {
            s0Var = null;
        }
        s0Var.submitList(list);
    }

    public static final void W0(k2 k2Var, m.k kVar, View view) {
        k2Var.h1(kVar);
    }

    public static final void X0(w.d dVar, k2 k2Var, Map map) {
        if (!dVar.I()) {
            k2Var.a((Map<String, String>) map);
        }
    }

    public static final void b1(k2 k2Var, View view) {
        m0 m0Var = k2Var.S;
        m0 m0Var2 = null;
        if (m0Var == null) {
            m0Var = null;
        }
        if (!m0Var.isAdded()) {
            m0Var.f15225i0 = (String) x.d(k2Var.R0().Q);
            m0 m0Var3 = k2Var.S;
            if (m0Var3 != null) {
                m0Var2 = m0Var3;
            }
            m0Var2.show(k2Var.getParentFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        }
    }

    public static final void c1(k2 k2Var, List list) {
        p0 p0Var = k2Var.f15208a0;
        if (p0Var == null) {
            p0Var = null;
        }
        p0Var.submitList(list);
    }

    public static final void d1(k2 k2Var, m.k kVar, View view) {
        k2Var.f1(kVar);
    }

    public static final boolean e1(k2 k2Var) {
        k2Var.R0().b("");
        return false;
    }

    public static final void g1(k2 k2Var) {
        k2Var.y0().f16034b.f16079k.D(k2Var.R0().K, true);
    }

    public final void A0(String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        String str3 = null;
        if (Intrinsics.a(str2, OTVendorListMode.IAB)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = R0().L;
            if (oTPublishersHeadlessSDK2 != null) {
                jSONObject2 = oTPublishersHeadlessSDK2.getVendorDetails(str2, str);
            } else {
                jSONObject2 = null;
            }
            if (jSONObject2 == null && (oTPublishersHeadlessSDK = R0().L) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
        }
        boolean z10 = false;
        if (Intrinsics.a(str2, OTVendorListMode.IAB)) {
            y2 y2Var = this.T;
            if (y2Var == null) {
                y2Var = null;
            }
            if (!y2Var.isAdded() && getActivity() != null) {
                y2 y2Var2 = this.T;
                if (y2Var2 == null) {
                    y2Var2 = null;
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = R0().L;
                if (oTPublishersHeadlessSDK3 != null) {
                    y2Var2.f15336s0 = oTPublishersHeadlessSDK3;
                }
                y2Var2.U0 = this.L;
                y2Var2.setArguments(androidx.core.os.d.a(y.a("vendorId", str)));
                y2Var2.I0 = new a2(this);
                y2Var2.show(getParentFragmentManager(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            } else {
                return;
            }
        }
        if (Intrinsics.a(str2, OTVendorListMode.GENERAL)) {
            u uVar = this.X;
            if (uVar == null) {
                uVar = null;
            }
            if (!uVar.isAdded() && getActivity() != null) {
                u uVar2 = this.X;
                if (uVar2 == null) {
                    uVar2 = null;
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = R0().L;
                if (oTPublishersHeadlessSDK4 != null) {
                    uVar2.T = oTPublishersHeadlessSDK4;
                }
                uVar2.f15292t0 = this.L;
                uVar2.setArguments(androidx.core.os.d.a(y.a("vendorId", str)));
                uVar2.f15280h0 = new b2(this);
                uVar2.show(getParentFragmentManager(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
            } else {
                return;
            }
        }
        if (Intrinsics.a(str2, OTVendorListMode.GOOGLE)) {
            androidx.browser.customtabs.d a10 = new d.b().a();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = R0().L;
            if (oTPublishersHeadlessSDK5 != null) {
                jSONObject = oTPublishersHeadlessSDK5.getVendorDetails(str2, str);
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                str3 = x.B(jSONObject, "policyUrl");
            }
            if (str3 == null || str3.length() == 0) {
                z10 = true;
            }
            if (!z10) {
                Uri parse = Uri.parse(str3);
                Context context = getContext();
                if (context != null) {
                    a10.a(context, parse);
                }
            }
        }
    }

    public final void B0(m.k kVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        SearchView searchView = y0().f16034b.f16079k;
        r.a aVar = kVar.f12216n;
        boolean z14 = true;
        if (aVar.f13983i.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            searchView.setQueryHint(aVar.f13983i);
        }
        String str = aVar.f13976b;
        if (str == null || str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            ((EditText) searchView.findViewById(c0.f.D)).setTextColor(Color.parseColor(aVar.f13976b));
        }
        String str2 = aVar.f13977c;
        if (str2 == null || str2.length() == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            ((EditText) searchView.findViewById(c0.f.D)).setHintTextColor(Color.parseColor(aVar.f13977c));
        }
        String str3 = aVar.f13978d;
        if (str3 == null || str3.length() == 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z13) {
            ((ImageView) searchView.findViewById(c0.f.B)).setColorFilter(Color.parseColor(aVar.f13978d), PorterDuff.Mode.SRC_IN);
        }
        String str4 = aVar.f13980f;
        if (!(str4 == null || str4.length() == 0)) {
            z14 = false;
        }
        if (!z14) {
            ((ImageView) searchView.findViewById(c0.f.f8309y)).setColorFilter(Color.parseColor(aVar.f13980f), PorterDuff.Mode.SRC_IN);
        }
        int i10 = c0.f.f8310z;
        searchView.findViewById(i10).setBackgroundResource(fd.c.ot_search_border);
        String str5 = aVar.f13981g;
        String str6 = aVar.f13979e;
        String str7 = aVar.f13975a;
        String str8 = aVar.f13982h;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(str5), Color.parseColor(str6));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str7));
        gradientDrawable.setCornerRadius(Float.parseFloat(str8));
        searchView.findViewById(i10).setBackground(gradientDrawable);
    }

    public final void C0(m.k kVar, Button button, Button button2, Button button3) {
        boolean z10;
        boolean z11;
        x.h hVar = y0().f16034b;
        String str = kVar.f12211i.f14038b;
        w.d R0 = R0();
        String c10 = ((m.k) x.d(R0.P)).f12211i.c();
        boolean z12 = true;
        if (c10 == null || c10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = null;
        if (!(!z10)) {
            c10 = null;
        }
        if (c10 == null) {
            c10 = ((m.k) x.d(R0.P)).f12212j;
        }
        w.d R02 = R0();
        String str3 = ((m.k) x.d(R02.P)).f12213k.f14001c;
        if (str3 == null || str3.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            str2 = str3;
        }
        if (str2 == null) {
            str2 = ((m.k) x.d(R02.P)).f12214l;
        }
        x.m(button, c10);
        if (!(str == null || str.length() == 0)) {
            z12 = false;
        }
        if (!z12) {
            button.setBackgroundColor(Color.parseColor(str));
        }
        x.m(button2, str2);
        button2.setBackgroundColor(0);
        x.m(button3, str2);
        button3.setBackgroundColor(0);
        hVar.f16080l.setCardBackgroundColor(0);
    }

    public final void P0(boolean z10, m.k kVar) {
        String str;
        k kVar2;
        String str2;
        Context context;
        SwitchCompat switchCompat;
        x.h hVar = y0().f16034b;
        if (z10) {
            kVar2 = this.P;
            context = requireContext();
            switchCompat = hVar.f16071c;
            str2 = kVar.f12208f;
            str = kVar.f12209g;
        } else {
            kVar2 = this.P;
            context = requireContext();
            switchCompat = hVar.f16071c;
            str2 = kVar.f12208f;
            str = kVar.f12210h;
        }
        kVar2.m(context, switchCompat, str2, str);
    }

    public final w.d R0() {
        return (w.d) this.K.getValue();
    }

    public final void S0(m.k kVar) {
        x.h hVar = y0().f16034b;
        hVar.f16071c.setOnCheckedChangeListener(new r1(this, kVar));
        hVar.f16072d.setOnClickListener(new s1(this));
        hVar.f16082n.setOnClickListener(new t1(this));
        hVar.f16071c.setOnClickListener(new u1(this, hVar));
        hVar.f16076h.setOnClickListener(new v1(this));
        hVar.f16075g.setOnClickListener(new w1(this, kVar));
        hVar.f16074f.setOnClickListener(new x1(this, kVar));
        hVar.f16073e.setOnClickListener(new y1(this, kVar));
    }

    public final void Y0(boolean z10, m.k kVar) {
        String str;
        x.h hVar = y0().f16034b;
        if (z10) {
            str = kVar.f12205c;
        } else {
            str = kVar.f12206d;
        }
        if (str != null) {
            hVar.f16076h.getDrawable().setTint(Color.parseColor(str));
        }
    }

    @RequiresApi
    public final boolean Z0(int i10) {
        w.d R0 = R0();
        if (this.R == null) {
            this.R = new OTPublishersHeadlessSDK(getContext());
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.R;
        R0.getClass();
        R0.L = oTPublishersHeadlessSDK;
        R0.O = oTPublishersHeadlessSDK.getOtVendorUtils();
        if (!R0.G(i10)) {
            return false;
        }
        R0.S.observe(getViewLifecycleOwner(), new z1(R0, this));
        R0.T.observe(getViewLifecycleOwner(), new c2(R0, this));
        R0.P.observe(getViewLifecycleOwner(), new d2(this));
        R0.X.observe(getViewLifecycleOwner(), new e2(this));
        R0.Y.observe(getViewLifecycleOwner(), new f2(this));
        R0.Z.observe(getViewLifecycleOwner(), new g2(this));
        R0.R.observe(getViewLifecycleOwner(), new h2(this));
        return true;
    }

    public final void a(int i10) {
        dismiss();
        l.a aVar = this.Q;
        if (aVar != null) {
            aVar.a(i10);
        }
        ((Map) x.d(R0().S)).clear();
    }

    public final void a1(m.k kVar) {
        SearchView searchView = y0().f16034b.f16079k;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new c(this));
        searchView.setOnCloseListener(new q1(this));
        B0(kVar);
    }

    public final void c() {
        new Handler(Looper.getMainLooper()).post(new i2(this));
    }

    public final void f1(m.k kVar) {
        int i10;
        int i11;
        x.h hVar = y0().f16034b;
        R0().c(OTVendorListMode.GENERAL);
        R0().f();
        int i12 = 0;
        hVar.f16076h.setVisibility(0);
        hVar.f16079k.setVisibility(0);
        RecyclerView recyclerView = hVar.f16078j;
        p0 p0Var = this.f15208a0;
        if (p0Var == null) {
            p0Var = null;
        }
        recyclerView.setAdapter(p0Var);
        boolean z10 = kVar.f12215m;
        SwitchCompat switchCompat = hVar.f16071c;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        switchCompat.setVisibility(i10);
        TextView textView = hVar.f16081m;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        View view = hVar.f16084p;
        if (!z10) {
            i12 = 8;
        }
        view.setVisibility(i12);
        C0(kVar, hVar.f16073e, hVar.f16075g, hVar.f16074f);
        Y0(!((Map) x.d(R0().T)).isEmpty(), kVar);
    }

    public final void h1(m.k kVar) {
        x.h hVar = y0().f16034b;
        R0().c(OTVendorListMode.GOOGLE);
        R0().f();
        hVar.f16076h.setVisibility(8);
        hVar.f16079k.setVisibility(0);
        hVar.f16071c.setVisibility(0);
        hVar.f16081m.setVisibility(0);
        hVar.f16084p.setVisibility(0);
        RecyclerView recyclerView = hVar.f16078j;
        s0 s0Var = this.Z;
        if (s0Var == null) {
            s0Var = null;
        }
        recyclerView.setAdapter(s0Var);
        C0(kVar, hVar.f16074f, hVar.f16075g, hVar.f16073e);
    }

    public final void i1(m.k kVar) {
        x.h hVar = y0().f16034b;
        R0().c(OTVendorListMode.IAB);
        R0().f();
        hVar.f16076h.setVisibility(0);
        hVar.f16079k.setVisibility(0);
        hVar.f16071c.setVisibility(0);
        hVar.f16081m.setVisibility(0);
        hVar.f16084p.setVisibility(0);
        RecyclerView recyclerView = hVar.f16078j;
        i0 i0Var = this.Y;
        if (i0Var == null) {
            i0Var = null;
        }
        recyclerView.setAdapter(i0Var);
        C0(kVar, hVar.f16075g, hVar.f16073e, hVar.f16074f);
        Y0(R0().J(), kVar);
    }

    public void onCreate(Bundle bundle) {
        String str;
        d0<Map<String, String>> d0Var;
        super.onCreate(bundle);
        boolean z10 = true;
        setRetainInstance(true);
        w.d R0 = R0();
        Bundle arguments = getArguments();
        R0.getClass();
        if (arguments != null) {
            if (!arguments.containsKey("generalVendors") || !arguments.getBoolean("generalVendors")) {
                str = OTVendorListMode.IAB;
            } else {
                str = OTVendorListMode.GENERAL;
            }
            R0.c(str);
            String string = arguments.getString("PURPOSE_MAP");
            if (R0.I()) {
                d0Var = R0.S;
            } else {
                d0Var = R0.T;
            }
            Map value = d0Var.getValue();
            if (value != null && !value.isEmpty()) {
                z10 = false;
            }
            if (z10) {
                Map D = R0.D(string);
                if (D == null) {
                    D = new LinkedHashMap();
                }
                R0.a(D);
            }
        }
        s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string2 = sharedPreferences.getString("OT_UX_SDK_THEME", str2);
            if (b.c.o(string2)) {
                string2 = str2;
            }
            if (!string2.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string3 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str2);
                if (!b.c.o(string3)) {
                    str2 = string3;
                }
                if (!str2.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, fd.g.OTSDKTheme);
        }
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new o1(this));
        return onCreateDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.P.c(requireContext(), layoutInflater, viewGroup, fd.e.fragment_ot_vendors_list);
    }

    public void onDestroyView() {
        super.onDestroyView();
        OTVendorUtils oTVendorUtils = R0().O;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener((OTVendorUtils.ItemListener) null);
        }
        this.L = null;
    }

    @RequiresApi
    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!Z0(k.b(requireContext(), this.O))) {
            dismiss();
            return;
        }
        OTConfiguration oTConfiguration = this.O;
        y2 y2Var = new y2();
        Bundle bundle2 = new Bundle();
        bundle2.putString("string", OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        y2Var.setArguments(bundle2);
        y2Var.R0 = oTConfiguration;
        this.T = y2Var;
        OTConfiguration oTConfiguration2 = this.O;
        u uVar = new u();
        Bundle bundle3 = new Bundle();
        bundle3.putString("string", OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        uVar.setArguments(bundle3);
        uVar.f15287o0 = oTConfiguration2;
        this.X = uVar;
        c();
    }

    public final x.c y0() {
        return (x.c) this.I.a(this, f15207g0[0]);
    }

    public final void z0(@NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.R = oTPublishersHeadlessSDK;
    }

    public final void a(Map<String, String> map) {
        OTConfiguration oTConfiguration = this.O;
        m0 m0Var = new m0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        m0Var.setArguments(bundle);
        m0Var.Z = map;
        m0Var.Y = map;
        m0Var.f15222f0 = oTConfiguration;
        m0Var.f15225i0 = (String) x.d(R0().Q);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = R0().L;
        if (oTPublishersHeadlessSDK != null) {
            m0Var.T = oTPublishersHeadlessSDK;
        }
        m0Var.X = new p1(this);
        this.S = m0Var;
    }
}
