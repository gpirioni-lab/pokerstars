package w;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import e.x;
import h.d;
import h.f;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import r.c;
import r.u;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00018B\u001f\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u00102\u001a\u000201¢\u0006\u0004\b6\u00107J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\u0002J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\u0002J\b\u0010\r\u001a\u0004\u0018\u00010\u0002J\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u001bJ\u0006\u0010\u001f\u001a\u00020\u001bJ\u000e\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0002R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "Landroidx/lifecycle/b;", "", "getAcceptButtonBackgroundColor", "getAcceptButtonTextColor", "getAdditionalDescriptionTextColor", "getAlertNoticeTextColor", "", "getBannerHeightRatio", "getBannerIABDescriptionText", "getBannerIABDescriptionTextColor", "getBannerIABTitleTextColor", "getBannerLayoutBackgroundColor", "getBannerTitleColor", "getCloseBannerButtonBackgroundColor", "getCloseBannerButtonTextColor", "getCloseBannerColor", "getCloseBannerTextColor", "getPreferenceCenterButtonBackgroundColor", "getPreferenceCenterButtonBorderColor", "getPreferenceCenterButtonTextColor", "getRejectButtonBackgroundColor", "getRejectButtonTextColor", "getSmallBannerTitleColor", "getSmallCloseButtonColor", "", "themeMode", "", "initializeData", "isBannerLogoVisible", "isBannerTopLayoutVisible", "isSmallBannerTopLayoutVisible", "type", "", "onSaveConsent", "Landroidx/lifecycle/d0;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "_bannerData", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/LiveData;", "bannerData", "Landroidx/lifecycle/LiveData;", "getBannerData", "()Landroidx/lifecycle/LiveData;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Landroid/content/SharedPreferences;", "otSharedPreference", "Landroid/content/SharedPreferences;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;Landroid/content/SharedPreferences;)V", "Factory", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class a extends b {
    @NotNull
    public final OTPublishersHeadlessSDK C;
    @NotNull
    public final SharedPreferences I;
    @NotNull
    public final d0<m.a> K;
    @NotNull
    public final LiveData<m.a> L;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel$Factory;", "Landroidx/lifecycle/x0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Landroid/app/Application;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: w.a$a  reason: collision with other inner class name */
    public static final class C0213a implements x0.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Application f15927a;

        public C0213a(@NotNull Application application) {
            this.f15927a = application;
        }

        @NotNull
        public <T extends u0> T create(@NotNull Class<T> cls) {
            f fVar;
            Application application = this.f15927a;
            boolean z10 = false;
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new d(application, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                z10 = true;
                fVar = new f(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                fVar = null;
            }
            if (z10) {
                sharedPreferences = fVar;
            }
            return new a(this.f15927a, new OTPublishersHeadlessSDK(this.f15927a), sharedPreferences);
        }

        public /* synthetic */ u0 create(Class cls, o2.a aVar) {
            return y0.b(this, cls, aVar);
        }
    }

    public a(@NotNull Application application, @NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NotNull SharedPreferences sharedPreferences) {
        super(application);
        this.C = oTPublishersHeadlessSDK;
        this.I = sharedPreferences;
        d0<m.a> d0Var = new d0<>();
        this.K = d0Var;
        this.L = d0Var;
    }

    public final String C() {
        String str;
        boolean z10;
        u uVar;
        c cVar;
        m.a value = this.K.getValue();
        if (value == null || (uVar = value.f12136t) == null || (cVar = uVar.f14100g) == null) {
            str = null;
        } else {
            str = cVar.f14001c;
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(true ^ z10)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        m.a value2 = this.K.getValue();
        if (value2 != null) {
            return value2.f12124h;
        }
        return null;
    }

    public final void a(@NotNull String str) {
        this.C.saveConsent(str);
    }

    public final String b() {
        String str;
        String str2;
        String str3;
        m.a value = this.K.getValue();
        String str4 = "";
        if (value == null || (str = value.f12135s) == null) {
            return str4;
        }
        m.a value2 = this.K.getValue();
        if (value2 != null) {
            str2 = value2.f12135s;
        } else {
            str2 = null;
        }
        Pattern compile = Pattern.compile(".*\\<[^>]+>.*", 32);
        if (str2 != null) {
            str4 = str2;
        }
        if (compile.matcher(str4).matches()) {
            m.a value3 = this.K.getValue();
            if (value3 != null) {
                str3 = value3.f12135s;
            } else {
                str3 = null;
            }
            String L2 = r.L(str3, "\\/", "/", false, 4, (Object) null);
            if (!r.R(L2, "[", false, 2, (Object) null) && !r.A(L2, "]", false, 2, (Object) null)) {
                return L2;
            }
            m.a value4 = this.K.getValue();
            if (value4 != null) {
                return value4.a(L2);
            }
            return null;
        }
        m.a value5 = this.K.getValue();
        if (value5 != null) {
            return value5.a(str);
        }
        return null;
    }

    public final String c() {
        String str;
        boolean z10;
        u uVar;
        r.f fVar;
        m.a value = this.K.getValue();
        if (value == null || (uVar = value.f12136t) == null || (fVar = uVar.f14104k) == null) {
            str = null;
        } else {
            str = fVar.c();
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(true ^ z10)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        m.a value2 = this.K.getValue();
        if (value2 != null) {
            return value2.f12123g;
        }
        return null;
    }
}
