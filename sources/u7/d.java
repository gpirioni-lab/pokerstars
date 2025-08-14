package u7;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lu7/d;", "", "", "apiName", "Ljava/lang/String;", "getApiName", "()Ljava/lang/String;", "", "abbreviation", "C", "getAbbreviation", "()C", "<init>", "(Ljava/lang/String;ILjava/lang/String;C)V", "NONE", "ERROR", "WARNING", "INFO", "DEBUG", "VERBOSE", "infra_release"}, k = 1, mv = {1, 6, 0})
public enum d {
    NONE("NONE", 'N'),
    ERROR("ERROR", 'E'),
    WARNING("WARN", 'W'),
    INFO("INFO", 'I'),
    DEBUG("DEBUG", 'D'),
    VERBOSE("VERBOSE", 'V');
    
    private final char abbreviation;
    @NotNull
    private final String apiName;

    private d(String str, char c10) {
        this.apiName = str;
        this.abbreviation = c10;
    }

    public final char getAbbreviation() {
        return this.abbreviation;
    }

    @NotNull
    public final String getApiName() {
        return this.apiName;
    }
}
