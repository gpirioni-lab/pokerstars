package u;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets$Type;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.UI.Helper.FragmentViewBindingDelegate;
import e.x;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import n.k;
import o2.a;
import org.jetbrains.annotations.NotNull;
import r.u;
import sk.m;
import sk.y;
import w.a;

@Metadata(bv = {}, d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0001iB\u0007¢\u0006\u0004\bg\u0010hJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J$\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001a\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\"\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0002J\u001a\u0010#\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010$\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\"\u0010%\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010'\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\"\u0010(\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\"\u0010)\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010.\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u00100\u001a\u00020\u0005H\u0002J\b\u00101\u001a\u00020\u0005H\u0002J\u0018\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u00105\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u00106\u001a\u00020\u0005H\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u000207H\u0016J\u0010\u00109\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010:\u001a\u00020\u0005H\u0002J\b\u0010;\u001a\u00020\u0005H\u0002J\u000e\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020<J\u0010\u0010@\u001a\u00020\u00052\u0006\u0010?\u001a\u000207H\u0002J\u0014\u0010D\u001a\u00020\u0005*\u00020A2\u0006\u0010C\u001a\u00020BH\u0002R\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020H8BX\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020a8BX\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e¨\u0006j"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/UI/OTInteractionListener;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/app/Dialog;", "onCreateDialog", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "onDestroyView", "", "interactionType", "allSDKViewDismissed", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "bannerData", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "otBannerUIProperty", "configureBannerAdditionalDescription", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "otGlobalUIProperty", "configureBannerButtons", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/CloseButtonProperty;", "closeButtonProperty", "configureBannerCloseButton", "configureBannerCloseButtonText", "configureBannerDescriptions", "configureBannerElements", "configureBannerLogo", "configureBannerTitles", "configureButtons", "configureCookiesButtons", "configureLayouts", "configureSmallBannerCloseButton", "configureSmallBannerElements", "configureSmallBannerTitle", "initializeFragments", "initializeOnClicks", "initializeViewModel", "onAcceptCookiesClicked", "", "saveDefaultState", "onCloseBannerClicked", "onCloseButtonClicked", "onCookiesSettingClicked", "", "onInteraction", "onPrivacyClicked", "onRejectClicked", "onShowVendorsClicked", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "setEventListener", "orientation", "setupFullHeight", "Landroid/widget/ImageView;", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/LogoProperty;", "logoProperty", "showLogo", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behaviour", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", "binding$delegate", "Lcom/onetrust/otpublishers/headless/UI/Helper/FragmentViewBindingDelegate;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", "binding", "Landroid/widget/FrameLayout;", "bottomSheet", "Landroid/widget/FrameLayout;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPCFragment;", "preferenceCenterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTPCFragment;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "vendorsListFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "viewModel$delegate", "Lsk/m;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "viewModel", "<init>", "()V", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class q extends BottomSheetDialogFragment implements l.a {
    @NotNull
    public static final a Y = new a();
    public static final /* synthetic */ l<Object>[] Z = {n0.j(new e0(q.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", 0))};
    @NotNull
    public final FragmentViewBindingDelegate I = x.c(this, b.f15255a);
    @NotNull
    public final m K;
    public d.a L;
    public OTConfiguration O;
    public k2 P;
    public j0 Q;
    @NotNull
    public final k R;
    public BottomSheetBehavior<View> S;
    public FrameLayout T;
    public BottomSheetDialog X;

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment$Companion;", "", "", "fragmentTag", "Lcom/onetrust/otpublishers/headless/Internal/Event/EventListenerSetter;", "eventListenerSetter", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment;", "newInstance", "", "INTERACTION_CLOSE_PC", "I", "INTERACTION_CLOSE_UCP_OPTIONS", "INTERACTION_CLOSE_UI", "INTERACTION_CLOSE_VL", "INTERACTION_REFRESH_PC", "TAG", "Ljava/lang/String;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class b extends p implements Function1<View, x.a> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f15255a = new b();

        public b() {
            super(1, x.a.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtBannerBinding;", 0);
        }

        public Object invoke(Object obj) {
            View view = (View) obj;
            int i10 = fd.d.alert_notice_text;
            TextView textView = (TextView) view.findViewById(i10);
            if (textView != null) {
                i10 = fd.d.banner_additional_desc_after_desc;
                TextView textView2 = (TextView) view.findViewById(i10);
                if (textView2 != null) {
                    i10 = fd.d.banner_additional_desc_after_dpd;
                    TextView textView3 = (TextView) view.findViewById(i10);
                    if (textView3 != null) {
                        i10 = fd.d.banner_additional_desc_after_title;
                        TextView textView4 = (TextView) view.findViewById(i10);
                        if (textView4 != null) {
                            i10 = fd.d.banner_IAB_desc;
                            TextView textView5 = (TextView) view.findViewById(i10);
                            if (textView5 != null) {
                                i10 = fd.d.banner_IAB_title;
                                TextView textView6 = (TextView) view.findViewById(i10);
                                if (textView6 != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) view;
                                    i10 = fd.d.banner_logo;
                                    ImageView imageView = (ImageView) view.findViewById(i10);
                                    if (imageView != null) {
                                        i10 = fd.d.banner_title;
                                        TextView textView7 = (TextView) view.findViewById(i10);
                                        if (textView7 != null) {
                                            i10 = fd.d.banner_top_layout;
                                            LinearLayout linearLayout = (LinearLayout) view.findViewById(i10);
                                            if (linearLayout != null) {
                                                i10 = fd.d.btn_accept_cookies;
                                                Button button = (Button) view.findViewById(i10);
                                                if (button != null) {
                                                    i10 = fd.d.btn_reject_cookies;
                                                    Button button2 = (Button) view.findViewById(i10);
                                                    if (button2 != null) {
                                                        i10 = fd.d.button_layout;
                                                        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i10);
                                                        if (linearLayout2 != null) {
                                                            i10 = fd.d.close_banner;
                                                            ImageView imageView2 = (ImageView) view.findViewById(i10);
                                                            if (imageView2 != null) {
                                                                i10 = fd.d.close_banner_button;
                                                                Button button3 = (Button) view.findViewById(i10);
                                                                if (button3 != null) {
                                                                    i10 = fd.d.close_banner_text;
                                                                    TextView textView8 = (TextView) view.findViewById(i10);
                                                                    if (textView8 != null) {
                                                                        i10 = fd.d.cookie_policy_banner;
                                                                        TextView textView9 = (TextView) view.findViewById(i10);
                                                                        if (textView9 != null) {
                                                                            i10 = fd.d.cookies_setting;
                                                                            TextView textView10 = (TextView) view.findViewById(i10);
                                                                            if (textView10 != null) {
                                                                                i10 = fd.d.cookies_setting_button;
                                                                                Button button4 = (Button) view.findViewById(i10);
                                                                                if (button4 != null) {
                                                                                    i10 = fd.d.cookies_text_layout;
                                                                                    ScrollView scrollView = (ScrollView) view.findViewById(i10);
                                                                                    if (scrollView != null) {
                                                                                        i10 = fd.d.floating_button_layout;
                                                                                        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i10);
                                                                                        if (linearLayout3 != null) {
                                                                                            i10 = fd.d.show_vendors_list;
                                                                                            TextView textView11 = (TextView) view.findViewById(i10);
                                                                                            if (textView11 != null) {
                                                                                                i10 = fd.d.small_banner_close;
                                                                                                ImageView imageView3 = (ImageView) view.findViewById(i10);
                                                                                                if (imageView3 != null) {
                                                                                                    i10 = fd.d.small_banner_title;
                                                                                                    TextView textView12 = (TextView) view.findViewById(i10);
                                                                                                    if (textView12 != null) {
                                                                                                        i10 = fd.d.small_banner_top_layout;
                                                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(i10);
                                                                                                        if (relativeLayout2 != null) {
                                                                                                            return new x.a(relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout, imageView, textView7, linearLayout, button, button2, linearLayout2, imageView2, button3, textView8, textView9, textView10, button4, scrollView, linearLayout3, textView11, imageView3, textView12, relativeLayout2);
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
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class c extends t implements Function0<Fragment> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ Fragment f15256l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f15256l = fragment;
        }

        public Object invoke() {
            return this.f15256l;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/b1;", "invoke", "()Landroidx/lifecycle/b1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends t implements Function0<b1> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ Function0 f15257l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f15257l = function0;
        }

        @NotNull
        /* renamed from: b */
        public final b1 invoke() {
            return (b1) this.f15257l.invoke();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "invoke", "()Landroidx/lifecycle/a1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends t implements Function0<a1> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ m f15258l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(m mVar) {
            super(0);
            this.f15258l = mVar;
        }

        public Object invoke() {
            return x0.d(this.f15258l).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Lo2/a;", "invoke", "()Lo2/a;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends t implements Function0<o2.a> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ m f15259l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, m mVar) {
            super(0);
            this.f15259l = mVar;
        }

        public Object invoke() {
            b1 a10 = x0.d(this.f15259l);
            o2.a aVar = null;
            androidx.lifecycle.l lVar = a10 instanceof androidx.lifecycle.l ? (androidx.lifecycle.l) a10 : null;
            if (lVar != null) {
                aVar = lVar.getDefaultViewModelCreationExtras();
            }
            return aVar == null ? a.C0185a.f13160b : aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "invoke", "()Landroidx/lifecycle/x0$b;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class g extends t implements Function0<x0.b> {

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ q f15260l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(q qVar) {
            super(0);
            this.f15260l = qVar;
        }

        public Object invoke() {
            return new a.C0213a(this.f15260l.requireActivity().getApplication());
        }
    }

    public q() {
        g gVar = new g(this);
        m b10 = o.b(sk.q.NONE, new d(new c(this)));
        this.K = androidx.fragment.app.x0.c(this, n0.b(w.a.class), new e(b10), new f((Function0) null, b10), gVar);
        this.R = new k();
    }

    public static final void C0(q qVar, DialogInterface dialogInterface) {
        qVar.X = (BottomSheetDialog) dialogInterface;
        if (v.b.i(qVar.getContext(), "OT_BANNERonCreateDialog")) {
            qVar.b(qVar.getResources().getConfiguration().orientation);
        }
        BottomSheetDialog bottomSheetDialog = qVar.X;
        qVar.T = bottomSheetDialog != null ? (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet) : null;
        BottomSheetDialog bottomSheetDialog2 = qVar.X;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog3 = qVar.X;
        if (bottomSheetDialog3 != null) {
            bottomSheetDialog3.setOnKeyListener(new i(qVar));
        }
    }

    public static final void D0(q qVar, View view) {
        qVar.G0(true, OTConsentInteractionType.BANNER_CLOSE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:193:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x0309  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x0331  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0334  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x033e  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x0341  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0348  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x037b  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0385  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x038c  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x03a8  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x03aa  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x03d4  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x03d6  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x03d9  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x03db  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x03ff  */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x0406  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x0427  */
    /* JADX WARNING: Removed duplicated region for block: B:376:0x059a  */
    /* JADX WARNING: Removed duplicated region for block: B:379:0x05e5  */
    /* JADX WARNING: Removed duplicated region for block: B:396:0x061f  */
    /* JADX WARNING: Removed duplicated region for block: B:401:0x063d  */
    /* JADX WARNING: Removed duplicated region for block: B:402:0x0640  */
    /* JADX WARNING: Removed duplicated region for block: B:405:0x0648  */
    /* JADX WARNING: Removed duplicated region for block: B:406:0x064a  */
    /* JADX WARNING: Removed duplicated region for block: B:409:0x0657  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void E0(u.q r19, m.a r20) {
        /*
            r0 = r19
            r1 = r20
            r.u r2 = r1.f12136t
            r0.B0(r2)
            r.u r2 = r1.f12136t
            x.a r3 = r19.y0()
            java.lang.String r2 = r2.f14095b
            java.lang.String r4 = "one_third"
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r4, r2)
            r5 = 3
            r6 = -2
            r7 = 0
            if (r2 == 0) goto L_0x0066
            android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
            r8 = -1
            r2.<init>(r8, r6)
            android.widget.RelativeLayout r8 = r3.f16029y
            int r8 = r8.getId()
            r2.addRule(r5, r8)
            android.widget.LinearLayout r8 = r3.f16018n
            int r8 = r8.getId()
            r9 = 2
            r2.addRule(r9, r8)
            android.widget.ScrollView r8 = r3.f16025u
            r8.setLayoutParams(r2)
            android.content.res.Resources r2 = r19.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            int r2 = r2.orientation
            if (r2 != r9) goto L_0x004d
            android.content.res.Resources r2 = r19.getResources()
            int r8 = fd.b.ot_button_layout_padding
            goto L_0x0053
        L_0x004d:
            android.content.res.Resources r2 = r19.getResources()
            int r8 = fd.b.ot_margin_very_small
        L_0x0053:
            int r2 = r2.getDimensionPixelSize(r8)
            android.content.res.Resources r8 = r19.getResources()
            int r9 = fd.b.ot_margin_text
            int r8 = r8.getDimensionPixelSize(r9)
            android.widget.LinearLayout r3 = r3.f16018n
            r3.setPadding(r8, r7, r8, r2)
        L_0x0066:
            r.u r2 = r1.f12136t
            x.a r3 = r19.y0()
            android.widget.RelativeLayout r3 = r3.f16029y
            w.a r8 = r19.I0()
            androidx.lifecycle.d0<m.a> r8 = r8.K
            java.lang.Object r8 = r8.getValue()
            m.a r8 = (m.a) r8
            if (r8 == 0) goto L_0x0083
            r.u r8 = r8.f12136t
            if (r8 == 0) goto L_0x0083
            java.lang.String r8 = r8.f14095b
            goto L_0x0084
        L_0x0083:
            r8 = 0
        L_0x0084:
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r4, r8)
            r10 = 8
            if (r8 == 0) goto L_0x008e
            r8 = 0
            goto L_0x0090
        L_0x008e:
            r8 = 8
        L_0x0090:
            r3.setVisibility(r8)
            java.lang.String r3 = r2.f14095b
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r4, r3)
            r8 = 1
            if (r3 == 0) goto L_0x014b
            x.a r3 = r19.y0()
            android.widget.ImageView r3 = r3.f16027w
            r.h r11 = r2.f14101h
            w.a r12 = r19.I0()
            androidx.lifecycle.d0<m.a> r13 = r12.K
            java.lang.Object r13 = r13.getValue()
            m.a r13 = (m.a) r13
            if (r13 == 0) goto L_0x00bd
            r.u r13 = r13.f12136t
            if (r13 == 0) goto L_0x00bd
            r.h r13 = r13.f14101h
            if (r13 == 0) goto L_0x00bd
            java.lang.String r13 = r13.f14054e
            goto L_0x00be
        L_0x00bd:
            r13 = 0
        L_0x00be:
            if (r13 == 0) goto L_0x00c9
            int r14 = r13.length()
            if (r14 != 0) goto L_0x00c7
            goto L_0x00c9
        L_0x00c7:
            r14 = 0
            goto L_0x00ca
        L_0x00c9:
            r14 = 1
        L_0x00ca:
            r14 = r14 ^ r8
            if (r14 == 0) goto L_0x00ce
            goto L_0x00cf
        L_0x00ce:
            r13 = 0
        L_0x00cf:
            if (r13 != 0) goto L_0x00df
            androidx.lifecycle.d0<m.a> r12 = r12.K
            java.lang.Object r12 = r12.getValue()
            m.a r12 = (m.a) r12
            if (r12 == 0) goto L_0x00de
            java.lang.String r13 = r12.f12124h
            goto L_0x00df
        L_0x00de:
            r13 = 0
        L_0x00df:
            int r12 = android.graphics.Color.parseColor(r13)
            r3.setColorFilter(r12)
            r3.setVisibility(r7)
            java.lang.String r11 = r11.f14051b
            r3.setContentDescription(r11)
            x.a r3 = r19.y0()
            android.widget.TextView r3 = r3.f16028x
            r.c r2 = r2.f14096c
            int r11 = r2.f14004f
            if (r11 != 0) goto L_0x00fc
            r11 = 1
            goto L_0x00fd
        L_0x00fc:
            r11 = 0
        L_0x00fd:
            if (r11 == 0) goto L_0x0101
            r11 = 0
            goto L_0x0103
        L_0x0101:
            r11 = 8
        L_0x0103:
            r3.setVisibility(r11)
            w.a r11 = r19.I0()
            androidx.lifecycle.d0<m.a> r12 = r11.K
            java.lang.Object r12 = r12.getValue()
            m.a r12 = (m.a) r12
            if (r12 == 0) goto L_0x011f
            r.u r12 = r12.f12136t
            if (r12 == 0) goto L_0x011f
            r.c r12 = r12.f14096c
            if (r12 == 0) goto L_0x011f
            java.lang.String r12 = r12.f14001c
            goto L_0x0120
        L_0x011f:
            r12 = 0
        L_0x0120:
            if (r12 == 0) goto L_0x012b
            int r13 = r12.length()
            if (r13 != 0) goto L_0x0129
            goto L_0x012b
        L_0x0129:
            r13 = 0
            goto L_0x012c
        L_0x012b:
            r13 = 1
        L_0x012c:
            r13 = r13 ^ r8
            if (r13 == 0) goto L_0x0130
            goto L_0x0131
        L_0x0130:
            r12 = 0
        L_0x0131:
            if (r12 != 0) goto L_0x0141
            androidx.lifecycle.d0<m.a> r11 = r11.K
            java.lang.Object r11 = r11.getValue()
            m.a r11 = (m.a) r11
            if (r11 == 0) goto L_0x0140
            java.lang.String r12 = r11.f12124h
            goto L_0x0141
        L_0x0140:
            r12 = 0
        L_0x0141:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r11 = r0.O
            t.d.c(r3, r2, r12, r8, r11)
            java.lang.String r2 = r2.f14003e
            t.d.a(r3, r2)
        L_0x014b:
            r.u r2 = r1.f12136t
            r.v r3 = r1.f12137u
            x.a r11 = r19.y0()
            android.widget.LinearLayout r12 = r11.f16015k
            w.a r13 = r19.I0()
            androidx.lifecycle.d0<m.a> r13 = r13.K
            java.lang.Object r13 = r13.getValue()
            m.a r13 = (m.a) r13
            if (r13 == 0) goto L_0x016a
            r.u r13 = r13.f12136t
            if (r13 == 0) goto L_0x016a
            java.lang.String r13 = r13.f14095b
            goto L_0x016b
        L_0x016a:
            r13 = 0
        L_0x016b:
            boolean r13 = kotlin.jvm.internal.Intrinsics.a(r4, r13)
            r13 = r13 ^ r8
            if (r13 == 0) goto L_0x0174
            r13 = 0
            goto L_0x0176
        L_0x0174:
            r13 = 8
        L_0x0176:
            r12.setVisibility(r13)
            w.a r12 = r19.I0()
            androidx.lifecycle.d0<m.a> r13 = r12.K
            java.lang.Object r13 = r13.getValue()
            m.a r13 = (m.a) r13
            if (r13 == 0) goto L_0x018e
            r.u r13 = r13.f12136t
            if (r13 == 0) goto L_0x018e
            java.lang.String r13 = r13.f14094a
            goto L_0x018f
        L_0x018e:
            r13 = 0
        L_0x018f:
            if (r13 == 0) goto L_0x019a
            int r14 = r13.length()
            if (r14 != 0) goto L_0x0198
            goto L_0x019a
        L_0x0198:
            r14 = 0
            goto L_0x019b
        L_0x019a:
            r14 = 1
        L_0x019b:
            r14 = r14 ^ r8
            if (r14 == 0) goto L_0x019f
            goto L_0x01a0
        L_0x019f:
            r13 = 0
        L_0x01a0:
            if (r13 != 0) goto L_0x01b0
            androidx.lifecycle.d0<m.a> r12 = r12.K
            java.lang.Object r12 = r12.getValue()
            m.a r12 = (m.a) r12
            if (r12 == 0) goto L_0x01af
            java.lang.String r13 = r12.f12127k
            goto L_0x01b0
        L_0x01af:
            r13 = 0
        L_0x01b0:
            if (r13 == 0) goto L_0x01bb
            int r12 = r13.length()
            if (r12 != 0) goto L_0x01b9
            goto L_0x01bb
        L_0x01b9:
            r12 = 0
            goto L_0x01bc
        L_0x01bb:
            r12 = 1
        L_0x01bc:
            if (r12 != 0) goto L_0x01c7
            android.widget.RelativeLayout r12 = r11.f16012h
            int r13 = android.graphics.Color.parseColor(r13)
            r12.setBackgroundColor(r13)
        L_0x01c7:
            w.a r12 = r19.I0()
            androidx.lifecycle.d0<m.a> r13 = r12.K
            java.lang.Object r13 = r13.getValue()
            m.a r13 = (m.a) r13
            if (r13 == 0) goto L_0x01e0
            r.u r13 = r13.f12136t
            if (r13 == 0) goto L_0x01e0
            r.h r13 = r13.f14101h
            if (r13 == 0) goto L_0x01e0
            java.lang.String r13 = r13.f14054e
            goto L_0x01e1
        L_0x01e0:
            r13 = 0
        L_0x01e1:
            if (r13 == 0) goto L_0x01ec
            int r14 = r13.length()
            if (r14 != 0) goto L_0x01ea
            goto L_0x01ec
        L_0x01ea:
            r14 = 0
            goto L_0x01ed
        L_0x01ec:
            r14 = 1
        L_0x01ed:
            r14 = r14 ^ r8
            if (r14 == 0) goto L_0x01f1
            goto L_0x01f2
        L_0x01f1:
            r13 = 0
        L_0x01f2:
            if (r13 != 0) goto L_0x0202
            androidx.lifecycle.d0<m.a> r12 = r12.K
            java.lang.Object r12 = r12.getValue()
            m.a r12 = (m.a) r12
            if (r12 == 0) goto L_0x0201
            java.lang.String r13 = r12.f12124h
            goto L_0x0202
        L_0x0201:
            r13 = 0
        L_0x0202:
            boolean r12 = b.c.o(r13)
            if (r12 != 0) goto L_0x0215
            android.widget.ImageView r12 = r11.f16019o
            android.graphics.drawable.Drawable r12 = r12.getDrawable()
            int r13 = android.graphics.Color.parseColor(r13)
            r12.setTint(r13)
        L_0x0215:
            r.c r12 = r2.f14098e
            boolean r13 = e.x.y(r12)
            if (r13 == 0) goto L_0x0225
            android.widget.TextView r13 = r11.f16006b
            java.lang.String r12 = r12.f14003e
            t.d.a(r13, r12)
            goto L_0x022a
        L_0x0225:
            android.widget.TextView r12 = r11.f16006b
            r12.setVisibility(r10)
        L_0x022a:
            android.widget.TextView r11 = r11.f16022r
            r.u r12 = r1.f12136t
            r.o r12 = r12.f14105l
            java.lang.String r12 = r12.f14067d
            boolean r12 = java.lang.Boolean.parseBoolean(r12)
            if (r12 == 0) goto L_0x023a
            r12 = 0
            goto L_0x023c
        L_0x023a:
            r12 = 8
        L_0x023c:
            r11.setVisibility(r12)
            r.o r12 = r2.f14105l
            r.c r12 = r12.f14064a
            java.lang.String r12 = r12.f14003e
            r11.setText(r12)
            x.a r11 = r19.y0()
            android.widget.TextView r12 = r11.f16014j
            r.c r13 = r2.f14096c
            w.a r14 = r19.I0()
            androidx.lifecycle.d0<m.a> r15 = r14.K
            java.lang.Object r15 = r15.getValue()
            m.a r15 = (m.a) r15
            if (r15 == 0) goto L_0x0269
            r.u r15 = r15.f12136t
            if (r15 == 0) goto L_0x0269
            r.c r15 = r15.f14096c
            if (r15 == 0) goto L_0x0269
            java.lang.String r15 = r15.f14001c
            goto L_0x026a
        L_0x0269:
            r15 = 0
        L_0x026a:
            if (r15 == 0) goto L_0x0276
            int r16 = r15.length()
            if (r16 != 0) goto L_0x0273
            goto L_0x0276
        L_0x0273:
            r16 = 0
            goto L_0x0278
        L_0x0276:
            r16 = 1
        L_0x0278:
            r16 = r16 ^ 1
            if (r16 == 0) goto L_0x027d
            goto L_0x027e
        L_0x027d:
            r15 = 0
        L_0x027e:
            if (r15 != 0) goto L_0x028e
            androidx.lifecycle.d0<m.a> r14 = r14.K
            java.lang.Object r14 = r14.getValue()
            m.a r14 = (m.a) r14
            if (r14 == 0) goto L_0x028d
            java.lang.String r15 = r14.f12124h
            goto L_0x028e
        L_0x028d:
            r15 = 0
        L_0x028e:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r14 = r0.O
            t.d.c(r12, r13, r15, r8, r14)
            java.lang.String r13 = r2.f14095b
            boolean r13 = kotlin.jvm.internal.Intrinsics.a(r4, r13)
            if (r13 == 0) goto L_0x029f
            r12.setVisibility(r10)
            goto L_0x02ab
        L_0x029f:
            r.c r13 = r2.f14096c
            java.lang.String r14 = r13.f14003e
            int r13 = r13.f14004f
            r12.setVisibility(r13)
            t.d.a(r12, r14)
        L_0x02ab:
            android.widget.TextView r11 = r11.f16011g
            r.c r12 = r2.f14097d
            w.a r13 = r19.I0()
            androidx.lifecycle.d0<m.a> r14 = r13.K
            java.lang.Object r14 = r14.getValue()
            m.a r14 = (m.a) r14
            if (r14 == 0) goto L_0x02c8
            r.u r14 = r14.f12136t
            if (r14 == 0) goto L_0x02c8
            r.c r14 = r14.f14097d
            if (r14 == 0) goto L_0x02c8
            java.lang.String r14 = r14.f14001c
            goto L_0x02c9
        L_0x02c8:
            r14 = 0
        L_0x02c9:
            if (r14 == 0) goto L_0x02d4
            int r15 = r14.length()
            if (r15 != 0) goto L_0x02d2
            goto L_0x02d4
        L_0x02d2:
            r15 = 0
            goto L_0x02d5
        L_0x02d4:
            r15 = 1
        L_0x02d5:
            r15 = r15 ^ r8
            if (r15 == 0) goto L_0x02d9
            goto L_0x02da
        L_0x02d9:
            r14 = 0
        L_0x02da:
            if (r14 != 0) goto L_0x02ea
            androidx.lifecycle.d0<m.a> r13 = r13.K
            java.lang.Object r13 = r13.getValue()
            m.a r13 = (m.a) r13
            if (r13 == 0) goto L_0x02e9
            java.lang.String r14 = r13.f12124h
            goto L_0x02ea
        L_0x02e9:
            r14 = 0
        L_0x02ea:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13 = r0.O
            t.d.c(r11, r12, r14, r8, r13)
            boolean r12 = r20.b()
            if (r12 == 0) goto L_0x0304
            java.lang.String r12 = r1.f12134r
            int r12 = r12.length()
            if (r12 <= 0) goto L_0x02ff
            r12 = 1
            goto L_0x0300
        L_0x02ff:
            r12 = 0
        L_0x0300:
            if (r12 == 0) goto L_0x0304
            r12 = 1
            goto L_0x0305
        L_0x0304:
            r12 = 0
        L_0x0305:
            if (r12 == 0) goto L_0x0309
            r12 = 0
            goto L_0x030b
        L_0x0309:
            r12 = 8
        L_0x030b:
            r11.setVisibility(r12)
            java.lang.String r12 = r1.f12134r
            t.d.a(r11, r12)
            x.a r11 = r19.y0()
            r.c r12 = r2.f14098e
            android.widget.TextView r13 = r11.f16006b
            w.a r14 = r19.I0()
            androidx.lifecycle.d0<m.a> r15 = r14.K
            java.lang.Object r15 = r15.getValue()
            m.a r15 = (m.a) r15
            if (r15 == 0) goto L_0x0334
            r.u r15 = r15.f12136t
            if (r15 == 0) goto L_0x0334
            r.c r15 = r15.f14098e
            if (r15 == 0) goto L_0x0334
            java.lang.String r15 = r15.f14001c
            goto L_0x0335
        L_0x0334:
            r15 = 0
        L_0x0335:
            if (r15 == 0) goto L_0x0341
            int r16 = r15.length()
            if (r16 != 0) goto L_0x033e
            goto L_0x0341
        L_0x033e:
            r16 = 0
            goto L_0x0343
        L_0x0341:
            r16 = 1
        L_0x0343:
            r16 = r16 ^ 1
            if (r16 == 0) goto L_0x0348
            goto L_0x0349
        L_0x0348:
            r15 = 0
        L_0x0349:
            if (r15 != 0) goto L_0x0359
            androidx.lifecycle.d0<m.a> r14 = r14.K
            java.lang.Object r14 = r14.getValue()
            m.a r14 = (m.a) r14
            if (r14 == 0) goto L_0x0358
            java.lang.String r15 = r14.f12124h
            goto L_0x0359
        L_0x0358:
            r15 = 0
        L_0x0359:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r14 = r0.O
            t.d.c(r13, r12, r15, r7, r14)
            android.widget.TextView r11 = r11.f16010f
            r.c r12 = r2.f14099f
            w.a r13 = r19.I0()
            androidx.lifecycle.d0<m.a> r14 = r13.K
            java.lang.Object r14 = r14.getValue()
            m.a r14 = (m.a) r14
            if (r14 == 0) goto L_0x037b
            r.u r14 = r14.f12136t
            if (r14 == 0) goto L_0x037b
            r.c r14 = r14.f14099f
            if (r14 == 0) goto L_0x037b
            java.lang.String r14 = r14.f14001c
            goto L_0x037c
        L_0x037b:
            r14 = 0
        L_0x037c:
            if (r14 == 0) goto L_0x0387
            int r15 = r14.length()
            if (r15 != 0) goto L_0x0385
            goto L_0x0387
        L_0x0385:
            r15 = 0
            goto L_0x0388
        L_0x0387:
            r15 = 1
        L_0x0388:
            r15 = r15 ^ r8
            if (r15 == 0) goto L_0x038c
            goto L_0x038d
        L_0x038c:
            r14 = 0
        L_0x038d:
            if (r14 != 0) goto L_0x039d
            androidx.lifecycle.d0<m.a> r13 = r13.K
            java.lang.Object r13 = r13.getValue()
            m.a r13 = (m.a) r13
            if (r13 == 0) goto L_0x039c
            java.lang.String r14 = r13.f12124h
            goto L_0x039d
        L_0x039c:
            r14 = 0
        L_0x039d:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13 = r0.O
            t.d.c(r11, r12, r14, r7, r13)
            boolean r12 = r20.b()
            if (r12 == 0) goto L_0x03aa
            r12 = 0
            goto L_0x03ac
        L_0x03aa:
            r12 = 8
        L_0x03ac:
            r11.setVisibility(r12)
            w.a r12 = r19.I0()
            java.lang.String r12 = r12.b()
            r11.setText(r12)
            x.a r11 = r19.y0()
            android.widget.TextView r12 = r11.f16026v
            r.o r13 = r2.f14106m
            r.c r13 = r13.f14064a
            r.o r14 = r2.f14106m
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r15 = r0.O
            t.d.e(r12, r14, r3, r1, r15)
            java.lang.String r14 = r13.f14003e
            r12.setText(r14)
            int r13 = r13.f14004f
            if (r13 != 0) goto L_0x03d6
            r13 = 1
            goto L_0x03d7
        L_0x03d6:
            r13 = 0
        L_0x03d7:
            if (r13 == 0) goto L_0x03db
            r13 = 0
            goto L_0x03dd
        L_0x03db:
            r13 = 8
        L_0x03dd:
            r12.setVisibility(r13)
            android.widget.TextView r12 = r11.f16022r
            r.o r13 = r2.f14105l
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r14 = r0.O
            t.d.e(r12, r13, r3, r1, r14)
            java.lang.String r13 = r13.a()
            t.c r14 = new t.c
            r14.<init>(r13)
            androidx.core.view.n0.v0(r12, r14)
            r.h r12 = r2.f14101h
            java.lang.String r13 = r12.f14053d
            boolean r13 = java.lang.Boolean.parseBoolean(r13)
            if (r13 != 0) goto L_0x0406
            android.widget.ImageView r3 = r11.f16019o
            r3.setVisibility(r10)
            goto L_0x05a6
        L_0x0406:
            java.lang.String r13 = r12.f14052c
            boolean r13 = java.lang.Boolean.parseBoolean(r13)
            if (r13 == 0) goto L_0x0424
            r.f r13 = r12.f14055f
            java.lang.String r13 = r13.a()
            if (r13 == 0) goto L_0x041f
            int r13 = r13.length()
            if (r13 != 0) goto L_0x041d
            goto L_0x041f
        L_0x041d:
            r13 = 0
            goto L_0x0420
        L_0x041f:
            r13 = 1
        L_0x0420:
            if (r13 != 0) goto L_0x0424
            r13 = 1
            goto L_0x0425
        L_0x0424:
            r13 = 0
        L_0x0425:
            if (r13 == 0) goto L_0x059a
            x.a r11 = r19.y0()
            android.widget.Button r13 = r11.f16020p
            r.f r14 = r12.f14055f
            java.lang.String r11 = r14.f14044h
            boolean r11 = java.lang.Boolean.parseBoolean(r11)
            if (r11 == 0) goto L_0x0505
            r.f r11 = r12.f14055f
            java.lang.String r11 = r11.a()
            r13.setText(r11)
            r13.setVisibility(r7)
            w.a r11 = r19.I0()
            androidx.lifecycle.d0<m.a> r15 = r11.K
            java.lang.Object r15 = r15.getValue()
            m.a r15 = (m.a) r15
            if (r15 == 0) goto L_0x0460
            r.u r15 = r15.f12136t
            if (r15 == 0) goto L_0x0460
            r.h r15 = r15.f14101h
            if (r15 == 0) goto L_0x0460
            r.f r15 = r15.f14055f
            if (r15 == 0) goto L_0x0460
            java.lang.String r15 = r15.f14038b
            goto L_0x0461
        L_0x0460:
            r15 = 0
        L_0x0461:
            if (r15 == 0) goto L_0x046d
            int r16 = r15.length()
            if (r16 != 0) goto L_0x046a
            goto L_0x046d
        L_0x046a:
            r16 = 0
            goto L_0x046f
        L_0x046d:
            r16 = 1
        L_0x046f:
            r16 = r16 ^ 1
            if (r16 == 0) goto L_0x0474
            goto L_0x0475
        L_0x0474:
            r15 = 0
        L_0x0475:
            if (r15 != 0) goto L_0x0486
            androidx.lifecycle.d0<m.a> r11 = r11.K
            java.lang.Object r11 = r11.getValue()
            m.a r11 = (m.a) r11
            if (r11 == 0) goto L_0x0485
            java.lang.String r11 = r11.f12125i
            r15 = r11
            goto L_0x0486
        L_0x0485:
            r15 = 0
        L_0x0486:
            w.a r11 = r19.I0()
            androidx.lifecycle.d0<m.a> r9 = r11.K
            java.lang.Object r9 = r9.getValue()
            m.a r9 = (m.a) r9
            if (r9 == 0) goto L_0x04a5
            r.u r9 = r9.f12136t
            if (r9 == 0) goto L_0x04a5
            r.h r9 = r9.f14101h
            if (r9 == 0) goto L_0x04a5
            r.f r9 = r9.f14055f
            if (r9 == 0) goto L_0x04a5
            java.lang.String r9 = r9.c()
            goto L_0x04a6
        L_0x04a5:
            r9 = 0
        L_0x04a6:
            if (r9 == 0) goto L_0x04b2
            int r16 = r9.length()
            if (r16 != 0) goto L_0x04af
            goto L_0x04b2
        L_0x04af:
            r16 = 0
            goto L_0x04b4
        L_0x04b2:
            r16 = 1
        L_0x04b4:
            r16 = r16 ^ 1
            if (r16 == 0) goto L_0x04b9
            goto L_0x04ba
        L_0x04b9:
            r9 = 0
        L_0x04ba:
            if (r9 != 0) goto L_0x04f8
            androidx.lifecycle.d0<m.a> r9 = r11.K
            java.lang.Object r9 = r9.getValue()
            m.a r9 = (m.a) r9
            if (r9 == 0) goto L_0x04d1
            r.u r9 = r9.f12136t
            if (r9 == 0) goto L_0x04d1
            r.h r9 = r9.f14101h
            if (r9 == 0) goto L_0x04d1
            java.lang.String r9 = r9.f14050a
            goto L_0x04d2
        L_0x04d1:
            r9 = 0
        L_0x04d2:
            if (r9 == 0) goto L_0x04de
            int r16 = r9.length()
            if (r16 != 0) goto L_0x04db
            goto L_0x04de
        L_0x04db:
            r16 = 0
            goto L_0x04e0
        L_0x04de:
            r16 = 1
        L_0x04e0:
            r16 = r16 ^ 1
            if (r16 == 0) goto L_0x04e5
            goto L_0x04e6
        L_0x04e5:
            r9 = 0
        L_0x04e6:
            if (r9 != 0) goto L_0x04f8
            androidx.lifecycle.d0<m.a> r9 = r11.K
            java.lang.Object r9 = r9.getValue()
            m.a r9 = (m.a) r9
            if (r9 == 0) goto L_0x04f5
            java.lang.String r9 = r9.f12126j
            goto L_0x04f8
        L_0x04f5:
            r16 = 0
            goto L_0x04fa
        L_0x04f8:
            r16 = r9
        L_0x04fa:
            java.lang.String r9 = r14.f14040d
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r11 = r0.O
            r17 = r9
            r18 = r11
            e.x.n(r13, r14, r15, r16, r17, r18)
        L_0x0505:
            x.a r9 = r19.y0()
            android.widget.TextView r9 = r9.f16021q
            r.f r11 = r12.f14055f
            java.lang.String r11 = r11.f14044h
            boolean r11 = java.lang.Boolean.parseBoolean(r11)
            if (r11 != 0) goto L_0x05a6
            r.f r11 = r12.f14055f
            java.lang.String r11 = r11.a()
            r9.setText(r11)
            w.a r11 = r19.I0()
            androidx.lifecycle.d0<m.a> r12 = r11.K
            java.lang.Object r12 = r12.getValue()
            m.a r12 = (m.a) r12
            if (r12 == 0) goto L_0x0533
            r.v r12 = r12.f12137u
            if (r12 == 0) goto L_0x0533
            java.lang.String r12 = r12.f14110b
            goto L_0x0534
        L_0x0533:
            r12 = 0
        L_0x0534:
            if (r12 == 0) goto L_0x053f
            int r13 = r12.length()
            if (r13 != 0) goto L_0x053d
            goto L_0x053f
        L_0x053d:
            r13 = 0
            goto L_0x0540
        L_0x053f:
            r13 = 1
        L_0x0540:
            r13 = r13 ^ r8
            if (r13 == 0) goto L_0x0544
            goto L_0x0545
        L_0x0544:
            r12 = 0
        L_0x0545:
            if (r12 != 0) goto L_0x057e
            androidx.lifecycle.d0<m.a> r12 = r11.K
            java.lang.Object r12 = r12.getValue()
            m.a r12 = (m.a) r12
            if (r12 == 0) goto L_0x055c
            r.u r12 = r12.f12136t
            if (r12 == 0) goto L_0x055c
            r.h r12 = r12.f14101h
            if (r12 == 0) goto L_0x055c
            java.lang.String r12 = r12.f14050a
            goto L_0x055d
        L_0x055c:
            r12 = 0
        L_0x055d:
            if (r12 == 0) goto L_0x0568
            int r13 = r12.length()
            if (r13 != 0) goto L_0x0566
            goto L_0x0568
        L_0x0566:
            r13 = 0
            goto L_0x0569
        L_0x0568:
            r13 = 1
        L_0x0569:
            r13 = r13 ^ r8
            if (r13 == 0) goto L_0x056d
            goto L_0x056e
        L_0x056d:
            r12 = 0
        L_0x056e:
            if (r12 != 0) goto L_0x057e
            androidx.lifecycle.d0<m.a> r11 = r11.K
            java.lang.Object r11 = r11.getValue()
            m.a r11 = (m.a) r11
            if (r11 == 0) goto L_0x057d
            java.lang.String r12 = r11.f12124h
            goto L_0x057e
        L_0x057d:
            r12 = 0
        L_0x057e:
            if (r12 == 0) goto L_0x0589
            int r11 = r12.length()
            if (r11 != 0) goto L_0x0587
            goto L_0x0589
        L_0x0587:
            r11 = 0
            goto L_0x058a
        L_0x0589:
            r11 = 1
        L_0x058a:
            if (r11 != 0) goto L_0x0593
            int r11 = android.graphics.Color.parseColor(r12)
            r9.setTextColor(r11)
        L_0x0593:
            r9.setVisibility(r7)
            t.d.f(r9, r3)
            goto L_0x05a6
        L_0x059a:
            android.widget.ImageView r3 = r11.f16019o
            r3.setVisibility(r7)
            android.widget.ImageView r3 = r11.f16019o
            java.lang.String r9 = r12.f14051b
            r3.setContentDescription(r9)
        L_0x05a6:
            x.a r3 = r19.y0()
            r.c r9 = r2.f14100g
            android.widget.TextView r11 = r3.f16009e
            w.a r12 = r19.I0()
            java.lang.String r12 = r12.C()
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13 = r0.O
            t.d.c(r11, r9, r12, r7, r13)
            android.widget.TextView r11 = r3.f16007c
            w.a r12 = r19.I0()
            java.lang.String r12 = r12.C()
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13 = r0.O
            t.d.c(r11, r9, r12, r7, r13)
            android.widget.TextView r11 = r3.f16008d
            w.a r12 = r19.I0()
            java.lang.String r12 = r12.C()
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r13 = r0.O
            t.d.c(r11, r9, r12, r7, r13)
            java.lang.String r9 = r1.f12131o
            r.c r11 = r2.f14100g
            java.lang.String r12 = r11.f14003e
            boolean r11 = e.x.y(r11)
            if (r11 == 0) goto L_0x0625
            int r11 = r9.hashCode()
            r13 = -769568260(0xffffffffd22151fc, float:-1.73216301E11)
            if (r11 == r13) goto L_0x0611
            r13 = -278828896(0xffffffffef6168a0, float:-6.976061E28)
            if (r11 == r13) goto L_0x0605
            r13 = 1067338236(0x3f9e49fc, float:1.2366328)
            if (r11 == r13) goto L_0x05f9
            goto L_0x061c
        L_0x05f9:
            java.lang.String r11 = "AfterDPD"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0602
            goto L_0x061c
        L_0x0602:
            android.widget.TextView r3 = r3.f16008d
            goto L_0x061d
        L_0x0605:
            java.lang.String r11 = "AfterDescription"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x060e
            goto L_0x061c
        L_0x060e:
            android.widget.TextView r3 = r3.f16007c
            goto L_0x061d
        L_0x0611:
            java.lang.String r11 = "AfterTitle"
            boolean r9 = r9.equals(r11)
            if (r9 == 0) goto L_0x061c
            android.widget.TextView r3 = r3.f16009e
            goto L_0x061d
        L_0x061c:
            r3 = 0
        L_0x061d:
            if (r3 == 0) goto L_0x0625
            r3.setVisibility(r7)
            t.d.a(r3, r12)
        L_0x0625:
            x.a r3 = r19.y0()
            android.widget.ImageView r3 = r3.f16013i
            w.a r9 = r19.I0()
            androidx.lifecycle.d0<m.a> r9 = r9.K
            java.lang.Object r9 = r9.getValue()
            m.a r9 = (m.a) r9
            if (r9 == 0) goto L_0x0640
            r.u r9 = r9.f12136t
            if (r9 == 0) goto L_0x0640
            java.lang.String r9 = r9.f14095b
            goto L_0x0641
        L_0x0640:
            r9 = 0
        L_0x0641:
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r4, r9)
            r9 = r9 ^ r8
            if (r9 == 0) goto L_0x064a
            r9 = 0
            goto L_0x064c
        L_0x064a:
            r9 = 8
        L_0x064c:
            r3.setVisibility(r9)
            java.lang.String r9 = r2.f14095b
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r9)
            if (r4 != 0) goto L_0x0782
            r.p r2 = r2.f14107n
            boolean r4 = r2.b()
            if (r4 == 0) goto L_0x0779
            android.content.Context r4 = r3.getContext()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r9 = "com.onetrust.otpublishers.headless.preference"
            r6.append(r9)
            java.lang.String r10 = "OTT_DEFAULT_USER"
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            android.content.SharedPreferences r6 = r4.getSharedPreferences(r6, r7)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r9)
            r11.append(r10)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r4.getSharedPreferences(r11, r7)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.String r13 = r12.toString()
            java.lang.String r14 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r11 = r11.getString(r14, r13)
            boolean r11 = e.x.v(r11, r7)
            java.lang.String r13 = ""
            java.lang.String r15 = "OT_ACTIVE_PROFILE_ID"
            if (r11 == 0) goto L_0x06ae
            java.lang.String r11 = r6.getString(r15, r13)
            h.f r8 = new h.f
            r8.<init>(r4, r6, r11)
            r4 = 1
            goto L_0x06b0
        L_0x06ae:
            r4 = 0
            r8 = 0
        L_0x06b0:
            if (r4 == 0) goto L_0x06b3
            r6 = r8
        L_0x06b3:
            java.lang.String r4 = "OTT_LOAD_OFFLINE_DATA"
            boolean r4 = r6.getBoolean(r4, r7)
            if (r4 == 0) goto L_0x06d0
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r0.O
            if (r2 == 0) goto L_0x0782
            android.graphics.drawable.Drawable r2 = r2.getBannerLogo()
            if (r2 == 0) goto L_0x0782
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r0.O
            android.graphics.drawable.Drawable r2 = r2.getBannerLogo()
            r3.setImageDrawable(r2)
            goto L_0x0782
        L_0x06d0:
            android.content.Context r4 = r3.getContext()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r9)
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            android.content.SharedPreferences r6 = r4.getSharedPreferences(r6, r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r9)
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r4.getSharedPreferences(r8, r7)
            java.lang.String r9 = r12.toString()
            java.lang.String r8 = r8.getString(r14, r9)
            boolean r8 = e.x.v(r8, r7)
            if (r8 == 0) goto L_0x0713
            java.lang.String r8 = r6.getString(r15, r13)
            h.f r9 = new h.f
            r9.<init>(r4, r6, r8)
            r8 = 1
            goto L_0x0715
        L_0x0713:
            r8 = 0
            r9 = 0
        L_0x0715:
            if (r8 == 0) goto L_0x0718
            r6 = r9
        L_0x0718:
            java.lang.String r4 = "OTT_OFFLINE_DATA_SET_FLAG"
            boolean r4 = r6.getBoolean(r4, r7)
            java.lang.String r6 = "OTSDKBanner"
            if (r4 == 0) goto L_0x074a
            g.i r4 = new g.i
            r4.<init>()
            android.content.Context r7 = r3.getContext()
            boolean r4 = r4.a(r7)
            if (r4 != 0) goto L_0x074a
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r0.O
            if (r2 == 0) goto L_0x0782
            android.graphics.drawable.Drawable r2 = r2.getBannerLogo()
            if (r2 == 0) goto L_0x0782
            java.lang.String r2 = "Loading offline set logo for Banner."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r2)
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r0.O
            android.graphics.drawable.Drawable r2 = r2.getBannerLogo()
            r3.setImageDrawable(r2)
            goto L_0x0782
        L_0x074a:
            java.lang.String r2 = r2.a()
            int r4 = fd.c.ic_ot
            t.a r5 = new t.a
            r5.<init>(r6, r2)
            com.bumptech.glide.j r6 = com.bumptech.glide.b.u(r3)
            com.bumptech.glide.i r2 = r6.o(r2)
            com.bumptech.glide.request.a r2 = r2.j()
            com.bumptech.glide.i r2 = (com.bumptech.glide.i) r2
            com.bumptech.glide.request.a r2 = r2.i(r4)
            com.bumptech.glide.i r2 = (com.bumptech.glide.i) r2
            com.bumptech.glide.i r2 = r2.v0(r5)
            r4 = 10000(0x2710, float:1.4013E-41)
            com.bumptech.glide.request.a r2 = r2.c0(r4)
            com.bumptech.glide.i r2 = (com.bumptech.glide.i) r2
            r2.t0(r3)
            goto L_0x0782
        L_0x0779:
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            r2.height = r6
            r3.setVisibility(r10)
        L_0x0782:
            r.u r2 = r1.f12136t
            r.v r3 = r1.f12137u
            r0.A0(r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.q.E0(u.q, m.a):void");
    }

    public static final void F0(q qVar, u uVar, View view) {
        b.c.n(qVar.requireContext(), uVar.f14105l.f14065b);
    }

    public static final boolean H0(q qVar, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 == 4 && keyEvent.getAction() == 1) {
            OTConfiguration oTConfiguration = qVar.O;
            if (oTConfiguration == null || oTConfiguration.isBannerBackButtonDisabled()) {
                d.b bVar = new d.b(18);
                bVar.f10792d = OTConsentInteractionType.BANNER_BACK;
                qVar.R.v(bVar, qVar.L);
            } else if (qVar.O.isBannerBackButtonDisMissUI()) {
                qVar.G0(false, OTConsentInteractionType.BANNER_BACK);
                return true;
            } else if (qVar.O.isBannerBackButtonCloseBanner()) {
                qVar.G0(true, OTConsentInteractionType.BANNER_CLOSE);
                return true;
            }
        }
        return false;
    }

    public static final void J0(q qVar, View view) {
        qVar.G0(true, OTConsentInteractionType.BANNER_CLOSE);
    }

    public static final void K0(q qVar, View view) {
        qVar.G0(true, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
    }

    public static final void L0(q qVar, View view) {
        qVar.G0(true, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
    }

    public static final void M0(q qVar, View view) {
        qVar.I0().a(OTConsentInteractionType.BANNER_ALLOW_ALL);
        qVar.R.v(new d.b(3), qVar.L);
        qVar.z0(OTConsentInteractionType.BANNER_ALLOW_ALL);
    }

    public static final void N0(q qVar, View view) {
        qVar.d();
    }

    public static final void O0(q qVar, View view) {
        qVar.d();
    }

    public static final void P0(q qVar, View view) {
        k2 k2Var = qVar.P;
        k2 k2Var2 = null;
        if (k2Var == null) {
            k2Var = null;
        }
        if (!k2Var.isAdded() && qVar.getActivity() != null) {
            k2 k2Var3 = qVar.P;
            if (k2Var3 == null) {
                k2Var3 = null;
            }
            k2Var3.setArguments(androidx.core.os.d.a(y.a("IS_FILTERED_VENDOR_LIST", Boolean.FALSE)));
            k2 k2Var4 = qVar.P;
            if (k2Var4 != null) {
                k2Var2 = k2Var4;
            }
            k2Var2.show(qVar.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            qVar.R.v(new d.b(12), qVar.L);
        }
    }

    public static final void Q0(q qVar, View view) {
        qVar.I0().a(OTConsentInteractionType.BANNER_REJECT_ALL);
        qVar.R.v(new d.b(4), qVar.L);
        qVar.z0(OTConsentInteractionType.BANNER_REJECT_ALL);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x018e  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x01d2  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x01e1  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0227  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0229  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A0(m.a r21, r.u r22, r.v r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            x.a r3 = r20.y0()
            android.widget.Button r4 = r3.f16016l
            r.f r5 = r2.f14102i
            java.lang.String r6 = r1.f12118b
            r4.setText(r6)
            boolean r6 = r1.f12129m
            r10 = 0
            r11 = 1
            if (r6 == 0) goto L_0x002b
            java.lang.String r6 = r1.f12118b
            if (r6 == 0) goto L_0x0026
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0024
            goto L_0x0026
        L_0x0024:
            r6 = 0
            goto L_0x0027
        L_0x0026:
            r6 = 1
        L_0x0027:
            if (r6 != 0) goto L_0x002b
            r6 = 1
            goto L_0x002c
        L_0x002b:
            r6 = 0
        L_0x002c:
            r12 = 8
            if (r6 == 0) goto L_0x0032
            r6 = 0
            goto L_0x0034
        L_0x0032:
            r6 = 8
        L_0x0034:
            r4.setVisibility(r6)
            w.a r6 = r20.I0()
            androidx.lifecycle.d0<m.a> r7 = r6.K
            java.lang.Object r7 = r7.getValue()
            m.a r7 = (m.a) r7
            r13 = 0
            if (r7 == 0) goto L_0x0051
            r.u r7 = r7.f12136t
            if (r7 == 0) goto L_0x0051
            r.f r7 = r7.f14102i
            if (r7 == 0) goto L_0x0051
            java.lang.String r7 = r7.f14038b
            goto L_0x0052
        L_0x0051:
            r7 = r13
        L_0x0052:
            if (r7 == 0) goto L_0x005d
            int r8 = r7.length()
            if (r8 != 0) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            r8 = 0
            goto L_0x005e
        L_0x005d:
            r8 = 1
        L_0x005e:
            r8 = r8 ^ r11
            if (r8 == 0) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r7 = r13
        L_0x0063:
            if (r7 != 0) goto L_0x0074
            androidx.lifecycle.d0<m.a> r6 = r6.K
            java.lang.Object r6 = r6.getValue()
            m.a r6 = (m.a) r6
            if (r6 == 0) goto L_0x0072
            java.lang.String r6 = r6.f12125i
            goto L_0x0075
        L_0x0072:
            r6 = r13
            goto L_0x0075
        L_0x0074:
            r6 = r7
        L_0x0075:
            w.a r7 = r20.I0()
            androidx.lifecycle.d0<m.a> r8 = r7.K
            java.lang.Object r8 = r8.getValue()
            m.a r8 = (m.a) r8
            if (r8 == 0) goto L_0x0090
            r.u r8 = r8.f12136t
            if (r8 == 0) goto L_0x0090
            r.f r8 = r8.f14102i
            if (r8 == 0) goto L_0x0090
            java.lang.String r8 = r8.c()
            goto L_0x0091
        L_0x0090:
            r8 = r13
        L_0x0091:
            if (r8 == 0) goto L_0x009c
            int r9 = r8.length()
            if (r9 != 0) goto L_0x009a
            goto L_0x009c
        L_0x009a:
            r9 = 0
            goto L_0x009d
        L_0x009c:
            r9 = 1
        L_0x009d:
            r9 = r9 ^ r11
            if (r9 == 0) goto L_0x00a1
            goto L_0x00a2
        L_0x00a1:
            r8 = r13
        L_0x00a2:
            if (r8 != 0) goto L_0x00b3
            androidx.lifecycle.d0<m.a> r7 = r7.K
            java.lang.Object r7 = r7.getValue()
            m.a r7 = (m.a) r7
            if (r7 == 0) goto L_0x00b1
            java.lang.String r7 = r7.f12126j
            goto L_0x00b4
        L_0x00b1:
            r7 = r13
            goto L_0x00b4
        L_0x00b3:
            r7 = r8
        L_0x00b4:
            java.lang.String r8 = r5.f14040d
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9 = r0.O
            e.x.n(r4, r5, r6, r7, r8, r9)
            android.widget.Button r14 = r3.f16017m
            r.f r15 = r2.f14103j
            boolean r3 = r1.f12119c
            if (r3 == 0) goto L_0x00c5
            r3 = 0
            goto L_0x00c7
        L_0x00c5:
            r3 = 8
        L_0x00c7:
            r14.setVisibility(r3)
            java.lang.String r3 = r1.f12120d
            r14.setText(r3)
            w.a r3 = r20.I0()
            androidx.lifecycle.d0<m.a> r4 = r3.K
            java.lang.Object r4 = r4.getValue()
            m.a r4 = (m.a) r4
            if (r4 == 0) goto L_0x00e8
            r.u r4 = r4.f12136t
            if (r4 == 0) goto L_0x00e8
            r.f r4 = r4.f14103j
            if (r4 == 0) goto L_0x00e8
            java.lang.String r4 = r4.f14038b
            goto L_0x00e9
        L_0x00e8:
            r4 = r13
        L_0x00e9:
            if (r4 == 0) goto L_0x00f4
            int r5 = r4.length()
            if (r5 != 0) goto L_0x00f2
            goto L_0x00f4
        L_0x00f2:
            r5 = 0
            goto L_0x00f5
        L_0x00f4:
            r5 = 1
        L_0x00f5:
            r5 = r5 ^ r11
            if (r5 == 0) goto L_0x00f9
            goto L_0x00fa
        L_0x00f9:
            r4 = r13
        L_0x00fa:
            if (r4 != 0) goto L_0x010e
            androidx.lifecycle.d0<m.a> r3 = r3.K
            java.lang.Object r3 = r3.getValue()
            m.a r3 = (m.a) r3
            if (r3 == 0) goto L_0x010b
            java.lang.String r3 = r3.f12125i
            r16 = r3
            goto L_0x0110
        L_0x010b:
            r16 = r13
            goto L_0x0110
        L_0x010e:
            r16 = r4
        L_0x0110:
            w.a r3 = r20.I0()
            androidx.lifecycle.d0<m.a> r4 = r3.K
            java.lang.Object r4 = r4.getValue()
            m.a r4 = (m.a) r4
            if (r4 == 0) goto L_0x012b
            r.u r4 = r4.f12136t
            if (r4 == 0) goto L_0x012b
            r.f r4 = r4.f14103j
            if (r4 == 0) goto L_0x012b
            java.lang.String r4 = r4.c()
            goto L_0x012c
        L_0x012b:
            r4 = r13
        L_0x012c:
            if (r4 == 0) goto L_0x0137
            int r5 = r4.length()
            if (r5 != 0) goto L_0x0135
            goto L_0x0137
        L_0x0135:
            r5 = 0
            goto L_0x0138
        L_0x0137:
            r5 = 1
        L_0x0138:
            r5 = r5 ^ r11
            if (r5 == 0) goto L_0x013c
            goto L_0x013d
        L_0x013c:
            r4 = r13
        L_0x013d:
            if (r4 != 0) goto L_0x0151
            androidx.lifecycle.d0<m.a> r3 = r3.K
            java.lang.Object r3 = r3.getValue()
            m.a r3 = (m.a) r3
            if (r3 == 0) goto L_0x014e
            java.lang.String r3 = r3.f12126j
            r17 = r3
            goto L_0x0153
        L_0x014e:
            r17 = r13
            goto L_0x0153
        L_0x0151:
            r17 = r4
        L_0x0153:
            java.lang.String r3 = r15.f14040d
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r4 = r0.O
            r18 = r3
            r19 = r4
            e.x.n(r14, r15, r16, r17, r18, r19)
            x.a r3 = r20.y0()
            r.f r2 = r2.f14104k
            android.widget.Button r4 = r3.f16024t
            java.lang.String r5 = r1.f12117a
            r4.setText(r5)
            boolean r5 = r1.c(r11)
            if (r5 == 0) goto L_0x0173
            r5 = 0
            goto L_0x0175
        L_0x0173:
            r5 = 8
        L_0x0175:
            r4.setVisibility(r5)
            w.a r5 = r20.I0()
            androidx.lifecycle.d0<m.a> r6 = r5.K
            java.lang.Object r6 = r6.getValue()
            m.a r6 = (m.a) r6
            if (r6 == 0) goto L_0x0191
            r.u r6 = r6.f12136t
            if (r6 == 0) goto L_0x0191
            r.f r6 = r6.f14104k
            if (r6 == 0) goto L_0x0191
            java.lang.String r6 = r6.f14038b
            goto L_0x0192
        L_0x0191:
            r6 = r13
        L_0x0192:
            if (r6 == 0) goto L_0x019d
            int r7 = r6.length()
            if (r7 != 0) goto L_0x019b
            goto L_0x019d
        L_0x019b:
            r7 = 0
            goto L_0x019e
        L_0x019d:
            r7 = 1
        L_0x019e:
            r7 = r7 ^ r11
            if (r7 == 0) goto L_0x01a2
            goto L_0x01a3
        L_0x01a2:
            r6 = r13
        L_0x01a3:
            if (r6 != 0) goto L_0x01b4
            androidx.lifecycle.d0<m.a> r5 = r5.K
            java.lang.Object r5 = r5.getValue()
            m.a r5 = (m.a) r5
            if (r5 == 0) goto L_0x01b3
            java.lang.String r5 = r5.f12122f
            r6 = r5
            goto L_0x01b4
        L_0x01b3:
            r6 = r13
        L_0x01b4:
            w.a r5 = r20.I0()
            java.lang.String r7 = r5.c()
            w.a r5 = r20.I0()
            androidx.lifecycle.d0<m.a> r8 = r5.K
            java.lang.Object r8 = r8.getValue()
            m.a r8 = (m.a) r8
            if (r8 == 0) goto L_0x01d5
            r.u r8 = r8.f12136t
            if (r8 == 0) goto L_0x01d5
            r.f r8 = r8.f14104k
            if (r8 == 0) goto L_0x01d5
            java.lang.String r8 = r8.f14040d
            goto L_0x01d6
        L_0x01d5:
            r8 = r13
        L_0x01d6:
            if (r8 == 0) goto L_0x01e1
            int r9 = r8.length()
            if (r9 != 0) goto L_0x01df
            goto L_0x01e1
        L_0x01df:
            r9 = 0
            goto L_0x01e2
        L_0x01e1:
            r9 = 1
        L_0x01e2:
            r9 = r9 ^ r11
            if (r9 == 0) goto L_0x01e6
            goto L_0x01e7
        L_0x01e6:
            r8 = r13
        L_0x01e7:
            if (r8 != 0) goto L_0x01f6
            androidx.lifecycle.d0<m.a> r5 = r5.K
            java.lang.Object r5 = r5.getValue()
            m.a r5 = (m.a) r5
            if (r5 == 0) goto L_0x01f5
            java.lang.String r13 = r5.f12123g
        L_0x01f5:
            r8 = r13
        L_0x01f6:
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9 = r0.O
            r5 = r2
            e.x.n(r4, r5, r6, r7, r8, r9)
            android.widget.TextView r3 = r3.f16023s
            java.lang.String r4 = r1.f12117a
            r3.setText(r4)
            boolean r1 = r1.c(r10)
            if (r1 == 0) goto L_0x020a
            r12 = 0
        L_0x020a:
            r3.setVisibility(r12)
            w.a r1 = r20.I0()
            java.lang.String r1 = r1.c()
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r4 = r0.O
            r.m r2 = r2.f14037a
            t.d.d(r3, r2, r4)
            java.lang.String r4 = r2.f14060b
            if (r4 == 0) goto L_0x0229
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0227
            goto L_0x0229
        L_0x0227:
            r4 = 0
            goto L_0x022a
        L_0x0229:
            r4 = 1
        L_0x022a:
            if (r4 != 0) goto L_0x0235
            java.lang.String r2 = r2.f14060b
            float r2 = java.lang.Float.parseFloat(r2)
            r3.setTextSize(r2)
        L_0x0235:
            if (r1 == 0) goto L_0x023d
            int r2 = r1.length()
            if (r2 != 0) goto L_0x023e
        L_0x023d:
            r10 = 1
        L_0x023e:
            if (r10 != 0) goto L_0x0247
            int r1 = android.graphics.Color.parseColor(r1)
            r3.setTextColor(r1)
        L_0x0247:
            r1 = r23
            t.d.f(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.q.A0(m.a, r.u, r.v):void");
    }

    public final void B0(u uVar) {
        x.a y02 = y0();
        y02.f16016l.setOnClickListener(new j(this));
        y02.f16024t.setOnClickListener(new k(this));
        y02.f16023s.setOnClickListener(new l(this));
        y02.f16026v.setOnClickListener(new m(this));
        y02.f16017m.setOnClickListener(new n(this));
        y02.f16022r.setOnClickListener(new o(this, uVar));
        y02.f16027w.setOnClickListener(new p(this));
        y02.f16019o.setOnClickListener(new e(this));
        y02.f16021q.setOnClickListener(new f(this));
        y02.f16020p.setOnClickListener(new g(this));
    }

    public final void G0(boolean z10, String str) {
        if (z10) {
            I0().a(str);
        }
        this.R.v(new d.b(2), this.L);
        z0(str);
    }

    public final w.a I0() {
        return (w.a) this.K.getValue();
    }

    public void a(int i10) {
        if (i10 == 1) {
            dismiss();
        } else if (i10 == 2) {
            j0 A0 = j0.A0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, this.L, this.O);
            A0.f15187s0 = this;
            A0.f15184p0 = I0().C;
            this.Q = A0;
        } else if (i10 == 3) {
            k2 a10 = k2.f15206f0.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.L, this.O);
            a10.z0(I0().C);
            a10.Q = this;
            this.P = a10;
        }
    }

    public final void b(int i10) {
        FrameLayout frameLayout;
        int i11;
        boolean z10;
        u uVar;
        BottomSheetDialog bottomSheetDialog = this.X;
        String str = null;
        if (bottomSheetDialog != null) {
            frameLayout = (FrameLayout) bottomSheetDialog.findViewById(fd.d.f25321d1);
        } else {
            frameLayout = null;
        }
        this.T = frameLayout;
        if (frameLayout != null) {
            this.S = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Context context = getContext();
            if (Build.VERSION.SDK_INT >= 30) {
                Objects.requireNonNull(context);
                WindowMetrics a10 = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
                Insets a11 = a10.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets$Type.navigationBars() | WindowInsets$Type.displayCutout());
                int i12 = a11.right + a11.left;
                Rect bounds = a10.getBounds();
                i11 = new Size(bounds.width() - i12, bounds.height() - (a11.top + a11.bottom)).getHeight();
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Objects.requireNonNull(context);
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                i11 = displayMetrics.heightPixels;
            }
            layoutParams.height = i11;
            m.a value = I0().K.getValue();
            if (!(value == null || (uVar = value.f12136t) == null)) {
                str = uVar.f14095b;
            }
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            double d10 = 1.0d;
            if (!z10) {
                int hashCode = str.hashCode();
                if (hashCode != 288473524) {
                    if (hashCode != 1945285198) {
                        if (hashCode == 2002049644 && str.equals(OTBannerHeightRatio.ONE_HALF)) {
                            d10 = 0.5d;
                        }
                    } else if (str.equals(OTBannerHeightRatio.ONE_THIRD)) {
                        d10 = 0.33d;
                    }
                } else if (str.equals(OTBannerHeightRatio.TWO_THIRD)) {
                    d10 = 0.66d;
                }
            }
            if (2 != i10) {
                layoutParams.height = (int) (((double) i11) * d10);
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior<View> bottomSheetBehavior = this.S;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(i11);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0375, code lost:
        if (r8 == false) goto L_0x0393;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0391, code lost:
        if (r8 == false) goto L_0x0393;
     */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0338  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0345  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x03a7  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x03aa  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03c3  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x03c5  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x03c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r32 = this;
            r0 = r32
            w.a r1 = r32.I0()
            android.content.Context r2 = r32.getContext()
            java.lang.String r3 = "OT_BANNERinitializeViewModel"
            boolean r2 = v.b.i(r2, r3)
            if (r2 == 0) goto L_0x048a
            android.content.Context r2 = r32.requireContext()
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r3 = r0.O
            int r2 = n.k.b(r2, r3)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r1.C
            org.json.JSONObject r3 = r3.getBannerData()
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0029
            r4 = 0
            goto L_0x0477
        L_0x0029:
            n.k.A(r3, r4)
            android.content.SharedPreferences r6 = r1.I
            java.lang.String r7 = "OTT_BANNER_POSITION"
            java.lang.String r8 = ""
            java.lang.String r6 = r6.getString(r7, r8)
            if (r6 != 0) goto L_0x0039
            r6 = r8
        L_0x0039:
            r.t r7 = new r.t
            r7.<init>()
            java.lang.String r9 = "BannerTitle"
            boolean r10 = r3.has(r9)
            if (r10 == 0) goto L_0x004c
            java.lang.String r9 = r3.getString(r9)
            r7.f14089a = r9
        L_0x004c:
            java.lang.String r9 = "AlertNoticeText"
            boolean r10 = r3.has(r9)
            if (r10 == 0) goto L_0x005a
            java.lang.String r9 = r3.getString(r9)
            r7.f14090b = r9
        L_0x005a:
            java.lang.String r9 = "BannerAdditionalDescription"
            boolean r10 = r3.has(r9)
            if (r10 == 0) goto L_0x0068
            java.lang.String r9 = r3.getString(r9)
            r7.f14091c = r9
        L_0x0068:
            java.lang.String r9 = "OptanonLogo"
            boolean r10 = r3.has(r9)
            if (r10 == 0) goto L_0x0076
            java.lang.String r9 = r3.getString(r9)
            r7.f14092d = r9
        L_0x0076:
            boolean r9 = b.c.o(r6)
            if (r9 != 0) goto L_0x007e
            r7.f14093e = r6
        L_0x007e:
            android.app.Application r6 = r1.B()
            r.g r9 = new r.g
            r9.<init>(r6)
            r.r r10 = new r.r
            r10.<init>(r6, r2)
            org.json.JSONObject r2 = r9.a()
            r6 = 0
            if (r2 == 0) goto L_0x00a0
            java.lang.String r11 = "bannerTheme"
            boolean r12 = r2.has(r11)
            if (r12 == 0) goto L_0x00a0
            org.json.JSONObject r2 = r2.getJSONObject(r11)
            goto L_0x00a1
        L_0x00a0:
            r2 = r6
        L_0x00a1:
            if (r2 == 0) goto L_0x01a6
            r.u r11 = new r.u
            r11.<init>()
            java.lang.String r12 = "backgroundColor"
            boolean r13 = r2.has(r12)
            if (r13 == 0) goto L_0x00b6
            java.lang.String r12 = r2.getString(r12)
            r11.f14094a = r12
        L_0x00b6:
            java.lang.String r12 = "summary"
            boolean r13 = r2.has(r12)
            if (r13 == 0) goto L_0x00f8
            org.json.JSONObject r12 = r2.getJSONObject(r12)
            java.lang.String r13 = "title"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x00da
            org.json.JSONObject r13 = r12.getJSONObject(r13)
            r.c r14 = r9.g(r13)
            r11.f14096c = r14
            r.c r13 = r9.g(r13)
            r11.f14097d = r13
        L_0x00da:
            java.lang.String r13 = "description"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x00f8
            org.json.JSONObject r12 = r12.getJSONObject(r13)
            r.c r13 = r9.g(r12)
            r11.f14098e = r13
            r.c r13 = r9.g(r12)
            r11.f14099f = r13
            r.c r12 = r9.g(r12)
            r11.f14100g = r12
        L_0x00f8:
            java.lang.String r12 = "buttons"
            boolean r13 = r2.has(r12)
            if (r13 == 0) goto L_0x0175
            org.json.JSONObject r12 = r2.getJSONObject(r12)
            java.lang.String r13 = "closeButtonColor"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x0119
            java.lang.String r13 = r12.getString(r13)
            r.h r14 = new r.h
            r14.<init>()
            r14.f14054e = r13
            r11.f14101h = r14
        L_0x0119:
            java.lang.String r13 = "closeButton"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x013b
            org.json.JSONObject r13 = r12.getJSONObject(r13)
            r.h r14 = r11.f14101h
            r.f r13 = r9.b(r13)
            java.lang.String r15 = r13.f14038b
            boolean r15 = b.c.o(r15)
            if (r15 != 0) goto L_0x013b
            java.lang.String r15 = "true"
            r13.f14044h = r15
            r14.f14055f = r13
            r11.f14101h = r14
        L_0x013b:
            java.lang.String r13 = "acceptAll"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x014d
            org.json.JSONObject r13 = r12.getJSONObject(r13)
            r.f r13 = r9.b(r13)
            r11.f14102i = r13
        L_0x014d:
            java.lang.String r13 = "rejectAll"
            boolean r13 = r12.has(r13)
            if (r13 == 0) goto L_0x0161
            java.lang.String r13 = "rejectAll"
            org.json.JSONObject r13 = r12.getJSONObject(r13)
            r.f r13 = r9.b(r13)
            r11.f14103j = r13
        L_0x0161:
            java.lang.String r13 = "showPreferences"
            boolean r13 = r12.has(r13)
            if (r13 == 0) goto L_0x0175
            java.lang.String r13 = "showPreferences"
            org.json.JSONObject r12 = r12.getJSONObject(r13)
            r.f r12 = r9.b(r12)
            r11.f14104k = r12
        L_0x0175:
            java.lang.String r12 = "links"
            boolean r13 = r2.has(r12)
            if (r13 == 0) goto L_0x01a7
            org.json.JSONObject r2 = r2.getJSONObject(r12)
            java.lang.String r12 = "policyLink"
            boolean r13 = r2.has(r12)
            if (r13 == 0) goto L_0x0193
            org.json.JSONObject r12 = r2.getJSONObject(r12)
            r.o r12 = r9.e(r12)
            r11.f14105l = r12
        L_0x0193:
            java.lang.String r12 = "vendorList"
            boolean r13 = r2.has(r12)
            if (r13 == 0) goto L_0x01a7
            org.json.JSONObject r2 = r2.getJSONObject(r12)
            r.o r2 = r9.e(r2)
            r11.f14106m = r2
            goto L_0x01a7
        L_0x01a6:
            r11 = r6
        L_0x01a7:
            r.u r2 = r10.j()
            r.v r10 = r9.d()
            if (r11 != 0) goto L_0x01da
            if (r10 == 0) goto L_0x01d7
            java.lang.String r11 = r10.f14110b
            boolean r11 = b.c.o(r11)
            if (r11 == 0) goto L_0x01bc
            goto L_0x01d7
        L_0x01bc:
            java.lang.String r10 = r10.f14110b
            if (r2 != 0) goto L_0x01c3
            r11 = r6
            goto L_0x02c0
        L_0x01c3:
            r.o r11 = r2.f14105l
            r.c r12 = r11.f14064a
            r12.f14001c = r10
            r11.f14064a = r12
            r2.f14105l = r11
            r.o r11 = r2.f14106m
            r.c r12 = r11.f14064a
            r12.f14001c = r10
            r11.f14064a = r12
            r2.f14106m = r11
        L_0x01d7:
            r11 = r2
            goto L_0x02c0
        L_0x01da:
            if (r2 != 0) goto L_0x01de
            goto L_0x02c0
        L_0x01de:
            java.lang.String r12 = r11.f14094a
            java.lang.String r13 = r2.f14094a
            java.lang.String r12 = r.j.a(r12, r13)
            if (r12 == 0) goto L_0x01f0
            boolean r13 = b.c.o(r12)
            if (r13 != 0) goto L_0x01f0
            r11.f14094a = r12
        L_0x01f0:
            r.c r12 = r11.f14096c
            r.c r13 = r2.f14096c
            r.c r12 = r.j.m(r12, r13)
            r11.f14096c = r12
            r.c r12 = r11.f14098e
            r.c r13 = r2.f14098e
            r.c r12 = r.j.m(r12, r13)
            r11.f14098e = r12
            r.c r12 = r11.f14100g
            r.c r13 = r2.f14100g
            r.c r12 = r.j.m(r12, r13)
            r11.f14100g = r12
            r.c r12 = r11.f14097d
            r.c r13 = r2.f14097d
            r.c r12 = r.j.m(r12, r13)
            r11.f14097d = r12
            r.c r12 = r11.f14099f
            r.c r13 = r2.f14099f
            r.c r12 = r.j.m(r12, r13)
            r11.f14099f = r12
            r.o r12 = r11.f14105l
            r.o r13 = r2.f14105l
            r.o r12 = r.j.h(r12, r13, r10)
            r.o r13 = r2.f14105l
            r.c r14 = r13.f14064a
            java.lang.String r14 = r14.f14003e
            java.lang.String r13 = r13.f14067d
            boolean r15 = b.c.o(r14)
            if (r15 != 0) goto L_0x023c
            r.c r15 = r12.f14064a
            r15.f14003e = r14
        L_0x023c:
            boolean r14 = b.c.o(r13)
            if (r14 != 0) goto L_0x0244
            r12.f14067d = r13
        L_0x0244:
            r11.f14105l = r12
            r.o r12 = r11.f14106m
            r.o r13 = r2.f14106m
            r.o r10 = r.j.h(r12, r13, r10)
            r.o r12 = r2.f14106m
            r.c r12 = r12.f14064a
            java.lang.String r12 = r12.f14003e
            boolean r12 = b.c.o(r12)
            if (r12 != 0) goto L_0x0264
            r.c r12 = r10.f14064a
            r.o r13 = r2.f14106m
            r.c r13 = r13.f14064a
            java.lang.String r13 = r13.f14003e
            r12.f14003e = r13
        L_0x0264:
            r11.f14106m = r10
            r.f r10 = r11.f14102i
            r.f r12 = r2.f14102i
            r.f r10 = r.j.l(r10, r12)
            r11.f14102i = r10
            r.f r10 = r11.f14103j
            r.f r12 = r2.f14103j
            r.f r10 = r.j.l(r10, r12)
            r11.f14103j = r10
            r.f r10 = r11.f14104k
            r.f r12 = r2.f14104k
            r.f r10 = r.j.l(r10, r12)
            r.f r12 = r11.f14104k
            java.lang.String r12 = r12.f14040d
            r.f r13 = r2.f14104k
            java.lang.String r13 = r13.f14040d
            java.lang.String r12 = r.j.a(r12, r13)
            if (r12 == 0) goto L_0x0298
            boolean r13 = b.c.o(r12)
            if (r13 != 0) goto L_0x0298
            r10.f14040d = r12
        L_0x0298:
            r11.f14104k = r10
            r.h r10 = r11.f14101h
            r.h r12 = r2.f14101h
            r.h r10 = r.j.e(r10, r12)
            r11.f14101h = r10
            r.p r10 = r11.f14107n
            r.p r12 = r2.f14107n
            r.p r10 = r.j.i(r10, r12)
            r11.f14107n = r10
            java.lang.String r10 = r11.f14095b
            java.lang.String r2 = r2.f14095b
            java.lang.String r2 = r.j.a(r10, r2)
            if (r2 == 0) goto L_0x02c0
            boolean r10 = b.c.o(r2)
            if (r10 != 0) goto L_0x02c0
            r11.f14095b = r2
        L_0x02c0:
            if (r11 == 0) goto L_0x02c7
            r.u r2 = r.j.j(r7, r11)
            goto L_0x02d2
        L_0x02c7:
            r.u r2 = new r.u
            r2.<init>()
            r.u r2 = r.j.j(r7, r2)
            r2.f14108o = r5
        L_0x02d2:
            r.v r31 = r9.d()
            r.c r7 = r2.f14096c
            boolean r7 = r7.a()
            r9 = 8
            if (r7 == 0) goto L_0x02f6
            r.c r7 = r2.f14096c
            java.lang.String r7 = r7.f14003e
            if (r7 == 0) goto L_0x02ef
            int r7 = r7.length()
            if (r7 != 0) goto L_0x02ed
            goto L_0x02ef
        L_0x02ed:
            r7 = 0
            goto L_0x02f0
        L_0x02ef:
            r7 = 1
        L_0x02f0:
            if (r7 != 0) goto L_0x02f6
            r.c r7 = r2.f14096c
            r10 = 0
            goto L_0x02fa
        L_0x02f6:
            r.c r7 = r2.f14096c
            r10 = 8
        L_0x02fa:
            r7.f14004f = r10
            r.o r7 = r2.f14106m
            r.c r7 = r7.f14064a
            android.app.Application r10 = r1.B()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "com.onetrust.otpublishers.headless.preference"
            r11.append(r12)
            java.lang.String r12 = "OTT_DEFAULT_USER"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r10.getSharedPreferences(r11, r5)
            h.d r12 = new h.d
            java.lang.String r13 = "OTT_DEFAULT_USER"
            r12.<init>(r10, r13, r5)
            android.content.SharedPreferences r12 = r12.a()
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            java.lang.String r13 = r13.toString()
            java.lang.String r14 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r12 = r12.getString(r14, r13)
            boolean r12 = e.x.v(r12, r5)
            if (r12 == 0) goto L_0x0345
            java.lang.String r12 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r8 = r11.getString(r12, r8)
            h.f r12 = new h.f
            r12.<init>(r10, r11, r8)
            r8 = 1
            goto L_0x0347
        L_0x0345:
            r12 = r6
            r8 = 0
        L_0x0347:
            java.lang.String r10 = "IsIabEnabled"
            boolean r10 = r3.optBoolean(r10)
            if (r10 == 0) goto L_0x0378
            java.lang.String r8 = r7.f14003e
            if (r8 == 0) goto L_0x035c
            int r8 = r8.length()
            if (r8 != 0) goto L_0x035a
            goto L_0x035c
        L_0x035a:
            r8 = 0
            goto L_0x035d
        L_0x035c:
            r8 = 1
        L_0x035d:
            if (r8 == 0) goto L_0x0367
            java.lang.String r8 = "BannerIABPartnersLink"
            java.lang.String r8 = r3.optString(r8)
            r7.f14003e = r8
        L_0x0367:
            java.lang.String r8 = r7.f14003e
            if (r8 == 0) goto L_0x0374
            int r8 = r8.length()
            if (r8 != 0) goto L_0x0372
            goto L_0x0374
        L_0x0372:
            r8 = 0
            goto L_0x0375
        L_0x0374:
            r8 = 1
        L_0x0375:
            if (r8 != 0) goto L_0x0394
            goto L_0x0393
        L_0x0378:
            if (r8 == 0) goto L_0x037b
            r11 = r12
        L_0x037b:
            java.lang.String r8 = "OT_GENERAL_VENDORS_CONFIGURED"
            boolean r8 = r11.getBoolean(r8, r5)
            if (r8 == 0) goto L_0x0394
            java.lang.String r8 = r7.f14003e
            if (r8 == 0) goto L_0x0390
            int r8 = r8.length()
            if (r8 != 0) goto L_0x038e
            goto L_0x0390
        L_0x038e:
            r8 = 0
            goto L_0x0391
        L_0x0390:
            r8 = 1
        L_0x0391:
            if (r8 != 0) goto L_0x0394
        L_0x0393:
            r9 = 0
        L_0x0394:
            r7.f14004f = r9
            r.o r8 = r2.f14105l
            r.c r8 = r8.f14064a
            java.lang.String r8 = r8.f14003e
            if (r8 == 0) goto L_0x03a7
            int r8 = r8.length()
            if (r8 != 0) goto L_0x03a5
            goto L_0x03a7
        L_0x03a5:
            r8 = 0
            goto L_0x03a8
        L_0x03a7:
            r8 = 1
        L_0x03a8:
            if (r8 == 0) goto L_0x03b6
            r.o r8 = r2.f14105l
            r.c r8 = r8.f14064a
            java.lang.String r9 = "BannerLinkText"
            java.lang.String r9 = r3.optString(r9)
            r8.f14003e = r9
        L_0x03b6:
            r.o r8 = r2.f14105l
            java.lang.String r8 = r8.f14065b
            if (r8 == 0) goto L_0x03c5
            int r8 = r8.length()
            if (r8 != 0) goto L_0x03c3
            goto L_0x03c5
        L_0x03c3:
            r8 = 0
            goto L_0x03c6
        L_0x03c5:
            r8 = 1
        L_0x03c6:
            if (r8 == 0) goto L_0x03d2
            r.o r8 = r2.f14105l
            java.lang.String r9 = "BannerLink"
            java.lang.String r9 = r3.optString(r9)
            r8.f14065b = r9
        L_0x03d2:
            r.o r8 = r2.f14106m
            r8.f14064a = r7
            r.h r7 = r2.f14101h
            java.lang.String r8 = "BannerCloseButtonText"
            java.lang.String r8 = r3.optString(r8)
            r7.f14051b = r8
            r.p r7 = r2.f14107n
            java.lang.String r8 = "BannerLogoAriaLabel"
            java.lang.String r8 = r3.optString(r8)
            r7.f14071c = r8
            r.o r7 = r2.f14105l
            java.lang.String r8 = "PCPrivacyLinkActionAriaLabel"
            java.lang.String r8 = r3.optString(r8)
            r7.f14068e = r8
            androidx.lifecycle.d0<m.a> r7 = r1.K
            m.a r8 = new m.a
            r10 = r8
            java.lang.String r9 = "AlertMoreInfoText"
            r15 = 2
            java.lang.String r11 = e.x.h(r3, r9, r6, r15)
            java.lang.String r9 = "AlertAllowCookiesText"
            java.lang.String r12 = e.x.B(r3, r9)
            java.lang.String r9 = "BannerShowRejectAllButton"
            boolean r13 = e.x.x(r3, r9, r5, r15)
            java.lang.String r9 = "BannerRejectAllButtonText"
            java.lang.String r14 = e.x.h(r3, r9, r6, r15)
            java.lang.String r9 = "BannerSettingsButtonDisplayLink"
            boolean r9 = e.x.x(r3, r9, r5, r15)
            r4 = 2
            r15 = r9
            java.lang.String r9 = "BannerMPButtonColor"
            java.lang.String r16 = e.x.B(r3, r9)
            java.lang.String r9 = "BannerMPButtonTextColor"
            java.lang.String r17 = e.x.B(r3, r9)
            java.lang.String r9 = "TextColor"
            java.lang.String r18 = e.x.B(r3, r9)
            java.lang.String r9 = "ButtonColor"
            java.lang.String r19 = e.x.B(r3, r9)
            java.lang.String r9 = "ButtonTextColor"
            java.lang.String r20 = e.x.B(r3, r9)
            java.lang.String r9 = "BackgroundColor"
            java.lang.String r21 = e.x.B(r3, r9)
            java.lang.String r9 = "BannerLinksTextColor"
            java.lang.String r22 = e.x.B(r3, r9)
            java.lang.String r9 = "ShowBannerAcceptButton"
            boolean r23 = e.x.x(r3, r9, r5, r4)
            java.lang.String r9 = "ShowBannerCookieSettings"
            boolean r24 = e.x.x(r3, r9, r5, r4)
            java.lang.String r9 = "BannerAdditionalDescPlacement"
            java.lang.String r25 = e.x.h(r3, r9, r6, r4)
            java.lang.String r9 = "IsIabEnabled"
            boolean r26 = e.x.x(r3, r9, r5, r4)
            java.lang.String r5 = "IabType"
            java.lang.String r27 = e.x.B(r3, r5)
            java.lang.String r5 = "BannerDPDTitle"
            java.lang.String r28 = e.x.h(r3, r5, r6, r4)
            java.lang.String r5 = "BannerDPDDescription"
            java.lang.String r29 = e.x.h(r3, r5, r6, r4)
            r30 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r7.setValue(r8)
            r4 = 1
        L_0x0477:
            if (r4 != 0) goto L_0x047c
            r32.dismiss()
        L_0x047c:
            androidx.lifecycle.LiveData<m.a> r1 = r1.L
            androidx.lifecycle.v r2 = r32.getViewLifecycleOwner()
            u.h r3 = new u.h
            r3.<init>(r0)
            r1.observe(r2, r3)
        L_0x048a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.q.c():void");
    }

    public final void d() {
        j0 j0Var = this.Q;
        j0 j0Var2 = null;
        if (j0Var == null) {
            j0Var = null;
        }
        if (!j0Var.isAdded() && getActivity() != null) {
            j0 j0Var3 = this.Q;
            if (j0Var3 != null) {
                j0Var2 = j0Var3;
            }
            j0Var2.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(210, OTUIDisplayReason.getResponseMessage(210));
            d.b bVar = new d.b(5);
            bVar.f10794f = oTUIDisplayReason;
            this.R.v(bVar, this.L);
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        BottomSheetDialog bottomSheetDialog;
        super.onConfigurationChanged(configuration);
        OTLogger.a(3, "OTSDKBanner", "onConfigurationChanged:");
        if (this.X == null && getActivity() != null) {
            OTLogger.a(3, "OTSDKBanner", "onConfigurationChanged: null instance found, recreating bottomSheetDialog");
            s activity = getActivity();
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (!b.c.o(string)) {
                str = string;
            }
            if (str.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                bottomSheetDialog = new BottomSheetDialog(requireActivity(), fd.g.OTSDKTheme);
            } else {
                bottomSheetDialog = new BottomSheetDialog(requireActivity());
            }
            this.X = bottomSheetDialog;
        }
        b(configuration.orientation);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context context = getContext();
        if (v.b.i(context, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (b.c.o(string)) {
                string = str;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str);
                if (!b.c.o(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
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
        onCreateDialog.setOnShowListener(new d(this));
        return onCreateDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.R.c(requireContext(), layoutInflater, viewGroup, fd.e.fragment_ot_banner);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.L = null;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        c();
        j0 A0 = j0.A0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, this.L, this.O);
        A0.f15187s0 = this;
        A0.f15184p0 = I0().C;
        this.Q = A0;
        k2 a10 = k2.f15206f0.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.L, this.O);
        a10.Q = this;
        a10.z0(I0().C);
        this.P = a10;
    }

    public final x.a y0() {
        return (x.a) this.I.a(this, Z[0]);
    }

    public final void z0(String str) {
        d.b bVar = new d.b(17);
        bVar.f10792d = str;
        this.R.v(bVar, this.L);
        dismiss();
    }
}
