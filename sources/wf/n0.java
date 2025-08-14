package wf;

import com.pokerstars.mf.j4;
import com.pokerstars.mpsrv.MapUserDataUpdateToString;
import com.urbanairship.util.Attributes;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import le.k0;
import le.l0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import tf.y;
import we.a;

public final class n0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n0 f40665a = new n0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f40666b = r.m("firstName", "lastName", "dateOfBirth", "birthName", "placeOfBirth", Attributes.GENDER, "challengeQuestions", "fiscalCode", "birthPlace", "proofOfID");

    /* renamed from: c  reason: collision with root package name */
    private static Date f40667c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f40668d;

    private n0() {
    }

    private final MapUserDataUpdateToString d(l0 l0Var, String str) {
        return f(this, l0Var, q.e(str), false, 4, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.pokerstars.mpsrv.MapUserDataUpdateToString e(le.l0 r12, java.util.List<java.lang.String> r13, boolean r14) {
        /*
            r11 = this;
            com.pokerstars.mpsrv.MapUserDataUpdateToString r0 = new com.pokerstars.mpsrv.MapUserDataUpdateToString
            r0.<init>()
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.UserInfo r1 = r1.F2()
            java.util.Iterator r13 = r13.iterator()
        L_0x0011:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto L_0x0554
            java.lang.Object r2 = r13.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            java.lang.String r4 = "yyyy"
            java.lang.String r5 = "MM"
            java.lang.String r6 = "dd"
            r7 = 0
            switch(r3) {
                case -2131389338: goto L_0x0541;
                case -1473196299: goto L_0x0514;
                case -1459599807: goto L_0x04dd;
                case -1249512767: goto L_0x04aa;
                case -1209734166: goto L_0x0473;
                case -1147692044: goto L_0x0395;
                case -751372138: goto L_0x0285;
                case -386871910: goto L_0x023a;
                case -266548021: goto L_0x01eb;
                case 132835675: goto L_0x01b4;
                case 356736545: goto L_0x017d;
                case 839853098: goto L_0x011b;
                case 1155109768: goto L_0x0094;
                case 1737348747: goto L_0x007a;
                case 2034491812: goto L_0x002c;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x0011
        L_0x002c:
            java.lang.String r3 = "citizenship"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0035
            goto L_0x0011
        L_0x0035:
            if (r12 == 0) goto L_0x003c
            java.lang.String r2 = r12.l()
            goto L_0x003d
        L_0x003c:
            r2 = r7
        L_0x003d:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0054
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_Citizenship
            if (r12 == 0) goto L_0x004c
            java.lang.String r3 = r12.l()
            goto L_0x004d
        L_0x004c:
            r3 = r7
        L_0x004d:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x0054:
            if (r12 == 0) goto L_0x005b
            java.lang.String r2 = r12.L()
            goto L_0x005c
        L_0x005b:
            r2 = r7
        L_0x005c:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRLicenseConfigFeature r2 = com.pokerstars.mpsrv.PYRLicenseConfigFeature.PYRLCF_CNP
            boolean r2 = com.pokerstars.mpsrv.Configuration.hasLicenseConfigFeature(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_NationalDocument
            if (r12 == 0) goto L_0x0072
            java.lang.String r7 = r12.L()
        L_0x0072:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x007a:
            java.lang.String r3 = "mobileNumber"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0083
            goto L_0x0011
        L_0x0083:
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_MobilePhone
            if (r12 == 0) goto L_0x008b
            java.lang.String r7 = r12.J()
        L_0x008b:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x0094:
            java.lang.String r3 = "birthPlace"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x009e
            goto L_0x0011
        L_0x009e:
            com.pokerstars.mf.j4 r2 = com.pokerstars.mf.j4.f31247a
            boolean r2 = r2.W()
            if (r2 == 0) goto L_0x0011
            if (r1 == 0) goto L_0x00ad
            java.lang.String r2 = r1.getCountryOfBirth()
            goto L_0x00ae
        L_0x00ad:
            r2 = r7
        L_0x00ae:
            if (r12 == 0) goto L_0x00b5
            java.lang.String r3 = r12.n()
            goto L_0x00b6
        L_0x00b5:
            r3 = r7
        L_0x00b6:
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r2 != 0) goto L_0x00cd
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_CountryOfBirth
            if (r12 == 0) goto L_0x00c5
            java.lang.String r3 = r12.n()
            goto L_0x00c6
        L_0x00c5:
            r3 = r7
        L_0x00c6:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x00cd:
            if (r1 == 0) goto L_0x00d4
            java.lang.String r2 = r1.getStateOfBirth()
            goto L_0x00d5
        L_0x00d4:
            r2 = r7
        L_0x00d5:
            if (r12 == 0) goto L_0x00dc
            java.lang.String r3 = r12.X()
            goto L_0x00dd
        L_0x00dc:
            r3 = r7
        L_0x00dd:
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r2 != 0) goto L_0x00f4
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_RegionOfBirth
            if (r12 == 0) goto L_0x00ec
            java.lang.String r3 = r12.X()
            goto L_0x00ed
        L_0x00ec:
            r3 = r7
        L_0x00ed:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x00f4:
            if (r1 == 0) goto L_0x00fb
            java.lang.String r2 = r1.getCityOfBirth()
            goto L_0x00fc
        L_0x00fb:
            r2 = r7
        L_0x00fc:
            if (r12 == 0) goto L_0x0103
            java.lang.String r3 = r12.m()
            goto L_0x0104
        L_0x0103:
            r3 = r7
        L_0x0104:
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r2 != 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_CityOfBirth
            if (r12 == 0) goto L_0x0112
            java.lang.String r7 = r12.m()
        L_0x0112:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x011b:
            java.lang.String r3 = "challengeQuestions"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0125
            goto L_0x0011
        L_0x0125:
            com.pokerstars.mf.j4 r2 = com.pokerstars.mf.j4.f31247a
            boolean r2 = r2.L()
            if (r2 == 0) goto L_0x0011
            if (r12 == 0) goto L_0x0134
            java.lang.Long r2 = r12.i()
            goto L_0x0135
        L_0x0134:
            r2 = r7
        L_0x0135:
            if (r2 == 0) goto L_0x0155
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_ChallengeQuestion1Id
            java.lang.Long r3 = r12.i()
            if (r3 == 0) goto L_0x0144
            java.lang.String r3 = r3.toString()
            goto L_0x0145
        L_0x0144:
            r3 = r7
        L_0x0145:
            r0.put(r2, r3)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_ChallengeQuestion1Answer
            java.lang.String r3 = r12.h()
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x0155:
            if (r12 == 0) goto L_0x015c
            java.lang.Long r2 = r12.k()
            goto L_0x015d
        L_0x015c:
            r2 = r7
        L_0x015d:
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_ChallengeQuestion2Id
            java.lang.Long r3 = r12.k()
            if (r3 == 0) goto L_0x016b
            java.lang.String r7 = r3.toString()
        L_0x016b:
            r0.put(r2, r7)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_ChallengeQuestion2Answer
            java.lang.String r3 = r12.j()
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x017d:
            java.lang.String r3 = "placeOfBirth"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0187
            goto L_0x0011
        L_0x0187:
            if (r1 == 0) goto L_0x018e
            java.lang.String r2 = r1.getCityOfBirth()
            goto L_0x018f
        L_0x018e:
            r2 = r7
        L_0x018f:
            boolean r2 = we.p1.u(r2)
            if (r2 != 0) goto L_0x0011
            if (r12 == 0) goto L_0x019c
            java.lang.String r2 = r12.Q()
            goto L_0x019d
        L_0x019c:
            r2 = r7
        L_0x019d:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_PlaceOfBirth
            if (r12 == 0) goto L_0x01ab
            java.lang.String r7 = r12.Q()
        L_0x01ab:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x01b4:
            java.lang.String r3 = "firstName"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x01be
            goto L_0x0011
        L_0x01be:
            if (r1 == 0) goto L_0x01c5
            java.lang.String r2 = r1.getFirstName()
            goto L_0x01c6
        L_0x01c5:
            r2 = r7
        L_0x01c6:
            boolean r2 = we.p1.u(r2)
            if (r2 != 0) goto L_0x0011
            if (r12 == 0) goto L_0x01d3
            java.lang.String r2 = r12.D()
            goto L_0x01d4
        L_0x01d3:
            r2 = r7
        L_0x01d4:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_NameFirst
            if (r12 == 0) goto L_0x01e2
            java.lang.String r7 = r12.D()
        L_0x01e2:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x01eb:
            java.lang.String r3 = "fiscalCode"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x01f5
            goto L_0x0011
        L_0x01f5:
            com.pokerstars.mf.j4 r2 = com.pokerstars.mf.j4.f31247a
            boolean r2 = r2.Q()
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRLicenseConfigFeature r2 = com.pokerstars.mpsrv.PYRLicenseConfigFeature.PYRLCF_FiscalCode
            boolean r2 = com.pokerstars.mpsrv.Configuration.hasLicenseConfigFeature(r2)
            if (r12 == 0) goto L_0x020a
            java.lang.String r3 = r12.L()
            goto L_0x020b
        L_0x020a:
            r3 = r7
        L_0x020b:
            boolean r3 = we.p1.u(r3)
            if (r3 == 0) goto L_0x0011
            if (r1 == 0) goto L_0x0218
            java.lang.String r3 = r1.getNationalDocument()
            goto L_0x0219
        L_0x0218:
            r3 = r7
        L_0x0219:
            if (r12 == 0) goto L_0x0220
            java.lang.String r4 = r12.L()
            goto L_0x0221
        L_0x0220:
            r4 = r7
        L_0x0221:
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r4)
            if (r3 != 0) goto L_0x0011
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_NationalDocument
            if (r12 == 0) goto L_0x0231
            java.lang.String r7 = r12.L()
        L_0x0231:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x023a:
            java.lang.String r3 = "dateOfBirth"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0244
            goto L_0x0011
        L_0x0244:
            if (r12 == 0) goto L_0x024c
            java.util.Date r2 = r12.o()
            if (r2 != 0) goto L_0x024e
        L_0x024c:
            java.util.Date r2 = f40667c
        L_0x024e:
            if (r1 == 0) goto L_0x025a
            long r7 = r1.getDateOfBirth()
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0011
        L_0x025a:
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r3 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DateOfBirthDay
            java.lang.CharSequence r6 = android.text.format.DateFormat.format(r6, r2)
            java.lang.String r6 = we.p1.B(r6)
            r0.put(r3, r6)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r3 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DateOfBirthMonth
            java.lang.CharSequence r5 = android.text.format.DateFormat.format(r5, r2)
            java.lang.String r5 = we.p1.B(r5)
            r0.put(r3, r5)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r3 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DateOfBirthYear
            java.lang.CharSequence r2 = android.text.format.DateFormat.format(r4, r2)
            java.lang.String r2 = we.p1.B(r2)
            r0.put(r3, r2)
            goto L_0x0011
        L_0x0285:
            java.lang.String r3 = "proofOfID"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x028f
            goto L_0x0011
        L_0x028f:
            com.pokerstars.mf.j4 r2 = com.pokerstars.mf.j4.f31247a
            boolean r2 = r2.X()
            if (r2 == 0) goto L_0x0011
            if (r12 == 0) goto L_0x029e
            wf.i r2 = r12.A()
            goto L_0x029f
        L_0x029e:
            r2 = r7
        L_0x029f:
            if (r2 == 0) goto L_0x02ba
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentType
            wf.i r3 = r12.A()
            if (r3 == 0) goto L_0x02b6
            int r3 = r3.getPyrSwigValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r3 = r3.toString()
            goto L_0x02b7
        L_0x02b6:
            r3 = r7
        L_0x02b7:
            r0.put(r2, r3)
        L_0x02ba:
            if (r12 == 0) goto L_0x02c1
            java.lang.String r2 = r12.z()
            goto L_0x02c2
        L_0x02c1:
            r2 = r7
        L_0x02c2:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x02d9
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentNumber
            if (r12 == 0) goto L_0x02d1
            java.lang.String r3 = r12.z()
            goto L_0x02d2
        L_0x02d1:
            r3 = r7
        L_0x02d2:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x02d9:
            if (r12 == 0) goto L_0x02e0
            java.util.Date r2 = r12.G()
            goto L_0x02e1
        L_0x02e0:
            r2 = r7
        L_0x02e1:
            if (r2 == 0) goto L_0x0316
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentIssueDateDay
            java.util.Date r3 = r12.G()
            java.lang.CharSequence r3 = android.text.format.DateFormat.format(r6, r3)
            java.lang.String r3 = we.p1.B(r3)
            r0.put(r2, r3)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentIssueDateMonth
            java.util.Date r3 = r12.G()
            java.lang.CharSequence r3 = android.text.format.DateFormat.format(r5, r3)
            java.lang.String r3 = we.p1.B(r3)
            r0.put(r2, r3)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentIssueDateYear
            java.util.Date r3 = r12.G()
            java.lang.CharSequence r3 = android.text.format.DateFormat.format(r4, r3)
            java.lang.String r3 = we.p1.B(r3)
            r0.put(r2, r3)
        L_0x0316:
            if (r12 == 0) goto L_0x031d
            java.util.Date r2 = r12.C()
            goto L_0x031e
        L_0x031d:
            r2 = r7
        L_0x031e:
            if (r2 == 0) goto L_0x0353
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentExpiryDateDay
            java.util.Date r3 = r12.C()
            java.lang.CharSequence r3 = android.text.format.DateFormat.format(r6, r3)
            java.lang.String r3 = we.p1.B(r3)
            r0.put(r2, r3)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentExpiryDateMonth
            java.util.Date r3 = r12.C()
            java.lang.CharSequence r3 = android.text.format.DateFormat.format(r5, r3)
            java.lang.String r3 = we.p1.B(r3)
            r0.put(r2, r3)
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentExpiryDateYear
            java.util.Date r3 = r12.C()
            java.lang.CharSequence r3 = android.text.format.DateFormat.format(r4, r3)
            java.lang.String r3 = we.p1.B(r3)
            r0.put(r2, r3)
        L_0x0353:
            if (r12 == 0) goto L_0x035a
            java.lang.String r2 = r12.R()
            goto L_0x035b
        L_0x035a:
            r2 = r7
        L_0x035b:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0372
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentPlaceOfIssue
            if (r12 == 0) goto L_0x036a
            java.lang.String r3 = r12.R()
            goto L_0x036b
        L_0x036a:
            r3 = r7
        L_0x036b:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x0372:
            if (r12 == 0) goto L_0x0379
            wf.k r2 = r12.H()
            goto L_0x037a
        L_0x0379:
            r2 = r7
        L_0x037a:
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_DocumentIssuingAuthority
            wf.k r3 = r12.H()
            if (r3 == 0) goto L_0x0390
            int r3 = r3.getPyrSwigValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r7 = r3.toString()
        L_0x0390:
            r0.put(r2, r7)
            goto L_0x0011
        L_0x0395:
            java.lang.String r3 = "address"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x039f
            goto L_0x0011
        L_0x039f:
            if (r12 == 0) goto L_0x03a6
            java.lang.String r2 = r12.c()
            goto L_0x03a7
        L_0x03a6:
            r2 = r7
        L_0x03a7:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x03be
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_AddressLine1
            if (r12 == 0) goto L_0x03b6
            java.lang.String r3 = r12.c()
            goto L_0x03b7
        L_0x03b6:
            r3 = r7
        L_0x03b7:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x03be:
            if (r12 == 0) goto L_0x03c5
            java.lang.String r2 = r12.b0()
            goto L_0x03c6
        L_0x03c5:
            r2 = r7
        L_0x03c6:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x03dd
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_AddressStreetName
            if (r12 == 0) goto L_0x03d5
            java.lang.String r3 = r12.b0()
            goto L_0x03d6
        L_0x03d5:
            r3 = r7
        L_0x03d6:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x03dd:
            if (r12 == 0) goto L_0x03e4
            java.lang.String r2 = r12.F()
            goto L_0x03e5
        L_0x03e4:
            r2 = r7
        L_0x03e5:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x03fc
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_AddressHouseNumber
            if (r12 == 0) goto L_0x03f4
            java.lang.String r3 = r12.F()
            goto L_0x03f5
        L_0x03f4:
            r3 = r7
        L_0x03f5:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x03fc:
            if (r12 == 0) goto L_0x0403
            java.lang.String r2 = r12.c0()
            goto L_0x0404
        L_0x0403:
            r2 = r7
        L_0x0404:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0437
            if (r12 == 0) goto L_0x0411
            java.lang.String r2 = r12.c0()
            goto L_0x0412
        L_0x0411:
            r2 = r7
        L_0x0412:
            java.lang.String r2 = we.p1.C(r2)
            com.pokerstars.mf.j4 r3 = com.pokerstars.mf.j4.f31247a
            boolean r3 = r3.I()
            if (r3 == 0) goto L_0x0432
            we.a r3 = we.a.f28610a
            le.g r3 = r3.e(r2)
            if (r3 == 0) goto L_0x042b
            java.lang.String r4 = r3.a()
            goto L_0x042c
        L_0x042b:
            r4 = r7
        L_0x042c:
            if (r4 == 0) goto L_0x0432
            java.lang.String r2 = r3.a()
        L_0x0432:
            com.pokerstars.mpsrv.PYRUserDataUpdateType r3 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_AddressCity
            r0.put(r3, r2)
        L_0x0437:
            if (r12 == 0) goto L_0x043e
            java.lang.String r2 = r12.U()
            goto L_0x043f
        L_0x043e:
            r2 = r7
        L_0x043f:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0456
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_AddressZipCode
            if (r12 == 0) goto L_0x044e
            java.lang.String r3 = r12.U()
            goto L_0x044f
        L_0x044e:
            r3 = r7
        L_0x044f:
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
        L_0x0456:
            wf.n0 r2 = f40665a
            if (r12 == 0) goto L_0x045e
            java.lang.String r7 = r12.W()
        L_0x045e:
            java.lang.String r2 = r2.j(r7)
            boolean r3 = we.p1.u(r2)
            if (r3 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r3 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_AddressRegion
            java.lang.String r2 = we.p1.C(r2)
            r0.put(r3, r2)
            goto L_0x0011
        L_0x0473:
            java.lang.String r3 = "birthName"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x047d
            goto L_0x0011
        L_0x047d:
            if (r1 == 0) goto L_0x0484
            java.lang.String r2 = r1.getBirthName()
            goto L_0x0485
        L_0x0484:
            r2 = r7
        L_0x0485:
            boolean r2 = we.p1.u(r2)
            if (r2 != 0) goto L_0x0011
            if (r12 == 0) goto L_0x0492
            java.lang.String r2 = r12.f()
            goto L_0x0493
        L_0x0492:
            r2 = r7
        L_0x0493:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_BirthName
            if (r12 == 0) goto L_0x04a1
            java.lang.String r7 = r12.f()
        L_0x04a1:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x04aa:
            java.lang.String r3 = "gender"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x04b4
            goto L_0x0011
        L_0x04b4:
            if (r12 == 0) goto L_0x04bb
            java.lang.String r2 = r12.E()
            goto L_0x04bc
        L_0x04bb:
            r2 = r7
        L_0x04bc:
            if (r2 == 0) goto L_0x0011
            if (r1 == 0) goto L_0x04c4
            java.lang.String r7 = r1.getGender()
        L_0x04c4:
            java.lang.String r2 = r12.E()
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r7, r2)
            if (r2 != 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_Gender
            java.lang.String r3 = r12.E()
            java.lang.String r3 = we.p1.C(r3)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x04dd:
            java.lang.String r3 = "lastName"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x04e7
            goto L_0x0011
        L_0x04e7:
            if (r1 == 0) goto L_0x04ee
            java.lang.String r2 = r1.getLastName()
            goto L_0x04ef
        L_0x04ee:
            r2 = r7
        L_0x04ef:
            boolean r2 = we.p1.u(r2)
            if (r2 != 0) goto L_0x0011
            if (r12 == 0) goto L_0x04fc
            java.lang.String r2 = r12.I()
            goto L_0x04fd
        L_0x04fc:
            r2 = r7
        L_0x04fd:
            boolean r2 = we.p1.u(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_NameLast
            if (r12 == 0) goto L_0x050b
            java.lang.String r7 = r12.I()
        L_0x050b:
            java.lang.String r3 = we.p1.C(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x0514:
            java.lang.String r3 = "documentType"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x051e
            goto L_0x0011
        L_0x051e:
            com.pokerstars.mpsrv.PYRLicenseConfigFeature r2 = com.pokerstars.mpsrv.PYRLicenseConfigFeature.PYRLCF_NationalDocument
            boolean r2 = com.pokerstars.mpsrv.Configuration.hasLicenseConfigFeature(r2)
            if (r2 == 0) goto L_0x0011
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_NationalDocumentType
            if (r12 == 0) goto L_0x0538
            wf.b r3 = r12.M()
            if (r3 == 0) goto L_0x0538
            int r3 = r3.getPyrSwigValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
        L_0x0538:
            java.lang.String r3 = java.lang.String.valueOf(r7)
            r0.put(r2, r3)
            goto L_0x0011
        L_0x0541:
            java.lang.String r3 = "realMoneyCheck"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x054b
            goto L_0x0011
        L_0x054b:
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = com.pokerstars.mpsrv.PYRUserDataUpdateType.PYRUPD_RealMoneyCheck
            java.lang.String r3 = "true"
            r0.put(r2, r3)
            goto L_0x0011
        L_0x0554:
            java.util.Set r13 = r0.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x055c:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L_0x0580
            java.lang.Object r1 = r13.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.pokerstars.mpsrv.PYRUserDataUpdateType r2 = (com.pokerstars.mpsrv.PYRUserDataUpdateType) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.CharSequence r1 = kotlin.text.s.n1(r1)
            java.lang.String r1 = r1.toString()
            r0.put(r2, r1)
            goto L_0x055c
        L_0x0580:
            if (r14 == 0) goto L_0x05b4
            if (r12 == 0) goto L_0x05b4
            java.util.HashMap r12 = r12.Z()
            if (r12 == 0) goto L_0x05b4
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L_0x0592:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x05b4
            java.lang.Object r13 = r12.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.lang.Object r14 = r13.getKey()
            com.pokerstars.mpsrv.PYRUserDataUpdateType r14 = (com.pokerstars.mpsrv.PYRUserDataUpdateType) r14
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L_0x0592
            r0.remove((java.lang.Object) r14)
            goto L_0x0592
        L_0x05b4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.n0.e(le.l0, java.util.List, boolean):com.pokerstars.mpsrv.MapUserDataUpdateToString");
    }

    static /* synthetic */ MapUserDataUpdateToString f(n0 n0Var, l0 l0Var, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return n0Var.e(l0Var, list, z10);
    }

    private final String j(String str) {
        String a10;
        if (!j4.f31247a.t()) {
            return null;
        }
        a aVar = a.f28610a;
        if (str == null) {
            str = "";
        }
        k0 j10 = aVar.j(str);
        if (j10 == null || (a10 = j10.a()) == null) {
            return null;
        }
        return a10.toUpperCase(Locale.ROOT);
    }

    @NotNull
    public final MapUserDataUpdateToString a(l0 l0Var) {
        return d(l0Var, "address");
    }

    @NotNull
    public final MapUserDataUpdateToString b(l0 l0Var) {
        return e(l0Var, f40666b, j4.f31247a.a0());
    }

    @NotNull
    public final MapUserDataUpdateToString c(l0 l0Var) {
        return f(this, l0Var, r.m("dateOfBirth", "documentType"), false, 4, (Object) null);
    }

    @NotNull
    public final MapUserDataUpdateToString g(l0 l0Var) {
        return d(l0Var, "dateOfBirth");
    }

    @NotNull
    public final MapUserDataUpdateToString h(l0 l0Var) {
        return f(this, l0Var, r.m("firstName", "lastName", "dateOfBirth", Attributes.GENDER, "fiscalCode"), false, 4, (Object) null);
    }

    public final boolean i() {
        return f40668d;
    }

    @NotNull
    public final MapUserDataUpdateToString k(l0 l0Var) {
        return d(l0Var, "mobileNumber");
    }

    @NotNull
    public final MapUserDataUpdateToString l(l0 l0Var) {
        return d(l0Var, "proofOfID");
    }

    @NotNull
    public final MapUserDataUpdateToString m(l0 l0Var) {
        return f(this, l0Var, z.C0(f40666b, q.e("realMoneyCheck")), false, 4, (Object) null);
    }

    @NotNull
    public final MapUserDataUpdateToString n(l0 l0Var) {
        return f(this, l0Var, z.C0(f40666b, r.m("address", "citizenship", "realMoneyCheck")), false, 4, (Object) null);
    }

    public final void o(l0 l0Var) {
        Date date;
        boolean z10;
        if (q.f39874p0.c() instanceof y) {
            if (l0Var != null) {
                date = l0Var.o();
            } else {
                date = null;
            }
            f40667c = date;
            if (date == null) {
                date = new Date();
            }
            if (we.y.c(new Date(), date) < 25) {
                z10 = true;
            } else {
                z10 = false;
            }
            f40668d = z10;
        }
    }
}
