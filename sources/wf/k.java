package wf;

import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRDocumentTypeDriversLicense;
import com.pokerstars.mpsrv.PYRDocumentTypeNationalIdentityCard;
import com.pokerstars.mpsrv.PYRDocumentTypePassport;
import od.e;
import org.jetbrains.annotations.NotNull;

public enum k implements e {
    MinistryOfTransport(z2.r("TXTCLI_Ministry_of_Transport", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentTypeDriversLicense.PYRDTDL_MinistryOfTransport.swigValue()),
    PoliceAuthorityPrefettura(z2.r("TXTCLI_Police_Authority___Prefettura", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentTypeDriversLicense.PYRDTDL_PoliceAuthorityPrefettura.swigValue()),
    VehicleRegistrationAuthority(z2.r("TXTCLI_Vehicle_Registration_Authority", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentTypeDriversLicense.PYRDTDL_VehicleRegistrationAuthority.swigValue()),
    CouncilTownHall(z2.r("TXTCLI_Council_Town_Hall", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentTypeNationalIdentityCard.PYRDTNIC_CouncilTownHall.swigValue()),
    PoliceAuthorityQuestura(z2.r("TXTCLI_Police_Authority___Questura", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentTypePassport.PYRDTP_PoliceAuthorityQuestura.swigValue());
    
    @NotNull
    private final String label;
    private final int pyrSwigValue;

    private k(String str, int i10) {
        this.label = str;
        this.pyrSwigValue = i10;
    }

    @NotNull
    public String getLabel() {
        return this.label;
    }

    public final int getPyrSwigValue() {
        return this.pyrSwigValue;
    }
}
