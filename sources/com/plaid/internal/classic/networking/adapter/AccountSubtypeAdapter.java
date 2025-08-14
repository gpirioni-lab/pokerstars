package com.plaid.internal.classic.networking.adapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.plaid.link.result.LinkAccountSubtype;
import com.plaid.link.result.LinkAccountType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J&\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/plaid/internal/classic/networking/adapter/AccountSubtypeAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/plaid/link/result/LinkAccountSubtype;", "Lcom/google/gson/JsonDeserializer;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "serialize", "src", "typeOfSrc", "Lcom/google/gson/JsonSerializationContext;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AccountSubtypeAdapter implements JsonSerializer<LinkAccountSubtype>, JsonDeserializer<LinkAccountSubtype> {
    @NotNull
    public LinkAccountSubtype deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement == null) {
            return new LinkAccountSubtype.UNKNOWN("", new LinkAccountType.UNKNOWN(""));
        }
        try {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            return LinkAccountSubtype.Companion.convert(asJsonObject.get("subtype").getAsString(), asJsonObject.get(SessionDescription.ATTR_TYPE).getAsString());
        } catch (Exception unused) {
            return new LinkAccountSubtype.UNKNOWN("", new LinkAccountType.UNKNOWN(""));
        }
    }

    @NotNull
    public JsonElement serialize(LinkAccountSubtype linkAccountSubtype, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonElement serialize;
        if (!(jsonSerializationContext == null || (serialize = jsonSerializationContext.serialize(linkAccountSubtype)) == null)) {
            serialize.getAsJsonObject();
        }
        if (linkAccountSubtype == null) {
            return new JsonObject();
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(SessionDescription.ATTR_TYPE, linkAccountSubtype.getAccountType().getJson());
        jsonObject.addProperty("subtype", linkAccountSubtype.getJson());
        return jsonObject;
    }
}
