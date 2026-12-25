package p092g6;

import Ma.D;
import Na.AbstractC1199u;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p026bb.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final d f35820u = new d(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f35821v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35822q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f35823r = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map f35824s = new LinkedHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f35825t;

    public static final class a extends i {
        a() {
        }

        @Override // p092g6.h
        public void a(Object obj, j jVar) {
            n.g(jVar, "responder");
            Map map = b.this.f35824s;
            b bVar = b.this;
            synchronized (map) {
                try {
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { mode: string, filename: string }");
                        }
                        String strOptString = jSONObject.optString("mode");
                        if (strOptString == null) {
                            throw new Exception("missing params.mode");
                        }
                        String strOptString2 = jSONObject.optString("filename");
                        if (strOptString2 == null) {
                            throw new Exception("missing params.filename");
                        }
                        if (!n.c(strOptString, "r")) {
                            throw new IllegalArgumentException(("unsupported mode: " + strOptString).toString());
                        }
                        jVar.a(Integer.valueOf(bVar.d(strOptString2)));
                        D d10 = D.f10906a;
                    } catch (Exception e10) {
                        jVar.b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g6.b$b, reason: collision with other inner class name */
    public static final class C0472b extends i {
        C0472b() {
        }

        @Override // p092g6.h
        public void a(Object obj, j jVar) {
            n.g(jVar, "responder");
            Map map = b.this.f35824s;
            b bVar = b.this;
            synchronized (map) {
                try {
                    try {
                        if (!(obj instanceof Number)) {
                            throw new Exception("params must be a file handle");
                        }
                        e eVar = (e) bVar.f35824s.get(obj);
                        if (eVar == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        J.c(bVar.f35824s).remove(obj);
                        eVar.a();
                        jVar.a("");
                        D d10 = D.f10906a;
                    } catch (Exception e10) {
                        jVar.b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class c extends i {
        c() {
        }

        @Override // p092g6.h
        public void a(Object obj, j jVar) {
            n.g(jVar, "responder");
            Map map = b.this.f35824s;
            b bVar = b.this;
            synchronized (map) {
                try {
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { file: handle, size: number }");
                        }
                        int iOptInt = jSONObject.optInt("file");
                        if (iOptInt == 0) {
                            throw new Exception("invalid or missing file handle");
                        }
                        int iOptInt2 = jSONObject.optInt("size");
                        if (iOptInt2 == 0) {
                            throw new Exception("invalid or missing read size");
                        }
                        e eVar = (e) bVar.f35824s.get(Integer.valueOf(iOptInt));
                        if (eVar == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        jVar.a(eVar.d(iOptInt2));
                        D d10 = D.f10906a;
                    } catch (Exception e10) {
                        jVar.b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileInputStream f35829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35830b = System.currentTimeMillis() + 30000;

        public e(String str) {
            this.f35829a = new FileInputStream(str);
        }

        private final void c() {
            this.f35830b = System.currentTimeMillis() + 30000;
        }

        public final void a() throws IOException {
            this.f35829a.close();
        }

        public final boolean b() {
            return System.currentTimeMillis() >= this.f35830b;
        }

        public final String d(int i10) {
            c();
            byte[] bArr = new byte[i10];
            String strEncodeToString = Base64.encodeToString(bArr, 0, this.f35829a.read(bArr), 0);
            n.f(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }
    }

    static {
        String simpleName = p092g6.c.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        f35821v = simpleName;
    }

    public b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f35825t = linkedHashMap;
        linkedHashMap.put("fopen", new a());
        linkedHashMap.put("fclose", new C0472b());
        linkedHashMap.put("fread", new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int d(String str) {
        int i10 = this.f35822q;
        this.f35822q = i10 + 1;
        this.f35824s.put(Integer.valueOf(i10), new e(str));
        if (this.f35824s.size() == 1) {
            this.f35823r.postDelayed(this, 30000L);
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Map.Entry entry) {
        n.g(entry, "<destruct>");
        e eVar = (e) entry.getValue();
        if (!eVar.b()) {
            return false;
        }
        try {
            eVar.a();
            return true;
        } catch (IOException e10) {
            p146k4.a.n(f35821v, "Failed to close expired file", e10);
            return true;
        }
    }

    public final Map e() {
        return this.f35825t;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f35824s) {
            try {
                AbstractC1199u.H(this.f35824s.entrySet(), new Function1() { // from class: g6.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return Boolean.valueOf(b.f((Map.Entry) obj));
                    }
                });
                if (!this.f35824s.isEmpty()) {
                    this.f35823r.postDelayed(this, 30000L);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
