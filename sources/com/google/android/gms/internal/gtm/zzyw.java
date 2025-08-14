package com.google.android.gms.internal.gtm;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.channel.AttributeMutation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

final class zzyw {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zza(zzyu zzyu, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zzd(zzyu, sb2, 0);
        return sb2.toString();
    }

    static void zzb(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            for (Object zzb : (List) obj) {
                zzb(sb2, i10, str, zzb);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry zzb2 : ((Map) obj).entrySet()) {
                zzb(sb2, i10, str, zzb2);
            }
        } else {
            sb2.append(10);
            zzc(i10, sb2);
            if (!str.isEmpty()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Character.toLowerCase(str.charAt(0)));
                for (int i11 = 1; i11 < str.length(); i11++) {
                    char charAt = str.charAt(i11);
                    if (Character.isUpperCase(charAt)) {
                        sb3.append("_");
                    }
                    sb3.append(Character.toLowerCase(charAt));
                }
                str = sb3.toString();
            }
            sb2.append(str);
            if (obj instanceof String) {
                sb2.append(": \"");
                sb2.append(zzzw.zza(new zzua(((String) obj).getBytes(zzxs.zzb))));
                sb2.append('\"');
            } else if (obj instanceof zzud) {
                sb2.append(": \"");
                sb2.append(zzzw.zza((zzud) obj));
                sb2.append('\"');
            } else if (obj instanceof zzxj) {
                sb2.append(" {");
                zzd((zzxj) obj, sb2, i10 + 2);
                sb2.append("\n");
                zzc(i10, sb2);
                sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
            } else if (obj instanceof Map.Entry) {
                sb2.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                int i12 = i10 + 2;
                zzb(sb2, i12, "key", entry.getKey());
                zzb(sb2, i12, "value", entry.getValue());
                sb2.append("\n");
                zzc(i10, sb2);
                sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
            } else {
                sb2.append(": ");
                sb2.append(obj);
            }
        }
    }

    private static void zzc(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(zza, 0, i11);
            i10 -= i11;
        }
    }

    private static void zzd(zzyu zzyu, StringBuilder sb2, int i10) {
        int i11;
        boolean z10;
        Method method;
        Method method2;
        zzyu zzyu2 = zzyu;
        StringBuilder sb3 = sb2;
        int i12 = i10;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzyu.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method3 = declaredMethods[i13];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith(AttributeMutation.ATTRIBUTE_ACTION_SET)) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i11);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb3, i12, substring.substring(0, substring.length() - 4), zzxj.zzaj(method2, zzyu2, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb3, i12, substring.substring(0, substring.length() - 3), zzxj.zzaj(method, zzyu2, new Object[0]));
            } else if (hashSet.contains(AttributeMutation.ATTRIBUTE_ACTION_SET.concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object zzaj = zzxj.zzaj(method4, zzyu2, new Object[0]);
                    if (method5 == null) {
                        if (zzaj instanceof Boolean) {
                            if (!((Boolean) zzaj).booleanValue()) {
                            }
                        } else if (zzaj instanceof Integer) {
                            if (((Integer) zzaj).intValue() == 0) {
                            }
                        } else if (zzaj instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) zzaj).floatValue()) == 0) {
                            }
                        } else if (!(zzaj instanceof Double)) {
                            if (zzaj instanceof String) {
                                z10 = zzaj.equals("");
                            } else if (zzaj instanceof zzud) {
                                z10 = zzaj.equals(zzud.zzb);
                            } else if (zzaj instanceof zzyu) {
                                if (zzaj == ((zzyu) zzaj).zzax()) {
                                }
                            } else if ((zzaj instanceof Enum) && ((Enum) zzaj).ordinal() == 0) {
                            }
                            if (z10) {
                            }
                        } else if (Double.doubleToRawLongBits(((Double) zzaj).doubleValue()) == 0) {
                        }
                    } else if (!((Boolean) zzxj.zzaj(method5, zzyu2, new Object[0])).booleanValue()) {
                    }
                    zzb(sb3, i12, substring, zzaj);
                }
            }
            i11 = 3;
        }
        if (zzyu2 instanceof zzxf) {
            Iterator zzg = ((zzxf) zzyu2).zza.zzg();
            while (zzg.hasNext()) {
                Map.Entry entry2 = (Map.Entry) zzg.next();
                int i14 = ((zzxg) entry2.getKey()).zzb;
                zzb(sb3, i12, "[" + i14 + "]", entry2.getValue());
            }
        }
        zzzz zzzz = ((zzxj) zzyu2).zzc;
        if (zzzz != null) {
            zzzz.zzi(sb3, i12);
        }
    }
}
