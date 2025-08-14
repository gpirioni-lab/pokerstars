package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class SendLogsInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected SendLogsInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(SendLogsInfo sendLogsInfo) {
        if (sendLogsInfo == null) {
            return 0;
        }
        return sendLogsInfo.swigCPtr;
    }

    protected static long swigRelease(SendLogsInfo sendLogsInfo) {
        if (sendLogsInfo == null) {
            return 0;
        }
        if (sendLogsInfo.swigCMemOwn) {
            long j10 = sendLogsInfo.swigCPtr;
            sendLogsInfo.swigCMemOwn = false;
            sendLogsInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_SendLogsInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getArchivePath() {
        return mpsrvJNI.SendLogsInfo_archivePath_get(this.swigCPtr, this);
    }

    @NonNull
    public String getAttachmentName() {
        return mpsrvJNI.SendLogsInfo_attachmentName_get(this.swigCPtr, this);
    }

    @NonNull
    public String getMailTo() {
        return mpsrvJNI.SendLogsInfo_mailTo_get(this.swigCPtr, this);
    }

    @NonNull
    public String getMessage() {
        return mpsrvJNI.SendLogsInfo_message_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSubject() {
        return mpsrvJNI.SendLogsInfo_subject_get(this.swigCPtr, this);
    }

    public void setArchivePath(@NonNull String str) {
        mpsrvJNI.SendLogsInfo_archivePath_set(this.swigCPtr, this, str);
    }

    public void setAttachmentName(@NonNull String str) {
        mpsrvJNI.SendLogsInfo_attachmentName_set(this.swigCPtr, this, str);
    }

    public void setMailTo(@NonNull String str) {
        mpsrvJNI.SendLogsInfo_mailTo_set(this.swigCPtr, this, str);
    }

    public void setMessage(@NonNull String str) {
        mpsrvJNI.SendLogsInfo_message_set(this.swigCPtr, this, str);
    }

    public void setSubject(@NonNull String str) {
        mpsrvJNI.SendLogsInfo_subject_set(this.swigCPtr, this, str);
    }

    public SendLogsInfo() {
        this(mpsrvJNI.new_SendLogsInfo(), true);
    }
}
