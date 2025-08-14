package zf;

import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g;
import com.pokerstars.mf.l1;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYREnvironment;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class k implements o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f40966b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40967a = "static";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final String a() {
        PYREnvironment pYREnvironment = g.f31173q;
        if (pYREnvironment == PYREnvironment.PYRE_PR) {
            return q.f39874p0.c().i();
        }
        String substring = pYREnvironment.name().substring(5);
        return "res." + substring + ".pyr";
    }

    private final String b(String str) {
        return str.substring(s.l0(str, ":", 0, false, 6, (Object) null) + 1);
    }

    @NotNull
    public String getKey() {
        return this.f40967a;
    }

    public boolean staticTransformer() {
        return true;
    }

    @NotNull
    public String transform(@NotNull String str) {
        Object obj;
        if (!r.R(str, "brand:", false, 2, (Object) null)) {
            if (!r.R(str, "license:", false, 2, (Object) null)) {
                if (!r.R(str, "country:", false, 2, (Object) null)) {
                    int hashCode = str.hashCode();
                    obj = str;
                    switch (hashCode) {
                        case -2139109937:
                            boolean equals = str.equals("avatar_service");
                            obj = str;
                            if (equals) {
                                obj = a();
                                break;
                            }
                            break;
                        case -2117715995:
                            boolean equals2 = str.equals("withSports");
                            obj = str;
                            if (equals2) {
                                obj = Boolean.valueOf(MfRAMService.R1().R4());
                                break;
                            }
                            break;
                        case -1180236927:
                            boolean equals3 = str.equals("isPROD");
                            obj = str;
                            if (equals3) {
                                obj = MfRAMService.R1().N3();
                                break;
                            }
                            break;
                        case -1097462182:
                            boolean equals4 = str.equals("locale");
                            obj = str;
                            if (equals4) {
                                obj = Configuration.getLocaleCode();
                                break;
                            }
                            break;
                        case -326626137:
                            boolean equals5 = str.equals("isInternalBuild");
                            obj = str;
                            if (equals5) {
                                obj = Boolean.valueOf(PlatformApplicationImpl.isInternalBuild());
                                break;
                            }
                            break;
                        case 635984347:
                            boolean equals6 = str.equals("cdn_env");
                            obj = str;
                            if (equals6) {
                                obj = MfRAMService.R1().u1();
                                break;
                            }
                            break;
                        case 898713299:
                            boolean equals7 = str.equals("withPoker");
                            obj = str;
                            if (equals7) {
                                obj = Boolean.valueOf(MfRAMService.R1().P4());
                                break;
                            }
                            break;
                        case 1705442395:
                            boolean equals8 = str.equals("withCasino");
                            obj = str;
                            if (equals8) {
                                obj = Boolean.valueOf(MfRAMService.R1().O4());
                                break;
                            }
                            break;
                    }
                } else {
                    String b10 = b(r.L(str, "UK", "GB|GG|GI|JE", false, 4, (Object) null));
                    Locale locale = Locale.ROOT;
                    obj = Boolean.valueOf(s.O0(b10.toLowerCase(locale), new String[]{"|"}, false, 0, 6, (Object) null).contains(MfRAMService.R1().q2().c().toLowerCase(locale)));
                }
            } else {
                obj = Boolean.valueOf(s.O0(b(r.L(str, "USA", "USNJ|USPA|USMI", false, 4, (Object) null)).toLowerCase(Locale.ROOT), new String[]{"|"}, false, 0, 6, (Object) null).contains(q.f39874p0.c().o()));
            }
        } else {
            obj = Boolean.valueOf(s.O0(b(str).toUpperCase(Locale.ROOT), new String[]{"|"}, false, 0, 6, (Object) null).contains(l1.f()));
        }
        return obj.toString();
    }
}
