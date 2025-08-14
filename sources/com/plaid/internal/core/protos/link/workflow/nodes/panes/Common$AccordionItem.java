package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.x1;
import com.plaid.internal.y1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$AccordionItem extends GeneratedMessageLite<Common$AccordionItem, a> implements y1 {
    public static final int ATTRIBUTED_DETAIL_FIELD_NUMBER = 4;
    /* access modifiers changed from: private */
    public static final Common$AccordionItem DEFAULT_INSTANCE;
    public static final int DETAIL_FIELD_NUMBER = 3;
    public static final int ICON_FIELD_NUMBER = 1;
    public static final int LABEL_FIELD_NUMBER = 2;
    private static volatile Parser<Common$AccordionItem> PARSER;
    private Common$AttributedLocalizedString attributedDetail_;
    private Common$LocalizedString detail_;
    private Common$RenderedAssetAppearance icon_;
    private Common$LocalizedString label_;

    public static final class a extends GeneratedMessageLite.Builder<Common$AccordionItem, a> implements y1 {
        public a() {
            super(Common$AccordionItem.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$AccordionItem common$AccordionItem = new Common$AccordionItem();
        DEFAULT_INSTANCE = common$AccordionItem;
        GeneratedMessageLite.registerDefaultInstance(Common$AccordionItem.class, common$AccordionItem);
    }

    private Common$AccordionItem() {
    }

    /* access modifiers changed from: private */
    public void clearAttributedDetail() {
        this.attributedDetail_ = null;
    }

    /* access modifiers changed from: private */
    public void clearDetail() {
        this.detail_ = null;
    }

    /* access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = null;
    }

    /* access modifiers changed from: private */
    public void clearLabel() {
        this.label_ = null;
    }

    public static Common$AccordionItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeAttributedDetail(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.attributedDetail_;
        if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.attributedDetail_ = common$AttributedLocalizedString;
        } else {
            this.attributedDetail_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.attributedDetail_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeDetail(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.detail_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.detail_ = common$LocalizedString;
        } else {
            this.detail_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.detail_).mergeFrom(common$LocalizedString)).buildPartial();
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

    /* access modifiers changed from: private */
    public void mergeLabel(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.label_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.label_ = common$LocalizedString;
        } else {
            this.label_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.label_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$AccordionItem parseDelimitedFrom(InputStream inputStream) {
        return (Common$AccordionItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$AccordionItem parseFrom(ByteBuffer byteBuffer) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$AccordionItem> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAttributedDetail(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.attributedDetail_ = common$AttributedLocalizedString;
    }

    /* access modifiers changed from: private */
    public void setDetail(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.detail_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        this.icon_ = common$RenderedAssetAppearance;
    }

    /* access modifiers changed from: private */
    public void setLabel(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.label_ = common$LocalizedString;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$AccordionItem();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t", new Object[]{"icon_", "label_", "detail_", "attributedDetail_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$AccordionItem> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$AccordionItem.class) {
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

    public Common$AttributedLocalizedString getAttributedDetail() {
        Common$AttributedLocalizedString common$AttributedLocalizedString = this.attributedDetail_;
        return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
    }

    public Common$LocalizedString getDetail() {
        Common$LocalizedString common$LocalizedString = this.detail_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public Common$RenderedAssetAppearance getIcon() {
        Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.icon_;
        return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
    }

    public Common$LocalizedString getLabel() {
        Common$LocalizedString common$LocalizedString = this.label_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public boolean hasAttributedDetail() {
        return this.attributedDetail_ != null;
    }

    public boolean hasDetail() {
        return this.detail_ != null;
    }

    public boolean hasIcon() {
        return this.icon_ != null;
    }

    public boolean hasLabel() {
        return this.label_ != null;
    }

    public static a newBuilder(Common$AccordionItem common$AccordionItem) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$AccordionItem);
    }

    public static Common$AccordionItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AccordionItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$AccordionItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$AccordionItem parseFrom(ByteString byteString) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$AccordionItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$AccordionItem parseFrom(byte[] bArr) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$AccordionItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$AccordionItem parseFrom(InputStream inputStream) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$AccordionItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$AccordionItem parseFrom(CodedInputStream codedInputStream) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$AccordionItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$AccordionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
