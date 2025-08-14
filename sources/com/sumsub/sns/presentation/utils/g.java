package com.sumsub.sns.presentation.utils;

import com.sumsub.sns.core.data.model.FieldName;
import com.sumsub.sns.core.data.model.g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/model/g;", "Lcom/sumsub/sns/core/data/model/FieldName;", "field", "", "a", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class g {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f36175a;

        static {
            int[] iArr = new int[FieldName.values().length];
            iArr[FieldName.firstName.ordinal()] = 1;
            iArr[FieldName.lastName.ordinal()] = 2;
            iArr[FieldName.middleName.ordinal()] = 3;
            iArr[FieldName.tin.ordinal()] = 4;
            iArr[FieldName.phone.ordinal()] = 5;
            iArr[FieldName.countryOfBirth.ordinal()] = 6;
            iArr[FieldName.stateOfBirth.ordinal()] = 7;
            iArr[FieldName.placeOfBirth.ordinal()] = 8;
            iArr[FieldName.legalName.ordinal()] = 9;
            iArr[FieldName.gender.ordinal()] = 10;
            iArr[FieldName.nationality.ordinal()] = 11;
            iArr[FieldName.dob.ordinal()] = 12;
            iArr[FieldName.email.ordinal()] = 13;
            iArr[FieldName.buildingNumber.ordinal()] = 14;
            iArr[FieldName.flatNumber.ordinal()] = 15;
            iArr[FieldName.postCode.ordinal()] = 16;
            iArr[FieldName.state.ordinal()] = 17;
            iArr[FieldName.street.ordinal()] = 18;
            iArr[FieldName.subStreet.ordinal()] = 19;
            iArr[FieldName.town.ordinal()] = 20;
            f36175a = iArr;
        }
    }

    public static final String a(@NotNull com.sumsub.sns.core.data.model.g gVar, @NotNull FieldName fieldName) {
        List<Map<String, String>> n10;
        Map map;
        switch (a.f36175a[fieldName.ordinal()]) {
            case 1:
                g.a A = gVar.A();
                if (A != null) {
                    return A.r();
                }
                break;
            case 2:
                g.a A2 = gVar.A();
                if (A2 != null) {
                    return A2.t();
                }
                break;
            case 3:
                g.a A3 = gVar.A();
                if (A3 != null) {
                    return A3.v();
                }
                break;
            case 4:
                g.a A4 = gVar.A();
                if (A4 != null) {
                    return A4.z();
                }
                break;
            case 5:
                return gVar.E();
            case 6:
                g.a A5 = gVar.A();
                if (A5 != null) {
                    return A5.p();
                }
                break;
            case 7:
                g.a A6 = gVar.A();
                if (A6 != null) {
                    return A6.y();
                }
                break;
            case 8:
                g.a A7 = gVar.A();
                if (A7 != null) {
                    return A7.x();
                }
                break;
            case 9:
                g.a A8 = gVar.A();
                if (A8 != null) {
                    return A8.u();
                }
                break;
            case 10:
                g.a A9 = gVar.A();
                if (A9 != null) {
                    return A9.s();
                }
                break;
            case 11:
                g.a A10 = gVar.A();
                if (A10 != null) {
                    return A10.w();
                }
                break;
            case 12:
                g.a A11 = gVar.A();
                if (A11 != null) {
                    return A11.q();
                }
                break;
            case 13:
                return gVar.v();
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                g.a A12 = gVar.A();
                if (!(A12 == null || (n10 = A12.n()) == null || (map = (Map) z.j0(n10)) == null)) {
                    return (String) map.get(fieldName.getValue());
                }
        }
        return null;
    }
}
