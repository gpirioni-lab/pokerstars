package kotlin.text;

import org.bouncycastle.asn1.cmc.BodyPartID;

public final /* synthetic */ class x {
    public static /* synthetic */ int a(int i10, int i11) {
        return (int) ((((long) i10) & BodyPartID.bodyIdMax) / (((long) i11) & BodyPartID.bodyIdMax));
    }
}
