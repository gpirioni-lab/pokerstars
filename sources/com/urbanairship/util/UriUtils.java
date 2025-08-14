package com.urbanairship.util;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UriUtils {
    @NonNull
    public static Map<String, List<String>> getQueryParameters(@NonNull Uri uri) {
        String str;
        HashMap hashMap = new HashMap();
        String encodedQuery = uri.getEncodedQuery();
        if (UAStringUtil.isEmpty(encodedQuery)) {
            return hashMap;
        }
        for (String split : encodedQuery.split("&")) {
            String[] split2 = split.split("=");
            String str2 = null;
            if (split2.length >= 1) {
                str = Uri.decode(split2[0]);
            } else {
                str = null;
            }
            if (split2.length >= 2) {
                str2 = Uri.decode(split2[1]);
            }
            if (!UAStringUtil.isEmpty(str)) {
                List list = (List) hashMap.get(str);
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(str, list);
                }
                list.add(str2);
            }
        }
        return hashMap;
    }

    @Nullable
    public static Uri parse(@Nullable Object obj) {
        if ((obj instanceof String) || (obj instanceof Uri) || (obj instanceof URL)) {
            return Uri.parse(String.valueOf(obj));
        }
        return null;
    }
}
