package com.pokerstars.mpsrv;

public enum PYRUserDataUpdateErrorType {
    PYRUPE_None((String) 0),
    PYRUPE_NotLegalAge((String) 1),
    PYRUPE_NoDobChange((String) 2),
    PYRUPE_InvalidDob((String) 3),
    PYRUPE_InvalidCountry((String) 4),
    PYRUPE_NoCountryChange((String) 5),
    PYRUPE_InvalidRegion((String) 6),
    PYRUPE_NoNameChange((String) 7),
    PYRUPE_NoEmptyName((String) 8),
    PYRUPE_InvalidGender((String) 9),
    PYRUPE_NoGenderChange((String) 10),
    PYRUPE_RealMoneyError((String) 11),
    PYRUPE_InputTooLong((String) 12),
    PYRUPE_WrongInputLength((String) 13),
    PYRUPE_UnexpectedData((String) 14),
    PYRUPE_CNPInvalidDob((String) 15),
    PYRUPE_CNPWrongFormat((String) 16),
    PYRUPE_CNPWrongDob((String) 17),
    PYRUPE_CNPWrongChecksum((String) 18),
    PYRUPE_InputTooShort((String) 19),
    PYRUPE_MissSpecialChars((String) 20),
    PYRUPE_WrongFirstChar((String) 21),
    PYRUPE_NeedDigit((String) 22),
    PYRUPE_NoStartWithTmp((String) 23),
    PYRUPE_NoContainStarsId((String) 24),
    PYRUPE_NoWhiteSpaces((String) 25),
    PYRUPE_PasswordContainsDob((String) 26),
    PYRUPE_OnlyDigitsAllowed((String) 27),
    PYRUPE_HasDigitsSequence((String) 28),
    PYRUPE_PinContainsDob((String) 29),
    PYRUPE_NeedsDifferentDigits((String) 30),
    PYRUPE_InvalidDocumentType((String) 31),
    PYRUPE_InvalidDocumentIssuingAuthority((String) 32),
    PYRUPE_InvalidDocumentIssueDate((String) 33),
    PYRUPE_InvalidDocumentExpiryDate((String) 34),
    PYRUPE_FiscalCodeWrongFormat((String) 35),
    PYRUPE_FiscalCodeWrongFullName((String) 36),
    PYRUPE_FiscalCodeWrongDob((String) 37),
    PYRUPE_FiscalCodeWrongChecksum((String) 38),
    PYRUPE_DocumentExpired((String) 39),
    PYRUPE_IssueDateInFuture((String) 40),
    PYRUPE_IssueDateLaterThenExpiryDate((String) 41),
    PYRUPE_NationalDocumentWrongDob((String) 42),
    PYRUPE_NationalDocumentWrongChecksum((String) 43),
    PYRUPE_InvalidNationalDocumentType((String) 44);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRUserDataUpdateErrorType swigToEnum(int i10) {
        PYRUserDataUpdateErrorType[] pYRUserDataUpdateErrorTypeArr = (PYRUserDataUpdateErrorType[]) PYRUserDataUpdateErrorType.class.getEnumConstants();
        for (PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType : pYRUserDataUpdateErrorTypeArr) {
            if (pYRUserDataUpdateErrorType.swigValue == i10) {
                return pYRUserDataUpdateErrorType;
            }
        }
        return pYRUserDataUpdateErrorTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRUserDataUpdateErrorType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRUserDataUpdateErrorType(PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        int i10 = pYRUserDataUpdateErrorType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
