package g;

import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import okhttp3.Interceptor;
import okhttp3.Response;

public final /* synthetic */ class c implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f11358a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f11359b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f11360c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f11361d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f11362e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ OTSdkParams f11363f;

    public /* synthetic */ c(e eVar, String str, String str2, String str3, String str4, OTSdkParams oTSdkParams) {
        this.f11358a = eVar;
        this.f11359b = str;
        this.f11360c = str2;
        this.f11361d = str3;
        this.f11362e = str4;
        this.f11363f = oTSdkParams;
    }

    public final Response intercept(Interceptor.Chain chain) {
        return this.f11358a.c(this.f11359b, this.f11360c, this.f11361d, this.f11362e, this.f11363f, chain);
    }
}
