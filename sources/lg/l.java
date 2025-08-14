package lg;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

public class l extends SSLSocketFactory {

    /* renamed from: a  reason: collision with root package name */
    private SSLSocketFactory f39271a;

    /* renamed from: b  reason: collision with root package name */
    private String[] f39272b;

    public l(String[] strArr) throws KeyManagementException, NoSuchAlgorithmException {
        this.f39272b = strArr;
        SSLContext instance = SSLContext.getInstance("TLS");
        instance.init((KeyManager[]) null, (TrustManager[]) null, (SecureRandom) null);
        this.f39271a = instance.getSocketFactory();
    }

    private Socket a(Socket socket) {
        if (socket instanceof SSLSocket) {
            ((SSLSocket) socket).setEnabledProtocols(this.f39272b);
        }
        return socket;
    }

    public Socket createSocket() throws IOException {
        return a(this.f39271a.createSocket());
    }

    public String[] getDefaultCipherSuites() {
        return this.f39271a.getDefaultCipherSuites();
    }

    public String[] getSupportedCipherSuites() {
        return this.f39271a.getSupportedCipherSuites();
    }

    public Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        return a(this.f39271a.createSocket(socket, str, i10, z10));
    }

    public Socket createSocket(String str, int i10) throws IOException, UnknownHostException {
        return a(this.f39271a.createSocket(str, i10));
    }

    public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws IOException, UnknownHostException {
        return a(this.f39271a.createSocket(str, i10, inetAddress, i11));
    }

    public Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        return a(this.f39271a.createSocket(inetAddress, i10));
    }

    public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        return a(this.f39271a.createSocket(inetAddress, i10, inetAddress2, i11));
    }
}
