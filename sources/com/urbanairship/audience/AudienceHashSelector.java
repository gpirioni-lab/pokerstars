package com.urbanairship.audience;

import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.e0;
import sk.y;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/urbanairship/audience/AudienceHashSelector;", "Lcom/urbanairship/json/JsonSerializable;", "", "channelId", "contactId", "", "evaluate$urbanairship_core_release", "(Ljava/lang/String;Ljava/lang/String;)Z", "evaluate", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "toString", "Lcom/urbanairship/audience/AudienceHash;", "a", "Lcom/urbanairship/audience/AudienceHash;", "getHash", "()Lcom/urbanairship/audience/AudienceHash;", "hash", "Lcom/urbanairship/audience/BucketSubset;", "b", "Lcom/urbanairship/audience/BucketSubset;", "getBucket", "()Lcom/urbanairship/audience/BucketSubset;", "bucket", "<init>", "(Lcom/urbanairship/audience/AudienceHash;Lcom/urbanairship/audience/BucketSubset;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AudienceHashSelector implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AudienceHash f36584a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final BucketSubset f36585b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/audience/AudienceHashSelector$Companion;", "", "()V", "KEY_BUCKET_SUBSET", "", "KEY_HASH", "fromJson", "Lcom/urbanairship/audience/AudienceHashSelector;", "json", "Lcom/urbanairship/json/JsonMap;", "fromJson$urbanairship_core_release", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonMap f36586l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(JsonMap jsonMap) {
                super(0);
                this.f36586l = jsonMap;
            }

            @NotNull
            public final String invoke() {
                return "failed to parse AudienceSelector from json " + this.f36586l;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AudienceHashSelector fromJson$urbanairship_core_release(@NotNull JsonMap jsonMap) {
            BucketSubset fromJson$urbanairship_core_release;
            try {
                AudienceHash fromJson$urbanairship_core_release2 = AudienceHash.Companion.fromJson$urbanairship_core_release(jsonMap.require("audience_hash").optMap());
                if (fromJson$urbanairship_core_release2 == null || (fromJson$urbanairship_core_release = BucketSubset.Companion.fromJson$urbanairship_core_release(jsonMap.require("audience_subset").optMap())) == null) {
                    return null;
                }
                return new AudienceHashSelector(fromJson$urbanairship_core_release2, fromJson$urbanairship_core_release);
            } catch (JsonException unused) {
                UALog.e$default((Throwable) null, new a(jsonMap), 1, (Object) null);
                return null;
            }
        }
    }

    public AudienceHashSelector(@NotNull AudienceHash audienceHash, @NotNull BucketSubset bucketSubset) {
        this.f36584a = audienceHash;
        this.f36585b = bucketSubset;
    }

    public final boolean evaluate$urbanairship_core_release(@NotNull String str, @NotNull String str2) {
        e0 r32 = this.f36584a.m63generateJlBESG8$urbanairship_core_release(n0.l(y.a(HashIdentifiers.CONTACT.getJsonValue(), str2), y.a(HashIdentifiers.CHANNEL.getJsonValue(), str)));
        if (r32 == null) {
            return false;
        }
        return this.f36585b.m64containsVKZWuLQ(r32.m());
    }

    @NotNull
    public final BucketSubset getBucket() {
        return this.f36585b;
    }

    @NotNull
    public final AudienceHash getHash() {
        return this.f36584a;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("audience_hash", (JsonSerializable) this.f36584a.toJsonValue()).put("audience_subset", (JsonSerializable) this.f36585b.toJsonValue()).build().toJsonValue();
    }

    @NotNull
    public String toString() {
        return "AudienceHashSelector(hash=" + this.f36584a + ", bucket=" + this.f36585b + ')';
    }
}
