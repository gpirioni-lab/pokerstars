package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Accordion;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Box;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$CheckList;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Disclaimer;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListGroup;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Note;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$OrderedList;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAsset;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Table;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ThreadsListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Touchable;
import com.plaid.internal.d2;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$FlexibleComponent extends GeneratedMessageLite<Common$FlexibleComponent, a> implements a {
    public static final int ACCORDION_FIELD_NUMBER = 14;
    public static final int ASSET_FIELD_NUMBER = 11;
    public static final int ATTRIBUTED_STRING_FIELD_NUMBER = 8;
    public static final int BOX_FIELD_NUMBER = 21;
    public static final int BUTTON_FIELD_NUMBER = 9;
    public static final int CHECK_LIST_FIELD_NUMBER = 18;
    public static final int COMPONENT_ACTION_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Common$FlexibleComponent DEFAULT_INSTANCE;
    public static final int DISCLAIMER_FIELD_NUMBER = 26;
    public static final int DISCLAIMER_TEXT_FIELD_NUMBER = 25;
    public static final int FINE_PRINT_FIELD_NUMBER = 17;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int LIST_GROUP_FIELD_NUMBER = 24;
    public static final int LIST_ITEM_FIELD_NUMBER = 12;
    public static final int NOTE_FIELD_NUMBER = 15;
    public static final int ON_TAP_FIELD_NUMBER = 3;
    public static final int ORDERED_LIST_FIELD_NUMBER = 19;
    private static volatile Parser<Common$FlexibleComponent> PARSER = null;
    public static final int PRIMARY_HEADING_FIELD_NUMBER = 7;
    public static final int SPACING_FIELD_NUMBER = 4;
    public static final int TABLE_FIELD_NUMBER = 16;
    public static final int TEXT_CONTENT_FIELD_NUMBER = 23;
    public static final int TEXT_INPUT_FIELD_NUMBER = 10;
    public static final int THREADS_LIST_ITEM_FIELD_NUMBER = 20;
    public static final int TOUCHABLE_FIELD_NUMBER = 22;
    private int componentAction_;
    private String id_ = "";
    private Common$SDKEvent onTap_;
    private Spacing spacing_;
    private int typeCase_ = 0;
    private Object type_;

    public static final class Spacing extends GeneratedMessageLite<Spacing, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Spacing DEFAULT_INSTANCE;
        public static final int MARGIN_BOTTOM_FIELD_NUMBER = 1;
        public static final int MARGIN_LEFT_FIELD_NUMBER = 2;
        public static final int MARGIN_RIGHT_FIELD_NUMBER = 3;
        public static final int PADDING_BOTTOM_FIELD_NUMBER = 5;
        public static final int PADDING_LEFT_FIELD_NUMBER = 6;
        public static final int PADDING_RIGHT_FIELD_NUMBER = 7;
        public static final int PADDING_TOP_FIELD_NUMBER = 4;
        private static volatile Parser<Spacing> PARSER;
        private float marginBottom_;
        private float marginLeft_;
        private float marginRight_;
        private float paddingBottom_;
        private float paddingLeft_;
        private float paddingRight_;
        private float paddingTop_;

        public static final class a extends GeneratedMessageLite.Builder<Spacing, a> implements MessageLiteOrBuilder {
            public a() {
                super(Spacing.DEFAULT_INSTANCE);
            }
        }

        static {
            Spacing spacing = new Spacing();
            DEFAULT_INSTANCE = spacing;
            GeneratedMessageLite.registerDefaultInstance(Spacing.class, spacing);
        }

        private Spacing() {
        }

        /* access modifiers changed from: private */
        public void clearMarginBottom() {
            this.marginBottom_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearMarginLeft() {
            this.marginLeft_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearMarginRight() {
            this.marginRight_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearPaddingBottom() {
            this.paddingBottom_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearPaddingLeft() {
            this.paddingLeft_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearPaddingRight() {
            this.paddingRight_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearPaddingTop() {
            this.paddingTop_ = 0.0f;
        }

        public static Spacing getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Spacing parseDelimitedFrom(InputStream inputStream) {
            return (Spacing) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Spacing parseFrom(ByteBuffer byteBuffer) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Spacing> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setMarginBottom(float f10) {
            this.marginBottom_ = f10;
        }

        /* access modifiers changed from: private */
        public void setMarginLeft(float f10) {
            this.marginLeft_ = f10;
        }

        /* access modifiers changed from: private */
        public void setMarginRight(float f10) {
            this.marginRight_ = f10;
        }

        /* access modifiers changed from: private */
        public void setPaddingBottom(float f10) {
            this.paddingBottom_ = f10;
        }

        /* access modifiers changed from: private */
        public void setPaddingLeft(float f10) {
            this.paddingLeft_ = f10;
        }

        /* access modifiers changed from: private */
        public void setPaddingRight(float f10) {
            this.paddingRight_ = f10;
        }

        /* access modifiers changed from: private */
        public void setPaddingTop(float f10) {
            this.paddingTop_ = f10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (x1.f23595a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Spacing();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0001\u0002\u0001\u0003\u0001\u0004\u0001\u0005\u0001\u0006\u0001\u0007\u0001", new Object[]{"marginBottom_", "marginLeft_", "marginRight_", "paddingTop_", "paddingBottom_", "paddingLeft_", "paddingRight_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Spacing> parser = PARSER;
                    if (parser == null) {
                        synchronized (Spacing.class) {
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

        public float getMarginBottom() {
            return this.marginBottom_;
        }

        public float getMarginLeft() {
            return this.marginLeft_;
        }

        public float getMarginRight() {
            return this.marginRight_;
        }

        public float getPaddingBottom() {
            return this.paddingBottom_;
        }

        public float getPaddingLeft() {
            return this.paddingLeft_;
        }

        public float getPaddingRight() {
            return this.paddingRight_;
        }

        public float getPaddingTop() {
            return this.paddingTop_;
        }

        public static a newBuilder(Spacing spacing) {
            return (a) DEFAULT_INSTANCE.createBuilder(spacing);
        }

        public static Spacing parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Spacing) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Spacing parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Spacing parseFrom(ByteString byteString) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Spacing parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Spacing parseFrom(byte[] bArr) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Spacing parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Spacing parseFrom(InputStream inputStream) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Spacing parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Spacing parseFrom(CodedInputStream codedInputStream) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Spacing parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Spacing) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Common$FlexibleComponent, a> implements a {
        public a() {
            super(Common$FlexibleComponent.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        PRIMARY_HEADING(7),
        ATTRIBUTED_STRING(8),
        BUTTON(9),
        TEXT_INPUT(10),
        ASSET(11),
        LIST_ITEM(12),
        ACCORDION(14),
        NOTE(15),
        TABLE(16),
        FINE_PRINT(17),
        CHECK_LIST(18),
        ORDERED_LIST(19),
        THREADS_LIST_ITEM(20),
        BOX(21),
        TOUCHABLE(22),
        TEXT_CONTENT(23),
        LIST_GROUP(24),
        DISCLAIMER_TEXT(25),
        DISCLAIMER(26),
        TYPE_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21805a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21805a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return TYPE_NOT_SET;
            }
            switch (i10) {
                case 7:
                    return PRIMARY_HEADING;
                case 8:
                    return ATTRIBUTED_STRING;
                case 9:
                    return BUTTON;
                case 10:
                    return TEXT_INPUT;
                case 11:
                    return ASSET;
                case 12:
                    return LIST_ITEM;
                default:
                    switch (i10) {
                        case 14:
                            return ACCORDION;
                        case 15:
                            return NOTE;
                        case 16:
                            return TABLE;
                        case 17:
                            return FINE_PRINT;
                        case 18:
                            return CHECK_LIST;
                        case 19:
                            return ORDERED_LIST;
                        case 20:
                            return THREADS_LIST_ITEM;
                        case 21:
                            return BOX;
                        case 22:
                            return TOUCHABLE;
                        case 23:
                            return TEXT_CONTENT;
                        case 24:
                            return LIST_GROUP;
                        case 25:
                            return DISCLAIMER_TEXT;
                        case 26:
                            return DISCLAIMER;
                        default:
                            return null;
                    }
            }
        }

        public int getNumber() {
            return this.f21805a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Common$FlexibleComponent common$FlexibleComponent = new Common$FlexibleComponent();
        DEFAULT_INSTANCE = common$FlexibleComponent;
        GeneratedMessageLite.registerDefaultInstance(Common$FlexibleComponent.class, common$FlexibleComponent);
    }

    private Common$FlexibleComponent() {
    }

    /* access modifiers changed from: private */
    public void clearAccordion() {
        if (this.typeCase_ == 14) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearAsset() {
        if (this.typeCase_ == 11) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearAttributedString() {
        if (this.typeCase_ == 8) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearBox() {
        if (this.typeCase_ == 21) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearButton() {
        if (this.typeCase_ == 9) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearCheckList() {
        if (this.typeCase_ == 18) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearComponentAction() {
        this.componentAction_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearDisclaimer() {
        if (this.typeCase_ == 26) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearDisclaimerText() {
        if (this.typeCase_ == 25) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearFinePrint() {
        if (this.typeCase_ == 17) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* access modifiers changed from: private */
    public void clearListGroup() {
        if (this.typeCase_ == 24) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearListItem() {
        if (this.typeCase_ == 12) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearNote() {
        if (this.typeCase_ == 15) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearOnTap() {
        this.onTap_ = null;
    }

    /* access modifiers changed from: private */
    public void clearOrderedList() {
        if (this.typeCase_ == 19) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearPrimaryHeading() {
        if (this.typeCase_ == 7) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearSpacing() {
        this.spacing_ = null;
    }

    /* access modifiers changed from: private */
    public void clearTable() {
        if (this.typeCase_ == 16) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearTextContent() {
        if (this.typeCase_ == 23) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearTextInput() {
        if (this.typeCase_ == 10) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearThreadsListItem() {
        if (this.typeCase_ == 20) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearTouchable() {
        if (this.typeCase_ == 22) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.typeCase_ = 0;
        this.type_ = null;
    }

    public static Common$FlexibleComponent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeAccordion(Common$Accordion common$Accordion) {
        common$Accordion.getClass();
        if (this.typeCase_ != 14 || this.type_ == Common$Accordion.getDefaultInstance()) {
            this.type_ = common$Accordion;
        } else {
            this.type_ = ((Common$Accordion.a) Common$Accordion.newBuilder((Common$Accordion) this.type_).mergeFrom(common$Accordion)).buildPartial();
        }
        this.typeCase_ = 14;
    }

    /* access modifiers changed from: private */
    public void mergeAsset(Common$RenderedAsset common$RenderedAsset) {
        common$RenderedAsset.getClass();
        if (this.typeCase_ != 11 || this.type_ == Common$RenderedAsset.getDefaultInstance()) {
            this.type_ = common$RenderedAsset;
        } else {
            this.type_ = ((Common$RenderedAsset.a) Common$RenderedAsset.newBuilder((Common$RenderedAsset) this.type_).mergeFrom(common$RenderedAsset)).buildPartial();
        }
        this.typeCase_ = 11;
    }

    /* access modifiers changed from: private */
    public void mergeAttributedString(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        if (this.typeCase_ != 8 || this.type_ == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.type_ = common$AttributedLocalizedString;
        } else {
            this.type_ = ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder((Common$AttributedLocalizedString) this.type_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
        this.typeCase_ = 8;
    }

    /* access modifiers changed from: private */
    public void mergeBox(Common$Box common$Box) {
        common$Box.getClass();
        if (this.typeCase_ != 21 || this.type_ == Common$Box.getDefaultInstance()) {
            this.type_ = common$Box;
        } else {
            this.type_ = ((Common$Box.d) Common$Box.newBuilder((Common$Box) this.type_).mergeFrom(common$Box)).buildPartial();
        }
        this.typeCase_ = 21;
    }

    /* access modifiers changed from: private */
    public void mergeButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        if (this.typeCase_ != 9 || this.type_ == Common$ButtonContent.getDefaultInstance()) {
            this.type_ = common$ButtonContent;
        } else {
            this.type_ = ((Common$ButtonContent.a) Common$ButtonContent.newBuilder((Common$ButtonContent) this.type_).mergeFrom(common$ButtonContent)).buildPartial();
        }
        this.typeCase_ = 9;
    }

    /* access modifiers changed from: private */
    public void mergeCheckList(Common$CheckList common$CheckList) {
        common$CheckList.getClass();
        if (this.typeCase_ != 18 || this.type_ == Common$CheckList.getDefaultInstance()) {
            this.type_ = common$CheckList;
        } else {
            this.type_ = ((Common$CheckList.a) Common$CheckList.newBuilder((Common$CheckList) this.type_).mergeFrom(common$CheckList)).buildPartial();
        }
        this.typeCase_ = 18;
    }

    /* access modifiers changed from: private */
    public void mergeDisclaimer(Common$Disclaimer common$Disclaimer) {
        common$Disclaimer.getClass();
        if (this.typeCase_ != 26 || this.type_ == Common$Disclaimer.getDefaultInstance()) {
            this.type_ = common$Disclaimer;
        } else {
            this.type_ = ((Common$Disclaimer.a) Common$Disclaimer.newBuilder((Common$Disclaimer) this.type_).mergeFrom(common$Disclaimer)).buildPartial();
        }
        this.typeCase_ = 26;
    }

    /* access modifiers changed from: private */
    public void mergeDisclaimerText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        if (this.typeCase_ != 25 || this.type_ == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.type_ = common$AttributedLocalizedString;
        } else {
            this.type_ = ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder((Common$AttributedLocalizedString) this.type_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
        this.typeCase_ = 25;
    }

    /* access modifiers changed from: private */
    public void mergeFinePrint(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        if (this.typeCase_ != 17 || this.type_ == Common$AttributedLocalizedString.getDefaultInstance()) {
            this.type_ = common$AttributedLocalizedString;
        } else {
            this.type_ = ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder((Common$AttributedLocalizedString) this.type_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
        }
        this.typeCase_ = 17;
    }

    /* access modifiers changed from: private */
    public void mergeListGroup(Common$ListGroup common$ListGroup) {
        common$ListGroup.getClass();
        if (this.typeCase_ != 24 || this.type_ == Common$ListGroup.getDefaultInstance()) {
            this.type_ = common$ListGroup;
        } else {
            this.type_ = ((Common$ListGroup.a) Common$ListGroup.newBuilder((Common$ListGroup) this.type_).mergeFrom(common$ListGroup)).buildPartial();
        }
        this.typeCase_ = 24;
    }

    /* access modifiers changed from: private */
    public void mergeListItem(Common$ListItem common$ListItem) {
        common$ListItem.getClass();
        if (this.typeCase_ != 12 || this.type_ == Common$ListItem.getDefaultInstance()) {
            this.type_ = common$ListItem;
        } else {
            this.type_ = ((Common$ListItem.a) Common$ListItem.newBuilder((Common$ListItem) this.type_).mergeFrom(common$ListItem)).buildPartial();
        }
        this.typeCase_ = 12;
    }

    /* access modifiers changed from: private */
    public void mergeNote(Common$Note common$Note) {
        common$Note.getClass();
        if (this.typeCase_ != 15 || this.type_ == Common$Note.getDefaultInstance()) {
            this.type_ = common$Note;
        } else {
            this.type_ = ((Common$Note.a) Common$Note.newBuilder((Common$Note) this.type_).mergeFrom(common$Note)).buildPartial();
        }
        this.typeCase_ = 15;
    }

    /* access modifiers changed from: private */
    public void mergeOnTap(Common$SDKEvent common$SDKEvent) {
        common$SDKEvent.getClass();
        Common$SDKEvent common$SDKEvent2 = this.onTap_;
        if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
            this.onTap_ = common$SDKEvent;
        } else {
            this.onTap_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onTap_).mergeFrom(common$SDKEvent)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeOrderedList(Common$OrderedList common$OrderedList) {
        common$OrderedList.getClass();
        if (this.typeCase_ != 19 || this.type_ == Common$OrderedList.getDefaultInstance()) {
            this.type_ = common$OrderedList;
        } else {
            this.type_ = ((Common$OrderedList.a) Common$OrderedList.newBuilder((Common$OrderedList) this.type_).mergeFrom(common$OrderedList)).buildPartial();
        }
        this.typeCase_ = 19;
    }

    /* access modifiers changed from: private */
    public void mergePrimaryHeading(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        if (this.typeCase_ != 7 || this.type_ == Common$LocalizedString.getDefaultInstance()) {
            this.type_ = common$LocalizedString;
        } else {
            this.type_ = ((Common$LocalizedString.a) Common$LocalizedString.newBuilder((Common$LocalizedString) this.type_).mergeFrom(common$LocalizedString)).buildPartial();
        }
        this.typeCase_ = 7;
    }

    /* access modifiers changed from: private */
    public void mergeSpacing(Spacing spacing) {
        spacing.getClass();
        Spacing spacing2 = this.spacing_;
        if (spacing2 == null || spacing2 == Spacing.getDefaultInstance()) {
            this.spacing_ = spacing;
        } else {
            this.spacing_ = (Spacing) ((Spacing.a) Spacing.newBuilder(this.spacing_).mergeFrom(spacing)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeTable(Common$Table common$Table) {
        common$Table.getClass();
        if (this.typeCase_ != 16 || this.type_ == Common$Table.getDefaultInstance()) {
            this.type_ = common$Table;
        } else {
            this.type_ = ((Common$Table.a) Common$Table.newBuilder((Common$Table) this.type_).mergeFrom(common$Table)).buildPartial();
        }
        this.typeCase_ = 16;
    }

    /* access modifiers changed from: private */
    public void mergeTextContent(Common$TextContent common$TextContent) {
        common$TextContent.getClass();
        if (this.typeCase_ != 23 || this.type_ == Common$TextContent.getDefaultInstance()) {
            this.type_ = common$TextContent;
        } else {
            this.type_ = ((Common$TextContent.c) Common$TextContent.newBuilder((Common$TextContent) this.type_).mergeFrom(common$TextContent)).buildPartial();
        }
        this.typeCase_ = 23;
    }

    /* access modifiers changed from: private */
    public void mergeTextInput(Common$TextInput common$TextInput) {
        common$TextInput.getClass();
        if (this.typeCase_ != 10 || this.type_ == Common$TextInput.getDefaultInstance()) {
            this.type_ = common$TextInput;
        } else {
            this.type_ = ((Common$TextInput.b) Common$TextInput.newBuilder((Common$TextInput) this.type_).mergeFrom(common$TextInput)).buildPartial();
        }
        this.typeCase_ = 10;
    }

    /* access modifiers changed from: private */
    public void mergeThreadsListItem(Common$ThreadsListItem common$ThreadsListItem) {
        common$ThreadsListItem.getClass();
        if (this.typeCase_ != 20 || this.type_ == Common$ThreadsListItem.getDefaultInstance()) {
            this.type_ = common$ThreadsListItem;
        } else {
            this.type_ = ((Common$ThreadsListItem.a) Common$ThreadsListItem.newBuilder((Common$ThreadsListItem) this.type_).mergeFrom(common$ThreadsListItem)).buildPartial();
        }
        this.typeCase_ = 20;
    }

    /* access modifiers changed from: private */
    public void mergeTouchable(Common$Touchable common$Touchable) {
        common$Touchable.getClass();
        if (this.typeCase_ != 22 || this.type_ == Common$Touchable.getDefaultInstance()) {
            this.type_ = common$Touchable;
        } else {
            this.type_ = ((Common$Touchable.a) Common$Touchable.newBuilder((Common$Touchable) this.type_).mergeFrom(common$Touchable)).buildPartial();
        }
        this.typeCase_ = 22;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$FlexibleComponent parseDelimitedFrom(InputStream inputStream) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$FlexibleComponent parseFrom(ByteBuffer byteBuffer) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$FlexibleComponent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAccordion(Common$Accordion common$Accordion) {
        common$Accordion.getClass();
        this.type_ = common$Accordion;
        this.typeCase_ = 14;
    }

    /* access modifiers changed from: private */
    public void setAsset(Common$RenderedAsset common$RenderedAsset) {
        common$RenderedAsset.getClass();
        this.type_ = common$RenderedAsset;
        this.typeCase_ = 11;
    }

    /* access modifiers changed from: private */
    public void setAttributedString(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.type_ = common$AttributedLocalizedString;
        this.typeCase_ = 8;
    }

    /* access modifiers changed from: private */
    public void setBox(Common$Box common$Box) {
        common$Box.getClass();
        this.type_ = common$Box;
        this.typeCase_ = 21;
    }

    /* access modifiers changed from: private */
    public void setButton(Common$ButtonContent common$ButtonContent) {
        common$ButtonContent.getClass();
        this.type_ = common$ButtonContent;
        this.typeCase_ = 9;
    }

    /* access modifiers changed from: private */
    public void setCheckList(Common$CheckList common$CheckList) {
        common$CheckList.getClass();
        this.type_ = common$CheckList;
        this.typeCase_ = 18;
    }

    /* access modifiers changed from: private */
    public void setComponentAction(d2 d2Var) {
        this.componentAction_ = d2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setComponentActionValue(int i10) {
        this.componentAction_ = i10;
    }

    /* access modifiers changed from: private */
    public void setDisclaimer(Common$Disclaimer common$Disclaimer) {
        common$Disclaimer.getClass();
        this.type_ = common$Disclaimer;
        this.typeCase_ = 26;
    }

    /* access modifiers changed from: private */
    public void setDisclaimerText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.type_ = common$AttributedLocalizedString;
        this.typeCase_ = 25;
    }

    /* access modifiers changed from: private */
    public void setFinePrint(Common$AttributedLocalizedString common$AttributedLocalizedString) {
        common$AttributedLocalizedString.getClass();
        this.type_ = common$AttributedLocalizedString;
        this.typeCase_ = 17;
    }

    /* access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* access modifiers changed from: private */
    public void setIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.id_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setListGroup(Common$ListGroup common$ListGroup) {
        common$ListGroup.getClass();
        this.type_ = common$ListGroup;
        this.typeCase_ = 24;
    }

    /* access modifiers changed from: private */
    public void setListItem(Common$ListItem common$ListItem) {
        common$ListItem.getClass();
        this.type_ = common$ListItem;
        this.typeCase_ = 12;
    }

    /* access modifiers changed from: private */
    public void setNote(Common$Note common$Note) {
        common$Note.getClass();
        this.type_ = common$Note;
        this.typeCase_ = 15;
    }

    /* access modifiers changed from: private */
    public void setOnTap(Common$SDKEvent common$SDKEvent) {
        common$SDKEvent.getClass();
        this.onTap_ = common$SDKEvent;
    }

    /* access modifiers changed from: private */
    public void setOrderedList(Common$OrderedList common$OrderedList) {
        common$OrderedList.getClass();
        this.type_ = common$OrderedList;
        this.typeCase_ = 19;
    }

    /* access modifiers changed from: private */
    public void setPrimaryHeading(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.type_ = common$LocalizedString;
        this.typeCase_ = 7;
    }

    /* access modifiers changed from: private */
    public void setSpacing(Spacing spacing) {
        spacing.getClass();
        this.spacing_ = spacing;
    }

    /* access modifiers changed from: private */
    public void setTable(Common$Table common$Table) {
        common$Table.getClass();
        this.type_ = common$Table;
        this.typeCase_ = 16;
    }

    /* access modifiers changed from: private */
    public void setTextContent(Common$TextContent common$TextContent) {
        common$TextContent.getClass();
        this.type_ = common$TextContent;
        this.typeCase_ = 23;
    }

    /* access modifiers changed from: private */
    public void setTextInput(Common$TextInput common$TextInput) {
        common$TextInput.getClass();
        this.type_ = common$TextInput;
        this.typeCase_ = 10;
    }

    /* access modifiers changed from: private */
    public void setThreadsListItem(Common$ThreadsListItem common$ThreadsListItem) {
        common$ThreadsListItem.getClass();
        this.type_ = common$ThreadsListItem;
        this.typeCase_ = 20;
    }

    /* access modifiers changed from: private */
    public void setTouchable(Common$Touchable common$Touchable) {
        common$Touchable.getClass();
        this.type_ = common$Touchable;
        this.typeCase_ = 22;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Class<Common$AttributedLocalizedString> cls = Common$AttributedLocalizedString.class;
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$FlexibleComponent();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0017\u0001\u0000\u0001\u001a\u0017\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\t\u0004\t\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0017<\u0000\u0018<\u0000\u0019<\u0000\u001a<\u0000", new Object[]{"type_", "typeCase_", "id_", "componentAction_", "onTap_", "spacing_", Common$LocalizedString.class, cls, Common$ButtonContent.class, Common$TextInput.class, Common$RenderedAsset.class, Common$ListItem.class, Common$Accordion.class, Common$Note.class, Common$Table.class, cls, Common$CheckList.class, Common$OrderedList.class, Common$ThreadsListItem.class, Common$Box.class, Common$Touchable.class, Common$TextContent.class, Common$ListGroup.class, cls, Common$Disclaimer.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$FlexibleComponent> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$FlexibleComponent.class) {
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

    public Common$Accordion getAccordion() {
        if (this.typeCase_ == 14) {
            return (Common$Accordion) this.type_;
        }
        return Common$Accordion.getDefaultInstance();
    }

    public Common$RenderedAsset getAsset() {
        if (this.typeCase_ == 11) {
            return (Common$RenderedAsset) this.type_;
        }
        return Common$RenderedAsset.getDefaultInstance();
    }

    public Common$AttributedLocalizedString getAttributedString() {
        if (this.typeCase_ == 8) {
            return (Common$AttributedLocalizedString) this.type_;
        }
        return Common$AttributedLocalizedString.getDefaultInstance();
    }

    public Common$Box getBox() {
        if (this.typeCase_ == 21) {
            return (Common$Box) this.type_;
        }
        return Common$Box.getDefaultInstance();
    }

    public Common$ButtonContent getButton() {
        if (this.typeCase_ == 9) {
            return (Common$ButtonContent) this.type_;
        }
        return Common$ButtonContent.getDefaultInstance();
    }

    public Common$CheckList getCheckList() {
        if (this.typeCase_ == 18) {
            return (Common$CheckList) this.type_;
        }
        return Common$CheckList.getDefaultInstance();
    }

    public d2 getComponentAction() {
        d2 forNumber = d2.forNumber(this.componentAction_);
        if (forNumber == null) {
            return d2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getComponentActionValue() {
        return this.componentAction_;
    }

    public Common$Disclaimer getDisclaimer() {
        if (this.typeCase_ == 26) {
            return (Common$Disclaimer) this.type_;
        }
        return Common$Disclaimer.getDefaultInstance();
    }

    public Common$AttributedLocalizedString getDisclaimerText() {
        if (this.typeCase_ == 25) {
            return (Common$AttributedLocalizedString) this.type_;
        }
        return Common$AttributedLocalizedString.getDefaultInstance();
    }

    public Common$AttributedLocalizedString getFinePrint() {
        if (this.typeCase_ == 17) {
            return (Common$AttributedLocalizedString) this.type_;
        }
        return Common$AttributedLocalizedString.getDefaultInstance();
    }

    public String getId() {
        return this.id_;
    }

    public ByteString getIdBytes() {
        return ByteString.copyFromUtf8(this.id_);
    }

    public Common$ListGroup getListGroup() {
        if (this.typeCase_ == 24) {
            return (Common$ListGroup) this.type_;
        }
        return Common$ListGroup.getDefaultInstance();
    }

    public Common$ListItem getListItem() {
        if (this.typeCase_ == 12) {
            return (Common$ListItem) this.type_;
        }
        return Common$ListItem.getDefaultInstance();
    }

    public Common$Note getNote() {
        if (this.typeCase_ == 15) {
            return (Common$Note) this.type_;
        }
        return Common$Note.getDefaultInstance();
    }

    public Common$SDKEvent getOnTap() {
        Common$SDKEvent common$SDKEvent = this.onTap_;
        return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
    }

    public Common$OrderedList getOrderedList() {
        if (this.typeCase_ == 19) {
            return (Common$OrderedList) this.type_;
        }
        return Common$OrderedList.getDefaultInstance();
    }

    public Common$LocalizedString getPrimaryHeading() {
        if (this.typeCase_ == 7) {
            return (Common$LocalizedString) this.type_;
        }
        return Common$LocalizedString.getDefaultInstance();
    }

    public Spacing getSpacing() {
        Spacing spacing = this.spacing_;
        return spacing == null ? Spacing.getDefaultInstance() : spacing;
    }

    public Common$Table getTable() {
        if (this.typeCase_ == 16) {
            return (Common$Table) this.type_;
        }
        return Common$Table.getDefaultInstance();
    }

    public Common$TextContent getTextContent() {
        if (this.typeCase_ == 23) {
            return (Common$TextContent) this.type_;
        }
        return Common$TextContent.getDefaultInstance();
    }

    public Common$TextInput getTextInput() {
        if (this.typeCase_ == 10) {
            return (Common$TextInput) this.type_;
        }
        return Common$TextInput.getDefaultInstance();
    }

    public Common$ThreadsListItem getThreadsListItem() {
        if (this.typeCase_ == 20) {
            return (Common$ThreadsListItem) this.type_;
        }
        return Common$ThreadsListItem.getDefaultInstance();
    }

    public Common$Touchable getTouchable() {
        if (this.typeCase_ == 22) {
            return (Common$Touchable) this.type_;
        }
        return Common$Touchable.getDefaultInstance();
    }

    public b getTypeCase() {
        return b.forNumber(this.typeCase_);
    }

    public boolean hasAccordion() {
        return this.typeCase_ == 14;
    }

    public boolean hasAsset() {
        return this.typeCase_ == 11;
    }

    public boolean hasAttributedString() {
        return this.typeCase_ == 8;
    }

    public boolean hasBox() {
        return this.typeCase_ == 21;
    }

    public boolean hasButton() {
        return this.typeCase_ == 9;
    }

    public boolean hasCheckList() {
        return this.typeCase_ == 18;
    }

    public boolean hasDisclaimer() {
        return this.typeCase_ == 26;
    }

    public boolean hasDisclaimerText() {
        return this.typeCase_ == 25;
    }

    public boolean hasFinePrint() {
        return this.typeCase_ == 17;
    }

    public boolean hasListGroup() {
        return this.typeCase_ == 24;
    }

    public boolean hasListItem() {
        return this.typeCase_ == 12;
    }

    public boolean hasNote() {
        return this.typeCase_ == 15;
    }

    public boolean hasOnTap() {
        return this.onTap_ != null;
    }

    public boolean hasOrderedList() {
        return this.typeCase_ == 19;
    }

    public boolean hasPrimaryHeading() {
        return this.typeCase_ == 7;
    }

    public boolean hasSpacing() {
        return this.spacing_ != null;
    }

    public boolean hasTable() {
        return this.typeCase_ == 16;
    }

    public boolean hasTextContent() {
        return this.typeCase_ == 23;
    }

    public boolean hasTextInput() {
        return this.typeCase_ == 10;
    }

    public boolean hasThreadsListItem() {
        return this.typeCase_ == 20;
    }

    public boolean hasTouchable() {
        return this.typeCase_ == 22;
    }

    public static a newBuilder(Common$FlexibleComponent common$FlexibleComponent) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$FlexibleComponent);
    }

    public static Common$FlexibleComponent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$FlexibleComponent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$FlexibleComponent parseFrom(ByteString byteString) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$FlexibleComponent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$FlexibleComponent parseFrom(byte[] bArr) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$FlexibleComponent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$FlexibleComponent parseFrom(InputStream inputStream) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$FlexibleComponent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$FlexibleComponent parseFrom(CodedInputStream codedInputStream) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$FlexibleComponent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$FlexibleComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
