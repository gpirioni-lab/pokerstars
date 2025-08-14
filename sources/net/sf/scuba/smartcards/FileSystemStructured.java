package net.sf.scuba.smartcards;

public interface FileSystemStructured {
    FileInfo[] getSelectedPath() throws CardServiceException;

    byte[] readBinary(int i10, int i11) throws CardServiceException;

    void selectFile(short s10) throws CardServiceException;
}
