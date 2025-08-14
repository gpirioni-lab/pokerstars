package com.pokerstars.mpsrv;

public interface IError {
    boolean getActionRequired();

    short getErrCode();

    String getErrStr();

    String getErrTitle();

    long getRequestId();
}
