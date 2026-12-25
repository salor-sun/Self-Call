package p092g6;

import Hc.B;
import Hc.D;
import Hc.H;
import Hc.I;
import Hc.z;
import Wc.C1576k;
import android.os.Handler;
import android.os.Looper;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends I {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f35844i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f35845j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f35847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f35848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f35849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f35850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private H f35853h;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        void a();

        void b();
    }

    public interface c {
        void a(C1576k c1576k);

        void onMessage(String str);
    }

    static {
        String simpleName = g.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        f35845j = simpleName;
    }

    public g(String str, c cVar, b bVar) {
        n.g(str, "url");
        this.f35846a = str;
        this.f35847b = cVar;
        this.f35848c = bVar;
        this.f35849d = new Handler(Looper.getMainLooper());
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f35850e = aVar.f(10L, timeUnit).Q(10L, timeUnit).P(0L, TimeUnit.MINUTES).c();
    }

    private final void h(String str, Throwable th) {
        p146k4.a.n(f35845j, "Error occurred, shutting down websocket connection: " + str, th);
        j();
    }

    private final void j() {
        try {
            H h10 = this.f35853h;
            if (h10 != null) {
                h10.f(1000, "End of session");
            }
        } catch (Exception unused) {
        }
        this.f35853h = null;
    }

    private final synchronized void l() {
        if (!this.f35851f) {
            k();
        }
    }

    private final void m() {
        if (this.f35851f) {
            throw new IllegalStateException("Can't reconnect closed client");
        }
        if (!this.f35852g) {
            p146k4.a.I(f35845j, "Couldn't connect to \"" + this.f35846a + "\", will silently retry");
            this.f35852g = true;
        }
        this.f35849d.postDelayed(new Runnable() { // from class: g6.f
            @Override // java.lang.Runnable
            public final void run() {
                g.n(this.f35843q);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(g gVar) {
        gVar.l();
    }

    @Override // Hc.I
    public synchronized void a(H h10, int i10, String str) {
        try {
            n.g(h10, "webSocket");
            n.g(str, "reason");
            this.f35853h = null;
            if (!this.f35851f) {
                b bVar = this.f35848c;
                if (bVar != null) {
                    bVar.b();
                }
                m();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Hc.I
    public synchronized void c(H h10, Throwable th, D d10) {
        try {
            n.g(h10, "webSocket");
            n.g(th, "t");
            if (this.f35853h != null) {
                h("Websocket exception", th);
            }
            if (!this.f35851f) {
                b bVar = this.f35848c;
                if (bVar != null) {
                    bVar.b();
                }
                m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Hc.I
    public synchronized void d(H h10, C1576k c1576k) {
        n.g(h10, "webSocket");
        n.g(c1576k, "bytes");
        c cVar = this.f35847b;
        if (cVar != null) {
            cVar.a(c1576k);
        }
    }

    @Override // Hc.I
    public synchronized void e(H h10, String str) {
        n.g(h10, "webSocket");
        n.g(str, "text");
        c cVar = this.f35847b;
        if (cVar != null) {
            cVar.onMessage(str);
        }
    }

    @Override // Hc.I
    public synchronized void f(H h10, D d10) {
        n.g(h10, "webSocket");
        n.g(d10, "response");
        this.f35853h = h10;
        this.f35852g = false;
        b bVar = this.f35848c;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void i() {
        this.f35851f = true;
        j();
        this.f35847b = null;
        b bVar = this.f35848c;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final void k() {
        if (this.f35851f) {
            throw new IllegalStateException("Can't connect closed client");
        }
        this.f35850e.F(new B.a().m(this.f35846a).b(), this);
    }

    public final synchronized void o(String str) {
        n.g(str, "message");
        H h10 = this.f35853h;
        if (h10 == null) {
            throw new ClosedChannelException();
        }
        h10.send(str);
    }
}
