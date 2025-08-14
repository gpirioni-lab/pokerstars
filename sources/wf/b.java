package wf;

import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRBgNationalDocumentType;
import od.e;
import org.jetbrains.annotations.NotNull;

public enum b implements e {
    UnifiedCivilNumber(z2.r("TXTCLI_Unified_Civil_Number_XUCN_EGNX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRBgNationalDocumentType.PYRBGNDT_UCN.swigValue()),
    PersonalIdentificationNumber(z2.r("TXTCLI_Personal_Identification_Number_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRBgNationalDocumentType.PYRBGNDT_PIN.swigValue()),
    PersonalNumberOfForeigner(z2.r("TXTCLI_Personal_Number_of_Foreigner_X_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), PYRBgNationalDocumentType.PYRBGNDT_PNF.swigValue());
    
    @NotNull
    private final String label;
    private final int pyrSwigValue;

    private b(String str, int i10) {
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
