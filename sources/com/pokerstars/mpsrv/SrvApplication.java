package com.pokerstars.mpsrv;

import com.pokerstars.mpsrv.impl.SrvApplicationImpl;

public class SrvApplication extends SrvApplicationImpl {
    public void connect() {
        super.connect();
    }

    public boolean isApplicationResumed() {
        return super.isApplicationResumed();
    }

    public boolean startEngine(Settings settings) {
        return super.startEngine(settings);
    }

    public void stopEngine() {
        super.stopEngine();
    }
}
