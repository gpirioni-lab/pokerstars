package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Transition;
import com.plaid.internal.f;
import com.plaid.internal.sa;
import com.plaid.internal.ta;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Pane$Navigation extends GeneratedMessageLite<Pane$Navigation, a> implements MessageLiteOrBuilder {
    public static final int BACK_STACK_BEHAVIOR_FIELD_NUMBER = 3;
    public static final int BACK_VISIBLE_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final Pane$Navigation DEFAULT_INSTANCE;
    public static final int EXIT_VISIBLE_FIELD_NUMBER = 1;
    public static final int LOGO_APPEARANCE_FIELD_NUMBER = 6;
    public static final int LOGO_FIELD_NUMBER = 5;
    private static volatile Parser<Pane$Navigation> PARSER = null;
    public static final int TRANSITION_FIELD_NUMBER = 4;
    private int backStackBehavior_;
    private boolean backVisible_;
    private boolean exitVisible_;
    private Common$RenderedAssetAppearance logoAppearance_;
    private int logo_;
    private Pane$Transition transition_;

    public static final class a extends GeneratedMessageLite.Builder<Pane$Navigation, a> implements MessageLiteOrBuilder {
        public a() {
            super(Pane$Navigation.DEFAULT_INSTANCE);
        }

        public a a(boolean z10) {
            copyOnWrite();
            ((Pane$Navigation) this.instance).setBackVisible(z10);
            return this;
        }

        public a b(boolean z10) {
            copyOnWrite();
            ((Pane$Navigation) this.instance).setExitVisible(z10);
            return this;
        }
    }

    static {
        Pane$Navigation pane$Navigation = new Pane$Navigation();
        DEFAULT_INSTANCE = pane$Navigation;
        GeneratedMessageLite.registerDefaultInstance(Pane$Navigation.class, pane$Navigation);
    }

    private Pane$Navigation() {
    }

    /* access modifiers changed from: private */
    public void clearBackStackBehavior() {
        this.backStackBehavior_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearBackVisible() {
        this.backVisible_ = false;
    }

    /* access modifiers changed from: private */
    public void clearExitVisible() {
        this.exitVisible_ = false;
    }

    /* access modifiers changed from: private */
    public void clearLogo() {
        this.logo_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearLogoAppearance() {
        this.logoAppearance_ = null;
    }

    /* access modifiers changed from: private */
    public void clearTransition() {
        this.transition_ = null;
    }

    public static Pane$Navigation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeLogoAppearance(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.logoAppearance_;
        if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
            this.logoAppearance_ = common$RenderedAssetAppearance;
        } else {
            this.logoAppearance_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.logoAppearance_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeTransition(Pane$Transition pane$Transition) {
        pane$Transition.getClass();
        Pane$Transition pane$Transition2 = this.transition_;
        if (pane$Transition2 == null || pane$Transition2 == Pane$Transition.getDefaultInstance()) {
            this.transition_ = pane$Transition;
        } else {
            this.transition_ = (Pane$Transition) ((Pane$Transition.a) Pane$Transition.newBuilder(this.transition_).mergeFrom(pane$Transition)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Pane$Navigation parseDelimitedFrom(InputStream inputStream) {
        return (Pane$Navigation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$Navigation parseFrom(ByteBuffer byteBuffer) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Pane$Navigation> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBackStackBehavior(ta taVar) {
        this.backStackBehavior_ = taVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setBackStackBehaviorValue(int i10) {
        this.backStackBehavior_ = i10;
    }

    /* access modifiers changed from: private */
    public void setBackVisible(boolean z10) {
        this.backVisible_ = z10;
    }

    /* access modifiers changed from: private */
    public void setExitVisible(boolean z10) {
        this.exitVisible_ = z10;
    }

    /* access modifiers changed from: private */
    public void setLogo(f fVar) {
        this.logo_ = fVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setLogoAppearance(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
        common$RenderedAssetAppearance.getClass();
        this.logoAppearance_ = common$RenderedAssetAppearance;
    }

    /* access modifiers changed from: private */
    public void setLogoValue(int i10) {
        this.logo_ = i10;
    }

    /* access modifiers changed from: private */
    public void setTransition(Pane$Transition pane$Transition) {
        pane$Transition.getClass();
        this.transition_ = pane$Transition;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sa.f23268a[methodToInvoke.ordinal()]) {
            case 1:
                return new Pane$Navigation();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\f\u0004\t\u0005\f\u0006\t", new Object[]{"exitVisible_", "backVisible_", "backStackBehavior_", "transition_", "logo_", "logoAppearance_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Pane$Navigation> parser = PARSER;
                if (parser == null) {
                    synchronized (Pane$Navigation.class) {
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

    public ta getBackStackBehavior() {
        ta forNumber = ta.forNumber(this.backStackBehavior_);
        if (forNumber == null) {
            return ta.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getBackStackBehaviorValue() {
        return this.backStackBehavior_;
    }

    public boolean getBackVisible() {
        return this.backVisible_;
    }

    public boolean getExitVisible() {
        return this.exitVisible_;
    }

    public f getLogo() {
        f forNumber = f.forNumber(this.logo_);
        if (forNumber == null) {
            return f.UNRECOGNIZED;
        }
        return forNumber;
    }

    public Common$RenderedAssetAppearance getLogoAppearance() {
        Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.logoAppearance_;
        return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
    }

    public int getLogoValue() {
        return this.logo_;
    }

    public Pane$Transition getTransition() {
        Pane$Transition pane$Transition = this.transition_;
        return pane$Transition == null ? Pane$Transition.getDefaultInstance() : pane$Transition;
    }

    public boolean hasLogoAppearance() {
        return this.logoAppearance_ != null;
    }

    public boolean hasTransition() {
        return this.transition_ != null;
    }

    public static a newBuilder(Pane$Navigation pane$Navigation) {
        return (a) DEFAULT_INSTANCE.createBuilder(pane$Navigation);
    }

    public static Pane$Navigation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Navigation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$Navigation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Pane$Navigation parseFrom(ByteString byteString) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Pane$Navigation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Pane$Navigation parseFrom(byte[] bArr) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Pane$Navigation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Pane$Navigation parseFrom(InputStream inputStream) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$Navigation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$Navigation parseFrom(CodedInputStream codedInputStream) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Pane$Navigation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$Navigation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
