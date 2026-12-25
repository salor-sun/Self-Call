package p074f2;

import D1.C0729k;
import D1.C0739v;
import D1.InterfaceC0732n;
import D1.f0;
import D1.g0;
import D1.h0;
import G1.AbstractC0879a;
import G1.AbstractC0895q;
import G1.AbstractC0899v;
import G1.I;
import G1.InterfaceC0887i;
import G1.L;
import G1.Y;
import G1.r;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class q implements h0.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Executor f35306A = new Executor() { // from class: f2.o
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            q.a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0.a f35308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f35309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final J f35311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J.b f35312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC0887i f35313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CopyOnWriteArraySet f35314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private L f35315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0739v f35316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f0 f35317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AbstractC1937u f35318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private r f35319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private s f35320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f35322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f35323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f35324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Pair f35325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f35326t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35327u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35328v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f35329w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f35330x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f35331y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f35332z;

    class a implements J.b {
        a() {
        }

        @Override // f2.J.b
        public void a(long j10) {
            q.v(q.this);
            android.support.v4.media.session.b.a(AbstractC0879a.i(null));
            throw null;
        }

        @Override // f2.J.b
        public void b() {
            q.v(q.this);
            android.support.v4.media.session.b.a(AbstractC0879a.i(null));
            throw null;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f35334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f35335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h0.a f35336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f35337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC0887i f35338e = InterfaceC0887i.f6170a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f35339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f35340g;

        public b(Context context, t tVar) {
            this.f35334a = context.getApplicationContext();
            this.f35335b = tVar;
        }

        public q f() {
            AbstractC0879a.g(!this.f35339f);
            if (this.f35336c == null) {
                this.f35336c = new f(this.f35340g);
            }
            q qVar = new q(this, null);
            this.f35339f = true;
            return qVar;
        }

        public b g(InterfaceC0887i interfaceC0887i) {
            this.f35338e = interfaceC0887i;
            return this;
        }

        public b h(boolean z10) {
            this.f35337d = z10;
            return this;
        }
    }

    private final class c implements J, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f35341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f35342b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C0739v f35344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f35345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f35346f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f35350j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f35351k;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC1937u f35343c = AbstractC1937u.F();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f35347g = -9223372036854775807L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private J.a f35348h = J.a.f35187a;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Executor f35349i = q.f35306A;

        public c(Context context, int i10) {
            this.f35342b = i10;
            this.f35341a = Y.j0(context);
        }

        private void y(C0739v c0739v) {
            c0739v.b().V(q.this.C(c0739v.f3330E)).P();
            q.v(q.this);
            android.support.v4.media.session.b.a(AbstractC0879a.e(null));
            throw null;
        }

        @Override // p074f2.J
        public void a() {
            q.this.L();
        }

        @Override // p074f2.J
        public boolean b(long j10, J.b bVar) {
            AbstractC0879a.g(d());
            if (!q.this.S()) {
                return false;
            }
            q.v(q.this);
            android.support.v4.media.session.b.a(AbstractC0879a.e(null));
            throw null;
        }

        @Override // p074f2.J
        public boolean c() {
            return d() && q.this.E();
        }

        @Override // p074f2.J
        public boolean d() {
            return this.f35351k;
        }

        @Override // p074f2.J
        public void e(int i10, C0739v c0739v, long j10, int i11, List list) {
            AbstractC0879a.g(d());
            this.f35343c = AbstractC1937u.z(list);
            this.f35345e = i10;
            this.f35344d = c0739v;
            q.this.f35329w = -9223372036854775807L;
            q.this.f35330x = false;
            y(c0739v);
            boolean z10 = this.f35347g == -9223372036854775807L;
            if (q.this.f35310d || (this.f35342b == 0 && z10)) {
                long j11 = z10 ? -4611686018427387904L : this.f35347g + 1;
                q.this.f35315i.a(j11, new g(this.f35346f + j10, i11, j11));
            }
        }

        @Override // p074f2.J
        public void f(long j10) {
            this.f35346f = j10;
        }

        @Override // p074f2.J
        public void g() {
            q.this.f35329w = this.f35347g;
            if (q.this.f35328v >= q.this.f35329w) {
                q.this.T();
            }
        }

        @Override // p074f2.J
        public void h(float f10) {
            if (this.f35342b == 0) {
                q.this.P(f10);
            }
        }

        @Override // p074f2.J
        public void i(long j10, long j11) {
            q.this.M(j10 + this.f35346f, j11);
        }

        @Override // p074f2.J
        public void j(Surface surface, I i10) {
            q.this.O(surface, i10);
        }

        @Override // p074f2.J
        public void k(List list) {
            if (this.f35343c.equals(list)) {
                return;
            }
            this.f35343c = AbstractC1937u.z(list);
            C0739v c0739v = this.f35344d;
            if (c0739v != null) {
                y(c0739v);
            }
        }

        @Override // p074f2.J
        public boolean l(boolean z10) {
            return q.this.G(z10 && d());
        }

        @Override // p074f2.J
        public void m() {
            if (d()) {
                long unused = q.this.f35328v;
                q.this.B(false);
                q.v(q.this);
                android.support.v4.media.session.b.a(AbstractC0879a.e(null));
                throw null;
            }
        }

        @Override // p074f2.J
        public void n(s sVar) {
            if (this.f35342b == 0) {
                q.this.R(sVar);
            }
        }

        @Override // p074f2.J
        public void o() {
            if (q.this.f35315i.l() == 0) {
                q.this.z();
                return;
            }
            L l10 = new L();
            boolean z10 = true;
            while (q.this.f35315i.l() > 0) {
                g gVar = (g) AbstractC0879a.e((g) q.this.f35315i.i());
                if (z10) {
                    int i10 = gVar.f35357b;
                    if (i10 == 0 || i10 == 1) {
                        gVar = new g(gVar.f35356a, 0, gVar.f35358c);
                    } else {
                        q.this.z();
                    }
                    z10 = false;
                }
                l10.a(gVar.f35358c, gVar);
            }
            q.this.f35315i = l10;
        }

        @Override // p074f2.J
        public Surface p() {
            AbstractC0879a.g(d());
            q.v(q.this);
            android.support.v4.media.session.b.a(AbstractC0879a.e(null));
            throw null;
        }

        @Override // p074f2.J
        public void q() {
            if (q.this.f35310d) {
                q.this.V();
            }
        }

        @Override // p074f2.J
        public void r() {
            if (q.this.f35310d) {
                q.this.U();
            }
        }

        @Override // p074f2.J
        public void s(J.a aVar, Executor executor) {
            this.f35348h = aVar;
            this.f35349i = executor;
        }

        @Override // p074f2.J
        public void t(int i10) {
            if (this.f35342b == 0) {
                q.this.N(i10);
            }
        }

        @Override // p074f2.J
        public boolean u(C0739v c0739v) throws J.c {
            AbstractC0879a.g(!d());
            boolean zK = q.this.K(c0739v, this.f35342b);
            this.f35351k = zK;
            return zK;
        }

        @Override // p074f2.J
        public void v() {
            q.this.A();
        }

        @Override // p074f2.J
        public void w(boolean z10) {
            if (d()) {
                q.v(q.this);
                android.support.v4.media.session.b.a(AbstractC0879a.e(null));
                throw null;
            }
            this.f35347g = -9223372036854775807L;
            q.this.B(z10);
            this.f35350j = false;
        }

        @Override // p074f2.J
        public void x(boolean z10) {
            if (q.this.f35310d) {
                q.this.H(z10);
            }
        }
    }

    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e implements g0.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final p009a8.q f35353b = p009a8.r.a(new p009a8.q() { // from class: f2.r
            @Override // p009a8.q
            public final Object get() {
                return q.e.a();
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f35354a;

        public e(boolean z10) {
            this.f35354a = z10;
        }

        public static /* synthetic */ Class a() {
            try {
                return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private static final class f implements h0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g0.b f35355a;

        public f(boolean z10) {
            this.f35355a = new e(z10);
        }

        @Override // D1.h0.a
        public h0 a(Context context, C0729k c0729k, InterfaceC0732n interfaceC0732n, h0.b bVar, Executor executor, long j10, boolean z10) {
            try {
                ((h0.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(g0.b.class).newInstance(this.f35355a)).a(context, c0729k, interfaceC0732n, bVar, executor, j10, z10);
                return null;
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f35356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f35358c;

        public g(long j10, int i10, long j11) {
            this.f35356a = j10;
            this.f35357b = i10;
            this.f35358c = j11;
        }
    }

    /* synthetic */ q(b bVar, a aVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(boolean z10) {
        if (F()) {
            this.f35326t++;
            this.f35311e.w(z10);
            while (this.f35315i.l() > 1) {
                this.f35315i.i();
            }
            if (this.f35315i.l() == 1) {
                g gVar = (g) AbstractC0879a.e((g) this.f35315i.i());
                this.f35323q = gVar.f35356a;
                this.f35324r = gVar.f35357b;
                J();
            }
            this.f35328v = -9223372036854775807L;
            this.f35329w = -9223372036854775807L;
            this.f35330x = false;
            ((r) AbstractC0879a.i(this.f35319m)).i(new Runnable() { // from class: f2.n
                @Override // java.lang.Runnable
                public final void run() {
                    q.b(this.f35304q);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0729k C(C0729k c0729k) {
        return (c0729k == null || !c0729k.h() || this.f35322p) ? C0729k.f3241h : c0729k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E() {
        return this.f35326t == 0 && this.f35330x && this.f35311e.c();
    }

    private boolean F() {
        return this.f35327u == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G(boolean z10) {
        return this.f35311e.l(z10 && this.f35326t == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(boolean z10) {
        this.f35311e.x(z10);
    }

    private void J() {
        this.f35311e.e(1, this.f35316j, this.f35323q, this.f35324r, AbstractC1937u.F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K(C0739v c0739v, int i10) throws J.c {
        if (i10 != 0) {
            if (!F()) {
                return false;
            }
            android.support.v4.media.session.b.a(AbstractC0879a.e(null));
            throw null;
        }
        AbstractC0879a.g(this.f35327u == 0);
        C0729k c0729kC = C(c0739v.f3330E);
        try {
            if (this.f35321o) {
                c0729kC = C0729k.f3241h;
            } else if (c0729kC.f3251c == 7 && Build.VERSION.SDK_INT < 34 && AbstractC0895q.j()) {
                c0729kC = c0729kC.a().e(6).a();
            } else if (!AbstractC0895q.k(c0729kC.f3251c) && Build.VERSION.SDK_INT >= 29) {
                AbstractC0899v.i("PlaybackVidGraphWrapper", Y.J("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(c0729kC.f3251c)));
                c0729kC = C0729k.f3241h;
            }
            C0729k c0729k = c0729kC;
            final r rVarD = this.f35313g.d((Looper) AbstractC0879a.i(Looper.myLooper()), null);
            this.f35319m = rVarD;
            h0.a aVar = this.f35308b;
            Context context = this.f35307a;
            InterfaceC0732n interfaceC0732n = InterfaceC0732n.f3262a;
            Objects.requireNonNull(rVarD);
            aVar.a(context, c0729k, interfaceC0732n, this, new Executor() { // from class: f2.p
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    rVarD.i(runnable);
                }
            }, 0L, false);
            throw null;
        } catch (AbstractC0895q.a e10) {
            throw new J.c(e10, c0739v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(long j10, long j11) {
        this.f35311e.i(j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(int i10) {
        this.f35311e.t(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(float f10) {
        this.f35311e.h(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(s sVar) {
        this.f35320n = sVar;
        this.f35311e.n(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S() {
        int i10 = this.f35331y;
        return i10 != -1 && i10 == this.f35332z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        this.f35311e.g();
        this.f35330x = true;
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public static /* synthetic */ void b(q qVar) {
        qVar.f35326t--;
    }

    static /* synthetic */ h0 v(q qVar) {
        qVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        this.f35311e.o();
    }

    public void A() {
        I i10 = I.f6114c;
        I(null, i10.b(), i10.a());
        this.f35325s = null;
    }

    public J D(int i10) {
        if (Y.t(this.f35309c, i10)) {
            return (J) this.f35309c.get(i10);
        }
        c cVar = new c(this.f35307a, i10);
        if (i10 == 0) {
            y(cVar);
        }
        this.f35309c.put(i10, cVar);
        return cVar;
    }

    public void L() {
        if (this.f35327u == 2) {
            return;
        }
        r rVar = this.f35319m;
        if (rVar != null) {
            rVar.f(null);
        }
        this.f35325s = null;
        this.f35327u = 2;
    }

    public void O(Surface surface, I i10) {
        Pair pair = this.f35325s;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((I) this.f35325s.second).equals(i10)) {
            return;
        }
        this.f35325s = Pair.create(surface, i10);
        I(surface, i10.b(), i10.a());
    }

    public void Q(int i10) {
        this.f35331y = i10;
    }

    public void U() {
        this.f35311e.r();
    }

    public void V() {
        this.f35311e.q();
    }

    public void y(d dVar) {
        this.f35314h.add(dVar);
    }

    private q(b bVar) {
        this.f35307a = bVar.f35334a;
        this.f35315i = new L();
        this.f35308b = (h0.a) AbstractC0879a.i(bVar.f35336c);
        this.f35309c = new SparseArray();
        this.f35318l = AbstractC1937u.F();
        this.f35317k = f0.f3223a;
        this.f35310d = bVar.f35337d;
        InterfaceC0887i interfaceC0887i = bVar.f35338e;
        this.f35313g = interfaceC0887i;
        this.f35311e = new C2388e(bVar.f35335b, interfaceC0887i);
        this.f35312f = new a();
        this.f35314h = new CopyOnWriteArraySet();
        this.f35316j = new C0739v.b().P();
        this.f35323q = -9223372036854775807L;
        this.f35328v = -9223372036854775807L;
        this.f35329w = -9223372036854775807L;
        this.f35331y = -1;
        this.f35327u = 0;
    }

    private void I(Surface surface, int i10, int i11) {
    }
}
