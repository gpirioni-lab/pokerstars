package com.urbanairship.http;

import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B!\b\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0001\u0002\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/urbanairship/http/RequestBody;", "", "", "a", "Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "content", "b", "getContentType", "contentType", "", "c", "Z", "getCompress", "()Z", "compress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "GzippedJson", "Json", "Lcom/urbanairship/http/RequestBody$GzippedJson;", "Lcom/urbanairship/http/RequestBody$Json;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class RequestBody {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37334a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f37335b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f37336c;

    private RequestBody(String str, String str2, boolean z10) {
        this.f37334a = str;
        this.f37335b = str2;
        this.f37336c = z10;
    }

    public /* synthetic */ RequestBody(String str, String str2, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10);
    }

    public final boolean getCompress() {
        return this.f37336c;
    }

    @NotNull
    public final String getContent() {
        return this.f37334a;
    }

    @NotNull
    public final String getContentType() {
        return this.f37335b;
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/urbanairship/http/RequestBody$GzippedJson;", "Lcom/urbanairship/http/RequestBody;", "Lcom/urbanairship/json/JsonValue;", "component1", "json", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "d", "Lcom/urbanairship/json/JsonValue;", "getJson", "()Lcom/urbanairship/json/JsonValue;", "<init>", "(Lcom/urbanairship/json/JsonValue;)V", "Lcom/urbanairship/json/JsonSerializable;", "(Lcom/urbanairship/json/JsonSerializable;)V", "(Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class GzippedJson extends RequestBody {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final JsonValue f37337d;

        public GzippedJson(@NotNull JsonValue jsonValue) {
            super(jsonValue.toString(), "application/json", true, (DefaultConstructorMarker) null);
            this.f37337d = jsonValue;
        }

        public static /* synthetic */ GzippedJson copy$default(GzippedJson gzippedJson, JsonValue jsonValue, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jsonValue = gzippedJson.f37337d;
            }
            return gzippedJson.copy(jsonValue);
        }

        @NotNull
        public final JsonValue component1() {
            return this.f37337d;
        }

        @NotNull
        public final GzippedJson copy(@NotNull JsonValue jsonValue) {
            return new GzippedJson(jsonValue);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GzippedJson) && Intrinsics.a(this.f37337d, ((GzippedJson) obj).f37337d);
        }

        @NotNull
        public final JsonValue getJson() {
            return this.f37337d;
        }

        public int hashCode() {
            return this.f37337d.hashCode();
        }

        @NotNull
        public String toString() {
            return "GzippedJson(json=" + this.f37337d + ')';
        }

        public GzippedJson(@NotNull JsonSerializable jsonSerializable) {
            this(jsonSerializable.toJsonValue());
        }

        public GzippedJson(@NotNull String str) throws JsonException {
            this(JsonValue.parseString(str));
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/urbanairship/http/RequestBody$Json;", "Lcom/urbanairship/http/RequestBody;", "Lcom/urbanairship/json/JsonValue;", "component1", "json", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "d", "Lcom/urbanairship/json/JsonValue;", "getJson", "()Lcom/urbanairship/json/JsonValue;", "<init>", "(Lcom/urbanairship/json/JsonValue;)V", "Lcom/urbanairship/json/JsonSerializable;", "(Lcom/urbanairship/json/JsonSerializable;)V", "(Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Json extends RequestBody {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final JsonValue f37338d;

        public Json(@NotNull JsonValue jsonValue) {
            super(jsonValue.toString(), "application/json", false, (DefaultConstructorMarker) null);
            this.f37338d = jsonValue;
        }

        public static /* synthetic */ Json copy$default(Json json, JsonValue jsonValue, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jsonValue = json.f37338d;
            }
            return json.copy(jsonValue);
        }

        @NotNull
        public final JsonValue component1() {
            return this.f37338d;
        }

        @NotNull
        public final Json copy(@NotNull JsonValue jsonValue) {
            return new Json(jsonValue);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Json) && Intrinsics.a(this.f37338d, ((Json) obj).f37338d);
        }

        @NotNull
        public final JsonValue getJson() {
            return this.f37338d;
        }

        public int hashCode() {
            return this.f37338d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Json(json=" + this.f37338d + ')';
        }

        public Json(@NotNull JsonSerializable jsonSerializable) {
            this(jsonSerializable.toJsonValue());
        }

        public Json(@NotNull String str) throws JsonException {
            this(JsonValue.parseString(str));
        }
    }
}
