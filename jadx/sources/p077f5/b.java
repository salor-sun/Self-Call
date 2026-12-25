package p077f5;

import Hc.B;
import Hc.C0920d;
import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.z;
import Ma.v;
import Na.O;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.AbstractC2019d;
import com.facebook.imagepipeline.producers.AbstractC2021f;
import com.facebook.imagepipeline.producers.C;
import com.facebook.imagepipeline.producers.InterfaceC2029n;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.e0;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public class b extends AbstractC2019d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f35494d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0921e.a f35495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f35496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0920d f35497c;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f5.b$b, reason: collision with other inner class name */
    public static final class C0467b extends C {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f35498f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f35499g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f35500h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0467b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
            super(interfaceC2029n, e0Var);
            n.g(interfaceC2029n, "consumer");
            n.g(e0Var, "producerContext");
        }
    }

    public static final class c extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0921e f35501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f35502b;

        c(InterfaceC0921e interfaceC0921e, b bVar) {
            this.f35501a = interfaceC0921e;
            this.f35502b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(InterfaceC0921e interfaceC0921e) {
            interfaceC0921e.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            if (!n.c(Looper.myLooper(), Looper.getMainLooper())) {
                this.f35501a.cancel();
                return;
            }
            Executor executor = this.f35502b.f35496b;
            final InterfaceC0921e interfaceC0921e = this.f35501a;
            executor.execute(new Runnable() { // from class: f5.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.c.f(interfaceC0921e);
                }
            });
        }
    }

    public static final class d implements InterfaceC0922f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C0467b f35503q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f35504r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ X.a f35505s;

        d(C0467b c0467b, b bVar, X.a aVar) {
            this.f35503q = c0467b;
            this.f35504r = bVar;
            this.f35505s = aVar;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            n.g(interfaceC0921e, "call");
            n.g(iOException, "e");
            this.f35504r.m(interfaceC0921e, iOException, this.f35505s);
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, D d10) throws IOException {
            n.g(interfaceC0921e, "call");
            n.g(d10, "response");
            this.f35503q.f35499g = SystemClock.elapsedRealtime();
            E eM = d10.m();
            if (eM == null) {
                b bVar = this.f35504r;
                bVar.m(interfaceC0921e, bVar.n("Response body null: " + d10, d10), this.f35505s);
                return;
            }
            b bVar2 = this.f35504r;
            X.a aVar = this.f35505s;
            C0467b c0467b = this.f35503q;
            try {
                try {
                    if (d10.U()) {
                        p119i5.b bVarC = p119i5.b.f37631c.c(d10.J("Content-Range"));
                        if (bVarC != null && (bVarC.f37633a != 0 || bVarC.f37634b != Integer.MAX_VALUE)) {
                            c0467b.j(bVarC);
                            c0467b.i(8);
                        }
                        aVar.c(eM.a(), eM.j() < 0 ? 0 : (int) eM.j());
                    } else {
                        bVar2.m(interfaceC0921e, bVar2.n("Unexpected HTTP code " + d10, d10), aVar);
                    }
                } catch (Exception e10) {
                    bVar2.m(interfaceC0921e, e10, aVar);
                }
                Ma.D d11 = Ma.D.f10906a;
                Xa.c.a(eM, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(eM, th);
                    throw th2;
                }
            }
        }
    }

    public /* synthetic */ b(InterfaceC0921e.a aVar, Executor executor, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, executor, (i10 & 4) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(InterfaceC0921e interfaceC0921e, Exception exc, X.a aVar) {
        if (interfaceC0921e.J()) {
            aVar.b();
        } else {
            aVar.a(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOException n(String str, D d10) {
        return new IOException(str, p077f5.d.f35507s.a(d10));
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C0467b e(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        n.g(interfaceC2029n, "consumer");
        n.g(e0Var, "context");
        return new C0467b(interfaceC2029n, e0Var);
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void a(C0467b c0467b, X.a aVar) {
        n.g(c0467b, "fetchState");
        n.g(aVar, "callback");
        c0467b.f35498f = SystemClock.elapsedRealtime();
        Uri uriG = c0467b.g();
        n.f(uriG, "getUri(...)");
        try {
            B.a aVarD = new B.a().m(uriG.toString()).d();
            C0920d c0920d = this.f35497c;
            if (c0920d != null) {
                aVarD.c(c0920d);
            }
            p119i5.b bVarB = c0467b.b().E().b();
            if (bVarB != null) {
                aVarD.a("Range", bVarB.f());
            }
            B b10 = aVarD.b();
            n.f(b10, "build(...)");
            k(c0467b, aVar, b10);
        } catch (Exception e10) {
            aVar.a(e10);
        }
    }

    protected void k(C0467b c0467b, X.a aVar, B b10) {
        n.g(c0467b, "fetchState");
        n.g(aVar, "callback");
        n.g(b10, "request");
        InterfaceC0921e interfaceC0921eC = this.f35495a.c(b10);
        c0467b.b().b(new c(interfaceC0921eC, this));
        interfaceC0921eC.P(new d(c0467b, this, aVar));
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Map d(C0467b c0467b, int i10) {
        n.g(c0467b, "fetchState");
        return O.l(v.a("queue_time", String.valueOf(c0467b.f35499g - c0467b.f35498f)), v.a("fetch_time", String.valueOf(c0467b.f35500h - c0467b.f35499g)), v.a("total_time", String.valueOf(c0467b.f35500h - c0467b.f35498f)), v.a("image_size", String.valueOf(i10)));
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void b(C0467b c0467b, int i10) {
        n.g(c0467b, "fetchState");
        c0467b.f35500h = SystemClock.elapsedRealtime();
    }

    public b(InterfaceC0921e.a aVar, Executor executor, boolean z10) {
        n.g(aVar, "callFactory");
        n.g(executor, "cancellationExecutor");
        this.f35495a = aVar;
        this.f35496b = executor;
        this.f35497c = z10 ? new C0920d.a().e().a() : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(z zVar) {
        n.g(zVar, "okHttpClient");
        ExecutorService executorServiceD = zVar.t().d();
        n.f(executorServiceD, "executorService(...)");
        this(zVar, executorServiceD, false, 4, null);
    }
}
