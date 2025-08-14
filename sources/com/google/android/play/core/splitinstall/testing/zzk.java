package com.google.android.play.core.splitinstall.testing;

import java.io.File;
import java.io.FileFilter;

public final /* synthetic */ class zzk implements FileFilter {
    public static final /* synthetic */ zzk zza = new zzk();

    private /* synthetic */ zzk() {
    }

    public final boolean accept(File file) {
        int i10 = FakeSplitInstallManager.zza;
        return file.getName().endsWith(".apk");
    }
}
