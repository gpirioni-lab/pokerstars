package com.urbanairship.channel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.DateUtils;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class AttributeEditor {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f36791a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Clock f36792b;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        String f36793a;

        /* renamed from: b  reason: collision with root package name */
        Object f36794b;

        a(@NonNull String str, @Nullable Object obj) {
            this.f36793a = str;
            this.f36794b = obj;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public AttributeMutation a(long j10) {
            Object obj = this.f36794b;
            if (obj != null) {
                return AttributeMutation.newSetAttributeMutation(this.f36793a, JsonValue.wrapOpt(obj), j10);
            }
            return AttributeMutation.newRemoveAttributeMutation(this.f36793a, j10);
        }
    }

    protected AttributeEditor(@NonNull Clock clock) {
        this.f36792b = clock;
    }

    private boolean a(@NonNull String str) {
        if (UAStringUtil.isEmpty(str)) {
            UALog.e("Attribute fields cannot be empty.", new Object[0]);
            return true;
        } else if (((long) str.length()) <= 1024) {
            return false;
        } else {
            UALog.e("Attribute field inputs cannot be greater than %s characters in length", 1024L);
            return true;
        }
    }

    public void apply() {
        if (this.f36791a.size() != 0) {
            long currentTimeMillis = this.f36792b.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            for (a a10 : this.f36791a) {
                try {
                    arrayList.add(a10.a(currentTimeMillis));
                } catch (IllegalArgumentException e10) {
                    UALog.e(e10, "Invalid attribute mutation.", new Object[0]);
                }
            }
            b(AttributeMutation.collapseMutations(arrayList));
        }
    }

    /* access modifiers changed from: protected */
    public abstract void b(@NonNull List<AttributeMutation> list);

    @NonNull
    public AttributeEditor removeAttribute(@NonNull String str) {
        if (a(str)) {
            return this;
        }
        this.f36791a.add(new a(str, (Object) null));
        return this;
    }

    @NonNull
    public AttributeEditor setAttribute(@NonNull String str, @NonNull String str2) {
        if (!a(str) && !a(str2)) {
            this.f36791a.add(new a(str, str2));
        }
        return this;
    }

    @NonNull
    public AttributeEditor setAttribute(@NonNull String str, int i10) {
        if (a(str)) {
            return this;
        }
        this.f36791a.add(new a(str, Integer.valueOf(i10)));
        return this;
    }

    @NonNull
    public AttributeEditor setAttribute(@NonNull String str, long j10) {
        if (a(str)) {
            return this;
        }
        this.f36791a.add(new a(str, Long.valueOf(j10)));
        return this;
    }

    @NonNull
    public AttributeEditor setAttribute(@NonNull String str, float f10) throws NumberFormatException {
        if (a(str)) {
            return this;
        }
        if (Float.isNaN(f10) || Float.isInfinite(f10)) {
            throw new NumberFormatException("Infinity or NaN: " + f10);
        }
        this.f36791a.add(new a(str, Float.valueOf(f10)));
        return this;
    }

    @NonNull
    public AttributeEditor setAttribute(@NonNull String str, double d10) throws NumberFormatException {
        if (a(str)) {
            return this;
        }
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new NumberFormatException("Infinity or NaN: " + d10);
        }
        this.f36791a.add(new a(str, Double.valueOf(d10)));
        return this;
    }

    @NonNull
    public AttributeEditor setAttribute(@NonNull String str, @NonNull Date date) {
        if (a(str)) {
            return this;
        }
        this.f36791a.add(new a(str, DateUtils.createIso8601TimeStamp(date.getTime())));
        return this;
    }
}
