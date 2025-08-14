package com.sumsub.sns.core.presentation.form.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/CheckCondition;", "", "conditionalPart", "", "sectionId", "itemId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConditionalPart", "()Ljava/lang/String;", "getItemId", "getSectionId", "EqualCheck", "ExistsCheck", "NotEqualCheck", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition$EqualCheck;", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition$ExistsCheck;", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition$NotEqualCheck;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class CheckCondition {
    @NotNull
    private final String conditionalPart;
    @NotNull
    private final String itemId;
    @NotNull
    private final String sectionId;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/CheckCondition$EqualCheck;", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition;", "conditionalPart", "", "sectionId", "itemId", "optionShouldBeEqualCheck", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConditionalPart", "()Ljava/lang/String;", "getItemId", "getOptionShouldBeEqualCheck", "getSectionId", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class EqualCheck extends CheckCondition {
        @NotNull
        private final String conditionalPart;
        @NotNull
        private final String itemId;
        @NotNull
        private final String optionShouldBeEqualCheck;
        @NotNull
        private final String sectionId;

        public EqualCheck(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(str, str3, str2, (DefaultConstructorMarker) null);
            this.conditionalPart = str;
            this.sectionId = str2;
            this.itemId = str3;
            this.optionShouldBeEqualCheck = str4;
        }

        @NotNull
        public String getConditionalPart() {
            return this.conditionalPart;
        }

        @NotNull
        public String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getOptionShouldBeEqualCheck() {
            return this.optionShouldBeEqualCheck;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/CheckCondition$ExistsCheck;", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition;", "conditionalPart", "", "sectionId", "itemId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConditionalPart", "()Ljava/lang/String;", "getItemId", "getSectionId", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ExistsCheck extends CheckCondition {
        @NotNull
        private final String conditionalPart;
        @NotNull
        private final String itemId;
        @NotNull
        private final String sectionId;

        public ExistsCheck(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(str, str3, str2, (DefaultConstructorMarker) null);
            this.conditionalPart = str;
            this.sectionId = str2;
            this.itemId = str3;
        }

        @NotNull
        public String getConditionalPart() {
            return this.conditionalPart;
        }

        @NotNull
        public String getItemId() {
            return this.itemId;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/CheckCondition$NotEqualCheck;", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition;", "conditionalPart", "", "sectionId", "itemId", "optionShouldNotBeEqualCheck", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConditionalPart", "()Ljava/lang/String;", "getItemId", "getOptionShouldNotBeEqualCheck", "getSectionId", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class NotEqualCheck extends CheckCondition {
        @NotNull
        private final String conditionalPart;
        @NotNull
        private final String itemId;
        @NotNull
        private final String optionShouldNotBeEqualCheck;
        @NotNull
        private final String sectionId;

        public NotEqualCheck(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(str, str3, str2, (DefaultConstructorMarker) null);
            this.conditionalPart = str;
            this.sectionId = str2;
            this.itemId = str3;
            this.optionShouldNotBeEqualCheck = str4;
        }

        @NotNull
        public String getConditionalPart() {
            return this.conditionalPart;
        }

        @NotNull
        public String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getOptionShouldNotBeEqualCheck() {
            return this.optionShouldNotBeEqualCheck;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }
    }

    private CheckCondition(String str, String str2, String str3) {
        this.conditionalPart = str;
        this.sectionId = str2;
        this.itemId = str3;
    }

    public /* synthetic */ CheckCondition(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    @NotNull
    public String getConditionalPart() {
        return this.conditionalPart;
    }

    @NotNull
    public String getItemId() {
        return this.itemId;
    }

    @NotNull
    public String getSectionId() {
        return this.sectionId;
    }
}
