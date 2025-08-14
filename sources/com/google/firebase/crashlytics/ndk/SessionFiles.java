package com.google.firebase.crashlytics.ndk;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

final class SessionFiles {
    public final File app;
    public final File binaryImages;
    public final File device;
    public final File metadata;
    public final NativeCore nativeCore;
    public final File os;
    public final File session;

    static final class Builder {
        /* access modifiers changed from: private */
        public File app;
        /* access modifiers changed from: private */
        public File binaryImages;
        /* access modifiers changed from: private */
        public File device;
        /* access modifiers changed from: private */
        public File metadata;
        /* access modifiers changed from: private */
        public NativeCore nativeCore;
        /* access modifiers changed from: private */
        public File os;
        /* access modifiers changed from: private */
        public File session;

        Builder() {
        }

        /* access modifiers changed from: package-private */
        public Builder appFile(File file) {
            this.app = file;
            return this;
        }

        /* access modifiers changed from: package-private */
        public Builder binaryImagesFile(File file) {
            this.binaryImages = file;
            return this;
        }

        /* access modifiers changed from: package-private */
        public SessionFiles build() {
            return new SessionFiles(this);
        }

        /* access modifiers changed from: package-private */
        public Builder deviceFile(File file) {
            this.device = file;
            return this;
        }

        /* access modifiers changed from: package-private */
        public Builder metadataFile(File file) {
            this.metadata = file;
            return this;
        }

        /* access modifiers changed from: package-private */
        public Builder nativeCore(NativeCore nativeCore2) {
            this.nativeCore = nativeCore2;
            return this;
        }

        /* access modifiers changed from: package-private */
        public Builder osFile(File file) {
            this.os = file;
            return this;
        }

        /* access modifiers changed from: package-private */
        public Builder sessionFile(File file) {
            this.session = file;
            return this;
        }
    }

    static final class NativeCore {
        @Nullable
        public final CrashlyticsReport.ApplicationExitInfo applicationExitInfo;
        @Nullable
        public final File minidump;

        NativeCore(@Nullable File file, @Nullable CrashlyticsReport.ApplicationExitInfo applicationExitInfo2) {
            this.minidump = file;
            this.applicationExitInfo = applicationExitInfo2;
        }

        /* access modifiers changed from: package-private */
        public boolean hasCore() {
            File file = this.minidump;
            return (file != null && file.exists()) || this.applicationExitInfo != null;
        }
    }

    private SessionFiles(Builder builder) {
        this.nativeCore = builder.nativeCore;
        this.binaryImages = builder.binaryImages;
        this.metadata = builder.metadata;
        this.session = builder.session;
        this.app = builder.app;
        this.device = builder.device;
        this.os = builder.os;
    }
}
