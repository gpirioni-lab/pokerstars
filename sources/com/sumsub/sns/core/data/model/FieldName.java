package com.sumsub.sns.core.data.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.urbanairship.util.Attributes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b)\b\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006+"}, d2 = {"Lcom/sumsub/sns/core/data/model/FieldName;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "firstName", "lastName", "middleName", "email", "phone", "countryOfBirth", "stateOfBirth", "dob", "placeOfBirth", "legalName", "gender", "nationality", "country", "taxResidenceCountry", "street", "subStreet", "buildingNumber", "flatNumber", "town", "state", "postCode", "transactionAmount", "incomeSourceType", "investmentKnowledgeLevel", "annualIncome", "netWorth", "tin", "number", "issuedDate", "other", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j(with = a.C0544a.class)
public enum FieldName {
    firstName("firstName"),
    lastName("lastName"),
    middleName("middleName"),
    email("email"),
    phone("phone"),
    countryOfBirth("countryOfBirth"),
    stateOfBirth("stateOfBirth"),
    dob(WebComponentsConstants.DATE_OF_BIRTH),
    placeOfBirth("placeOfBirth"),
    legalName("legalName"),
    gender(Attributes.GENDER),
    nationality("nationality"),
    country(Attributes.COUNTRY),
    taxResidenceCountry("taxResidenceCountry"),
    street("street"),
    subStreet("subStreet"),
    buildingNumber("buildingNumber"),
    flatNumber("flatNumber"),
    town("town"),
    state(RemoteConfigConstants.ResponseFieldKey.STATE),
    postCode("postCode"),
    transactionAmount("transactionAmount"),
    incomeSourceType("incomeSourceType"),
    investmentKnowledgeLevel("investmentKnowledgeLevel"),
    annualIncome("annualIncome"),
    netWorth("netWorth"),
    tin("tin"),
    number("number"),
    issuedDate("issuedDate"),
    other("");
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private String value;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/data/model/FieldName$a;", "", "", "value", "Lcom/sumsub/sns/core/data/model/FieldName;", "a", "Lwn/c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/FieldName$a$a;", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/FieldName;", "Lyn/f;", "encoder", "value", "", "a", "Lyn/e;", "decoder", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.data.model.FieldName$a$a  reason: collision with other inner class name */
        public static final class C0544a implements c<FieldName> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0544a f33615a = null;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private static final f f33616b = null;

            static {
                f33615a = new C0544a();
                f33616b = h.a("FieldName", e.i.f43434a);
            }

            private C0544a() {
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull FieldName fieldName) {
                fVar.G(fieldName.getValue());
            }

            @NotNull
            public f getDescriptor() {
                return f33616b;
            }

            @NotNull
            /* renamed from: a */
            public FieldName deserialize(@NotNull yn.e eVar) {
                FieldName fieldName;
                String A = eVar.A();
                FieldName[] values = FieldName.values();
                int length = values.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        fieldName = null;
                        break;
                    }
                    fieldName = values[i10];
                    if (Intrinsics.a(fieldName.getValue(), A)) {
                        break;
                    }
                    i10++;
                }
                if (fieldName != null) {
                    return fieldName;
                }
                FieldName fieldName2 = FieldName.other;
                fieldName2.setValue(A);
                return fieldName2;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FieldName a(String str) {
            FieldName fieldName;
            FieldName[] values = FieldName.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    fieldName = null;
                    break;
                }
                fieldName = values[i10];
                if (Intrinsics.a(fieldName.getValue(), str)) {
                    break;
                }
                i10++;
            }
            if (fieldName == null) {
                fieldName = FieldName.other;
                if (str == null) {
                    str = "";
                }
                fieldName.setValue(str);
            }
            return fieldName;
        }

        @NotNull
        public final c<FieldName> serializer() {
            return C0544a.f33615a;
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private FieldName(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final void setValue(@NotNull String str) {
        this.value = str;
    }
}
