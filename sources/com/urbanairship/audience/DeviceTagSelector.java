package com.urbanairship.audience;

import androidx.core.util.c;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\n\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\"#B-\b\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a¢\u0006\u0004\b \u0010!J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0013\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u001a\u0010\u0014\u001a\u00020\u000f8\u0000X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0000X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a8\u0000X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/urbanairship/audience/DeviceTagSelector;", "Lcom/urbanairship/json/JsonSerializable;", "", "", "tags", "", "apply", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "o", "equals", "", "hashCode", "toString", "Lcom/urbanairship/audience/DeviceTagSelector$Type;", "a", "Lcom/urbanairship/audience/DeviceTagSelector$Type;", "getType$urbanairship_core_release", "()Lcom/urbanairship/audience/DeviceTagSelector$Type;", "type", "b", "Ljava/lang/String;", "getTag$urbanairship_core_release", "()Ljava/lang/String;", "tag", "", "c", "Ljava/util/List;", "getSelectors$urbanairship_core_release", "()Ljava/util/List;", "selectors", "<init>", "(Lcom/urbanairship/audience/DeviceTagSelector$Type;Ljava/lang/String;Ljava/util/List;)V", "Companion", "Type", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class DeviceTagSelector implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Type f36709a;

    /* renamed from: b  reason: collision with root package name */
    private final String f36710b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<DeviceTagSelector> f36711c;

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00052\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J#\u0010\b\u001a\u00020\u00052\u0014\b\u0001\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0004\b\b\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J#\u0010\u000b\u001a\u00020\u00052\u0014\b\u0001\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/audience/DeviceTagSelector$Companion;", "", "Lcom/urbanairship/json/JsonList;", "jsonList", "", "Lcom/urbanairship/audience/DeviceTagSelector;", "a", "selectors", "and", "", "([Lcom/urbanairship/audience/DeviceTagSelector;)Lcom/urbanairship/audience/DeviceTagSelector;", "or", "selector", "not", "", "tag", "Lcom/urbanairship/json/JsonValue;", "value", "fromJson", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List<DeviceTagSelector> a(JsonList jsonList) throws JsonException {
            ArrayList arrayList = new ArrayList();
            Iterator<JsonValue> it = jsonList.iterator();
            while (it.hasNext()) {
                arrayList.add(fromJson(it.next()));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new JsonException("Expected 1 or more selectors");
        }

        @NotNull
        public final DeviceTagSelector and(@NotNull List<DeviceTagSelector> list) {
            return new DeviceTagSelector(Type.AND, (String) null, list, 2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final DeviceTagSelector fromJson(@NotNull JsonValue jsonValue) throws JsonException {
            JsonMap optMap = jsonValue.optMap();
            Type type = Type.TAG;
            if (optMap.containsKey(type.getValue())) {
                String string = optMap.opt(type.getValue()).getString();
                if (string != null) {
                    return tag(string);
                }
                throw new JsonException("Tag selector expected a tag: " + optMap.opt(type.getValue()));
            }
            Type type2 = Type.OR;
            if (optMap.containsKey(type2.getValue())) {
                JsonList list = optMap.opt(type2.getValue()).getList();
                if (list != null) {
                    return or(a(list));
                }
                throw new JsonException("OR selector expected array of tag selectors: " + optMap.opt(type2.getValue()));
            }
            Type type3 = Type.AND;
            if (optMap.containsKey(type3.getValue())) {
                JsonList list2 = optMap.opt(type3.getValue()).getList();
                if (list2 != null) {
                    return and(a(list2));
                }
                throw new JsonException("AND selector expected array of tag selectors: " + optMap.opt(type3.getValue()));
            }
            Type type4 = Type.NOT;
            if (optMap.containsKey(type4.getValue())) {
                return not(fromJson(optMap.opt(type4.getValue())));
            }
            throw new JsonException("Json value did not contain a valid selector: " + jsonValue);
        }

        @NotNull
        public final DeviceTagSelector not(@NotNull DeviceTagSelector deviceTagSelector) {
            return new DeviceTagSelector(Type.NOT, (String) null, q.e(deviceTagSelector), 2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final DeviceTagSelector or(@NotNull List<DeviceTagSelector> list) {
            return new DeviceTagSelector(Type.OR, (String) null, list, 2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final DeviceTagSelector tag(@NotNull String str) {
            return new DeviceTagSelector(Type.TAG, str, (List) null, 4, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final DeviceTagSelector and(@NotNull DeviceTagSelector... deviceTagSelectorArr) {
            return new DeviceTagSelector(Type.AND, (String) null, r.m(Arrays.copyOf(deviceTagSelectorArr, deviceTagSelectorArr.length)), 2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final DeviceTagSelector or(@NotNull DeviceTagSelector... deviceTagSelectorArr) {
            return new DeviceTagSelector(Type.OR, (String) null, r.m(Arrays.copyOf(deviceTagSelectorArr, deviceTagSelectorArr.length)), 2, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/audience/DeviceTagSelector$Type;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "OR", "AND", "NOT", "TAG", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        OR(JsonPredicate.OR_PREDICATE_TYPE),
        AND(JsonPredicate.AND_PREDICATE_TYPE),
        NOT(JsonPredicate.NOT_PREDICATE_TYPE),
        TAG("tag");
        
        @NotNull
        private final String value;

        private Type(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            iArr[Type.TAG.ordinal()] = 1;
            iArr[Type.NOT.ordinal()] = 2;
            iArr[Type.AND.ordinal()] = 3;
            iArr[Type.OR.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DeviceTagSelector(Type type, String str, List<DeviceTagSelector> list) {
        this.f36709a = type;
        this.f36710b = str;
        this.f36711c = list;
    }

    public final boolean apply(@NotNull Collection<String> collection) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.f36709a.ordinal()];
        if (i10 == 1) {
            return z.X(collection, this.f36710b);
        }
        if (i10 != 2) {
            if (i10 == 3) {
                for (DeviceTagSelector apply : this.f36711c) {
                    if (!apply.apply(collection)) {
                        return false;
                    }
                }
            } else if (i10 == 4) {
                for (DeviceTagSelector apply2 : this.f36711c) {
                    if (apply2.apply(collection)) {
                        return true;
                    }
                }
                return false;
            } else {
                throw new r();
            }
        } else if (!this.f36711c.get(0).apply(collection)) {
            return true;
        } else {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(DeviceTagSelector.class, obj.getClass())) {
            return false;
        }
        DeviceTagSelector deviceTagSelector = (DeviceTagSelector) obj;
        if (!c.a(this.f36709a, deviceTagSelector.f36709a) || !c.a(this.f36710b, deviceTagSelector.f36710b) || !c.a(this.f36711c, deviceTagSelector.f36711c)) {
            return false;
        }
        return true;
    }

    @NotNull
    public final List<DeviceTagSelector> getSelectors$urbanairship_core_release() {
        return this.f36711c;
    }

    public final String getTag$urbanairship_core_release() {
        return this.f36710b;
    }

    @NotNull
    public final Type getType$urbanairship_core_release() {
        return this.f36709a;
    }

    public int hashCode() {
        return c.b(this.f36709a, this.f36710b, this.f36711c);
    }

    @NotNull
    public JsonValue toJsonValue() {
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.f36709a.ordinal()];
        if (i10 == 1) {
            newBuilder.put(this.f36709a.getValue(), this.f36710b);
        } else if (i10 == 2) {
            newBuilder.put(this.f36709a.getValue(), (JsonSerializable) this.f36711c.get(0));
        } else if (i10 == 3 || i10 == 4) {
            newBuilder.put(this.f36709a.getValue(), (JsonSerializable) JsonValue.wrapOpt(this.f36711c));
        }
        return newBuilder.build().toJsonValue();
    }

    @NotNull
    public String toString() {
        return toJsonValue().toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    /* synthetic */ DeviceTagSelector(Type type, String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? r.j() : list);
    }
}
