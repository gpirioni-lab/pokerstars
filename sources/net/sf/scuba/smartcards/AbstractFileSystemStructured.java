package net.sf.scuba.smartcards;

public abstract class AbstractFileSystemStructured implements FileSystemStructured {
    public static final short MF_ID = 16128;
    private ISOFileInfo fileInfo = null;
    private int length = -1;

    /* renamed from: p2  reason: collision with root package name */
    private int f44024p2 = 0;
    private int selectLe = 256;
    private short selectedFID = 0;
    private CardService service;

    public AbstractFileSystemStructured(CardService cardService) {
        this.service = cardService;
    }

    private CommandAPDU createSelectFileAPDU(int i10, int i11, byte[] bArr, int i12) {
        if (i12 == 0) {
            return new CommandAPDU(0, -92, i10, i11, bArr);
        }
        return new CommandAPDU(0, -92, i10, i11, bArr, i12);
    }

    private void selectFile(byte[] bArr, int i10) throws CardServiceException {
        ResponseAPDU transmit = this.service.transmit(createSelectFileAPDU(i10, this.f44024p2, bArr, this.selectLe));
        int sw = transmit.getSW();
        byte[] data = transmit.getData();
        if (sw == -28672) {
            ISOFileInfo iSOFileInfo = new ISOFileInfo(data);
            this.fileInfo = iSOFileInfo;
            short s10 = iSOFileInfo.fid;
            if (s10 != -1) {
                this.selectedFID = s10;
            }
            int i11 = iSOFileInfo.fileLength;
            if (i11 != -1) {
                this.length = i11;
                return;
            }
            return;
        }
        throw new CardServiceException("File could not be selected.", sw);
    }

    public int getFileLength() throws CardServiceException {
        return this.length;
    }

    public short getSelectedFID() {
        return this.selectedFID;
    }

    public abstract byte[] readBinary(int i10, int i11);

    public void selectAID(byte[] bArr) throws CardServiceException {
        selectFile(bArr, 4);
    }

    public void selectDFRelative(short s10) throws CardServiceException {
        selectFile(s10, 1);
    }

    public void selectEFRelative(short s10) throws CardServiceException {
        selectFile(s10, 2);
    }

    public void selectMF() throws CardServiceException {
        selectFile(0, 0);
    }

    public void selectParent() throws CardServiceException {
        selectFile(0, 3);
    }

    public void selectPath(byte[] bArr) throws CardServiceException {
        selectFile(bArr, 8);
    }

    public void selectPathRelative(byte[] bArr) throws CardServiceException {
        selectFile(bArr, 9);
    }

    public AbstractFileSystemStructured(CardService cardService, boolean z10) {
        int i10 = 0;
        this.service = cardService;
        this.f44024p2 = z10 ? 0 : 12;
        this.selectLe = z10 ? 256 : i10;
    }

    private void selectFile(short s10, int i10) throws CardServiceException {
        byte[] bArr;
        if (s10 == 0) {
            bArr = new byte[0];
        } else {
            bArr = new byte[]{(byte) ((s10 >> 8) & 255), (byte) (s10 & 255)};
        }
        selectFile(bArr, i10);
    }

    public void selectFile(short s10) throws CardServiceException {
        selectFile(s10, 0);
    }
}
