package v7;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.firebase.messaging.Constants;
import com.urbanairship.analytics.CustomEvent;
import h7.e;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\"\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, d2 = {"Lv7/b;", "", "Lh7/a;", "analyticsEvent", "Lorg/json/JSONObject;", "c", "Lu7/e;", "logLine", "a", "Ljava/util/HashMap;", "", "userProperties", "b", "Ljava/lang/String;", "accountId", "<init>", "(Ljava/lang/String;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f17199b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f17200a;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004¨\u0006\u001b"}, d2 = {"Lv7/b$a;", "", "", "ACCOUNT_ID", "Ljava/lang/String;", "ERROR", "ERROR_MESSAGE", "EVENT", "EVENT_NAME", "EVENT_PROPERTIES", "FILENAME", "INFO", "LOGGOS_ANDROID_CONTEXT", "LOGGOS_CONTEXT", "LOG_LEVEL", "MESSAGE", "PROPERTIES", "PROPERTY_NAME", "PROPERTY_VALUE", "SDK_VERSION", "TAG", "TIME", "TIMESTAMP_FORMAT", "TITLE", "UUID", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b(@NotNull String str) {
        this.f17200a = str;
    }

    private final JSONObject c(h7.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put(CustomEvent.EVENT_NAME, aVar.c());
            for (e eVar : aVar.d()) {
                jSONArray.put(new JSONObject().put(AppMeasurementSdk.ConditionalUserProperty.NAME, eVar.a()).put("value", eVar.b()));
            }
            jSONObject.put("properties", jSONArray);
        } catch (Exception e10) {
            c.f17176a.q("LoggosMessage", "Exception when serializing LPEvents to LoggosMessages", e10);
        }
        return jSONObject;
    }

    @NotNull
    public final JSONObject a(@NotNull u7.e eVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("context", "AndroidSdk");
            jSONObject.put("integrationVersion", "5.20.1");
            jSONObject.put("accountId", this.f17200a);
            jSONObject.put("time", new SimpleDateFormat("yyyy-mm-dd HH:MM:SS,SSS", Locale.ENGLISH).format(Long.valueOf(eVar.d())));
            jSONObject.put("filename", eVar.c());
            jSONObject.put("logLevel", eVar.a().getApiName());
            jSONObject.put("title", eVar.b());
            jSONObject.put("msg", eVar.toString());
            jSONObject.put("uid", UUID.randomUUID().toString());
        } catch (JSONException e10) {
            c.f17176a.q("LoggosMessage", "Exception when serializing Logs to LoggosMessages", e10);
        }
        return jSONObject;
    }

    @NotNull
    public final JSONObject b(@NotNull HashMap<String, Object> hashMap, @NotNull h7.a aVar) {
        boolean z10;
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("context", "AndroidSdk");
        String a10 = aVar.a();
        if (a10 == null || a10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            jSONObject.put("error_message", a10);
            str = Constants.IPC_BUNDLE_KEY_SEND_ERROR;
        } else {
            str = "info";
        }
        jSONObject.put("logLevel", str);
        for (Map.Entry next : hashMap.entrySet()) {
            jSONObject.put((String) next.getKey(), next.getValue());
        }
        JSONObject c10 = c(aVar);
        jSONObject.put(DataLayer.EVENT_KEY, aVar.c());
        jSONObject.put("event_properties", c10);
        return jSONObject;
    }
}
