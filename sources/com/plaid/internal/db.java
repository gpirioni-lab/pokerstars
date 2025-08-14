package com.plaid.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class db {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f22010a = new a();

    public static final class a {
        @NotNull
        public final String a(@NotNull String str) {
            String str2;
            String str3;
            JsonElement parseString = JsonParser.parseString(str);
            if (parseString.isJsonArray()) {
                Iterator<JsonElement> it = parseString.getAsJsonArray().iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    if (next.isJsonObject()) {
                        JsonObject asJsonObject = next.getAsJsonObject();
                        if (asJsonObject.has("meta")) {
                            JsonElement remove = asJsonObject.remove("meta");
                            if (remove.isJsonObject()) {
                                str3 = z.r0(remove.getAsJsonObject().keySet(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                            } else {
                                str3 = remove.toString();
                            }
                            asJsonObject.addProperty("meta", str3);
                        }
                        if (asJsonObject.has("balance")) {
                            JsonElement remove2 = asJsonObject.remove("balance");
                            if (remove2.isJsonObject()) {
                                str2 = z.r0(remove2.getAsJsonObject().keySet(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                            } else {
                                str2 = remove2.toString();
                            }
                            asJsonObject.addProperty("balance", str2);
                        }
                    }
                }
            } else if (parseString.isJsonObject()) {
                JsonObject asJsonObject2 = parseString.getAsJsonObject();
                a(asJsonObject2, "meta");
                a(asJsonObject2, "balance");
            }
            return parseString.toString();
        }

        public final void a(JsonObject jsonObject, String str) {
            String str2;
            if (jsonObject.has(str)) {
                JsonElement remove = jsonObject.remove(str);
                if (remove.isJsonObject()) {
                    str2 = z.r0(remove.getAsJsonObject().keySet(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                } else {
                    str2 = remove.toString();
                }
                jsonObject.addProperty(str, str2);
            }
        }
    }
}
