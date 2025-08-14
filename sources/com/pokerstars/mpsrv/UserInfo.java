package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import java.math.BigInteger;

public class UserInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected UserInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(UserInfo userInfo) {
        if (userInfo == null) {
            return 0;
        }
        return userInfo.swigCPtr;
    }

    protected static long swigRelease(UserInfo userInfo) {
        if (userInfo == null) {
            return 0;
        }
        if (userInfo.swigCMemOwn) {
            long j10 = userInfo.swigCPtr;
            userInfo.swigCMemOwn = false;
            userInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_UserInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getAccountRegistrationDate() {
        return mpsrvJNI.UserInfo_accountRegistrationDate_get(this.swigCPtr, this);
    }

    @NonNull
    public String getAddr2() {
        return mpsrvJNI.UserInfo_addr2_get(this.swigCPtr, this);
    }

    public boolean getAutoAcceptPrice() {
        return mpsrvJNI.UserInfo_getAutoAcceptPrice(this.swigCPtr, this);
    }

    @NonNull
    public String getBirthName() {
        return mpsrvJNI.UserInfo_birthName_get(this.swigCPtr, this);
    }

    public long getChallengeQuestionId1() {
        return mpsrvJNI.UserInfo_challengeQuestionId1_get(this.swigCPtr, this);
    }

    public long getChallengeQuestionId2() {
        return mpsrvJNI.UserInfo_challengeQuestionId2_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCitizenship() {
        return mpsrvJNI.UserInfo_citizenship_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCity() {
        return mpsrvJNI.UserInfo_city_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCityOfBirth() {
        return mpsrvJNI.UserInfo_cityOfBirth_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCountryCode() {
        return mpsrvJNI.UserInfo_countryCode_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCountryOfBirth() {
        return mpsrvJNI.UserInfo_countryOfBirth_get(this.swigCPtr, this);
    }

    public long getDateOfBirth() {
        return mpsrvJNI.UserInfo_dateOfBirth_get(this.swigCPtr, this);
    }

    public long getDocumentExpiryDate() {
        return mpsrvJNI.UserInfo_documentExpiryDate_get(this.swigCPtr, this);
    }

    public long getDocumentIssueDate() {
        return mpsrvJNI.UserInfo_documentIssueDate_get(this.swigCPtr, this);
    }

    public int getDocumentIssuingAuthority() {
        return mpsrvJNI.UserInfo_documentIssuingAuthority_get(this.swigCPtr, this);
    }

    @NonNull
    public String getDocumentNumber() {
        return mpsrvJNI.UserInfo_documentNumber_get(this.swigCPtr, this);
    }

    @NonNull
    public String getDocumentPlaceOfIssue() {
        return mpsrvJNI.UserInfo_documentPlaceOfIssue_get(this.swigCPtr, this);
    }

    public int getDocumentType() {
        return mpsrvJNI.UserInfo_documentType_get(this.swigCPtr, this);
    }

    @NonNull
    public String getEmail() {
        return mpsrvJNI.UserInfo_email_get(this.swigCPtr, this);
    }

    @NonNull
    public String getEmailLocaleCode() {
        return mpsrvJNI.UserInfo_emailLocaleCode_get(this.swigCPtr, this);
    }

    public long getEulaSignedDate() {
        return mpsrvJNI.UserInfo_eulaSignedDate_get(this.swigCPtr, this);
    }

    public boolean getFirstDeposit() {
        return mpsrvJNI.UserInfo_firstDeposit_get(this.swigCPtr, this);
    }

    @NonNull
    public String getFirstName() {
        return mpsrvJNI.UserInfo_firstName_get(this.swigCPtr, this);
    }

    public long getFlags1() {
        return mpsrvJNI.UserInfo_flags1_get(this.swigCPtr, this);
    }

    public BigInteger getFlags2() {
        return mpsrvJNI.UserInfo_flags2_get(this.swigCPtr, this);
    }

    public BigInteger getFlags3() {
        return mpsrvJNI.UserInfo_flags3_get(this.swigCPtr, this);
    }

    @NonNull
    public String getGender() {
        return mpsrvJNI.UserInfo_gender_get(this.swigCPtr, this);
    }

    @NonNull
    public String getHouseNumber() {
        return mpsrvJNI.UserInfo_houseNumber_get(this.swigCPtr, this);
    }

    public long getImageId() {
        return mpsrvJNI.UserInfo_imageId_get(this.swigCPtr, this);
    }

    public boolean getIsAgeVerified() {
        return mpsrvJNI.UserInfo_isAgeVerified_get(this.swigCPtr, this);
    }

    public boolean getIsBannedByRegulator() {
        return mpsrvJNI.UserInfo_isBannedByRegulator_get(this.swigCPtr, this);
    }

    public boolean getIsCasinoVIP() {
        return mpsrvJNI.UserInfo_isCasinoVIP_get(this.swigCPtr, this);
    }

    public boolean getIsRealMoneyOk() {
        return mpsrvJNI.UserInfo_isRealMoneyOk_get(this.swigCPtr, this);
    }

    public boolean getIsSelfExcluded() {
        return mpsrvJNI.UserInfo_isSelfExcluded_get(this.swigCPtr, this);
    }

    public boolean getIsSportsVIP() {
        return mpsrvJNI.UserInfo_isSportsVIP_get(this.swigCPtr, this);
    }

    public boolean getIsVIP() {
        return mpsrvJNI.UserInfo_isVIP_get(this.swigCPtr, this);
    }

    @NonNull
    public String getLastName() {
        return mpsrvJNI.UserInfo_lastName_get(this.swigCPtr, this);
    }

    @NonNull
    public String getMobilePhone() {
        return mpsrvJNI.UserInfo_mobilePhone_get(this.swigCPtr, this);
    }

    @NonNull
    public String getNationalDocument() {
        return mpsrvJNI.UserInfo_nationalDocument_get(this.swigCPtr, this);
    }

    public PYRNetDepositLimitGroup getNetDepositLimitGroup() {
        return PYRNetDepositLimitGroup.swigToEnum(mpsrvJNI.UserInfo_netDepositLimitGroup_get(this.swigCPtr, this));
    }

    @NonNull
    public PYROddsFormat getOddsFormat() {
        return PYROddsFormat.swigToEnum(mpsrvJNI.UserInfo_oddsFormat_get(this.swigCPtr, this));
    }

    public boolean getParticipateInUpcomingLeaderBoards() {
        return mpsrvJNI.UserInfo_participateInUpcomingLeaderBoards_get(this.swigCPtr, this);
    }

    @NonNull
    public String getPhone() {
        return mpsrvJNI.UserInfo_phone_get(this.swigCPtr, this);
    }

    public long getPrivileges1() {
        return mpsrvJNI.UserInfo_privileges1_get(this.swigCPtr, this);
    }

    public BigInteger getPrivileges2() {
        return mpsrvJNI.UserInfo_privileges2_get(this.swigCPtr, this);
    }

    public BigInteger getPrivileges3() {
        return mpsrvJNI.UserInfo_privileges3_get(this.swigCPtr, this);
    }

    @NonNull
    public String getProfession() {
        return mpsrvJNI.UserInfo_profession_get(this.swigCPtr, this);
    }

    public PYRRegulatorAccValEventType getRegAccValEventType() {
        return PYRRegulatorAccValEventType.swigToEnum(mpsrvJNI.UserInfo_regAccValEventType_get(this.swigCPtr, this));
    }

    @NonNull
    public String getStateCode() {
        return mpsrvJNI.UserInfo_stateCode_get(this.swigCPtr, this);
    }

    @NonNull
    public String getStateOfBirth() {
        return mpsrvJNI.UserInfo_stateOfBirth_get(this.swigCPtr, this);
    }

    @NonNull
    public String getStreet() {
        return mpsrvJNI.UserInfo_street_get(this.swigCPtr, this);
    }

    @NonNull
    public String getStreetName() {
        return mpsrvJNI.UserInfo_streetName_get(this.swigCPtr, this);
    }

    public String getStringValue(@NonNull PYRUserDataUpdateType pYRUserDataUpdateType) {
        return mpsrvJNI.UserInfo_getStringValue(this.swigCPtr, this, pYRUserDataUpdateType.swigValue());
    }

    public long getSuspendRMReasons() {
        return mpsrvJNI.UserInfo_suspendRMReasons_get(this.swigCPtr, this);
    }

    @NonNull
    public String getUserFlagsJson() {
        return mpsrvJNI.UserInfo_userFlagsJson_get(this.swigCPtr, this);
    }

    @NonNull
    public String getUserId() {
        return mpsrvJNI.UserInfo_userId_get(this.swigCPtr, this);
    }

    public long getUserIntId() {
        return mpsrvJNI.UserInfo_userIntId_get(this.swigCPtr, this);
    }

    public long getUserOptions() {
        return mpsrvJNI.UserInfo_userOptions_get(this.swigCPtr, this);
    }

    @NonNull
    public String getWebId() {
        return mpsrvJNI.UserInfo_webId_get(this.swigCPtr, this);
    }

    @NonNull
    public String getZipCode() {
        return mpsrvJNI.UserInfo_zipCode_get(this.swigCPtr, this);
    }

    public boolean hasSuspendRMReasons(PYRSuspendRMReasons pYRSuspendRMReasons) {
        return mpsrvJNI.UserInfo_hasSuspendRMReasons(this.swigCPtr, this, pYRSuspendRMReasons.swigValue());
    }

    public boolean hasUserFlag(@NonNull PYRUserFlags pYRUserFlags) {
        return mpsrvJNI.UserInfo_hasUserFlag(this.swigCPtr, this, pYRUserFlags.swigValue());
    }

    public boolean hasUserOption(PYRUserOptions pYRUserOptions) {
        return mpsrvJNI.UserInfo_hasUserOption(this.swigCPtr, this, pYRUserOptions.swigValue());
    }

    public boolean hasUserPrivileges(@NonNull PYRUserPrivileges pYRUserPrivileges) {
        return mpsrvJNI.UserInfo_hasUserPrivileges(this.swigCPtr, this, pYRUserPrivileges.swigValue());
    }

    public void setAccountRegistrationDate(long j10) {
        mpsrvJNI.UserInfo_accountRegistrationDate_set(this.swigCPtr, this, j10);
    }

    public void setAddr2(@NonNull String str) {
        mpsrvJNI.UserInfo_addr2_set(this.swigCPtr, this, str);
    }

    public void setBirthName(@NonNull String str) {
        mpsrvJNI.UserInfo_birthName_set(this.swigCPtr, this, str);
    }

    public void setChallengeQuestionId1(long j10) {
        mpsrvJNI.UserInfo_challengeQuestionId1_set(this.swigCPtr, this, j10);
    }

    public void setChallengeQuestionId2(long j10) {
        mpsrvJNI.UserInfo_challengeQuestionId2_set(this.swigCPtr, this, j10);
    }

    public void setCitizenship(@NonNull String str) {
        mpsrvJNI.UserInfo_citizenship_set(this.swigCPtr, this, str);
    }

    public void setCity(@NonNull String str) {
        mpsrvJNI.UserInfo_city_set(this.swigCPtr, this, str);
    }

    public void setCityOfBirth(@NonNull String str) {
        mpsrvJNI.UserInfo_cityOfBirth_set(this.swigCPtr, this, str);
    }

    public void setCountryCode(@NonNull String str) {
        mpsrvJNI.UserInfo_countryCode_set(this.swigCPtr, this, str);
    }

    public void setCountryOfBirth(@NonNull String str) {
        mpsrvJNI.UserInfo_countryOfBirth_set(this.swigCPtr, this, str);
    }

    public void setDateOfBirth(long j10) {
        mpsrvJNI.UserInfo_dateOfBirth_set(this.swigCPtr, this, j10);
    }

    public void setDocumentExpiryDate(long j10) {
        mpsrvJNI.UserInfo_documentExpiryDate_set(this.swigCPtr, this, j10);
    }

    public void setDocumentIssueDate(long j10) {
        mpsrvJNI.UserInfo_documentIssueDate_set(this.swigCPtr, this, j10);
    }

    public void setDocumentIssuingAuthority(int i10) {
        mpsrvJNI.UserInfo_documentIssuingAuthority_set(this.swigCPtr, this, i10);
    }

    public void setDocumentNumber(@NonNull String str) {
        mpsrvJNI.UserInfo_documentNumber_set(this.swigCPtr, this, str);
    }

    public void setDocumentPlaceOfIssue(@NonNull String str) {
        mpsrvJNI.UserInfo_documentPlaceOfIssue_set(this.swigCPtr, this, str);
    }

    public void setDocumentType(int i10) {
        mpsrvJNI.UserInfo_documentType_set(this.swigCPtr, this, i10);
    }

    public void setEmail(@NonNull String str) {
        mpsrvJNI.UserInfo_email_set(this.swigCPtr, this, str);
    }

    public void setEmailLocaleCode(@NonNull String str) {
        mpsrvJNI.UserInfo_emailLocaleCode_set(this.swigCPtr, this, str);
    }

    public void setEulaSignedDate(long j10) {
        mpsrvJNI.UserInfo_eulaSignedDate_set(this.swigCPtr, this, j10);
    }

    public void setFirstDeposit(boolean z10) {
        mpsrvJNI.UserInfo_firstDeposit_set(this.swigCPtr, this, z10);
    }

    public void setFirstName(@NonNull String str) {
        mpsrvJNI.UserInfo_firstName_set(this.swigCPtr, this, str);
    }

    public void setFlags1(long j10) {
        mpsrvJNI.UserInfo_flags1_set(this.swigCPtr, this, j10);
    }

    public void setFlags2(BigInteger bigInteger) {
        mpsrvJNI.UserInfo_flags2_set(this.swigCPtr, this, bigInteger);
    }

    public void setFlags3(BigInteger bigInteger) {
        mpsrvJNI.UserInfo_flags3_set(this.swigCPtr, this, bigInteger);
    }

    public void setGender(@NonNull String str) {
        mpsrvJNI.UserInfo_gender_set(this.swigCPtr, this, str);
    }

    public void setHouseNumber(@NonNull String str) {
        mpsrvJNI.UserInfo_houseNumber_set(this.swigCPtr, this, str);
    }

    public void setImageId(long j10) {
        mpsrvJNI.UserInfo_imageId_set(this.swigCPtr, this, j10);
    }

    public void setIsAgeVerified(boolean z10) {
        mpsrvJNI.UserInfo_isAgeVerified_set(this.swigCPtr, this, z10);
    }

    public void setIsBannedByRegulator(boolean z10) {
        mpsrvJNI.UserInfo_isBannedByRegulator_set(this.swigCPtr, this, z10);
    }

    public void setIsCasinoVIP(boolean z10) {
        mpsrvJNI.UserInfo_isCasinoVIP_set(this.swigCPtr, this, z10);
    }

    public void setIsRealMoneyOk(boolean z10) {
        mpsrvJNI.UserInfo_isRealMoneyOk_set(this.swigCPtr, this, z10);
    }

    public void setIsSelfExcluded(boolean z10) {
        mpsrvJNI.UserInfo_isSelfExcluded_set(this.swigCPtr, this, z10);
    }

    public void setIsSportsVIP(boolean z10) {
        mpsrvJNI.UserInfo_isSportsVIP_set(this.swigCPtr, this, z10);
    }

    public void setIsVIP(boolean z10) {
        mpsrvJNI.UserInfo_isVIP_set(this.swigCPtr, this, z10);
    }

    public void setLastName(@NonNull String str) {
        mpsrvJNI.UserInfo_lastName_set(this.swigCPtr, this, str);
    }

    public void setMobilePhone(@NonNull String str) {
        mpsrvJNI.UserInfo_mobilePhone_set(this.swigCPtr, this, str);
    }

    public void setNationalDocument(@NonNull String str) {
        mpsrvJNI.UserInfo_nationalDocument_set(this.swigCPtr, this, str);
    }

    public void setNetDepositLimitGroup(PYRNetDepositLimitGroup pYRNetDepositLimitGroup) {
        mpsrvJNI.UserInfo_netDepositLimitGroup_set(this.swigCPtr, this, pYRNetDepositLimitGroup.swigValue());
    }

    public void setOddsFormat(@NonNull PYROddsFormat pYROddsFormat) {
        mpsrvJNI.UserInfo_oddsFormat_set(this.swigCPtr, this, pYROddsFormat.swigValue());
    }

    public void setParticipateInUpcomingLeaderBoards(boolean z10) {
        mpsrvJNI.UserInfo_participateInUpcomingLeaderBoards_set(this.swigCPtr, this, z10);
    }

    public void setPhone(@NonNull String str) {
        mpsrvJNI.UserInfo_phone_set(this.swigCPtr, this, str);
    }

    public void setPrivileges1(long j10) {
        mpsrvJNI.UserInfo_privileges1_set(this.swigCPtr, this, j10);
    }

    public void setPrivileges2(BigInteger bigInteger) {
        mpsrvJNI.UserInfo_privileges2_set(this.swigCPtr, this, bigInteger);
    }

    public void setPrivileges3(BigInteger bigInteger) {
        mpsrvJNI.UserInfo_privileges3_set(this.swigCPtr, this, bigInteger);
    }

    public void setProfession(@NonNull String str) {
        mpsrvJNI.UserInfo_profession_set(this.swigCPtr, this, str);
    }

    public void setRegAccValEventType(PYRRegulatorAccValEventType pYRRegulatorAccValEventType) {
        mpsrvJNI.UserInfo_regAccValEventType_set(this.swigCPtr, this, pYRRegulatorAccValEventType.swigValue());
    }

    public void setStateCode(@NonNull String str) {
        mpsrvJNI.UserInfo_stateCode_set(this.swigCPtr, this, str);
    }

    public void setStateOfBirth(@NonNull String str) {
        mpsrvJNI.UserInfo_stateOfBirth_set(this.swigCPtr, this, str);
    }

    public void setStreet(@NonNull String str) {
        mpsrvJNI.UserInfo_street_set(this.swigCPtr, this, str);
    }

    public void setStreetName(@NonNull String str) {
        mpsrvJNI.UserInfo_streetName_set(this.swigCPtr, this, str);
    }

    public void setSuspendRMReasons(long j10) {
        mpsrvJNI.UserInfo_suspendRMReasons_set(this.swigCPtr, this, j10);
    }

    public void setUserFlagsJson(@NonNull String str) {
        mpsrvJNI.UserInfo_userFlagsJson_set(this.swigCPtr, this, str);
    }

    public void setUserId(@NonNull String str) {
        mpsrvJNI.UserInfo_userId_set(this.swigCPtr, this, str);
    }

    public void setUserIntId(long j10) {
        mpsrvJNI.UserInfo_userIntId_set(this.swigCPtr, this, j10);
    }

    public void setUserOptions(long j10) {
        mpsrvJNI.UserInfo_userOptions_set(this.swigCPtr, this, j10);
    }

    public void setWebId(@NonNull String str) {
        mpsrvJNI.UserInfo_webId_set(this.swigCPtr, this, str);
    }

    public void setZipCode(@NonNull String str) {
        mpsrvJNI.UserInfo_zipCode_set(this.swigCPtr, this, str);
    }

    public UserInfo() {
        this(mpsrvJNI.new_UserInfo(), true);
    }
}
