package expo.modules.fetch;

import Hc.A;
import Hc.B;
import Hc.D;
import Hc.E;
import Hc.u;
import Hc.v;
import Hc.x;
import Wc.InterfaceC1575j;
import Wc.K;
import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p193n9.f;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f34951b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f34952a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final URL a(URL url) {
            n.g(url, "url");
            if (!n.c(url.getProtocol(), "file")) {
                return url;
            }
            return new URL("http://filesystem.local" + url.getPath());
        }

        private a() {
        }
    }

    public b(Context context) {
        n.g(context, "context");
        this.f34952a = new WeakReference(context);
    }

    private final D c(B b10) {
        return new D.a().r(b10).p(A.HTTP_1_1).g(404).m("File not found").b(E.f6831q.c("File not found", x.f7138e.b("text/plain"))).c();
    }

    private final x d(String str) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (strGuessContentTypeFromName == null) {
            strGuessContentTypeFromName = "application/octet-stream";
        }
        x.a aVar = x.f7138e;
        x xVarC = aVar.c(strGuessContentTypeFromName);
        return xVarC == null ? aVar.b("application/octet-stream") : xVarC;
    }

    private final String e(u uVar) {
        return q.J(uVar.toString(), "http://filesystem.local", "file://", false, 4, null);
    }

    @Override // Hc.v
    public D a(v.a aVar) throws f {
        n.g(aVar, "chain");
        B b10 = aVar.b();
        String strE = e(b10.n());
        if (!q.N(strE, "file://", false, 2, null)) {
            return aVar.a(b10);
        }
        if (q.N(strE, "file:///android_asset/", false, 2, null)) {
            String strZ0 = q.z0(strE, "file:///android_asset/");
            Context context = (Context) this.f34952a.get();
            if (context == null) {
                throw new f();
            }
            try {
                return new D.a().r(b10).p(A.HTTP_1_1).g(200).m("OK").b(b(context, strZ0)).c();
            } catch (IOException unused) {
                return c(b10);
            }
        }
        String strSubstring = strE.substring(7);
        n.f(strSubstring, "substring(...)");
        File file = new File(strSubstring);
        if (!file.exists()) {
            return c(b10);
        }
        E.a aVar2 = E.f6831q;
        InterfaceC1575j interfaceC1575jD = K.d(K.k(file));
        String name = file.getName();
        n.f(name, "getName(...)");
        return new D.a().r(b10).p(A.HTTP_1_1).g(200).m("OK").b(aVar2.b(interfaceC1575jD, d(name), file.length())).c();
    }

    public final E b(Context context, String str) throws IOException {
        n.g(context, "context");
        n.g(str, "fileName");
        InputStream inputStreamOpen = context.getAssets().open(str);
        n.f(inputStreamOpen, "open(...)");
        return E.a.e(E.f6831q, K.d(K.l(inputStreamOpen)), d(str), 0L, 2, null);
    }
}
