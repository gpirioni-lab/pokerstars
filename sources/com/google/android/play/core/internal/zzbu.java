package com.google.android.play.core.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;

public final class zzbu extends zzbv {
    zzbu(Object obj, Field field, Class cls) {
        super(obj, field, Array.newInstance(cls, 0).getClass());
    }

    private final Class zzf() {
        return zzd().getType().getComponentType();
    }

    public final void zza(Collection collection) {
        int i10;
        Object[] objArr = (Object[]) zzc();
        if (objArr == null) {
            i10 = 0;
        } else {
            i10 = objArr.length;
        }
        Object[] objArr2 = (Object[]) Array.newInstance(zzf(), collection.size() + i10);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        for (Object obj : collection) {
            objArr2[i10] = obj;
            i10++;
        }
        zze(objArr2);
    }

    public final void zzb(Collection collection) {
        int i10;
        Object[] objArr = (Object[]) zzc();
        int i11 = 0;
        if (objArr == null) {
            i10 = 0;
        } else {
            i10 = objArr.length;
        }
        Object[] objArr2 = (Object[]) Array.newInstance(zzf(), i10 + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        for (Object obj : collection) {
            objArr2[i11] = obj;
            i11++;
        }
        zze(objArr2);
    }
}
