package org.bouncycastle.pqc.crypto.sphincsplus;

class NodeEntry {
    final int nodeHeight;
    final byte[] nodeValue;

    NodeEntry(byte[] bArr, int i10) {
        this.nodeValue = bArr;
        this.nodeHeight = i10;
    }
}
