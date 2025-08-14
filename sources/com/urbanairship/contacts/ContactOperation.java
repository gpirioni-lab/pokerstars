package com.urbanairship.contacts;

import com.google.firebase.perf.FirebasePerformance;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.y;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \r2\u00020\u0001:\n\u000e\r\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\u001b\b\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0001\b\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "Lcom/urbanairship/contacts/ContactOperation$Type;", "a", "Lcom/urbanairship/contacts/ContactOperation$Type;", "type", "b", "Lcom/urbanairship/json/JsonValue;", "payload", "<init>", "(Lcom/urbanairship/contacts/ContactOperation$Type;Lcom/urbanairship/json/JsonValue;)V", "Companion", "AssociateChannel", "Identify", "RegisterEmail", "RegisterOpen", "RegisterSms", "Reset", "Resolve", "Type", "Update", "Lcom/urbanairship/contacts/ContactOperation$AssociateChannel;", "Lcom/urbanairship/contacts/ContactOperation$Identify;", "Lcom/urbanairship/contacts/ContactOperation$RegisterEmail;", "Lcom/urbanairship/contacts/ContactOperation$RegisterOpen;", "Lcom/urbanairship/contacts/ContactOperation$RegisterSms;", "Lcom/urbanairship/contacts/ContactOperation$Reset;", "Lcom/urbanairship/contacts/ContactOperation$Resolve;", "Lcom/urbanairship/contacts/ContactOperation$Update;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class ContactOperation implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String PAYLOAD_KEY = "PAYLOAD_KEY";
    @NotNull
    public static final String TYPE_KEY = "TYPE_KEY";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Type f37190a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonValue f37191b;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$Companion;", "", "()V", "ADDRESS_KEY", "", "ATTRIBUTE_MUTATIONS_KEY", "CHANNEL_ID_KEY", "CHANNEL_TYPE_KEY", "EMAIL_ADDRESS_KEY", "MSISDN_KEY", "OPTIONS_KEY", "PAYLOAD_KEY", "SUBSCRIPTION_LISTS_MUTATIONS_KEY", "TAG_GROUP_MUTATIONS_KEY", "TYPE_KEY", "fromJson", "Lcom/urbanairship/contacts/ContactOperation;", "json", "Lcom/urbanairship/json/JsonValue;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Type.values().length];
                iArr[Type.RESOLVE.ordinal()] = 1;
                iArr[Type.IDENTIFY.ordinal()] = 2;
                iArr[Type.RESET.ordinal()] = 3;
                iArr[Type.UPDATE.ordinal()] = 4;
                iArr[Type.ASSOCIATE_CHANNEL.ordinal()] = 5;
                iArr[Type.REGISTER_EMAIL.ordinal()] = 6;
                iArr[Type.REGISTER_OPEN_CHANNEL.ordinal()] = 7;
                iArr[Type.REGISTER_SMS.ordinal()] = 8;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ContactOperation fromJson(@NotNull JsonValue jsonValue) {
            String str;
            JsonValue jsonValue2;
            JsonMap jsonMap;
            JsonMap jsonMap2;
            JsonMap jsonMap3;
            JsonMap jsonMap4;
            JsonMap jsonMap5;
            Class<Integer> cls = Integer.class;
            Class<String> cls2 = String.class;
            JsonMap requireMap = jsonValue.requireMap();
            try {
                JsonValue jsonValue3 = requireMap.get(SessionDescription.ATTR_TYPE);
                if (jsonValue3 != null) {
                    d b10 = n0.b(cls2);
                    if (Intrinsics.a(b10, n0.b(cls2))) {
                        str = jsonValue3.optString();
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                        str = (String) Boolean.valueOf(jsonValue3.getBoolean(false));
                    } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                        str = (String) Long.valueOf(jsonValue3.getLong(0));
                    } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                        str = (String) Double.valueOf(jsonValue3.getDouble(0.0d));
                    } else if (Intrinsics.a(b10, n0.b(cls))) {
                        str = (String) Integer.valueOf(jsonValue3.getInt(0));
                    } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                        JsonList optList = jsonValue3.optList();
                        if (optList != null) {
                            str = (String) optList;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                        JsonMap optMap = jsonValue3.optMap();
                        if (optMap != null) {
                            str = (String) optMap;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                        JsonValue jsonValue4 = jsonValue3.toJsonValue();
                        if (jsonValue4 != null) {
                            str = (String) jsonValue4;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else {
                        throw new JsonException("Invalid type '" + cls2.getSimpleName() + "' for field '" + SessionDescription.ATTR_TYPE + '\'');
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[Type.valueOf(str).ordinal()]) {
                        case 1:
                            return Resolve.INSTANCE;
                        case 2:
                            JsonValue jsonValue5 = requireMap.get(ContactOperation.PAYLOAD_KEY);
                            if (jsonValue5 != null) {
                                d b11 = n0.b(JsonValue.class);
                                if (Intrinsics.a(b11, n0.b(cls2))) {
                                    String optString = jsonValue5.optString();
                                    if (optString != null) {
                                        jsonValue2 = (JsonValue) optString;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                } else if (Intrinsics.a(b11, n0.b(Boolean.TYPE))) {
                                    jsonValue2 = (JsonValue) Boolean.valueOf(jsonValue5.getBoolean(false));
                                } else if (Intrinsics.a(b11, n0.b(Long.TYPE))) {
                                    jsonValue2 = (JsonValue) Long.valueOf(jsonValue5.getLong(0));
                                } else if (Intrinsics.a(b11, n0.b(Double.TYPE))) {
                                    jsonValue2 = (JsonValue) Double.valueOf(jsonValue5.getDouble(0.0d));
                                } else if (Intrinsics.a(b11, n0.b(cls))) {
                                    jsonValue2 = (JsonValue) Integer.valueOf(jsonValue5.getInt(0));
                                } else if (Intrinsics.a(b11, n0.b(JsonList.class))) {
                                    JsonList optList2 = jsonValue5.optList();
                                    if (optList2 != null) {
                                        jsonValue2 = (JsonValue) optList2;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                } else if (Intrinsics.a(b11, n0.b(JsonMap.class))) {
                                    JsonMap optMap2 = jsonValue5.optMap();
                                    if (optMap2 != null) {
                                        jsonValue2 = (JsonValue) optMap2;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                } else if (Intrinsics.a(b11, n0.b(JsonValue.class))) {
                                    jsonValue2 = jsonValue5.toJsonValue();
                                    if (jsonValue2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonValue");
                                    }
                                } else {
                                    throw new JsonException("Invalid type '" + JsonValue.class.getSimpleName() + "' for field '" + ContactOperation.PAYLOAD_KEY + '\'');
                                }
                                return new Identify(jsonValue2);
                            }
                            throw new JsonException("Missing required field: '" + ContactOperation.PAYLOAD_KEY + '\'');
                        case 3:
                            return Reset.INSTANCE;
                        case 4:
                            JsonValue jsonValue6 = requireMap.get(ContactOperation.PAYLOAD_KEY);
                            if (jsonValue6 != null) {
                                d b12 = n0.b(JsonMap.class);
                                if (Intrinsics.a(b12, n0.b(cls2))) {
                                    String optString2 = jsonValue6.optString();
                                    if (optString2 != null) {
                                        jsonMap = (JsonMap) optString2;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b12, n0.b(Boolean.TYPE))) {
                                    jsonMap = (JsonMap) Boolean.valueOf(jsonValue6.getBoolean(false));
                                } else if (Intrinsics.a(b12, n0.b(Long.TYPE))) {
                                    jsonMap = (JsonMap) Long.valueOf(jsonValue6.getLong(0));
                                } else if (Intrinsics.a(b12, n0.b(Double.TYPE))) {
                                    jsonMap = (JsonMap) Double.valueOf(jsonValue6.getDouble(0.0d));
                                } else if (Intrinsics.a(b12, n0.b(cls))) {
                                    jsonMap = (JsonMap) Integer.valueOf(jsonValue6.getInt(0));
                                } else if (Intrinsics.a(b12, n0.b(JsonList.class))) {
                                    JsonList optList3 = jsonValue6.optList();
                                    if (optList3 != null) {
                                        jsonMap = (JsonMap) optList3;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b12, n0.b(JsonMap.class))) {
                                    jsonMap = jsonValue6.optMap();
                                    if (jsonMap == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b12, n0.b(JsonValue.class))) {
                                    JsonValue jsonValue7 = jsonValue6.toJsonValue();
                                    if (jsonValue7 != null) {
                                        jsonMap = (JsonMap) jsonValue7;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else {
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + ContactOperation.PAYLOAD_KEY + '\'');
                                }
                                return new Update(jsonMap);
                            }
                            throw new JsonException("Missing required field: '" + ContactOperation.PAYLOAD_KEY + '\'');
                        case 5:
                            JsonValue jsonValue8 = requireMap.get(ContactOperation.PAYLOAD_KEY);
                            if (jsonValue8 != null) {
                                d b13 = n0.b(JsonMap.class);
                                if (Intrinsics.a(b13, n0.b(cls2))) {
                                    String optString3 = jsonValue8.optString();
                                    if (optString3 != null) {
                                        jsonMap2 = (JsonMap) optString3;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b13, n0.b(Boolean.TYPE))) {
                                    jsonMap2 = (JsonMap) Boolean.valueOf(jsonValue8.getBoolean(false));
                                } else if (Intrinsics.a(b13, n0.b(Long.TYPE))) {
                                    jsonMap2 = (JsonMap) Long.valueOf(jsonValue8.getLong(0));
                                } else if (Intrinsics.a(b13, n0.b(Double.TYPE))) {
                                    jsonMap2 = (JsonMap) Double.valueOf(jsonValue8.getDouble(0.0d));
                                } else if (Intrinsics.a(b13, n0.b(cls))) {
                                    jsonMap2 = (JsonMap) Integer.valueOf(jsonValue8.getInt(0));
                                } else if (Intrinsics.a(b13, n0.b(JsonList.class))) {
                                    JsonList optList4 = jsonValue8.optList();
                                    if (optList4 != null) {
                                        jsonMap2 = (JsonMap) optList4;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b13, n0.b(JsonMap.class))) {
                                    jsonMap2 = jsonValue8.optMap();
                                    if (jsonMap2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b13, n0.b(JsonValue.class))) {
                                    JsonValue jsonValue9 = jsonValue8.toJsonValue();
                                    if (jsonValue9 != null) {
                                        jsonMap2 = (JsonMap) jsonValue9;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else {
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + ContactOperation.PAYLOAD_KEY + '\'');
                                }
                                return new AssociateChannel(jsonMap2);
                            }
                            throw new JsonException("Missing required field: '" + ContactOperation.PAYLOAD_KEY + '\'');
                        case 6:
                            JsonValue jsonValue10 = requireMap.get(ContactOperation.PAYLOAD_KEY);
                            if (jsonValue10 != null) {
                                d b14 = n0.b(JsonMap.class);
                                if (Intrinsics.a(b14, n0.b(cls2))) {
                                    String optString4 = jsonValue10.optString();
                                    if (optString4 != null) {
                                        jsonMap3 = (JsonMap) optString4;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b14, n0.b(Boolean.TYPE))) {
                                    jsonMap3 = (JsonMap) Boolean.valueOf(jsonValue10.getBoolean(false));
                                } else if (Intrinsics.a(b14, n0.b(Long.TYPE))) {
                                    jsonMap3 = (JsonMap) Long.valueOf(jsonValue10.getLong(0));
                                } else if (Intrinsics.a(b14, n0.b(Double.TYPE))) {
                                    jsonMap3 = (JsonMap) Double.valueOf(jsonValue10.getDouble(0.0d));
                                } else if (Intrinsics.a(b14, n0.b(cls))) {
                                    jsonMap3 = (JsonMap) Integer.valueOf(jsonValue10.getInt(0));
                                } else if (Intrinsics.a(b14, n0.b(JsonList.class))) {
                                    JsonList optList5 = jsonValue10.optList();
                                    if (optList5 != null) {
                                        jsonMap3 = (JsonMap) optList5;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b14, n0.b(JsonMap.class))) {
                                    jsonMap3 = jsonValue10.optMap();
                                    if (jsonMap3 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b14, n0.b(JsonValue.class))) {
                                    JsonValue jsonValue11 = jsonValue10.toJsonValue();
                                    if (jsonValue11 != null) {
                                        jsonMap3 = (JsonMap) jsonValue11;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else {
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + ContactOperation.PAYLOAD_KEY + '\'');
                                }
                                return new RegisterEmail(jsonMap3);
                            }
                            throw new JsonException("Missing required field: '" + ContactOperation.PAYLOAD_KEY + '\'');
                        case 7:
                            JsonValue jsonValue12 = requireMap.get(ContactOperation.PAYLOAD_KEY);
                            if (jsonValue12 != null) {
                                d b15 = n0.b(JsonMap.class);
                                if (Intrinsics.a(b15, n0.b(cls2))) {
                                    String optString5 = jsonValue12.optString();
                                    if (optString5 != null) {
                                        jsonMap4 = (JsonMap) optString5;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b15, n0.b(Boolean.TYPE))) {
                                    jsonMap4 = (JsonMap) Boolean.valueOf(jsonValue12.getBoolean(false));
                                } else if (Intrinsics.a(b15, n0.b(Long.TYPE))) {
                                    jsonMap4 = (JsonMap) Long.valueOf(jsonValue12.getLong(0));
                                } else if (Intrinsics.a(b15, n0.b(Double.TYPE))) {
                                    jsonMap4 = (JsonMap) Double.valueOf(jsonValue12.getDouble(0.0d));
                                } else if (Intrinsics.a(b15, n0.b(cls))) {
                                    jsonMap4 = (JsonMap) Integer.valueOf(jsonValue12.getInt(0));
                                } else if (Intrinsics.a(b15, n0.b(JsonList.class))) {
                                    JsonList optList6 = jsonValue12.optList();
                                    if (optList6 != null) {
                                        jsonMap4 = (JsonMap) optList6;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b15, n0.b(JsonMap.class))) {
                                    jsonMap4 = jsonValue12.optMap();
                                    if (jsonMap4 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b15, n0.b(JsonValue.class))) {
                                    JsonValue jsonValue13 = jsonValue12.toJsonValue();
                                    if (jsonValue13 != null) {
                                        jsonMap4 = (JsonMap) jsonValue13;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else {
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + ContactOperation.PAYLOAD_KEY + '\'');
                                }
                                return new RegisterOpen(jsonMap4);
                            }
                            throw new JsonException("Missing required field: '" + ContactOperation.PAYLOAD_KEY + '\'');
                        case 8:
                            JsonValue jsonValue14 = requireMap.get(ContactOperation.PAYLOAD_KEY);
                            if (jsonValue14 != null) {
                                d b16 = n0.b(JsonMap.class);
                                if (Intrinsics.a(b16, n0.b(cls2))) {
                                    String optString6 = jsonValue14.optString();
                                    if (optString6 != null) {
                                        jsonMap5 = (JsonMap) optString6;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b16, n0.b(Boolean.TYPE))) {
                                    jsonMap5 = (JsonMap) Boolean.valueOf(jsonValue14.getBoolean(false));
                                } else if (Intrinsics.a(b16, n0.b(Long.TYPE))) {
                                    jsonMap5 = (JsonMap) Long.valueOf(jsonValue14.getLong(0));
                                } else if (Intrinsics.a(b16, n0.b(Double.TYPE))) {
                                    jsonMap5 = (JsonMap) Double.valueOf(jsonValue14.getDouble(0.0d));
                                } else if (Intrinsics.a(b16, n0.b(cls))) {
                                    jsonMap5 = (JsonMap) Integer.valueOf(jsonValue14.getInt(0));
                                } else if (Intrinsics.a(b16, n0.b(JsonList.class))) {
                                    JsonList optList7 = jsonValue14.optList();
                                    if (optList7 != null) {
                                        jsonMap5 = (JsonMap) optList7;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b16, n0.b(JsonMap.class))) {
                                    jsonMap5 = jsonValue14.optMap();
                                    if (jsonMap5 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else if (Intrinsics.a(b16, n0.b(JsonValue.class))) {
                                    JsonValue jsonValue15 = jsonValue14.toJsonValue();
                                    if (jsonValue15 != null) {
                                        jsonMap5 = (JsonMap) jsonValue15;
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                                    }
                                } else {
                                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + ContactOperation.PAYLOAD_KEY + '\'');
                                }
                                return new RegisterSms(jsonMap5);
                            }
                            throw new JsonException("Missing required field: '" + ContactOperation.PAYLOAD_KEY + '\'');
                        default:
                            throw new r();
                    }
                } else {
                    throw new JsonException("Missing required field: '" + SessionDescription.ATTR_TYPE + '\'');
                }
            } catch (Exception e10) {
                throw new JsonException("Unknown type! " + requireMap, e10);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$Reset;", "Lcom/urbanairship/contacts/ContactOperation;", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Reset extends ContactOperation {
        @NotNull
        public static final Reset INSTANCE = new Reset();

        private Reset() {
            super(Type.RESET, (JsonValue) null, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$Resolve;", "Lcom/urbanairship/contacts/ContactOperation;", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Resolve extends ContactOperation {
        @NotNull
        public static final Resolve INSTANCE = new Resolve();

        private Resolve() {
            super(Type.RESOLVE, (JsonValue) null, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$Type;", "", "(Ljava/lang/String;I)V", "UPDATE", "IDENTIFY", "RESOLVE", "RESET", "REGISTER_EMAIL", "REGISTER_SMS", "REGISTER_OPEN_CHANNEL", "ASSOCIATE_CHANNEL", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        UPDATE,
        IDENTIFY,
        RESOLVE,
        RESET,
        REGISTER_EMAIL,
        REGISTER_SMS,
        REGISTER_OPEN_CHANNEL,
        ASSOCIATE_CHANNEL
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001d\u0010!J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003J?\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\""}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$Update;", "Lcom/urbanairship/contacts/ContactOperation;", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "component1", "Lcom/urbanairship/channel/AttributeMutation;", "component2", "Lcom/urbanairship/contacts/ScopedSubscriptionListMutation;", "component3", "tags", "attributes", "subscriptions", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "c", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "d", "getAttributes", "e", "getSubscriptions", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Update extends ContactOperation {

        /* renamed from: c  reason: collision with root package name */
        private final List<TagGroupsMutation> f37201c;

        /* renamed from: d  reason: collision with root package name */
        private final List<AttributeMutation> f37202d;

        /* renamed from: e  reason: collision with root package name */
        private final List<ScopedSubscriptionListMutation> f37203e;

        public Update() {
            this((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Update(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3);
        }

        public static /* synthetic */ Update copy$default(Update update, List<TagGroupsMutation> list, List<AttributeMutation> list2, List<ScopedSubscriptionListMutation> list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = update.f37201c;
            }
            if ((i10 & 2) != 0) {
                list2 = update.f37202d;
            }
            if ((i10 & 4) != 0) {
                list3 = update.f37203e;
            }
            return update.copy(list, list2, list3);
        }

        public final List<TagGroupsMutation> component1() {
            return this.f37201c;
        }

        public final List<AttributeMutation> component2() {
            return this.f37202d;
        }

        public final List<ScopedSubscriptionListMutation> component3() {
            return this.f37203e;
        }

        @NotNull
        public final Update copy(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends ScopedSubscriptionListMutation> list3) {
            return new Update(list, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Update)) {
                return false;
            }
            Update update = (Update) obj;
            return Intrinsics.a(this.f37201c, update.f37201c) && Intrinsics.a(this.f37202d, update.f37202d) && Intrinsics.a(this.f37203e, update.f37203e);
        }

        public final List<AttributeMutation> getAttributes() {
            return this.f37202d;
        }

        public final List<ScopedSubscriptionListMutation> getSubscriptions() {
            return this.f37203e;
        }

        public final List<TagGroupsMutation> getTags() {
            return this.f37201c;
        }

        public int hashCode() {
            List<TagGroupsMutation> list = this.f37201c;
            int i10 = 0;
            int hashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<AttributeMutation> list2 = this.f37202d;
            int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<ScopedSubscriptionListMutation> list3 = this.f37203e;
            if (list3 != null) {
                i10 = list3.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "Update(tags=" + this.f37201c + ", attributes=" + this.f37202d + ", subscriptions=" + this.f37203e + ')';
        }

        public Update(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends ScopedSubscriptionListMutation> list3) {
            super(Type.UPDATE, JsonExtensionsKt.jsonMapOf(y.a("TAG_GROUP_MUTATIONS_KEY", list), y.a("ATTRIBUTE_MUTATIONS_KEY", list2), y.a("SUBSCRIPTION_LISTS_MUTATIONS_KEY", list3)).toJsonValue(), (DefaultConstructorMarker) null);
            this.f37201c = list;
            this.f37202d = list2;
            this.f37203e = list3;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public Update(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r5) {
            /*
                r4 = this;
                java.lang.String r0 = "TAG_GROUP_MUTATIONS_KEY"
                com.urbanairship.json.JsonValue r0 = r5.opt(r0)
                com.urbanairship.json.JsonList r0 = r0.optList()
                java.util.List r0 = com.urbanairship.channel.TagGroupsMutation.fromJsonList(r0)
                boolean r1 = r0.isEmpty()
                r2 = 0
                if (r1 == 0) goto L_0x0016
                r0 = r2
            L_0x0016:
                java.lang.String r1 = "ATTRIBUTE_MUTATIONS_KEY"
                com.urbanairship.json.JsonValue r1 = r5.opt(r1)
                com.urbanairship.json.JsonList r1 = r1.optList()
                java.util.List r1 = com.urbanairship.channel.AttributeMutation.fromJsonList(r1)
                boolean r3 = r1.isEmpty()
                if (r3 == 0) goto L_0x002b
                r1 = r2
            L_0x002b:
                java.lang.String r3 = "SUBSCRIPTION_LISTS_MUTATIONS_KEY"
                com.urbanairship.json.JsonValue r5 = r5.opt(r3)
                com.urbanairship.json.JsonList r5 = r5.optList()
                java.util.List r5 = com.urbanairship.contacts.ScopedSubscriptionListMutation.fromJsonList(r5)
                boolean r3 = r5.isEmpty()
                if (r3 == 0) goto L_0x0040
                goto L_0x0041
            L_0x0040:
                r2 = r5
            L_0x0041:
                r4.<init>(r0, r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactOperation.Update.<init>(com.urbanairship.json.JsonMap):void");
        }
    }

    private ContactOperation(Type type, JsonValue jsonValue) {
        this.f37190a = type;
        this.f37191b = jsonValue;
    }

    public /* synthetic */ ContactOperation(Type type, JsonValue jsonValue, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, jsonValue);
    }

    @NotNull
    public static final ContactOperation fromJson(@NotNull JsonValue jsonValue) {
        return Companion.fromJson(jsonValue);
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a(TYPE_KEY, this.f37190a.name()), y.a(PAYLOAD_KEY, this.f37191b)).toJsonValue();
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$Identify;", "Lcom/urbanairship/contacts/ContactOperation;", "", "component1", "identifier", "copy", "toString", "", "hashCode", "", "other", "", "equals", "c", "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "Lcom/urbanairship/json/JsonValue;", "json", "(Lcom/urbanairship/json/JsonValue;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Identify extends ContactOperation {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f37194c;

        public Identify(@NotNull String str) {
            super(Type.IDENTIFY, JsonValue.wrapOpt(str), (DefaultConstructorMarker) null);
            this.f37194c = str;
        }

        public static /* synthetic */ Identify copy$default(Identify identify, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = identify.f37194c;
            }
            return identify.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f37194c;
        }

        @NotNull
        public final Identify copy(@NotNull String str) {
            return new Identify(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Identify) && Intrinsics.a(this.f37194c, ((Identify) obj).f37194c);
        }

        @NotNull
        public final String getIdentifier() {
            return this.f37194c;
        }

        public int hashCode() {
            return this.f37194c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Identify(identifier=" + this.f37194c + ')';
        }

        public Identify(@NotNull JsonValue jsonValue) {
            this(jsonValue.requireString());
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$AssociateChannel;", "Lcom/urbanairship/contacts/ContactOperation;", "", "component1", "Lcom/urbanairship/contacts/ChannelType;", "component2", "channelId", "channelType", "copy", "toString", "", "hashCode", "", "other", "", "equals", "c", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "d", "Lcom/urbanairship/contacts/ChannelType;", "getChannelType", "()Lcom/urbanairship/contacts/ChannelType;", "<init>", "(Ljava/lang/String;Lcom/urbanairship/contacts/ChannelType;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class AssociateChannel extends ContactOperation {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f37192c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final ChannelType f37193d;

        public AssociateChannel(@NotNull String str, @NotNull ChannelType channelType) {
            super(Type.ASSOCIATE_CHANNEL, JsonExtensionsKt.jsonMapOf(y.a("CHANNEL_ID", str), y.a("CHANNEL_TYPE", channelType.name())).toJsonValue(), (DefaultConstructorMarker) null);
            this.f37192c = str;
            this.f37193d = channelType;
        }

        public static /* synthetic */ AssociateChannel copy$default(AssociateChannel associateChannel, String str, ChannelType channelType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = associateChannel.f37192c;
            }
            if ((i10 & 2) != 0) {
                channelType = associateChannel.f37193d;
            }
            return associateChannel.copy(str, channelType);
        }

        @NotNull
        public final String component1() {
            return this.f37192c;
        }

        @NotNull
        public final ChannelType component2() {
            return this.f37193d;
        }

        @NotNull
        public final AssociateChannel copy(@NotNull String str, @NotNull ChannelType channelType) {
            return new AssociateChannel(str, channelType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AssociateChannel)) {
                return false;
            }
            AssociateChannel associateChannel = (AssociateChannel) obj;
            return Intrinsics.a(this.f37192c, associateChannel.f37192c) && this.f37193d == associateChannel.f37193d;
        }

        @NotNull
        public final String getChannelId() {
            return this.f37192c;
        }

        @NotNull
        public final ChannelType getChannelType() {
            return this.f37193d;
        }

        public int hashCode() {
            return (this.f37192c.hashCode() * 31) + this.f37193d.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssociateChannel(channelId=" + this.f37192c + ", channelType=" + this.f37193d + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public AssociateChannel(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r17) {
            /*
                r16 = this;
                r1 = r17
                java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.String r3 = "CHANNEL_ID"
                com.urbanairship.json.JsonValue r4 = r1.get(r3)
                java.lang.String r5 = "Missing required field: '"
                if (r4 == 0) goto L_0x0245
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r2)
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r11 = 0
                r13 = 0
                r15 = 0
                java.lang.String r6 = "null cannot be cast to non-null type kotlin.String"
                if (r8 == 0) goto L_0x0037
                java.lang.String r3 = r4.optString()
                if (r3 == 0) goto L_0x0031
                goto L_0x00dd
            L_0x0031:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r6)
                throw r0
            L_0x0037:
                java.lang.Class r8 = java.lang.Boolean.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x004f
                boolean r3 = r4.getBoolean(r15)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x004f:
                java.lang.Class r8 = java.lang.Long.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0067
                long r3 = r4.getLong(r13)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0067:
                java.lang.Class r8 = java.lang.Double.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x007e
                double r3 = r4.getDouble(r11)
                java.lang.Double r3 = java.lang.Double.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x007e:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r0)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0093
                int r3 = r4.getInt(r15)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0093:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00ae
                com.urbanairship.json.JsonList r3 = r4.optList()
                if (r3 == 0) goto L_0x00a8
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00a8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r6)
                throw r0
            L_0x00ae:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00c9
                com.urbanairship.json.JsonMap r3 = r4.optMap()
                if (r3 == 0) goto L_0x00c3
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00c3:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r6)
                throw r0
            L_0x00c9:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r7 == 0) goto L_0x021f
                com.urbanairship.json.JsonValue r3 = r4.toJsonValue()
                if (r3 == 0) goto L_0x0217
                java.lang.String r3 = (java.lang.String) r3
            L_0x00dd:
                java.lang.String r4 = "CHANNEL_TYPE"
                com.urbanairship.json.JsonValue r7 = r1.get(r4)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r7 == 0) goto L_0x01df
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ IllegalArgumentException -> 0x01fd }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r5, r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r8 == 0) goto L_0x0101
                java.lang.String r0 = r7.optString()     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x00fb
                goto L_0x01a7
            L_0x00fb:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ IllegalArgumentException -> 0x01fd }
                r0.<init>(r6)     // Catch:{ IllegalArgumentException -> 0x01fd }
                throw r0     // Catch:{ IllegalArgumentException -> 0x01fd }
            L_0x0101:
                java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch:{ IllegalArgumentException -> 0x01fd }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r5, r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r8 == 0) goto L_0x0119
                boolean r0 = r7.getBoolean(r15)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
                goto L_0x01a7
            L_0x0119:
                java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ IllegalArgumentException -> 0x01fd }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r5, r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r8 == 0) goto L_0x0131
                long r4 = r7.getLong(r13)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.Long r0 = java.lang.Long.valueOf(r4)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
                goto L_0x01a7
            L_0x0131:
                java.lang.Class r8 = java.lang.Double.TYPE     // Catch:{ IllegalArgumentException -> 0x01fd }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r5, r8)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r8 == 0) goto L_0x0148
                double r4 = r7.getDouble(r11)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.Double r0 = java.lang.Double.valueOf(r4)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
                goto L_0x01a7
            L_0x0148:
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x015d
                int r0 = r7.getInt(r15)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
                goto L_0x01a7
            L_0x015d:
                java.lang.Class<com.urbanairship.json.JsonList> r0 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x0178
                com.urbanairship.json.JsonList r0 = r7.optList()     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x0172
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
                goto L_0x01a7
            L_0x0172:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ IllegalArgumentException -> 0x01fd }
                r0.<init>(r6)     // Catch:{ IllegalArgumentException -> 0x01fd }
                throw r0     // Catch:{ IllegalArgumentException -> 0x01fd }
            L_0x0178:
                java.lang.Class<com.urbanairship.json.JsonMap> r0 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x0193
                com.urbanairship.json.JsonMap r0 = r7.optMap()     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x018d
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
                goto L_0x01a7
            L_0x018d:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ IllegalArgumentException -> 0x01fd }
                r0.<init>(r6)     // Catch:{ IllegalArgumentException -> 0x01fd }
                throw r0     // Catch:{ IllegalArgumentException -> 0x01fd }
            L_0x0193:
                java.lang.Class<com.urbanairship.json.JsonValue> r0 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x01b9
                com.urbanairship.json.JsonValue r0 = r7.toJsonValue()     // Catch:{ IllegalArgumentException -> 0x01fd }
                if (r0 == 0) goto L_0x01b1
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalArgumentException -> 0x01fd }
            L_0x01a7:
                com.urbanairship.contacts.ChannelType r0 = com.urbanairship.contacts.ChannelType.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x01fd }
                r7 = r16
                r7.<init>(r3, r0)
                return
            L_0x01b1:
                r7 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ IllegalArgumentException -> 0x01fb }
                r0.<init>(r6)     // Catch:{ IllegalArgumentException -> 0x01fb }
                throw r0     // Catch:{ IllegalArgumentException -> 0x01fb }
            L_0x01b9:
                r7 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ IllegalArgumentException -> 0x01fb }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x01fb }
                r3.<init>()     // Catch:{ IllegalArgumentException -> 0x01fb }
                r3.append(r10)     // Catch:{ IllegalArgumentException -> 0x01fb }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ IllegalArgumentException -> 0x01fb }
                r3.append(r2)     // Catch:{ IllegalArgumentException -> 0x01fb }
                r3.append(r9)     // Catch:{ IllegalArgumentException -> 0x01fb }
                r3.append(r4)     // Catch:{ IllegalArgumentException -> 0x01fb }
                r2 = 39
                r3.append(r2)     // Catch:{ IllegalArgumentException -> 0x01fb }
                java.lang.String r2 = r3.toString()     // Catch:{ IllegalArgumentException -> 0x01fb }
                r0.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x01fb }
                throw r0     // Catch:{ IllegalArgumentException -> 0x01fb }
            L_0x01df:
                r7 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ IllegalArgumentException -> 0x01fb }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x01fb }
                r2.<init>()     // Catch:{ IllegalArgumentException -> 0x01fb }
                r2.append(r5)     // Catch:{ IllegalArgumentException -> 0x01fb }
                r2.append(r4)     // Catch:{ IllegalArgumentException -> 0x01fb }
                r3 = 39
                r2.append(r3)     // Catch:{ IllegalArgumentException -> 0x01fb }
                java.lang.String r2 = r2.toString()     // Catch:{ IllegalArgumentException -> 0x01fb }
                r0.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x01fb }
                throw r0     // Catch:{ IllegalArgumentException -> 0x01fb }
            L_0x01fb:
                r0 = move-exception
                goto L_0x0200
            L_0x01fd:
                r0 = move-exception
                r7 = r16
            L_0x0200:
                com.urbanairship.json.JsonException r2 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Invalid channel type "
                r3.append(r4)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                r2.<init>(r1, r0)
                throw r2
            L_0x0217:
                r7 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r6)
                throw r0
            L_0x021f:
                r7 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r10)
                java.lang.String r2 = r2.getSimpleName()
                r1.append(r2)
                r1.append(r9)
                r1.append(r3)
                r2 = 39
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L_0x0245:
                r7 = r16
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r5)
                r1.append(r3)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactOperation.AssociateChannel.<init>(com.urbanairship.json.JsonMap):void");
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$RegisterEmail;", "Lcom/urbanairship/contacts/ContactOperation;", "", "component1", "Lcom/urbanairship/contacts/EmailRegistrationOptions;", "component2", "emailAddress", "options", "copy", "toString", "", "hashCode", "", "other", "", "equals", "c", "Ljava/lang/String;", "getEmailAddress", "()Ljava/lang/String;", "d", "Lcom/urbanairship/contacts/EmailRegistrationOptions;", "getOptions", "()Lcom/urbanairship/contacts/EmailRegistrationOptions;", "<init>", "(Ljava/lang/String;Lcom/urbanairship/contacts/EmailRegistrationOptions;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class RegisterEmail extends ContactOperation {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f37195c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final EmailRegistrationOptions f37196d;

        public RegisterEmail(@NotNull String str, @NotNull EmailRegistrationOptions emailRegistrationOptions) {
            super(Type.REGISTER_EMAIL, JsonExtensionsKt.jsonMapOf(y.a("EMAIL_ADDRESS", str), y.a(FirebasePerformance.HttpMethod.OPTIONS, emailRegistrationOptions)).toJsonValue(), (DefaultConstructorMarker) null);
            this.f37195c = str;
            this.f37196d = emailRegistrationOptions;
        }

        public static /* synthetic */ RegisterEmail copy$default(RegisterEmail registerEmail, String str, EmailRegistrationOptions emailRegistrationOptions, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = registerEmail.f37195c;
            }
            if ((i10 & 2) != 0) {
                emailRegistrationOptions = registerEmail.f37196d;
            }
            return registerEmail.copy(str, emailRegistrationOptions);
        }

        @NotNull
        public final String component1() {
            return this.f37195c;
        }

        @NotNull
        public final EmailRegistrationOptions component2() {
            return this.f37196d;
        }

        @NotNull
        public final RegisterEmail copy(@NotNull String str, @NotNull EmailRegistrationOptions emailRegistrationOptions) {
            return new RegisterEmail(str, emailRegistrationOptions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RegisterEmail)) {
                return false;
            }
            RegisterEmail registerEmail = (RegisterEmail) obj;
            return Intrinsics.a(this.f37195c, registerEmail.f37195c) && Intrinsics.a(this.f37196d, registerEmail.f37196d);
        }

        @NotNull
        public final String getEmailAddress() {
            return this.f37195c;
        }

        @NotNull
        public final EmailRegistrationOptions getOptions() {
            return this.f37196d;
        }

        public int hashCode() {
            return (this.f37195c.hashCode() * 31) + this.f37196d.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegisterEmail(emailAddress=" + this.f37195c + ", options=" + this.f37196d + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public RegisterEmail(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r17) {
            /*
                r16 = this;
                r0 = r17
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.String r3 = "EMAIL_ADDRESS"
                com.urbanairship.json.JsonValue r4 = r0.get(r3)
                java.lang.String r5 = "Missing required field: '"
                if (r4 == 0) goto L_0x022f
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r2)
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r11 = 0
                r13 = 0
                java.lang.String r15 = "null cannot be cast to non-null type kotlin.String"
                r6 = 0
                if (r8 == 0) goto L_0x0037
                java.lang.String r3 = r4.optString()
                if (r3 == 0) goto L_0x0031
                goto L_0x00dd
            L_0x0031:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0037:
                java.lang.Class r8 = java.lang.Boolean.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x004f
                boolean r3 = r4.getBoolean(r6)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x004f:
                java.lang.Class r8 = java.lang.Long.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0067
                long r3 = r4.getLong(r13)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0067:
                java.lang.Class r8 = java.lang.Double.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x007e
                double r3 = r4.getDouble(r11)
                java.lang.Double r3 = java.lang.Double.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x007e:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r1)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0093
                int r3 = r4.getInt(r6)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0093:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00ae
                com.urbanairship.json.JsonList r3 = r4.optList()
                if (r3 == 0) goto L_0x00a8
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00a8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00ae:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00c9
                com.urbanairship.json.JsonMap r3 = r4.optMap()
                if (r3 == 0) goto L_0x00c3
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00c3:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00c9:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r7 == 0) goto L_0x0209
                com.urbanairship.json.JsonValue r3 = r4.toJsonValue()
                if (r3 == 0) goto L_0x0201
                java.lang.String r3 = (java.lang.String) r3
            L_0x00dd:
                java.lang.String r4 = "OPTIONS"
                com.urbanairship.json.JsonValue r0 = r0.get(r4)
                if (r0 == 0) goto L_0x01e5
                java.lang.Class<com.urbanairship.json.JsonValue> r5 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                java.lang.String r7 = "null cannot be cast to non-null type com.urbanairship.json.JsonValue"
                if (r2 == 0) goto L_0x0107
                java.lang.String r0 = r0.optString()
                if (r0 == 0) goto L_0x0101
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0101:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x0107:
                java.lang.Class r2 = java.lang.Boolean.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x011f
                boolean r0 = r0.getBoolean(r6)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x011f:
                java.lang.Class r2 = java.lang.Long.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x0137
                long r0 = r0.getLong(r13)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0137:
                java.lang.Class r2 = java.lang.Double.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x014e
                double r0 = r0.getDouble(r11)
                java.lang.Double r0 = java.lang.Double.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x014e:
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x0163
                int r0 = r0.getInt(r6)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0163:
                java.lang.Class<com.urbanairship.json.JsonList> r1 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x017e
                com.urbanairship.json.JsonList r0 = r0.optList()
                if (r0 == 0) goto L_0x0178
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0178:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x017e:
                java.lang.Class<com.urbanairship.json.JsonMap> r1 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x0199
                com.urbanairship.json.JsonMap r0 = r0.optMap()
                if (r0 == 0) goto L_0x0193
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0193:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x0199:
                java.lang.Class<com.urbanairship.json.JsonValue> r1 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x01bd
                com.urbanairship.json.JsonValue r0 = r0.toJsonValue()
                if (r0 == 0) goto L_0x01b5
            L_0x01ab:
                com.urbanairship.contacts.EmailRegistrationOptions r0 = com.urbanairship.contacts.EmailRegistrationOptions.a(r0)
                r1 = r16
                r1.<init>(r3, r0)
                return
            L_0x01b5:
                r1 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x01bd:
                r1 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r10)
                java.lang.Class<com.urbanairship.json.JsonValue> r3 = com.urbanairship.json.JsonValue.class
                java.lang.String r3 = r3.getSimpleName()
                r2.append(r3)
                r2.append(r9)
                r2.append(r4)
                r3 = 39
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x01e5:
                r1 = r16
                r3 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                r2.append(r4)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x0201:
                r1 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0209:
                r1 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r10)
                java.lang.String r2 = r2.getSimpleName()
                r4.append(r2)
                r4.append(r9)
                r4.append(r3)
                r2 = 39
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            L_0x022f:
                r1 = r16
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r5)
                r4.append(r3)
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactOperation.RegisterEmail.<init>(com.urbanairship.json.JsonMap):void");
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$RegisterOpen;", "Lcom/urbanairship/contacts/ContactOperation;", "", "component1", "Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;", "component2", "address", "options", "copy", "toString", "", "hashCode", "", "other", "", "equals", "c", "Ljava/lang/String;", "getAddress", "()Ljava/lang/String;", "d", "Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;", "getOptions", "()Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;", "<init>", "(Ljava/lang/String;Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class RegisterOpen extends ContactOperation {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f37197c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final OpenChannelRegistrationOptions f37198d;

        public RegisterOpen(@NotNull String str, @NotNull OpenChannelRegistrationOptions openChannelRegistrationOptions) {
            super(Type.REGISTER_EMAIL, JsonExtensionsKt.jsonMapOf(y.a("ADDRESS", str), y.a(FirebasePerformance.HttpMethod.OPTIONS, openChannelRegistrationOptions)).toJsonValue(), (DefaultConstructorMarker) null);
            this.f37197c = str;
            this.f37198d = openChannelRegistrationOptions;
        }

        public static /* synthetic */ RegisterOpen copy$default(RegisterOpen registerOpen, String str, OpenChannelRegistrationOptions openChannelRegistrationOptions, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = registerOpen.f37197c;
            }
            if ((i10 & 2) != 0) {
                openChannelRegistrationOptions = registerOpen.f37198d;
            }
            return registerOpen.copy(str, openChannelRegistrationOptions);
        }

        @NotNull
        public final String component1() {
            return this.f37197c;
        }

        @NotNull
        public final OpenChannelRegistrationOptions component2() {
            return this.f37198d;
        }

        @NotNull
        public final RegisterOpen copy(@NotNull String str, @NotNull OpenChannelRegistrationOptions openChannelRegistrationOptions) {
            return new RegisterOpen(str, openChannelRegistrationOptions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RegisterOpen)) {
                return false;
            }
            RegisterOpen registerOpen = (RegisterOpen) obj;
            return Intrinsics.a(this.f37197c, registerOpen.f37197c) && Intrinsics.a(this.f37198d, registerOpen.f37198d);
        }

        @NotNull
        public final String getAddress() {
            return this.f37197c;
        }

        @NotNull
        public final OpenChannelRegistrationOptions getOptions() {
            return this.f37198d;
        }

        public int hashCode() {
            return (this.f37197c.hashCode() * 31) + this.f37198d.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegisterOpen(address=" + this.f37197c + ", options=" + this.f37198d + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public RegisterOpen(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r17) {
            /*
                r16 = this;
                r0 = r17
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.String r3 = "MSISDN"
                com.urbanairship.json.JsonValue r4 = r0.get(r3)
                java.lang.String r5 = "Missing required field: '"
                if (r4 == 0) goto L_0x022f
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r2)
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r11 = 0
                r13 = 0
                java.lang.String r15 = "null cannot be cast to non-null type kotlin.String"
                r6 = 0
                if (r8 == 0) goto L_0x0037
                java.lang.String r3 = r4.optString()
                if (r3 == 0) goto L_0x0031
                goto L_0x00dd
            L_0x0031:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0037:
                java.lang.Class r8 = java.lang.Boolean.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x004f
                boolean r3 = r4.getBoolean(r6)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x004f:
                java.lang.Class r8 = java.lang.Long.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0067
                long r3 = r4.getLong(r13)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0067:
                java.lang.Class r8 = java.lang.Double.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x007e
                double r3 = r4.getDouble(r11)
                java.lang.Double r3 = java.lang.Double.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x007e:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r1)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0093
                int r3 = r4.getInt(r6)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0093:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00ae
                com.urbanairship.json.JsonList r3 = r4.optList()
                if (r3 == 0) goto L_0x00a8
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00a8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00ae:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00c9
                com.urbanairship.json.JsonMap r3 = r4.optMap()
                if (r3 == 0) goto L_0x00c3
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00c3:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00c9:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r7 == 0) goto L_0x0209
                com.urbanairship.json.JsonValue r3 = r4.toJsonValue()
                if (r3 == 0) goto L_0x0201
                java.lang.String r3 = (java.lang.String) r3
            L_0x00dd:
                java.lang.String r4 = "OPTIONS"
                com.urbanairship.json.JsonValue r0 = r0.get(r4)
                if (r0 == 0) goto L_0x01e5
                java.lang.Class<com.urbanairship.json.JsonValue> r5 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                java.lang.String r7 = "null cannot be cast to non-null type com.urbanairship.json.JsonValue"
                if (r2 == 0) goto L_0x0107
                java.lang.String r0 = r0.optString()
                if (r0 == 0) goto L_0x0101
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0101:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x0107:
                java.lang.Class r2 = java.lang.Boolean.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x011f
                boolean r0 = r0.getBoolean(r6)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x011f:
                java.lang.Class r2 = java.lang.Long.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x0137
                long r0 = r0.getLong(r13)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0137:
                java.lang.Class r2 = java.lang.Double.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x014e
                double r0 = r0.getDouble(r11)
                java.lang.Double r0 = java.lang.Double.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x014e:
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x0163
                int r0 = r0.getInt(r6)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0163:
                java.lang.Class<com.urbanairship.json.JsonList> r1 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x017e
                com.urbanairship.json.JsonList r0 = r0.optList()
                if (r0 == 0) goto L_0x0178
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0178:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x017e:
                java.lang.Class<com.urbanairship.json.JsonMap> r1 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x0199
                com.urbanairship.json.JsonMap r0 = r0.optMap()
                if (r0 == 0) goto L_0x0193
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0193:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x0199:
                java.lang.Class<com.urbanairship.json.JsonValue> r1 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x01bd
                com.urbanairship.json.JsonValue r0 = r0.toJsonValue()
                if (r0 == 0) goto L_0x01b5
            L_0x01ab:
                com.urbanairship.contacts.OpenChannelRegistrationOptions r0 = com.urbanairship.contacts.OpenChannelRegistrationOptions.a(r0)
                r1 = r16
                r1.<init>(r3, r0)
                return
            L_0x01b5:
                r1 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x01bd:
                r1 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r10)
                java.lang.Class<com.urbanairship.json.JsonValue> r3 = com.urbanairship.json.JsonValue.class
                java.lang.String r3 = r3.getSimpleName()
                r2.append(r3)
                r2.append(r9)
                r2.append(r4)
                r3 = 39
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x01e5:
                r1 = r16
                r3 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                r2.append(r4)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x0201:
                r1 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0209:
                r1 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r10)
                java.lang.String r2 = r2.getSimpleName()
                r4.append(r2)
                r4.append(r9)
                r4.append(r3)
                r2 = 39
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            L_0x022f:
                r1 = r16
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r5)
                r4.append(r3)
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactOperation.RegisterOpen.<init>(com.urbanairship.json.JsonMap):void");
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/contacts/ContactOperation$RegisterSms;", "Lcom/urbanairship/contacts/ContactOperation;", "", "component1", "Lcom/urbanairship/contacts/SmsRegistrationOptions;", "component2", "msisdn", "options", "copy", "toString", "", "hashCode", "", "other", "", "equals", "c", "Ljava/lang/String;", "getMsisdn", "()Ljava/lang/String;", "d", "Lcom/urbanairship/contacts/SmsRegistrationOptions;", "getOptions", "()Lcom/urbanairship/contacts/SmsRegistrationOptions;", "<init>", "(Ljava/lang/String;Lcom/urbanairship/contacts/SmsRegistrationOptions;)V", "Lcom/urbanairship/json/JsonMap;", "json", "(Lcom/urbanairship/json/JsonMap;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class RegisterSms extends ContactOperation {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f37199c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final SmsRegistrationOptions f37200d;

        public RegisterSms(@NotNull String str, @NotNull SmsRegistrationOptions smsRegistrationOptions) {
            super(Type.REGISTER_SMS, JsonExtensionsKt.jsonMapOf(y.a("MSISDN", str), y.a(FirebasePerformance.HttpMethod.OPTIONS, smsRegistrationOptions)).toJsonValue(), (DefaultConstructorMarker) null);
            this.f37199c = str;
            this.f37200d = smsRegistrationOptions;
        }

        public static /* synthetic */ RegisterSms copy$default(RegisterSms registerSms, String str, SmsRegistrationOptions smsRegistrationOptions, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = registerSms.f37199c;
            }
            if ((i10 & 2) != 0) {
                smsRegistrationOptions = registerSms.f37200d;
            }
            return registerSms.copy(str, smsRegistrationOptions);
        }

        @NotNull
        public final String component1() {
            return this.f37199c;
        }

        @NotNull
        public final SmsRegistrationOptions component2() {
            return this.f37200d;
        }

        @NotNull
        public final RegisterSms copy(@NotNull String str, @NotNull SmsRegistrationOptions smsRegistrationOptions) {
            return new RegisterSms(str, smsRegistrationOptions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RegisterSms)) {
                return false;
            }
            RegisterSms registerSms = (RegisterSms) obj;
            return Intrinsics.a(this.f37199c, registerSms.f37199c) && Intrinsics.a(this.f37200d, registerSms.f37200d);
        }

        @NotNull
        public final String getMsisdn() {
            return this.f37199c;
        }

        @NotNull
        public final SmsRegistrationOptions getOptions() {
            return this.f37200d;
        }

        public int hashCode() {
            return (this.f37199c.hashCode() * 31) + this.f37200d.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegisterSms(msisdn=" + this.f37199c + ", options=" + this.f37200d + ')';
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public RegisterSms(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r17) {
            /*
                r16 = this;
                r0 = r17
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.String r3 = "MSISDN"
                com.urbanairship.json.JsonValue r4 = r0.get(r3)
                java.lang.String r5 = "Missing required field: '"
                if (r4 == 0) goto L_0x022f
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r2)
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r11 = 0
                r13 = 0
                java.lang.String r15 = "null cannot be cast to non-null type kotlin.String"
                r6 = 0
                if (r8 == 0) goto L_0x0037
                java.lang.String r3 = r4.optString()
                if (r3 == 0) goto L_0x0031
                goto L_0x00dd
            L_0x0031:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0037:
                java.lang.Class r8 = java.lang.Boolean.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x004f
                boolean r3 = r4.getBoolean(r6)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x004f:
                java.lang.Class r8 = java.lang.Long.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0067
                long r3 = r4.getLong(r13)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0067:
                java.lang.Class r8 = java.lang.Double.TYPE
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x007e
                double r3 = r4.getDouble(r11)
                java.lang.Double r3 = java.lang.Double.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x007e:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r1)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x0093
                int r3 = r4.getInt(r6)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x0093:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00ae
                com.urbanairship.json.JsonList r3 = r4.optList()
                if (r3 == 0) goto L_0x00a8
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00a8:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00ae:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r8 == 0) goto L_0x00c9
                com.urbanairship.json.JsonMap r3 = r4.optMap()
                if (r3 == 0) goto L_0x00c3
                java.lang.String r3 = (java.lang.String) r3
                goto L_0x00dd
            L_0x00c3:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x00c9:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
                if (r7 == 0) goto L_0x0209
                com.urbanairship.json.JsonValue r3 = r4.toJsonValue()
                if (r3 == 0) goto L_0x0201
                java.lang.String r3 = (java.lang.String) r3
            L_0x00dd:
                java.lang.String r4 = "OPTIONS"
                com.urbanairship.json.JsonValue r0 = r0.get(r4)
                if (r0 == 0) goto L_0x01e5
                java.lang.Class<com.urbanairship.json.JsonValue> r5 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                java.lang.String r7 = "null cannot be cast to non-null type com.urbanairship.json.JsonValue"
                if (r2 == 0) goto L_0x0107
                java.lang.String r0 = r0.optString()
                if (r0 == 0) goto L_0x0101
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0101:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x0107:
                java.lang.Class r2 = java.lang.Boolean.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x011f
                boolean r0 = r0.getBoolean(r6)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x011f:
                java.lang.Class r2 = java.lang.Long.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x0137
                long r0 = r0.getLong(r13)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0137:
                java.lang.Class r2 = java.lang.Double.TYPE
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r5, r2)
                if (r2 == 0) goto L_0x014e
                double r0 = r0.getDouble(r11)
                java.lang.Double r0 = java.lang.Double.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x014e:
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x0163
                int r0 = r0.getInt(r6)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0163:
                java.lang.Class<com.urbanairship.json.JsonList> r1 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x017e
                com.urbanairship.json.JsonList r0 = r0.optList()
                if (r0 == 0) goto L_0x0178
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0178:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x017e:
                java.lang.Class<com.urbanairship.json.JsonMap> r1 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x0199
                com.urbanairship.json.JsonMap r0 = r0.optMap()
                if (r0 == 0) goto L_0x0193
                com.urbanairship.json.JsonValue r0 = (com.urbanairship.json.JsonValue) r0
                goto L_0x01ab
            L_0x0193:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x0199:
                java.lang.Class<com.urbanairship.json.JsonValue> r1 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
                if (r1 == 0) goto L_0x01bd
                com.urbanairship.json.JsonValue r0 = r0.toJsonValue()
                if (r0 == 0) goto L_0x01b5
            L_0x01ab:
                com.urbanairship.contacts.SmsRegistrationOptions r0 = com.urbanairship.contacts.SmsRegistrationOptions.a(r0)
                r1 = r16
                r1.<init>(r3, r0)
                return
            L_0x01b5:
                r1 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r7)
                throw r0
            L_0x01bd:
                r1 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r10)
                java.lang.Class<com.urbanairship.json.JsonValue> r3 = com.urbanairship.json.JsonValue.class
                java.lang.String r3 = r3.getSimpleName()
                r2.append(r3)
                r2.append(r9)
                r2.append(r4)
                r3 = 39
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x01e5:
                r1 = r16
                r3 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                r2.append(r4)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L_0x0201:
                r1 = r16
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>(r15)
                throw r0
            L_0x0209:
                r1 = r16
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r10)
                java.lang.String r2 = r2.getSimpleName()
                r4.append(r2)
                r4.append(r9)
                r4.append(r3)
                r2 = 39
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            L_0x022f:
                r1 = r16
                r2 = 39
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r5)
                r4.append(r3)
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r0.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.ContactOperation.RegisterSms.<init>(com.urbanairship.json.JsonMap):void");
        }
    }
}
