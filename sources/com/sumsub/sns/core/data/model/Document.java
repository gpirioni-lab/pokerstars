package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001:\u0001+B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010 \u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010#\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b&\u0010%R\u0011\u0010'\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010(\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b(\u0010%¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/data/model/Document;", "Landroid/os/Parcelable;", "Lcom/sumsub/sns/core/data/model/DocumentType;", "component1", "Lcom/sumsub/sns/core/data/model/Document$b;", "component2", "type", "result", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/DocumentType;", "getType", "()Lcom/sumsub/sns/core/data/model/DocumentType;", "Lcom/sumsub/sns/core/data/model/Document$b;", "getResult", "()Lcom/sumsub/sns/core/data/model/Document$b;", "Lcom/sumsub/sns/core/data/model/Document$b$b;", "getReview", "()Lcom/sumsub/sns/core/data/model/Document$b$b;", "review", "getCountry", "()Ljava/lang/String;", "country", "isRejected", "()Z", "isApproved", "isSubmitted", "isReviewing", "<init>", "(Lcom/sumsub/sns/core/data/model/DocumentType;Lcom/sumsub/sns/core/data/model/Document$b;)V", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@Keep
public final class Document implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<Document> CREATOR = new a();
    private final b result;
    @NotNull
    private final DocumentType type;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<Document> {
        @NotNull
        /* renamed from: a */
        public final Document createFromParcel(@NotNull Parcel parcel) {
            return new Document(DocumentType.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : b.CREATOR.createFromParcel(parcel));
        }

        @NotNull
        /* renamed from: a */
        public final Document[] newArray(int i10) {
            return new Document[i10];
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001:\u0001\u0016BK\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e\u0012\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0018\u00010$¢\u0006\u0004\b*\u0010+J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001f\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/data/model/Document$b;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/Document$b$b;", "a", "Lcom/sumsub/sns/core/data/model/Document$b$b;", "j", "()Lcom/sumsub/sns/core/data/model/Document$b$b;", "review", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "country", "c", "g", "identity", "", "d", "Ljava/util/List;", "h", "()Ljava/util/List;", "imageIds", "", "e", "Ljava/util/Map;", "i", "()Ljava/util/Map;", "imageResult", "<init>", "(Lcom/sumsub/sns/core/data/model/Document$b$b;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final C0542b f33603a;

        /* renamed from: b  reason: collision with root package name */
        private final String f33604b;

        /* renamed from: c  reason: collision with root package name */
        private final String f33605c;

        /* renamed from: d  reason: collision with root package name */
        private final List<Integer> f33606d;

        /* renamed from: e  reason: collision with root package name */
        private final Map<Integer, C0542b> f33607e;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<b> {
            @NotNull
            /* renamed from: a */
            public final b createFromParcel(@NotNull Parcel parcel) {
                ArrayList arrayList;
                LinkedHashMap linkedHashMap = null;
                C0542b createFromParcel = parcel.readInt() == 0 ? null : C0542b.CREATOR.createFromParcel(parcel);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int readInt = parcel.readInt();
                    arrayList = new ArrayList(readInt);
                    for (int i10 = 0; i10 != readInt; i10++) {
                        arrayList.add(Integer.valueOf(parcel.readInt()));
                    }
                }
                if (parcel.readInt() != 0) {
                    int readInt2 = parcel.readInt();
                    linkedHashMap = new LinkedHashMap(readInt2);
                    for (int i11 = 0; i11 != readInt2; i11++) {
                        linkedHashMap.put(Integer.valueOf(parcel.readInt()), C0542b.CREATOR.createFromParcel(parcel));
                    }
                }
                return new b(createFromParcel, readString, readString2, arrayList, linkedHashMap);
            }

            @NotNull
            /* renamed from: a */
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001f\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/sumsub/sns/core/data/model/Document$b$b;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "a", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "e", "()Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "answer", "b", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "moderationComment", "c", "f", "clientComment", "", "d", "Ljava/util/List;", "h", "()Ljava/util/List;", "rejectLabels", "<init>", "(Lcom/sumsub/sns/core/data/model/ReviewAnswerType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.data.model.Document$b$b  reason: collision with other inner class name */
        public static final class C0542b implements Parcelable {
            @NotNull
            public static final Parcelable.Creator<C0542b> CREATOR = new a();

            /* renamed from: a  reason: collision with root package name */
            private final ReviewAnswerType f33608a;

            /* renamed from: b  reason: collision with root package name */
            private final String f33609b;

            /* renamed from: c  reason: collision with root package name */
            private final String f33610c;

            /* renamed from: d  reason: collision with root package name */
            private final List<String> f33611d;

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* renamed from: com.sumsub.sns.core.data.model.Document$b$b$a */
            public static final class a implements Parcelable.Creator<C0542b> {
                @NotNull
                /* renamed from: a */
                public final C0542b createFromParcel(@NotNull Parcel parcel) {
                    return new C0542b(parcel.readInt() == 0 ? null : ReviewAnswerType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                }

                @NotNull
                /* renamed from: a */
                public final C0542b[] newArray(int i10) {
                    return new C0542b[i10];
                }
            }

            public C0542b(ReviewAnswerType reviewAnswerType, String str, String str2, List<String> list) {
                this.f33608a = reviewAnswerType;
                this.f33609b = str;
                this.f33610c = str2;
                this.f33611d = list;
            }

            public int describeContents() {
                return 0;
            }

            public final ReviewAnswerType e() {
                return this.f33608a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0542b)) {
                    return false;
                }
                C0542b bVar = (C0542b) obj;
                return this.f33608a == bVar.f33608a && Intrinsics.a(this.f33609b, bVar.f33609b) && Intrinsics.a(this.f33610c, bVar.f33610c) && Intrinsics.a(this.f33611d, bVar.f33611d);
            }

            public final String g() {
                return this.f33609b;
            }

            public int hashCode() {
                ReviewAnswerType reviewAnswerType = this.f33608a;
                int i10 = 0;
                int hashCode = (reviewAnswerType == null ? 0 : reviewAnswerType.hashCode()) * 31;
                String str = this.f33609b;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.f33610c;
                int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                List<String> list = this.f33611d;
                if (list != null) {
                    i10 = list.hashCode();
                }
                return hashCode3 + i10;
            }

            @NotNull
            public String toString() {
                return "Review(answer=" + this.f33608a + ", moderationComment=" + this.f33609b + ", clientComment=" + this.f33610c + ", rejectLabels=" + this.f33611d + ')';
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                ReviewAnswerType reviewAnswerType = this.f33608a;
                if (reviewAnswerType == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    parcel.writeString(reviewAnswerType.name());
                }
                parcel.writeString(this.f33609b);
                parcel.writeString(this.f33610c);
                parcel.writeStringList(this.f33611d);
            }
        }

        public b(C0542b bVar, String str, String str2, List<Integer> list, Map<Integer, C0542b> map) {
            this.f33603a = bVar;
            this.f33604b = str;
            this.f33605c = str2;
            this.f33606d = list;
            this.f33607e = map;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f33603a, bVar.f33603a) && Intrinsics.a(this.f33604b, bVar.f33604b) && Intrinsics.a(this.f33605c, bVar.f33605c) && Intrinsics.a(this.f33606d, bVar.f33606d) && Intrinsics.a(this.f33607e, bVar.f33607e);
        }

        public final String f() {
            return this.f33604b;
        }

        public final List<Integer> h() {
            return this.f33606d;
        }

        public int hashCode() {
            C0542b bVar = this.f33603a;
            int i10 = 0;
            int hashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
            String str = this.f33604b;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f33605c;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<Integer> list = this.f33606d;
            int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            Map<Integer, C0542b> map = this.f33607e;
            if (map != null) {
                i10 = map.hashCode();
            }
            return hashCode4 + i10;
        }

        public final Map<Integer, C0542b> i() {
            return this.f33607e;
        }

        public final C0542b j() {
            return this.f33603a;
        }

        @NotNull
        public String toString() {
            return "Result(review=" + this.f33603a + ", country=" + this.f33604b + ", identity=" + this.f33605c + ", imageIds=" + this.f33606d + ", imageResult=" + this.f33607e + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            C0542b bVar = this.f33603a;
            if (bVar == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                bVar.writeToParcel(parcel, i10);
            }
            parcel.writeString(this.f33604b);
            parcel.writeString(this.f33605c);
            List<Integer> list = this.f33606d;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                for (Integer intValue : list) {
                    parcel.writeInt(intValue.intValue());
                }
            }
            Map<Integer, C0542b> map = this.f33607e;
            if (map == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry next : map.entrySet()) {
                parcel.writeInt(((Number) next.getKey()).intValue());
                ((C0542b) next.getValue()).writeToParcel(parcel, i10);
            }
        }
    }

    public Document(@NotNull DocumentType documentType, b bVar) {
        this.type = documentType;
        this.result = bVar;
    }

    public static /* synthetic */ Document copy$default(Document document, DocumentType documentType, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            documentType = document.type;
        }
        if ((i10 & 2) != 0) {
            bVar = document.result;
        }
        return document.copy(documentType, bVar);
    }

    @NotNull
    public final DocumentType component1() {
        return this.type;
    }

    public final b component2() {
        return this.result;
    }

    @NotNull
    public final Document copy(@NotNull DocumentType documentType, b bVar) {
        return new Document(documentType, bVar);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Document)) {
            return false;
        }
        Document document = (Document) obj;
        return Intrinsics.a(this.type, document.type) && Intrinsics.a(this.result, document.result);
    }

    public final String getCountry() {
        b bVar = this.result;
        if (bVar != null) {
            return bVar.f();
        }
        return null;
    }

    public final b getResult() {
        return this.result;
    }

    public final b.C0542b getReview() {
        ReviewAnswerType reviewAnswerType;
        Map<Integer, b.C0542b> i10;
        Collection<b.C0542b> values;
        boolean z10;
        b.C0542b j10;
        b bVar = this.result;
        T t10 = null;
        if (bVar == null || (j10 = bVar.j()) == null) {
            reviewAnswerType = null;
        } else {
            reviewAnswerType = j10.e();
        }
        if (reviewAnswerType != null) {
            return this.result.j();
        }
        b bVar2 = this.result;
        if (bVar2 == null || (i10 = bVar2.i()) == null || (values = i10.values()) == null) {
            return null;
        }
        Iterator<T> it = values.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (((b.C0542b) next).e() != null) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                t10 = next;
                break;
            }
        }
        return (b.C0542b) t10;
    }

    @NotNull
    public final DocumentType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        b bVar = this.result;
        return hashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public final boolean isApproved() {
        b.C0542b j10;
        Map<Integer, b.C0542b> i10;
        Collection<b.C0542b> values;
        boolean z10;
        b bVar = this.result;
        if (bVar == null || (i10 = bVar.i()) == null || (values = i10.values()) == null) {
            b bVar2 = this.result;
            if (bVar2 == null || (j10 = bVar2.j()) == null || j10.e() != ReviewAnswerType.Green) {
                return false;
            }
            return true;
        } else if (values.isEmpty()) {
            return true;
        } else {
            for (b.C0542b e10 : values) {
                if (e10.e() == ReviewAnswerType.Green) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (!z10) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean isRejected() {
        b.C0542b j10;
        Map<Integer, b.C0542b> i10;
        Collection<b.C0542b> values;
        boolean z10;
        b bVar = this.result;
        if (bVar == null || (i10 = bVar.i()) == null || (values = i10.values()) == null) {
            b bVar2 = this.result;
            if (bVar2 == null || (j10 = bVar2.j()) == null || j10.e() != ReviewAnswerType.Red) {
                return false;
            }
            return true;
        } else if (!values.isEmpty()) {
            for (b.C0542b e10 : values) {
                if (e10.e() == ReviewAnswerType.Red) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isReviewing() {
        Map<Integer, b.C0542b> i10;
        Collection<b.C0542b> values;
        boolean z10;
        b bVar = this.result;
        if (!(bVar == null || (i10 = bVar.i()) == null || (values = i10.values()) == null || values.isEmpty())) {
            for (b.C0542b e10 : values) {
                if (e10.e() == null) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isSubmitted() {
        b bVar = this.result;
        return (bVar != null ? bVar.j() : null) != null;
    }

    @NotNull
    public String toString() {
        return "Document(type=" + this.type + ", result=" + this.result + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        this.type.writeToParcel(parcel, i10);
        b bVar = this.result;
        if (bVar == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        bVar.writeToParcel(parcel, i10);
    }
}
