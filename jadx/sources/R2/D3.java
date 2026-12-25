package R2;

import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.InterfaceC0885g;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
class D3 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final S6 f14146G = new S6(1);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f14147A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14148B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private AbstractC1937u f14149C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private AbstractC1937u f14150D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Bundle f14151E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private D1.L f14152F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14153a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f14154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f14155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f14156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1281c3.d f14157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f14158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final D6 f14159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final H4 f14160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f14161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final T6 f14162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C1281c3 f14163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f14164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC0885g f14165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Runnable f14166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f14167o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f14168p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f14169q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC1937u f14170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private H6 f14171s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private I6 f14172t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PendingIntent f14173u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f14174v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1281c3.h f14175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C1281c3.g f14176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private V4 f14177y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14178z;

    class a implements com.google.common.util.concurrent.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1281c3.g f14179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ D1.N.b f14181c;

        a(C1281c3.g gVar, boolean z10, D1.N.b bVar) {
            this.f14179a = gVar;
            this.f14180b = z10;
            this.f14181c = bVar;
        }

        public static /* synthetic */ void c(a aVar, C1281c3.i iVar, boolean z10, C1281c3.g gVar, D1.N.b bVar) {
            G6.i(D3.this.f14172t, iVar);
            G1.Y.A0(D3.this.f14172t);
            if (z10) {
                D3.this.F0(gVar, bVar);
            }
        }

        @Override // com.google.common.util.concurrent.h
        public void a(Throwable th) {
            if (th instanceof UnsupportedOperationException) {
                AbstractC0899v.j("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
            } else {
                AbstractC0899v.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
            }
            G1.Y.A0(D3.this.f14172t);
            if (this.f14180b) {
                D3.this.F0(this.f14179a, this.f14181c);
            }
        }

        @Override // com.google.common.util.concurrent.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(final C1281c3.i iVar) {
            D3 d10 = D3.this;
            final C1281c3.g gVar = this.f14179a;
            final boolean z10 = this.f14180b;
            final D1.N.b bVar = this.f14181c;
            d10.L(gVar, new Runnable() { // from class: R2.C3
                @Override // java.lang.Runnable
                public final void run() {
                    D3.a.c(this.f14126q, iVar, z10, gVar, bVar);
                }
            }).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f14183a;

        public b(Looper looper) {
            super(looper);
        }

        public static /* synthetic */ void a(b bVar, C1281c3.g gVar, KeyEvent keyEvent) {
            if (D3.this.r0(gVar)) {
                D3.this.K(keyEvent, false, false);
            } else {
                D3.this.f14160h.H0((S2.q.b) AbstractC0879a.e(gVar.g()));
            }
            bVar.f14183a = null;
        }

        public Runnable b() {
            Runnable runnable = this.f14183a;
            if (runnable == null) {
                return null;
            }
            removeCallbacks(runnable);
            Runnable runnable2 = this.f14183a;
            this.f14183a = null;
            return runnable2;
        }

        public void c() {
            Runnable runnableB = b();
            if (runnableB != null) {
                G1.Y.f1(this, runnableB);
            }
        }

        public boolean d() {
            return this.f14183a != null;
        }

        public void e(final C1281c3.g gVar, final KeyEvent keyEvent) {
            Runnable runnable = new Runnable() { // from class: R2.E3
                @Override // java.lang.Runnable
                public final void run() {
                    D3.b.a(this.f14211q, gVar, keyEvent);
                }
            };
            this.f14183a = runnable;
            postDelayed(runnable, ViewConfiguration.getDoubleTapTimeout());
        }
    }

    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14186b;

        public c(Looper looper) {
            super(looper);
            this.f14185a = true;
            this.f14186b = true;
        }

        public boolean a() {
            return hasMessages(1);
        }

        public void b(boolean z10, boolean z11) {
            boolean z12 = false;
            this.f14185a = this.f14185a && z10;
            if (this.f14186b && z11) {
                z12 = true;
            }
            this.f14186b = z12;
            if (hasMessages(1)) {
                return;
            }
            sendEmptyMessage(1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                throw new IllegalStateException("Invalid message what=" + message.what);
            }
            D3 d10 = D3.this;
            d10.f14171s = d10.f14171s.w(D3.this.j0().Y0(), D3.this.j0().U0(), D3.this.f14171s.f14349k);
            D3 d11 = D3.this;
            d11.S(d11.f14171s, this.f14185a, this.f14186b);
            this.f14185a = true;
            this.f14186b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class d implements D1.N.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f14188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f14189b;

        public d(D3 d10, I6 i10) {
            this.f14188a = new WeakReference(d10);
            this.f14189b = new WeakReference(i10);
        }

        private D3 I0() {
            return (D3) this.f14188a.get();
        }

        @Override // D1.N.d
        public void D(final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.j(d3I0.f14171s.f14358t, d3I0.f14171s.f14359u, i10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.a4
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i11) {
                    fVar.D(i11, i10);
                }
            });
        }

        @Override // D1.N.d
        public void F(final D1.N.e eVar, final D1.N.e eVar2, final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.o(eVar, eVar2, i10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.X3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i11) {
                    fVar.E(i11, eVar, eVar2, i10);
                }
            });
        }

        @Override // D1.N.d
        public void H(final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            final I6 i11 = (I6) this.f14189b.get();
            if (i11 == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.l(i10, i11.G());
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.I3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i12) {
                    fVar.o(i12, i10, i11.G());
                }
            });
        }

        @Override // D1.N.d
        public void I(D1.N.b bVar) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.o0(bVar);
        }

        @Override // D1.N.d
        public void L(final boolean z10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.t(z10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.c4
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.s(i10, z10);
                }
            });
        }

        @Override // D1.N.d
        public void M(final D1.V v10, final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            I6 i11 = (I6) this.f14189b.get();
            if (i11 == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.w(v10, i11.U0(), i10);
            d3I0.f14155c.b(false, true);
            d3I0.U(new e() { // from class: R2.J3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i12) {
                    fVar.l(i12, v10, i10);
                }
            });
        }

        @Override // D1.N.d
        public void O(final int i10, final boolean z10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.d(i10, z10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.W3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i11) {
                    fVar.p(i11, i10, z10);
                }
            });
        }

        @Override // D1.N.d
        public void P(final D1.L l10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.m(l10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.Y3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.a(i10, l10);
                }
            });
        }

        @Override // D1.N.d
        public void Q(final long j10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.q(j10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.P3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.x(i10, j10);
                }
            });
        }

        @Override // D1.N.d
        public void S() {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            C1309g c1309gN3 = d3I0.f14159g.N3();
            AbstractC1937u abstractC1937uJ = c1309gN3.j();
            for (int i10 = 0; i10 < abstractC1937uJ.size(); i10++) {
                C1281c3.g gVar = (C1281c3.g) abstractC1937uJ.get(i10);
                if (c1309gN3.l(gVar) == null) {
                    d3I0.V(gVar, new e() { // from class: R2.U3
                        @Override // R2.D3.e
                        public final void a(C1281c3.f fVar, int i11) {
                            fVar.u(i11);
                        }
                    });
                }
            }
        }

        @Override // D1.N.d
        public void V(final D1.A a10, final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.h(i10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.V3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i11) {
                    fVar.j(i11, a10, i10);
                }
            });
        }

        @Override // D1.N.d
        public void X(final C0720b c0720b) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.a(c0720b);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.K3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.A(i10, c0720b);
                }
            });
        }

        @Override // D1.N.d
        public void Y(final D1.G g10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.i(g10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.O3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.b(i10, g10);
                }
            });
        }

        @Override // D1.N.d
        public void a0(final C0733o c0733o) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.c(c0733o);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.G3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.m(i10, c0733o);
                }
            });
        }

        @Override // D1.N.d
        public void b(final D1.i0 i0Var) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            d3I0.f14171s = d3I0.f14171s.y(i0Var);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.R3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.g(i10, i0Var);
                }
            });
        }

        @Override // D1.N.d
        public void b0(final D1.a0 a0Var) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.x(a0Var);
            d3I0.f14155c.b(true, true);
            d3I0.W(new e() { // from class: R2.S3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.C(i10, a0Var);
                }
            });
        }

        @Override // D1.N.d
        public void c0(final D1.e0 e0Var) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.b(e0Var);
            d3I0.f14155c.b(true, false);
            d3I0.W(new e() { // from class: R2.H3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.F(i10, e0Var);
                }
            });
        }

        @Override // D1.N.d
        public void f0(final boolean z10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.e(z10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.b4
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.G(i10, z10);
                }
            });
            d3I0.N0();
        }

        @Override // D1.N.d
        public void g0(final D1.G g10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            d3I0.f14171s = d3I0.f14171s.n(g10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.F3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.z(i10, g10);
                }
            });
        }

        @Override // D1.N.d
        public void k0(final float f10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            d3I0.f14171s = d3I0.f14171s.z(f10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.L3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.B(i10, f10);
                }
            });
        }

        @Override // D1.N.d
        public void m(F1.e eVar) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = new H6.b(d3I0.f14171s).c(eVar).a();
            d3I0.f14155c.b(true, true);
        }

        @Override // D1.N.d
        public void p(final D1.M m10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.k(m10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.M3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.t(i10, m10);
                }
            });
        }

        @Override // D1.N.d
        public void s0(final long j10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.r(j10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.T3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.c(i10, j10);
                }
            });
        }

        @Override // D1.N.d
        public void v0(long j10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.g(j10);
            d3I0.f14155c.b(true, true);
        }

        @Override // D1.N.d
        public void w(final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.p(i10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.N3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i11) {
                    fVar.e(i11, i10);
                }
            });
        }

        @Override // D1.N.d
        public void w0(final boolean z10, final int i10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.j(z10, i10, d3I0.f14171s.f14362x);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.Z3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i11) {
                    fVar.n(i11, z10, i10);
                }
            });
        }

        @Override // D1.N.d
        public void x0(final boolean z10) {
            D3 d3I0 = I0();
            if (d3I0 == null) {
                return;
            }
            d3I0.U0();
            if (((I6) this.f14189b.get()) == null) {
                return;
            }
            d3I0.f14171s = d3I0.f14171s.f(z10);
            d3I0.f14155c.b(true, true);
            d3I0.U(new e() { // from class: R2.Q3
                @Override // R2.D3.e
                public final void a(C1281c3.f fVar, int i10) {
                    fVar.w(i10, z10);
                }
            });
            d3I0.N0();
        }
    }

    interface e {
        void a(C1281c3.f fVar, int i10);
    }

    public D3(C1281c3 c1281c3, Context context, String str, D1.N n10, PendingIntent pendingIntent, AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, AbstractC1937u abstractC1937u3, C1281c3.d dVar, Bundle bundle, Bundle bundle2, InterfaceC0885g interfaceC0885g, boolean z10, boolean z11) {
        AbstractC0899v.g("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + G1.Y.f6144e + "]");
        this.f14163k = c1281c3;
        this.f14158f = context;
        this.f14161i = str;
        this.f14173u = pendingIntent;
        this.f14149C = abstractC1937u;
        this.f14150D = abstractC1937u2;
        this.f14170r = abstractC1937u3;
        this.f14157e = dVar;
        this.f14151E = bundle2;
        this.f14165m = interfaceC0885g;
        this.f14168p = z10;
        this.f14169q = z11;
        D6 d10 = new D6(this);
        this.f14159g = d10;
        this.f14167o = new Handler(Looper.getMainLooper());
        Looper looperO0 = n10.O0();
        Handler handler = new Handler(looperO0);
        this.f14164l = handler;
        this.f14171s = H6.f14301F;
        this.f14155c = new c(looperO0);
        this.f14156d = new b(looperO0);
        Uri uriBuild = new Uri.Builder().scheme(D3.class.getName()).appendPath(str).appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.f14154b = uriBuild;
        C1281c3.e eVarA = new C1281c3.e.a(c1281c3).a();
        H4 h10 = new H4(this, uriBuild, handler, bundle, z10, abstractC1937u, abstractC1937u2, eVarA.f14957b, eVarA.f14958c, bundle2);
        this.f14160h = h10;
        this.f14162j = new T6(Process.myUid(), 0, 1008000300, 5, context.getPackageName(), d10, bundle, h10.G0().e().e());
        final I6 i10 = new I6(n10);
        this.f14172t = i10;
        G1.Y.f1(handler, new Runnable() { // from class: R2.u3
            @Override // java.lang.Runnable
            public final void run() {
                this.f15272q.R0(null, i10);
            }
        });
        this.f14147A = 3000L;
        this.f14166n = new Runnable() { // from class: R2.v3
            @Override // java.lang.Runnable
            public final void run() {
                this.f15285q.v0();
            }
        };
        G1.Y.f1(handler, new Runnable() { // from class: R2.w3
            @Override // java.lang.Runnable
            public final void run() {
                this.f15343q.N0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public boolean K(KeyEvent keyEvent, boolean z10, final boolean z11) {
        final Runnable runnable;
        final C1281c3.g gVar = (C1281c3.g) AbstractC0879a.e(this.f14163k.h());
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z10) {
            keyCode = 87;
        }
        if (keyCode == 126) {
            runnable = new Runnable() { // from class: R2.A3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14100q.f14159g.T3(gVar, Integer.MIN_VALUE);
                }
            };
        } else if (keyCode == 127) {
            runnable = new Runnable() { // from class: R2.B3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14113q.f14159g.S3(gVar, Integer.MIN_VALUE);
                }
            };
        } else if (keyCode == 272) {
            runnable = new Runnable() { // from class: R2.f3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15022q.f14159g.Z3(gVar, Integer.MIN_VALUE);
                }
            };
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    runnable = !j0().a0() ? new Runnable() { // from class: R2.z3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15389q.f14159g.T3(gVar, Integer.MIN_VALUE);
                        }
                    } : new Runnable() { // from class: R2.y3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15373q.f14159g.S3(gVar, Integer.MIN_VALUE);
                        }
                    };
                    break;
                case 86:
                    runnable = new Runnable() { // from class: R2.j3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15094q.f14159g.h4(gVar, Integer.MIN_VALUE);
                        }
                    };
                    break;
                case 87:
                    runnable = new Runnable() { // from class: R2.f3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15022q.f14159g.Z3(gVar, Integer.MIN_VALUE);
                        }
                    };
                    break;
                case 88:
                    runnable = new Runnable() { // from class: R2.g3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15045q.f14159g.a4(gVar, Integer.MIN_VALUE);
                        }
                    };
                    break;
                case 89:
                    runnable = new Runnable() { // from class: R2.i3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15077q.f14159g.X3(gVar, Integer.MIN_VALUE);
                        }
                    };
                    break;
                case 90:
                    runnable = new Runnable() { // from class: R2.h3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15067q.f14159g.Y3(gVar, Integer.MIN_VALUE);
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            runnable = new Runnable() { // from class: R2.g3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15045q.f14159g.a4(gVar, Integer.MIN_VALUE);
                }
            };
        }
        G1.Y.f1(X(), new Runnable() { // from class: R2.k3
            @Override // java.lang.Runnable
            public final void run() {
                D3.e(this.f15111q, z11, gVar, runnable);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(Runnable runnable) {
        G1.Y.f1(X(), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        this.f14164l.removeCallbacks(this.f14166n);
        if (!this.f14169q || this.f14147A <= 0) {
            return;
        }
        if (this.f14172t.v0() || this.f14172t.d()) {
            this.f14164l.postDelayed(this.f14166n, this.f14147A);
        }
    }

    static D1.N.b P(D1.N.b bVar) {
        if (bVar == null) {
            return null;
        }
        D1.N.b.a aVarB = D1.N.b.f2945b.b();
        if (bVar.c(16)) {
            aVarB.a(16);
        }
        if (bVar.c(17)) {
            aVarB.a(17);
        }
        if (bVar.c(18)) {
            aVarB.a(18);
        }
        if (bVar.c(21)) {
            aVarB.a(21);
        }
        if (bVar.c(22)) {
            aVarB.a(22);
        }
        if (bVar.c(23)) {
            aVarB.a(23);
        }
        if (bVar.c(30)) {
            aVarB.a(30);
        }
        if (bVar.c(32)) {
            aVarB.a(32);
        }
        return aVarB.f();
    }

    static H6 Q(H6 h10, D1.L l10) {
        H6 h6L = h10.l(1, l10);
        R6 r10 = h10.f14341c;
        return h6L.s(new R6(r10.f14715a, r10.f14716b, r10.f14717c, r10.f14718d, 0L, 0, 0L, r10.f14722h, r10.f14723i, 0L));
    }

    private void R(final R6 r10) {
        C1309g c1309gN3 = this.f14159g.N3();
        AbstractC1937u abstractC1937uJ = c1309gN3.j();
        for (int i10 = 0; i10 < abstractC1937uJ.size(); i10++) {
            final C1281c3.g gVar = (C1281c3.g) abstractC1937uJ.get(i10);
            if (c1309gN3.l(gVar) == null) {
                final boolean zQ = c1309gN3.q(gVar, 16);
                final boolean zQ2 = c1309gN3.q(gVar, 17);
                V(gVar, new e() { // from class: R2.l3
                    @Override // R2.D3.e
                    public final void a(C1281c3.f fVar, int i11) {
                        fVar.v(i11, r10, zQ, zQ2, gVar.e());
                    }
                });
            }
        }
        try {
            this.f14160h.D0().v(0, r10, true, true, 0);
        } catch (RemoteException e10) {
            AbstractC0899v.e("MediaSessionImpl", "Exception in using media1 API", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(final I6 i10, final I6 i11) {
        this.f14172t = i11;
        if (i10 != null) {
            i10.O((D1.N.d) AbstractC0879a.i(this.f14174v));
        }
        d dVar = new d(this, i11);
        i11.D(dVar);
        this.f14174v = dVar;
        U(new e() { // from class: R2.x3
            @Override // R2.D3.e
            public final void a(C1281c3.f fVar, int i12) {
                fVar.y(i12, i10, i11);
            }
        });
        if (i10 == null) {
            this.f14160h.X0();
        }
        this.f14171s = i11.S0();
        o0(i11.Z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(H6 h10, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        int iC;
        H6 h6L3 = this.f14159g.L3(h10);
        AbstractC1937u abstractC1937uJ = this.f14159g.N3().j();
        int i10 = 0;
        while (i10 < abstractC1937uJ.size()) {
            C1281c3.g gVar = (C1281c3.g) abstractC1937uJ.get(i10);
            try {
                C1309g c1309gN3 = this.f14159g.N3();
                N6 n6N = c1309gN3.n(gVar);
                if (n6N != null) {
                    iC = n6N.c();
                } else if (!q0(gVar)) {
                    return;
                } else {
                    iC = 0;
                }
                H6 h6M = c1309gN3.m(gVar);
                if (h6M != null) {
                    z12 = z10;
                    z13 = z11;
                } else {
                    D1.L l10 = c1309gN3.l(gVar);
                    if (l10 != null) {
                        h6M = Q(h6L3, l10);
                        c1309gN3.w(gVar, h6M);
                    }
                    z12 = z10;
                    z13 = z11;
                    try {
                        ((C1281c3.f) AbstractC0879a.i(gVar.c())).h(iC, h6M == null ? h6L3 : h6M, G6.f(c1309gN3.i(gVar), j0().Z()), z12, z13);
                    } catch (DeadObjectException unused) {
                        z0(gVar);
                    } catch (RemoteException e10) {
                        e = e10;
                        AbstractC0899v.j("MediaSessionImpl", "Exception in " + gVar, e);
                    }
                }
            } catch (DeadObjectException unused2) {
                z12 = z10;
                z13 = z11;
            } catch (RemoteException e11) {
                e = e11;
                z12 = z10;
                z13 = z11;
            }
            i10++;
            z10 = z12;
            z11 = z13;
        }
    }

    private com.google.common.util.concurrent.o T(C1281c3.g gVar, e eVar) {
        int iK;
        com.google.common.util.concurrent.o oVarD;
        try {
            N6 n6N = this.f14159g.N3().n(gVar);
            if (n6N != null) {
                N6.a aVarA = n6N.a(f14146G);
                iK = aVarA.K();
                oVarD = aVarA;
            } else {
                if (!q0(gVar)) {
                    return com.google.common.util.concurrent.i.d(new S6(-100));
                }
                iK = 0;
                oVarD = com.google.common.util.concurrent.i.d(new S6(0));
            }
            C1281c3.f fVarC = gVar.c();
            if (fVarC != null) {
                eVar.a(fVarC, iK);
            }
            return oVarD;
        } catch (DeadObjectException unused) {
            z0(gVar);
            return com.google.common.util.concurrent.i.d(new S6(-100));
        } catch (RemoteException e10) {
            AbstractC0899v.j("MediaSessionImpl", "Exception in " + gVar, e10);
            return com.google.common.util.concurrent.i.d(new S6(-1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(e eVar) {
        try {
            eVar.a(this.f14160h.D0(), 0);
        } catch (RemoteException e10) {
            AbstractC0899v.e("MediaSessionImpl", "Exception in using media1 API", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        if (Looper.myLooper() != this.f14164l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }

    public static /* synthetic */ void e(D3 d10, boolean z10, C1281c3.g gVar, Runnable runnable) {
        d10.getClass();
        if (z10) {
            Bundle bundle = Bundle.EMPTY;
            d10.O0(gVar, new O6("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", bundle), bundle);
        }
        runnable.run();
        d10.f14159g.N3().h(gVar);
    }

    public static /* synthetic */ void h(D3 d10) {
        d dVar = d10.f14174v;
        if (dVar != null) {
            d10.f14172t.O(dVar);
        }
    }

    public static /* synthetic */ void k(D3 d10) {
        C1281c3.h hVar = d10.f14175w;
        if (hVar != null) {
            hVar.a(d10.f14163k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(final D1.N.b bVar) {
        this.f14155c.b(false, false);
        W(new e() { // from class: R2.m3
            @Override // R2.D3.e
            public final void a(C1281c3.f fVar, int i10) {
                fVar.r(i10, bVar);
            }
        });
        U(new e() { // from class: R2.n3
            @Override // R2.D3.e
            public final void a(C1281c3.f fVar, int i10) {
                fVar.m(i10, this.f15184a.f14171s.f14355q);
            }
        });
    }

    public static /* synthetic */ void r(D3 d10, C1281c3.g gVar, Runnable runnable) {
        d10.f14176x = gVar;
        runnable.run();
        d10.f14176x = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        synchronized (this.f14153a) {
            try {
                if (this.f14178z) {
                    return;
                }
                R6 r6U0 = this.f14172t.U0();
                if (!this.f14155c.a() && G6.b(r6U0, this.f14171s.f14341c)) {
                    R(r6U0);
                }
                N0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void z0(C1281c3.g gVar) {
        this.f14159g.N3().t(gVar);
    }

    public void A0(C1281c3.g gVar) {
        if (this.f14148B) {
            if (u0(gVar)) {
                return;
            }
            if (r0(gVar)) {
                this.f14148B = false;
            }
        }
        this.f14157e.h(this.f14163k, gVar);
    }

    boolean B0(C1281c3.g gVar, Intent intent) {
        boolean z10;
        KeyEvent keyEventC = C1365n.c(intent);
        ComponentName component = intent.getComponent();
        if (!Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") || ((component != null && !Objects.equals(component.getPackageName(), this.f14158f.getPackageName())) || keyEventC == null || keyEventC.getAction() != 0)) {
            return false;
        }
        U0();
        if (this.f14157e.l(this.f14163k, gVar, intent)) {
            return true;
        }
        int keyCode = keyEventC.getKeyCode();
        boolean zHasSystemFeature = this.f14158f.getPackageManager().hasSystemFeature("android.software.leanback");
        if ((keyCode != 79 && keyCode != 85) || zHasSystemFeature || gVar.d() != 0 || keyEventC.getRepeatCount() != 0) {
            this.f14156d.c();
            z10 = false;
        } else {
            if (!this.f14156d.d()) {
                this.f14156d.e(gVar, keyEventC);
                return true;
            }
            this.f14156d.b();
            z10 = true;
        }
        if (s0()) {
            return K(keyEventC, z10, intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false));
        }
        if ((keyCode == 85 || keyCode == 79) && z10) {
            this.f14160h.z();
            return true;
        }
        if (gVar.d() == 0) {
            return false;
        }
        this.f14160h.G0().b().c(keyEventC);
        return true;
    }

    void C0() {
        G1.Y.f1(this.f14167o, new Runnable() { // from class: R2.q3
            @Override // java.lang.Runnable
            public final void run() {
                D3.k(this.f15225q);
            }
        });
    }

    boolean D0() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C1281c3.h hVar = this.f14175w;
            if (hVar != null) {
                return hVar.b(this.f14163k);
            }
            return true;
        }
        final com.google.common.util.concurrent.v vVarI = com.google.common.util.concurrent.v.I();
        this.f14167o.post(new Runnable() { // from class: R2.t3
            @Override // java.lang.Runnable
            public final void run() {
                vVarI.E(Boolean.valueOf(this.f15263q.D0()));
            }
        });
        try {
            return ((Boolean) vVarI.get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public int E0(C1281c3.g gVar, int i10) {
        return this.f14157e.m(this.f14163k, M0(gVar), i10);
    }

    protected void F0(C1281c3.g gVar, D1.N.b bVar) {
        this.f14157e.c(this.f14163k, M0(gVar), bVar);
    }

    public void G0(C1281c3.g gVar) {
        if (this.f14148B && u0(gVar)) {
            return;
        }
        this.f14157e.k(this.f14163k, gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.google.common.util.concurrent.o H0(C1281c3.g gVar, List list, int i10, long j10) {
        return (com.google.common.util.concurrent.o) AbstractC0879a.f(this.f14157e.g(this.f14163k, M0(gVar), list, i10, j10), "Callback.onSetMediaItems must return a non-null future");
    }

    public com.google.common.util.concurrent.o I0(C1281c3.g gVar, D1.O o10) {
        return (com.google.common.util.concurrent.o) AbstractC0879a.f(this.f14157e.i(this.f14163k, M0(gVar), o10), "Callback.onSetRating must return non-null future");
    }

    public com.google.common.util.concurrent.o J0(C1281c3.g gVar, String str, D1.O o10) {
        return (com.google.common.util.concurrent.o) AbstractC0879a.f(this.f14157e.b(this.f14163k, M0(gVar), str, o10), "Callback.onSetRating must return non-null future");
    }

    public Runnable L(final C1281c3.g gVar, final Runnable runnable) {
        return new Runnable() { // from class: R2.s3
            @Override // java.lang.Runnable
            public final void run() {
                D3.r(this.f15250q, gVar, runnable);
            }
        };
    }

    public void L0() {
        AbstractC0899v.g("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + G1.Y.f6144e + "] [" + D1.F.b() + "]");
        synchronized (this.f14153a) {
            try {
                if (this.f14178z) {
                    return;
                }
                this.f14178z = true;
                this.f14156d.b();
                this.f14164l.removeCallbacksAndMessages(null);
                try {
                    G1.Y.f1(this.f14164l, new Runnable() { // from class: R2.e3
                        @Override // java.lang.Runnable
                        public final void run() {
                            D3.h(this.f15006q);
                        }
                    });
                } catch (Exception e10) {
                    AbstractC0899v.j("MediaSessionImpl", "Exception thrown while closing", e10);
                }
                this.f14160h.O0();
                this.f14159g.W3();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void M() {
        this.f14175w = null;
    }

    protected C1281c3.g M0(C1281c3.g gVar) {
        return (this.f14148B && u0(gVar)) ? (C1281c3.g) AbstractC0879a.e(f0()) : gVar;
    }

    public void N(InterfaceC1389q interfaceC1389q, C1281c3.g gVar) {
        this.f14159g.H3(interfaceC1389q, gVar);
    }

    protected V4 O(S2.n.j jVar) {
        V4 v10 = new V4(this);
        v10.v(jVar);
        return v10;
    }

    public com.google.common.util.concurrent.o O0(C1281c3.g gVar, final O6 o10, final Bundle bundle) {
        return T(gVar, new e() { // from class: R2.o3
            @Override // R2.D3.e
            public final void a(C1281c3.f fVar, int i10) {
                fVar.d(i10, o10, bundle);
            }
        });
    }

    public void P0(final AbstractC1937u abstractC1937u) {
        this.f14149C = abstractC1937u;
        this.f14160h.T0(abstractC1937u);
        W(new e() { // from class: R2.p3
            @Override // R2.D3.e
            public final void a(C1281c3.f fVar, int i10) {
                fVar.k(i10, abstractC1937u);
            }
        });
    }

    void Q0(C1281c3.h hVar) {
        this.f14175w = hVar;
    }

    public boolean S0() {
        return this.f14168p;
    }

    void T0() {
        this.f14155c.b(true, true);
    }

    protected void V(C1281c3.g gVar, e eVar) {
        int iC;
        try {
            N6 n6N = this.f14159g.N3().n(gVar);
            if (n6N != null) {
                iC = n6N.c();
            } else if (!q0(gVar)) {
                return;
            } else {
                iC = 0;
            }
            C1281c3.f fVarC = gVar.c();
            if (fVarC != null) {
                eVar.a(fVarC, iC);
            }
        } catch (DeadObjectException unused) {
            z0(gVar);
        } catch (RemoteException e10) {
            AbstractC0899v.j("MediaSessionImpl", "Exception in " + gVar, e10);
        }
    }

    protected void W(e eVar) {
        AbstractC1937u abstractC1937uJ = this.f14159g.N3().j();
        for (int i10 = 0; i10 < abstractC1937uJ.size(); i10++) {
            V((C1281c3.g) abstractC1937uJ.get(i10), eVar);
        }
        try {
            eVar.a(this.f14160h.D0(), 0);
        } catch (RemoteException e10) {
            AbstractC0899v.e("MediaSessionImpl", "Exception in using media1 API", e10);
        }
    }

    protected Handler X() {
        return this.f14164l;
    }

    public InterfaceC0885g Y() {
        return this.f14165m;
    }

    public AbstractC1937u Z() {
        return this.f14170r;
    }

    protected Context a0() {
        return this.f14158f;
    }

    public AbstractC1937u b0() {
        return this.f14149C;
    }

    public String c0() {
        return this.f14161i;
    }

    protected IBinder d0() {
        V4 v10;
        synchronized (this.f14153a) {
            try {
                if (this.f14177y == null) {
                    this.f14177y = O(this.f14160h.G0().e());
                }
                v10 = this.f14177y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v10.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    public AbstractC1937u e0() {
        return this.f14150D;
    }

    public C1281c3.g f0() {
        AbstractC1937u abstractC1937uJ = this.f14159g.N3().j();
        for (int i10 = 0; i10 < abstractC1937uJ.size(); i10++) {
            C1281c3.g gVar = (C1281c3.g) abstractC1937uJ.get(i10);
            if (r0(gVar)) {
                return gVar;
            }
        }
        return null;
    }

    public MediaSession.Token g0() {
        return this.f14160h.G0().e().e();
    }

    public D1.L h0() {
        return this.f14152F;
    }

    public H6 i0() {
        return this.f14171s;
    }

    public I6 j0() {
        return this.f14172t;
    }

    protected PendingIntent k0() {
        return this.f14173u;
    }

    public Bundle l0() {
        return this.f14151E;
    }

    public T6 m0() {
        return this.f14162j;
    }

    public Uri n0() {
        return this.f14154b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0(C1281c3.g gVar, boolean z10) {
        if (D0()) {
            boolean z11 = this.f14172t.M0(16) && this.f14172t.K0() != null;
            boolean z12 = this.f14172t.M0(31) || this.f14172t.M0(20);
            C1281c3.g gVarM0 = M0(gVar);
            D1.N.b bVarF = new D1.N.b.a().a(1).f();
            if (!z11 && z12) {
                com.google.common.util.concurrent.i.a((com.google.common.util.concurrent.o) AbstractC0879a.f(this.f14157e.e(this.f14163k, gVarM0), "Callback.onPlaybackResumption must return a non-null future"), new a(gVarM0, z10, bVarF), new Executor() { // from class: R2.r3
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        this.f15236q.K0(runnable);
                    }
                });
                return;
            }
            if (!z11) {
                AbstractC0899v.i("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
            }
            G1.Y.A0(this.f14172t);
            if (z10) {
                F0(gVarM0, bVarF);
            }
        }
    }

    public boolean q0(C1281c3.g gVar) {
        return this.f14159g.N3().p(gVar) || this.f14160h.C0().p(gVar);
    }

    public boolean r0(C1281c3.g gVar) {
        return Objects.equals(gVar.f(), this.f14158f.getPackageName()) && gVar.d() != 0 && gVar.b().getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    protected boolean s0() {
        return this.f14148B;
    }

    protected boolean t0() {
        boolean z10;
        synchronized (this.f14153a) {
            z10 = this.f14178z;
        }
        return z10;
    }

    protected boolean u0(C1281c3.g gVar) {
        return gVar != null && Objects.equals(gVar.f(), "com.android.systemui");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.google.common.util.concurrent.o w0(C1281c3.g gVar, List list) {
        return (com.google.common.util.concurrent.o) AbstractC0879a.f(this.f14157e.d(this.f14163k, M0(gVar), list), "Callback.onAddMediaItems must return a non-null future");
    }

    public C1281c3.e x0(C1281c3.g gVar) {
        if (this.f14148B && u0(gVar)) {
            return this.f14160h.E0(this.f14163k);
        }
        C1281c3.e eVar = (C1281c3.e) AbstractC0879a.f(this.f14157e.a(this.f14163k, gVar), "Callback.onConnect must return non-null future");
        if (r0(gVar) && eVar.f14956a) {
            this.f14148B = true;
            AbstractC1937u abstractC1937uG = eVar.f14960e;
            if (abstractC1937uG == null) {
                abstractC1937uG = this.f14163k.g();
            }
            if (abstractC1937uG.isEmpty()) {
                H4 h10 = this.f14160h;
                AbstractC1937u abstractC1937uC = eVar.f14959d;
                if (abstractC1937uC == null) {
                    abstractC1937uC = this.f14163k.c();
                }
                h10.T0(abstractC1937uC);
            } else {
                this.f14160h.U0(abstractC1937uG);
            }
            this.f14160h.Q0(eVar.f14957b, eVar.f14958c);
        }
        return eVar;
    }

    public com.google.common.util.concurrent.o y0(C1281c3.g gVar, O6 o10, Bundle bundle) {
        return (com.google.common.util.concurrent.o) AbstractC0879a.f(this.f14157e.f(this.f14163k, M0(gVar), o10, bundle), "Callback.onCustomCommandOnHandler must return non-null future");
    }
}
