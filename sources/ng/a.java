package ng;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import tg.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public final vg.a f39375a;

    /* renamed from: b  reason: collision with root package name */
    public final String f39376b;

    /* renamed from: c  reason: collision with root package name */
    public final String f39377c;

    /* renamed from: d  reason: collision with root package name */
    public final String f39378d;

    public a(@NonNull vg.a aVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f39375a = aVar;
        this.f39376b = str;
        this.f39377c = str2;
        this.f39378d = str3;
    }

    @NonNull
    public b a() {
        HashMap hashMap = new HashMap();
        hashMap.put("basisForProcessing", this.f39375a.toString().toLowerCase());
        hashMap.put("documentId", this.f39376b);
        hashMap.put("documentVersion", this.f39377c);
        hashMap.put("documentDescription", this.f39378d);
        return new b("iglu:com.snowplowanalytics.snowplow/gdpr/jsonschema/1-0-0", (Object) hashMap);
    }
}
