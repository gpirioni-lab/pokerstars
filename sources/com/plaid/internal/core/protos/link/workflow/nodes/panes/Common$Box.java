package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.x1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Common$Box extends GeneratedMessageLite<Common$Box, d> implements MessageLiteOrBuilder {
    public static final int AS_FIELD_NUMBER = 7;
    public static final int BORDER_BOTTOM_FIELD_NUMBER = 4;
    public static final int BORDER_COLOR_FIELD_NUMBER = 8;
    public static final int BORDER_LEFT_FIELD_NUMBER = 5;
    public static final int BORDER_RIGHT_FIELD_NUMBER = 3;
    public static final int BORDER_TOP_FIELD_NUMBER = 2;
    public static final int COMPONENTS_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final Common$Box DEFAULT_INSTANCE;
    public static final int DISPLAY_FIELD_NUMBER = 6;
    private static volatile Parser<Common$Box> PARSER;
    private int as_;
    private int borderBottom_;
    private int borderColor_;
    private int borderLeft_;
    private int borderRight_;
    private int borderTop_;
    private Internal.ProtobufList<Common$FlexibleComponent> components_ = GeneratedMessageLite.emptyProtobufList();
    private int display_;

    public enum a implements Internal.EnumLite {
        AS_DIV(0),
        AS_SPAN(1),
        UNRECOGNIZED(-1);
        
        public static final int AS_DIV_VALUE = 0;
        public static final int AS_SPAN_VALUE = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<a> f21786b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21788a;

        /* renamed from: com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Box$a$a  reason: collision with other inner class name */
        public class C0314a implements Internal.EnumLiteMap<a> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return a.forNumber(i10);
            }
        }

        public static final class b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21789a = null;

            static {
                f21789a = new b();
            }

            public boolean isInRange(int i10) {
                return a.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21786b = new C0314a();
        }

        /* access modifiers changed from: public */
        a(int i10) {
            this.f21788a = i10;
        }

        public static a forNumber(int i10) {
            if (i10 == 0) {
                return AS_DIV;
            }
            if (i10 != 1) {
                return null;
            }
            return AS_SPAN;
        }

        public static Internal.EnumLiteMap<a> internalGetValueMap() {
            return f21786b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.f21789a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21788a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static a valueOf(int i10) {
            return forNumber(i10);
        }
    }

    public enum b implements Internal.EnumLite {
        BORDER_NONE(0),
        BORDER_STANDARD(1),
        UNRECOGNIZED(-1);
        
        public static final int BORDER_NONE_VALUE = 0;
        public static final int BORDER_STANDARD_VALUE = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<b> f21790b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21792a;

        public class a implements Internal.EnumLiteMap<b> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return b.forNumber(i10);
            }
        }

        /* renamed from: com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Box$b$b  reason: collision with other inner class name */
        public static final class C0315b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21793a = null;

            static {
                f21793a = new C0315b();
            }

            public boolean isInRange(int i10) {
                return b.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21790b = new a();
        }

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21792a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return BORDER_NONE;
            }
            if (i10 != 1) {
                return null;
            }
            return BORDER_STANDARD;
        }

        public static Internal.EnumLiteMap<b> internalGetValueMap() {
            return f21790b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return C0315b.f21793a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21792a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    public enum c implements Internal.EnumLite {
        BORDER_COLOR_CONTRAST_DEFAULT(0),
        BORDER_COLOR_CONTRAST_LOW(1),
        BORDER_COLOR_CONTRAST_HIGH(2),
        BORDER_COLOR_STATE_DEFAULT(3),
        BORDER_COLOR_STATE_ERROR(4),
        BORDER_COLOR_STATE_INFO(5),
        BORDER_COLOR_STATE_SUCCESS(6),
        BORDER_COLOR_STATE_WARNING(7),
        BORDER_COLOR_STATUS_DEFAULT(8),
        BORDER_COLOR_STATUS_ERROR(9),
        BORDER_COLOR_STATUS_INFO(10),
        BORDER_COLOR_STATUS_SUCCESS(11),
        BORDER_COLOR_STATUS_WARNING(12),
        UNRECOGNIZED(-1);
        
        public static final int BORDER_COLOR_CONTRAST_DEFAULT_VALUE = 0;
        public static final int BORDER_COLOR_CONTRAST_HIGH_VALUE = 2;
        public static final int BORDER_COLOR_CONTRAST_LOW_VALUE = 1;
        public static final int BORDER_COLOR_STATE_DEFAULT_VALUE = 3;
        public static final int BORDER_COLOR_STATE_ERROR_VALUE = 4;
        public static final int BORDER_COLOR_STATE_INFO_VALUE = 5;
        public static final int BORDER_COLOR_STATE_SUCCESS_VALUE = 6;
        public static final int BORDER_COLOR_STATE_WARNING_VALUE = 7;
        public static final int BORDER_COLOR_STATUS_DEFAULT_VALUE = 8;
        public static final int BORDER_COLOR_STATUS_ERROR_VALUE = 9;
        public static final int BORDER_COLOR_STATUS_INFO_VALUE = 10;
        public static final int BORDER_COLOR_STATUS_SUCCESS_VALUE = 11;
        public static final int BORDER_COLOR_STATUS_WARNING_VALUE = 12;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<c> f21794b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21796a;

        public class a implements Internal.EnumLiteMap<c> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return c.forNumber(i10);
            }
        }

        public static final class b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21797a = null;

            static {
                f21797a = new b();
            }

            public boolean isInRange(int i10) {
                return c.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21794b = new a();
        }

        /* access modifiers changed from: public */
        c(int i10) {
            this.f21796a = i10;
        }

        public static c forNumber(int i10) {
            switch (i10) {
                case 0:
                    return BORDER_COLOR_CONTRAST_DEFAULT;
                case 1:
                    return BORDER_COLOR_CONTRAST_LOW;
                case 2:
                    return BORDER_COLOR_CONTRAST_HIGH;
                case 3:
                    return BORDER_COLOR_STATE_DEFAULT;
                case 4:
                    return BORDER_COLOR_STATE_ERROR;
                case 5:
                    return BORDER_COLOR_STATE_INFO;
                case 6:
                    return BORDER_COLOR_STATE_SUCCESS;
                case 7:
                    return BORDER_COLOR_STATE_WARNING;
                case 8:
                    return BORDER_COLOR_STATUS_DEFAULT;
                case 9:
                    return BORDER_COLOR_STATUS_ERROR;
                case 10:
                    return BORDER_COLOR_STATUS_INFO;
                case 11:
                    return BORDER_COLOR_STATUS_SUCCESS;
                case 12:
                    return BORDER_COLOR_STATUS_WARNING;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<c> internalGetValueMap() {
            return f21794b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.f21797a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21796a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static c valueOf(int i10) {
            return forNumber(i10);
        }
    }

    public static final class d extends GeneratedMessageLite.Builder<Common$Box, d> implements MessageLiteOrBuilder {
        public d() {
            super(Common$Box.DEFAULT_INSTANCE);
        }
    }

    public enum e implements Internal.EnumLite {
        DISPLAY_INLINE(0),
        DISPLAY_BLOCK(1),
        DISPLAY_INLINE_BLOCK(2),
        DISPLAY_FLEX(3),
        DISPLAY_INLINE_FLEX(4),
        DISPLAY_GRID(5),
        DISPLAY_INLINE_GRID(6),
        UNRECOGNIZED(-1);
        
        public static final int DISPLAY_BLOCK_VALUE = 1;
        public static final int DISPLAY_FLEX_VALUE = 3;
        public static final int DISPLAY_GRID_VALUE = 5;
        public static final int DISPLAY_INLINE_BLOCK_VALUE = 2;
        public static final int DISPLAY_INLINE_FLEX_VALUE = 4;
        public static final int DISPLAY_INLINE_GRID_VALUE = 6;
        public static final int DISPLAY_INLINE_VALUE = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<e> f21798b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21800a;

        public class a implements Internal.EnumLiteMap<e> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return e.forNumber(i10);
            }
        }

        public static final class b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21801a = null;

            static {
                f21801a = new b();
            }

            public boolean isInRange(int i10) {
                return e.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21798b = new a();
        }

        /* access modifiers changed from: public */
        e(int i10) {
            this.f21800a = i10;
        }

        public static e forNumber(int i10) {
            switch (i10) {
                case 0:
                    return DISPLAY_INLINE;
                case 1:
                    return DISPLAY_BLOCK;
                case 2:
                    return DISPLAY_INLINE_BLOCK;
                case 3:
                    return DISPLAY_FLEX;
                case 4:
                    return DISPLAY_INLINE_FLEX;
                case 5:
                    return DISPLAY_GRID;
                case 6:
                    return DISPLAY_INLINE_GRID;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<e> internalGetValueMap() {
            return f21798b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return b.f21801a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21800a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static e valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Common$Box common$Box = new Common$Box();
        DEFAULT_INSTANCE = common$Box;
        GeneratedMessageLite.registerDefaultInstance(Common$Box.class, common$Box);
    }

    private Common$Box() {
    }

    /* access modifiers changed from: private */
    public void addAllComponents(Iterable<? extends Common$FlexibleComponent> iterable) {
        ensureComponentsIsMutable();
        AbstractMessageLite.addAll(iterable, this.components_);
    }

    /* access modifiers changed from: private */
    public void addComponents(Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureComponentsIsMutable();
        this.components_.add(common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void clearAs() {
        this.as_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearBorderBottom() {
        this.borderBottom_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearBorderColor() {
        this.borderColor_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearBorderLeft() {
        this.borderLeft_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearBorderRight() {
        this.borderRight_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearBorderTop() {
        this.borderTop_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearComponents() {
        this.components_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearDisplay() {
        this.display_ = 0;
    }

    private void ensureComponentsIsMutable() {
        Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.components_;
        if (!protobufList.isModifiable()) {
            this.components_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static Common$Box getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static d newBuilder() {
        return (d) DEFAULT_INSTANCE.createBuilder();
    }

    public static Common$Box parseDelimitedFrom(InputStream inputStream) {
        return (Common$Box) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Box parseFrom(ByteBuffer byteBuffer) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Common$Box> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeComponents(int i10) {
        ensureComponentsIsMutable();
        this.components_.remove(i10);
    }

    /* access modifiers changed from: private */
    public void setAs(a aVar) {
        this.as_ = aVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setAsValue(int i10) {
        this.as_ = i10;
    }

    /* access modifiers changed from: private */
    public void setBorderBottom(b bVar) {
        this.borderBottom_ = bVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setBorderBottomValue(int i10) {
        this.borderBottom_ = i10;
    }

    /* access modifiers changed from: private */
    public void setBorderColor(c cVar) {
        this.borderColor_ = cVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setBorderColorValue(int i10) {
        this.borderColor_ = i10;
    }

    /* access modifiers changed from: private */
    public void setBorderLeft(b bVar) {
        this.borderLeft_ = bVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setBorderLeftValue(int i10) {
        this.borderLeft_ = i10;
    }

    /* access modifiers changed from: private */
    public void setBorderRight(b bVar) {
        this.borderRight_ = bVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setBorderRightValue(int i10) {
        this.borderRight_ = i10;
    }

    /* access modifiers changed from: private */
    public void setBorderTop(b bVar) {
        this.borderTop_ = bVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setBorderTopValue(int i10) {
        this.borderTop_ = i10;
    }

    /* access modifiers changed from: private */
    public void setComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureComponentsIsMutable();
        this.components_.set(i10, common$FlexibleComponent);
    }

    /* access modifiers changed from: private */
    public void setDisplay(e eVar) {
        this.display_ = eVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setDisplayValue(int i10) {
        this.display_ = i10;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (x1.f23595a[methodToInvoke.ordinal()]) {
            case 1:
                return new Common$Box();
            case 2:
                return new d();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\f\b\f", new Object[]{"components_", Common$FlexibleComponent.class, "borderTop_", "borderRight_", "borderBottom_", "borderLeft_", "display_", "as_", "borderColor_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Common$Box> parser = PARSER;
                if (parser == null) {
                    synchronized (Common$Box.class) {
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

    public a getAs() {
        a forNumber = a.forNumber(this.as_);
        if (forNumber == null) {
            return a.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getAsValue() {
        return this.as_;
    }

    public b getBorderBottom() {
        b forNumber = b.forNumber(this.borderBottom_);
        if (forNumber == null) {
            return b.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getBorderBottomValue() {
        return this.borderBottom_;
    }

    public c getBorderColor() {
        c forNumber = c.forNumber(this.borderColor_);
        if (forNumber == null) {
            return c.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getBorderColorValue() {
        return this.borderColor_;
    }

    public b getBorderLeft() {
        b forNumber = b.forNumber(this.borderLeft_);
        if (forNumber == null) {
            return b.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getBorderLeftValue() {
        return this.borderLeft_;
    }

    public b getBorderRight() {
        b forNumber = b.forNumber(this.borderRight_);
        if (forNumber == null) {
            return b.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getBorderRightValue() {
        return this.borderRight_;
    }

    public b getBorderTop() {
        b forNumber = b.forNumber(this.borderTop_);
        if (forNumber == null) {
            return b.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getBorderTopValue() {
        return this.borderTop_;
    }

    public Common$FlexibleComponent getComponents(int i10) {
        return this.components_.get(i10);
    }

    public int getComponentsCount() {
        return this.components_.size();
    }

    public List<Common$FlexibleComponent> getComponentsList() {
        return this.components_;
    }

    public a getComponentsOrBuilder(int i10) {
        return this.components_.get(i10);
    }

    public List<? extends a> getComponentsOrBuilderList() {
        return this.components_;
    }

    public e getDisplay() {
        e forNumber = e.forNumber(this.display_);
        if (forNumber == null) {
            return e.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getDisplayValue() {
        return this.display_;
    }

    public static d newBuilder(Common$Box common$Box) {
        return (d) DEFAULT_INSTANCE.createBuilder(common$Box);
    }

    public static Common$Box parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Box) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Box parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Common$Box parseFrom(ByteString byteString) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
        common$FlexibleComponent.getClass();
        ensureComponentsIsMutable();
        this.components_.add(i10, common$FlexibleComponent);
    }

    public static Common$Box parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Common$Box parseFrom(byte[] bArr) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Common$Box parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Common$Box parseFrom(InputStream inputStream) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Common$Box parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Common$Box parseFrom(CodedInputStream codedInputStream) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Common$Box parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Common$Box) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
