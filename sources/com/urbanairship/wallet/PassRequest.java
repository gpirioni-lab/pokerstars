package com.urbanairship.wallet;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.perf.FirebasePerformance;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestSession;
import com.urbanairship.http.Response;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

public class PassRequest {

    /* renamed from: k  reason: collision with root package name */
    private static final Executor f38098k = AirshipExecutors.newSerialExecutor();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f38099a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f38100b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f38101c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Collection<Field> f38102d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Collection<Field> f38103e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final String f38104f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final String f38105g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final RequestSession f38106h;

    /* renamed from: i  reason: collision with root package name */
    private final Executor f38107i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public a f38108j;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f38109a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f38110b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final List<Field> f38111c = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public final List<Field> f38112d = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f38113e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public String f38114f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public String f38115g;

        @NonNull
        public Builder addField(@NonNull Field field) {
            this.f38111c.add(field);
            return this;
        }

        @NonNull
        public PassRequest build() {
            if (!TextUtils.isEmpty(this.f38109a) && !TextUtils.isEmpty(this.f38110b)) {
                return new PassRequest(this);
            }
            throw new IllegalStateException("The apiKey or templateId is missing.");
        }

        @NonNull
        public Builder setAuth(@NonNull String str, @NonNull String str2) {
            this.f38109a = str2;
            this.f38115g = str;
            return this;
        }

        @NonNull
        public Builder setBarcodeAltText(@NonNull String str, @NonNull String str2) {
            this.f38112d.add(Field.newBuilder().setName("barcodeAltText").setValue(str).setLabel(str2).build());
            return this;
        }

        @NonNull
        public Builder setBarcodeValue(@NonNull String str, @NonNull String str2) {
            this.f38112d.add(Field.newBuilder().setName("barcode_value").setValue(str).setLabel(str2).build());
            return this;
        }

        @NonNull
        public Builder setExpirationDate(@NonNull String str, @NonNull String str2) {
            this.f38112d.add(Field.newBuilder().setName("expirationDate").setValue(str).setLabel(str2).build());
            return this;
        }

        @NonNull
        public Builder setExternalId(@Nullable String str) {
            this.f38114f = str;
            return this;
        }

        @NonNull
        public Builder setTag(@Nullable String str) {
            this.f38113e = str;
            return this;
        }

        @NonNull
        public Builder setTemplateId(@NonNull String str) {
            this.f38110b = str;
            return this;
        }
    }

    class a implements Runnable {
        a() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ Pass b(int i10, Map map, String str) throws Exception {
            if (UAHttpStatusUtil.inSuccessRange(i10)) {
                return Pass.a(JsonValue.parseString(str));
            }
            return null;
        }

        public void run() {
            JsonMap jsonMap;
            RequestAuth.BasicAuth basicAuth;
            UALog.i("Requesting pass %s", PassRequest.this.f38101c);
            Uri j10 = PassRequest.this.j();
            if (j10 == null) {
                UALog.e("PassRequest - Invalid pass URL", new Object[0]);
                PassRequest.this.f38108j.f(-1, (Pass) null);
                return;
            }
            JsonMap.Builder newBuilder = JsonMap.newBuilder();
            for (Field field : PassRequest.this.f38102d) {
                newBuilder.putOpt(field.a(), field.toJsonValue());
            }
            if (!PassRequest.this.f38103e.isEmpty()) {
                JsonMap.Builder newBuilder2 = JsonMap.newBuilder();
                for (Field field2 : PassRequest.this.f38103e) {
                    newBuilder2.putOpt(field2.a(), field2.toJsonValue());
                }
                jsonMap = newBuilder2.build();
            } else {
                jsonMap = null;
            }
            JsonMap build = JsonMap.newBuilder().putOpt("headers", jsonMap).put("fields", (JsonSerializable) newBuilder.build()).putOpt("tag", PassRequest.this.f38104f).put("publicURL", (JsonSerializable) JsonMap.newBuilder().put(SessionDescription.ATTR_TYPE, "multiple").build()).putOpt("externalId", PassRequest.this.f38105g).build();
            HashMap hashMap = new HashMap();
            hashMap.put("Api-Revision", "1.2");
            if (PassRequest.this.f38099a == null || PassRequest.this.f38100b == null) {
                basicAuth = null;
            } else {
                basicAuth = new RequestAuth.BasicAuth(PassRequest.this.f38099a, PassRequest.this.f38100b);
            }
            Request request = new Request(j10, FirebasePerformance.HttpMethod.POST, basicAuth, new RequestBody.Json((JsonSerializable) build), hashMap);
            UALog.d("Requesting pass %s with payload: %s", j10, build);
            try {
                Response execute = PassRequest.this.f38106h.execute(request, new b());
                UALog.d("Pass %s request finished with status %s", PassRequest.this.f38101c, Integer.valueOf(execute.getStatus()));
                PassRequest.this.f38108j.f(execute.getStatus(), (Pass) execute.getResult());
            } catch (RequestException e10) {
                UALog.e(e10, "PassRequest - Request failed", new Object[0]);
                PassRequest.this.f38108j.f(-1, (Pass) null);
            }
            PassRequest.this.f38108j.run();
        }
    }

    PassRequest(@NonNull Builder builder, @NonNull RequestSession requestSession, @NonNull Executor executor) {
        this.f38100b = builder.f38109a;
        this.f38099a = builder.f38115g;
        this.f38101c = builder.f38110b;
        this.f38102d = builder.f38111c;
        this.f38103e = builder.f38112d;
        this.f38104f = builder.f38113e;
        this.f38105g = builder.f38114f;
        this.f38106h = requestSession;
        this.f38107i = executor;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public void cancel() {
        a aVar = this.f38108j;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    @SuppressLint({"NewApi"})
    public void execute(@NonNull Callback callback) {
        execute(callback, (Looper) null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Uri j() {
        UrlBuilder appendEncodedPath = UAirship.shared().getRuntimeConfig().getUrlConfig().walletUrl().appendEncodedPath("v1/pass").appendEncodedPath(this.f38101c);
        if (this.f38099a == null) {
            appendEncodedPath.appendQueryParameter("api_key", this.f38100b);
        }
        return appendEncodedPath.build();
    }

    @NonNull
    public String toString() {
        return "PassRequest{ templateId: " + this.f38101c + ", fields: " + this.f38102d + ", tag: " + this.f38104f + ", externalId: " + this.f38105g + ", headers: " + this.f38103e + " }";
    }

    @SuppressLint({"NewApi"})
    public void execute(@NonNull Callback callback, @Nullable Looper looper) {
        if (this.f38108j == null) {
            this.f38108j = new a(callback, looper);
            this.f38107i.execute(new a());
            return;
        }
        throw new IllegalStateException("PassRequest can only be executed once.");
    }

    PassRequest(@NonNull Builder builder) {
        this(builder, UAirship.shared().getRuntimeConfig().getRequestSession(), f38098k);
    }
}
