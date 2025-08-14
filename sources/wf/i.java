package wf;

import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRDocumentType;
import od.e;
import org.jetbrains.annotations.NotNull;

public enum i implements e {
    NationalIdentityCard(z2.r("TXTCLI_National_Identity_Card", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentType.PYRDT_NationalIdentityCard.swigValue()),
    DriversLicense(z2.r("TXTCLI_DriverXs_License", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentType.PYRDT_DriversLicense.swigValue()),
    Passport(z2.r("TXTCLI_Passport", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRDocumentType.PYRDT_Passport.swigValue());
    
    @NotNull
    private final String label;
    private final int pyrSwigValue;

    private i(String str, int i10) {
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
