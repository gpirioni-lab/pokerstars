package lg;

import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private X509TrustManager f39268a = null;

    /* renamed from: b  reason: collision with root package name */
    private SSLSocketFactory f39269b = null;

    /* renamed from: c  reason: collision with root package name */
    private EnumSet<m> f39270c;

    public k(EnumSet<m> enumSet) {
        this.f39270c = enumSet;
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            TrustManager[] trustManagers = instance.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    this.f39268a = (X509TrustManager) trustManager;
                    this.f39269b = new l(c());
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (KeyStoreException e10) {
            e10.printStackTrace();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        } catch (KeyManagementException e12) {
            e12.printStackTrace();
        }
    }

    public SSLSocketFactory a() {
        return this.f39269b;
    }

    public X509TrustManager b() {
        return this.f39268a;
    }

    public String[] c() {
        String[] strArr = new String[this.f39270c.size()];
        Iterator<m> it = this.f39270c.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = it.next().toString();
            i10++;
        }
        return strArr;
    }
}
