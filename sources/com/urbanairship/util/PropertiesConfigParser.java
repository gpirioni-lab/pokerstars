package com.urbanairship.util;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class PropertiesConfigParser implements ConfigParser {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f38042a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f38043b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f38044c;

    private PropertiesConfigParser(@NonNull Context context, @NonNull List<String> list, @NonNull Map<String, String> map) {
        this.f38044c = context;
        this.f38042a = list;
        this.f38043b = map;
    }

    @NonNull
    public static PropertiesConfigParser fromAssets(@NonNull Context context, @NonNull String str) throws IOException {
        AssetManager assets = context.getResources().getAssets();
        String[] list = assets.list("");
        if (list == null || !Arrays.asList(list).contains(str)) {
            throw new FileNotFoundException("Unable to find properties file: " + str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        try {
            inputStream = assets.open(str);
            properties.load(inputStream);
            return fromProperties(context, properties);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    UALog.d(e10, "Failed to close input stream.", new Object[0]);
                }
            }
        }
    }

    @NonNull
    public static PropertiesConfigParser fromProperties(@NonNull Context context, @NonNull Properties properties) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (String next : properties.stringPropertyNames()) {
            String property = properties.getProperty(next);
            if (property != null) {
                property = property.trim();
            }
            if (!UAStringUtil.isEmpty(property)) {
                arrayList.add(next);
                hashMap.put(next, property);
            }
        }
        return new PropertiesConfigParser(context, arrayList, hashMap);
    }

    public boolean getBoolean(@NonNull String str, boolean z10) {
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return z10;
        }
        return Boolean.parseBoolean(string);
    }

    public int getColor(@NonNull String str, int i10) {
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return i10;
        }
        return Color.parseColor(string);
    }

    public int getCount() {
        return this.f38042a.size();
    }

    public int getDrawableResourceId(@NonNull String str) {
        return this.f38044c.getResources().getIdentifier(getString(str), "drawable", this.f38044c.getPackageName());
    }

    public int getInt(@NonNull String str, int i10) {
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return i10;
        }
        return Integer.parseInt(string);
    }

    public long getLong(@NonNull String str, long j10) {
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return j10;
        }
        return Long.parseLong(string);
    }

    @Nullable
    public String getName(int i10) {
        return this.f38042a.get(i10);
    }

    public int getRawResourceId(@NonNull String str) {
        return this.f38044c.getResources().getIdentifier(getString(str), "raw", this.f38044c.getPackageName());
    }

    @Nullable
    public String getString(@NonNull String str) {
        return this.f38043b.get(str);
    }

    @Nullable
    public String[] getStringArray(@NonNull String str) {
        String str2 = this.f38043b.get(str);
        if (str2 == null) {
            return new String[0];
        }
        return str2.split("[, ]+");
    }

    @NonNull
    public String getString(@NonNull String str, @NonNull String str2) {
        String string = getString(str);
        return string == null ? str2 : string;
    }
}
