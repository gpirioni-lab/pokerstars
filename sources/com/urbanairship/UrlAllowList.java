package com.urbanairship;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.UAStringUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UrlAllowList {
    public static final int SCOPE_ALL = 3;
    public static final int SCOPE_JAVASCRIPT_INTERFACE = 1;
    public static final int SCOPE_OPEN_URL = 2;

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f36328c = Pattern.compile("((\\*)|(\\*\\.[^/\\*]+)|([^/\\*]+))", 2);

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f36329d = Pattern.compile("([^\\s]*)", 2);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private OnUrlAllowListCallback f36330a;

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f36331b = new ArrayList();

    public interface OnUrlAllowListCallback {
        boolean allowUrl(@NonNull String str, int i10);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Scope {
    }

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final int f36332a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final c f36333b;

        private b(c cVar, int i10) {
            this.f36332a = i10;
            this.f36333b = cVar;
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Pattern f36334a;

        /* renamed from: b  reason: collision with root package name */
        private final Pattern f36335b;

        /* renamed from: c  reason: collision with root package name */
        private final Pattern f36336c;

        c(@Nullable Pattern pattern, @Nullable Pattern pattern2, @Nullable Pattern pattern3) {
            this.f36334a = pattern;
            this.f36335b = pattern2;
            this.f36336c = pattern3;
        }

        /* access modifiers changed from: package-private */
        public boolean a(@NonNull Uri uri) {
            String str;
            if (this.f36334a != null && (uri.getScheme() == null || !this.f36334a.matcher(uri.getScheme()).matches())) {
                return false;
            }
            if (this.f36335b != null && (uri.getHost() == null || !this.f36335b.matcher(uri.getHost()).matches())) {
                return false;
            }
            if (uri.isOpaque()) {
                str = uri.getSchemeSpecificPart();
            } else {
                str = uri.getPath();
            }
            Pattern pattern = this.f36336c;
            if (pattern == null || (str != null && pattern.matcher(str).matches())) {
                return true;
            }
            return false;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            Pattern pattern = this.f36334a;
            if (pattern == null ? cVar.f36334a != null : !pattern.equals(cVar.f36334a)) {
                return false;
            }
            Pattern pattern2 = this.f36335b;
            if (pattern2 == null ? cVar.f36335b != null : !pattern2.equals(cVar.f36335b)) {
                return false;
            }
            Pattern pattern3 = this.f36336c;
            Pattern pattern4 = cVar.f36336c;
            if (pattern3 != null) {
                return pattern3.equals(pattern4);
            }
            if (pattern4 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            int i11;
            Pattern pattern = this.f36334a;
            int i12 = 0;
            if (pattern != null) {
                i10 = pattern.hashCode();
            } else {
                i10 = 0;
            }
            int i13 = i10 * 31;
            Pattern pattern2 = this.f36335b;
            if (pattern2 != null) {
                i11 = pattern2.hashCode();
            } else {
                i11 = 0;
            }
            int i14 = (i13 + i11) * 31;
            Pattern pattern3 = this.f36336c;
            if (pattern3 != null) {
                i12 = pattern3.hashCode();
            }
            return i14 + i12;
        }
    }

    private void a(@NonNull c cVar, int i10) {
        synchronized (this.f36331b) {
            this.f36331b.add(new b(cVar, i10));
        }
    }

    private String b(@NonNull String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (char valueOf : str.toCharArray()) {
            String valueOf2 = String.valueOf(valueOf);
            if (!z10 && valueOf2.equals(StyleConstants.SpecialSymbols.WILD_CARD)) {
                sb2.append(".");
            } else if ("\\.[]{}()^$?+|*".contains(valueOf2)) {
                sb2.append("\\");
            }
            sb2.append(valueOf2);
        }
        return sb2.toString();
    }

    @NonNull
    public static UrlAllowList createDefaultUrlAllowList(@NonNull AirshipConfigOptions airshipConfigOptions) {
        UrlAllowList urlAllowList = new UrlAllowList();
        urlAllowList.addEntry("https://*.urbanairship.com");
        urlAllowList.addEntry("https://*.asnapieu.com");
        urlAllowList.addEntry("sms:", 2);
        urlAllowList.addEntry("mailto:", 2);
        urlAllowList.addEntry("tel:", 2);
        if (!airshipConfigOptions.f36184b && !airshipConfigOptions.f36183a) {
            UALog.e("The Airship config options is missing URL allow list rules for SCOPE_OPEN that controls what external URLs are able to be opened externally or loaded in a web view by Airship. By default, all URLs will be allowed. To suppress this error, specify the config urlAllowListScopeOpenUrl = [*] to keep the defaults, or by providing a list of rules that your app expects. See https://docs.airship.com/platform/mobile/setup/sdk/android/#url-allow-list for more information.", new Object[0]);
            urlAllowList.addEntry(StyleConstants.SpecialSymbols.WILD_CARD, 2);
        }
        for (String addEntry : airshipConfigOptions.urlAllowList) {
            urlAllowList.addEntry(addEntry, 3);
        }
        for (String addEntry2 : airshipConfigOptions.urlAllowListScopeJavaScriptInterface) {
            urlAllowList.addEntry(addEntry2, 1);
        }
        for (String addEntry3 : airshipConfigOptions.urlAllowListScopeOpenUrl) {
            urlAllowList.addEntry(addEntry3, 2);
        }
        return urlAllowList;
    }

    public boolean addEntry(@NonNull String str) {
        return addEntry(str, 3);
    }

    public boolean isAllowed(@Nullable String str) {
        return isAllowed(str, 3);
    }

    public void setUrlAllowListCallback(@Nullable OnUrlAllowListCallback onUrlAllowListCallback) {
        this.f36330a = onUrlAllowListCallback;
    }

    public boolean addEntry(@NonNull String str, int i10) {
        Pattern pattern;
        Pattern pattern2 = null;
        if (str.equals(StyleConstants.SpecialSymbols.WILD_CARD)) {
            a(new c((Pattern) null, (Pattern) null, (Pattern) null), i10);
            return true;
        }
        Uri parse = Uri.parse(str);
        if (parse == null) {
            UALog.e("Invalid URL allow list pattern %s", str);
            return false;
        }
        String scheme = parse.getScheme();
        if (!UAStringUtil.isEmpty(scheme)) {
            Pattern pattern3 = f36329d;
            if (pattern3.matcher(scheme).matches()) {
                String nullIfEmpty = UAStringUtil.nullIfEmpty(parse.getEncodedAuthority());
                if (nullIfEmpty == null || f36328c.matcher(nullIfEmpty).matches()) {
                    String schemeSpecificPart = parse.isOpaque() ? parse.getSchemeSpecificPart() : parse.getPath();
                    if (schemeSpecificPart == null || pattern3.matcher(schemeSpecificPart).matches()) {
                        Pattern compile = (UAStringUtil.isEmpty(scheme) || scheme.equals(StyleConstants.SpecialSymbols.WILD_CARD)) ? null : Pattern.compile(b(scheme, false));
                        if (UAStringUtil.isEmpty(nullIfEmpty) || nullIfEmpty.equals(StyleConstants.SpecialSymbols.WILD_CARD)) {
                            pattern = null;
                        } else if (nullIfEmpty.startsWith("*.")) {
                            pattern = Pattern.compile("(.*\\.)?" + b(nullIfEmpty.substring(2), true));
                        } else {
                            pattern = Pattern.compile(b(nullIfEmpty, true));
                        }
                        if (!UAStringUtil.isEmpty(schemeSpecificPart) && !schemeSpecificPart.equals("/*")) {
                            pattern2 = Pattern.compile(b(schemeSpecificPart, false));
                        }
                        a(new c(compile, pattern, pattern2), i10);
                        return true;
                    }
                    UALog.e("Invalid path %s in URL allow list pattern %s", schemeSpecificPart, str);
                    return false;
                }
                UALog.e("Invalid host %s in URL allow list pattern %s", nullIfEmpty, str);
                return false;
            }
        }
        UALog.e("Invalid scheme %s in URL allow list pattern %s", scheme, str);
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0036, code lost:
        r1 = r7.f36330a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isAllowed(@androidx.annotation.Nullable java.lang.String r8, int r9) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L_0x0004
            return r0
        L_0x0004:
            android.net.Uri r1 = android.net.Uri.parse(r8)
            java.util.List<com.urbanairship.UrlAllowList$b> r2 = r7.f36331b
            monitor-enter(r2)
            java.util.List<com.urbanairship.UrlAllowList$b> r3 = r7.f36331b     // Catch:{ all -> 0x003f }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x003f }
            r4 = 0
        L_0x0012:
            boolean r5 = r3.hasNext()     // Catch:{ all -> 0x003f }
            if (r5 == 0) goto L_0x002e
            java.lang.Object r5 = r3.next()     // Catch:{ all -> 0x003f }
            com.urbanairship.UrlAllowList$b r5 = (com.urbanairship.UrlAllowList.b) r5     // Catch:{ all -> 0x003f }
            com.urbanairship.UrlAllowList$c r6 = r5.f36333b     // Catch:{ all -> 0x003f }
            boolean r6 = r6.a(r1)     // Catch:{ all -> 0x003f }
            if (r6 == 0) goto L_0x0012
            int r5 = r5.f36332a     // Catch:{ all -> 0x003f }
            r4 = r4 | r5
            goto L_0x0012
        L_0x002e:
            monitor-exit(r2)     // Catch:{ all -> 0x003f }
            r1 = r4 & r9
            if (r1 != r9) goto L_0x0034
            r0 = 1
        L_0x0034:
            if (r0 == 0) goto L_0x003e
            com.urbanairship.UrlAllowList$OnUrlAllowListCallback r1 = r7.f36330a
            if (r1 == 0) goto L_0x003e
            boolean r0 = r1.allowUrl(r8, r9)
        L_0x003e:
            return r0
        L_0x003f:
            r8 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x003f }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.UrlAllowList.isAllowed(java.lang.String, int):boolean");
    }
}
