package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import q6.b;

public class g extends q<InetSocketAddress> {
    public g() {
        super(InetSocketAddress.class);
    }

    /* renamed from: u */
    public void f(InetSocketAddress inetSocketAddress, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        String str;
        String str2;
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            str = inetSocketAddress.getHostName();
        } else {
            str = address.toString().trim();
        }
        int indexOf = str.indexOf(47);
        if (indexOf >= 0) {
            if (indexOf == 0) {
                if (address instanceof Inet6Address) {
                    str2 = "[" + str.substring(1) + "]";
                } else {
                    str2 = str.substring(1);
                }
                str = str2;
            } else {
                str = str.substring(0, indexOf);
            }
        }
        jsonGenerator.B1(str + ":" + inetSocketAddress.getPort());
    }

    /* renamed from: v */
    public void g(InetSocketAddress inetSocketAddress, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.f(inetSocketAddress, InetSocketAddress.class, h.VALUE_STRING));
        f(inetSocketAddress, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }
}
