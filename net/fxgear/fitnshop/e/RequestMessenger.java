package net.fxgear.fitnshop.e;

import android.os.Looper;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* compiled from: RequestMessenger */
public class RequestMessenger {

    /* renamed from: a  reason: collision with root package name */
    private static int f1147a = 10000;

    /* renamed from: b  reason: collision with root package name */
    private static int f1148b = 10000;
    private final String c = "UTF-8";
    private final String d = "http";
    private final String e = "https";
    private HttpURLConnection f;
    private BufferedReader g;
    private final HostnameVerifier h = new HostnameVerifier() {
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    };

    public String a(String str, String str2, HashMap<String, String> hashMap) throws IOException, IllegalArgumentException {
        InputStreamReader inputStreamReader;
        String readLine;
        URL url = new URL(str);
        if (url.getProtocol().toLowerCase().equals("https")) {
            c();
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            httpsURLConnection.setHostnameVerifier(this.h);
            this.f = httpsURLConnection;
        } else {
            this.f = (HttpURLConnection) url.openConnection();
        }
        this.f.setRequestMethod(str2);
        this.f.setReadTimeout(f1148b);
        this.f.setConnectTimeout(f1147a);
        this.f.setUseCaches(false);
        this.f.setDoInput(true);
        if (str2 != null && str2.equals("POST")) {
            this.f.setDoOutput(true);
            OutputStream outputStream = this.f.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
            if (hashMap != null) {
                String a2 = a(hashMap);
                if (a2 != null) {
                    bufferedWriter.write(a2);
                } else {
                    throw new IllegalArgumentException("ERROR :: urlQuery is null.");
                }
            }
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStream.close();
        }
        this.f.connect();
        StringBuilder sb = new StringBuilder();
        if (this.f.getResponseCode() == 200) {
            inputStreamReader = new InputStreamReader(this.f.getInputStream());
        } else {
            inputStreamReader = new InputStreamReader(this.f.getErrorStream());
        }
        this.g = new BufferedReader(inputStreamReader);
        while (this.g != null && (readLine = this.g.readLine()) != null) {
            sb.append(readLine + 10);
        }
        if (this.g != null) {
            this.g.close();
            this.g = null;
        }
        inputStreamReader.close();
        this.f.disconnect();
        this.f = null;
        return sb.toString();
    }

    public void a() {
        if (this.f == null) {
            return;
        }
        if (Looper.getMainLooper().getThread().equals(Thread.currentThread())) {
            new Thread(new Runnable() {
                public void run() {
                    e.this.b();
                }
            }).start();
        } else {
            b();
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        if (this.g != null) {
            try {
                this.g.close();
                this.g = null;
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        if (this.f != null) {
            this.f.disconnect();
        }
    }

    private void c() {
        TrustManager[] trustManagerArr = {new X509TrustManager() {
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            }

            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            }

            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init((KeyManager[]) null, trustManagerArr, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String a(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String next : hashMap.keySet()) {
            String str = hashMap.get(next);
            if (sb.length() > 0) {
                sb.append("&");
            }
            try {
                sb.append(URLEncoder.encode(next, "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode(str, "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return sb.toString();
    }
}
