package com.urbanairship.push.notifications;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.j1;

public class LocalizableRemoteInput {

    /* renamed from: a  reason: collision with root package name */
    private final String f37619a;

    /* renamed from: b  reason: collision with root package name */
    private final int f37620b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f37621c;

    /* renamed from: d  reason: collision with root package name */
    private final Bundle f37622d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f37623e;

    /* renamed from: f  reason: collision with root package name */
    private final int f37624f;

    public static final class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f37625a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f37626b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int[] f37627c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public final Bundle f37628d = new Bundle();
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f37629e = false;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f37630f;

        public Builder(@NonNull String str) {
            this.f37625a = str;
        }

        @NonNull
        public Builder addExtras(@Nullable Bundle bundle) {
            if (bundle != null) {
                this.f37628d.putAll(bundle);
            }
            return this;
        }

        @NonNull
        public LocalizableRemoteInput build() {
            return new LocalizableRemoteInput(this);
        }

        @NonNull
        public Builder setAllowFreeFormInput(boolean z10) {
            this.f37629e = z10;
            return this;
        }

        @NonNull
        public Builder setChoices(int i10) {
            this.f37627c = null;
            this.f37630f = i10;
            return this;
        }

        @NonNull
        public Builder setLabel(int i10) {
            this.f37626b = i10;
            return this;
        }
    }

    @NonNull
    public j1 createRemoteInput(@NonNull Context context) {
        j1.d a10 = new j1.d(this.f37619a).c(this.f37623e).a(this.f37622d);
        int[] iArr = this.f37621c;
        if (iArr != null) {
            CharSequence[] charSequenceArr = new CharSequence[iArr.length];
            int i10 = 0;
            while (true) {
                int[] iArr2 = this.f37621c;
                if (i10 >= iArr2.length) {
                    break;
                }
                charSequenceArr[i10] = context.getText(iArr2[i10]);
                i10++;
            }
            a10.d(charSequenceArr);
        }
        if (this.f37624f != 0) {
            a10.d(context.getResources().getStringArray(this.f37624f));
        }
        int i11 = this.f37620b;
        if (i11 != 0) {
            a10.e(context.getText(i11));
        }
        return a10.b();
    }

    public boolean getAllowFreeFormInput() {
        return this.f37623e;
    }

    @Nullable
    public int[] getChoices() {
        return this.f37621c;
    }

    @NonNull
    public Bundle getExtras() {
        return this.f37622d;
    }

    public int getLabel() {
        return this.f37620b;
    }

    @NonNull
    public String getResultKey() {
        return this.f37619a;
    }

    private LocalizableRemoteInput(Builder builder) {
        this.f37619a = builder.f37625a;
        this.f37620b = builder.f37626b;
        this.f37621c = builder.f37627c;
        this.f37623e = builder.f37629e;
        this.f37622d = builder.f37628d;
        this.f37624f = builder.f37630f;
    }
}
