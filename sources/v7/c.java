package v7;

import android.net.Uri;
import com.liveperson.infra.g;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import t8.d;
import z8.f;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\u000eB\u0007¢\u0006\u0004\b\f\u0010\rJ6\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000f"}, d2 = {"Lv7/c;", "", "", "domain", "", "Lorg/json/JSONObject;", "messages", "certificates", "Lv7/c$a;", "callback", "", "a", "<init>", "()V", "b", "infra_release"}, k = 1, mv = {1, 6, 0})
public class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f17201a = new b((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\"\u0010\u000b\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¨\u0006\f"}, d2 = {"Lv7/c$a;", "", "", "logId", "", "onSuccess", "", "Lorg/json/JSONObject;", "messages", "", "exception", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
    public interface a {
        void a(List<? extends JSONObject> list, Throwable th2);

        void onSuccess(String str);
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lv7/c$b;", "", "", "APP_NAME", "Ljava/lang/String;", "LOGGOS_URL", "MESSAGING_SDK", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\t"}, d2 = {"v7/c$c", "Lcom/liveperson/infra/g;", "", "", "response", "", "a", "exception", "onError", "infra_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: v7.c$c  reason: collision with other inner class name */
    public static final class C0242c implements g<String, Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f17202a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<JSONObject> f17203b;

        C0242c(a aVar, List<? extends JSONObject> list) {
            this.f17202a = aVar;
            this.f17203b = list;
        }

        /* renamed from: a */
        public void onSuccess(String str) {
            u7.c.f17176a.i("LoggosUploader", "Successfully uploaded report to Loggos.");
            a aVar = this.f17202a;
            if (aVar != null) {
                aVar.onSuccess(str);
            }
        }

        public void onError(Throwable th2) {
            u7.c.f17176a.q("LoggosUploader", "Error uploading report to Loggos.", th2);
            a aVar = this.f17202a;
            if (aVar != null) {
                aVar.a(this.f17203b, th2);
            }
        }
    }

    public void a(@NotNull String str, @NotNull List<? extends JSONObject> list, @NotNull List<String> list2, a aVar) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || list.isEmpty()) {
            u7.c.f17176a.p("LoggosUploader", "Domain or Message is empty. Did not send log to Loggos.");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (JSONObject put : list) {
            jSONArray.put(put);
        }
        s0 s0Var = s0.f39155a;
        v8.c cVar = new v8.c(Uri.parse(String.format("https://%s/api/loggos/log/", Arrays.copyOf(new Object[]{str}, 1))).buildUpon().appendQueryParameter("appName", "messaging_SDK_Android").build().toString(), f.HTTP_REQUEST);
        cVar.m(new d(jSONArray));
        cVar.o(list2);
        cVar.n(new C0242c(aVar, list));
        s8.c.d(cVar);
    }
}
