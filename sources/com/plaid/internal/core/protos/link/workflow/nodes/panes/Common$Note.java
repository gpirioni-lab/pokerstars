package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.f;
import com.plaid.internal.h2;
import com.plaid.internal.i2;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Common$Note extends GeneratedMessageLite<Common$Note, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final Common$Note DEFAULT_INSTANCE;
    public static final int FIXED_WIDTH_FIELD_NUMBER = 3;
    public static final int ICON_FIELD_NUMBER = 6;
    private static volatile Parser<Common$Note> PARSER = null;
    public static final int SIZE_FIELD_NUMBER = 7;
    public static final int SMALL_SIZE_FIELD_NUMBER = 4;
    public static final int SOLID_FIELD_NUMBER = 5;
    public static final int TEXT_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    private boolean fixedWidth_;
    private int icon_;
    private int size_;
    private boolean smallSize_;
    private boolean solid_;
    private Common$LocalizedString text_;
    private int type_;

    public static final class a extends GeneratedMessageLite.Builder<Common$Note, a> implements MessageLiteOrBuilder {
        public a() {
            super(Common$Note.DEFAULT_INSTANCE);
        }
    }

    static {
        Common$Note common$Note = new Common$Note();
        DEFAULT_INSTANCE = common$Note;
        GeneratedMessageLite.registerDefaultInstance(Common$Note.class, common$Note);
    }

    private Common$Note() {
    }

    /* access modifiers changed from: private */
    public void clearFixedWidth() {
        this.fixedWidth_ = false;
    }

    /* access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearSize() {
        this.size_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearSmallSize() {
        this.smallSize_ = false;
    }

    /* access modifiers changed from: private */
    public void clearSolid() {
        this.solid_ = false;
    }

    /* access modifiers changed from: private */
    public void clearText() {
        this.text_ = null;
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static Common$Note getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeText(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        Common$LocalizedString common$LocalizedString2 = this.text_;
        if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
            this.text_ = common$LocalizedString;
        } else {
            this.text_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.text_).mergeFrom(common$LocalizedString)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$Note parseDelimitedFrom(InputStream inputStream) {
        return (Common$Note) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Note parseFrom(ByteBuffer byteBuffer) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$Note> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setFixedWidth(boolean z10) {
        this.fixedWidth_ = z10;
    }

    /* access modifiers changed from: private */
    public void setIcon(f fVar) {
        this.icon_ = fVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setIconValue(int i10) {
        this.icon_ = i10;
    }

    /* access modifiers changed from: private */
    public void setSize(h2 h2Var) {
        this.size_ = h2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setSizeValue(int i10) {
        this.size_ = i10;
    }

    /* access modifiers changed from: private */
    public void setSmallSize(boolean z10) {
        this.smallSize_ = z10;
    }

    /* access modifiers changed from: private */
    public void setSolid(boolean z10) {
        this.solid_ = z10;
    }

    /* access modifiers changed from: private */
    public void setText(Common$LocalizedString common$LocalizedString) {
        common$LocalizedString.getClass();
        this.text_ = common$LocalizedString;
    }

    /* access modifiers changed from: private */
    public void setType(i2 i2Var) {
        this.type_ = i2Var.getNumber();
    }

    /* access modifiers changed from: private */
    public void setTypeValue(int i10) {
        this.type_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$Note();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u0007\u0004\u0007\u0005\u0007\u0006\f\u0007\f", new Object[]{"text_", "type_", "fixedWidth_", "smallSize_", "solid_", "icon_", "size_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$Note> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$Note.class) {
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

    public boolean getFixedWidth() {
        return this.fixedWidth_;
    }

    public f getIcon() {
        f forNumber = f.forNumber(this.icon_);
        if (forNumber == null) {
            return f.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getIconValue() {
        return this.icon_;
    }

    public h2 getSize() {
        h2 forNumber = h2.forNumber(this.size_);
        if (forNumber == null) {
            return h2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getSizeValue() {
        return this.size_;
    }

    public boolean getSmallSize() {
        return this.smallSize_;
    }

    public boolean getSolid() {
        return this.solid_;
    }

    public Common$LocalizedString getText() {
        Common$LocalizedString common$LocalizedString = this.text_;
        return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
    }

    public i2 getType() {
        i2 forNumber = i2.forNumber(this.type_);
        if (forNumber == null) {
            return i2.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getTypeValue() {
        return this.type_;
    }

    public boolean hasText() {
        return this.text_ != null;
    }

    public static a newBuilder(Common$Note common$Note) {
        return (a) DEFAULT_INSTANCE.createBuilder(common$Note);
    }

    public static Common$Note parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Note) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Note parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$Note parseFrom(ByteString byteString) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Common$Note parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$Note parseFrom(byte[] bArr) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$Note parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$Note parseFrom(InputStream inputStream) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Note parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Note parseFrom(CodedInputStream codedInputStream) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$Note parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Note) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
