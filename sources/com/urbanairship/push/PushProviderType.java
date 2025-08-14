package com.urbanairship.push;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/urbanairship/push/PushProviderType;", "", "deliveryType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "ADM", "FCM", "HMS", "NONE", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum PushProviderType {
    ADM(PushProvider.ADM_DELIVERY_TYPE),
    FCM("fcm"),
    HMS(PushProvider.HMS_DELIVERY_TYPE),
    NONE((String) null);
    
    @NotNull
    public static final Companion Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, PushProviderType>> VALUES_BY_TYPE$delegate = null;
    /* access modifiers changed from: private */
    public final String deliveryType;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R)\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u00068BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/urbanairship/push/PushProviderType$Companion;", "", "Lcom/urbanairship/push/PushProvider;", "provider", "Lcom/urbanairship/push/PushProviderType;", "from", "", "", "VALUES_BY_TYPE$delegate", "Lsk/m;", "a", "()Ljava/util/Map;", "VALUES_BY_TYPE", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, PushProviderType> a() {
            return (Map) PushProviderType.VALUES_BY_TYPE$delegate.getValue();
        }

        @NotNull
        public final PushProviderType from(PushProvider pushProvider) {
            PushProviderType pushProviderType = a().get(pushProvider != null ? pushProvider.getDeliveryType() : null);
            return pushProviderType == null ? PushProviderType.NONE : pushProviderType;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/urbanairship/push/PushProviderType;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<Map<String, ? extends PushProviderType>> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f37558l = null;

        static {
            f37558l = new a();
        }

        a() {
            super(0);
        }

        @NotNull
        public final Map<String, PushProviderType> invoke() {
            PushProviderType[] values = PushProviderType.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(values.length), 16));
            for (PushProviderType pushProviderType : values) {
                linkedHashMap.put(pushProviderType.deliveryType, pushProviderType);
            }
            return linkedHashMap;
        }
    }

    static {
        Companion = new Companion((DefaultConstructorMarker) null);
        VALUES_BY_TYPE$delegate = o.a(a.f37558l);
    }

    private PushProviderType(String str) {
        this.deliveryType = str;
    }
}
