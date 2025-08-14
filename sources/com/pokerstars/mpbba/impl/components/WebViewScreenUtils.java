package com.pokerstars.mpbba.impl.components;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class WebViewScreenUtils {

    public static class UriDetails {
        @Nullable
        public String host;
        @Nullable
        public String[] keys;
        @Nullable
        public String path;
        @Nullable
        public String query;
        @Nullable
        public String scheme;
        @Nullable
        public Uri uri;
        @Nullable
        public String[] values;

        @Nullable
        public static UriDetails build(@Nullable Uri uri2) {
            UriDetails uriDetails = new UriDetails();
            uriDetails.uri = uri2;
            uriDetails.parse(uri2);
            if (!uriDetails.parse(uri2)) {
                return null;
            }
            return uriDetails;
        }

        private Set<String> getQueryParameterNames(Uri uri2) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            String encodedQuery = uri2.getEncodedQuery();
            if (encodedQuery == null) {
                return linkedHashSet;
            }
            int i10 = 0;
            do {
                int indexOf = encodedQuery.indexOf(38, i10);
                if (indexOf == -1) {
                    indexOf = encodedQuery.length();
                }
                int indexOf2 = encodedQuery.indexOf(61, i10);
                if (indexOf2 > indexOf || indexOf2 == -1) {
                    indexOf2 = indexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i10, indexOf2)));
                i10 = indexOf + 1;
            } while (i10 < encodedQuery.length());
            return linkedHashSet;
        }

        private boolean parse(Uri uri2) {
            String str;
            try {
                String path2 = uri2.getPath();
                this.path = path2;
                if (path2 != null && path2.startsWith("/")) {
                    this.path = this.path.substring(1);
                }
                Set<String> queryParameterNames = getQueryParameterNames(uri2);
                String[] strArr = new String[queryParameterNames.size()];
                this.keys = strArr;
                this.values = new String[strArr.length];
                Iterator<String> it = queryParameterNames.iterator();
                int i10 = 0;
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    this.keys[i10] = next;
                    List<String> queryParameters = uri2.getQueryParameters(next);
                    String[] strArr2 = this.values;
                    if (queryParameters.size() > 0) {
                        str = queryParameters.get(0);
                    }
                    strArr2[i10] = str;
                    i10++;
                }
                String scheme2 = uri2.getScheme();
                this.scheme = scheme2;
                if (scheme2 != null) {
                    str = scheme2;
                }
                this.scheme = str;
                this.host = uri2.getHost();
                this.query = uri2.getQuery();
                return true;
            } catch (Throwable th2) {
                this.path = null;
                this.host = null;
                this.scheme = null;
                this.values = null;
                this.keys = null;
                LogUtils.logExceptionWithMessage(false, "UriDetails.build() failed for " + uri2, th2);
                return false;
            }
        }

        @NonNull
        public String toString() {
            return "scheme: " + this.scheme + " host: " + this.host + " path: " + this.path + " keys: " + Arrays.toString(this.keys) + " values: " + Arrays.toString(this.values);
        }
    }

    @NonNull
    public static String[] splitPath(String str) {
        return splitPath(str, "/");
    }

    public static String[] splitPath(String str, @NonNull String str2) {
        return str != null ? str.split(str2, -1) : new String[0];
    }
}
