package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public abstract class FileUtils {

    public static class DownloadResult {
        public final boolean isSuccess;
        public final int statusCode;

        DownloadResult(boolean z10, int i10) {
            this.isSuccess = z10;
            this.statusCode = i10;
        }
    }

    private static void a(@Nullable URLConnection uRLConnection, @NonNull Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Exception e10) {
                    UALog.e(e10);
                }
            }
        }
        if (uRLConnection instanceof HttpURLConnection) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            if (httpURLConnection.getErrorStream() != null) {
                try {
                    httpURLConnection.getErrorStream().close();
                } catch (Exception e11) {
                    UALog.e(e11);
                }
            }
            httpURLConnection.disconnect();
        }
    }

    public static boolean deleteRecursively(@NonNull File file) {
        if (!file.exists()) {
            return false;
        }
        if (!file.isDirectory()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File deleteRecursively : listFiles) {
                if (!deleteRecursively(deleteRecursively)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    @NonNull
    public static DownloadResult downloadFile(@NonNull URL url, @NonNull File file) throws IOException {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        int i10;
        UALog.v("Downloading file from: %s to: %s", url, file.getAbsolutePath());
        URLConnection uRLConnection = null;
        try {
            URLConnection openSecureConnection = ConnectionUtils.openSecureConnection(UAirship.getApplicationContext(), url);
            try {
                openSecureConnection.setConnectTimeout(2000);
                openSecureConnection.setUseCaches(true);
                if (openSecureConnection instanceof HttpURLConnection) {
                    i10 = ((HttpURLConnection) openSecureConnection).getResponseCode();
                    if (!UAHttpStatusUtil.inSuccessRange(i10)) {
                        DownloadResult downloadResult = new DownloadResult(false, i10);
                        a(openSecureConnection, null, null);
                        return downloadResult;
                    }
                } else {
                    i10 = 0;
                }
                inputStream = openSecureConnection.getInputStream();
                if (inputStream != null) {
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (IOException | IllegalStateException e10) {
                        e = e10;
                        fileOutputStream = null;
                        uRLConnection = openSecureConnection;
                        try {
                            file.delete();
                            UALog.e(e, "Failed to download file from: %s", url);
                            DownloadResult downloadResult2 = new DownloadResult(false, -1);
                            a(uRLConnection, inputStream, fileOutputStream);
                            return downloadResult2;
                        } catch (Throwable th2) {
                            th = th2;
                            a(uRLConnection, inputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        uRLConnection = openSecureConnection;
                        a(uRLConnection, inputStream, fileOutputStream);
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read != -1) {
                                fileOutputStream.write(bArr, 0, read);
                            } else {
                                fileOutputStream.close();
                                inputStream.close();
                                DownloadResult downloadResult3 = new DownloadResult(true, i10);
                                a(openSecureConnection, inputStream, fileOutputStream);
                                return downloadResult3;
                            }
                        }
                    } catch (IOException | IllegalStateException e11) {
                        e = e11;
                        uRLConnection = openSecureConnection;
                        file.delete();
                        UALog.e(e, "Failed to download file from: %s", url);
                        DownloadResult downloadResult22 = new DownloadResult(false, -1);
                        a(uRLConnection, inputStream, fileOutputStream);
                        return downloadResult22;
                    } catch (Throwable th4) {
                        th = th4;
                        uRLConnection = openSecureConnection;
                        a(uRLConnection, inputStream, fileOutputStream);
                        throw th;
                    }
                } else {
                    DownloadResult downloadResult4 = new DownloadResult(false, i10);
                    a(openSecureConnection, inputStream, null);
                    return downloadResult4;
                }
            } catch (IOException | IllegalStateException e12) {
                e = e12;
                inputStream = null;
                fileOutputStream = null;
                uRLConnection = openSecureConnection;
                file.delete();
                UALog.e(e, "Failed to download file from: %s", url);
                DownloadResult downloadResult222 = new DownloadResult(false, -1);
                a(uRLConnection, inputStream, fileOutputStream);
                return downloadResult222;
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                fileOutputStream = null;
                uRLConnection = openSecureConnection;
                a(uRLConnection, inputStream, fileOutputStream);
                throw th;
            }
        } catch (IOException | IllegalStateException e13) {
            e = e13;
            inputStream = null;
            fileOutputStream = null;
            file.delete();
            UALog.e(e, "Failed to download file from: %s", url);
            DownloadResult downloadResult2222 = new DownloadResult(false, -1);
            a(uRLConnection, inputStream, fileOutputStream);
            return downloadResult2222;
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            fileOutputStream = null;
            a(uRLConnection, inputStream, fileOutputStream);
            throw th;
        }
    }
}
