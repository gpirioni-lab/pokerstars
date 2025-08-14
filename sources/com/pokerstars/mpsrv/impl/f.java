package com.pokerstars.mpsrv.impl;

import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SrvAppDelegateImpl.SrvAppDelegateAsyncTask f32186a;

    public /* synthetic */ f(SrvAppDelegateImpl.SrvAppDelegateAsyncTask srvAppDelegateAsyncTask) {
        this.f32186a = srvAppDelegateAsyncTask;
    }

    public final void run() {
        this.f32186a.onPostExecute();
    }
}
