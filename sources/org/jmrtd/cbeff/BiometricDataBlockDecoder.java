package org.jmrtd.cbeff;

import java.io.IOException;
import java.io.InputStream;
import org.jmrtd.cbeff.BiometricDataBlock;

public interface BiometricDataBlockDecoder<B extends BiometricDataBlock> {
    B decode(InputStream inputStream, StandardBiometricHeader standardBiometricHeader, int i10, int i11) throws IOException;
}
