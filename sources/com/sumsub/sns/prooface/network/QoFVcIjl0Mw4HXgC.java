package com.sumsub.sns.prooface.network;

import java.math.BigInteger;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/prooface/network/QoFVcIjl0Mw4HXgC;", "", "Ljava/security/spec/EllipticCurve;", "wrgwWYmEq4lCRZfeconmk", "Ljava/security/spec/ECParameterSpec;", "rhufr61DvVVf22Pd4Yxnl5Nae", "Ljava/math/BigInteger;", "Ljava/math/BigInteger;", "P", "JZGsHunypk7G5c2xy2nb0z", "N", "B0fr7FxbJnISwe", "A", "dP9JRAvS2rY2YffRj", "B", "ZVOwgrJnWYxfRxrtocAaPD", "Gx", "TP8Es9tZkLy2tCN", "Gy", "<init>", "()V", "idensic-mobile-sdk-prooface_release"}, k = 1, mv = {1, 7, 1})
public final class QoFVcIjl0Mw4HXgC {
    @NotNull
    private static final BigInteger B0fr7FxbJnISwe = new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853948");
    @NotNull
    private static final BigInteger JZGsHunypk7G5c2xy2nb0z = new BigInteger("115792089210356248762697446949407573529996955224135760342422259061068512044369");
    @NotNull
    private static final BigInteger TP8Es9tZkLy2tCN = new BigInteger("36134250956749795798585127919587881956611106672985015071877198253568414405109");
    @NotNull
    private static final BigInteger ZVOwgrJnWYxfRxrtocAaPD = new BigInteger("48439561293906451759052585252797914202762949526041747995844080717082404635286");
    @NotNull
    private static final BigInteger dP9JRAvS2rY2YffRj = new BigInteger("41058363725152142129326129780047268409114441015993725554835256314039467401291");
    @NotNull
    private static final BigInteger rhufr61DvVVf22Pd4Yxnl5Nae = new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951");
    @NotNull
    public static final QoFVcIjl0Mw4HXgC wrgwWYmEq4lCRZfeconmk = new QoFVcIjl0Mw4HXgC();

    private QoFVcIjl0Mw4HXgC() {
    }

    @NotNull
    public final ECParameterSpec rhufr61DvVVf22Pd4Yxnl5Nae() {
        return new ECParameterSpec(wrgwWYmEq4lCRZfeconmk(), new ECPoint(ZVOwgrJnWYxfRxrtocAaPD, TP8Es9tZkLy2tCN), JZGsHunypk7G5c2xy2nb0z, 1);
    }

    @NotNull
    public final EllipticCurve wrgwWYmEq4lCRZfeconmk() {
        return new EllipticCurve(new ECFieldFp(rhufr61DvVVf22Pd4Yxnl5Nae), B0fr7FxbJnISwe, dP9JRAvS2rY2YffRj);
    }
}
