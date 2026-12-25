package R2;

import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.InterfaceC0885g;
import G1.InterfaceC0891m;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class A implements D1.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D1.V.d f14077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f14079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final c f14080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Handler f14081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f14082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f14084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final b f14085i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f14086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T6 f14087b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private InterfaceC0885g f14091f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f14092g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f14088c = Bundle.EMPTY;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f14089d = new C0205a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Looper f14090e = G1.Y.b0();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f14093h = 100;

        /* JADX INFO: renamed from: R2.A$a$a, reason: collision with other inner class name */
        class C0205a implements c {
            C0205a() {
            }
        }

        public a(Context context, T6 t10) {
            this.f14086a = (Context) AbstractC0879a.e(context);
            this.f14087b = (T6) AbstractC0879a.e(t10);
        }

        public com.google.common.util.concurrent.o b() {
            final D d10 = new D(this.f14090e);
            if (this.f14087b.j() && this.f14091f == null) {
                this.f14091f = new C1261a(new I1.j(this.f14086a));
            }
            final A a10 = new A(this.f14086a, this.f14087b, this.f14088c, this.f14089d, this.f14090e, d10, this.f14091f, this.f14092g, this.f14093h);
            G1.Y.f1(new Handler(this.f14090e), new Runnable() { // from class: R2.z
                @Override // java.lang.Runnable
                public final void run() {
                    d10.M(a10);
                }
            });
            return d10;
        }

        public a c(Looper looper) {
            this.f14090e = (Looper) AbstractC0879a.e(looper);
            return this;
        }

        public a d(Bundle bundle) {
            this.f14088c = new Bundle((Bundle) AbstractC0879a.e(bundle));
            return this;
        }

        public a e(c cVar) {
            this.f14089d = (c) AbstractC0879a.e(cVar);
            return this;
        }
    }

    interface b {
        void a();

        void b();
    }

    interface d {
        void A(int i10);

        boolean A0();

        void B(int i10, int i11, List list);

        boolean B0();

        void C(int i10);

        long C0();

        void D(D1.N.d dVar);

        void D0(int i10);

        void E(int i10, int i11);

        void E0();

        void F();

        void F0();

        D1.L G();

        D1.G G0();

        void H(boolean z10);

        long H0();

        void I();

        long I0();

        void J(C0720b c0720b, boolean z10);

        void J0(D1.A a10, long j10);

        void K(int i10);

        P6 K0();

        D1.e0 L();

        com.google.common.util.concurrent.o L0(O6 o10, Bundle bundle);

        boolean M();

        Bundle M0();

        F1.e N();

        void O(D1.N.d dVar);

        int P();

        void Q(boolean z10);

        int R();

        D1.V S();

        void T();

        D1.a0 U();

        void V();

        int W();

        long X();

        void Y(int i10, long j10);

        D1.N.b Z();

        void a();

        boolean a0();

        void b();

        void b0(boolean z10);

        int c();

        long c0();

        boolean d();

        long d0();

        D1.M e();

        int e0();

        void f(D1.M m10);

        D1.i0 f0();

        void g();

        float g0();

        long getDuration();

        void h(float f10);

        C0720b h0();

        void i();

        C0733o i0();

        void j(int i10);

        void j0(int i10, int i11);

        int k();

        boolean k0();

        void l(long j10);

        int l0();

        void m(float f10);

        void m0(List list, int i10, long j10);

        void n(Surface surface);

        void n0(int i10);

        boolean o();

        long o0();

        void p(D1.G g10);

        boolean p0();

        void pause();

        long q();

        long q0();

        void r(boolean z10, int i10);

        void r0(int i10, List list);

        void s();

        void s0(D1.A a10, boolean z10);

        void stop();

        int t();

        long t0();

        void u();

        D1.G u0();

        void v();

        boolean v0();

        void w(List list, boolean z10);

        int w0();

        void x(D1.a0 a0Var);

        void x0(int i10, int i11);

        void y();

        void y0(int i10, int i11, int i12);

        void z(int i10, D1.A a10);

        void z0(List list);
    }

    A(Context context, T6 t10, Bundle bundle, c cVar, Looper looper, b bVar, InterfaceC0885g interfaceC0885g, int i10, long j10) {
        AbstractC0879a.f(context, "context must not be null");
        AbstractC0879a.f(t10, "token must not be null");
        AbstractC0899v.g("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + G1.Y.f6144e + "]");
        this.f14077a = new D1.V.d();
        this.f14082f = -9223372036854775807L;
        this.f14080d = cVar;
        this.f14081e = new Handler(looper);
        this.f14085i = bVar;
        this.f14084h = i10;
        d dVarT0 = T0(context, t10, bundle, looper, interfaceC0885g, j10);
        this.f14079c = dVarT0;
        dVarT0.b();
    }

    public static /* synthetic */ void R0(A a10, c cVar) {
        a10.getClass();
        cVar.i0(a10);
    }

    private static com.google.common.util.concurrent.o S0() {
        return com.google.common.util.concurrent.i.d(new S6(-100));
    }

    public static void b1(Future future) {
        if (future.cancel(false)) {
            return;
        }
        try {
            ((A) com.google.common.util.concurrent.i.b(future)).a();
        } catch (CancellationException | ExecutionException e10) {
            AbstractC0899v.j("MediaController", "MediaController future failed (so we couldn't release it)", e10);
        }
    }

    private void e1() {
        AbstractC0879a.h(Looper.myLooper() == O0(), "MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
    }

    @Override // D1.N
    public final void A(int i10) {
        e1();
        if (Y0()) {
            this.f14079c.A(i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // D1.N
    public final boolean A0() {
        e1();
        if (Y0()) {
            return this.f14079c.A0();
        }
        return false;
    }

    @Override // D1.N
    public final void B(int i10, int i11, List list) {
        e1();
        if (Y0()) {
            this.f14079c.B(i10, i11, list);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // D1.N
    public final boolean B0() {
        e1();
        return Y0() && this.f14079c.B0();
    }

    @Override // D1.N
    public final void C(int i10) {
        e1();
        if (Y0()) {
            this.f14079c.C(i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // D1.N
    public final long C0() {
        e1();
        if (Y0()) {
            return this.f14079c.C0();
        }
        return 0L;
    }

    @Override // D1.N
    public final void D(D1.N.d dVar) {
        AbstractC0879a.f(dVar, "listener must not be null");
        this.f14079c.D(dVar);
    }

    @Override // D1.N
    public final void D0(int i10) {
        e1();
        if (Y0()) {
            this.f14079c.D0(i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // D1.N
    public final void E(int i10, int i11) {
        e1();
        if (Y0()) {
            this.f14079c.E(i10, i11);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // D1.N
    public final void E0() {
        e1();
        if (Y0()) {
            this.f14079c.E0();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // D1.N
    public final void F() {
        e1();
        if (Y0()) {
            this.f14079c.F();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // D1.N
    public final void F0() {
        e1();
        if (Y0()) {
            this.f14079c.F0();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // D1.N
    public final D1.L G() {
        e1();
        if (Y0()) {
            return this.f14079c.G();
        }
        return null;
    }

    @Override // D1.N
    public final D1.G G0() {
        e1();
        return Y0() ? this.f14079c.G0() : D1.G.f2813K;
    }

    @Override // D1.N
    public final void H(boolean z10) {
        e1();
        if (Y0()) {
            this.f14079c.H(z10);
        }
    }

    @Override // D1.N
    public final long H0() {
        e1();
        if (Y0()) {
            return this.f14079c.H0();
        }
        return 0L;
    }

    @Override // D1.N
    public final void I() {
        e1();
        if (Y0()) {
            this.f14079c.I();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // D1.N
    public final long I0() {
        e1();
        if (Y0()) {
            return this.f14079c.I0();
        }
        return 0L;
    }

    @Override // D1.N
    public final void J(C0720b c0720b, boolean z10) {
        e1();
        if (Y0()) {
            this.f14079c.J(c0720b, z10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // D1.N
    public final void J0(D1.A a10, long j10) {
        e1();
        AbstractC0879a.f(a10, "mediaItems must not be null");
        if (Y0()) {
            this.f14079c.J0(a10, j10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // D1.N
    public final void K(int i10) {
        e1();
        if (Y0()) {
            this.f14079c.K(i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // D1.N
    public final D1.A K0() {
        D1.V vS = S();
        if (vS.u()) {
            return null;
        }
        return vS.r(w0(), this.f14077a).f3021c;
    }

    @Override // D1.N
    public final D1.e0 L() {
        e1();
        return Y0() ? this.f14079c.L() : D1.e0.f3209b;
    }

    @Override // D1.N
    public final boolean L0() {
        return false;
    }

    @Override // D1.N
    public final boolean M() {
        e1();
        return Y0() && this.f14079c.M();
    }

    @Override // D1.N
    public final boolean M0(int i10) {
        return Z().c(i10);
    }

    @Override // D1.N
    public final F1.e N() {
        e1();
        return Y0() ? this.f14079c.N() : F1.e.f5048d;
    }

    @Override // D1.N
    public final boolean N0() {
        e1();
        D1.V vS = S();
        return !vS.u() && vS.r(w0(), this.f14077a).f3027i;
    }

    @Override // D1.N
    public final void O(D1.N.d dVar) {
        e1();
        AbstractC0879a.f(dVar, "listener must not be null");
        this.f14079c.O(dVar);
    }

    @Override // D1.N
    public final Looper O0() {
        return this.f14081e.getLooper();
    }

    @Override // D1.N
    public final int P() {
        e1();
        if (Y0()) {
            return this.f14079c.P();
        }
        return -1;
    }

    @Override // D1.N
    public final boolean P0() {
        e1();
        D1.V vS = S();
        return !vS.u() && vS.r(w0(), this.f14077a).f3026h;
    }

    @Override // D1.N
    public final void Q(boolean z10) {
        e1();
        if (Y0()) {
            this.f14079c.Q(z10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // D1.N
    public final boolean Q0() {
        e1();
        D1.V vS = S();
        return !vS.u() && vS.r(w0(), this.f14077a).g();
    }

    @Override // D1.N
    public final int R() {
        e1();
        if (Y0()) {
            return this.f14079c.R();
        }
        return 0;
    }

    @Override // D1.N
    public final D1.V S() {
        e1();
        return Y0() ? this.f14079c.S() : D1.V.f2983a;
    }

    @Override // D1.N
    public final void T() {
        e1();
        if (Y0()) {
            this.f14079c.T();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    d T0(Context context, T6 t10, Bundle bundle, Looper looper, InterfaceC0885g interfaceC0885g, long j10) {
        return t10.j() ? new C1439w2(context, this, t10, bundle, looper, (InterfaceC0885g) AbstractC0879a.e(interfaceC0885g), j10) : new N1(context, this, t10, bundle, looper);
    }

    @Override // D1.N
    public final D1.a0 U() {
        e1();
        return !Y0() ? D1.a0.f3080F : this.f14079c.U();
    }

    public final P6 U0() {
        e1();
        return !Y0() ? P6.f14661b : this.f14079c.K0();
    }

    @Override // D1.N
    public final void V() {
        e1();
        if (Y0()) {
            this.f14079c.V();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekToNext().");
        }
    }

    Bundle V0() {
        return this.f14079c.M0();
    }

    @Override // D1.N
    public final int W() {
        e1();
        if (Y0()) {
            return this.f14079c.W();
        }
        return 0;
    }

    int W0() {
        return this.f14084h;
    }

    @Override // D1.N
    public final long X() {
        e1();
        if (Y0()) {
            return this.f14079c.X();
        }
        return -9223372036854775807L;
    }

    final long X0() {
        return this.f14082f;
    }

    @Override // D1.N
    public final void Y(int i10, long j10) {
        e1();
        if (Y0()) {
            this.f14079c.Y(i10, j10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    public final boolean Y0() {
        return this.f14079c.p0();
    }

    @Override // D1.N
    public final D1.N.b Z() {
        e1();
        return !Y0() ? D1.N.b.f2945b : this.f14079c.Z();
    }

    final void Z0() {
        AbstractC0879a.g(Looper.myLooper() == O0());
        AbstractC0879a.g(!this.f14083g);
        this.f14083g = true;
        this.f14085i.b();
    }

    public final void a() {
        e1();
        if (this.f14078b) {
            return;
        }
        AbstractC0899v.g("MediaController", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + G1.Y.f6144e + "] [" + D1.F.b() + "]");
        this.f14078b = true;
        this.f14081e.removeCallbacksAndMessages(null);
        try {
            this.f14079c.a();
        } catch (Exception e10) {
            AbstractC0899v.c("MediaController", "Exception while releasing impl", e10);
        }
        if (this.f14083g) {
            a1(new InterfaceC0891m() { // from class: R2.y
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    A.R0(this.f15369a, (A.c) obj);
                }
            });
        } else {
            this.f14083g = true;
            this.f14085i.a();
        }
    }

    @Override // D1.N
    public final boolean a0() {
        e1();
        return Y0() && this.f14079c.a0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a1(InterfaceC0891m interfaceC0891m) {
        AbstractC0879a.g(Looper.myLooper() == O0());
        interfaceC0891m.accept(this.f14080d);
    }

    @Override // D1.N
    public final void b0(boolean z10) {
        e1();
        if (Y0()) {
            this.f14079c.b0(z10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // D1.N
    public final int c() {
        e1();
        if (Y0()) {
            return this.f14079c.c();
        }
        return 1;
    }

    @Override // D1.N
    public final long c0() {
        e1();
        if (Y0()) {
            return this.f14079c.c0();
        }
        return 0L;
    }

    final void c1(Runnable runnable) {
        G1.Y.f1(this.f14081e, runnable);
    }

    @Override // D1.N
    public final boolean d() {
        e1();
        return Y0() && this.f14079c.d();
    }

    @Override // D1.N
    public final long d0() {
        e1();
        if (Y0()) {
            return this.f14079c.d0();
        }
        return -9223372036854775807L;
    }

    public final com.google.common.util.concurrent.o d1(O6 o10, Bundle bundle) {
        e1();
        AbstractC0879a.f(o10, "command must not be null");
        AbstractC0879a.b(o10.f14646a == 0, "command must be a custom command");
        return Y0() ? this.f14079c.L0(o10, bundle) : S0();
    }

    @Override // D1.N
    public final D1.M e() {
        e1();
        return Y0() ? this.f14079c.e() : D1.M.f2939d;
    }

    @Override // D1.N
    public final int e0() {
        e1();
        if (Y0()) {
            return this.f14079c.e0();
        }
        return -1;
    }

    @Override // D1.N
    public final void f(D1.M m10) {
        e1();
        AbstractC0879a.f(m10, "playbackParameters must not be null");
        if (Y0()) {
            this.f14079c.f(m10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // D1.N
    public final D1.i0 f0() {
        e1();
        return Y0() ? this.f14079c.f0() : D1.i0.f3228e;
    }

    @Override // D1.N
    public final void g() {
        e1();
        if (Y0()) {
            this.f14079c.g();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // D1.N
    public final float g0() {
        e1();
        if (Y0()) {
            return this.f14079c.g0();
        }
        return 1.0f;
    }

    @Override // D1.N
    public final long getDuration() {
        e1();
        if (Y0()) {
            return this.f14079c.getDuration();
        }
        return -9223372036854775807L;
    }

    @Override // D1.N
    public final void h(float f10) {
        e1();
        if (Y0()) {
            this.f14079c.h(f10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // D1.N
    public final C0720b h0() {
        e1();
        return !Y0() ? C0720b.f3188h : this.f14079c.h0();
    }

    @Override // D1.N
    public final void i() {
        e1();
        if (Y0()) {
            this.f14079c.i();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring play().");
        }
    }

    @Override // D1.N
    public final C0733o i0() {
        e1();
        return !Y0() ? C0733o.f3263e : this.f14079c.i0();
    }

    @Override // D1.N
    public final void j(int i10) {
        e1();
        if (Y0()) {
            this.f14079c.j(i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // D1.N
    public final void j0(int i10, int i11) {
        e1();
        if (Y0()) {
            this.f14079c.j0(i10, i11);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // D1.N
    public final int k() {
        e1();
        if (Y0()) {
            return this.f14079c.k();
        }
        return 0;
    }

    @Override // D1.N
    public final boolean k0() {
        e1();
        return Y0() && this.f14079c.k0();
    }

    @Override // D1.N
    public final void l(long j10) {
        e1();
        if (Y0()) {
            this.f14079c.l(j10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // D1.N
    public final int l0() {
        e1();
        if (Y0()) {
            return this.f14079c.l0();
        }
        return -1;
    }

    @Override // D1.N
    public final void m(float f10) {
        e1();
        AbstractC0879a.b(f10 >= 0.0f && f10 <= 1.0f, "volume must be between 0 and 1");
        if (Y0()) {
            this.f14079c.m(f10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // D1.N
    public final void m0(List list, int i10, long j10) {
        e1();
        AbstractC0879a.f(list, "mediaItems must not be null");
        for (int i11 = 0; i11 < list.size(); i11++) {
            AbstractC0879a.b(list.get(i11) != null, "items must not contain null, index=" + i11);
        }
        if (Y0()) {
            this.f14079c.m0(list, i10, j10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // D1.N
    public final void n(Surface surface) {
        e1();
        if (Y0()) {
            this.f14079c.n(surface);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // D1.N
    public final void n0(int i10) {
        e1();
        if (Y0()) {
            this.f14079c.n0(i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // D1.N
    public final boolean o() {
        e1();
        return Y0() && this.f14079c.o();
    }

    @Override // D1.N
    public final long o0() {
        e1();
        if (Y0()) {
            return this.f14079c.o0();
        }
        return 0L;
    }

    @Override // D1.N
    public final void p(D1.G g10) {
        e1();
        AbstractC0879a.f(g10, "playlistMetadata must not be null");
        if (Y0()) {
            this.f14079c.p(g10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // D1.N
    public final void pause() {
        e1();
        if (Y0()) {
            this.f14079c.pause();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring pause().");
        }
    }

    @Override // D1.N
    public final long q() {
        e1();
        if (Y0()) {
            return this.f14079c.q();
        }
        return 0L;
    }

    @Override // D1.N
    public final long q0() {
        e1();
        if (Y0()) {
            return this.f14079c.q0();
        }
        return 0L;
    }

    @Override // D1.N
    public final void r(boolean z10, int i10) {
        e1();
        if (Y0()) {
            this.f14079c.r(z10, i10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // D1.N
    public final void r0(int i10, List list) {
        e1();
        if (Y0()) {
            this.f14079c.r0(i10, list);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // D1.N
    public final void s() {
        e1();
        if (Y0()) {
            this.f14079c.s();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // D1.N
    public final void s0(D1.A a10, boolean z10) {
        e1();
        AbstractC0879a.f(a10, "mediaItems must not be null");
        if (Y0()) {
            this.f14079c.s0(a10, z10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // D1.N
    public final void stop() {
        e1();
        if (Y0()) {
            this.f14079c.stop();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring stop().");
        }
    }

    @Override // D1.N
    public final int t() {
        e1();
        if (Y0()) {
            return this.f14079c.t();
        }
        return 0;
    }

    @Override // D1.N
    public final long t0() {
        e1();
        if (Y0()) {
            return this.f14079c.t0();
        }
        return 0L;
    }

    @Override // D1.N
    public final void u() {
        e1();
        if (Y0()) {
            this.f14079c.u();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    @Override // D1.N
    public final D1.G u0() {
        e1();
        return Y0() ? this.f14079c.u0() : D1.G.f2813K;
    }

    @Override // D1.N
    public final void v() {
        e1();
        if (Y0()) {
            this.f14079c.v();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // D1.N
    public final boolean v0() {
        e1();
        return Y0() && this.f14079c.v0();
    }

    @Override // D1.N
    public final void w(List list, boolean z10) {
        e1();
        AbstractC0879a.f(list, "mediaItems must not be null");
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC0879a.b(list.get(i10) != null, "items must not contain null, index=" + i10);
        }
        if (Y0()) {
            this.f14079c.w(list, z10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // D1.N
    public final int w0() {
        e1();
        if (Y0()) {
            return this.f14079c.w0();
        }
        return -1;
    }

    @Override // D1.N
    public final void x(D1.a0 a0Var) {
        e1();
        if (!Y0()) {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        this.f14079c.x(a0Var);
    }

    @Override // D1.N
    public final void x0(int i10, int i11) {
        e1();
        if (Y0()) {
            this.f14079c.x0(i10, i11);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // D1.N
    public final void y() {
        e1();
        if (Y0()) {
            this.f14079c.y();
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // D1.N
    public final void y0(int i10, int i11, int i12) {
        e1();
        if (Y0()) {
            this.f14079c.y0(i10, i11, i12);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // D1.N
    public final void z(int i10, D1.A a10) {
        e1();
        if (Y0()) {
            this.f14079c.z(i10, a10);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // D1.N
    public final void z0(List list) {
        e1();
        if (Y0()) {
            this.f14079c.z0(list);
        } else {
            AbstractC0899v.i("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    public interface c {
        default com.google.common.util.concurrent.o R(A a10, List list) {
            return com.google.common.util.concurrent.i.d(new S6(-6));
        }

        default com.google.common.util.concurrent.o j0(A a10, O6 o10, Bundle bundle) {
            return com.google.common.util.concurrent.i.d(new S6(-6));
        }

        default void i0(A a10) {
        }

        default void G(A a10, PendingIntent pendingIntent) {
        }

        default void J(A a10, P6 p10) {
        }

        default void N(A a10, Q6 q10) {
        }

        default void U(A a10, List list) {
        }

        default void h0(A a10, List list) {
        }

        default void l0(A a10, Bundle bundle) {
        }
    }
}
