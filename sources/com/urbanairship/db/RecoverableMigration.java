package com.urbanairship.db;

import androidx.annotation.NonNull;
import c3.j;
import com.urbanairship.UALog;
import z2.b;

public abstract class RecoverableMigration extends b {
    public RecoverableMigration(int i10, int i11) {
        super(i10, i11);
    }

    public void migrate(@NonNull j jVar) {
        try {
            tryMigrate(jVar);
            e = null;
        } catch (Exception e10) {
            e = e10;
            UALog.d(e, "Migration (%d to %d) failed!", Integer.valueOf(this.startVersion), Integer.valueOf(this.endVersion));
        }
        if (e != null) {
            UALog.d("Attempting to recover (%d to %d) migration!", Integer.valueOf(this.startVersion), Integer.valueOf(this.endVersion));
            tryRecover(jVar, e);
        }
    }

    public abstract void tryMigrate(@NonNull j jVar);

    public abstract void tryRecover(@NonNull j jVar, @NonNull Exception exc);
}
