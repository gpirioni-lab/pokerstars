package s9;

import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.liveperson.infra.s;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m7.b;
import u7.c;

public class r0 {

    /* renamed from: f  reason: collision with root package name */
    private static final int f27930f;

    /* renamed from: g  reason: collision with root package name */
    private static final int f27931g;

    /* renamed from: h  reason: collision with root package name */
    private static final int f27932h;

    /* renamed from: i  reason: collision with root package name */
    private static final TimeUnit f27933i = TimeUnit.SECONDS;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public x f27934a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public l0 f27935b;

    /* renamed from: c  reason: collision with root package name */
    private a f27936c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f27937d;

    /* renamed from: e  reason: collision with root package name */
    private final BlockingQueue<Runnable> f27938e = new LinkedBlockingQueue();

    public class a extends AsyncTask<String, Void, Void> {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(String... strArr) {
            c cVar = c.f17176a;
            cVar.a("TextCrawler", "doInBackground " + this + " params = " + Arrays.toString(strArr));
            r0.this.l(strArr);
            return null;
        }

        public boolean b() {
            if (!r0.this.f27935b.h()) {
                r0 r0Var = r0.this;
                if (r0Var.f(r0Var.f27935b.c()).equals("")) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public void onPostExecute(Void voidR) {
            c cVar = c.f17176a;
            cVar.a("TextCrawler", "onPostExecute " + this + " result " + voidR + " mSourceContent " + r0.this.f27935b);
            if (r0.this.f27934a != null) {
                r0.this.f27934a.c(r0.this.f27935b, b());
            }
            super.onPostExecute(voidR);
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            c cVar = c.f17176a;
            cVar.a("TextCrawler", "onPreExecute " + this);
            if (r0.this.f27934a != null) {
                r0.this.f27934a.a();
            }
            super.onPreExecute();
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f27930f = availableProcessors;
        f27931g = Math.max(2, Math.min(availableProcessors - 1, 4));
        f27932h = (availableProcessors * 2) + 1;
    }

    private String e(String str) {
        if (str.startsWith("http://")) {
            str = str.substring(7);
        } else if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        int length = str.length();
        int i10 = 0;
        String str2 = "";
        while (i10 < length && str.charAt(i10) != '/') {
            str2 = str2 + str.charAt(i10);
            i10++;
        }
        return str2;
    }

    /* access modifiers changed from: private */
    public String f(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll("\\s+", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).replace("\n", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).replace("\r", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).trim();
    }

    @NonNull
    private String g(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = "";
            for (String trim : str.split(";")) {
                String trim2 = trim.trim();
                if (trim2.toLowerCase().startsWith("charset=")) {
                    str2 = trim2.substring(8);
                }
            }
        } else {
            str2 = "";
        }
        if ("".equals(str2)) {
            return WebComponentsConstants.UTF_8;
        }
        return str2;
    }

    private HashMap<String, String> h(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(ImagesContract.URL, "");
        hashMap.put("title", "");
        hashMap.put(OTUXParamsKeys.OT_UX_DESCRIPTION, "");
        hashMap.put("image", "");
        hashMap.put("site_name", "");
        for (String next : n(str)) {
            String lowerCase = next.toLowerCase();
            if (b.b(s.link_preview_to_use_more_than_og_tags)) {
                if (lowerCase.contains("name=\"url\"") || lowerCase.contains("name='url'")) {
                    q(hashMap, ImagesContract.URL, p(next));
                } else if (lowerCase.contains("name=\"title\"") || lowerCase.contains("name='title'")) {
                    q(hashMap, "title", p(next));
                } else if (lowerCase.contains("name=\"description\"") || lowerCase.contains("name='description'")) {
                    q(hashMap, OTUXParamsKeys.OT_UX_DESCRIPTION, p(next));
                } else if (lowerCase.contains("name=\"image\"") || lowerCase.contains("name='image'") || lowerCase.contains("itemprop=\"image\"")) {
                    q(hashMap, "image", p(next));
                } else if (lowerCase.contains("name=\"site_name\"") || lowerCase.contains("name='site_name'")) {
                    q(hashMap, "site_name", p(next));
                }
            }
            if (lowerCase.contains("property=\"og:url\"") || lowerCase.contains("property='og:url'")) {
                q(hashMap, ImagesContract.URL, p(next));
            } else if (lowerCase.contains("property=\"og:title\"") || lowerCase.contains("property='og:title'")) {
                q(hashMap, "title", p(next));
            } else if (lowerCase.contains("property=\"og:description\"") || lowerCase.contains("property='og:description'")) {
                q(hashMap, OTUXParamsKeys.OT_UX_DESCRIPTION, p(next));
            } else if (lowerCase.contains("property=\"og:image\"") || lowerCase.contains("property='og:image'")) {
                q(hashMap, "image", p(next));
            } else if (lowerCase.contains("property=\"og:site_name\"") || lowerCase.contains("property='og:site_name'")) {
                q(hashMap, "site_name", p(next));
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Integer i(String str, Integer num) {
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        return Integer.valueOf(i10);
    }

    private BufferedReader k() throws IOException {
        String b10 = this.f27935b.b();
        HashMap hashMap = new HashMap();
        while (true) {
            int i10 = 1;
            if (Build.VERSION.SDK_INT >= 24) {
                i10 = ((Integer) hashMap.compute(b10, new q0())).intValue();
            } else if (hashMap.containsKey(b10)) {
                hashMap.remove(b10);
                Integer valueOf = Integer.valueOf(((Integer) hashMap.get(b10)).intValue() + 1);
                hashMap.put(b10, valueOf);
                i10 = valueOf.intValue();
            } else {
                hashMap.put(b10, 1);
            }
            if (i10 <= 3) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(b10).openConnection()));
                this.f27937d = httpURLConnection;
                httpURLConnection.setConnectTimeout(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                this.f27937d.setReadTimeout(5000);
                this.f27937d.addRequestProperty("Connection", "keep-alive");
                this.f27937d.addRequestProperty("User-Agent", System.getProperty("http.agent"));
                this.f27937d.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().getLanguage());
                this.f27937d.setInstanceFollowRedirects(false);
                switch (this.f27937d.getResponseCode()) {
                    case 301:
                    case 302:
                    case 303:
                        String decode = URLDecoder.decode(this.f27937d.getHeaderField("Location"), WebComponentsConstants.UTF_8);
                        b10 = new URL(new URL(b10), decode).toExternalForm();
                        c cVar = c.f17176a;
                        cVar.a("TextCrawler", "moving to " + decode);
                    default:
                        c cVar2 = c.f17176a;
                        cVar2.a("TextCrawler", "response code: " + this.f27937d.getResponseCode());
                        return new BufferedReader(new InputStreamReader(this.f27937d.getInputStream(), g(this.f27937d.getContentType())));
                }
            } else {
                throw new IOException("Stuck in redirect loop");
            }
        }
    }

    private String m(String str, String str2, int i10) {
        String str3;
        Matcher matcher = Pattern.compile(str2).matcher(str);
        if (matcher.find()) {
            str3 = matcher.group(i10);
        } else {
            str3 = "";
        }
        return f(str3);
    }

    private List<String> n(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("<meta(.*?)>").matcher(str);
        while (matcher.find()) {
            arrayList.add(f(matcher.group(1)));
        }
        return arrayList;
    }

    public static String o(String str) {
        boolean z10;
        String str2 = null;
        if (str == null) {
            c.f17176a.p("TextCrawler", "matches: given text is null");
            return null;
        }
        Matcher matcher = t9.a.f28333h.matcher(t9.a.f28335j.matcher(str.replaceAll("​", "").replaceAll("‌", "").replaceAll("‌", "").replaceAll("﻿", "")).replaceAll(""));
        while (matcher.find()) {
            String group = matcher.group();
            if (group.toLowerCase().startsWith("http://") || group.toLowerCase().startsWith("https://")) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (!group.toLowerCase().startsWith("www.")) {
                    group = "www." + group;
                }
                group = "https://" + group;
            }
            try {
                URL url = new URL(group);
                c.f17176a.i("TextCrawler", "Returned URL: " + url);
                str2 = url.toString();
            } catch (Exception e10) {
                c.f17176a.e("TextCrawler", r7.a.ERR_00000015, "ERROR", e10);
            }
        }
        return str2;
    }

    private String p(String str) {
        return m(str, "content=\"(.*?)\"", 1);
    }

    private void q(HashMap<String, String> hashMap, String str, String str2) {
        if (str2 != null && str2.length() > 0) {
            hashMap.put(str, str2);
        }
    }

    public void j(x xVar, String str) {
        c cVar = c.f17176a;
        cVar.a("TextCrawler", "makePreview. callback = " + xVar + " url = " + str);
        if (this.f27934a != null) {
            cVar.p("TextCrawler", "makePreview(...) canceled. Make sure You recreated a new TextCrawler object before invoke this method");
            return;
        }
        this.f27934a = xVar;
        this.f27935b = new l0();
        a aVar = this.f27936c;
        if (aVar != null) {
            aVar.cancel(true);
            this.f27936c = null;
        }
        this.f27936c = new a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f27931g, f27932h, 2, f27933i, this.f27938e);
        this.f27936c.executeOnExecutor(threadPoolExecutor, new String[]{str});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x015a, code lost:
        if (r12 != null) goto L_0x0195;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0193, code lost:
        if (r12 == null) goto L_0x01a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0195, code lost:
        r12.disconnect();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(java.lang.String[] r12) {
        /*
            r11 = this;
            java.lang.String r0 = "image"
            java.lang.String r1 = "<head>"
            java.lang.String r2 = "TextCrawler"
            r3 = 0
            r12 = r12[r3]
            java.lang.String r12 = o(r12)
            s9.l0 r4 = r11.f27935b
            if (r4 != 0) goto L_0x0018
            s9.l0 r4 = new s9.l0
            r4.<init>()
            r11.f27935b = r4
        L_0x0018:
            java.lang.String r4 = ""
            if (r12 == 0) goto L_0x01a1
            boolean r5 = r12.isEmpty()
            if (r5 == 0) goto L_0x0024
            goto L_0x01a1
        L_0x0024:
            s9.l0 r5 = r11.f27935b
            java.lang.String r12 = r11.f(r12)
            r5.k(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r5 = 0
            r11.f27937d = r5     // Catch:{ Exception -> 0x0167 }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0167 }
            java.io.BufferedReader r7 = r11.k()     // Catch:{ Exception -> 0x0167 }
        L_0x003d:
            java.lang.String r8 = r7.readLine()     // Catch:{ Exception -> 0x0167 }
            if (r8 == 0) goto L_0x0047
            r12.append(r8)     // Catch:{ Exception -> 0x0167 }
            goto L_0x003d
        L_0x0047:
            r7.close()     // Catch:{ Exception -> 0x0167 }
            u7.c r7 = u7.c.f17176a     // Catch:{ Exception -> 0x0167 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0167 }
            r8.<init>()     // Catch:{ Exception -> 0x0167 }
            java.lang.String r9 = "HttpURLConnection reading finished: "
            r8.append(r9)     // Catch:{ Exception -> 0x0167 }
            s9.l0 r9 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r9 = r9.b()     // Catch:{ Exception -> 0x0167 }
            r8.append(r9)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r9 = ". Execution time: "
            r8.append(r9)     // Catch:{ Exception -> 0x0167 }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0167 }
            long r9 = r9 - r5
            r8.append(r9)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = " ms"
            r8.append(r5)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = r8.toString()     // Catch:{ Exception -> 0x0167 }
            r7.a(r2, r5)     // Catch:{ Exception -> 0x0167 }
            boolean r5 = android.text.TextUtils.isEmpty(r12)     // Catch:{ Exception -> 0x0167 }
            if (r5 != 0) goto L_0x015d
            int r5 = r12.indexOf(r1)     // Catch:{ Exception -> 0x0167 }
            r6 = -1
            if (r5 != r6) goto L_0x0093
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = r11.f(r12)     // Catch:{ Exception -> 0x0167 }
            r1.l(r12)     // Catch:{ Exception -> 0x0167 }
            goto L_0x00ac
        L_0x0093:
            s9.l0 r5 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            int r1 = r12.indexOf(r1)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r6 = "</head>"
            int r6 = r12.lastIndexOf(r6)     // Catch:{ Exception -> 0x0167 }
            int r6 = r6 + 7
            java.lang.String r12 = r12.substring(r1, r6)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = r11.f(r12)     // Catch:{ Exception -> 0x0167 }
            r5.l(r12)     // Catch:{ Exception -> 0x0167 }
        L_0x00ac:
            s9.l0 r12 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = r12.c()     // Catch:{ Exception -> 0x0167 }
            java.util.HashMap r12 = r11.h(r12)     // Catch:{ Exception -> 0x0167 }
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            r1.n(r12)     // Catch:{ Exception -> 0x0167 }
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = "title"
            java.lang.Object r5 = r12.get(r5)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0167 }
            r1.q(r5)     // Catch:{ Exception -> 0x0167 }
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = "description"
            java.lang.Object r5 = r12.get(r5)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0167 }
            r1.j(r5)     // Catch:{ Exception -> 0x0167 }
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = "site_name"
            java.lang.Object r5 = r12.get(r5)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0167 }
            r1.o(r5)     // Catch:{ Exception -> 0x0167 }
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r1 = r1.f()     // Catch:{ Exception -> 0x0167 }
            boolean r1 = r1.equals(r4)     // Catch:{ Exception -> 0x0167 }
            if (r1 == 0) goto L_0x0106
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r1 = r1.c()     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = "<title(.*?)>(.*?)</title>"
            r6 = 2
            java.lang.String r1 = r11.m(r1, r5, r6)     // Catch:{ Exception -> 0x0167 }
            boolean r5 = r1.equals(r4)     // Catch:{ Exception -> 0x0167 }
            if (r5 != 0) goto L_0x0106
            s9.l0 r5 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            r5.q(r1)     // Catch:{ Exception -> 0x0167 }
        L_0x0106:
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r5 = r1.a()     // Catch:{ Exception -> 0x0167 }
            java.lang.String r6 = "<script(.*?)>(.*?)</script>"
            java.lang.String r5 = r5.replaceAll(r6, r4)     // Catch:{ Exception -> 0x0167 }
            r1.j(r5)     // Catch:{ Exception -> 0x0167 }
            java.lang.Object r1 = r12.get(r0)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x0167 }
            if (r1 == 0) goto L_0x014d
            boolean r1 = r1.equals(r4)     // Catch:{ Exception -> 0x0167 }
            if (r1 != 0) goto L_0x014d
            java.lang.Object r12 = r12.get(r0)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0167 }
            if (r12 == 0) goto L_0x0148
            java.lang.String r0 = "http"
            boolean r0 = r12.contains(r0)     // Catch:{ Exception -> 0x0167 }
            if (r0 != 0) goto L_0x0148
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0167 }
            r0.<init>()     // Catch:{ Exception -> 0x0167 }
            s9.l0 r1 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            java.lang.String r1 = r1.b()     // Catch:{ Exception -> 0x0167 }
            r0.append(r1)     // Catch:{ Exception -> 0x0167 }
            r0.append(r12)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = r0.toString()     // Catch:{ Exception -> 0x0167 }
        L_0x0148:
            s9.l0 r0 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            r0.m(r12)     // Catch:{ Exception -> 0x0167 }
        L_0x014d:
            s9.l0 r12 = r11.f27935b     // Catch:{ Exception -> 0x0167 }
            r0 = 1
            r12.p(r0)     // Catch:{ Exception -> 0x0167 }
            java.lang.String r12 = "mSourceContent. inited."
            r7.a(r2, r12)     // Catch:{ Exception -> 0x0167 }
            java.net.HttpURLConnection r12 = r11.f27937d
            if (r12 == 0) goto L_0x01a6
            goto L_0x0195
        L_0x015d:
            java.io.IOException r12 = new java.io.IOException     // Catch:{ Exception -> 0x0167 }
            java.lang.String r0 = "the url is empty"
            r12.<init>(r0)     // Catch:{ Exception -> 0x0167 }
            throw r12     // Catch:{ Exception -> 0x0167 }
        L_0x0165:
            r12 = move-exception
            goto L_0x0199
        L_0x0167:
            r12 = move-exception
            s9.l0 r0 = r11.f27935b     // Catch:{ all -> 0x0165 }
            r0.p(r3)     // Catch:{ all -> 0x0165 }
            s9.l0 r0 = r11.f27935b     // Catch:{ all -> 0x0165 }
            r0.r(r4)     // Catch:{ all -> 0x0165 }
            s9.l0 r0 = r11.f27935b     // Catch:{ all -> 0x0165 }
            r0.l(r4)     // Catch:{ all -> 0x0165 }
            u7.c r0 = u7.c.f17176a     // Catch:{ all -> 0x0165 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0165 }
            r1.<init>()     // Catch:{ all -> 0x0165 }
            java.lang.String r4 = "url error: "
            r1.append(r4)     // Catch:{ all -> 0x0165 }
            java.lang.String r4 = r12.getMessage()     // Catch:{ all -> 0x0165 }
            r1.append(r4)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0165 }
            r0.q(r2, r1, r12)     // Catch:{ all -> 0x0165 }
            java.net.HttpURLConnection r12 = r11.f27937d
            if (r12 == 0) goto L_0x01a6
        L_0x0195:
            r12.disconnect()
            goto L_0x01a6
        L_0x0199:
            java.net.HttpURLConnection r0 = r11.f27937d
            if (r0 == 0) goto L_0x01a0
            r0.disconnect()
        L_0x01a0:
            throw r12
        L_0x01a1:
            s9.l0 r12 = r11.f27935b
            r12.k(r4)
        L_0x01a6:
            s9.l0 r12 = r11.f27935b
            java.lang.String r12 = r12.b()
            boolean r12 = android.text.TextUtils.isEmpty(r12)
            if (r12 != 0) goto L_0x01e4
            s9.l0 r12 = r11.f27935b
            java.lang.String r12 = r12.b()
            java.lang.String r0 = "&"
            java.lang.String[] r12 = r12.split(r0)
            s9.l0 r0 = r11.f27935b
            r12 = r12[r3]
            r0.r(r12)
            s9.l0 r12 = r11.f27935b
            java.lang.String r0 = r12.b()
            java.lang.String r0 = r11.e(r0)
            r12.i(r0)
            s9.l0 r12 = r11.f27935b
            java.lang.String r0 = r12.a()
            r12.j(r0)
            s9.l0 r12 = r11.f27935b
            java.lang.String r0 = r12.e()
            r12.o(r0)
        L_0x01e4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.r0.l(java.lang.String[]):void");
    }
}
