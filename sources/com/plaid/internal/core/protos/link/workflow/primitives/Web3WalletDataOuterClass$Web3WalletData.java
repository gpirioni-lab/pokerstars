package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.jg;
import com.plaid.internal.kg;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Web3WalletDataOuterClass$Web3WalletData extends GeneratedMessageLite<Web3WalletDataOuterClass$Web3WalletData, b> implements MessageLiteOrBuilder {
    public static final int ANDROID_APP_INSTALL_URL_FIELD_NUMBER = 8;
    public static final int BROWSER_APP_INSTALL_URL_FIELD_NUMBER = 12;
    public static final int CHROME_PLUGIN_INSTALL_URL_FIELD_NUMBER = 13;
    /* access modifiers changed from: private */
    public static final Web3WalletDataOuterClass$Web3WalletData DEFAULT_INSTANCE;
    public static final int DISPLAY_URL_FIELD_NUMBER = 4;
    public static final int EDGE_PLUGIN_INSTALL_URL_FIELD_NUMBER = 16;
    public static final int FIREFOX_PLUGIN_INSTALL_URL_FIELD_NUMBER = 14;
    public static final int IOS_APP_INSTALL_URL_FIELD_NUMBER = 7;
    public static final int LINUX_APP_INSTALL_URL_FIELD_NUMBER = 11;
    public static final int LOGO_FIELD_NUMBER = 6;
    public static final int MAC_APP_INSTALL_URL_FIELD_NUMBER = 9;
    private static volatile Parser<Web3WalletDataOuterClass$Web3WalletData> PARSER = null;
    public static final int SAFARI_PLUGIN_INSTALL_URL_FIELD_NUMBER = 15;
    public static final int SHORT_DISPLAY_NAME_FIELD_NUMBER = 3;
    public static final int SOLANA_PLUGIN_ID_FIELD_NUMBER = 25;
    public static final int WALLET_BRAND_ID_FIELD_NUMBER = 17;
    public static final int WALLET_CONNECT_V1_FIELD_NUMBER = 24;
    public static final int WEB3_WALLET_CONNECTION_PROTOCOLS_FIELD_NUMBER = 1;
    public static final int WINDOWS_APP_INSTALL_URL_FIELD_NUMBER = 10;
    private static final Internal.ListAdapter.Converter<Integer, kg> web3WalletConnectionProtocols_converter_ = new a();
    private String androidAppInstallUrl_ = "";
    private String browserAppInstallUrl_ = "";
    private String chromePluginInstallUrl_ = "";
    private String displayUrl_ = "";
    private String edgePluginInstallUrl_ = "";
    private String firefoxPluginInstallUrl_ = "";
    private String iosAppInstallUrl_ = "";
    private String linuxAppInstallUrl_ = "";
    private ByteString logo_ = ByteString.EMPTY;
    private String macAppInstallUrl_ = "";
    private String safariPluginInstallUrl_ = "";
    private String shortDisplayName_ = "";
    private String solanaPluginId_ = "";
    private String walletBrandId_ = "";
    private WalletConnectV1 walletConnectV1_;
    private int web3WalletConnectionProtocolsMemoizedSerializedSize;
    private Internal.IntList web3WalletConnectionProtocols_ = GeneratedMessageLite.emptyIntList();
    private String windowsAppInstallUrl_ = "";

    public static final class WalletConnectV1 extends GeneratedMessageLite<WalletConnectV1, a> implements MessageLiteOrBuilder {
        public static final int ANDROID_CONNECTION_PREFIX_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final WalletConnectV1 DEFAULT_INSTANCE;
        public static final int DESKTOP_CONNECTION_PREFIX_FIELD_NUMBER = 3;
        public static final int IOS_CONNECTION_PREFIX_FIELD_NUMBER = 2;
        private static volatile Parser<WalletConnectV1> PARSER = null;
        public static final int QR_CODE_PREFIX_FIELD_NUMBER = 4;
        private String androidConnectionPrefix_ = "";
        private String desktopConnectionPrefix_ = "";
        private String iosConnectionPrefix_ = "";
        private String qrCodePrefix_ = "";

        public static final class a extends GeneratedMessageLite.Builder<WalletConnectV1, a> implements MessageLiteOrBuilder {
            public a() {
                super(WalletConnectV1.DEFAULT_INSTANCE);
            }
        }

        static {
            WalletConnectV1 walletConnectV1 = new WalletConnectV1();
            DEFAULT_INSTANCE = walletConnectV1;
            GeneratedMessageLite.registerDefaultInstance(WalletConnectV1.class, walletConnectV1);
        }

        private WalletConnectV1() {
        }

        /* access modifiers changed from: private */
        public void clearAndroidConnectionPrefix() {
            this.androidConnectionPrefix_ = getDefaultInstance().getAndroidConnectionPrefix();
        }

        /* access modifiers changed from: private */
        public void clearDesktopConnectionPrefix() {
            this.desktopConnectionPrefix_ = getDefaultInstance().getDesktopConnectionPrefix();
        }

        /* access modifiers changed from: private */
        public void clearIosConnectionPrefix() {
            this.iosConnectionPrefix_ = getDefaultInstance().getIosConnectionPrefix();
        }

        /* access modifiers changed from: private */
        public void clearQrCodePrefix() {
            this.qrCodePrefix_ = getDefaultInstance().getQrCodePrefix();
        }

        public static WalletConnectV1 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static WalletConnectV1 parseDelimitedFrom(InputStream inputStream) {
            return (WalletConnectV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WalletConnectV1 parseFrom(ByteBuffer byteBuffer) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<WalletConnectV1> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setAndroidConnectionPrefix(String str) {
            str.getClass();
            this.androidConnectionPrefix_ = str;
        }

        /* access modifiers changed from: private */
        public void setAndroidConnectionPrefixBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.androidConnectionPrefix_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setDesktopConnectionPrefix(String str) {
            str.getClass();
            this.desktopConnectionPrefix_ = str;
        }

        /* access modifiers changed from: private */
        public void setDesktopConnectionPrefixBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.desktopConnectionPrefix_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setIosConnectionPrefix(String str) {
            str.getClass();
            this.iosConnectionPrefix_ = str;
        }

        /* access modifiers changed from: private */
        public void setIosConnectionPrefixBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.iosConnectionPrefix_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setQrCodePrefix(String str) {
            str.getClass();
            this.qrCodePrefix_ = str;
        }

        /* access modifiers changed from: private */
        public void setQrCodePrefixBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.qrCodePrefix_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (jg.f22597a[methodToInvoke.ordinal()]) {
                case 1:
                    return new WalletConnectV1();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"androidConnectionPrefix_", "iosConnectionPrefix_", "desktopConnectionPrefix_", "qrCodePrefix_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<WalletConnectV1> parser = PARSER;
                    if (parser == null) {
                        synchronized (WalletConnectV1.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public String getAndroidConnectionPrefix() {
            return this.androidConnectionPrefix_;
        }

        public ByteString getAndroidConnectionPrefixBytes() {
            return ByteString.copyFromUtf8(this.androidConnectionPrefix_);
        }

        public String getDesktopConnectionPrefix() {
            return this.desktopConnectionPrefix_;
        }

        public ByteString getDesktopConnectionPrefixBytes() {
            return ByteString.copyFromUtf8(this.desktopConnectionPrefix_);
        }

        public String getIosConnectionPrefix() {
            return this.iosConnectionPrefix_;
        }

        public ByteString getIosConnectionPrefixBytes() {
            return ByteString.copyFromUtf8(this.iosConnectionPrefix_);
        }

        public String getQrCodePrefix() {
            return this.qrCodePrefix_;
        }

        public ByteString getQrCodePrefixBytes() {
            return ByteString.copyFromUtf8(this.qrCodePrefix_);
        }

        public static a newBuilder(WalletConnectV1 walletConnectV1) {
            return (a) DEFAULT_INSTANCE.createBuilder(walletConnectV1);
        }

        public static WalletConnectV1 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (WalletConnectV1) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WalletConnectV1 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static WalletConnectV1 parseFrom(ByteString byteString) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static WalletConnectV1 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static WalletConnectV1 parseFrom(byte[] bArr) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static WalletConnectV1 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static WalletConnectV1 parseFrom(InputStream inputStream) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static WalletConnectV1 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static WalletConnectV1 parseFrom(CodedInputStream codedInputStream) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static WalletConnectV1 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (WalletConnectV1) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public class a implements Internal.ListAdapter.Converter<Integer, kg> {
        public Object convert(Object obj) {
            kg forNumber = kg.forNumber(((Integer) obj).intValue());
            if (forNumber == null) {
                return kg.UNRECOGNIZED;
            }
            return forNumber;
        }
    }

    public static final class b extends GeneratedMessageLite.Builder<Web3WalletDataOuterClass$Web3WalletData, b> implements MessageLiteOrBuilder {
        public b() {
            super(Web3WalletDataOuterClass$Web3WalletData.DEFAULT_INSTANCE);
        }
    }

    static {
        Web3WalletDataOuterClass$Web3WalletData web3WalletDataOuterClass$Web3WalletData = new Web3WalletDataOuterClass$Web3WalletData();
        DEFAULT_INSTANCE = web3WalletDataOuterClass$Web3WalletData;
        GeneratedMessageLite.registerDefaultInstance(Web3WalletDataOuterClass$Web3WalletData.class, web3WalletDataOuterClass$Web3WalletData);
    }

    private Web3WalletDataOuterClass$Web3WalletData() {
    }

    /* access modifiers changed from: private */
    public void addAllWeb3WalletConnectionProtocols(Iterable<? extends kg> iterable) {
        ensureWeb3WalletConnectionProtocolsIsMutable();
        for (kg number : iterable) {
            this.web3WalletConnectionProtocols_.addInt(number.getNumber());
        }
    }

    /* access modifiers changed from: private */
    public void addAllWeb3WalletConnectionProtocolsValue(Iterable<Integer> iterable) {
        ensureWeb3WalletConnectionProtocolsIsMutable();
        for (Integer intValue : iterable) {
            this.web3WalletConnectionProtocols_.addInt(intValue.intValue());
        }
    }

    /* access modifiers changed from: private */
    public void addWeb3WalletConnectionProtocols(kg kgVar) {
        kgVar.getClass();
        ensureWeb3WalletConnectionProtocolsIsMutable();
        this.web3WalletConnectionProtocols_.addInt(kgVar.getNumber());
    }

    /* access modifiers changed from: private */
    public void addWeb3WalletConnectionProtocolsValue(int i10) {
        ensureWeb3WalletConnectionProtocolsIsMutable();
        this.web3WalletConnectionProtocols_.addInt(i10);
    }

    /* access modifiers changed from: private */
    public void clearAndroidAppInstallUrl() {
        this.androidAppInstallUrl_ = getDefaultInstance().getAndroidAppInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearBrowserAppInstallUrl() {
        this.browserAppInstallUrl_ = getDefaultInstance().getBrowserAppInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearChromePluginInstallUrl() {
        this.chromePluginInstallUrl_ = getDefaultInstance().getChromePluginInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearDisplayUrl() {
        this.displayUrl_ = getDefaultInstance().getDisplayUrl();
    }

    /* access modifiers changed from: private */
    public void clearEdgePluginInstallUrl() {
        this.edgePluginInstallUrl_ = getDefaultInstance().getEdgePluginInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearFirefoxPluginInstallUrl() {
        this.firefoxPluginInstallUrl_ = getDefaultInstance().getFirefoxPluginInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearIosAppInstallUrl() {
        this.iosAppInstallUrl_ = getDefaultInstance().getIosAppInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearLinuxAppInstallUrl() {
        this.linuxAppInstallUrl_ = getDefaultInstance().getLinuxAppInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearLogo() {
        this.logo_ = getDefaultInstance().getLogo();
    }

    /* access modifiers changed from: private */
    public void clearMacAppInstallUrl() {
        this.macAppInstallUrl_ = getDefaultInstance().getMacAppInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearSafariPluginInstallUrl() {
        this.safariPluginInstallUrl_ = getDefaultInstance().getSafariPluginInstallUrl();
    }

    /* access modifiers changed from: private */
    public void clearShortDisplayName() {
        this.shortDisplayName_ = getDefaultInstance().getShortDisplayName();
    }

    /* access modifiers changed from: private */
    public void clearSolanaPluginId() {
        this.solanaPluginId_ = getDefaultInstance().getSolanaPluginId();
    }

    /* access modifiers changed from: private */
    public void clearWalletBrandId() {
        this.walletBrandId_ = getDefaultInstance().getWalletBrandId();
    }

    /* access modifiers changed from: private */
    public void clearWalletConnectV1() {
        this.walletConnectV1_ = null;
    }

    /* access modifiers changed from: private */
    public void clearWeb3WalletConnectionProtocols() {
        this.web3WalletConnectionProtocols_ = GeneratedMessageLite.emptyIntList();
    }

    /* access modifiers changed from: private */
    public void clearWindowsAppInstallUrl() {
        this.windowsAppInstallUrl_ = getDefaultInstance().getWindowsAppInstallUrl();
    }

    private void ensureWeb3WalletConnectionProtocolsIsMutable() {
        Internal.IntList intList = this.web3WalletConnectionProtocols_;
        if (!intList.isModifiable()) {
            this.web3WalletConnectionProtocols_ = GeneratedMessageLite.mutableCopy(intList);
        }
    }

    public static Web3WalletDataOuterClass$Web3WalletData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeWalletConnectV1(WalletConnectV1 walletConnectV1) {
        walletConnectV1.getClass();
        WalletConnectV1 walletConnectV12 = this.walletConnectV1_;
        if (walletConnectV12 == null || walletConnectV12 == WalletConnectV1.getDefaultInstance()) {
            this.walletConnectV1_ = walletConnectV1;
        } else {
            this.walletConnectV1_ = (WalletConnectV1) ((WalletConnectV1.a) WalletConnectV1.newBuilder(this.walletConnectV1_).mergeFrom(walletConnectV1)).buildPartial();
        }
    }

    public static b newBuilder() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseDelimitedFrom(InputStream inputStream) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(ByteBuffer byteBuffer) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Web3WalletDataOuterClass$Web3WalletData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAndroidAppInstallUrl(String str) {
        str.getClass();
        this.androidAppInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setAndroidAppInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.androidAppInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setBrowserAppInstallUrl(String str) {
        str.getClass();
        this.browserAppInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setBrowserAppInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.browserAppInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setChromePluginInstallUrl(String str) {
        str.getClass();
        this.chromePluginInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setChromePluginInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.chromePluginInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setDisplayUrl(String str) {
        str.getClass();
        this.displayUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setDisplayUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.displayUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setEdgePluginInstallUrl(String str) {
        str.getClass();
        this.edgePluginInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setEdgePluginInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.edgePluginInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setFirefoxPluginInstallUrl(String str) {
        str.getClass();
        this.firefoxPluginInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setFirefoxPluginInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.firefoxPluginInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setIosAppInstallUrl(String str) {
        str.getClass();
        this.iosAppInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setIosAppInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.iosAppInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setLinuxAppInstallUrl(String str) {
        str.getClass();
        this.linuxAppInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setLinuxAppInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.linuxAppInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setLogo(ByteString byteString) {
        byteString.getClass();
        this.logo_ = byteString;
    }

    /* access modifiers changed from: private */
    public void setMacAppInstallUrl(String str) {
        str.getClass();
        this.macAppInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setMacAppInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.macAppInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setSafariPluginInstallUrl(String str) {
        str.getClass();
        this.safariPluginInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setSafariPluginInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.safariPluginInstallUrl_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setShortDisplayName(String str) {
        str.getClass();
        this.shortDisplayName_ = str;
    }

    /* access modifiers changed from: private */
    public void setShortDisplayNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.shortDisplayName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setSolanaPluginId(String str) {
        str.getClass();
        this.solanaPluginId_ = str;
    }

    /* access modifiers changed from: private */
    public void setSolanaPluginIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.solanaPluginId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setWalletBrandId(String str) {
        str.getClass();
        this.walletBrandId_ = str;
    }

    /* access modifiers changed from: private */
    public void setWalletBrandIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.walletBrandId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setWalletConnectV1(WalletConnectV1 walletConnectV1) {
        walletConnectV1.getClass();
        this.walletConnectV1_ = walletConnectV1;
    }

    /* access modifiers changed from: private */
    public void setWeb3WalletConnectionProtocols(int i10, kg kgVar) {
        kgVar.getClass();
        ensureWeb3WalletConnectionProtocolsIsMutable();
        this.web3WalletConnectionProtocols_.setInt(i10, kgVar.getNumber());
    }

    /* access modifiers changed from: private */
    public void setWeb3WalletConnectionProtocolsValue(int i10, int i11) {
        ensureWeb3WalletConnectionProtocolsIsMutable();
        this.web3WalletConnectionProtocols_.setInt(i10, i11);
    }

    /* access modifiers changed from: private */
    public void setWindowsAppInstallUrl(String str) {
        str.getClass();
        this.windowsAppInstallUrl_ = str;
    }

    /* access modifiers changed from: private */
    public void setWindowsAppInstallUrlBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.windowsAppInstallUrl_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (jg.f22597a[methodToInvoke.ordinal()]) {
            case 1:
                return new Web3WalletDataOuterClass$Web3WalletData();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0000\u0001\u0019\u0011\u0000\u0001\u0000\u0001,\u0003Ȉ\u0004Ȉ\u0006\n\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ\u0018\t\u0019Ȉ", new Object[]{"web3WalletConnectionProtocols_", "shortDisplayName_", "displayUrl_", "logo_", "iosAppInstallUrl_", "androidAppInstallUrl_", "macAppInstallUrl_", "windowsAppInstallUrl_", "linuxAppInstallUrl_", "browserAppInstallUrl_", "chromePluginInstallUrl_", "firefoxPluginInstallUrl_", "safariPluginInstallUrl_", "edgePluginInstallUrl_", "walletBrandId_", "walletConnectV1_", "solanaPluginId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Web3WalletDataOuterClass$Web3WalletData> parser = PARSER;
                if (parser == null) {
                    synchronized (Web3WalletDataOuterClass$Web3WalletData.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public String getAndroidAppInstallUrl() {
        return this.androidAppInstallUrl_;
    }

    public ByteString getAndroidAppInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.androidAppInstallUrl_);
    }

    public String getBrowserAppInstallUrl() {
        return this.browserAppInstallUrl_;
    }

    public ByteString getBrowserAppInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.browserAppInstallUrl_);
    }

    public String getChromePluginInstallUrl() {
        return this.chromePluginInstallUrl_;
    }

    public ByteString getChromePluginInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.chromePluginInstallUrl_);
    }

    public String getDisplayUrl() {
        return this.displayUrl_;
    }

    public ByteString getDisplayUrlBytes() {
        return ByteString.copyFromUtf8(this.displayUrl_);
    }

    public String getEdgePluginInstallUrl() {
        return this.edgePluginInstallUrl_;
    }

    public ByteString getEdgePluginInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.edgePluginInstallUrl_);
    }

    public String getFirefoxPluginInstallUrl() {
        return this.firefoxPluginInstallUrl_;
    }

    public ByteString getFirefoxPluginInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.firefoxPluginInstallUrl_);
    }

    public String getIosAppInstallUrl() {
        return this.iosAppInstallUrl_;
    }

    public ByteString getIosAppInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.iosAppInstallUrl_);
    }

    public String getLinuxAppInstallUrl() {
        return this.linuxAppInstallUrl_;
    }

    public ByteString getLinuxAppInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.linuxAppInstallUrl_);
    }

    public ByteString getLogo() {
        return this.logo_;
    }

    public String getMacAppInstallUrl() {
        return this.macAppInstallUrl_;
    }

    public ByteString getMacAppInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.macAppInstallUrl_);
    }

    public String getSafariPluginInstallUrl() {
        return this.safariPluginInstallUrl_;
    }

    public ByteString getSafariPluginInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.safariPluginInstallUrl_);
    }

    public String getShortDisplayName() {
        return this.shortDisplayName_;
    }

    public ByteString getShortDisplayNameBytes() {
        return ByteString.copyFromUtf8(this.shortDisplayName_);
    }

    public String getSolanaPluginId() {
        return this.solanaPluginId_;
    }

    public ByteString getSolanaPluginIdBytes() {
        return ByteString.copyFromUtf8(this.solanaPluginId_);
    }

    public String getWalletBrandId() {
        return this.walletBrandId_;
    }

    public ByteString getWalletBrandIdBytes() {
        return ByteString.copyFromUtf8(this.walletBrandId_);
    }

    public WalletConnectV1 getWalletConnectV1() {
        WalletConnectV1 walletConnectV1 = this.walletConnectV1_;
        return walletConnectV1 == null ? WalletConnectV1.getDefaultInstance() : walletConnectV1;
    }

    public kg getWeb3WalletConnectionProtocols(int i10) {
        kg forNumber = kg.forNumber(this.web3WalletConnectionProtocols_.getInt(i10));
        if (forNumber == null) {
            return kg.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getWeb3WalletConnectionProtocolsCount() {
        return this.web3WalletConnectionProtocols_.size();
    }

    public List<kg> getWeb3WalletConnectionProtocolsList() {
        return new Internal.ListAdapter(this.web3WalletConnectionProtocols_, web3WalletConnectionProtocols_converter_);
    }

    public int getWeb3WalletConnectionProtocolsValue(int i10) {
        return this.web3WalletConnectionProtocols_.getInt(i10);
    }

    public List<Integer> getWeb3WalletConnectionProtocolsValueList() {
        return this.web3WalletConnectionProtocols_;
    }

    public String getWindowsAppInstallUrl() {
        return this.windowsAppInstallUrl_;
    }

    public ByteString getWindowsAppInstallUrlBytes() {
        return ByteString.copyFromUtf8(this.windowsAppInstallUrl_);
    }

    public boolean hasWalletConnectV1() {
        return this.walletConnectV1_ != null;
    }

    public static b newBuilder(Web3WalletDataOuterClass$Web3WalletData web3WalletDataOuterClass$Web3WalletData) {
        return (b) DEFAULT_INSTANCE.createBuilder(web3WalletDataOuterClass$Web3WalletData);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(ByteString byteString) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(byte[] bArr) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(InputStream inputStream) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(CodedInputStream codedInputStream) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Web3WalletDataOuterClass$Web3WalletData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Web3WalletDataOuterClass$Web3WalletData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
