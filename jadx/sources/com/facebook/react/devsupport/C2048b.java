package com.facebook.react.devsupport;

import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Wc.AbstractC1568c;
import Wc.C1573h;
import Wc.InterfaceC1575j;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.react.devsupport.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2048b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0400b f29423c = new C0400b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Hc.z f29424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0921e f29425b;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$a */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0399a f29426c = new C0399a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29428b;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.b$a$a, reason: collision with other inner class name */
        public static final class C0399a {
            public /* synthetic */ C0399a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0399a() {
            }
        }

        public final void a(int i10) {
            this.f29428b = i10;
        }

        public final void b(String str) {
            this.f29427a = str;
        }

        public final String c() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", this.f29427a);
                jSONObject.put("filesChangedCount", this.f29428b);
                return jSONObject.toString();
            } catch (JSONException e10) {
                p146k4.a.n("BundleDownloader", "Can't serialize bundle info: ", e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$b, reason: collision with other inner class name */
    public static final class C0400b {
        public /* synthetic */ C0400b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(String str, Hc.t tVar, a aVar) {
            aVar.b(str);
            String strB = tVar.b("X-Metro-Files-Changed-Count");
            if (strB != null) {
                try {
                    aVar.a(Integer.parseInt(strB));
                } catch (NumberFormatException e10) {
                    aVar.a(-2);
                    p146k4.a.n("BundleDownloader", "Can't populate bundle info: ", e10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(InterfaceC1575j interfaceC1575j, File file) throws IOException {
            Wc.Y yC = AbstractC1568c.a().c(file);
            try {
                interfaceC1575j.m0(yC);
                Xa.c.a(yC, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(yC, th);
                    throw th2;
                }
            }
        }

        private C0400b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$c */
    public static final class c implements InterfaceC0922f {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ M5.b f29430r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ File f29431s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ a f29432t;

        c(M5.b bVar, File file, a aVar) {
            this.f29430r = bVar;
            this.f29431s = file;
            this.f29432t = aVar;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            InterfaceC0921e interfaceC0921e2;
            p026bb.n.g(interfaceC0921e, "call");
            p026bb.n.g(iOException, "e");
            if (C2048b.this.f29425b == null || ((interfaceC0921e2 = C2048b.this.f29425b) != null && interfaceC0921e2.J())) {
                C2048b.this.f29425b = null;
                return;
            }
            C2048b.this.f29425b = null;
            String string = interfaceC0921e.b().b().toString();
            this.f29430r.b(E5.c.f4576r.a(string, "Could not connect to development server.", "URL: " + string, iOException));
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        
            if (r11.J() == true) goto L10;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v10 */
        /* JADX WARN: Type inference failed for: r11v15, types: [Hc.D] */
        /* JADX WARN: Type inference failed for: r11v16, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v20 */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5, types: [Hc.e] */
        /* JADX WARN: Type inference failed for: r11v6 */
        @Override // Hc.InterfaceC0922f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m(Hc.InterfaceC0921e r11, Hc.D r12) throws java.io.IOException {
            /*
                r10 = this;
                java.lang.String r0 = "call"
                p026bb.n.g(r11, r0)
                java.lang.String r11 = "response"
                p026bb.n.g(r12, r11)
                com.facebook.react.devsupport.b r0 = com.facebook.react.devsupport.C2048b.this
                java.io.File r4 = r10.f29431s
                com.facebook.react.devsupport.b$a r5 = r10.f29432t
                M5.b r6 = r10.f29430r
                Hc.e r11 = com.facebook.react.devsupport.C2048b.a(r0)     // Catch: java.lang.Throwable -> L79
                r8 = 0
                if (r11 == 0) goto L26
                Hc.e r11 = com.facebook.react.devsupport.C2048b.a(r0)     // Catch: java.lang.Throwable -> L79
                r1 = 1
                if (r11 == 0) goto L30
                boolean r11 = r11.J()     // Catch: java.lang.Throwable -> L29
                if (r11 != r1) goto L30
            L26:
                r11 = r12
                goto Lad
            L29:
                r0 = move-exception
                r11 = r0
                r9 = r12
                r12 = r11
                r11 = r9
                goto Lb4
            L30:
                com.facebook.react.devsupport.C2048b.d(r0, r8)     // Catch: java.lang.Throwable -> L79
                Hc.B r11 = r12.j()     // Catch: java.lang.Throwable -> L79
                Hc.u r11 = r11.b()     // Catch: java.lang.Throwable -> L79
                java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L79
                java.lang.String r2 = "content-type"
                r3 = 2
                java.lang.String r2 = Hc.D.P(r12, r2, r8, r3, r8)     // Catch: java.lang.Throwable -> L79
                if (r2 != 0) goto L4a
                java.lang.String r2 = ""
            L4a:
                java.lang.String r3 = "multipart/mixed;.*boundary=\"([^\"]+)\""
                java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)     // Catch: java.lang.Throwable -> L79
                java.util.regex.Matcher r3 = r3.matcher(r2)     // Catch: java.lang.Throwable -> L79
                int r2 = r2.length()     // Catch: java.lang.Throwable -> L79
                if (r2 <= 0) goto L7c
                boolean r2 = r3.find()     // Catch: java.lang.Throwable -> L79
                if (r2 == 0) goto L7c
                java.lang.String r1 = r3.group(r1)     // Catch: java.lang.Throwable -> L79
                java.lang.Object r1 = A5.a.c(r1)     // Catch: java.lang.Throwable -> L79
                r3 = r1
                java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L79
                p026bb.n.d(r3)     // Catch: java.lang.Throwable -> L79
                r1 = r11
                r2 = r12
                com.facebook.react.devsupport.C2048b.c(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L75
                r11 = r2
                goto L9f
            L75:
                r0 = move-exception
                r11 = r2
            L77:
                r12 = r0
                goto Lb4
            L79:
                r0 = move-exception
                r11 = r12
                goto L77
            L7c:
                r1 = r11
                r11 = r12
                Hc.E r12 = r11.a()     // Catch: java.lang.Throwable -> La5
                if (r12 == 0) goto L9a
                int r2 = r11.b()     // Catch: java.lang.Throwable -> L97
                Hc.t r3 = r11.e()     // Catch: java.lang.Throwable -> L97
                r7 = r6
                r6 = r5
                r5 = r4
                Wc.j r4 = r12.P0()     // Catch: java.lang.Throwable -> L97
                com.facebook.react.devsupport.C2048b.b(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L97
                goto L9a
            L97:
                r0 = move-exception
                r1 = r0
                goto La7
            L9a:
                Ma.D r0 = Ma.D.f10906a     // Catch: java.lang.Throwable -> L97
                Xa.c.a(r12, r8)     // Catch: java.lang.Throwable -> La5
            L9f:
                Ma.D r12 = Ma.D.f10906a     // Catch: java.lang.Throwable -> La5
                Xa.c.a(r11, r8)
                return
            La5:
                r0 = move-exception
                goto L77
            La7:
                throw r1     // Catch: java.lang.Throwable -> La8
            La8:
                r0 = move-exception
                Xa.c.a(r12, r1)     // Catch: java.lang.Throwable -> La5
                throw r0     // Catch: java.lang.Throwable -> La5
            Lad:
                com.facebook.react.devsupport.C2048b.d(r0, r8)     // Catch: java.lang.Throwable -> La5
                Xa.c.a(r11, r8)
                return
            Lb4:
                throw r12     // Catch: java.lang.Throwable -> Lb5
            Lb5:
                r0 = move-exception
                Xa.c.a(r11, r12)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.devsupport.C2048b.c.m(Hc.e, Hc.D):void");
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$d */
    public static final class d implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Hc.D f29433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2048b f29434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f29435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ File f29436d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f29437e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ M5.b f29438f;

        d(Hc.D d10, C2048b c2048b, String str, File file, a aVar, M5.b bVar) {
            this.f29433a = d10;
            this.f29434b = c2048b;
            this.f29435c = str;
            this.f29436d = file;
            this.f29437e = aVar;
            this.f29438f = bVar;
        }

        @Override // com.facebook.react.devsupport.e0.a
        public void a(Map map, long j10, long j11) {
            p026bb.n.g(map, "headers");
            if (p026bb.n.c("application/javascript", map.get("Content-Type"))) {
                M5.b bVar = this.f29438f;
                long j12 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                bVar.c("Downloading", Integer.valueOf((int) (j10 / j12)), Integer.valueOf((int) (j11 / j12)));
            }
        }

        @Override // com.facebook.react.devsupport.e0.a
        public void b(Map map, C1573h c1573h, boolean z10) throws IOException {
            p026bb.n.g(map, "headers");
            p026bb.n.g(c1573h, "body");
            if (z10) {
                int iB = this.f29433a.b();
                if (map.containsKey("X-Http-Status")) {
                    iB = Integer.parseInt((String) map.getOrDefault("X-Http-Status", "0"));
                }
                this.f29434b.f(this.f29435c, iB, Hc.t.f7113r.a(map), c1573h, this.f29436d, this.f29437e, this.f29438f);
                return;
            }
            if (map.containsKey("Content-Type") && p026bb.n.c(map.get("Content-Type"), "application/json")) {
                try {
                    JSONObject jSONObject = new JSONObject(c1573h.J0());
                    this.f29438f.c(jSONObject.has("status") ? jSONObject.getString("status") : "Bundling", jSONObject.has("done") ? Integer.valueOf(jSONObject.getInt("done")) : null, jSONObject.has("total") ? Integer.valueOf(jSONObject.getInt("total")) : null);
                } catch (JSONException e10) {
                    p146k4.a.m("ReactNative", "Error parsing progress JSON. " + e10);
                }
            }
        }
    }

    public C2048b(Hc.z zVar) {
        p026bb.n.g(zVar, "client");
        this.f29424a = zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(String str, int i10, Hc.t tVar, InterfaceC1575j interfaceC1575j, File file, a aVar, M5.b bVar) throws IOException {
        if (i10 == 200) {
            if (aVar != null) {
                f29423c.c(str, tVar, aVar);
            }
            File file2 = new File(file.getPath() + ".tmp");
            if (!f29423c.d(interfaceC1575j, file2) || file2.renameTo(file)) {
                bVar.a();
                return;
            }
            throw new IOException("Couldn't rename " + file2 + " to " + file);
        }
        String strJ0 = interfaceC1575j.J0();
        E5.c cVarC = E5.c.f4576r.c(str, strJ0);
        if (cVarC != null) {
            bVar.b(cVarC);
            return;
        }
        String str2 = "The development server returned response error code: " + i10 + "\n\nURL: " + str + "\n\nBody:\n" + strJ0;
        p026bb.n.f(str2, "toString(...)");
        bVar.b(new E5.c(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(String str, Hc.D d10, String str2, File file, a aVar, M5.b bVar) {
        if (d10.a() == null) {
            bVar.b(new E5.c(p308vc.q.j("\n                    Error while reading multipart response.\n                    \n                    Response body was empty: " + d10.b() + "\n                    \n                    URL: " + str + "\n                    \n                    \n                    ")));
            return;
        }
        Hc.E eA = d10.a();
        InterfaceC1575j interfaceC1575jP0 = eA != null ? eA.P0() : null;
        if (interfaceC1575jP0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (new e0(interfaceC1575jP0, str2).d(new d(d10, this, str, file, aVar, bVar))) {
            return;
        }
        bVar.b(new E5.c(p308vc.q.j("\n                    Error while reading multipart response.\n                    \n                    Response code: " + d10.b() + "\n                    \n                    URL: " + str + "\n                    \n                    \n                    ")));
    }

    public final void e(M5.b bVar, File file, String str, a aVar, Hc.B.a aVar2) {
        p026bb.n.g(bVar, "callback");
        p026bb.n.g(file, "outputFile");
        p026bb.n.g(aVar2, "requestBuilder");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        InterfaceC0921e interfaceC0921eC = this.f29424a.c(aVar2.m(str).a("Accept", "multipart/mixed").b());
        this.f29425b = interfaceC0921eC;
        if (interfaceC0921eC == null) {
            throw new IllegalStateException("Required value was null.");
        }
        interfaceC0921eC.P(new c(bVar, file, aVar));
    }
}
