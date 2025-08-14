package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.format.b;
import java.io.IOException;
import p6.a;

public class DataFormatDetector {

    /* renamed from: a  reason: collision with root package name */
    protected final JsonFactory[] f9105a;

    /* renamed from: b  reason: collision with root package name */
    protected final a f9106b;

    /* renamed from: c  reason: collision with root package name */
    protected final a f9107c;

    private a _findFormat(b.a aVar) throws IOException {
        JsonFactory[] jsonFactoryArr = this.f9105a;
        int length = jsonFactoryArr.length;
        JsonFactory jsonFactory = null;
        a aVar2 = null;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            JsonFactory jsonFactory2 = jsonFactoryArr[i10];
            aVar.c();
            a i11 = jsonFactory2.i(aVar);
            if (i11 != null && i11.ordinal() >= this.f9107c.ordinal() && (jsonFactory == null || aVar2.ordinal() < i11.ordinal())) {
                if (i11.ordinal() >= this.f9106b.ordinal()) {
                    jsonFactory = jsonFactory2;
                    aVar2 = i11;
                    break;
                }
                jsonFactory = jsonFactory2;
                aVar2 = i11;
            }
            i10++;
        }
        return aVar.b(jsonFactory, aVar2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        JsonFactory[] jsonFactoryArr = this.f9105a;
        int length = jsonFactoryArr.length;
        if (length > 0) {
            sb2.append(jsonFactoryArr[0].h());
            for (int i10 = 1; i10 < length; i10++) {
                sb2.append(", ");
                sb2.append(this.f9105a[i10].h());
            }
        }
        sb2.append(']');
        return sb2.toString();
    }
}
