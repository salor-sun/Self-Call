package I1;

import G1.AbstractC0899v;
import G1.Y;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import p023b8.AbstractC1932o;
import p023b8.AbstractC1938v;
import p023b8.U;

/* JADX INFO: loaded from: classes.dex */
public class p extends AbstractC0927b implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f7445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final x f7448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x f7449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p009a8.m f7450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f7451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n f7452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f7453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f7454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f7456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f7457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f7458t;

    public static final class b implements f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private B f7460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p009a8.m f7461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f7462d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f7465g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7466h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7467i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f7459a = new x();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7463e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7464f = 8000;

        @Override // I1.f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p a() {
            p pVar = new p(this.f7462d, this.f7463e, this.f7464f, this.f7465g, this.f7466h, this.f7459a, this.f7461c, this.f7467i);
            B b10 = this.f7460b;
            if (b10 != null) {
                pVar.i(b10);
            }
            return pVar;
        }

        public b c(String str) {
            this.f7462d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends AbstractC1932o {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Map f7468q;

        public c(Map map) {
            this.f7468q = map;
        }

        public static /* synthetic */ boolean p(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean q(String str) {
            return str != null;
        }

        @Override // p023b8.AbstractC1932o, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.h(obj);
        }

        @Override // p023b8.AbstractC1932o, java.util.Map
        public Set entrySet() {
            return U.b(super.entrySet(), new p009a8.m() { // from class: I1.q
                @Override // p009a8.m
                public final boolean apply(Object obj) {
                    return p.c.p((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.m(obj);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023b8.AbstractC1933p
        public Map g() {
            return this.f7468q;
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.n();
        }

        @Override // p023b8.AbstractC1932o, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // p023b8.AbstractC1932o, java.util.Map
        public Set keySet() {
            return U.b(super.keySet(), new p009a8.m() { // from class: I1.r
                @Override // p009a8.m
                public final boolean apply(Object obj) {
                    return p.c.q((String) obj);
                }
            });
        }

        @Override // p023b8.AbstractC1932o, java.util.Map
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // p023b8.AbstractC1932o, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    private void A(long j10, n nVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) Y.l(this.f7454p)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new u(new InterruptedIOException(), nVar, 2000, 1);
            }
            if (i10 == -1) {
                throw new u(nVar, 2008, 1);
            }
            j10 -= (long) i10;
            p(i10);
        }
    }

    private void t() {
        HttpURLConnection httpURLConnection = this.f7453o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                AbstractC0899v.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
        }
    }

    private URL u(URL url, String str, n nVar) throws u {
        if (str == null) {
            throw new u("Null location redirect", nVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new u("Unsupported protocol redirect: " + protocol, nVar, 2001, 1);
            }
            if (this.f7443e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f7444f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new u(e10, nVar, 2001, 1);
                }
            }
            throw new u("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", nVar, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new u(e11, nVar, 2001, 1);
        }
    }

    private static boolean v(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection w(n nVar) throws IOException {
        URL url = new URL(nVar.f7408a.toString());
        int i10 = nVar.f7410c;
        byte[] bArr = nVar.f7411d;
        long j10 = nVar.f7414g;
        long j11 = nVar.f7415h;
        int i11 = 1;
        boolean zD = nVar.d(1);
        if (!this.f7443e && !this.f7444f && !this.f7451m) {
            return x(url, i10, bArr, j10, j11, zD, true, nVar.f7412e);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new u(new NoRouteToHostException("Too many redirects: " + i13), nVar, 2001, 1);
            }
            HttpURLConnection httpURLConnectionX = x(url, i10, bArr, j10, j11, zD, false, nVar.f7412e);
            int responseCode = httpURLConnectionX.getResponseCode();
            String headerField = httpURLConnectionX.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionX.disconnect();
                url = u(url, headerField, nVar);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionX;
                }
                httpURLConnectionX.disconnect();
                if (!this.f7451m || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = u(url, headerField, nVar);
            }
            i12 = i13;
            i11 = 1;
        }
    }

    private HttpURLConnection x(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map map) throws IOException {
        HttpURLConnection httpURLConnectionY = y(url);
        httpURLConnectionY.setConnectTimeout(this.f7445g);
        httpURLConnectionY.setReadTimeout(this.f7446h);
        HashMap map2 = new HashMap();
        x xVar = this.f7448j;
        if (xVar != null) {
            map2.putAll(xVar.b());
        }
        map2.putAll(this.f7449k.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionY.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = y.a(j10, j11);
        if (strA != null) {
            httpURLConnectionY.setRequestProperty("Range", strA);
        }
        String str = this.f7447i;
        if (str != null) {
            httpURLConnectionY.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionY.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionY.setInstanceFollowRedirects(z11);
        httpURLConnectionY.setDoOutput(bArr != null);
        httpURLConnectionY.setRequestMethod(n.c(i10));
        if (bArr == null) {
            httpURLConnectionY.connect();
            return httpURLConnectionY;
        }
        httpURLConnectionY.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionY.connect();
        OutputStream outputStream = httpURLConnectionY.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionY;
    }

    private int z(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f7457s;
        if (j10 != -1) {
            long j11 = j10 - this.f7458t;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) Y.l(this.f7454p)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f7458t += (long) i12;
        p(i12);
        return i12;
    }

    @Override // I1.f
    public void close() {
        try {
            InputStream inputStream = this.f7454p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new u(e10, (n) Y.l(this.f7452n), 2000, 3);
                }
            }
            this.f7454p = null;
            t();
            if (this.f7455q) {
                this.f7455q = false;
                q();
            }
            this.f7453o = null;
            this.f7452n = null;
        } catch (Throwable th) {
            this.f7454p = null;
            t();
            if (this.f7455q) {
                this.f7455q = false;
                q();
            }
            this.f7453o = null;
            this.f7452n = null;
            throw th;
        }
    }

    @Override // I1.f
    public Uri f() {
        HttpURLConnection httpURLConnection = this.f7453o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        n nVar = this.f7452n;
        if (nVar != null) {
            return nVar.f7408a;
        }
        return null;
    }

    @Override // I1.f
    public long g(n nVar) throws u {
        byte[] bArrB;
        this.f7452n = nVar;
        long j10 = 0;
        this.f7458t = 0L;
        this.f7457s = 0L;
        r(nVar);
        try {
            HttpURLConnection httpURLConnectionW = w(nVar);
            this.f7453o = httpURLConnectionW;
            this.f7456r = httpURLConnectionW.getResponseCode();
            String responseMessage = httpURLConnectionW.getResponseMessage();
            int i10 = this.f7456r;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionW.getHeaderFields();
                if (this.f7456r == 416) {
                    if (nVar.f7414g == y.c(httpURLConnectionW.getHeaderField("Content-Range"))) {
                        this.f7455q = true;
                        s(nVar);
                        long j11 = nVar.f7415h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionW.getErrorStream();
                try {
                    bArrB = errorStream != null ? p037c8.a.b(errorStream) : Y.f6145f;
                } catch (IOException unused) {
                    bArrB = Y.f6145f;
                }
                byte[] bArr = bArrB;
                t();
                throw new w(this.f7456r, responseMessage, this.f7456r == 416 ? new k(2008) : null, headerFields, nVar, bArr);
            }
            String contentType = httpURLConnectionW.getContentType();
            p009a8.m mVar = this.f7450l;
            if (mVar != null && !mVar.apply(contentType)) {
                t();
                throw new v(contentType, nVar);
            }
            if (this.f7456r == 200) {
                long j12 = nVar.f7414g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zV = v(httpURLConnectionW);
            if (zV) {
                this.f7457s = nVar.f7415h;
            } else {
                long j13 = nVar.f7415h;
                if (j13 != -1) {
                    this.f7457s = j13;
                } else {
                    long jB = y.b(httpURLConnectionW.getHeaderField("Content-Length"), httpURLConnectionW.getHeaderField("Content-Range"));
                    this.f7457s = jB != -1 ? jB - j10 : -1L;
                }
            }
            try {
                this.f7454p = httpURLConnectionW.getInputStream();
                if (zV) {
                    this.f7454p = new GZIPInputStream(this.f7454p);
                }
                this.f7455q = true;
                s(nVar);
                try {
                    A(j10, nVar);
                    return this.f7457s;
                } catch (IOException e10) {
                    t();
                    if (e10 instanceof u) {
                        throw ((u) e10);
                    }
                    throw new u(e10, nVar, 2000, 1);
                }
            } catch (IOException e11) {
                t();
                throw new u(e11, nVar, 2000, 1);
            }
        } catch (IOException e12) {
            t();
            throw u.c(e12, nVar, 1);
        }
    }

    @Override // I1.f
    public Map h() {
        HttpURLConnection httpURLConnection = this.f7453o;
        return httpURLConnection == null ? AbstractC1938v.l() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) throws u {
        try {
            return z(bArr, i10, i11);
        } catch (IOException e10) {
            throw u.c(e10, (n) Y.l(this.f7452n), 2);
        }
    }

    HttpURLConnection y(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    private p(String str, int i10, int i11, boolean z10, boolean z11, x xVar, p009a8.m mVar, boolean z12) {
        super(true);
        this.f7447i = str;
        this.f7445g = i10;
        this.f7446h = i11;
        this.f7443e = z10;
        this.f7444f = z11;
        if (z10 && z11) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f7448j = xVar;
        this.f7450l = mVar;
        this.f7449k = new x();
        this.f7451m = z12;
    }
}
