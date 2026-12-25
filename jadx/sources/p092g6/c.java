package p092g6;

import Wc.C1576k;
import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements g.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f35831c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f35832d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f35833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f35834b;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f35835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f35836b;

        public b(c cVar, Object obj) {
            n.g(obj, "id");
            this.f35836b = cVar;
            this.f35835a = obj;
        }

        @Override // p092g6.j
        public void a(Object obj) {
            n.g(obj, "result");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put("id", this.f35835a);
                jSONObject.put("result", obj);
                g gVar = this.f35836b.f35834b;
                String string = jSONObject.toString();
                n.f(string, "toString(...)");
                gVar.o(string);
            } catch (Exception e10) {
                p146k4.a.n(c.f35832d, "Responding failed", e10);
            }
        }

        @Override // p092g6.j
        public void b(Object obj) {
            n.g(obj, "error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put("id", this.f35835a);
                jSONObject.put("error", obj);
                g gVar = this.f35836b.f35834b;
                String string = jSONObject.toString();
                n.f(string, "toString(...)");
                gVar.o(string);
            } catch (Exception e10) {
                p146k4.a.n(c.f35832d, "Responding with error failed", e10);
            }
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        f35832d = simpleName;
    }

    public c(String str, e eVar, Map map, g.b bVar) {
        n.g(str, "clientId");
        n.g(eVar, "settings");
        n.g(map, "requestHandlers");
        this.f35833a = map;
        String string = new Uri.Builder().scheme("ws").encodedAuthority(eVar.b()).appendPath("message").appendQueryParameter("device", com.facebook.react.modules.systeminfo.a.e()).appendQueryParameter("app", eVar.c()).appendQueryParameter("clientid", str).build().toString();
        n.f(string, "toString(...)");
        this.f35834b = new g(string, this, bVar);
    }

    private final void b(Object obj, String str) {
        if (obj != null) {
            new b(this, obj).b(str);
        }
        p146k4.a.m(f35832d, "Handling the message failed with reason: " + str);
    }

    @Override // g6.g.c
    public void a(C1576k c1576k) {
        n.g(c1576k, "bytes");
        p146k4.a.I(f35832d, "Websocket received message with payload of unexpected type binary");
    }

    public final void e() {
        this.f35834b.i();
    }

    public final void f() {
        this.f35834b.k();
    }

    @Override // g6.g.c
    public void onMessage(String str) {
        n.g(str, "text");
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("version");
            String strOptString = jSONObject.optString("method");
            Object objOpt = jSONObject.opt("id");
            Object objOpt2 = jSONObject.opt("params");
            if (iOptInt != 2) {
                p146k4.a.m(f35832d, "Message with incompatible or missing version of protocol received: " + iOptInt);
                return;
            }
            if (strOptString == null) {
                b(objOpt, "No method provided");
                return;
            }
            h hVar = (h) this.f35833a.get(strOptString);
            if (hVar == null) {
                b(objOpt, "No request handler for method: " + strOptString);
                return;
            }
            if (objOpt == null) {
                hVar.b(objOpt2);
            } else {
                hVar.a(objOpt2, new b(this, objOpt));
            }
        } catch (Exception e10) {
            p146k4.a.n(f35832d, "Handling the message failed", e10);
        }
    }
}
