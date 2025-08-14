package com.pokerstars.mpsrv;

public enum PYRUserDataUpdateType {
    PYRUPD_None((String) 0),
    PYRUPD_RealMoneyCheck((String) 1),
    PYRUPD_NameFirst((String) 2),
    PYRUPD_NameLast((String) 3),
    PYRUPD_DateOfBirthYear((String) 4),
    PYRUPD_DateOfBirthMonth((String) 5),
    PYRUPD_DateOfBirthDay((String) 6),
    PYRUPD_AddressZipCode((String) 7),
    PYRUPD_AddressLine1((String) 8),
    PYRUPD_AddressLine2((String) 9),
    PYRUPD_AddressCity((String) 10),
    PYRUPD_AddressRegion((String) 11),
    PYRUPD_AddressCountry((String) 12),
    PYRUPD_PhoneNumber((String) 13),
    PYRUPD_Gender((String) 14),
    PYRUPD_Email((String) 15),
    PYRUPD_Profession((String) 16),
    PYRUPD_PlaceOfBirth((String) 17),
    PYRUPD_BirthName((String) 18),
    PYRUPD_MobilePhone((String) 19),
    PYRUPD_NationalDocument((String) 20),
    PYRUPD_FiscalCode((String) r4),
    PYRUPD_Citizenship((String) 21),
    PYRUPD_AddressHouseNumber((String) 22),
    PYRUPD_AddressStreetName((String) 23),
    PYRUPD_CountryOfBirth((String) 24),
    PYRUPD_RegionOfBirth((String) 25),
    PYRUPD_CityOfBirth((String) 26),
    PYRLCF_RMFExternalValidationFix((String) 27),
    PYRUPD_DocumentType((String) 28),
    PYRUPD_DocumentNumber((String) 29),
    PYRUPD_DocumentIssueDateYear((String) 30),
    PYRUPD_DocumentIssueDateMonth((String) 31),
    PYRUPD_DocumentIssueDateDay((String) 32),
    PYRUPD_DocumentIssuingAuthority((String) 33),
    PYRUPD_DocumentPlaceOfIssue((String) 34),
    PYRUPD_DocumentExpiryDateYear((String) 35),
    PYRUPD_DocumentExpiryDateMonth((String) 36),
    PYRUPD_DocumentExpiryDateDay((String) 37),
    PYRUPD_ChallengeQuestion1Id((String) 38),
    PYRUPD_ChallengeQuestion1Answer((String) 39),
    PYRUPD_ChallengeQuestion2Id((String) 40),
    PYRUPD_ChallengeQuestion2Answer((String) 41),
    PYRUPD_NationalDocumentType((String) 42);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRUserDataUpdateType swigToEnum(int i10) {
        PYRUserDataUpdateType[] pYRUserDataUpdateTypeArr = (PYRUserDataUpdateType[]) PYRUserDataUpdateType.class.getEnumConstants();
        for (PYRUserDataUpdateType pYRUserDataUpdateType : pYRUserDataUpdateTypeArr) {
            if (pYRUserDataUpdateType.swigValue == i10) {
                return pYRUserDataUpdateType;
            }
        }
        return pYRUserDataUpdateTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRUserDataUpdateType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRUserDataUpdateType(PYRUserDataUpdateType pYRUserDataUpdateType) {
        int i10 = pYRUserDataUpdateType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
