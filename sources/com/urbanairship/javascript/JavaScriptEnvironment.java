package com.urbanairship.javascript;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class JavaScriptEnvironment {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f37392a;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f37393a;

        @NonNull
        public Builder addGetter(@NonNull String str, @Nullable String str2) {
            return addGetter(str, (JsonSerializable) JsonValue.wrapOpt(str2));
        }

        @NonNull
        public JavaScriptEnvironment build() {
            return new JavaScriptEnvironment(this);
        }

        private Builder() {
            this.f37393a = new ArrayList();
        }

        @NonNull
        public Builder addGetter(@NonNull String str, long j10) {
            return addGetter(str, (JsonSerializable) JsonValue.wrapOpt(Long.valueOf(j10)));
        }

        @NonNull
        public Builder addGetter(@NonNull String str, @Nullable JsonSerializable jsonSerializable) {
            this.f37393a.add(String.format(Locale.ROOT, "_UAirship.%s = function(){return %s;};", new Object[]{str, (jsonSerializable == null ? JsonValue.NULL : jsonSerializable.toJsonValue()).toString()}));
            return this;
        }
    }

    private static String a(@NonNull Context context) throws IOException {
        InputStream openRawResource = context.getResources().openRawResource(R.raw.ua_native_bridge);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            return byteArrayOutputStream.toString();
        } finally {
            try {
                openRawResource.close();
                byteArrayOutputStream.close();
            } catch (Exception e10) {
                UALog.d(e10, "Failed to close streams", new Object[0]);
            }
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public String getJavaScript(@NonNull Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("var _UAirship = {};");
        for (String append : this.f37392a) {
            sb2.append(append);
        }
        try {
            sb2.append(a(context));
            return sb2.toString();
        } catch (IOException unused) {
            UALog.e("Failed to read native bridge.", new Object[0]);
            return "";
        }
    }

    private JavaScriptEnvironment(@NonNull Builder builder) {
        this.f37392a = new ArrayList(builder.f37393a);
    }
}
