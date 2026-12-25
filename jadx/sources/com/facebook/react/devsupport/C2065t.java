package com.facebook.react.devsupport;

import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.Settings;
import com.facebook.react.bridge.ReactContext;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.devsupport.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2065t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final b f29523j = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p007a6.a f29524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f29525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p092g6.e f29526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Hc.z f29527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2048b f29528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0 f29529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f29530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p092g6.c f29531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private W f29532i;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$a */
    private enum a {
        BUNDLE("bundle"),
        MAP("map");


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f29536u = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f29537q;

        a(String str) {
            this.f29537q = str;
        }

        public final String f() {
            return this.f29537q;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$b */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.reset();
                try {
                    Charset charsetForName = Charset.forName("UTF-8");
                    p026bb.n.f(charsetForName, "forName(...)");
                    byte[] bytes = str.getBytes(charsetForName);
                    p026bb.n.f(bytes, "getBytes(...)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    p026bb.I i10 = p026bb.I.f27321a;
                    String str2 = String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDigest[0]), Byte.valueOf(bArrDigest[1]), Byte.valueOf(bArrDigest[2]), Byte.valueOf(bArrDigest[3]), Byte.valueOf(bArrDigest[4]), Byte.valueOf(bArrDigest[5]), Byte.valueOf(bArrDigest[6]), Byte.valueOf(bArrDigest[7]), Byte.valueOf(bArrDigest[8]), Byte.valueOf(bArrDigest[9]), Byte.valueOf(bArrDigest[10]), Byte.valueOf(bArrDigest[11]), Byte.valueOf(bArrDigest[12]), Byte.valueOf(bArrDigest[13]), Byte.valueOf(bArrDigest[14]), Byte.valueOf(bArrDigest[15]), Byte.valueOf(bArrDigest[16]), Byte.valueOf(bArrDigest[17]), Byte.valueOf(bArrDigest[18]), Byte.valueOf(bArrDigest[19])}, 20));
                    p026bb.n.f(str2, "format(...)");
                    return str2;
                } catch (UnsupportedEncodingException e10) {
                    throw new AssertionError("This environment doesn't support UTF-8 encoding", e10);
                }
            } catch (NoSuchAlgorithmException e11) {
                throw new AssertionError("Could not get standard SHA-256 algorithm", e11);
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$c */
    public interface c {
        void a();

        void b();

        void c();

        void d();

        Map e();
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$d */
    public static final class d extends AsyncTask {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            p026bb.n.g(voidArr, "params");
            W w10 = C2065t.this.f29532i;
            if (w10 != null) {
                w10.closeQuietly();
            }
            C2065t.this.f29532i = null;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$e */
    public static final class e extends AsyncTask {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            p026bb.n.g(voidArr, "params");
            p092g6.c cVar = C2065t.this.f29531h;
            if (cVar != null) {
                cVar.e();
            }
            C2065t.this.f29531h = null;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$f */
    public static final class f implements InterfaceC0922f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReactContext f29540q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f29541r;

        f(ReactContext reactContext, String str) {
            this.f29540q = reactContext;
            this.f29541r = str;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            p026bb.n.g(interfaceC0921e, "call");
            p026bb.n.g(iOException, "e");
            ReactContext reactContext = this.f29540q;
            String str = this.f29541r;
            if (str == null) {
                str = "openDebugger error";
            }
            p288u6.d.d(reactContext, str);
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, Hc.D d10) {
            p026bb.n.g(interfaceC0921e, "call");
            p026bb.n.g(d10, "response");
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$g */
    public static final class g extends AsyncTask {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            p026bb.n.g(voidArr, "params");
            String str = (String) com.facebook.react.modules.systeminfo.a.f(C2065t.this.f29525b).get("deviceName");
            if (str == null) {
                p146k4.a.I("ReactNative", "Could not get device name from Inspector Host Metadata.");
                return null;
            }
            C2065t c2065t = C2065t.this;
            CxxInspectorPackagerConnection cxxInspectorPackagerConnection = new CxxInspectorPackagerConnection(C2065t.this.s(), str, C2065t.this.f29530g);
            cxxInspectorPackagerConnection.connect();
            c2065t.f29532i = cxxInspectorPackagerConnection;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.t$h */
    public static final class h extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f29543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2065t f29545c;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.t$h$a */
        public static final class a extends p092g6.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f29546a;

            a(c cVar) {
                this.f29546a = cVar;
            }

            @Override // p092g6.h
            public void b(Object obj) {
                this.f29546a.c();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.t$h$b */
        public static final class b extends p092g6.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f29547a;

            b(c cVar) {
                this.f29547a = cVar;
            }

            @Override // p092g6.h
            public void b(Object obj) {
                this.f29547a.b();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.t$h$c */
        public static final class c implements g6.g.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f29548a;

            c(c cVar) {
                this.f29548a = cVar;
            }

            @Override // g6.g.b
            public void a() {
                this.f29548a.a();
            }

            @Override // g6.g.b
            public void b() {
                this.f29548a.d();
            }
        }

        h(c cVar, String str, C2065t c2065t) {
            this.f29543a = cVar;
            this.f29544b = str;
            this.f29545c = c2065t;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            p026bb.n.g(voidArr, "backgroundParams");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("reload", new a(this.f29543a));
            linkedHashMap.put("devMenu", new b(this.f29543a));
            Map mapE = this.f29543a.e();
            if (mapE != null) {
                linkedHashMap.putAll(mapE);
            }
            linkedHashMap.putAll(new p092g6.b().e());
            c cVar = new c(this.f29543a);
            if (this.f29544b == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C2065t c2065t = this.f29545c;
            p092g6.c cVar2 = new p092g6.c(this.f29544b, this.f29545c.f29526c, linkedHashMap, cVar);
            cVar2.f();
            c2065t.f29531h = cVar2;
            return null;
        }
    }

    public C2065t(p007a6.a aVar, Context context, p092g6.e eVar) {
        p026bb.n.g(aVar, "settings");
        p026bb.n.g(context, "applicationContext");
        p026bb.n.g(eVar, "packagerConnectionSettings");
        this.f29524a = aVar;
        this.f29525b = context;
        this.f29526c = eVar;
        Hc.z.a aVar2 = new Hc.z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Hc.z zVarC = aVar2.f(5000L, timeUnit).P(0L, timeUnit).Q(0L, timeUnit).c();
        this.f29527d = zVarC;
        this.f29528e = new C2048b(zVarC);
        this.f29529f = new f0(zVarC);
        String packageName = context.getPackageName();
        p026bb.n.f(packageName, "getPackageName(...)");
        this.f29530g = packageName;
    }

    private final String k(String str, a aVar, String str2, boolean z10, boolean z11) {
        boolean zP = p();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : this.f29526c.a().entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str4.length() != 0) {
                sb2.append("&" + str3 + "=" + Uri.encode(str4));
            }
        }
        p026bb.I i10 = p026bb.I.f27321a;
        String str5 = String.format(Locale.US, "http://%s/%s.%s?platform=android&dev=%s&lazy=%s&minify=%s&app=%s&modulesOnly=%s&runModule=%s", Arrays.copyOf(new Object[]{str2, str, aVar.f(), Boolean.valueOf(zP), Boolean.valueOf(zP), Boolean.valueOf(t()), this.f29530g, z10 ? "true" : "false", z11 ? "true" : "false"}, 9));
        p026bb.n.f(str5, "format(...)");
        return str5 + (InspectorFlags.getFuseboxEnabled() ? "&excludeSource=true&sourcePaths=url-server" : "") + ((Object) sb2);
    }

    static /* synthetic */ String l(C2065t c2065t, String str, a aVar, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBundleURL");
        }
        if ((i10 & 4) != 0) {
            str2 = c2065t.f29526c.b();
        }
        String str3 = str2;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        return c2065t.k(str, aVar, str3, z12, z11);
    }

    public static /* synthetic */ void o(C2065t c2065t, M5.b bVar, File file, String str, C2048b.a aVar, Hc.B.a aVar2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadBundleFromURL");
        }
        if ((i10 & 16) != 0) {
            aVar2 = new Hc.B.a();
        }
        c2065t.n(bVar, file, str, aVar, aVar2);
    }

    private final boolean p() {
        return this.f29524a.h();
    }

    private final String r() {
        String str = this.f29530g;
        String string = Settings.Secure.getString(this.f29525b.getContentResolver(), "android_id");
        p026bb.I i10 = p026bb.I.f27321a;
        String str2 = String.format(Locale.US, "android-%s-%s-%s", Arrays.copyOf(new Object[]{str, string, InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"}, 3));
        p026bb.n.f(str2, "format(...)");
        return f29523j.b(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String s() {
        p026bb.I i10 = p026bb.I.f27321a;
        String str = String.format(Locale.US, "http://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b", Arrays.copyOf(new Object[]{this.f29526c.b(), Uri.encode(com.facebook.react.modules.systeminfo.a.e()), Uri.encode(this.f29530g), Uri.encode(r()), Boolean.valueOf(InspectorFlags.getIsProfilingBuild())}, 5));
        p026bb.n.f(str, "format(...)");
        return str;
    }

    private final boolean t() {
        return this.f29524a.g();
    }

    public final void i() {
        new d().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void j() {
        new e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void m() {
        W w10 = this.f29532i;
        if (w10 != null) {
            w10.sendEventToAllConnections("{ \"id\":1,\"method\":\"Debugger.disable\" }");
        }
    }

    public final void n(M5.b bVar, File file, String str, C2048b.a aVar, Hc.B.a aVar2) {
        p026bb.n.g(bVar, "callback");
        p026bb.n.g(file, "outputFile");
        p026bb.n.g(aVar2, "requestBuilder");
        this.f29528e.e(bVar, file, str, aVar, aVar2);
    }

    public String q(String str) {
        p026bb.n.g(str, "jsModulePath");
        return l(this, str, a.BUNDLE, this.f29526c.b(), false, false, 24, null);
    }

    public String u(String str) {
        p026bb.n.g(str, "mainModuleName");
        return l(this, str, a.BUNDLE, null, false, false, 28, null);
    }

    public void v(M5.g gVar) {
        p026bb.n.g(gVar, "callback");
        this.f29529f.a(this.f29526c.b(), gVar);
    }

    public final void w(ReactContext reactContext, String str) {
        p026bb.I i10 = p026bb.I.f27321a;
        String str2 = String.format(Locale.US, "http://%s/open-debugger?device=%s", Arrays.copyOf(new Object[]{this.f29526c.b(), Uri.encode(r())}, 2));
        p026bb.n.f(str2, "format(...)");
        this.f29527d.c(new Hc.B.a().m(str2).g("POST", Hc.C.f6795a.b(null, "")).b()).P(new f(reactContext, str));
    }

    public final void x() {
        if (this.f29532i != null) {
            p146k4.a.I("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void y(String str, c cVar) {
        p026bb.n.g(cVar, "commandListener");
        if (this.f29531h != null) {
            p146k4.a.I("ReactNative", "Packager connection already open, nooping.");
        } else {
            new h(cVar, str, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
