package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.File;
import java.io.IOException;

public class e extends q<File> {
    public e() {
        super(File.class);
    }

    /* renamed from: u */
    public void f(File file, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1(file.getAbsolutePath());
    }
}
