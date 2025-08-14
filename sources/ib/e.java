package ib;

import android.net.Uri;
import android.text.TextUtils;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;
import z8.f;

public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f26137a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26138b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26139c;

    /* renamed from: d  reason: collision with root package name */
    private final j0 f26140d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final g<Uri, Exception> f26141e;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.e("IncaGetFileUrlRequest", r7.a.ERR_000000CF, "Exception", exc);
            e.this.f26141e.onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("IncaGetFileUrlRequest", "onSuccess with INCA file response details " + str);
            if (!TextUtils.isEmpty(str)) {
                try {
                    e.this.f26141e.onSuccess(Uri.parse(new JSONObject(str).optString("urlForDownload")));
                } catch (JSONException e10) {
                    e.this.f26141e.onError(e10);
                }
            }
        }
    }

    public e(j0 j0Var, String str, String str2, String str3, g<Uri, Exception> gVar) {
        this.f26140d = j0Var;
        this.f26137a = str;
        this.f26138b = str2;
        this.f26139c = str3;
        this.f26141e = gVar;
    }

    public void execute() {
        String str;
        Uri build = Uri.parse(String.format("https://%s/messaging_history/api/account/%s/conversations/consumer/file-sharing?conversationId=%s&fileId=%s", new Object[]{this.f26140d.f28011b.j(this.f26137a, "msgHist"), this.f26137a, this.f26138b, this.f26139c})).buildUpon().appendQueryParameter("source", "SDK_Android_History").build();
        u7.c cVar = u7.c.f17176a;
        cVar.a("IncaGetFileUrlRequest", "Getting inca messages url " + build.toString());
        gb.c c10 = this.f26140d.f28011b.c(this.f26137a);
        if (c10 == null) {
            str = "";
        } else {
            str = c10.g();
        }
        v8.a aVar = new v8.a(build.toString(), f.GENERATE_FILE_SHARING_DOWNLOAD_URL_REQ);
        aVar.a("Authorization", "Bearer " + str);
        aVar.o(this.f26140d.f28011b.d(this.f26137a));
        aVar.p(30000);
        aVar.n(new a());
        s8.c.d(aVar);
    }
}
