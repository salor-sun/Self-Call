package P8;

import M8.B1;
import M8.D1;
import M8.E1;
import M8.F1;
import M8.G;
import M8.H;
import M8.R1;
import M8.T;
import M8.T1;
import M8.U1;
import M8.V;
import Ma.D;
import Ma.r;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Sa.m;
import Xa.s;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.n;
import p150k8.l;
import p308vc.C3086d;
import p308vc.q;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p150k8.d f12868a = new p150k8.d();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f12869z = new a();

        a() {
            super(1, e.class, "openConnection", "openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final HttpURLConnection c(String str) {
            n.g(str, "p0");
            return e.f(str);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12870u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ T1 f12871v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1 f12872w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f12873x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(T1 t10, Function1 function1, String str, Qa.e eVar) {
            super(2, eVar);
            this.f12871v = t10;
            this.f12872w = function1;
            this.f12873x = str;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new b(this.f12871v, this.f12872w, this.f12873x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws ProtocolException, UnsupportedEncodingException {
            Ra.b.e();
            if (this.f12870u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            R1 r1A = this.f12871v.a();
            if (r1A == null) {
                throw new IllegalArgumentException("Google Play validation requires google options (packageName, purchaseToken, accessToken)");
            }
            String strB = r1A.b();
            String strC = r1A.c();
            String strA = r1A.a();
            Boolean boolE = r1A.e();
            if (q.i0(strB) || q.i0(strC) || q.i0(strA)) {
                throw new IllegalArgumentException("Google Play validation requires packageName, purchaseToken, and accessToken");
            }
            String strD = r1A.d();
            String str = n.c(boolE, Sa.b.a(true)) ? "subscriptions" : "products";
            HttpURLConnection httpURLConnection = (HttpURLConnection) this.f12872w.c("https://androidpublisher.googleapis.com/androidpublisher/v3/applications/" + e.e(strB) + "/purchases/" + str + "/" + e.e(strD) + "/tokens/" + e.e(strC));
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Bearer ");
            sb2.append(strA);
            httpURLConnection.setRequestProperty("Authorization", sb2.toString());
            try {
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    String str2 = null;
                    if (errorStream != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, C3086d.f44783b), 8192);
                        try {
                            String strC2 = s.c(bufferedReader);
                            Xa.c.a(bufferedReader, null);
                            str2 = strC2;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                Xa.c.a(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    String strG = e.g(str2, "");
                    if (200 > responseCode || responseCode >= 300) {
                        V.f10099a.l("verifyPurchase failed (HTTP " + responseCode + "): " + strG, this.f12873x);
                        throw T.h.f9985w;
                    }
                    try {
                        android.support.v4.media.session.b.a(e.f12868a.h(strG, U1.class));
                        throw T.h.f9985w;
                    } catch (l e10) {
                        V.f10099a.l("Failed to parse purchase verification response: " + e10.getMessage(), this.f12873x);
                        throw T.h.f9985w;
                    }
                } catch (IOException e11) {
                    V.f10099a.l("Network error during purchase verification: " + e11.getMessage(), this.f12873x);
                    throw T.m.f10013w;
                }
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ class c extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final c f12874z = new c();

        c() {
            super(1, e.class, "openConnection", "openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final HttpURLConnection c(String str) {
            n.g(str, "p0");
            return e.f(str);
        }
    }

    static final class d extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12875u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f12876v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ E1 f12877w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function1 f12878x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f12879y;

        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f12880a;

            static {
                int[] iArr = new int[G.values().length];
                try {
                    iArr[G.Amazon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[G.Google.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f12880a = iArr;
            }
        }

        public static final class b extends p248r8.a {
            b() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(E1 e10, Function1 function1, String str, Qa.e eVar) {
            super(2, eVar);
            this.f12877w = e10;
            this.f12878x = function1;
            this.f12879y = str;
        }

        private static final Map A(E1 e10) {
            B1 b1A = e10.a();
            if (b1A == null) {
                throw new IllegalArgumentException("IAPKit Amazon verification requires amazon options");
            }
            String strC = b1A.c();
            String string = strC != null ? q.f1(strC).toString() : null;
            if (string == null) {
                string = "";
            }
            String string2 = q.f1(b1A.a()).toString();
            if (q.i0(string) || q.i0(string2)) {
                throw new IllegalArgumentException("IAPKit Amazon verification requires userId and receiptId");
            }
            Map mapM = O.m(v.a("store", G.Amazon.f()), v.a("userId", string), v.a("receiptId", string2));
            Boolean boolB = b1A.b();
            if (boolB != null) {
                mapM.put("sandbox", boolB);
            }
            return mapM;
        }

        private static final Map C(E1 e10) {
            D1 d1E = e10.e();
            if (d1E == null) {
                throw new IllegalArgumentException("IAPKit Google verification requires google options");
            }
            if (q.i0(d1E.a())) {
                throw new IllegalArgumentException("IAPKit Google verification requires purchaseToken");
            }
            return O.m(v.a("store", G.Google.f()), v.a("purchaseToken", d1E.a()));
        }

        private static final String D(Map map) {
            Object obj = map.get("errors");
            if (obj instanceof List) {
                Object objL0 = AbstractC1199u.l0((List) obj);
                if (objL0 instanceof Map) {
                    return D((Map) objL0);
                }
            }
            Object obj2 = map.get("details");
            if (obj2 instanceof Map) {
                Object obj3 = ((Map) obj2).get("originalError");
                if (obj3 instanceof String) {
                    return E((String) obj3);
                }
            }
            Object obj4 = map.get("message");
            String str = obj4 instanceof String ? (String) obj4 : null;
            if (str != null) {
                return E(str);
            }
            Object obj5 = map.get("error");
            String str2 = obj5 instanceof String ? (String) obj5 : null;
            if (str2 != null) {
                return E(str2);
            }
            return null;
        }

        private static final String E(String str) {
            String strD;
            try {
                Object objH = e.f12868a.h(str, Map.class);
                Map map = objH instanceof Map ? (Map) objH : null;
                return (map == null || (strD = D(map)) == null) ? str : strD;
            } catch (Exception unused) {
            }
        }

        private static final T.u F() {
            return new T.u("IAPKit returned malformed response");
        }

        private static final Map G(Type type, String str, String str2) throws T.u {
            try {
                Map map = (Map) e.f12868a.i(str2, type);
                if (map != null) {
                    return map;
                }
                throw F();
            } catch (l e10) {
                V.f10099a.l("Failed to parse IAPKit verification response: " + e10.getMessage(), str);
                throw new T.u("Failed to parse response");
            }
        }

        private static final F1 J(G g10, N n10, Map map) throws T.u {
            Object objB;
            Object objB2;
            Object obj = map.get("errors");
            if ((obj instanceof List) && !((Collection) obj).isEmpty()) {
                String strD = D(map);
                if (strD == null) {
                    strD = "IAPKit verification failed";
                }
                throw new T.u(strD);
            }
            Object obj2 = map.get("isValid");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            if (bool == null) {
                throw F();
            }
            boolean zBooleanValue = bool.booleanValue();
            Object obj3 = map.get("state");
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                throw F();
            }
            Object obj4 = map.get("store");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            if (str2 != null) {
                try {
                    Ma.q.a aVar = Ma.q.f10928r;
                    objB = Ma.q.b(G.f9699r.a(str2));
                } catch (Throwable th) {
                    Ma.q.a aVar2 = Ma.q.f10928r;
                    objB = Ma.q.b(r.a(th));
                }
                G g11 = (G) (Ma.q.f(objB) ? null : objB);
                if (g11 != null) {
                    if (g11 != g10) {
                        throw F();
                    }
                    Locale locale = Locale.ROOT;
                    n.f(locale, "ROOT");
                    String lowerCase = str.toLowerCase(locale);
                    n.f(lowerCase, "toLowerCase(...)");
                    try {
                        objB2 = Ma.q.b(H.f9725r.a(q.H(lowerCase, "_", "-", false, 4, null)));
                    } catch (Throwable th2) {
                        Ma.q.a aVar3 = Ma.q.f10928r;
                        objB2 = Ma.q.b(r.a(th2));
                    }
                    H h10 = H.Unknown;
                    if (Ma.q.f(objB2)) {
                        objB2 = h10;
                    }
                    return new F1(zBooleanValue, (H) objB2, g11);
                }
            }
            throw F();
        }

        private static final String M(E1 e10) throws T.C1048d {
            String host;
            String path;
            int port;
            String strD = e10.d();
            String lowerCase = null;
            String string = strD != null ? q.f1(strD).toString() : null;
            if (string == null || string.length() == 0) {
                return "https://kit.openiap.dev/v1/purchase/verify";
            }
            boolean z10 = true;
            String strG1 = q.g1(string, '/');
            try {
                URI uri = new URI(strG1);
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale locale = Locale.ROOT;
                    n.f(locale, "ROOT");
                    lowerCase = scheme.toLowerCase(locale);
                    n.f(lowerCase, "toLowerCase(...)");
                }
                if (uri.getPort() != -1 && (1 > (port = uri.getPort()) || port >= 65536)) {
                    z10 = false;
                }
                if ((!n.c(lowerCase, "http") && !n.c(lowerCase, "https")) || (host = uri.getHost()) == null || q.i0(host) || uri.getRawUserInfo() != null || uri.getRawQuery() != null || uri.getRawFragment() != null || (((path = uri.getPath()) != null && path.length() != 0) || !z10)) {
                    throw new T.C1048d("IAPKit baseUrl must be a valid HTTP(S) origin");
                }
                return strG1 + "/v1/purchase/verify";
            } catch (URISyntaxException unused) {
                throw new T.C1048d("IAPKit baseUrl must be a valid HTTP(S) origin");
            }
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            d dVar = new d(this.f12877w, this.f12878x, this.f12879y, eVar);
            dVar.f12876v = obj;
            return dVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws ProtocolException {
            int i10;
            Map mapA;
            String strD;
            N n10 = (N) this.f12876v;
            Ra.b.e();
            if (this.f12875u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            boolean z10 = false;
            boolean z11 = this.f12877w.c() != null;
            boolean z12 = this.f12877w.e() != null;
            boolean z13 = this.f12877w.a() != null;
            List listO = AbstractC1199u.o(Sa.b.a(z11), Sa.b.a(z12), Sa.b.a(z13));
            if (listO == null || !listO.isEmpty()) {
                Iterator it = listO.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue() && (i10 = i10 + 1) < 0) {
                        AbstractC1199u.u();
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 != 1 || z11) {
                throw new IllegalArgumentException("IAPKit verification on Android requires exactly one google or amazon payload");
            }
            G g10 = z13 ? G.Amazon : G.Google;
            int i11 = a.f12880a[g10.ordinal()];
            if (i11 == 1) {
                mapA = A(this.f12877w);
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException("IAPKit verification on Android does not support " + g10.f());
                }
                mapA = C(this.f12877w);
            }
            Object objC = this.f12878x.c(M(this.f12877w));
            E1 e10 = this.f12877w;
            HttpURLConnection httpURLConnection = (HttpURLConnection) objC;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            String strB = e10.b();
            String str = null;
            if (strB != null) {
                if (q.i0(strB)) {
                    strB = null;
                }
                if (strB != null) {
                    httpURLConnection.setRequestProperty("Authorization", "Bearer " + strB);
                }
            }
            try {
                try {
                    String strR = e.f12868a.r(mapA);
                    Type typeD = new b().d();
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        n.d(strR);
                        Charset charset = C3086d.f44783b;
                        byte[] bytes = strR.getBytes(charset);
                        n.f(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        D d10 = D.f10906a;
                        Xa.c.a(outputStream, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        InputStream inputStream = 200 <= responseCode && responseCode < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                        if (inputStream != null) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                            try {
                                String strC = s.c(bufferedReader);
                                Xa.c.a(bufferedReader, null);
                                str = strC;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    Xa.c.a(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        }
                        String strG = e.g(str, "");
                        if (200 <= responseCode && responseCode < 300) {
                            z10 = true;
                        }
                        if (z10) {
                            F1 f1J = J(g10, n10, G(typeD, this.f12879y, strG));
                            httpURLConnection.disconnect();
                            return f1J;
                        }
                        V.f10099a.l("verifyPurchaseWithProvider failed (HTTP " + responseCode + ") [" + g10 + "]", this.f12879y);
                        try {
                            Map map = (Map) e.f12868a.i(strG, typeD);
                            n.d(map);
                            strD = D(map);
                            if (strD == null) {
                                strD = "HTTP " + responseCode;
                            }
                        } catch (Exception unused) {
                            strD = "HTTP " + responseCode;
                        }
                        throw new T.u(strD);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            Xa.c.a(outputStream, th3);
                            throw th4;
                        }
                    }
                } catch (IOException e11) {
                    V.f10099a.l("Network error during IAPKit verification: " + e11.getMessage(), this.f12879y);
                    throw T.m.f10013w;
                }
            } catch (Throwable th5) {
                httpURLConnection.disconnect();
                throw th5;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str, C3086d.f44783b.name());
        n.f(strEncode, "encode(...)");
        return q.H(strEncode, "+", "%20", false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpURLConnection f(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        n.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String str, String str2) {
        return str == null ? str2 : str;
    }

    public static final Object h(T1 t10, String str, Function1 function1, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new b(t10, function1, str, null), eVar);
    }

    public static /* synthetic */ Object i(T1 t10, String str, Function1 function1, Qa.e eVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = a.f12869z;
        }
        return h(t10, str, function1, eVar);
    }

    public static final Object j(E1 e10, String str, Function1 function1, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new d(e10, function1, str, null), eVar);
    }

    public static /* synthetic */ Object k(E1 e10, String str, Function1 function1, Qa.e eVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = c.f12874z;
        }
        return j(e10, str, function1, eVar);
    }
}
