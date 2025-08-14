package com.plaid.internal;

import android.net.Uri;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.internal.xd;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class qb extends WebChromeClient {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final androidx.activity.result.c<String> f23184a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final androidx.activity.result.c<Unit> f23185b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final PlaidWebview.a f23186c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final bb f23187d;

    public static final class a extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PermissionRequest f23188a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String[] f23189b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(PermissionRequest permissionRequest, String[] strArr) {
            super(0);
            this.f23188a = permissionRequest;
            this.f23189b = strArr;
        }

        public Object invoke() {
            this.f23188a.grant(this.f23189b);
            return Unit.f39065a;
        }
    }

    public static final class b extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PermissionRequest f23190a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(PermissionRequest permissionRequest) {
            super(0);
            this.f23190a = permissionRequest;
        }

        public Object invoke() {
            this.f23190a.deny();
            return Unit.f39065a;
        }
    }

    public static final class c extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qb f23191a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(qb qbVar) {
            super(0);
            this.f23191a = qbVar;
        }

        public Object invoke() {
            androidx.activity.result.c<Unit> cVar = this.f23191a.f23185b;
            Unit unit = Unit.f39065a;
            cVar.a(unit);
            return unit;
        }
    }

    public qb(@NotNull androidx.activity.result.c<String> cVar, @NotNull androidx.activity.result.c<Unit> cVar2, @NotNull PlaidWebview.a aVar, @NotNull bb bbVar) {
        this.f23184a = cVar;
        this.f23185b = cVar2;
        this.f23186c = aVar;
        this.f23187d = bbVar;
    }

    public void onPermissionRequest(PermissionRequest permissionRequest) {
        if (permissionRequest != null) {
            if (m.z(permissionRequest.getResources(), "android.webkit.resource.VIDEO_CAPTURE")) {
                Object[] array = q.e("android.webkit.resource.VIDEO_CAPTURE").toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (this.f23187d.a()) {
                        permissionRequest.grant(strArr);
                    } else {
                        this.f23187d.a(new a(permissionRequest, strArr), new b(permissionRequest));
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            String[] resources = permissionRequest.getResources();
            ArrayList<String> arrayList = new ArrayList<>();
            int length = resources.length;
            int i10 = 0;
            while (i10 < length) {
                String str = resources[i10];
                i10++;
                if (!Intrinsics.a(str, "android.webkit.resource.VIDEO_CAPTURE")) {
                    arrayList.add(str);
                }
            }
            for (String i11 : arrayList) {
                xd.a.b(xd.f23627a, Intrinsics.i("WebView requesting unsupported permission - ", i11), false, 2);
            }
        }
    }

    public void onProgressChanged(@NotNull WebView webView, int i10) {
        if (i10 == 100) {
            i10 = 0;
        }
        super.onProgressChanged(webView, i10);
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean z10;
        boolean z11;
        if (valueCallback == null) {
            return false;
        }
        this.f23186c.a(valueCallback);
        if (fileChooserParams != null && fileChooserParams.isCaptureEnabled()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String[] acceptTypes = fileChooserParams.getAcceptTypes();
            if (acceptTypes != null && m.z(acceptTypes, "image/jpeg")) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (webView == null) {
                    return false;
                }
                if (this.f23187d.a()) {
                    this.f23185b.a(Unit.f39065a);
                } else {
                    this.f23187d.a(new c(this), ab.f21494a);
                }
                return true;
            }
        }
        this.f23184a.a("*/*");
        return true;
    }
}
