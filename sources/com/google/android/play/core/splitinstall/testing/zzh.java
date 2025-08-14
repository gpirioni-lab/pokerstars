package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import java.util.ArrayList;

public final /* synthetic */ class zzh implements zzp {
    public final /* synthetic */ SplitInstallRequest zza;

    public /* synthetic */ zzh(SplitInstallRequest splitInstallRequest) {
        this.zza = splitInstallRequest;
    }

    public final SplitInstallSessionState zza(SplitInstallSessionState splitInstallSessionState) {
        int i10;
        SplitInstallRequest splitInstallRequest = this.zza;
        int i11 = FakeSplitInstallManager.zza;
        if (splitInstallSessionState == null || splitInstallSessionState.hasTerminalStatus()) {
            if (splitInstallSessionState == null) {
                i10 = 1;
            } else {
                i10 = 1 + splitInstallSessionState.sessionId();
            }
            return SplitInstallSessionState.create(i10, 1, 0, 0, 0, splitInstallRequest.getModuleNames(), new ArrayList());
        }
        throw new SplitInstallException(-1);
    }
}
