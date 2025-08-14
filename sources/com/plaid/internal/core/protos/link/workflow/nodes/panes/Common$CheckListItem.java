package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.plaid.internal.b2;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$CheckListItem extends GeneratedMessageLite<Common$CheckListItem, a> implements b2 {
    /* access modifiers changed from: private */
    public static final Common$CheckListItem DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 4;
    public static final int HEADER_FIELD_NUMBER = 1;
    public static final int ICON_FIELD_NUMBER = 3;
    private static volatile Parser<Common$CheckListItem> PARSER;
    private Common$AttributedLocalizedString description_;
    private Common$LocalizedString header_;
    private Common$RenderedAssetAppearance icon_;

    public static final class a extends GeneratedMessageLite.Builder<Common$CheckListItem, a> implements b2 {
        public a() {
            super(Common$CheckListItem.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$CheckListItem common$CheckListItem = new Common$CheckListItem();
        DEFAULT_INSTANCE = common$CheckListItem;
        GeneratedMessageLite.registerDefaultInstance(Common$CheckListItem.class, common$CheckListItem);
    }

    private Common$CheckListItem() {
    }

    /* access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = null;
    }

    /* access modifiers changed from: private */
    public void clearHeader() {
        this.header_ = null;
    }

    /* access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = null;
    }

    public static Common$CheckListItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeDescription(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.description_;
        if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.description_ = common$AttributedLocalizedString;
        } else {
            this.description_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.description_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeHeader(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.header_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.header_ = common$LocalizedString;
        } else {
            this.header_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.header_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.icon_;
        if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
            this.icon_ = common$RenderedAssetAppearance;
        } else {
            this.icon_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.icon_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$CheckListItem parseDelimitedFrom(InputStream inputStream) {
        return (Common$CheckListItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$CheckListItem parseFrom(ByteBuffer byteBuffer) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$CheckListItem> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDescription(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.description_ = common$AttributedLocalizedString;
    }

    /* access modifiers changed from: private */
    public void setHeader(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.header_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        this.icon_ = common$RenderedAssetAppearance;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$CheckListItem();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0004\u0003\u0000\u0000\u0000\u0001\t\u0003\t\u0004\t", new Object[]{"header_", "icon_", "description_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$CheckListItem> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$CheckListItem.class) {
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

    public Common$AttributedLocalizedString getDescription() {
        Common$AttributedLocalizedString common$AttributedLocalizedString = this.description_;
        return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
    }

    public Common$LocalizedString getHeader() {
        Common$LocalizedString common$LocalizedString = this.header_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public Common$RenderedAssetAppearance getIcon() {
        Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.icon_;
        return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
    }

    public boolean hasDescription() {
        return this.description_ != null;
    }

    public boolean hasHeader() {
        return this.header_ != null;
    }

    public boolean hasIcon() {
        return this.icon_ != null;
    }

    public static a newBuilder(Common$CheckListItem common$CheckListItem) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$CheckListItem);
    }

    public static Common$CheckListItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$CheckListItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$CheckListItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$CheckListItem parseFrom(ByteString byteString) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$CheckListItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$CheckListItem parseFrom(byte[] bArr) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$CheckListItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$CheckListItem parseFrom(InputStream inputStream) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$CheckListItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$CheckListItem parseFrom(CodedInputStream codedInputStream) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$CheckListItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$CheckListItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
