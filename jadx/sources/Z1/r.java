package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.content.Context;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p102h2.C2469m;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
public final class r implements M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f19447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private I1.f.a f19448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private E2.r.a f19449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private D.a f19450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p046d2.k f19451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f19452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f19453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f19454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f19455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f19456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f19457m;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p102h2.u f19458a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private I1.f.a f19461d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private E2.r.a f19463f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f19464g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Q1.w f19465h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private p046d2.k f19466i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f19459b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f19460c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f19462e = true;

        public a(p102h2.u uVar, E2.r.a aVar) {
            this.f19458a = uVar;
            this.f19463f = aVar;
        }

        public static /* synthetic */ D.a c(a aVar, I1.f.a aVar2) {
            aVar.getClass();
            return new X.b(aVar2, aVar.f19458a);
        }

        private p009a8.q g(int i10) {
            p009a8.q qVar;
            p009a8.q qVar2;
            p009a8.q qVar3 = (p009a8.q) this.f19459b.get(Integer.valueOf(i10));
            if (qVar3 != null) {
                return qVar3;
            }
            final I1.f.a aVar = (I1.f.a) AbstractC0879a.e(this.f19461d);
            if (i10 == 0) {
                int i11 = DashMediaSource.Factory.f24634k;
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(D.a.class);
                qVar = new p009a8.q() { // from class: Z1.m
                    @Override // p009a8.q
                    public final Object get() {
                        return r.o(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int i12 = HlsMediaSource.Factory.f24809r;
                        final Class clsAsSubclass2 = HlsMediaSource.Factory.class.asSubclass(D.a.class);
                        qVar = new p009a8.q() { // from class: Z1.o
                            @Override // p009a8.q
                            public final Object get() {
                                return r.o(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i10 == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(D.a.class);
                        qVar2 = new p009a8.q() { // from class: Z1.p
                            @Override // p009a8.q
                            public final Object get() {
                                return r.n(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i10 != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i10);
                        }
                        qVar2 = new p009a8.q() { // from class: Z1.q
                            @Override // p009a8.q
                            public final Object get() {
                                return r.a.c(this.f19445q, aVar);
                            }
                        };
                    }
                    this.f19459b.put(Integer.valueOf(i10), qVar2);
                    return qVar2;
                }
                int i13 = SsMediaSource.Factory.f25247j;
                final Class clsAsSubclass4 = SsMediaSource.Factory.class.asSubclass(D.a.class);
                qVar = new p009a8.q() { // from class: Z1.n
                    @Override // p009a8.q
                    public final Object get() {
                        return r.o(clsAsSubclass4, aVar);
                    }
                };
            }
            qVar2 = qVar;
            this.f19459b.put(Integer.valueOf(i10), qVar2);
            return qVar2;
        }

        public D.a f(int i10) {
            D.a aVar = (D.a) this.f19460c.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            D.a aVar2 = (D.a) g(i10).get();
            Q1.w wVar = this.f19465h;
            if (wVar != null) {
                aVar2.d(wVar);
            }
            p046d2.k kVar = this.f19466i;
            if (kVar != null) {
                aVar2.e(kVar);
            }
            aVar2.a(this.f19463f);
            aVar2.b(this.f19462e);
            aVar2.c(this.f19464g);
            this.f19460c.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        public void h(int i10) {
            this.f19464g = i10;
            this.f19458a.c(i10);
        }

        public void i(I1.f.a aVar) {
            if (aVar != this.f19461d) {
                this.f19461d = aVar;
                this.f19459b.clear();
                this.f19460c.clear();
            }
        }

        public void j(Q1.w wVar) {
            this.f19465h = wVar;
            Iterator it = this.f19460c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).d(wVar);
            }
        }

        public void k(int i10) {
            p102h2.u uVar = this.f19458a;
            if (uVar instanceof C2469m) {
                ((C2469m) uVar).n(i10);
            }
        }

        public void l(p046d2.k kVar) {
            this.f19466i = kVar;
            Iterator it = this.f19460c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).e(kVar);
            }
        }

        public void m(boolean z10) {
            this.f19462e = z10;
            this.f19458a.b(z10);
            Iterator it = this.f19460c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).b(z10);
            }
        }

        public void n(E2.r.a aVar) {
            this.f19463f = aVar;
            this.f19458a.a(aVar);
            Iterator it = this.f19460c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).a(aVar);
            }
        }
    }

    public r(Context context, p102h2.u uVar) {
        this(new I1.o.a(context), uVar);
    }

    public static /* synthetic */ InterfaceC2472p[] g(r rVar, C0739v c0739v) {
        return new InterfaceC2472p[]{rVar.f19449e.b(c0739v) ? new E2.n(rVar.f19449e.c(c0739v), null) : new b(c0739v)};
    }

    private static D l(D1.A a10, D d10) {
        D1.A.d dVar = a10.f2673f;
        return (dVar.f2705b == 0 && dVar.f2707d == Long.MIN_VALUE && !dVar.f2709f) ? d10 : new C1596f.b(d10).n(a10.f2673f.f2705b).l(a10.f2673f.f2707d).k(!a10.f2673f.f2710g).i(a10.f2673f.f2708e).m(a10.f2673f.f2709f).j(a10.f2673f.f2711h).h();
    }

    private D m(D1.A a10, D d10) {
        AbstractC0879a.e(a10.f2669b);
        if (a10.f2669b.f2773d == null) {
            return d10;
        }
        AbstractC0899v.i("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D.a n(Class cls) {
        try {
            return (D.a) cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D.a o(Class cls, I1.f.a aVar) {
        try {
            return (D.a) cls.getConstructor(I1.f.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // Z1.D.a
    public D f(D1.A a10) {
        AbstractC0879a.e(a10.f2669b);
        String scheme = a10.f2669b.f2770a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((D.a) AbstractC0879a.e(this.f19450f)).f(a10);
        }
        if (Objects.equals(a10.f2669b.f2771b, "application/x-image-uri")) {
            long jU0 = G1.Y.U0(a10.f2669b.f2779j);
            android.support.v4.media.session.b.a(AbstractC0879a.e(null));
            return new C1611v.b(jU0, null).f(a10);
        }
        D1.A.h hVar = a10.f2669b;
        int iE0 = G1.Y.E0(hVar.f2770a, hVar.f2771b);
        if (a10.f2669b.f2779j != -9223372036854775807L) {
            this.f19447c.k(1);
        }
        try {
            D.a aVarF = this.f19447c.f(iE0);
            D1.A.g.a aVarA = a10.f2671d.a();
            if (a10.f2671d.f2752a == -9223372036854775807L) {
                aVarA.k(this.f19452h);
            }
            if (a10.f2671d.f2755d == -3.4028235E38f) {
                aVarA.j(this.f19455k);
            }
            if (a10.f2671d.f2756e == -3.4028235E38f) {
                aVarA.h(this.f19456l);
            }
            if (a10.f2671d.f2753b == -9223372036854775807L) {
                aVarA.i(this.f19453i);
            }
            if (a10.f2671d.f2754c == -9223372036854775807L) {
                aVarA.g(this.f19454j);
            }
            D1.A.g gVarF = aVarA.f();
            if (!gVarF.equals(a10.f2671d)) {
                a10 = a10.a().b(gVarF).a();
            }
            D dF = aVarF.f(a10);
            AbstractC1937u abstractC1937u = ((D1.A.h) G1.Y.l(a10.f2669b)).f2776g;
            if (!abstractC1937u.isEmpty()) {
                D[] dArr = new D[abstractC1937u.size() + 1];
                dArr[0] = dF;
                for (int i10 = 0; i10 < abstractC1937u.size(); i10++) {
                    if (this.f19457m) {
                        final C0739v c0739vP = new C0739v.b().y0(((D1.A.k) abstractC1937u.get(i10)).f2798b).n0(((D1.A.k) abstractC1937u.get(i10)).f2799c).A0(((D1.A.k) abstractC1937u.get(i10)).f2800d).w0(((D1.A.k) abstractC1937u.get(i10)).f2801e).l0(((D1.A.k) abstractC1937u.get(i10)).f2802f).j0(((D1.A.k) abstractC1937u.get(i10)).f2803g).P();
                        X.b bVar = new X.b(this.f19448d, new p102h2.u() { // from class: Z1.l
                            @Override // p102h2.u
                            public final InterfaceC2472p[] f() {
                                return r.g(this.f19427b, c0739vP);
                            }
                        });
                        if (this.f19449e.b(c0739vP)) {
                            c0739vP = c0739vP.b().y0("application/x-media3-cues").U(c0739vP.f3357o).Y(this.f19449e.d(c0739vP)).P();
                        }
                        X.b bVarI = bVar.i(0, c0739vP);
                        p046d2.k kVar = this.f19451g;
                        if (kVar != null) {
                            bVarI.e(kVar);
                        }
                        dArr[i10 + 1] = bVarI.f(D1.A.d(((D1.A.k) abstractC1937u.get(i10)).f2797a.toString()));
                    } else {
                        h0.b bVar2 = new h0.b(this.f19448d);
                        p046d2.k kVar2 = this.f19451g;
                        if (kVar2 != null) {
                            bVar2.b(kVar2);
                        }
                        dArr[i10 + 1] = bVar2.a((D1.A.k) abstractC1937u.get(i10), -9223372036854775807L);
                    }
                }
                dF = new P(dArr);
            }
            return m(a10, l(a10, dF));
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // Z1.D.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public r b(boolean z10) {
        this.f19457m = z10;
        this.f19447c.m(z10);
        return this;
    }

    @Override // Z1.D.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public r c(int i10) {
        this.f19447c.h(i10);
        return this;
    }

    @Override // Z1.D.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public r d(Q1.w wVar) {
        this.f19447c.j((Q1.w) AbstractC0879a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // Z1.D.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public r e(p046d2.k kVar) {
        this.f19451g = (p046d2.k) AbstractC0879a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f19447c.l(kVar);
        return this;
    }

    @Override // Z1.D.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public r a(E2.r.a aVar) {
        this.f19449e = (E2.r.a) AbstractC0879a.e(aVar);
        this.f19447c.n(aVar);
        return this;
    }

    public r(I1.f.a aVar, p102h2.u uVar) {
        this.f19448d = aVar;
        E2.g gVar = new E2.g();
        this.f19449e = gVar;
        a aVar2 = new a(uVar, gVar);
        this.f19447c = aVar2;
        aVar2.i(aVar);
        this.f19452h = -9223372036854775807L;
        this.f19453i = -9223372036854775807L;
        this.f19454j = -9223372036854775807L;
        this.f19455k = -3.4028235E38f;
        this.f19456l = -3.4028235E38f;
        this.f19457m = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements InterfaceC2472p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0739v f19467a;

        public b(C0739v c0739v) {
            this.f19467a = c0739v;
        }

        @Override // p102h2.InterfaceC2472p
        public void d(p102h2.r rVar) {
            p102h2.O oF = rVar.f(0, 3);
            rVar.g(new h2.J.b(-9223372036854775807L));
            rVar.r();
            oF.e(this.f19467a.b().y0("text/x-unknown").U(this.f19467a.f3357o).P());
        }

        @Override // p102h2.InterfaceC2472p
        public boolean g(InterfaceC2473q interfaceC2473q) {
            return true;
        }

        @Override // p102h2.InterfaceC2472p
        public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
            return interfaceC2473q.a(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // p102h2.InterfaceC2472p
        public void a() {
        }

        @Override // p102h2.InterfaceC2472p
        public void b(long j10, long j11) {
        }
    }
}
