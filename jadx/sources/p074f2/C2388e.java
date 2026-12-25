package p074f2;

import D1.C0739v;
import D1.i0;
import G1.AbstractC0879a;
import G1.I;
import G1.InterfaceC0887i;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.exoplayer.C1851s;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: f2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2388e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f35191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f35192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f35193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Surface f35194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C0739v f35195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J.a f35197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f35198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s f35199i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f2.e$b */
    final class b implements x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C0739v f35200a;

        private b() {
        }

        @Override // f2.x.a
        public void a() {
            C2388e.this.f35198h.execute(new Runnable() { // from class: f2.g
                @Override // java.lang.Runnable
                public final void run() {
                    C2388e.this.f35197g.c();
                }
            });
            ((J.b) C2388e.this.f35193c.remove()).b();
        }

        @Override // f2.x.a
        public void b(final i0 i0Var) {
            this.f35200a = new C0739v.b().F0(i0Var.f3232a).h0(i0Var.f3233b).y0("video/raw").P();
            C2388e.this.f35198h.execute(new Runnable() { // from class: f2.h
                @Override // java.lang.Runnable
                public final void run() {
                    C2388e.this.f35197g.b(i0Var);
                }
            });
        }

        @Override // f2.x.a
        public void c(long j10, long j11, boolean z10) {
            if (z10 && C2388e.this.f35194d != null) {
                C2388e.this.f35198h.execute(new Runnable() { // from class: f2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2388e.this.f35197g.a();
                    }
                });
            }
            C0739v c0739vP = this.f35200a;
            if (c0739vP == null) {
                c0739vP = new C0739v.b().P();
            }
            C2388e.this.f35199i.e(j11, j10, c0739vP, null);
            ((J.b) C2388e.this.f35193c.remove()).a(j10);
        }
    }

    public C2388e(t tVar, InterfaceC0887i interfaceC0887i) {
        this.f35191a = tVar;
        tVar.m(interfaceC0887i);
        this.f35192b = new x(new b(), tVar);
        this.f35193c = new ArrayDeque();
        this.f35195e = new C0739v.b().P();
        this.f35196f = -9223372036854775807L;
        this.f35197g = J.a.f35187a;
        this.f35198h = new Executor() { // from class: f2.b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C2388e.y(runnable);
            }
        };
        this.f35199i = new s() { // from class: f2.c
            @Override // p074f2.s
            public final void e(long j10, long j11, C0739v c0739v, MediaFormat mediaFormat) {
                C2388e.A(j10, j11, c0739v, mediaFormat);
            }
        };
    }

    public static /* synthetic */ void A(long j10, long j11, C0739v c0739v, MediaFormat mediaFormat) {
    }

    public static /* synthetic */ void y(Runnable runnable) {
    }

    @Override // p074f2.J
    public boolean b(long j10, J.b bVar) {
        this.f35193c.add(bVar);
        this.f35192b.g(j10);
        this.f35198h.execute(new Runnable() { // from class: f2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f35190q.f35197g.d();
            }
        });
        return true;
    }

    @Override // p074f2.J
    public boolean c() {
        return this.f35192b.d();
    }

    @Override // p074f2.J
    public boolean d() {
        return true;
    }

    @Override // p074f2.J
    public void e(int i10, C0739v c0739v, long j10, int i11, List list) {
        AbstractC0879a.g(list.isEmpty());
        int i12 = c0739v.f3364v;
        C0739v c0739v2 = this.f35195e;
        if (i12 != c0739v2.f3364v || c0739v.f3365w != c0739v2.f3365w) {
            this.f35192b.i(i12, c0739v.f3365w);
        }
        float f10 = c0739v.f3368z;
        if (f10 != this.f35195e.f3368z) {
            this.f35191a.n(f10);
        }
        this.f35195e = c0739v;
        if (j10 != this.f35196f) {
            this.f35192b.h(i11, j10);
            this.f35196f = j10;
        }
    }

    @Override // p074f2.J
    public void f(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // p074f2.J
    public void g() {
        this.f35192b.l();
    }

    @Override // p074f2.J
    public void h(float f10) {
        this.f35191a.p(f10);
    }

    @Override // p074f2.J
    public void i(long j10, long j11) throws J.c {
        try {
            this.f35192b.j(j10, j11);
        } catch (C1851s e10) {
            throw new J.c(e10, this.f35195e);
        }
    }

    @Override // p074f2.J
    public void j(Surface surface, I i10) {
        this.f35194d = surface;
        this.f35191a.o(surface);
    }

    @Override // p074f2.J
    public void k(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // p074f2.J
    public boolean l(boolean z10) {
        return this.f35191a.d(z10);
    }

    @Override // p074f2.J
    public void m() {
        throw new UnsupportedOperationException();
    }

    @Override // p074f2.J
    public void n(s sVar) {
        this.f35199i = sVar;
    }

    @Override // p074f2.J
    public void o() {
        this.f35191a.a();
    }

    @Override // p074f2.J
    public Surface p() {
        return (Surface) AbstractC0879a.i(this.f35194d);
    }

    @Override // p074f2.J
    public void q() {
        this.f35191a.i();
    }

    @Override // p074f2.J
    public void r() {
        this.f35191a.h();
    }

    @Override // p074f2.J
    public void s(J.a aVar, Executor executor) {
        this.f35197g = aVar;
        this.f35198h = executor;
    }

    @Override // p074f2.J
    public void t(int i10) {
        this.f35191a.l(i10);
    }

    @Override // p074f2.J
    public boolean u(C0739v c0739v) {
        return true;
    }

    @Override // p074f2.J
    public void v() {
        this.f35194d = null;
        this.f35191a.o(null);
    }

    @Override // p074f2.J
    public void w(boolean z10) {
        if (z10) {
            this.f35191a.k();
        }
        this.f35192b.b();
        this.f35193c.clear();
    }

    @Override // p074f2.J
    public void x(boolean z10) {
        this.f35191a.e(z10);
    }

    @Override // p074f2.J
    public void a() {
    }
}
