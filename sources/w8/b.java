package w8;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.g;
import com.sumsub.sentry.Device;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s9.t0;
import sk.t;
import sk.u;
import t8.e;
import z8.f;

@Metadata(bv = {}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001\u001eBm\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010#\u001a\u00020\t\u0012\b\u0010%\u001a\u0004\u0018\u00010\t\u0012\b\u0010)\u001a\u0004\u0018\u00010&\u0012\b\u0010+\u001a\u0004\u0018\u00010\t\u0012\u0010\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010,\u0012\b\u00101\u001a\u0004\u0018\u00010\t\u0012\b\u00103\u001a\u0004\u0018\u00010\t\u0012\u0006\u00107\u001a\u000204\u0012\b\u0010;\u001a\u0004\u0018\u000108¢\u0006\u0004\bG\u0010HJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0018\u0010\u0016\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0015H\u0002J\u0012\u0010\u0017\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\n\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0019\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002J\u0006\u0010\u001b\u001a\u00020\u000bJ\u0006\u0010\u001c\u001a\u00020\u000bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010)\u001a\u0004\u0018\u00010&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u001e\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010\"R\u0016\u00103\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u0010\"R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0004\u0018\u0001088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0016\u0010?\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u00106R\u0016\u0010A\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u00106R\u001a\u0010F\u001a\u0004\u0018\u00010C*\u00020B8BX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006J"}, d2 = {"Lw8/b;", "", "Lk7/b;", "authType", "Lv8/c;", "t", "httpPostRequest", "Lorg/json/JSONObject;", "v", "", "r", "", "A", "o", "token", "x", "Ljava/lang/Exception;", "exception", "Lp8/a;", "authFailureReason", "z", "Lkotlin/Exception;", "y", "C", "w", "B", "s", "p", "q", "Landroid/content/Context;", "a", "Landroid/content/Context;", "applicationContext", "b", "Ljava/lang/String;", "brandId", "c", "idpDomain", "Lk7/a;", "d", "Lk7/a;", "lpAuthenticationParams", "e", "hostVersion", "", "f", "Ljava/util/List;", "certificates", "g", "unAuthConnectorId", "h", "authConnectorId", "", "i", "Z", "performSteUp", "Ll7/a;", "j", "Ll7/a;", "authCallBack", "k", "shouldCancelAuth", "l", "isAnonymousRequest", "m", "refreshUnAuthTokenForStepUp", "Ls8/a;", "", "u", "(Ls8/a;)Ljava/lang/Integer;", "internalCode", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lk7/a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLl7/a;)V", "n", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f18816n = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f18817a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f18818b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18819c;

    /* renamed from: d  reason: collision with root package name */
    private final k7.a f18820d;

    /* renamed from: e  reason: collision with root package name */
    private final String f18821e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f18822f;

    /* renamed from: g  reason: collision with root package name */
    private final String f18823g;

    /* renamed from: h  reason: collision with root package name */
    private final String f18824h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final boolean f18825i;

    /* renamed from: j  reason: collision with root package name */
    private final l7.a f18826j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f18827k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f18828l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f18829m;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\nR\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004¨\u0006\u001b"}, d2 = {"Lw8/b$a;", "", "", "AUTHENTICATE", "Ljava/lang/String;", "DEFAULT_REDIRECT_URI", "IDP_ANONYMOUS_URL", "IDP_AUTH_URL", "", "IDP_REQUEST_TIMEOUT", "I", "IDP_SIGNUP_URL", "IDP_TOKEN_EXPIRED", "IDP_UN_AUTH_URL", "KEY_CODE", "KEY_CODE_VERIFIER", "KEY_ID_TOKEN", "KEY_LP_JWT", "KEY_REDIRECT_URI", "NETWORK_CONNECT_TIMEOUT_ERROR_CODE", "NETWORK_READ_TIMEOUT_ERROR_CODE", "SIGNUP", "TAG", "UN_AUTHORIZED_ERROR_CODE", "USER_EXPIRED_ERROR", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* renamed from: w8.b$b  reason: collision with other inner class name */
    public /* synthetic */ class C0268b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f18830a;

        static {
            int[] iArr = new int[k7.b.values().length];
            iArr[k7.b.AUTH.ordinal()] = 1;
            iArr[k7.b.UN_AUTH.ordinal()] = 2;
            iArr[k7.b.SIGN_UP.ordinal()] = 3;
            f18830a = iArr;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"w8/b$c", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "idpResponse", "", "b", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k7.b f18831a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f18832b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ v8.c f18833c;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f18834a;

            static {
                int[] iArr = new int[k7.b.values().length];
                iArr[k7.b.AUTH.ordinal()] = 1;
                iArr[k7.b.UN_AUTH.ordinal()] = 2;
                f18834a = iArr;
            }
        }

        c(k7.b bVar, b bVar2, v8.c cVar) {
            this.f18831a = bVar;
            this.f18832b = bVar2;
            this.f18833c = cVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            s8.a aVar;
            Integer num;
            s8.a aVar2;
            Integer num2;
            u7.c cVar = u7.c.f17176a;
            cVar.b("AuthRequest", "Error: idp url = " + this.f18833c.h() + ". Exception ", exc);
            if (exc != null && this.f18831a == k7.b.UN_AUTH) {
                this.f18832b.f18828l = false;
                String message = exc.getMessage();
                if (!TextUtils.isEmpty(message) && s.W(message, "2001", false, 2, (Object) null) && !TextUtils.isEmpty(this.f18832b.w())) {
                    this.f18832b.C("");
                    this.f18832b.z(exc, p8.a.USER_EXPIRED);
                    return;
                }
            } else if (exc != null && this.f18831a == k7.b.AUTH && this.f18832b.f18825i) {
                if (this.f18832b.f18829m) {
                    cVar.p("AuthRequest", "Failed to refresh UnAuth token. Abort step up. " + exc);
                    this.f18832b.f18829m = false;
                } else {
                    boolean z10 = exc instanceof s8.a;
                    if (z10) {
                        aVar = (s8.a) exc;
                    } else {
                        aVar = null;
                    }
                    if (aVar != null) {
                        num = Integer.valueOf(aVar.b());
                    } else {
                        num = null;
                    }
                    if (z10) {
                        aVar2 = (s8.a) exc;
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        num2 = this.f18832b.u(aVar2);
                    } else {
                        num2 = null;
                    }
                    if (num != null && num.intValue() == 401 && num2 != null && num2.intValue() == 1012) {
                        this.f18832b.y(exc);
                        return;
                    }
                }
            }
            this.f18832b.z(exc, (p8.a) null);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            int i10;
            String str2;
            u7.c cVar = u7.c.f17176a;
            cVar.a("AuthRequest", "onSuccess " + cVar.m(str));
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    k7.b bVar = this.f18831a;
                    if (bVar == null) {
                        i10 = -1;
                    } else {
                        i10 = a.f18834a[bVar.ordinal()];
                    }
                    if (i10 == 1) {
                        str2 = jSONObject.getString("token");
                    } else if (i10 != 2) {
                        str2 = jSONObject.getString("jwt");
                    } else {
                        str2 = jSONObject.getString("token");
                        if (this.f18832b.f18828l) {
                            this.f18832b.f18828l = false;
                            this.f18832b.C(str2);
                            b bVar2 = this.f18832b;
                            bVar2.A(bVar2.t(this.f18831a));
                            return;
                        } else if (this.f18832b.f18829m) {
                            this.f18832b.f18829m = false;
                            this.f18832b.B(str2);
                            b bVar3 = this.f18832b;
                            bVar3.A(bVar3.t(k7.b.AUTH));
                            return;
                        }
                    }
                    this.f18832b.x(str2);
                } catch (Exception e10) {
                    u7.c.f17176a.e("AuthRequest", r7.a.ERR_0000013C, "getHttpPostRequest: Failed to parse response: ", e10);
                    this.f18832b.f18828l = false;
                    this.f18832b.z(new Exception("getHttpPostRequest: Failed to parse response"), p8.a.CLIENT);
                }
            }
        }
    }

    public b(@NotNull Context context, @NotNull String str, String str2, k7.a aVar, String str3, List<String> list, String str4, String str5, boolean z10, l7.a aVar2) {
        this.f18817a = context;
        this.f18818b = str;
        this.f18819c = str2;
        this.f18820d = aVar;
        this.f18821e = str3;
        this.f18822f = list;
        this.f18823g = str4;
        this.f18824h = str5;
        this.f18825i = z10;
        this.f18826j = aVar2;
    }

    /* access modifiers changed from: private */
    public final void A(v8.c cVar) {
        if (cVar != null && !this.f18827k) {
            cVar.o(this.f18822f);
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("AuthRequest", "sendGeneralRequest: IDP request url : " + cVar.h());
            cVar.p(30000);
            o(cVar);
            s8.c.d(cVar);
        }
    }

    /* access modifiers changed from: private */
    public final void B(String str) {
        if (str != null) {
            c9.a.f17401b.a(this.f18817a).i(this.f18818b, str);
        }
    }

    /* access modifiers changed from: private */
    public final void C(String str) {
        if (str != null) {
            c9.a.f17401b.a(this.f18817a).k(this.f18818b, str);
        }
    }

    private final void o(v8.c cVar) {
        cVar.a(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, this.f18821e);
        cVar.a("platform", "Android");
        cVar.a("platformVer", String.valueOf(Build.VERSION.SDK_INT));
        cVar.a(Device.F, Build.MODEL);
        cVar.a("applicationId", r.L(this.f18818b, "\n", "", false, 4, (Object) null));
    }

    private final String r(k7.b bVar) {
        int i10;
        if (bVar == null) {
            i10 = -1;
        } else {
            try {
                i10 = C0268b.f18830a[bVar.ordinal()];
            } catch (Exception e10) {
                u7.c.f17176a.e("AuthRequest", r7.a.ERR_0000013E, "generateIdpRequestUrl: Failed to generate IDP request URL. ", e10);
                z(new Exception("generateIdpRequestUrl: Failed to generate IDP request URL. " + e10), p8.a.CLIENT);
                return null;
            }
        }
        if (i10 == 1) {
            if (!this.f18825i) {
                if (this.f18824h == null) {
                    s0 s0Var = s0.f39155a;
                    return String.format("https://%s/api/account/%s/app/default/%s?v=2.0", Arrays.copyOf(new Object[]{this.f18819c, this.f18818b, "authenticate"}, 3));
                }
            }
            s0 s0Var2 = s0.f39155a;
            return String.format("https://%s/api/account/%s/app/%s/%s?v=3.0", Arrays.copyOf(new Object[]{this.f18819c, this.f18818b, this.f18824h, "authenticate"}, 4));
        } else if (i10 != 2) {
            s0 s0Var3 = s0.f39155a;
            return String.format("https://%s/api/account/%s/%s?v=1.0", Arrays.copyOf(new Object[]{this.f18819c, this.f18818b, "signup"}, 3));
        } else if (this.f18828l) {
            s0 s0Var4 = s0.f39155a;
            return String.format("https://%s/api/account/%s/anonymous/authorize", Arrays.copyOf(new Object[]{this.f18819c, this.f18818b}, 2));
        } else {
            s0 s0Var5 = s0.f39155a;
            return String.format("https://%s/api/account/%s/app/%s/%s?v=3.0", Arrays.copyOf(new Object[]{this.f18819c, this.f18818b, this.f18823g, "authenticate"}, 4));
        }
    }

    private final String s() {
        return c9.a.f17401b.a(this.f18817a).e(this.f18818b, "");
    }

    /* access modifiers changed from: private */
    public final v8.c t(k7.b bVar) {
        v8.c cVar = new v8.c(r(bVar), f.AUTHENTICATION_AUTHED_FLOW);
        JSONObject v10 = v(bVar, cVar);
        if (v10 != null) {
            cVar.m(new e(v10));
        } else if (bVar == k7.b.AUTH) {
            return null;
        }
        cVar.n(new c(bVar, this, cVar));
        return cVar;
    }

    /* access modifiers changed from: private */
    public final Integer u(s8.a aVar) {
        Object obj;
        try {
            t.a aVar2 = t.f39789b;
            obj = t.b(Integer.valueOf(Integer.parseInt(new JSONObject(aVar.a()).optString("internalErrorCode"))));
        } catch (Throwable th2) {
            t.a aVar3 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        if (t.g(obj)) {
            obj = null;
        }
        return (Integer) obj;
    }

    private final JSONObject v(k7.b bVar, v8.c cVar) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject = new JSONObject();
        if (bVar == null) {
            i10 = -1;
        } else {
            try {
                i10 = C0268b.f18830a[bVar.ordinal()];
            } catch (Exception e10) {
                u7.c.f17176a.e("AuthRequest", r7.a.ERR_0000013D, "getRequestBody: Failed to build request body for request of type: " + bVar + ". ", e10);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getRequestBody: Failed to build request body for request of type: ");
                sb2.append(bVar);
                z(new Exception(sb2.toString()), p8.a.CLIENT);
                return null;
            }
        }
        boolean z10 = true;
        if (i10 == 1) {
            cVar.q(f.AUTHENTICATION_AUTHED_FLOW);
            k7.a aVar = this.f18820d;
            if (aVar != null) {
                str = aVar.b();
            } else {
                str = null;
            }
            k7.a aVar2 = this.f18820d;
            if (aVar2 != null) {
                str2 = aVar2.f();
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("code", str);
                if (this.f18825i) {
                    jSONObject.put("lp_jwt", s());
                    cVar.q(f.AUTHENTICATION_STEP_UP_FLOW);
                }
                k7.a aVar3 = this.f18820d;
                if (aVar3 != null) {
                    str3 = aVar3.g();
                } else {
                    str3 = null;
                }
                if (TextUtils.isEmpty(str3)) {
                    jSONObject.put("redirect_uri", "https://liveperson.net");
                } else {
                    k7.a aVar4 = this.f18820d;
                    if (aVar4 != null) {
                        str6 = aVar4.g();
                    } else {
                        str6 = null;
                    }
                    jSONObject.put("redirect_uri", str6);
                }
                k7.a aVar5 = this.f18820d;
                if (aVar5 != null) {
                    str4 = aVar5.e();
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    if (str4.length() != 0) {
                        z10 = false;
                    }
                }
                if (!z10) {
                    k7.a aVar6 = this.f18820d;
                    if (aVar6 != null) {
                        str5 = aVar6.e();
                    } else {
                        str5 = null;
                    }
                    jSONObject.put("code_verifier", str5);
                    cVar.q(f.AUTHENTICATION_CODE_PKCE_FLOW);
                }
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("id_token", str2);
                if (this.f18825i) {
                    jSONObject.put("lp_jwt", s());
                    cVar.q(f.AUTHENTICATION_STEP_UP_FLOW);
                }
            } else {
                z(new Exception("getRequestBody: Failed to authenticate. No JWT nor authKey was provided"), p8.a.AUTH_INVALID);
                return null;
            }
        } else if (i10 != 2) {
            cVar.q(f.AUTHENTICATION_SIGNUP_FLOW);
            return null;
        } else {
            String w10 = w();
            if (TextUtils.isEmpty(w10)) {
                return null;
            }
            jSONObject.put("id_token", w10);
            cVar.q(f.AUTHENTICATION_NON_AUTHED_FLOW);
        }
        return jSONObject;
    }

    /* access modifiers changed from: private */
    public final String w() {
        return c9.a.f17401b.a(this.f18817a).h(this.f18818b, (String) null);
    }

    /* access modifiers changed from: private */
    public final void x(String str) {
        if (!this.f18827k) {
            t0 t0Var = t0.f27945a;
            String a10 = t0Var.a(str);
            String b10 = t0Var.b(str);
            u7.c cVar = u7.c.f17176a;
            cVar.a("AuthRequest", "handleSuccess: Extracted consumerId: " + cVar.m(a10));
            l7.a aVar = this.f18826j;
            if (aVar != null) {
                aVar.c(new n8.a(this.f18820d, this.f18818b, a10, b10, str));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void y(Exception exc) {
        boolean z10;
        u7.c cVar = u7.c.f17176a;
        cVar.p("AuthRequest", "Refresh Un Auth token because: " + exc);
        String str = this.f18823g;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.p("AuthRequest", "Missing UnAuth connectorId. Abort Step-up");
            z(exc, p8.a.STEP_UP_FAILURE);
            return;
        }
        this.f18829m = true;
        this.f18828l = true;
        A(t(k7.b.UN_AUTH));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0067, code lost:
        if (r1.intValue() != 598) goto L_0x0069;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(java.lang.Exception r7, p8.a r8) {
        /*
            r6 = this;
            u7.c r0 = u7.c.f17176a
            r7.a r1 = r7.a.ERR_0000013F
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "sendErrorCallback: Sending error callback. (AuthFailureReason: "
            r2.append(r3)
            r2.append(r8)
            r3 = 41
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "AuthRequest"
            r0.e(r3, r1, r2, r7)
            r0 = 0
            if (r7 == 0) goto L_0x004c
            boolean r1 = r7 instanceof s8.a     // Catch:{ Exception -> 0x0049 }
            if (r1 == 0) goto L_0x002a
            r1 = r7
            s8.a r1 = (s8.a) r1     // Catch:{ Exception -> 0x0049 }
            goto L_0x002b
        L_0x002a:
            r1 = r0
        L_0x002b:
            if (r1 == 0) goto L_0x0036
            int r1 = r1.b()     // Catch:{ Exception -> 0x0049 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0049 }
            goto L_0x0037
        L_0x0036:
            r1 = r0
        L_0x0037:
            boolean r2 = r7 instanceof s8.a     // Catch:{ Exception -> 0x0049 }
            if (r2 == 0) goto L_0x003f
            r2 = r7
            s8.a r2 = (s8.a) r2     // Catch:{ Exception -> 0x0049 }
            goto L_0x0040
        L_0x003f:
            r2 = r0
        L_0x0040:
            if (r2 == 0) goto L_0x0047
            java.lang.Integer r2 = r6.u(r2)     // Catch:{ Exception -> 0x0049 }
            goto L_0x004e
        L_0x0047:
            r2 = r0
            goto L_0x004e
        L_0x0049:
            r7 = move-exception
            goto L_0x00ad
        L_0x004c:
            r1 = r0
            r2 = r1
        L_0x004e:
            if (r8 != 0) goto L_0x00a0
            boolean r8 = r7 instanceof javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ Exception -> 0x0049 }
            if (r8 == 0) goto L_0x0057
            p8.a r8 = p8.a.INVALID_CERTIFICATE     // Catch:{ Exception -> 0x0049 }
            goto L_0x00a0
        L_0x0057:
            boolean r8 = r7 instanceof java.net.UnknownHostException     // Catch:{ Exception -> 0x0049 }
            if (r8 == 0) goto L_0x005e
            p8.a r8 = p8.a.CLIENT     // Catch:{ Exception -> 0x0049 }
            goto L_0x00a0
        L_0x005e:
            r8 = 598(0x256, float:8.38E-43)
            if (r1 != 0) goto L_0x0063
            goto L_0x0069
        L_0x0063:
            int r4 = r1.intValue()     // Catch:{ Exception -> 0x0049 }
            if (r4 == r8) goto L_0x009e
        L_0x0069:
            r8 = 599(0x257, float:8.4E-43)
            if (r1 != 0) goto L_0x006e
            goto L_0x0075
        L_0x006e:
            int r4 = r1.intValue()     // Catch:{ Exception -> 0x0049 }
            if (r4 != r8) goto L_0x0075
            goto L_0x009e
        L_0x0075:
            if (r1 == 0) goto L_0x008d
            kotlin.ranges.IntRange r8 = new kotlin.ranges.IntRange     // Catch:{ Exception -> 0x0049 }
            r4 = 500(0x1f4, float:7.0E-43)
            r5 = 596(0x254, float:8.35E-43)
            r8.<init>(r4, r5)     // Catch:{ Exception -> 0x0049 }
            int r4 = r1.intValue()     // Catch:{ Exception -> 0x0049 }
            boolean r8 = r8.i(r4)     // Catch:{ Exception -> 0x0049 }
            if (r8 == 0) goto L_0x008d
            p8.a r8 = p8.a.IDP_FAILURE     // Catch:{ Exception -> 0x0049 }
            goto L_0x00a0
        L_0x008d:
            r8 = 1012(0x3f4, float:1.418E-42)
            if (r2 != 0) goto L_0x0092
            goto L_0x009b
        L_0x0092:
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x0049 }
            if (r2 != r8) goto L_0x009b
            p8.a r8 = p8.a.TOKEN_EXPIRED     // Catch:{ Exception -> 0x0049 }
            goto L_0x00a0
        L_0x009b:
            p8.a r8 = p8.a.UNKNOWN     // Catch:{ Exception -> 0x0049 }
            goto L_0x00a0
        L_0x009e:
            p8.a r8 = p8.a.NETWORK     // Catch:{ Exception -> 0x0049 }
        L_0x00a0:
            l7.a r2 = r6.f18826j     // Catch:{ Exception -> 0x0049 }
            if (r2 == 0) goto L_0x00c4
            o8.a r4 = new o8.a     // Catch:{ Exception -> 0x0049 }
            r4.<init>(r8, r7, r1)     // Catch:{ Exception -> 0x0049 }
            r2.a(r4)     // Catch:{ Exception -> 0x0049 }
            goto L_0x00c4
        L_0x00ad:
            u7.c r8 = u7.c.f17176a
            r7.a r1 = r7.a.ERR_00000140
            java.lang.String r2 = "sendErrorCallback: Failed to send error callback: "
            r8.e(r3, r1, r2, r7)
            l7.a r8 = r6.f18826j
            if (r8 == 0) goto L_0x00c4
            o8.a r1 = new o8.a
            p8.a r2 = p8.a.UNKNOWN
            r1.<init>(r2, r7, r0)
            r8.a(r1)
        L_0x00c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.b.z(java.lang.Exception, p8.a):void");
    }

    public final void p() {
        int i10;
        k7.b bVar = k7.b.UN_AUTH;
        boolean z10 = false;
        this.f18827k = false;
        k7.a aVar = this.f18820d;
        if (aVar != null) {
            bVar = aVar.c();
        }
        if (bVar == null) {
            i10 = -1;
        } else {
            i10 = C0268b.f18830a[bVar.ordinal()];
        }
        if (i10 != 1) {
            if (i10 == 2) {
                this.f18828l = true;
            } else if (i10 != 3) {
                u7.c cVar = u7.c.f17176a;
                r7.a aVar2 = r7.a.ERR_0000013B;
                cVar.d("AuthRequest", aVar2, "authenticate: Unknown authentication type found: " + bVar + '.');
                z(new Exception("authenticate: Unknown authentication type found: " + bVar + '.'), p8.a.AUTH_INVALID);
                return;
            }
        } else if (this.f18825i) {
            String s10 = s();
            if (s10 == null || s10.length() == 0) {
                z10 = true;
            }
            if (z10) {
                y(new Exception("Missing authentication token."));
                return;
            }
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.i("AuthRequest", "authenticate: Send request to authenticate. Consumer type: " + bVar);
        A(t(bVar));
    }

    public final void q() {
        this.f18827k = true;
    }
}
