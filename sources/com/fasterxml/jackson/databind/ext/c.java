package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.n;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.Iterator;
import java.util.ServiceLoader;

public class c extends n<Path> {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f9960d;
    private static final long serialVersionUID = 1;

    static {
        File[] listRoots = File.listRoots();
        int length = listRoots.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            String path = listRoots[i10].getPath();
            if (path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':') {
                z10 = true;
                break;
            }
            i10++;
        }
        f9960d = z10;
    }

    public c() {
        super((Class<?>) Path.class);
    }

    /* renamed from: D */
    public Path d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.l1(h.VALUE_STRING)) {
            return (Path) deserializationContext.P(Path.class, jsonParser);
        }
        String X0 = jsonParser.X0();
        if (X0.indexOf(58) < 0) {
            return Paths.get(X0, new String[0]);
        }
        if (f9960d && X0.length() >= 2 && Character.isLetter(X0.charAt(0)) && X0.charAt(1) == ':') {
            return Paths.get(X0, new String[0]);
        }
        try {
            URI uri = new URI(X0);
            try {
                return Paths.get(uri);
            } catch (FileSystemNotFoundException e10) {
                String scheme = uri.getScheme();
                Iterator<S> it = ServiceLoader.load(FileSystemProvider.class).iterator();
                while (it.hasNext()) {
                    FileSystemProvider fileSystemProvider = (FileSystemProvider) it.next();
                    if (fileSystemProvider.getScheme().equalsIgnoreCase(scheme)) {
                        return fileSystemProvider.getPath(uri);
                    }
                }
                return (Path) deserializationContext.K(m(), X0, e10);
            } catch (Throwable th2) {
                th2.addSuppressed(e10);
                return (Path) deserializationContext.K(m(), X0, th2);
            }
        } catch (URISyntaxException e11) {
            return (Path) deserializationContext.K(m(), X0, e11);
        }
    }
}
