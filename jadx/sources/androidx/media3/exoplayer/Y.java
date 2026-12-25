package androidx.media3.exoplayer;

import D1.AbstractC0725g;
import D1.C0720b;
import D1.C0733o;
import D1.C0739v;
import D1.C0742y;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0884f;
import G1.C0890l;
import G1.C0898u;
import G1.InterfaceC0887i;
import L1.C0965b;
import L1.C0966c;
import M1.G1;
import M1.InterfaceC0978a;
import M1.InterfaceC0981b;
import M1.K1;
import N1.InterfaceC1178y;
import N1.InterfaceC1179z;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1939w;

/* JADX INFO: loaded from: classes.dex */
final class Y extends AbstractC0725g implements ExoPlayer {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final d f24485A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1822d f24486B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final e1 f24487C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final j1 f24488D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final m1 f24489E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f24490F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final g1 f24491G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final C0884f f24492H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f24493I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f24494J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f24495K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f24496L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f24497M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f24498N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private AbstractC1939w f24499O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private L1.L f24500P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private L1.M f24501Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Z1.e0 f24502R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ExoPlayer.c f24503S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f24504T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private D1.N.b f24505U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private D1.G f24506V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private D1.G f24507W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private C0739v f24508X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private C0739v f24509Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Object f24510Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Surface f24511a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p031c2.H f24512b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private SurfaceHolder f24513b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final D1.N.b f24514c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private p088g2.l f24515c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0890l f24516d = new C0890l();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f24517d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f24518e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private TextureView f24519e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D1.N f24520f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f24521f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N0[] f24522g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f24523g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final N0[] f24524h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private G1.I f24525h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p031c2.G f24526i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private C0965b f24527i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final G1.r f24528j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private C0965b f24529j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C1845o0.f f24530k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private C0720b f24531k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C1845o0 f24532l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f24533l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0898u f24534m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f24535m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final CopyOnWriteArraySet f24536n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private F1.e f24537n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final D1.V.b f24538o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f24539o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f24540p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f24541p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f24542q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f24543q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Z1.D.a f24544r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f24545r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC0978a f24546s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f24547s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Looper f24548t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private C0733o f24549t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p046d2.d f24550u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private D1.i0 f24551u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f24552v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private D1.G f24553v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f24554w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private K0 f24555w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f24556x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f24557x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final InterfaceC0887i f24558y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f24559y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c f24560z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private long f24561z0;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {
        public static /* synthetic */ void a(Context context, boolean z10, Y y10, K1 k10) {
            G1 g1J0 = G1.J0(context);
            if (g1J0 == null) {
                AbstractC0899v.i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return;
            }
            if (z10) {
                y10.h2(g1J0);
            }
            k10.b(g1J0.Q0());
        }

        public static void b(final Context context, final Y y10, final boolean z10, final K1 k10) {
            y10.v2().d(y10.A2(), null).i(new Runnable() { // from class: androidx.media3.exoplayer.Z
                @Override // java.lang.Runnable
                public final void run() {
                    Y.b.a(context, z10, y10, k10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements p074f2.I, InterfaceC1178y, p017b2.h, V1.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, g2.l.b, C1822d.b, e1.b, ExoPlayer.a {
        private c() {
        }

        @Override // N1.InterfaceC1178y
        public void A(int i10, long j10, long j11) {
            Y.this.f24546s.A(i10, j10, j11);
        }

        @Override // N1.InterfaceC1178y
        public void B(C0965b c0965b) {
            Y.this.f24546s.B(c0965b);
            Y.this.f24509Y = null;
            Y.this.f24529j0 = null;
        }

        @Override // p074f2.I
        public void C(long j10, int i10) {
            Y.this.f24546s.C(j10, i10);
        }

        @Override // g2.l.b
        public void E(Surface surface) {
            Y.this.Z2(surface);
        }

        @Override // androidx.media3.exoplayer.e1.b
        public void F(final int i10, final boolean z10) {
            Y.this.f24534m.k(30, new C0898u.a() { // from class: androidx.media3.exoplayer.h0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).O(i10, z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void G(boolean z10) {
            Y.this.g3();
        }

        @Override // androidx.media3.exoplayer.e1.b
        public void a(int i10) {
            final C0733o c0733oQ2 = Y.q2(Y.this.f24487C);
            if (c0733oQ2.equals(Y.this.f24549t0)) {
                return;
            }
            Y.this.f24549t0 = c0733oQ2;
            Y.this.f24534m.k(29, new C0898u.a() { // from class: androidx.media3.exoplayer.g0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).a0(c0733oQ2);
                }
            });
        }

        @Override // p074f2.I
        public void b(final D1.i0 i0Var) {
            Y.this.f24551u0 = i0Var;
            Y.this.f24534m.k(25, new C0898u.a() { // from class: androidx.media3.exoplayer.f0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).b(i0Var);
                }
            });
        }

        @Override // N1.InterfaceC1178y
        public void c(final int i10) {
            Y.this.f24492H.h(new p009a8.e() { // from class: androidx.media3.exoplayer.j0
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return Integer.valueOf(i10);
                }
            }, new p009a8.e() { // from class: androidx.media3.exoplayer.b0
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return Integer.valueOf(i10);
                }
            });
        }

        @Override // N1.InterfaceC1178y
        public void d(InterfaceC1179z.a aVar) {
            Y.this.f24546s.d(aVar);
        }

        @Override // N1.InterfaceC1178y
        public void e(InterfaceC1179z.a aVar) {
            Y.this.f24546s.e(aVar);
        }

        @Override // N1.InterfaceC1178y
        public void f(final boolean z10) {
            if (Y.this.f24535m0 == z10) {
                return;
            }
            Y.this.f24535m0 = z10;
            Y.this.f24534m.k(23, new C0898u.a() { // from class: androidx.media3.exoplayer.i0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).f(z10);
                }
            });
        }

        @Override // N1.InterfaceC1178y
        public void g(Exception exc) {
            Y.this.f24546s.g(exc);
        }

        @Override // p074f2.I
        public void h(String str) {
            Y.this.f24546s.h(str);
        }

        @Override // p074f2.I
        public void i(C0965b c0965b) {
            Y.this.f24546s.i(c0965b);
            Y.this.f24508X = null;
            Y.this.f24527i0 = null;
        }

        @Override // p074f2.I
        public void j(String str, long j10, long j11) {
            Y.this.f24546s.j(str, j10, j11);
        }

        @Override // N1.InterfaceC1178y
        public void k(String str) {
            Y.this.f24546s.k(str);
        }

        @Override // N1.InterfaceC1178y
        public void l(String str, long j10, long j11) {
            Y.this.f24546s.l(str, j10, j11);
        }

        @Override // p017b2.h
        public void m(final F1.e eVar) {
            Y.this.f24537n0 = eVar;
            Y.this.f24534m.k(27, new C0898u.a() { // from class: androidx.media3.exoplayer.a0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).m(eVar);
                }
            });
        }

        @Override // p017b2.h
        public void n(final List list) {
            Y.this.f24534m.k(27, new C0898u.a() { // from class: androidx.media3.exoplayer.e0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).n(list);
                }
            });
        }

        @Override // N1.InterfaceC1178y
        public void o(long j10) {
            Y.this.f24546s.o(j10);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            Y.this.Y2(surfaceTexture);
            Y.this.K2(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Y.this.Z2(null);
            Y.this.K2(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            Y.this.K2(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // androidx.media3.exoplayer.C1822d.b
        public void p() {
            Y.this.d3(false, 3);
        }

        @Override // p074f2.I
        public void q(Exception exc) {
            Y.this.f24546s.q(exc);
        }

        @Override // N1.InterfaceC1178y
        public void r(C0965b c0965b) {
            Y.this.f24529j0 = c0965b;
            Y.this.f24546s.r(c0965b);
        }

        @Override // p074f2.I
        public void s(C0739v c0739v, C0966c c0966c) {
            Y.this.f24508X = c0739v;
            Y.this.f24546s.s(c0739v, c0966c);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            Y.this.K2(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (Y.this.f24517d0) {
                Y.this.Z2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (Y.this.f24517d0) {
                Y.this.Z2(null);
            }
            Y.this.K2(0, 0);
        }

        @Override // p074f2.I
        public void t(int i10, long j10) {
            Y.this.f24546s.t(i10, j10);
        }

        @Override // N1.InterfaceC1178y
        public void u(C0739v c0739v, C0966c c0966c) {
            Y.this.f24509Y = c0739v;
            Y.this.f24546s.u(c0739v, c0966c);
        }

        @Override // p074f2.I
        public void v(Object obj, long j10) {
            Y.this.f24546s.v(obj, j10);
            if (Y.this.f24510Z == obj) {
                Y.this.f24534m.k(26, new L1.D());
            }
        }

        @Override // g2.l.b
        public void w(Surface surface) {
            Y.this.Z2(null);
        }

        @Override // N1.InterfaceC1178y
        public void x(Exception exc) {
            Y.this.f24546s.x(exc);
        }

        @Override // p074f2.I
        public void y(C0965b c0965b) {
            Y.this.f24527i0 = c0965b;
            Y.this.f24546s.y(c0965b);
        }

        @Override // V1.b
        public void z(final D1.H h10) {
            Y y10 = Y.this;
            y10.f24553v0 = y10.f24553v0.a().M(h10).J();
            D1.G gN2 = Y.this.n2();
            if (!gN2.equals(Y.this.f24506V)) {
                Y.this.f24506V = gN2;
                Y.this.f24534m.h(14, new C0898u.a() { // from class: androidx.media3.exoplayer.c0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).Y(Y.this.f24506V);
                    }
                });
            }
            Y.this.f24534m.h(28, new C0898u.a() { // from class: androidx.media3.exoplayer.d0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).z(h10);
                }
            });
            Y.this.f24534m.f();
        }
    }

    private static final class d implements p074f2.s, p088g2.a, L0.b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private p074f2.s f24563q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private p088g2.a f24564r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private p074f2.s f24565s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private p088g2.a f24566t;

        private d() {
        }

        @Override // p088g2.a
        public void b(long j10, float[] fArr) {
            p088g2.a aVar = this.f24566t;
            if (aVar != null) {
                aVar.b(j10, fArr);
            }
            p088g2.a aVar2 = this.f24564r;
            if (aVar2 != null) {
                aVar2.b(j10, fArr);
            }
        }

        @Override // p074f2.s
        public void e(long j10, long j11, C0739v c0739v, MediaFormat mediaFormat) {
            long j12;
            long j13;
            C0739v c0739v2;
            MediaFormat mediaFormat2;
            p074f2.s sVar = this.f24565s;
            if (sVar != null) {
                sVar.e(j10, j11, c0739v, mediaFormat);
                mediaFormat2 = mediaFormat;
                c0739v2 = c0739v;
                j13 = j11;
                j12 = j10;
            } else {
                j12 = j10;
                j13 = j11;
                c0739v2 = c0739v;
                mediaFormat2 = mediaFormat;
            }
            p074f2.s sVar2 = this.f24563q;
            if (sVar2 != null) {
                sVar2.e(j12, j13, c0739v2, mediaFormat2);
            }
        }

        @Override // p088g2.a
        public void f() {
            p088g2.a aVar = this.f24566t;
            if (aVar != null) {
                aVar.f();
            }
            p088g2.a aVar2 = this.f24564r;
            if (aVar2 != null) {
                aVar2.f();
            }
        }

        @Override // androidx.media3.exoplayer.L0.b
        public void v(int i10, Object obj) {
            if (i10 == 7) {
                this.f24563q = (p074f2.s) obj;
                return;
            }
            if (i10 == 8) {
                this.f24564r = (p088g2.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            p088g2.l lVar = (p088g2.l) obj;
            if (lVar == null) {
                this.f24565s = null;
                this.f24566t = null;
            } else {
                this.f24565s = lVar.getVideoFrameMetadataListener();
                this.f24566t = lVar.getCameraMotionListener();
            }
        }
    }

    private static final class e implements InterfaceC1858v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f24567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Z1.D f24568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private D1.V f24569c;

        public e(Object obj, Z1.A a10) {
            this.f24567a = obj;
            this.f24568b = a10;
            this.f24569c = a10.a0();
        }

        @Override // androidx.media3.exoplayer.InterfaceC1858v0
        public D1.V a() {
            return this.f24569c;
        }

        @Override // androidx.media3.exoplayer.InterfaceC1858v0
        public Object b() {
            return this.f24567a;
        }

        public void d(D1.V v10) {
            this.f24569c = v10;
        }
    }

    static {
        D1.F.a("media3.exoplayer");
    }

    public Y(ExoPlayer.b bVar, D1.N n10) {
        InterfaceC0887i interfaceC0887i;
        try {
            AbstractC0899v.g("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + G1.Y.f6144e + "]");
            this.f24518e = bVar.f24337a.getApplicationContext();
            this.f24546s = (InterfaceC0978a) bVar.f24345i.apply(bVar.f24338b);
            this.f24543q0 = bVar.f24347k;
            this.f24531k0 = bVar.f24348l;
            this.f24521f0 = bVar.f24354r;
            this.f24523g0 = bVar.f24355s;
            this.f24535m0 = bVar.f24352p;
            this.f24490F = bVar.f24328B;
            c cVar = new c();
            this.f24560z = cVar;
            this.f24485A = new d();
            Handler handler = new Handler(bVar.f24346j);
            L1.K k10 = (L1.K) bVar.f24340d.get();
            N0[] n0ArrA = k10.a(handler, cVar, cVar, cVar, cVar);
            this.f24522g = n0ArrA;
            AbstractC0879a.g(n0ArrA.length > 0);
            this.f24524h = new N0[n0ArrA.length];
            int i10 = 0;
            while (true) {
                N0[] n0Arr = this.f24524h;
                if (i10 >= n0Arr.length) {
                    break;
                }
                N0 n11 = this.f24522g[i10];
                c cVar2 = this.f24560z;
                L1.K k11 = k10;
                n0Arr[i10] = k11.b(n11, handler, cVar2, cVar2, cVar2, cVar2);
                i10++;
                k10 = k11;
            }
            p031c2.G g10 = (p031c2.G) bVar.f24342f.get();
            this.f24526i = g10;
            this.f24544r = (Z1.D.a) bVar.f24341e.get();
            p046d2.d dVar = (p046d2.d) bVar.f24344h.get();
            this.f24550u = dVar;
            this.f24542q = bVar.f24356t;
            this.f24501Q = bVar.f24357u;
            this.f24552v = bVar.f24359w;
            this.f24554w = bVar.f24360x;
            this.f24556x = bVar.f24361y;
            this.f24500P = bVar.f24358v;
            this.f24504T = bVar.f24329C;
            Looper looper = bVar.f24346j;
            this.f24548t = looper;
            InterfaceC0887i interfaceC0887i2 = bVar.f24338b;
            this.f24558y = interfaceC0887i2;
            D1.N n12 = n10 == null ? this : n10;
            this.f24520f = n12;
            this.f24534m = new C0898u(looper, interfaceC0887i2, new C0898u.b() { // from class: androidx.media3.exoplayer.B
                @Override // G1.C0898u.b
                public final void a(Object obj, D1.r rVar) {
                    ((D1.N.d) obj).p0(this.f24311a.f24520f, new D1.N.c(rVar));
                }
            });
            this.f24536n = new CopyOnWriteArraySet();
            this.f24540p = new ArrayList();
            this.f24502R = new Z1.e0.a(0);
            this.f24503S = ExoPlayer.c.f24363b;
            N0[] n0Arr2 = this.f24522g;
            p031c2.H h10 = new p031c2.H(new L1.J[n0Arr2.length], new p031c2.A[n0Arr2.length], D1.e0.f3209b, null);
            this.f24512b = h10;
            this.f24538o = new D1.V.b();
            D1.N.b bVarF = new D1.N.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).e(29, g10.h()).e(23, bVar.f24353q).e(25, bVar.f24353q).e(33, bVar.f24353q).e(26, bVar.f24353q).e(34, bVar.f24353q).f();
            this.f24514c = bVarF;
            this.f24505U = new D1.N.b.a().b(bVarF).a(4).a(10).f();
            this.f24528j = interfaceC0887i2.d(looper, null);
            C1845o0.f fVar = new C1845o0.f() { // from class: androidx.media3.exoplayer.C
                @Override // androidx.media3.exoplayer.C1845o0.f
                public final void a(C1845o0.e eVar) {
                    Y y10 = this.f24315a;
                    y10.f24528j.i(new Runnable() { // from class: androidx.media3.exoplayer.I
                        @Override // java.lang.Runnable
                        public final void run() {
                            y10.F2(eVar);
                        }
                    });
                }
            };
            this.f24530k = fVar;
            this.f24555w0 = K0.k(h10);
            this.f24546s.e0(n12, looper);
            K1 k12 = new K1(bVar.f24334H);
            C1845o0 c1845o0 = new C1845o0(this.f24518e, this.f24522g, this.f24524h, g10, h10, (InterfaceC1847p0) bVar.f24343g.get(), dVar, this.f24493I, this.f24494J, this.f24546s, this.f24501Q, bVar.f24362z, bVar.f24327A, this.f24504T, bVar.f24335I, looper, interfaceC0887i2, fVar, k12, bVar.f24331E, this.f24503S, this.f24485A);
            this.f24532l = c1845o0;
            Looper looperQ = c1845o0.Q();
            this.f24533l0 = 1.0f;
            this.f24493I = 0;
            D1.G g11 = D1.G.f2813K;
            this.f24506V = g11;
            this.f24507W = g11;
            this.f24553v0 = g11;
            this.f24557x0 = -1;
            this.f24537n0 = F1.e.f5048d;
            this.f24539o0 = true;
            D(this.f24546s);
            dVar.d(new Handler(looper), this.f24546s);
            i2(this.f24560z);
            long j10 = bVar.f24339c;
            if (j10 > 0) {
                c1845o0.J(j10);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b.b(this.f24518e, this, bVar.f24330D, k12);
            }
            C0884f c0884f = new C0884f(0, looperQ, looper, interfaceC0887i2, new C0884f.a() { // from class: androidx.media3.exoplayer.D
                @Override // G1.C0884f.a
                public final void a(Object obj, Object obj2) {
                    this.f24319a.M2(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            this.f24492H = c0884f;
            c0884f.e(new Runnable() { // from class: androidx.media3.exoplayer.F
                @Override // java.lang.Runnable
                public final void run() {
                    Y y10 = this.f24365q;
                    y10.f24492H.g(Integer.valueOf(G1.Y.M(y10.f24518e)));
                }
            });
            C1822d c1822d = new C1822d(bVar.f24337a, looperQ, bVar.f24346j, this.f24560z, interfaceC0887i2);
            InterfaceC0887i interfaceC0887i3 = interfaceC0887i2;
            this.f24486B = c1822d;
            c1822d.d(bVar.f24351o);
            if (bVar.f24333G) {
                g1 g1Var = bVar.f24336J;
                this.f24491G = g1Var;
                g1Var.a(new g1.a() { // from class: androidx.media3.exoplayer.G
                    @Override // androidx.media3.exoplayer.g1.a
                    public final void a(boolean z10) {
                        this.f24369a.N2(z10);
                    }
                }, this.f24518e, looper, looperQ, interfaceC0887i3);
                interfaceC0887i3 = interfaceC0887i3;
            } else {
                this.f24491G = null;
            }
            if (bVar.f24353q) {
                InterfaceC0887i interfaceC0887i4 = interfaceC0887i3;
                e1 e1Var = new e1(bVar.f24337a, this.f24560z, this.f24531k0.c(), looperQ, looper, interfaceC0887i4);
                interfaceC0887i = interfaceC0887i4;
                this.f24487C = e1Var;
            } else {
                interfaceC0887i = interfaceC0887i3;
                this.f24487C = null;
            }
            j1 j1Var = new j1(bVar.f24337a, r10, interfaceC0887i);
            this.f24488D = j1Var;
            j1Var.c(bVar.f24350n != 0);
            m1 m1Var = new m1(bVar.f24337a, looperQ, interfaceC0887i);
            this.f24489E = m1Var;
            m1Var.c(bVar.f24350n == 2);
            this.f24549t0 = C0733o.f3263e;
            this.f24551u0 = D1.i0.f3228e;
            this.f24525h0 = G1.I.f6114c;
            c1845o0.C1(this.f24500P);
            c1845o0.l1(this.f24531k0, bVar.f24349m);
            S2(1, 3, this.f24531k0);
            S2(2, 4, Integer.valueOf(this.f24521f0));
            S2(2, 5, Integer.valueOf(this.f24523g0));
            S2(1, 9, Boolean.valueOf(this.f24535m0));
            S2(6, 8, this.f24485A);
            T2(16, Integer.valueOf(this.f24543q0));
        } finally {
            this.f24516d.f();
        }
    }

    private D1.N.e C2(long j10) {
        Object obj;
        int iF;
        D1.A a10;
        Object obj2;
        int iW0 = w0();
        if (this.f24555w0.f24412a.u()) {
            obj = null;
            iF = -1;
            a10 = null;
            obj2 = null;
        } else {
            K0 k10 = this.f24555w0;
            Object obj3 = k10.f24413b.f19094a;
            k10.f24412a.l(obj3, this.f24538o);
            iF = this.f24555w0.f24412a.f(obj3);
            obj2 = obj3;
            obj = this.f24555w0.f24412a.r(iW0, this.f3224a).f3019a;
            a10 = this.f3224a.f3021c;
        }
        int i10 = iF;
        long jB1 = G1.Y.B1(j10);
        long jB2 = this.f24555w0.f24413b.b() ? G1.Y.B1(E2(this.f24555w0)) : jB1;
        Z1.D.b bVar = this.f24555w0.f24413b;
        return new D1.N.e(obj, iW0, a10, obj2, i10, jB1, jB2, bVar.f19095b, bVar.f19096c);
    }

    private D1.N.e D2(int i10, K0 k10, int i11) {
        int i12;
        Object obj;
        D1.A a10;
        Object obj2;
        int i13;
        long jE2;
        long jE3;
        D1.V.b bVar = new D1.V.b();
        if (k10.f24412a.u()) {
            i12 = i11;
            obj = null;
            a10 = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = k10.f24413b.f19094a;
            k10.f24412a.l(obj3, bVar);
            int i14 = bVar.f2994c;
            int iF = k10.f24412a.f(obj3);
            Object obj4 = k10.f24412a.r(i14, this.f3224a).f3019a;
            a10 = this.f3224a.f3021c;
            obj2 = obj3;
            i13 = iF;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (k10.f24413b.b()) {
                Z1.D.b bVar2 = k10.f24413b;
                jE2 = bVar.c(bVar2.f19095b, bVar2.f19096c);
                jE3 = E2(k10);
            } else {
                jE2 = k10.f24413b.f19098e != -1 ? E2(this.f24555w0) : bVar.f2996e + bVar.f2995d;
                jE3 = jE2;
            }
        } else if (k10.f24413b.b()) {
            jE2 = k10.f24430s;
            jE3 = E2(k10);
        } else {
            jE2 = bVar.f2996e + k10.f24430s;
            jE3 = jE2;
        }
        long jB1 = G1.Y.B1(jE2);
        long jB2 = G1.Y.B1(jE3);
        Z1.D.b bVar3 = k10.f24413b;
        return new D1.N.e(obj, i12, a10, obj2, i13, jB1, jB2, bVar3.f19095b, bVar3.f19096c);
    }

    private static long E2(K0 k10) {
        D1.V.d dVar = new D1.V.d();
        D1.V.b bVar = new D1.V.b();
        k10.f24412a.l(k10.f24413b.f19094a, bVar);
        return k10.f24414c == -9223372036854775807L ? k10.f24412a.r(bVar.f2994c, dVar).d() : bVar.o() + k10.f24414c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F2(C1845o0.e eVar) {
        boolean z10;
        long jO2;
        int i10 = this.f24495K - eVar.f25162c;
        this.f24495K = i10;
        boolean z11 = true;
        if (eVar.f25163d) {
            this.f24496L = eVar.f25164e;
            this.f24497M = true;
        }
        if (i10 == 0) {
            D1.V v10 = eVar.f25161b.f24412a;
            if (!this.f24555w0.f24412a.u() && v10.u()) {
                this.f24557x0 = -1;
                this.f24561z0 = 0L;
                this.f24559y0 = 0;
            }
            if (!v10.u()) {
                List listK = ((M0) v10).K();
                AbstractC0879a.g(listK.size() == this.f24540p.size());
                for (int i11 = 0; i11 < listK.size(); i11++) {
                    ((e) this.f24540p.get(i11)).d((D1.V) listK.get(i11));
                }
            }
            long j10 = -9223372036854775807L;
            if (this.f24497M) {
                if (eVar.f25161b.f24413b.equals(this.f24555w0.f24413b) && eVar.f25161b.f24415d == this.f24555w0.f24430s) {
                    z11 = false;
                }
                if (z11) {
                    if (v10.u() || eVar.f25161b.f24413b.b()) {
                        jO2 = eVar.f25161b.f24415d;
                    } else {
                        K0 k10 = eVar.f25161b;
                        jO2 = O2(v10, k10.f24413b, k10.f24415d);
                    }
                    j10 = jO2;
                }
                z10 = z11;
            } else {
                z10 = false;
            }
            this.f24497M = false;
            e3(eVar.f25161b, 1, z10, this.f24496L, j10, -1, false);
        }
    }

    private static K0 H2(K0 k10, int i10) {
        K0 k0H = k10.h(i10);
        return (i10 == 1 || i10 == 4) ? k0H.b(false) : k0H;
    }

    private K0 I2(K0 k10, D1.V v10, Pair pair) {
        AbstractC0879a.a(v10.u() || pair != null);
        D1.V v11 = k10.f24412a;
        long jW2 = w2(k10);
        K0 k0J = k10.j(v10);
        if (v10.u()) {
            Z1.D.b bVarL = K0.l();
            long jU0 = G1.Y.U0(this.f24561z0);
            K0 k0C = k0J.d(bVarL, jU0, jU0, jU0, 0L, Z1.n0.f19433d, this.f24512b, AbstractC1937u.F()).c(bVarL);
            k0C.f24428q = k0C.f24430s;
            return k0C;
        }
        Object obj = k0J.f24413b.f19094a;
        boolean zEquals = obj.equals(((Pair) G1.Y.l(pair)).first);
        Z1.D.b bVar = !zEquals ? new Z1.D.b(pair.first) : k0J.f24413b;
        long jLongValue = ((Long) pair.second).longValue();
        long jU1 = G1.Y.U0(jW2);
        if (!v11.u()) {
            jU1 -= v11.l(obj, this.f24538o).o();
        }
        if (!zEquals || jLongValue < jU1) {
            Z1.D.b bVar2 = bVar;
            AbstractC0879a.g(!bVar2.b());
            K0 k0C2 = k0J.d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? Z1.n0.f19433d : k0J.f24419h, !zEquals ? this.f24512b : k0J.f24420i, !zEquals ? AbstractC1937u.F() : k0J.f24421j).c(bVar2);
            k0C2.f24428q = jLongValue;
            return k0C2;
        }
        if (jLongValue != jU1) {
            Z1.D.b bVar3 = bVar;
            AbstractC0879a.g(!bVar3.b());
            long jMax = Math.max(0L, k0J.f24429r - (jLongValue - jU1));
            long j10 = k0J.f24428q;
            if (k0J.f24422k.equals(k0J.f24413b)) {
                j10 = jLongValue + jMax;
            }
            K0 k0D = k0J.d(bVar3, jLongValue, jLongValue, jLongValue, jMax, k0J.f24419h, k0J.f24420i, k0J.f24421j);
            k0D.f24428q = j10;
            return k0D;
        }
        int iF = v10.f(k0J.f24422k.f19094a);
        if (iF != -1 && v10.j(iF, this.f24538o).f2994c == v10.l(bVar.f19094a, this.f24538o).f2994c) {
            return k0J;
        }
        v10.l(bVar.f19094a, this.f24538o);
        long jC = bVar.b() ? this.f24538o.c(bVar.f19095b, bVar.f19096c) : this.f24538o.f2995d;
        Z1.D.b bVar4 = bVar;
        K0 k0C3 = k0J.d(bVar4, k0J.f24430s, k0J.f24430s, k0J.f24415d, jC - k0J.f24430s, k0J.f24419h, k0J.f24420i, k0J.f24421j).c(bVar4);
        k0C3.f24428q = jC;
        return k0C3;
    }

    private Pair J2(D1.V v10, int i10, long j10) {
        if (v10.u()) {
            this.f24557x0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f24561z0 = j10;
            this.f24559y0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= v10.t()) {
            i10 = v10.e(this.f24494J);
            j10 = v10.r(i10, this.f3224a).c();
        }
        return v10.n(this.f3224a, this.f24538o, i10, G1.Y.U0(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K2(final int i10, final int i11) {
        if (i10 == this.f24525h0.b() && i11 == this.f24525h0.a()) {
            return;
        }
        this.f24525h0 = new G1.I(i10, i11);
        this.f24534m.k(24, new C0898u.a() { // from class: androidx.media3.exoplayer.H
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((D1.N.d) obj).W(i10, i11);
            }
        });
        S2(2, 14, new G1.I(i10, i11));
    }

    private void L2() {
        K0 k10 = this.f24555w0;
        d3(k10.f24423l, k10.f24424m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2(int i10, final int i11) {
        h3();
        S2(1, 10, Integer.valueOf(i11));
        S2(2, 10, Integer.valueOf(i11));
        this.f24534m.k(21, new C0898u.a() { // from class: androidx.media3.exoplayer.M
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((D1.N.d) obj).c(i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N2(boolean z10) {
        if (this.f24547s0) {
            return;
        }
        if (!z10) {
            L2();
        } else if (this.f24555w0.f24425n == 3) {
            L2();
        }
    }

    private long O2(D1.V v10, Z1.D.b bVar, long j10) {
        v10.l(bVar.f19094a, this.f24538o);
        return j10 + this.f24538o.o();
    }

    private K0 P2(K0 k10, int i10, int i11) {
        int iY2 = y2(k10);
        long jW2 = w2(k10);
        D1.V v10 = k10.f24412a;
        int size = this.f24540p.size();
        this.f24495K++;
        Q2(i10, i11);
        D1.V vR2 = r2();
        K0 k0I2 = I2(k10, vR2, z2(v10, vR2, iY2, jW2));
        int i12 = k0I2.f24416e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iY2 >= k0I2.f24412a.t()) {
            k0I2 = H2(k0I2, 4);
        }
        this.f24532l.P0(i10, i11, this.f24502R);
        return k0I2;
    }

    private void Q2(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f24540p.remove(i12);
        }
        this.f24502R = this.f24502R.a(i10, i11);
    }

    private void R2() {
        if (this.f24515c0 != null) {
            t2(this.f24485A).m(10000).l(null).k();
            this.f24515c0.f(this.f24560z);
            this.f24515c0 = null;
        }
        TextureView textureView = this.f24519e0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f24560z) {
                AbstractC0899v.i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f24519e0.setSurfaceTextureListener(null);
            }
            this.f24519e0 = null;
        }
        SurfaceHolder surfaceHolder = this.f24513b0;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f24560z);
            this.f24513b0 = null;
        }
    }

    private void S2(int i10, int i11, Object obj) {
        for (N0 n10 : this.f24522g) {
            if (i10 == -1 || n10.d() == i10) {
                t2(n10).m(i11).l(obj).k();
            }
        }
        for (N0 n11 : this.f24524h) {
            if (n11 != null && (i10 == -1 || n11.d() == i10)) {
                t2(n11).m(i11).l(obj).k();
            }
        }
    }

    private void T2(int i10, Object obj) {
        S2(-1, i10, obj);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    private void X2(List list, int i10, long j10, boolean z10) {
        long j11;
        int i11;
        int i12;
        K0 k0H2;
        boolean z11;
        int iE = i10;
        int iY2 = y2(this.f24555w0);
        long jH0 = H0();
        this.f24495K++;
        if (!this.f24540p.isEmpty()) {
            Q2(0, this.f24540p.size());
        }
        List listK2 = k2(0, list);
        D1.V vR2 = r2();
        if (!vR2.u() && iE >= vR2.t()) {
            throw new C0742y(vR2, iE, j10);
        }
        if (!z10) {
            if (iE == -1) {
                i11 = iY2;
                j11 = jH0;
            } else {
                j11 = j10;
            }
            K0 k0I2 = I2(this.f24555w0, vR2, J2(vR2, i11, j11));
            i12 = k0I2.f24416e;
            if (i11 != -1 && i12 != 1) {
                if (!vR2.u() || i11 >= vR2.t()) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            k0H2 = H2(k0I2, i12);
            this.f24532l.q1(listK2, i11, G1.Y.U0(j11), this.f24502R);
            if (!this.f24555w0.f24413b.f19094a.equals(k0H2.f24413b.f19094a) || this.f24555w0.f24412a.u()) {
                z11 = false;
            } else {
                z11 = true;
            }
            e3(k0H2, 0, z11, 4, x2(k0H2), -1, false);
        }
        iE = vR2.e(this.f24494J);
        j11 = -9223372036854775807L;
        i11 = iE;
        K0 k0I3 = I2(this.f24555w0, vR2, J2(vR2, i11, j11));
        i12 = k0I3.f24416e;
        if (i11 != -1) {
            if (vR2.u()) {
                i12 = 4;
            } else {
                i12 = 4;
            }
        }
        k0H2 = H2(k0I3, i12);
        this.f24532l.q1(listK2, i11, G1.Y.U0(j11), this.f24502R);
        if (this.f24555w0.f24413b.f19094a.equals(k0H2.f24413b.f19094a)) {
            z11 = false;
        } else {
            z11 = false;
        }
        e3(k0H2, 0, z11, 4, x2(k0H2), -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        Z2(surface);
        this.f24511a0 = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2(Object obj) {
        Object obj2 = this.f24510Z;
        boolean z10 = (obj2 == null || obj2 == obj) ? false : true;
        boolean zK1 = this.f24532l.K1(obj, z10 ? this.f24490F : -9223372036854775807L);
        if (z10) {
            Object obj3 = this.f24510Z;
            Surface surface = this.f24511a0;
            if (obj3 == surface) {
                surface.release();
                this.f24511a0 = null;
            }
        }
        this.f24510Z = obj;
        if (zK1) {
            return;
        }
        a3(C1851s.k(new L1.E(3), 1003));
    }

    private void a3(C1851s c1851s) {
        K0 k10 = this.f24555w0;
        K0 k0C = k10.c(k10.f24413b);
        k0C.f24428q = k0C.f24430s;
        k0C.f24429r = 0L;
        K0 k0H2 = H2(k0C, 1);
        if (c1851s != null) {
            k0H2 = k0H2.f(c1851s);
        }
        this.f24495K++;
        this.f24532l.U1();
        e3(k0H2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void b3() {
        D1.N.b bVar = this.f24505U;
        D1.N.b bVarR = G1.Y.R(this.f24520f, this.f24514c);
        this.f24505U = bVarR;
        if (bVarR.equals(bVar)) {
            return;
        }
        this.f24534m.h(13, new C0898u.a() { // from class: androidx.media3.exoplayer.J
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((D1.N.d) obj).I(this.f24387a.f24505U);
            }
        });
    }

    private void c3(int i10, int i11, List list) {
        this.f24495K++;
        this.f24532l.Z1(i10, i11, list);
        for (int i12 = i10; i12 < i11; i12++) {
            e eVar = (e) this.f24540p.get(i12);
            eVar.d(new Z1.k0(eVar.a(), (D1.A) list.get(i12 - i10)));
        }
        e3(this.f24555w0.j(r2()), 0, false, 4, -9223372036854775807L, -1, false);
    }

    public static /* synthetic */ void d1(K0 k10, D1.N.d dVar) {
        dVar.E(k10.f24418g);
        dVar.f0(k10.f24418g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(boolean z10, int i10) {
        int iP2 = p2(z10);
        K0 k0A = this.f24555w0;
        if (k0A.f24423l == z10 && k0A.f24425n == iP2 && k0A.f24424m == i10) {
            return;
        }
        this.f24495K++;
        if (k0A.f24427p) {
            k0A = k0A.a();
        }
        K0 k0E = k0A.e(z10, i10, iP2);
        this.f24532l.t1(z10, i10, iP2);
        e3(k0E, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void e3(final K0 k10, final int i10, boolean z10, final int i11, long j10, int i12, boolean z11) {
        K0 k11 = this.f24555w0;
        this.f24555w0 = k10;
        boolean zEquals = k11.f24412a.equals(k10.f24412a);
        Pair pairU2 = u2(k10, k11, z10, i11, !zEquals, z11);
        boolean zBooleanValue = ((Boolean) pairU2.first).booleanValue();
        final int iIntValue = ((Integer) pairU2.second).intValue();
        final D1.A a10 = null;
        if (zBooleanValue) {
            if (!k10.f24412a.u()) {
                a10 = k10.f24412a.r(k10.f24412a.l(k10.f24413b.f19094a, this.f24538o).f2994c, this.f3224a).f3021c;
            }
            this.f24553v0 = D1.G.f2813K;
        }
        if (zBooleanValue || !k11.f24421j.equals(k10.f24421j)) {
            this.f24553v0 = this.f24553v0.a().N(k10.f24421j).J();
        }
        D1.G gN2 = n2();
        boolean zEquals2 = gN2.equals(this.f24506V);
        this.f24506V = gN2;
        boolean z12 = k11.f24423l != k10.f24423l;
        boolean z13 = k11.f24416e != k10.f24416e;
        if (z13 || z12) {
            g3();
        }
        boolean z14 = k11.f24418g;
        boolean z15 = k10.f24418g;
        boolean z16 = z14 != z15;
        if (z16) {
            f3(z15);
        }
        if (!zEquals) {
            this.f24534m.h(0, new C0898u.a() { // from class: androidx.media3.exoplayer.t
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    D1.N.d dVar = (D1.N.d) obj;
                    dVar.M(k10.f24412a, i10);
                }
            });
        }
        if (z10) {
            final D1.N.e eVarD2 = D2(i11, k11, i12);
            final D1.N.e eVarC2 = C2(j10);
            this.f24534m.h(11, new C0898u.a() { // from class: androidx.media3.exoplayer.T
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    Y.z1(i11, eVarD2, eVarC2, (D1.N.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f24534m.h(1, new C0898u.a() { // from class: androidx.media3.exoplayer.U
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).V(a10, iIntValue);
                }
            });
        }
        if (k11.f24417f != k10.f24417f) {
            this.f24534m.h(10, new C0898u.a() { // from class: androidx.media3.exoplayer.V
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).m0(k10.f24417f);
                }
            });
            if (k10.f24417f != null) {
                this.f24534m.h(10, new C0898u.a() { // from class: androidx.media3.exoplayer.W
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).P(k10.f24417f);
                    }
                });
            }
        }
        p031c2.H h10 = k11.f24420i;
        p031c2.H h11 = k10.f24420i;
        if (h10 != h11) {
            this.f24526i.i(h11.f27640e);
            this.f24534m.h(2, new C0898u.a() { // from class: androidx.media3.exoplayer.X
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).c0(k10.f24420i.f27639d);
                }
            });
        }
        if (!zEquals2) {
            final D1.G g10 = this.f24506V;
            this.f24534m.h(14, new C0898u.a() { // from class: androidx.media3.exoplayer.u
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).Y(g10);
                }
            });
        }
        if (z16) {
            this.f24534m.h(3, new C0898u.a() { // from class: androidx.media3.exoplayer.v
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    Y.d1(k10, (D1.N.d) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f24534m.h(-1, new C0898u.a() { // from class: androidx.media3.exoplayer.w
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    K0 k12 = k10;
                    ((D1.N.d) obj).q0(k12.f24423l, k12.f24416e);
                }
            });
        }
        if (z13) {
            this.f24534m.h(4, new C0898u.a() { // from class: androidx.media3.exoplayer.x
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).H(k10.f24416e);
                }
            });
        }
        if (z12 || k11.f24424m != k10.f24424m) {
            this.f24534m.h(5, new C0898u.a() { // from class: androidx.media3.exoplayer.E
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    K0 k12 = k10;
                    ((D1.N.d) obj).w0(k12.f24423l, k12.f24424m);
                }
            });
        }
        if (k11.f24425n != k10.f24425n) {
            this.f24534m.h(6, new C0898u.a() { // from class: androidx.media3.exoplayer.P
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).D(k10.f24425n);
                }
            });
        }
        if (k11.n() != k10.n()) {
            this.f24534m.h(7, new C0898u.a() { // from class: androidx.media3.exoplayer.Q
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).x0(k10.n());
                }
            });
        }
        if (!k11.f24426o.equals(k10.f24426o)) {
            this.f24534m.h(12, new C0898u.a() { // from class: androidx.media3.exoplayer.S
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).p(k10.f24426o);
                }
            });
        }
        b3();
        this.f24534m.f();
        if (k11.f24427p != k10.f24427p) {
            Iterator it = this.f24536n.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.a) it.next()).G(k10.f24427p);
            }
        }
    }

    private void f3(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g3() {
        int iC = c();
        boolean z10 = false;
        if (iC != 1) {
            if (iC == 2 || iC == 3) {
                boolean zG2 = G2();
                j1 j1Var = this.f24488D;
                if (a0() && !zG2) {
                    z10 = true;
                }
                j1Var.d(z10);
                this.f24489E.d(a0());
                return;
            }
            if (iC != 4) {
                throw new IllegalStateException();
            }
        }
        this.f24488D.d(false);
        this.f24489E.d(false);
    }

    private void h3() {
        this.f24516d.b();
        if (Thread.currentThread() != O0().getThread()) {
            String strJ = G1.Y.J("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), O0().getThread().getName());
            if (this.f24539o0) {
                throw new IllegalStateException(strJ);
            }
            AbstractC0899v.j("ExoPlayerImpl", strJ, this.f24541p0 ? null : new IllegalStateException());
            this.f24541p0 = true;
        }
    }

    private static D1.a0 j2(D1.a0 a0Var, AbstractC1939w abstractC1939w) {
        D1.a0.c cVarI = a0Var.I();
        p023b8.Y it = abstractC1939w.iterator();
        while (it.hasNext()) {
            cVarI.N(((Integer) it.next()).intValue(), true);
        }
        return cVarI.G();
    }

    private List k2(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            J0.c cVar = new J0.c((Z1.D) list.get(i11), this.f24542q);
            arrayList.add(cVar);
            this.f24540p.add(i11 + i10, new e(cVar.f24406b, cVar.f24405a));
        }
        this.f24502R = this.f24502R.g(i10, arrayList.size());
        return arrayList;
    }

    private K0 m2(K0 k10, int i10, List list) {
        D1.V v10 = k10.f24412a;
        this.f24495K++;
        List listK2 = k2(i10, list);
        D1.V vR2 = r2();
        K0 k0I2 = I2(k10, vR2, z2(v10, vR2, y2(k10), w2(k10)));
        this.f24532l.v(i10, listK2, this.f24502R);
        return k0I2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public D1.G n2() {
        D1.V vS = S();
        if (vS.u()) {
            return this.f24553v0;
        }
        return this.f24553v0.a().L(vS.r(w0(), this.f3224a).f3021c.f2672e).J();
    }

    private boolean o2(int i10, int i11, List list) {
        if (i11 - i10 != list.size()) {
            return false;
        }
        for (int i12 = i10; i12 < i11; i12++) {
            if (!((e) this.f24540p.get(i12)).f24568b.c((D1.A) list.get(i12 - i10))) {
                return false;
            }
        }
        return true;
    }

    private int p2(boolean z10) {
        if (this.f24498N) {
            return 4;
        }
        g1 g1Var = this.f24491G;
        if (g1Var == null || g1Var.b()) {
            return (this.f24555w0.f24425n != 1 || z10) ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C0733o q2(e1 e1Var) {
        return new C0733o.b(0).g(e1Var != null ? e1Var.u() : 0).f(e1Var != null ? e1Var.t() : 0).e();
    }

    private D1.V r2() {
        return new M0(this.f24540p, this.f24502R);
    }

    private List s2(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f24544r.f((D1.A) list.get(i10)));
        }
        return arrayList;
    }

    private L0 t2(L0.b bVar) {
        int iY2 = y2(this.f24555w0);
        C1845o0 c1845o0 = this.f24532l;
        D1.V v10 = this.f24555w0.f24412a;
        if (iY2 == -1) {
            iY2 = 0;
        }
        return new L0(c1845o0, bVar, v10, iY2, this.f24558y, c1845o0.Q());
    }

    private Pair u2(K0 k10, K0 k11, boolean z10, int i10, boolean z11, boolean z12) {
        D1.V v10 = k11.f24412a;
        D1.V v11 = k10.f24412a;
        if (v11.u() && v10.u()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (v11.u() != v10.u()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (v10.r(v10.l(k11.f24413b.f19094a, this.f24538o).f2994c, this.f3224a).f3019a.equals(v11.r(v11.l(k10.f24413b.f19094a, this.f24538o).f2994c, this.f3224a).f3019a)) {
            if (z10 && i10 == 0 && k11.f24413b.f19097d < k10.f24413b.f19097d) {
                return new Pair(Boolean.TRUE, 0);
            }
            return (z10 && i10 == 1 && z12) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i11));
    }

    private long w2(K0 k10) {
        if (!k10.f24413b.b()) {
            return G1.Y.B1(x2(k10));
        }
        k10.f24412a.l(k10.f24413b.f19094a, this.f24538o);
        return k10.f24414c == -9223372036854775807L ? k10.f24412a.r(y2(k10), this.f3224a).c() : this.f24538o.n() + G1.Y.B1(k10.f24414c);
    }

    private long x2(K0 k10) {
        if (k10.f24412a.u()) {
            return G1.Y.U0(this.f24561z0);
        }
        long jM = k10.f24427p ? k10.m() : k10.f24430s;
        return k10.f24413b.b() ? jM : O2(k10.f24412a, k10.f24413b, jM);
    }

    private int y2(K0 k10) {
        return k10.f24412a.u() ? this.f24557x0 : k10.f24412a.l(k10.f24413b.f19094a, this.f24538o).f2994c;
    }

    public static /* synthetic */ void z1(int i10, D1.N.e eVar, D1.N.e eVar2, D1.N.d dVar) {
        dVar.d0(i10);
        dVar.F(eVar, eVar2, i10);
    }

    private Pair z2(D1.V v10, D1.V v11, int i10, long j10) {
        if (v10.u() || v11.u()) {
            boolean z10 = !v10.u() && v11.u();
            return J2(v11, z10 ? -1 : i10, z10 ? -9223372036854775807L : j10);
        }
        Pair pairN = v10.n(this.f3224a, this.f24538o, i10, G1.Y.U0(j10));
        Object obj = ((Pair) G1.Y.l(pairN)).first;
        if (v11.f(obj) != -1) {
            return pairN;
        }
        int iA1 = C1845o0.a1(this.f3224a, this.f24538o, this.f24493I, this.f24494J, obj, v10, v11);
        return iA1 != -1 ? J2(v11, iA1, v11.r(iA1, this.f3224a).c()) : J2(v11, -1, -9223372036854775807L);
    }

    @Override // D1.N
    public void A(int i10) {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.w(i10);
        }
    }

    @Override // D1.N
    public boolean A0() {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            return e1Var.x();
        }
        return false;
    }

    public Looper A2() {
        return this.f24532l.Q();
    }

    @Override // D1.N
    public void B(int i10, int i11, List list) {
        h3();
        AbstractC0879a.a(i10 >= 0 && i11 >= i10);
        int size = this.f24540p.size();
        if (i10 > size) {
            return;
        }
        int iMin = Math.min(i11, size);
        if (o2(i10, iMin, list)) {
            c3(i10, iMin, list);
            return;
        }
        List listS2 = s2(list);
        if (this.f24540p.isEmpty()) {
            W2(listS2, this.f24557x0 == -1);
        } else {
            K0 k0P2 = P2(m2(this.f24555w0, iMin, listS2), i10, iMin);
            e3(k0P2, 0, !k0P2.f24413b.f19094a.equals(this.f24555w0.f24413b.f19094a), 4, x2(k0P2), -1, false);
        }
    }

    @Override // D1.N
    public boolean B0() {
        h3();
        return this.f24494J;
    }

    @Override // D1.N
    /* JADX INFO: renamed from: B2, reason: merged with bridge method [inline-methods] */
    public C1851s G() {
        h3();
        return this.f24555w0.f24417f;
    }

    @Override // D1.N
    public long C0() {
        h3();
        if (this.f24555w0.f24412a.u()) {
            return this.f24561z0;
        }
        K0 k10 = this.f24555w0;
        if (k10.f24422k.f19097d != k10.f24413b.f19097d) {
            return k10.f24412a.r(w0(), this.f3224a).e();
        }
        long j10 = k10.f24428q;
        if (this.f24555w0.f24422k.b()) {
            K0 k11 = this.f24555w0;
            D1.V.b bVarL = k11.f24412a.l(k11.f24422k.f19094a, this.f24538o);
            long jG = bVarL.g(this.f24555w0.f24422k.f19095b);
            j10 = jG == Long.MIN_VALUE ? bVarL.f2995d : jG;
        }
        K0 k12 = this.f24555w0;
        return G1.Y.B1(O2(k12.f24412a, k12.f24422k, j10));
    }

    @Override // D1.N
    public void D(D1.N.d dVar) {
        this.f24534m.c((D1.N.d) AbstractC0879a.e(dVar));
    }

    @Override // D1.N
    public void D0(int i10) {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.C(i10, 1);
        }
    }

    @Override // D1.N
    public void E(int i10, int i11) {
        h3();
        AbstractC0879a.a(i10 >= 0 && i11 >= i10);
        int size = this.f24540p.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        K0 k0P2 = P2(this.f24555w0, i10, iMin);
        e3(k0P2, 0, !k0P2.f24413b.f19094a.equals(this.f24555w0.f24413b.f19094a), 4, x2(k0P2), -1, false);
    }

    @Override // D1.N
    public D1.G G0() {
        h3();
        return this.f24506V;
    }

    public boolean G2() {
        h3();
        return this.f24555w0.f24427p;
    }

    @Override // D1.N
    public void H(boolean z10) {
        h3();
        d3(z10, 1);
    }

    @Override // D1.N
    public long H0() {
        h3();
        return G1.Y.B1(x2(this.f24555w0));
    }

    @Override // D1.N
    public long I0() {
        h3();
        return this.f24552v;
    }

    @Override // D1.N
    public void J(final C0720b c0720b, boolean z10) {
        h3();
        if (this.f24547s0) {
            return;
        }
        if (!Objects.equals(this.f24531k0, c0720b)) {
            this.f24531k0 = c0720b;
            S2(1, 3, c0720b);
            e1 e1Var = this.f24487C;
            if (e1Var != null) {
                e1Var.B(c0720b.c());
            }
            this.f24534m.h(20, new C0898u.a() { // from class: androidx.media3.exoplayer.N
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).X(c0720b);
                }
            });
        }
        this.f24532l.l1(this.f24531k0, z10);
        this.f24534m.f();
    }

    @Override // D1.N
    public void K(int i10) {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.r(i10);
        }
    }

    @Override // D1.N
    public D1.e0 L() {
        h3();
        return this.f24555w0.f24420i.f27639d;
    }

    @Override // D1.N
    public F1.e N() {
        h3();
        return this.f24537n0;
    }

    @Override // D1.N
    public void O(D1.N.d dVar) {
        h3();
        this.f24534m.j((D1.N.d) AbstractC0879a.e(dVar));
    }

    @Override // D1.N
    public Looper O0() {
        return this.f24548t;
    }

    @Override // D1.N
    public int P() {
        h3();
        if (o()) {
            return this.f24555w0.f24413b.f19095b;
        }
        return -1;
    }

    @Override // D1.N
    public void Q(boolean z10) {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.A(z10, 1);
        }
    }

    @Override // D1.N
    public int R() {
        h3();
        return this.f24555w0.f24425n;
    }

    @Override // D1.N
    public D1.V S() {
        h3();
        return this.f24555w0.f24412a;
    }

    @Override // D1.N
    public void T() {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.w(1);
        }
    }

    @Override // D1.N
    public D1.a0 U() {
        h3();
        D1.a0 a0VarC = this.f24526i.c();
        return this.f24498N ? a0VarC.I().M(this.f24499O).G() : a0VarC;
    }

    public void U2(List list) {
        h3();
        W2(list, true);
    }

    public void V2(List list, int i10, long j10) {
        h3();
        X2(list, i10, j10, false);
    }

    @Override // D1.N
    public int W() {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            return e1Var.v();
        }
        return 0;
    }

    @Override // D1.AbstractC0725g
    protected void W0(int i10, long j10, int i11, boolean z10) {
        h3();
        if (i10 == -1) {
            return;
        }
        AbstractC0879a.a(i10 >= 0);
        D1.V v10 = this.f24555w0.f24412a;
        if (v10.u() || i10 < v10.t()) {
            this.f24546s.K();
            this.f24495K++;
            if (o()) {
                AbstractC0899v.i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                C1845o0.e eVar = new C1845o0.e(this.f24555w0);
                eVar.b(1);
                this.f24530k.a(eVar);
                return;
            }
            K0 k0H2 = this.f24555w0;
            int i12 = k0H2.f24416e;
            if (i12 == 3 || (i12 == 4 && !v10.u())) {
                k0H2 = H2(this.f24555w0, 2);
            }
            int iW0 = w0();
            K0 k0I2 = I2(k0H2, v10, J2(v10, i10, j10));
            this.f24532l.c1(v10, i10, G1.Y.U0(j10));
            e3(k0I2, 0, true, 1, x2(k0I2), iW0, z10);
        }
    }

    public void W2(List list, boolean z10) {
        h3();
        X2(list, -1, -9223372036854775807L, z10);
    }

    @Override // D1.N
    public D1.N.b Z() {
        h3();
        return this.f24505U;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void a() {
        AbstractC0899v.g("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + G1.Y.f6144e + "] [" + D1.F.b() + "]");
        h3();
        this.f24486B.d(false);
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.z();
        }
        this.f24488D.d(false);
        this.f24489E.d(false);
        g1 g1Var = this.f24491G;
        if (g1Var != null) {
            g1Var.disable();
        }
        if (!this.f24532l.L0()) {
            this.f24534m.k(10, new C0898u.a() { // from class: androidx.media3.exoplayer.z
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).P(C1851s.k(new L1.E(1), 1003));
                }
            });
        }
        this.f24534m.i();
        this.f24528j.f(null);
        this.f24550u.c(this.f24546s);
        K0 k10 = this.f24555w0;
        if (k10.f24427p) {
            this.f24555w0 = k10.a();
        }
        K0 k0H2 = H2(this.f24555w0, 1);
        this.f24555w0 = k0H2;
        K0 k0C = k0H2.c(k0H2.f24413b);
        this.f24555w0 = k0C;
        k0C.f24428q = k0C.f24430s;
        this.f24555w0.f24429r = 0L;
        this.f24546s.a();
        R2();
        Surface surface = this.f24511a0;
        if (surface != null) {
            surface.release();
            this.f24511a0 = null;
        }
        if (this.f24545r0) {
            android.support.v4.media.session.b.a(AbstractC0879a.e(null));
            throw null;
        }
        this.f24537n0 = F1.e.f5048d;
        this.f24547s0 = true;
    }

    @Override // D1.N
    public boolean a0() {
        h3();
        return this.f24555w0.f24423l;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void b(Z1.D d10) {
        h3();
        U2(Collections.singletonList(d10));
    }

    @Override // D1.N
    public void b0(final boolean z10) {
        h3();
        if (this.f24494J != z10) {
            this.f24494J = z10;
            this.f24532l.F1(z10);
            this.f24534m.h(9, new C0898u.a() { // from class: androidx.media3.exoplayer.L
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).L(z10);
                }
            });
            b3();
            this.f24534m.f();
        }
    }

    @Override // D1.N
    public int c() {
        h3();
        return this.f24555w0.f24416e;
    }

    @Override // D1.N
    public long c0() {
        h3();
        return this.f24556x;
    }

    @Override // D1.N
    public boolean d() {
        h3();
        return this.f24555w0.f24418g;
    }

    @Override // D1.N
    public D1.M e() {
        h3();
        return this.f24555w0.f24426o;
    }

    @Override // D1.N
    public int e0() {
        h3();
        if (this.f24555w0.f24412a.u()) {
            return this.f24559y0;
        }
        K0 k10 = this.f24555w0;
        return k10.f24412a.f(k10.f24413b.f19094a);
    }

    @Override // D1.N
    public void f(D1.M m10) {
        h3();
        if (m10 == null) {
            m10 = D1.M.f2939d;
        }
        if (this.f24555w0.f24426o.equals(m10)) {
            return;
        }
        K0 k0G = this.f24555w0.g(m10);
        this.f24495K++;
        this.f24532l.v1(m10);
        e3(k0G, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // D1.N
    public D1.i0 f0() {
        h3();
        return this.f24551u0;
    }

    @Override // D1.N
    public void g() {
        h3();
        K0 k10 = this.f24555w0;
        if (k10.f24416e != 1) {
            return;
        }
        K0 k0F = k10.f(null);
        K0 k0H2 = H2(k0F, k0F.f24412a.u() ? 4 : 2);
        this.f24495K++;
        this.f24532l.J0();
        e3(k0H2, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // D1.N
    public float g0() {
        h3();
        return this.f24533l0;
    }

    @Override // D1.N
    public long getDuration() {
        h3();
        if (!o()) {
            return d0();
        }
        K0 k10 = this.f24555w0;
        Z1.D.b bVar = k10.f24413b;
        k10.f24412a.l(bVar.f19094a, this.f24538o);
        return G1.Y.B1(this.f24538o.c(bVar.f19095b, bVar.f19096c));
    }

    @Override // D1.N
    public C0720b h0() {
        h3();
        return this.f24531k0;
    }

    public void h2(InterfaceC0981b interfaceC0981b) {
        this.f24546s.T((InterfaceC0981b) AbstractC0879a.e(interfaceC0981b));
    }

    @Override // D1.N
    public C0733o i0() {
        h3();
        return this.f24549t0;
    }

    public void i2(ExoPlayer.a aVar) {
        this.f24536n.add(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        h3();
        return this.f24498N;
    }

    @Override // D1.N
    public void j(final int i10) {
        h3();
        if (this.f24493I != i10) {
            this.f24493I = i10;
            this.f24532l.y1(i10);
            this.f24534m.h(8, new C0898u.a() { // from class: androidx.media3.exoplayer.A
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).w(i10);
                }
            });
            b3();
            this.f24534m.f();
        }
    }

    @Override // D1.N
    public void j0(int i10, int i11) {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.C(i10, i11);
        }
    }

    @Override // D1.N
    public int k() {
        h3();
        return this.f24493I;
    }

    @Override // D1.N
    public int l0() {
        h3();
        if (o()) {
            return this.f24555w0.f24413b.f19096c;
        }
        return -1;
    }

    public void l2(int i10, List list) {
        h3();
        AbstractC0879a.a(i10 >= 0);
        int iMin = Math.min(i10, this.f24540p.size());
        if (this.f24540p.isEmpty()) {
            W2(list, this.f24557x0 == -1);
        } else {
            e3(m2(this.f24555w0, iMin, list), 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    @Override // D1.N
    public void m(float f10) {
        h3();
        final float fQ = G1.Y.q(f10, 0.0f, 1.0f);
        if (this.f24533l0 == fQ) {
            return;
        }
        this.f24533l0 = fQ;
        this.f24532l.M1(fQ);
        this.f24534m.k(22, new C0898u.a() { // from class: androidx.media3.exoplayer.y
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((D1.N.d) obj).k0(fQ);
            }
        });
    }

    @Override // D1.N
    public void m0(List list, int i10, long j10) {
        h3();
        V2(s2(list), i10, j10);
    }

    @Override // D1.N
    public void n(Surface surface) {
        h3();
        R2();
        Z2(surface);
        int i10 = surface == null ? 0 : -1;
        K2(i10, i10);
    }

    @Override // D1.N
    public boolean o() {
        h3();
        return this.f24555w0.f24413b.b();
    }

    @Override // D1.N
    public long o0() {
        h3();
        return this.f24554w;
    }

    @Override // D1.N
    public void p(D1.G g10) {
        h3();
        AbstractC0879a.e(g10);
        if (g10.equals(this.f24507W)) {
            return;
        }
        this.f24507W = g10;
        this.f24534m.k(15, new C0898u.a() { // from class: androidx.media3.exoplayer.K
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((D1.N.d) obj).g0(this.f24410a.f24507W);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int p0() {
        h3();
        return ((Integer) this.f24492H.d()).intValue();
    }

    @Override // D1.N
    public long q() {
        h3();
        return G1.Y.B1(this.f24555w0.f24429r);
    }

    @Override // D1.N
    public long q0() {
        h3();
        return w2(this.f24555w0);
    }

    @Override // D1.N
    public void r(boolean z10, int i10) {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.A(z10, i10);
        }
    }

    @Override // D1.N
    public void r0(int i10, List list) {
        h3();
        l2(i10, s2(list));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        h3();
        S2(4, 15, imageOutput);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z10) {
        D1.a0 a0VarG;
        h3();
        if (z10 == this.f24498N) {
            return;
        }
        this.f24498N = z10;
        if (!this.f24500P.f8475a.isEmpty() && this.f24526i.h()) {
            D1.a0 a0VarC = this.f24526i.c();
            if (z10) {
                this.f24499O = a0VarC.f3120E;
                a0VarG = j2(a0VarC, this.f24500P.f8475a);
            } else {
                a0VarG = a0VarC.I().M(this.f24499O).G();
                this.f24499O = null;
            }
            if (!a0VarG.equals(a0VarC)) {
                this.f24526i.m(a0VarG);
            }
        }
        this.f24532l.A1(z10);
        L2();
    }

    @Override // D1.N
    public void stop() {
        h3();
        a3(null);
        this.f24537n0 = new F1.e(AbstractC1937u.F(), this.f24555w0.f24430s);
    }

    @Override // D1.N
    public long t0() {
        h3();
        if (!o()) {
            return C0();
        }
        K0 k10 = this.f24555w0;
        return k10.f24422k.equals(k10.f24413b) ? G1.Y.B1(this.f24555w0.f24428q) : getDuration();
    }

    @Override // D1.N
    public D1.G u0() {
        h3();
        return this.f24507W;
    }

    public InterfaceC0887i v2() {
        return this.f24558y;
    }

    @Override // D1.N
    public void w(List list, boolean z10) {
        h3();
        W2(s2(list), z10);
    }

    @Override // D1.N
    public int w0() {
        h3();
        int iY2 = y2(this.f24555w0);
        if (iY2 == -1) {
            return 0;
        }
        return iY2;
    }

    @Override // D1.N
    public void x(final D1.a0 a0Var) {
        D1.a0 a0VarJ2;
        h3();
        if (this.f24526i.h()) {
            D1.a0 a0VarU = U();
            if (this.f24498N) {
                this.f24499O = a0Var.f3120E;
                a0VarJ2 = j2(a0Var, this.f24500P.f8475a);
            } else {
                a0VarJ2 = a0Var;
            }
            if (!a0VarJ2.equals(this.f24526i.c())) {
                this.f24526i.m(a0VarJ2);
            }
            if (a0VarU.equals(a0Var)) {
                return;
            }
            this.f24534m.k(19, new C0898u.a() { // from class: androidx.media3.exoplayer.O
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).b0(a0Var);
                }
            });
        }
    }

    @Override // D1.N
    public void y() {
        h3();
        e1 e1Var = this.f24487C;
        if (e1Var != null) {
            e1Var.r(1);
        }
    }

    @Override // D1.N
    public void y0(int i10, int i11, int i12) {
        h3();
        AbstractC0879a.a(i10 >= 0 && i10 <= i11 && i12 >= 0);
        int size = this.f24540p.size();
        int iMin = Math.min(i11, size);
        int iMin2 = Math.min(i12, size - (iMin - i10));
        if (i10 >= size || i10 == iMin || i10 == iMin2) {
            return;
        }
        D1.V vS = S();
        this.f24495K++;
        G1.Y.T0(this.f24540p, i10, iMin, iMin2);
        this.f24502R = this.f24502R.h(i10, iMin, iMin2);
        D1.V vR2 = r2();
        K0 k10 = this.f24555w0;
        K0 k0I2 = I2(k10, vR2, z2(vS, vR2, y2(k10), w2(this.f24555w0)));
        this.f24532l.E0(i10, iMin, iMin2, this.f24502R);
        e3(k0I2, 0, false, 5, -9223372036854775807L, -1, false);
    }
}
