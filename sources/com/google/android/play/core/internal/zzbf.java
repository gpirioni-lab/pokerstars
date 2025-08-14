package com.google.android.play.core.internal;

import android.util.Log;
import com.google.android.play.core.splitinstall.zzn;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

final class zzbf implements zzaz {
    zzbf() {
    }

    static Object zzc(ClassLoader classLoader) {
        return zzbw.zzb(classLoader, "pathList", Object.class).zzc();
    }

    static void zzd(ClassLoader classLoader, Set set) {
        String str;
        if (!set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                File file = (File) it.next();
                String valueOf = String.valueOf(file.getParentFile().getAbsolutePath());
                if (valueOf.length() != 0) {
                    str = "Adding native library parent directory: ".concat(valueOf);
                } else {
                    str = new String("Adding native library parent directory: ");
                }
                Log.d("Splitcompat", str);
                hashSet.add(file.getParentFile());
            }
            zzbu zza = zzbw.zza(zzc(classLoader), "nativeLibraryDirectories", File.class);
            hashSet.removeAll(Arrays.asList((File[]) zza.zzc()));
            synchronized (zzn.class) {
                int size = hashSet.size();
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Adding directories ");
                sb2.append(size);
                Log.d("Splitcompat", sb2.toString());
                zza.zzb(hashSet);
            }
        }
    }

    static boolean zze(ClassLoader classLoader, File file, File file2, boolean z10, zzbe zzbe, String str, zzbd zzbd) {
        String str2;
        ArrayList arrayList = new ArrayList();
        Object zzc = zzc(classLoader);
        zzbu zza = zzbw.zza(zzc, "dexElements", Object.class);
        List<Object> asList = Arrays.asList((Object[]) zza.zzc());
        ArrayList arrayList2 = new ArrayList();
        for (Object zzb : asList) {
            arrayList2.add((File) zzbw.zzb(zzb, str, File.class).zzc());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (z10 || zzbd.zza(zzc, file2, file)) {
            zza.zza(Arrays.asList(zzbe.zza(zzc, new ArrayList(Collections.singleton(file2)), file, arrayList)));
            if (arrayList.isEmpty()) {
                return true;
            }
            zzbt zzbt = new zzbt("DexPathList.makeDexElement failed");
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Log.e("SplitCompat", "DexPathList.makeDexElement failed", (IOException) arrayList.get(i10));
            }
            zzbw.zza(zzc, "dexElementsSuppressedExceptions", IOException.class).zza(arrayList);
            throw zzbt;
        }
        String valueOf = String.valueOf(file2.getPath());
        if (valueOf.length() != 0) {
            str2 = "Should be optimized ".concat(valueOf);
        } else {
            str2 = new String("Should be optimized ");
        }
        Log.w("SplitCompat", str2);
        return false;
    }

    public final void zza(ClassLoader classLoader, Set set) {
        zzd(classLoader, set);
    }

    public final boolean zzb(ClassLoader classLoader, File file, File file2, boolean z10) {
        return zze(classLoader, file, file2, z10, new zzbb(), "zip", new zzbc());
    }
}
