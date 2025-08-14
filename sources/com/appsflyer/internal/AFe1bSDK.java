package com.appsflyer.internal;

import androidx.annotation.Nullable;

public abstract class AFe1bSDK extends AFa1tSDK {
    private final boolean AFVersionDeclaration;
    private boolean afErrorLogForExcManagerOnly;
    private final boolean getLevel;

    AFe1bSDK() {
        this((String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null);
    }

    public final boolean AFVersionDeclaration() {
        return this.AFVersionDeclaration;
    }

    public final boolean afErrorLogForExcManagerOnly() {
        return this.afErrorLogForExcManagerOnly;
    }

    public final boolean getLevel() {
        return this.getLevel;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AFe1bSDK(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        super(str, str2, Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false));
        boolean z10 = true;
        this.getLevel = bool != null ? bool.booleanValue() : true;
        this.AFVersionDeclaration = bool2 != null ? bool2.booleanValue() : z10;
    }
}
