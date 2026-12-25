package R2;

import D1.BinderC0727i;
import D1.C0719a;
import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import G1.AbstractC0886h;
import G1.AbstractC0899v;
import G1.C0898u;
import G1.InterfaceC0887i;
import G1.InterfaceC0891m;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;
import p225q.C2857b;

/* JADX INFO: loaded from: classes.dex */
class N1 implements A.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Surface f14578A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private SurfaceHolder f14579B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private TextureView f14580C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private r f14582E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private MediaController f14583F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f14584G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f14585H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private H6 f14586I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Bundle f14587J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f14588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final N6 f14589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final S2 f14590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f14591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final T6 f14592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f14593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final IBinder.DeathRecipient f14594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f14595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0898u f14596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f14597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C2857b f14598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f14599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private T6 f14600m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f14601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14602o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PendingIntent f14604q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private D1.N.b f14611x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private D1.N.b f14612y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private D1.N.b f14613z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private H6 f14603p = H6.f14301F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private G1.I f14581D = G1.I.f6114c;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private P6 f14610w = P6.f14661b;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AbstractC1937u f14605r = AbstractC1937u.F();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractC1937u f14606s = AbstractC1937u.F();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AbstractC1937u f14607t = AbstractC1937u.F();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AbstractC1937u f14608u = AbstractC1937u.F();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AbstractC1938v f14609v = AbstractC1938v.l();

    /* JADX INFO: Access modifiers changed from: private */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f14614a;

        public b(Looper looper) {
            this.f14614a = new Handler(looper, new Handler.Callback() { // from class: R2.O1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f14634q.c(message);
                }
            });
        }

        private void b() {
            try {
                N1.this.f14582E.Z1(N1.this.f14590c);
            } catch (RemoteException unused) {
                AbstractC0899v.i("MCImplBase", "Error in sending flushCommandQueue");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c(Message message) {
            if (message.what == 1) {
                b();
            }
            return true;
        }

        public void d() {
            if (this.f14614a.hasMessages(1)) {
                b();
            }
            this.f14614a.removeCallbacksAndMessages(null);
        }

        public void e() {
            if (N1.this.f14582E == null || this.f14614a.hasMessages(1)) {
                return;
            }
            this.f14614a.sendEmptyMessage(1);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14617b;

        public c(int i10, long j10) {
            this.f14616a = i10;
            this.f14617b = j10;
        }

        static /* synthetic */ int a(c cVar) {
            return cVar.f14616a;
        }

        static /* synthetic */ long b(c cVar) {
            return cVar.f14617b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface d {
        void a(r rVar, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f14618a;

        public e(Bundle bundle) {
            this.f14618a = bundle;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            A aR3 = N1.this.r3();
            A aR4 = N1.this.r3();
            Objects.requireNonNull(aR4);
            aR3.c1(new E(aR4));
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            A aR3;
            E e10;
            try {
                try {
                    if (N1.this.f14592e.e().equals(componentName.getPackageName())) {
                        InterfaceC1404s interfaceC1404sT = InterfaceC1404s.a.t(iBinder);
                        if (interfaceC1404sT != null) {
                            interfaceC1404sT.K1(N1.this.f14590c, new C1317h(N1.this.p3().getPackageName(), Process.myPid(), this.f14618a, N1.this.f14588a.W0()).b());
                            return;
                        } else {
                            AbstractC0899v.d("MCImplBase", "Service interface is missing.");
                            aR3 = N1.this.r3();
                            A aR4 = N1.this.r3();
                            Objects.requireNonNull(aR4);
                            e10 = new E(aR4);
                        }
                    } else {
                        AbstractC0899v.d("MCImplBase", "Expected connection to " + N1.this.f14592e.e() + " but is connected to " + componentName);
                        aR3 = N1.this.r3();
                        A aR5 = N1.this.r3();
                        Objects.requireNonNull(aR5);
                        e10 = new E(aR5);
                    }
                } catch (RemoteException unused) {
                    AbstractC0899v.i("MCImplBase", "Service " + componentName + " has died prematurely");
                    aR3 = N1.this.r3();
                    A aR6 = N1.this.r3();
                    Objects.requireNonNull(aR6);
                    e10 = new E(aR6);
                }
                aR3.c1(e10);
            } catch (Throwable th) {
                A aR7 = N1.this.r3();
                A aR8 = N1.this.r3();
                Objects.requireNonNull(aR8);
                aR7.c1(new E(aR8));
                throw th;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            A aR3 = N1.this.r3();
            A aR4 = N1.this.r3();
            Objects.requireNonNull(aR4);
            aR3.c1(new E(aR4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public N1(Context context, A a10, T6 t10, Bundle bundle, Looper looper) {
        D1.N.b bVar = D1.N.b.f2945b;
        this.f14611x = bVar;
        this.f14612y = bVar;
        this.f14613z = f3(bVar, bVar);
        this.f14596i = new C0898u(looper, InterfaceC0887i.f6170a, new C0898u.b() { // from class: R2.n0
            @Override // G1.C0898u.b
            public final void a(Object obj, D1.r rVar) {
                ((D1.N.d) obj).p0(this.f15179a.r3(), new D1.N.c(rVar));
            }
        });
        this.f14599l = new Handler(looper);
        this.f14588a = a10;
        AbstractC0879a.f(context, "context must not be null");
        AbstractC0879a.f(t10, "token must not be null");
        this.f14591d = context;
        this.f14589b = new N6();
        this.f14590c = new S2(this);
        this.f14598k = new C2857b();
        this.f14592e = t10;
        this.f14593f = bundle;
        this.f14594g = new IBinder.DeathRecipient() { // from class: R2.y0
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                N1.i1(this.f15370a);
            }
        };
        this.f14595h = new f();
        this.f14587J = Bundle.EMPTY;
        this.f14601n = t10.h() != 0 ? new e(bundle) : null;
        this.f14597j = new b(looper);
        this.f14584G = -9223372036854775807L;
        this.f14585H = -9223372036854775807L;
    }

    private boolean A3(int i10) {
        if (this.f14613z.c(i10)) {
            return true;
        }
        AbstractC0899v.i("MCImplBase", "Controller isn't allowed to call command= " + i10);
        return false;
    }

    private static H6 C3(H6 h10, int i10, List list, long j10, long j11) {
        int size;
        D1.V v10 = h10.f14348j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < v10.t(); i12++) {
            arrayList.add(v10.r(i12, new D1.V.d()));
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            arrayList.add(i13 + i10, i3((D1.A) list.get(i13)));
        }
        W3(v10, arrayList, arrayList2);
        D1.V vG3 = g3(arrayList, arrayList2);
        if (h10.f14348j.u()) {
            size = 0;
        } else {
            int size2 = h10.f14341c.f14715a.f2960c;
            if (size2 >= i10) {
                size2 += list.size();
            }
            i11 = size2;
            size = h10.f14341c.f14715a.f2963f;
            if (size >= i10) {
                size += list.size();
            }
        }
        return F3(h10, vG3, i11, size, j10, j11, 5);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x0106  */
    private static H6 D3(H6 h10, int i10, int i11, boolean z10, long j10, long j11) {
        int i12;
        D1.V v10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        H6 h6F3;
        D1.V v11 = h10.f14348j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i19 = 0; i19 < v11.t(); i19++) {
            if (i19 < i10 || i19 >= i11) {
                arrayList.add(v11.r(i19, new D1.V.d()));
            }
        }
        W3(v11, arrayList, arrayList2);
        D1.V vG3 = g3(arrayList, arrayList2);
        int iS3 = 0;
        int iQ3 = q3(h10);
        int i20 = h10.f14341c.f14715a.f2963f;
        D1.V.d dVar = new D1.V.d();
        boolean z11 = iQ3 >= i10 && iQ3 < i11;
        if (vG3.u()) {
            i12 = iQ3;
            v10 = v11;
            i13 = i10;
            i14 = i11;
            i16 = -1;
        } else {
            if (!z11) {
                i12 = iQ3;
                v10 = v11;
                i13 = i10;
                i14 = i11;
                if (i12 >= i14) {
                    i17 = i12 - (i14 - i13);
                    iS3 = s3(v10, i20, i13, i14);
                } else {
                    i15 = i20;
                    i16 = i12;
                }
                if (z11) {
                    i18 = 4;
                    h6F3 = F3(h10, vG3, i16, i15, j10, j11, 4);
                } else if (i16 == -1) {
                    h6F3 = G3(h10, vG3, R6.f14703k, R6.f14704l, 4);
                    i18 = 4;
                } else if (z10) {
                    i18 = 4;
                    h6F3 = F3(h10, vG3, i16, i15, j10, j11, 4);
                } else {
                    i18 = 4;
                    D1.V.d dVarR = vG3.r(i16, new D1.V.d());
                    long jC = dVarR.c();
                    long jE = dVarR.e();
                    D1.N.e eVar = new D1.N.e(null, i16, dVarR.f3021c, null, i15, jC, jC, -1, -1);
                    h6F3 = G3(h10, vG3, eVar, new R6(eVar, false, SystemClock.elapsedRealtime(), jE, jC, G6.c(jC, jE), 0L, -9223372036854775807L, jE, jC), 4);
                }
                int i21 = h6F3.f14363y;
                return i21 != 1 ? h6F3 : h6F3;
            }
            int iD4 = d4(h10.f14346h, h10.f14347i, iQ3, v11, i10, i11);
            i12 = iQ3;
            v10 = v11;
            i13 = i10;
            i14 = i11;
            if (iD4 == -1) {
                iD4 = vG3.e(h10.f14347i);
            } else if (iD4 >= i14) {
                iD4 -= i14 - i13;
            }
            i17 = iD4;
            iS3 = vG3.r(i17, dVar).f3032n;
            i16 = i17;
        }
        i15 = iS3;
        if (z11) {
            i18 = 4;
            h6F3 = F3(h10, vG3, i16, i15, j10, j11, 4);
        } else if (i16 == -1) {
            h6F3 = G3(h10, vG3, R6.f14703k, R6.f14704l, 4);
            i18 = 4;
        } else if (z10) {
            i18 = 4;
            h6F3 = F3(h10, vG3, i16, i15, j10, j11, 4);
        } else {
            i18 = 4;
            D1.V.d dVarR2 = vG3.r(i16, new D1.V.d());
            long jC2 = dVarR2.c();
            long jE2 = dVarR2.e();
            D1.N.e eVar2 = new D1.N.e(null, i16, dVarR2.f3021c, null, i15, jC2, jC2, -1, -1);
            h6F3 = G3(h10, vG3, eVar2, new R6(eVar2, false, SystemClock.elapsedRealtime(), jE2, jC2, G6.c(jC2, jE2), 0L, -9223372036854775807L, jE2, jC2), 4);
        }
        int i22 = h6F3.f14363y;
        return i22 != 1 ? h6F3 : h6F3;
    }

    public static /* synthetic */ void E1(N1 n10, List list, int i10, int i11, r rVar, int i12) {
        n10.getClass();
        BinderC0727i binderC0727i = new BinderC0727i(AbstractC0886h.i(list, new O()));
        if (((T6) AbstractC0879a.e(n10.f14600m)).d() >= 2) {
            rVar.v0(n10.f14590c, i12, i10, i11, binderC0727i);
        } else {
            rVar.I0(n10.f14590c, i12, i11, binderC0727i);
            rVar.k0(n10.f14590c, i12, i10, i11);
        }
    }

    private H6 E3(H6 h10, D1.V v10, c cVar) {
        int i10 = h10.f14341c.f14715a.f2963f;
        int i11 = cVar.f14616a;
        D1.V.b bVar = new D1.V.b();
        v10.j(i10, bVar);
        D1.V.b bVar2 = new D1.V.b();
        v10.j(i11, bVar2);
        boolean z10 = i10 != i11;
        long j10 = cVar.f14617b;
        long jU0 = G1.Y.U0(H0()) - bVar.o();
        if (!z10 && j10 == jU0) {
            return h10;
        }
        AbstractC0879a.g(h10.f14341c.f14715a.f2966i == -1);
        D1.N.e eVar = new D1.N.e(null, bVar.f2994c, h10.f14341c.f14715a.f2961d, null, i10, G1.Y.B1(bVar.f2996e + jU0), G1.Y.B1(bVar.f2996e + jU0), -1, -1);
        v10.j(i11, bVar2);
        D1.V.d dVar = new D1.V.d();
        v10.r(bVar2.f2994c, dVar);
        long jB1 = G1.Y.B1(bVar2.f2996e + j10);
        D1.N.e eVar2 = new D1.N.e(null, bVar2.f2994c, dVar.f3021c, null, i11, jB1, jB1, -1, -1);
        H6 h6O = h10.o(eVar, eVar2, 1);
        if (z10 || j10 < jU0) {
            return h6O.s(new R6(eVar2, false, SystemClock.elapsedRealtime(), dVar.e(), jB1, G6.c(jB1, dVar.e()), 0L, -9223372036854775807L, -9223372036854775807L, jB1));
        }
        long jMax = Math.max(0L, G1.Y.U0(h6O.f14341c.f14721g) - (j10 - jU0));
        long jB2 = G1.Y.B1(bVar2.f2996e + j10 + jMax);
        return h6O.s(new R6(eVar2, false, SystemClock.elapsedRealtime(), dVar.e(), jB2, G6.c(jB2, dVar.e()), G1.Y.B1(jMax), -9223372036854775807L, -9223372036854775807L, jB2));
    }

    public static /* synthetic */ void F2(final N1 n10, int i10) {
        n10.f14598k.remove(Integer.valueOf(i10));
        T6 t10 = n10.f14600m;
        if (t10 == null || t10.d() >= 5 || !n10.f14598k.isEmpty()) {
            return;
        }
        n10.f14599l.postDelayed(new Runnable() { // from class: R2.z1
            @Override // java.lang.Runnable
            public final void run() {
                N1.S0(this.f15385q);
            }
        }, 500L);
    }

    private static H6 F3(H6 h10, D1.V v10, int i10, int i11, long j10, long j11, int i12) {
        D1.A a10 = v10.r(i10, new D1.V.d()).f3021c;
        D1.N.e eVar = h10.f14341c.f14715a;
        D1.N.e eVar2 = new D1.N.e(null, i10, a10, null, i11, j10, j11, eVar.f2966i, eVar.f2967j);
        boolean z10 = h10.f14341c.f14716b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        R6 r10 = h10.f14341c;
        return G3(h10, v10, eVar2, new R6(eVar2, z10, jElapsedRealtime, r10.f14718d, r10.f14719e, r10.f14720f, r10.f14721g, r10.f14722h, r10.f14723i, r10.f14724j), i12);
    }

    public static /* synthetic */ void G1(N1 n10, boolean z10, boolean z11, int i10, A.c cVar) {
        com.google.common.util.concurrent.o oVar = (com.google.common.util.concurrent.o) AbstractC0879a.f(cVar.R(n10.r3(), n10.f14608u), "MediaController.Listener#onSetCustomLayout() must not return null");
        if (z10) {
            cVar.h0(n10.r3(), n10.f14608u);
        }
        if (z11) {
            cVar.U(n10.r3(), n10.f14607t);
        }
        n10.h4(i10, oVar);
    }

    private static H6 G3(H6 h10, D1.V v10, D1.N.e eVar, R6 r10, int i10) {
        return new H6.b(h10).B(v10).o(h10.f14341c.f14715a).n(eVar).z(r10).h(i10).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H3(final int i10, final int i11) {
        if (this.f14581D.b() == i10 && this.f14581D.a() == i11) {
            return;
        }
        this.f14581D = new G1.I(i10, i11);
        this.f14596i.k(24, new C0898u.a() { // from class: R2.l1
            @Override // G1.C0898u.a
            public final void c(Object obj) {
                ((D1.N.d) obj).W(i10, i11);
            }
        });
    }

    private void I3(int i10, int i11, int i12) {
        int i13;
        int i14;
        D1.V v10 = this.f14603p.f14348j;
        int iT = v10.t();
        int iMin = Math.min(i11, iT);
        int i15 = iMin - i10;
        int iMin2 = Math.min(i12, iT - i15);
        if (i10 >= iT || i10 == iMin || i10 == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < iT; i16++) {
            arrayList.add(v10.r(i16, new D1.V.d()));
        }
        G1.Y.T0(arrayList, i10, iMin, iMin2);
        W3(v10, arrayList, arrayList2);
        D1.V vG3 = g3(arrayList, arrayList2);
        if (vG3.u()) {
            return;
        }
        int iW0 = w0();
        if (iW0 >= i10 && iW0 < iMin) {
            i14 = (iW0 - i10) + iMin2;
        } else {
            if (iMin > iW0 || iMin2 <= iW0) {
                if (iMin <= iW0 || iMin2 > iW0) {
                    i13 = iW0;
                } else {
                    i14 = iW0 + i15;
                }
                D1.V.d dVar = new D1.V.d();
                l4(F3(this.f14603p, vG3, i13, vG3.r(i13, dVar).f3032n + (this.f14603p.f14341c.f14715a.f2963f - v10.r(iW0, dVar).f3032n), H0(), q0(), 5), 0, null, null, null);
            }
            i14 = iW0 - i15;
        }
        i13 = i14;
        D1.V.d dVar2 = new D1.V.d();
        l4(F3(this.f14603p, vG3, i13, vG3.r(i13, dVar2).f3032n + (this.f14603p.f14341c.f14715a.f2963f - v10.r(iW0, dVar2).f3032n), H0(), q0(), 5), 0, null, null, null);
    }

    private void K3(H6 h10, final H6 h11, final Integer num, final Integer num2, final Integer num3, final Integer num4) {
        if (num != null) {
            this.f14596i.h(0, new C0898u.a() { // from class: R2.e0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).M(h11.f14348j, num.intValue());
                }
            });
        }
        if (num3 != null) {
            this.f14596i.h(11, new C0898u.a() { // from class: R2.q0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    H6 h12 = h11;
                    ((D1.N.d) obj).F(h12.f14342d, h12.f14343e, num3.intValue());
                }
            });
        }
        final D1.A aC = h11.C();
        if (num4 != null) {
            this.f14596i.h(1, new C0898u.a() { // from class: R2.z0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).V(aC, num4.intValue());
                }
            });
        }
        D1.L l10 = h10.f14339a;
        final D1.L l11 = h11.f14339a;
        if (l10 != l11 && (l10 == null || !l10.c(l11))) {
            this.f14596i.h(10, new C0898u.a() { // from class: R2.A0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).m0(l11);
                }
            });
            if (l11 != null) {
                this.f14596i.h(10, new C0898u.a() { // from class: R2.B0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).P(l11);
                    }
                });
            }
        }
        if (!h10.f14337D.equals(h11.f14337D)) {
            this.f14596i.h(2, new C0898u.a() { // from class: R2.C0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).c0(h11.f14337D);
                }
            });
        }
        if (!h10.f14364z.equals(h11.f14364z)) {
            this.f14596i.h(14, new C0898u.a() { // from class: R2.D0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).Y(h11.f14364z);
                }
            });
        }
        if (h10.f14361w != h11.f14361w) {
            this.f14596i.h(3, new C0898u.a() { // from class: R2.E0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).f0(h11.f14361w);
                }
            });
        }
        if (h10.f14363y != h11.f14363y) {
            this.f14596i.h(4, new C0898u.a() { // from class: R2.F0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).H(h11.f14363y);
                }
            });
        }
        if (num2 != null) {
            this.f14596i.h(5, new C0898u.a() { // from class: R2.G0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).w0(h11.f14358t, num2.intValue());
                }
            });
        }
        if (h10.f14362x != h11.f14362x) {
            this.f14596i.h(6, new C0898u.a() { // from class: R2.f0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).D(h11.f14362x);
                }
            });
        }
        if (h10.f14360v != h11.f14360v) {
            this.f14596i.h(7, new C0898u.a() { // from class: R2.g0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).x0(h11.f14360v);
                }
            });
        }
        if (!h10.f14345g.equals(h11.f14345g)) {
            this.f14596i.h(12, new C0898u.a() { // from class: R2.h0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).p(h11.f14345g);
                }
            });
        }
        if (h10.f14346h != h11.f14346h) {
            this.f14596i.h(8, new C0898u.a() { // from class: R2.i0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).w(h11.f14346h);
                }
            });
        }
        if (h10.f14347i != h11.f14347i) {
            this.f14596i.h(9, new C0898u.a() { // from class: R2.j0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).L(h11.f14347i);
                }
            });
        }
        if (!h10.f14351m.equals(h11.f14351m)) {
            this.f14596i.h(15, new C0898u.a() { // from class: R2.k0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).g0(h11.f14351m);
                }
            });
        }
        if (h10.f14352n != h11.f14352n) {
            this.f14596i.h(22, new C0898u.a() { // from class: R2.l0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).k0(h11.f14352n);
                }
            });
        }
        if (!h10.f14353o.equals(h11.f14353o)) {
            this.f14596i.h(20, new C0898u.a() { // from class: R2.m0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).X(h11.f14353o);
                }
            });
        }
        if (!h10.f14354p.f5051a.equals(h11.f14354p.f5051a)) {
            this.f14596i.h(27, new C0898u.a() { // from class: R2.o0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).n(h11.f14354p.f5051a);
                }
            });
            this.f14596i.h(27, new C0898u.a() { // from class: R2.p0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).m(h11.f14354p);
                }
            });
        }
        if (!h10.f14355q.equals(h11.f14355q)) {
            this.f14596i.h(29, new C0898u.a() { // from class: R2.r0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).a0(h11.f14355q);
                }
            });
        }
        if (h10.f14356r != h11.f14356r || h10.f14357s != h11.f14357s) {
            this.f14596i.h(30, new C0898u.a() { // from class: R2.s0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    H6 h12 = h11;
                    ((D1.N.d) obj).O(h12.f14356r, h12.f14357s);
                }
            });
        }
        if (!h10.f14350l.equals(h11.f14350l)) {
            this.f14596i.h(25, new C0898u.a() { // from class: R2.t0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).b(h11.f14350l);
                }
            });
        }
        if (h10.f14334A != h11.f14334A) {
            this.f14596i.h(16, new C0898u.a() { // from class: R2.u0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).Q(h11.f14334A);
                }
            });
        }
        if (h10.f14335B != h11.f14335B) {
            this.f14596i.h(17, new C0898u.a() { // from class: R2.v0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).s0(h11.f14335B);
                }
            });
        }
        if (h10.f14336C != h11.f14336C) {
            this.f14596i.h(18, new C0898u.a() { // from class: R2.w0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).v0(h11.f14336C);
                }
            });
        }
        if (!h10.f14338E.equals(h11.f14338E)) {
            this.f14596i.h(19, new C0898u.a() { // from class: R2.x0
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).b0(h11.f14338E);
                }
            });
        }
        this.f14596i.f();
    }

    public static /* synthetic */ void N0(N1 n10, int i10, D1.A a10, r rVar, int i11) {
        if (((T6) AbstractC0879a.e(n10.f14600m)).d() >= 2) {
            rVar.Q0(n10.f14590c, i11, i10, a10.g());
        } else {
            rVar.f0(n10.f14590c, i11, i10 + 1, a10.g());
            rVar.u0(n10.f14590c, i11, i10);
        }
    }

    public static /* synthetic */ void S0(N1 n10) {
        H6 h10 = n10.f14586I;
        if (h10 != null) {
            n10.R3(h10, H6.c.f14396c);
        }
    }

    private static void W3(D1.V v10, List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            D1.V.d dVar = (D1.V.d) list.get(i10);
            int i11 = dVar.f3032n;
            int i12 = dVar.f3033o;
            if (i11 == -1 || i12 == -1) {
                dVar.f3032n = list2.size();
                dVar.f3033o = list2.size();
                list2.add(h3(i10));
            } else {
                dVar.f3032n = list2.size();
                dVar.f3033o = list2.size() + (i12 - i11);
                while (i11 <= i12) {
                    list2.add(w3(v10, i11, i10));
                    i11++;
                }
            }
        }
    }

    private void X3(int i10, int i11) {
        int iT = this.f14603p.f14348j.t();
        int iMin = Math.min(i11, iT);
        if (i10 >= iT || i10 == iMin || iT == 0) {
            return;
        }
        boolean z10 = w0() >= i10 && w0() < iMin;
        H6 h6D3 = D3(this.f14603p, i10, iMin, false, H0(), q0());
        int i12 = this.f14603p.f14341c.f14715a.f2960c;
        l4(h6D3, 0, null, z10 ? 4 : null, i12 >= i10 && i12 < iMin ? 3 : null);
    }

    private void Y3(int i10, int i11, List list) {
        int iT = this.f14603p.f14348j.t();
        if (i10 > iT) {
            return;
        }
        if (this.f14603p.f14348j.u()) {
            j4(list, -1, -9223372036854775807L, false);
            return;
        }
        int iMin = Math.min(i11, iT);
        H6 h6D3 = D3(C3(this.f14603p, iMin, list, H0(), q0()), i10, iMin, true, H0(), q0());
        int i12 = this.f14603p.f14341c.f14715a.f2960c;
        boolean z10 = i12 >= i10 && i12 < iMin;
        l4(h6D3, 0, null, z10 ? 4 : null, z10 ? 3 : null);
    }

    private boolean Z3() {
        int i10 = Build.VERSION.SDK_INT >= 29 ? 4097 : 1;
        Intent intent = new Intent("androidx.media3.session.MediaSessionService");
        intent.setClassName(this.f14592e.e(), this.f14592e.g());
        try {
            if (this.f14591d.bindService(intent, this.f14601n, i10)) {
                return true;
            }
            AbstractC0899v.i("MCImplBase", "bind to " + this.f14592e + " failed");
            return false;
        } catch (SecurityException e10) {
            AbstractC0899v.j("MCImplBase", "bind to " + this.f14592e + " not allowed", e10);
            return false;
        }
    }

    private boolean a4(Bundle bundle) {
        try {
            r.a.t((IBinder) AbstractC0879a.i(this.f14592e.a())).E(this.f14590c, this.f14589b.c(), new C1317h(this.f14591d.getPackageName(), Process.myPid(), bundle, this.f14588a.W0()).b());
            return true;
        } catch (RemoteException e10) {
            AbstractC0899v.j("MCImplBase", "Failed to call connection request.", e10);
            return false;
        }
    }

    private static AbstractC1937u b4(List list, List list2, Bundle bundle, P6 p10, D1.N.b bVar) {
        if (!list2.isEmpty()) {
            return C1269b.d(list2, p10, bVar);
        }
        boolean z10 = false;
        boolean z11 = (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bVar.d(6, 7)) ? false : true;
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT") && !bVar.d(8, 9)) {
            z10 = true;
        }
        return C1269b.f(list, z11, z10);
    }

    private void c3(int i10, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f14603p.f14348j.u()) {
            j4(list, -1, -9223372036854775807L, false);
        } else {
            l4(C3(this.f14603p, Math.min(i10, this.f14603p.f14348j.t()), list, H0(), q0()), 0, null, null, this.f14603p.f14348j.u() ? 3 : null);
        }
    }

    private static AbstractC1937u c4(List list, List list2, P6 p10, D1.N.b bVar, Bundle bundle) {
        if (list.isEmpty()) {
            list = C1269b.i(list2, bVar, bundle);
        }
        return C1269b.d(list, p10, bVar);
    }

    private void d3() {
        TextureView textureView = this.f14580C;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.f14580C = null;
        }
        SurfaceHolder surfaceHolder = this.f14579B;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f14595h);
            this.f14579B = null;
        }
        if (this.f14578A != null) {
            this.f14578A = null;
        }
    }

    private static int d4(int i10, boolean z10, int i11, D1.V v10, int i12, int i13) {
        int iT = v10.t();
        for (int i14 = 0; i14 < iT && (i11 = v10.i(i11, i10, z10)) != -1; i14++) {
            if (i11 < i12 || i11 >= i13) {
                return i11;
            }
        }
        return -1;
    }

    private static int e3(int i10) {
        if (i10 == 1) {
            return 0;
        }
        return i10;
    }

    private void e4(int i10, long j10) {
        int i11;
        int i12;
        H6 h6E3;
        D1.V v10 = this.f14603p.f14348j;
        if ((v10.u() || i10 < v10.t()) && !o()) {
            int i13 = c() == 1 ? 1 : 2;
            H6 h10 = this.f14603p;
            H6 h6L = h10.l(i13, h10.f14339a);
            c cVarU3 = u3(v10, i10, j10);
            if (cVarU3 == null) {
                i11 = 1;
                i12 = 2;
                D1.N.e eVar = new D1.N.e(null, i10, null, null, i10, j10 == -9223372036854775807L ? 0L : j10, j10 == -9223372036854775807L ? 0L : j10, -1, -1);
                H6 h11 = this.f14603p;
                D1.V v11 = h11.f14348j;
                boolean z10 = this.f14603p.f14341c.f14716b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                R6 r10 = this.f14603p.f14341c;
                h6E3 = G3(h11, v11, eVar, new R6(eVar, z10, jElapsedRealtime, r10.f14718d, j10 == -9223372036854775807L ? 0L : j10, 0, 0L, r10.f14722h, r10.f14723i, j10 == -9223372036854775807L ? 0L : j10), 1);
            } else {
                i11 = 1;
                i12 = 2;
                h6E3 = E3(h6L, v10, cVarU3);
            }
            int i14 = (this.f14603p.f14348j.u() || h6E3.f14341c.f14715a.f2960c == this.f14603p.f14341c.f14715a.f2960c) ? 0 : i11;
            if (i14 == 0 && h6E3.f14341c.f14715a.f2964g == this.f14603p.f14341c.f14715a.f2964g) {
                return;
            }
            l4(h6E3, null, null, Integer.valueOf(i11), i14 != 0 ? Integer.valueOf(i12) : null);
        }
    }

    private static D1.N.b f3(D1.N.b bVar, D1.N.b bVar2) {
        D1.N.b bVarF = G6.f(bVar, bVar2);
        return bVarF.c(32) ? bVarF : bVarF.b().a(32).f();
    }

    private void f4(long j10) {
        long jH0 = H0() + j10;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jH0 = Math.min(jH0, duration);
        }
        e4(w0(), Math.max(jH0, 0L));
    }

    private static D1.V g3(List list, List list2) {
        return new D1.V.c(new AbstractC1937u.a().j(list).k(), new AbstractC1937u.a().j(list2).k(), G6.d(list.size()));
    }

    private void g4(int i10, S6 s10) {
        r rVar = this.f14582E;
        if (rVar == null) {
            return;
        }
        try {
            rVar.M0(this.f14590c, i10, s10.b());
        } catch (RemoteException unused) {
            AbstractC0899v.i("MCImplBase", "Error in sending");
        }
    }

    private static D1.V.b h3(int i10) {
        return new D1.V.b().u(null, null, i10, -9223372036854775807L, 0L, C0719a.f3046g, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h4(final int i10, final com.google.common.util.concurrent.o oVar) {
        oVar.l(new Runnable() { // from class: R2.Q
            @Override // java.lang.Runnable
            public final void run() {
                N1.v2(this.f14665q, oVar, i10);
            }
        }, com.google.common.util.concurrent.r.a());
    }

    public static /* synthetic */ void i1(N1 n10) {
        A aR3 = n10.r3();
        A aR4 = n10.r3();
        Objects.requireNonNull(aR4);
        aR3.c1(new E(aR4));
    }

    private static D1.V.d i3(D1.A a10) {
        return new D1.V.d().h(0, a10, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
    }

    private com.google.common.util.concurrent.o j3(r rVar, d dVar, boolean z10) {
        if (rVar == null) {
            return com.google.common.util.concurrent.i.d(new S6(-4));
        }
        N6.a aVarA = this.f14589b.a(new S6(1));
        int iK = aVarA.K();
        if (z10) {
            if (this.f14598k.isEmpty()) {
                this.f14586I = this.f14603p;
            }
            this.f14598k.add(Integer.valueOf(iK));
        }
        try {
            dVar.a(rVar, iK);
            return aVarA;
        } catch (RemoteException e10) {
            AbstractC0899v.j("MCImplBase", "Cannot connect to the service or the session is gone", e10);
            this.f14598k.remove(Integer.valueOf(iK));
            this.f14589b.e(iK, new S6(-100));
            return aVarA;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r26v0 ??, still in use, count: 1, list:
          (r26v0 ?? I:D1.N$e) from 0x0133: CONSTRUCTOR (r25v0 ?? I:R2.R6) = 
          (r26v0 ?? I:D1.N$e)
          (r27v0 ?? I:boolean)
          (r28v0 ?? I:long)
          (r30v0 ?? I:long)
          (r32v0 ?? I:long)
          (r34v0 ?? I:int)
          (r35v0 ?? I:long)
          (r37v0 ?? I:long)
          (r39v0 ?? I:long)
          (r41v0 ?? I:long)
         A[MD:(D1.N$e, boolean, long, long, long, int, long, long, long, long):void (m)] (LINE:308) call: R2.R6.<init>(D1.N$e, boolean, long, long, long, int, long, long, long, long):void type: CONSTRUCTOR
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private void j4(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r26v0 ??, still in use, count: 1, list:
          (r26v0 ?? I:D1.N$e) from 0x0133: CONSTRUCTOR (r25v0 ?? I:R2.R6) = 
          (r26v0 ?? I:D1.N$e)
          (r27v0 ?? I:boolean)
          (r28v0 ?? I:long)
          (r30v0 ?? I:long)
          (r32v0 ?? I:long)
          (r34v0 ?? I:int)
          (r35v0 ?? I:long)
          (r37v0 ?? I:long)
          (r39v0 ?? I:long)
          (r41v0 ?? I:long)
         A[MD:(D1.N$e, boolean, long, long, long, int, long, long, long, long):void (m)] (LINE:308) call: R2.R6.<init>(D1.N$e, boolean, long, long, long, int, long, long, long, long):void type: CONSTRUCTOR
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r44v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    public static /* synthetic */ void k1(N1 n10, Bundle bundle, boolean z10, boolean z11, A.c cVar) {
        cVar.l0(n10.r3(), bundle);
        if (z10) {
            cVar.h0(n10.r3(), n10.f14608u);
        }
        if (z11) {
            cVar.U(n10.r3(), n10.f14607t);
        }
    }

    private void k3(d dVar) {
        this.f14597j.e();
        j3(this.f14582E, dVar, true);
    }

    private void k4(boolean z10, int i10) {
        int iR = R();
        if (iR == 1) {
            iR = 0;
        }
        H6 h10 = this.f14603p;
        if (h10.f14358t == z10 && h10.f14362x == iR) {
            return;
        }
        this.f14584G = G6.e(h10, this.f14584G, this.f14585H, r3().X0());
        this.f14585H = SystemClock.elapsedRealtime();
        l4(this.f14603p.j(z10, i10, iR), null, Integer.valueOf(i10), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(d dVar) {
        this.f14597j.e();
        com.google.common.util.concurrent.o oVarJ3 = j3(this.f14582E, dVar, true);
        try {
            AbstractC1412t.f0(oVarJ3, 3000L);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        } catch (TimeoutException e11) {
            if (oVarJ3 instanceof N6.a) {
                int iK = ((N6.a) oVarJ3).K();
                this.f14598k.remove(Integer.valueOf(iK));
                this.f14589b.e(iK, new S6(-1));
            }
            AbstractC0899v.j("MCImplBase", "Synchronous command takes too long on the session side.", e11);
        }
    }

    private void l4(H6 h10, Integer num, Integer num2, Integer num3, Integer num4) {
        H6 h11 = this.f14603p;
        this.f14603p = h10;
        K3(h11, h10, num, num2, num3, num4);
    }

    private com.google.common.util.concurrent.o m3(O6 o10, d dVar) {
        return n3(0, o10, dVar);
    }

    private void m4(R6 r10) {
        if (this.f14598k.isEmpty()) {
            R6 r11 = this.f14603p.f14341c;
            if (r11.f14717c >= r10.f14717c || !G6.b(r10, r11)) {
                return;
            }
            this.f14603p = this.f14603p.s(r10);
        }
    }

    public static /* synthetic */ void n2(N1 n10, boolean z10, boolean z11, int i10, A.c cVar) {
        com.google.common.util.concurrent.o oVar = (com.google.common.util.concurrent.o) AbstractC0879a.f(cVar.R(n10.r3(), n10.f14608u), "MediaController.Listener#onSetCustomLayout() must not return null");
        if (z10) {
            cVar.h0(n10.r3(), n10.f14608u);
        }
        if (z11) {
            cVar.U(n10.r3(), n10.f14607t);
        }
        n10.h4(i10, oVar);
    }

    private com.google.common.util.concurrent.o n3(int i10, O6 o10, d dVar) {
        return j3(o10 != null ? z3(o10) : y3(i10), dVar, false);
    }

    private static int q3(H6 h10) {
        int i10 = h10.f14341c.f14715a.f2960c;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    private static int s3(D1.V v10, int i10, int i11, int i12) {
        if (i10 == -1) {
            return i10;
        }
        while (i11 < i12) {
            D1.V.d dVar = new D1.V.d();
            v10.r(i11, dVar);
            i10 -= (dVar.f3033o - dVar.f3032n) + 1;
            i11++;
        }
        return i10;
    }

    private c u3(D1.V v10, int i10, long j10) {
        if (v10.u()) {
            return null;
        }
        D1.V.d dVar = new D1.V.d();
        D1.V.b bVar = new D1.V.b();
        if (i10 == -1 || i10 >= v10.t()) {
            i10 = v10.e(B0());
            j10 = v10.r(i10, dVar).c();
        }
        return v3(v10, dVar, bVar, i10, G1.Y.U0(j10));
    }

    public static /* synthetic */ void v2(N1 n10, com.google.common.util.concurrent.o oVar, int i10) {
        S6 s10;
        n10.getClass();
        try {
            s10 = (S6) AbstractC0879a.f((S6) oVar.get(), "SessionResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            AbstractC0899v.j("MCImplBase", "Session operation failed", e);
            s10 = new S6(-1);
        } catch (CancellationException e11) {
            AbstractC0899v.j("MCImplBase", "Session operation cancelled", e11);
            s10 = new S6(1);
        } catch (ExecutionException e12) {
            e = e12;
            AbstractC0899v.j("MCImplBase", "Session operation failed", e);
            s10 = new S6(-1);
        }
        n10.g4(i10, s10);
    }

    private static c v3(D1.V v10, D1.V.d dVar, D1.V.b bVar, int i10, long j10) {
        AbstractC0879a.c(i10, 0, v10.t());
        v10.r(i10, dVar);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.d();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f3032n;
        v10.j(i11, bVar);
        while (i11 < dVar.f3033o && bVar.f2996e != j10) {
            int i12 = i11 + 1;
            if (v10.j(i12, bVar).f2996e > j10) {
                break;
            }
            i11 = i12;
        }
        v10.j(i11, bVar);
        return new c(i11, j10 - bVar.f2996e);
    }

    private static D1.V.b w3(D1.V v10, int i10, int i11) {
        D1.V.b bVar = new D1.V.b();
        v10.j(i10, bVar);
        bVar.f2994c = i11;
        return bVar;
    }

    public static /* synthetic */ void x1(N1 n10) {
        e eVar = n10.f14601n;
        if (eVar != null) {
            n10.f14591d.unbindService(eVar);
            n10.f14601n = null;
        }
        n10.f14590c.D2();
    }

    @Override // R2.A.d
    public void A(final int i10) {
        if (A3(34)) {
            k3(new d() { // from class: R2.b1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.k2(this.f14898a.f14590c, i11, i10);
                }
            });
            final int i11 = this.f14603p.f14356r + 1;
            int i12 = i0().f3270c;
            if (i12 == 0 || i11 <= i12) {
                H6 h10 = this.f14603p;
                this.f14603p = h10.d(i11, h10.f14357s);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.c1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(i11, this.f14932a.f14603p.f14357s);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public boolean A0() {
        return this.f14603p.f14357s;
    }

    @Override // R2.A.d
    public void B(final int i10, final int i11, final List list) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0 && i10 <= i11);
            k3(new d() { // from class: R2.N
                @Override // R2.N1.d
                public final void a(r rVar, int i12) {
                    N1.E1(this.f14571a, list, i10, i11, rVar, i12);
                }
            });
            Y3(i10, i11, list);
        }
    }

    @Override // R2.A.d
    public boolean B0() {
        return this.f14603p.f14347i;
    }

    boolean B3() {
        return this.f14602o;
    }

    @Override // R2.A.d
    public void C(final int i10) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0);
            k3(new d() { // from class: R2.S0
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.u0(this.f14728a.f14590c, i11, i10);
                }
            });
            X3(i10, i10 + 1);
        }
    }

    @Override // R2.A.d
    public long C0() {
        return this.f14603p.f14341c.f14724j;
    }

    @Override // R2.A.d
    public void D(D1.N.d dVar) {
        this.f14596i.c(dVar);
    }

    @Override // R2.A.d
    public void D0(final int i10) {
        if (A3(25)) {
            k3(new d() { // from class: R2.r1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.f1(this.f15233a.f14590c, i11, i10);
                }
            });
            C0733o c0733oI0 = i0();
            H6 h10 = this.f14603p;
            if (h10.f14356r == i10 || c0733oI0.f3269b > i10) {
                return;
            }
            int i11 = c0733oI0.f3270c;
            if (i11 == 0 || i10 <= i11) {
                this.f14603p = h10.d(i10, h10.f14357s);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.s1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(i10, this.f15247a.f14603p.f14357s);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public void E(final int i10, final int i11) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0 && i11 >= i10);
            k3(new d() { // from class: R2.d0
                @Override // R2.N1.d
                public final void a(r rVar, int i12) {
                    rVar.k0(this.f14987a.f14590c, i12, i10, i11);
                }
            });
            X3(i10, i11);
        }
    }

    @Override // R2.A.d
    public void E0() {
        if (A3(12)) {
            k3(new d() { // from class: R2.X
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.Y0(this.f14809a.f14590c, i10);
                }
            });
            f4(o0());
        }
    }

    @Override // R2.A.d
    public void F() {
        if (A3(7)) {
            k3(new d() { // from class: R2.T0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.D1(this.f14744a.f14590c, i10);
                }
            });
            D1.V vS = S();
            if (vS.u() || o()) {
                return;
            }
            boolean zK0 = k0();
            D1.V.d dVarR = vS.r(w0(), new D1.V.d());
            if (dVarR.f3027i && dVarR.g()) {
                if (zK0) {
                    e4(x3(), -9223372036854775807L);
                }
            } else if (!zK0 || H0() > c0()) {
                e4(w0(), 0L);
            } else {
                e4(x3(), -9223372036854775807L);
            }
        }
    }

    @Override // R2.A.d
    public void F0() {
        if (A3(11)) {
            k3(new d() { // from class: R2.W0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.B0(this.f14802a.f14590c, i10);
                }
            });
            f4(-I0());
        }
    }

    @Override // R2.A.d
    public D1.L G() {
        return this.f14603p.f14339a;
    }

    @Override // R2.A.d
    public D1.G G0() {
        return this.f14603p.f14364z;
    }

    @Override // R2.A.d
    public void H(final boolean z10) {
        if (A3(1)) {
            k3(new d() { // from class: R2.f1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.i1(this.f15019a.f14590c, i10, z10);
                }
            });
            k4(z10, 1);
        } else if (z10) {
            AbstractC0899v.i("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    @Override // R2.A.d
    public long H0() {
        long jE = G6.e(this.f14603p, this.f14584G, this.f14585H, r3().X0());
        this.f14584G = jE;
        return jE;
    }

    @Override // R2.A.d
    public void I() {
        if (A3(8)) {
            k3(new d() { // from class: R2.p1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.o1(this.f15210a.f14590c, i10);
                }
            });
            if (t3() != -1) {
                e4(t3(), -9223372036854775807L);
            }
        }
    }

    @Override // R2.A.d
    public long I0() {
        return this.f14603p.f14334A;
    }

    @Override // R2.A.d
    public void J(final C0720b c0720b, final boolean z10) {
        if (A3(35)) {
            k3(new d() { // from class: R2.x1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.c1(this.f15355a.f14590c, i10, c0720b.d(), z10);
                }
            });
            if (this.f14603p.f14353o.equals(c0720b)) {
                return;
            }
            this.f14603p = this.f14603p.a(c0720b);
            this.f14596i.h(20, new C0898u.a() { // from class: R2.y1
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).X(c0720b);
                }
            });
            this.f14596i.f();
        }
    }

    @Override // R2.A.d
    public void J0(final D1.A a10, final long j10) {
        if (A3(31)) {
            k3(new d() { // from class: R2.A1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.d1(this.f14096a.f14590c, i10, a10.g(), j10);
                }
            });
            j4(Collections.singletonList(a10), -1, j10, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J3(R6 r10) {
        if (p0()) {
            m4(r10);
        }
    }

    @Override // R2.A.d
    public void K(final int i10) {
        if (A3(34)) {
            k3(new d() { // from class: R2.T
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.X0(this.f14742a.f14590c, i11, i10);
                }
            });
            final int i11 = this.f14603p.f14356r - 1;
            if (i11 >= i0().f3269b) {
                H6 h10 = this.f14603p;
                this.f14603p = h10.d(i11, h10.f14357s);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.U
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(i11, this.f14762a.f14603p.f14357s);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public P6 K0() {
        return this.f14610w;
    }

    @Override // R2.A.d
    public D1.e0 L() {
        return this.f14603p.f14337D;
    }

    @Override // R2.A.d
    public com.google.common.util.concurrent.o L0(final O6 o10, final Bundle bundle) {
        return m3(o10, new d() { // from class: R2.a0
            @Override // R2.N1.d
            public final void a(r rVar, int i10) {
                rVar.i2(this.f14854a.f14590c, i10, o10.b(), bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L3(D1.N.b bVar) {
        boolean z10;
        boolean z11;
        if (p0() && !Objects.equals(this.f14612y, bVar)) {
            this.f14612y = bVar;
            D1.N.b bVar2 = this.f14613z;
            D1.N.b bVarF3 = f3(this.f14611x, bVar);
            this.f14613z = bVarF3;
            if (Objects.equals(bVarF3, bVar2)) {
                z10 = false;
                z11 = false;
            } else {
                AbstractC1937u abstractC1937u = this.f14607t;
                AbstractC1937u abstractC1937u2 = this.f14608u;
                AbstractC1937u abstractC1937uC4 = c4(this.f14606s, this.f14605r, this.f14610w, this.f14613z, this.f14587J);
                this.f14607t = abstractC1937uC4;
                this.f14608u = b4(abstractC1937uC4, this.f14605r, this.f14587J, this.f14610w, this.f14613z);
                z10 = !this.f14607t.equals(abstractC1937u);
                z11 = !this.f14608u.equals(abstractC1937u2);
                this.f14596i.k(13, new C0898u.a() { // from class: R2.I
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).I(this.f14402a.f14613z);
                    }
                });
            }
            if (z11) {
                r3().a1(new InterfaceC0891m() { // from class: R2.J
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        N1 n10 = this.f14425a;
                        ((A.c) obj).h0(n10.r3(), n10.f14608u);
                    }
                });
            }
            if (z10) {
                r3().a1(new InterfaceC0891m() { // from class: R2.K
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        N1 n10 = this.f14446a;
                        ((A.c) obj).U(n10.r3(), n10.f14607t);
                    }
                });
            }
        }
    }

    @Override // R2.A.d
    public boolean M() {
        return t3() != -1;
    }

    @Override // R2.A.d
    public Bundle M0() {
        return this.f14593f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M3(final P6 p10, D1.N.b bVar) {
        boolean z10;
        boolean z11;
        if (p0()) {
            boolean zEquals = Objects.equals(this.f14611x, bVar);
            boolean zEquals2 = Objects.equals(this.f14610w, p10);
            if (zEquals && zEquals2) {
                return;
            }
            this.f14610w = p10;
            boolean z12 = false;
            if (zEquals) {
                z10 = false;
            } else {
                this.f14611x = bVar;
                D1.N.b bVar2 = this.f14613z;
                D1.N.b bVarF3 = f3(bVar, this.f14612y);
                this.f14613z = bVarF3;
                z10 = !Objects.equals(bVarF3, bVar2);
            }
            if (!zEquals2 || z10) {
                AbstractC1937u abstractC1937u = this.f14607t;
                AbstractC1937u abstractC1937u2 = this.f14608u;
                AbstractC1937u abstractC1937uC4 = c4(this.f14606s, this.f14605r, p10, this.f14613z, this.f14587J);
                this.f14607t = abstractC1937uC4;
                this.f14608u = b4(abstractC1937uC4, this.f14605r, this.f14587J, p10, this.f14613z);
                z11 = !this.f14607t.equals(abstractC1937u);
                z12 = !this.f14608u.equals(abstractC1937u2);
            } else {
                z11 = false;
            }
            if (z10) {
                this.f14596i.k(13, new C0898u.a() { // from class: R2.L1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).I(this.f14538a.f14613z);
                    }
                });
            }
            if (!zEquals2) {
                r3().a1(new InterfaceC0891m() { // from class: R2.F
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        A.c cVar = (A.c) obj;
                        cVar.J(this.f14216a.r3(), p10);
                    }
                });
            }
            if (z12) {
                r3().a1(new InterfaceC0891m() { // from class: R2.G
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        N1 n10 = this.f14233a;
                        ((A.c) obj).h0(n10.r3(), n10.f14608u);
                    }
                });
            }
            if (z11) {
                r3().a1(new InterfaceC0891m() { // from class: R2.H
                    @Override // G1.InterfaceC0891m
                    public final void accept(Object obj) {
                        N1 n10 = this.f14245a;
                        ((A.c) obj).U(n10.r3(), n10.f14607t);
                    }
                });
            }
        }
    }

    @Override // R2.A.d
    public F1.e N() {
        return this.f14603p.f14354p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N3(C1357m c1357m) {
        if (this.f14582E != null) {
            AbstractC0899v.d("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
            r3().a();
            return;
        }
        this.f14582E = c1357m.f15154c;
        this.f14604q = c1357m.f15155d;
        this.f14610w = c1357m.f15156e;
        D1.N.b bVar = c1357m.f15157f;
        this.f14611x = bVar;
        D1.N.b bVar2 = c1357m.f15158g;
        this.f14612y = bVar2;
        D1.N.b bVarF3 = f3(bVar, bVar2);
        this.f14613z = bVarF3;
        AbstractC1937u abstractC1937u = c1357m.f15162k;
        this.f14605r = abstractC1937u;
        AbstractC1937u abstractC1937u2 = c1357m.f15163l;
        this.f14606s = abstractC1937u2;
        AbstractC1937u abstractC1937uC4 = c4(abstractC1937u2, abstractC1937u, this.f14610w, bVarF3, c1357m.f15160i);
        this.f14607t = abstractC1937uC4;
        this.f14608u = b4(abstractC1937uC4, this.f14605r, c1357m.f15160i, this.f14610w, this.f14613z);
        AbstractC1938v.a aVar = new AbstractC1938v.a();
        for (int i10 = 0; i10 < c1357m.f15165n.size(); i10++) {
            C1269b c1269b = (C1269b) c1357m.f15165n.get(i10);
            O6 o10 = c1269b.f14879a;
            if (o10 != null && o10.f14646a == 0) {
                aVar.f(o10.f14647b, c1269b);
            }
        }
        this.f14609v = aVar.c();
        this.f14603p = c1357m.f15161j;
        MediaSession.Token tokenF = c1357m.f15164m;
        if (tokenF == null) {
            tokenF = this.f14592e.f();
        }
        MediaSession.Token token = tokenF;
        if (token != null) {
            this.f14583F = new MediaController(this.f14591d, token);
        }
        try {
            c1357m.f15154c.asBinder().linkToDeath(this.f14594g, 0);
            this.f14600m = new T6(this.f14592e.i(), 0, c1357m.f15152a, c1357m.f15153b, this.f14592e.e(), c1357m.f15154c, c1357m.f15159h, token);
            this.f14587J = c1357m.f15160i;
            r3().Z0();
        } catch (RemoteException unused) {
            r3().a();
        }
    }

    @Override // R2.A.d
    public void O(D1.N.d dVar) {
        this.f14596i.j(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O3(final int i10, final O6 o10, final Bundle bundle) {
        if (p0()) {
            r3().a1(new InterfaceC0891m() { // from class: R2.H1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    N1 n10 = this.f14249a;
                    n10.h4(i10, (com.google.common.util.concurrent.o) AbstractC0879a.f(((A.c) obj).j0(n10.r3(), o10, bundle), "ControllerCallback#onCustomCommand() must not return null"));
                }
            });
        }
    }

    @Override // R2.A.d
    public int P() {
        return this.f14603p.f14341c.f14715a.f2966i;
    }

    public void P3(int i10, final Q6 q10) {
        if (p0()) {
            r3().a1(new InterfaceC0891m() { // from class: R2.K1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    A.c cVar = (A.c) obj;
                    cVar.N(this.f14449a.r3(), q10);
                }
            });
        }
    }

    @Override // R2.A.d
    public void Q(final boolean z10) {
        if (A3(26)) {
            k3(new d() { // from class: R2.h1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.h0(this.f15064a.f14590c, i10, z10);
                }
            });
            H6 h10 = this.f14603p;
            if (h10.f14357s != z10) {
                this.f14603p = h10.d(h10.f14356r, z10);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.i1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(this.f15074a.f14603p.f14356r, z10);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    public void Q3(final Bundle bundle) {
        if (p0()) {
            AbstractC1937u abstractC1937u = this.f14607t;
            AbstractC1937u abstractC1937u2 = this.f14608u;
            this.f14587J = bundle;
            AbstractC1937u abstractC1937uC4 = c4(this.f14606s, this.f14605r, this.f14610w, this.f14613z, bundle);
            this.f14607t = abstractC1937uC4;
            this.f14608u = b4(abstractC1937uC4, this.f14605r, this.f14587J, this.f14610w, this.f14613z);
            final boolean z10 = !this.f14607t.equals(abstractC1937u);
            final boolean z11 = !this.f14608u.equals(abstractC1937u2);
            r3().a1(new InterfaceC0891m() { // from class: R2.D1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    N1.k1(this.f14141a, bundle, z11, z10, (A.c) obj);
                }
            });
        }
    }

    @Override // R2.A.d
    public int R() {
        return this.f14603p.f14362x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R3(H6 h10, H6.c cVar) {
        if (p0()) {
            H6 h11 = this.f14586I;
            if (h11 != null) {
                this.f14586I = G6.g(h11, h10, cVar, this.f14613z);
                if (!this.f14598k.isEmpty()) {
                    return;
                }
                h10 = this.f14586I;
                cVar = H6.c.f14396c;
                this.f14586I = null;
            }
            H6 h12 = this.f14603p;
            H6 h6G = G6.g(h12, h10, cVar, this.f14613z);
            this.f14603p = h6G;
            Integer numValueOf = (h12.f14342d.equals(h10.f14342d) && h12.f14343e.equals(h10.f14343e)) ? null : Integer.valueOf(h6G.f14344f);
            Integer numValueOf2 = !Objects.equals(h12.C(), h6G.C()) ? Integer.valueOf(h6G.f14340b) : null;
            Integer numValueOf3 = !h12.f14348j.equals(h6G.f14348j) ? Integer.valueOf(h6G.f14349k) : null;
            int i10 = h12.f14359u;
            int i11 = h6G.f14359u;
            K3(h12, h6G, numValueOf3, (i10 == i11 && h12.f14358t == h6G.f14358t) ? null : Integer.valueOf(i11), numValueOf, numValueOf2);
        }
    }

    @Override // R2.A.d
    public D1.V S() {
        return this.f14603p.f14348j;
    }

    public void S3() {
        this.f14596i.k(26, new L1.D());
    }

    @Override // R2.A.d
    public void T() {
        if (A3(26)) {
            k3(new d() { // from class: R2.X0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.d2(this.f14810a.f14590c, i10);
                }
            });
            final int i10 = this.f14603p.f14356r + 1;
            int i11 = i0().f3270c;
            if (i11 == 0 || i10 <= i11) {
                H6 h10 = this.f14603p;
                this.f14603p = h10.d(i10, h10.f14357s);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.Y0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(i10, this.f14822a.f14603p.f14357s);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T3(final int i10, List list) {
        if (p0()) {
            AbstractC1937u abstractC1937u = this.f14607t;
            AbstractC1937u abstractC1937u2 = this.f14608u;
            this.f14605r = AbstractC1937u.z(list);
            AbstractC1937u abstractC1937uC4 = c4(this.f14606s, list, this.f14610w, this.f14613z, this.f14587J);
            this.f14607t = abstractC1937uC4;
            this.f14608u = b4(abstractC1937uC4, list, this.f14587J, this.f14610w, this.f14613z);
            final boolean z10 = !this.f14607t.equals(abstractC1937u);
            final boolean z11 = !this.f14608u.equals(abstractC1937u2);
            r3().a1(new InterfaceC0891m() { // from class: R2.J1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    N1.G1(this.f14427a, z11, z10, i10, (A.c) obj);
                }
            });
        }
    }

    @Override // R2.A.d
    public D1.a0 U() {
        return this.f14603p.f14338E;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U3(final int i10, List list) {
        if (p0()) {
            AbstractC1937u abstractC1937u = this.f14607t;
            AbstractC1937u abstractC1937u2 = this.f14608u;
            this.f14606s = AbstractC1937u.z(list);
            AbstractC1937u abstractC1937uC4 = c4(list, this.f14605r, this.f14610w, this.f14613z, this.f14587J);
            this.f14607t = abstractC1937uC4;
            this.f14608u = b4(abstractC1937uC4, this.f14605r, this.f14587J, this.f14610w, this.f14613z);
            final boolean z10 = !this.f14607t.equals(abstractC1937u);
            final boolean z11 = !this.f14608u.equals(abstractC1937u2);
            r3().a1(new InterfaceC0891m() { // from class: R2.E1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    N1.n2(this.f14205a, z11, z10, i10, (A.c) obj);
                }
            });
        }
    }

    @Override // R2.A.d
    public void V() {
        if (A3(9)) {
            k3(new d() { // from class: R2.M1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.b2(this.f14562a.f14590c, i10);
                }
            });
            D1.V vS = S();
            if (vS.u() || o()) {
                return;
            }
            if (M()) {
                e4(t3(), -9223372036854775807L);
                return;
            }
            D1.V.d dVarR = vS.r(w0(), new D1.V.d());
            if (dVarR.f3027i && dVarR.g()) {
                e4(w0(), -9223372036854775807L);
            }
        }
    }

    public void V3(int i10, final PendingIntent pendingIntent) {
        if (!p0() || Objects.equals(this.f14604q, pendingIntent)) {
            return;
        }
        this.f14604q = pendingIntent;
        r3().a1(new InterfaceC0891m() { // from class: R2.G1
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                A.c cVar = (A.c) obj;
                cVar.G(this.f14236a.r3(), pendingIntent);
            }
        });
    }

    @Override // R2.A.d
    public int W() {
        return this.f14603p.f14356r;
    }

    @Override // R2.A.d
    public long X() {
        return this.f14603p.f14341c.f14722h;
    }

    @Override // R2.A.d
    public void Y(final int i10, final long j10) {
        if (A3(10)) {
            AbstractC0879a.a(i10 >= 0);
            k3(new d() { // from class: R2.a1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.U0(this.f14857a.f14590c, i11, i10, j10);
                }
            });
            e4(i10, j10);
        }
    }

    @Override // R2.A.d
    public D1.N.b Z() {
        return this.f14613z;
    }

    @Override // R2.A.d
    public void a() {
        r rVar = this.f14582E;
        if (this.f14602o) {
            return;
        }
        this.f14602o = true;
        this.f14600m = null;
        this.f14599l.removeCallbacksAndMessages(null);
        this.f14597j.d();
        this.f14582E = null;
        if (rVar != null) {
            int iC = this.f14589b.c();
            try {
                rVar.asBinder().unlinkToDeath(this.f14594g, 0);
                rVar.z0(this.f14590c, iC);
            } catch (RemoteException unused) {
            }
        }
        this.f14596i.i();
        this.f14589b.b(30000L, new Runnable() { // from class: R2.M0
            @Override // java.lang.Runnable
            public final void run() {
                N1.x1(this.f14561q);
            }
        });
    }

    @Override // R2.A.d
    public boolean a0() {
        return this.f14603p.f14358t;
    }

    @Override // R2.A.d
    public void b() {
        boolean zZ3;
        if (this.f14592e.h() == 0) {
            this.f14601n = null;
            zZ3 = a4(this.f14593f);
        } else {
            this.f14601n = new e(this.f14593f);
            zZ3 = Z3();
        }
        if (zZ3) {
            return;
        }
        A aR3 = r3();
        A aR4 = r3();
        Objects.requireNonNull(aR4);
        aR3.c1(new E(aR4));
    }

    @Override // R2.A.d
    public void b0(final boolean z10) {
        if (A3(14)) {
            k3(new d() { // from class: R2.Q0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.l0(this.f14668a.f14590c, i10, z10);
                }
            });
            H6 h10 = this.f14603p;
            if (h10.f14347i != z10) {
                this.f14603p = h10.t(z10);
                this.f14596i.h(9, new C0898u.a() { // from class: R2.R0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).L(z10);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public int c() {
        return this.f14603p.f14363y;
    }

    @Override // R2.A.d
    public long c0() {
        return this.f14603p.f14336C;
    }

    @Override // R2.A.d
    public boolean d() {
        return this.f14603p.f14361w;
    }

    @Override // R2.A.d
    public long d0() {
        return this.f14603p.f14341c.f14723i;
    }

    @Override // R2.A.d
    public D1.M e() {
        return this.f14603p.f14345g;
    }

    @Override // R2.A.d
    public int e0() {
        return this.f14603p.f14341c.f14715a.f2963f;
    }

    @Override // R2.A.d
    public void f(final D1.M m10) {
        if (A3(13)) {
            k3(new d() { // from class: R2.V
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.S1(this.f14791a.f14590c, i10, m10.c());
                }
            });
            if (this.f14603p.f14345g.equals(m10)) {
                return;
            }
            this.f14603p = this.f14603p.k(m10);
            this.f14596i.h(12, new C0898u.a() { // from class: R2.W
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).p(m10);
                }
            });
            this.f14596i.f();
        }
    }

    @Override // R2.A.d
    public D1.i0 f0() {
        return this.f14603p.f14350l;
    }

    @Override // R2.A.d
    public void g() {
        if (A3(2)) {
            k3(new d() { // from class: R2.g1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.X1(this.f15043a.f14590c, i10);
                }
            });
            H6 h10 = this.f14603p;
            if (h10.f14363y == 1) {
                l4(h10.l(h10.f14348j.u() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // R2.A.d
    public float g0() {
        return this.f14603p.f14352n;
    }

    @Override // R2.A.d
    public long getDuration() {
        return this.f14603p.f14341c.f14718d;
    }

    @Override // R2.A.d
    public void h(final float f10) {
        if (A3(13)) {
            k3(new d() { // from class: R2.K0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.I(this.f14447a.f14590c, i10, f10);
                }
            });
            D1.M m10 = this.f14603p.f14345g;
            if (m10.f2942a != f10) {
                final D1.M mD = m10.d(f10);
                this.f14603p = this.f14603p.k(mD);
                this.f14596i.h(12, new C0898u.a() { // from class: R2.L0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).p(mD);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public C0720b h0() {
        return this.f14603p.f14353o;
    }

    @Override // R2.A.d
    public void i() {
        MediaController mediaController;
        if (!A3(1)) {
            AbstractC0899v.i("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && (mediaController = this.f14583F) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        k3(new d() { // from class: R2.U0
            @Override // R2.N1.d
            public final void a(r rVar, int i10) {
                rVar.m1(this.f14764a.f14590c, i10);
            }
        });
        k4(true, 1);
    }

    @Override // R2.A.d
    public C0733o i0() {
        return this.f14603p.f14355q;
    }

    void i4(final int i10, Object obj) {
        this.f14589b.e(i10, obj);
        r3().c1(new Runnable() { // from class: R2.Z0
            @Override // java.lang.Runnable
            public final void run() {
                N1.F2(this.f14837q, i10);
            }
        });
    }

    @Override // R2.A.d
    public void j(final int i10) {
        if (A3(15)) {
            k3(new d() { // from class: R2.n1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.n0(this.f15180a.f14590c, i11, i10);
                }
            });
            H6 h10 = this.f14603p;
            if (h10.f14346h != i10) {
                this.f14603p = h10.p(i10);
                this.f14596i.h(8, new C0898u.a() { // from class: R2.o1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).w(i10);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public void j0(final int i10, final int i11) {
        if (A3(33)) {
            k3(new d() { // from class: R2.H0
                @Override // R2.N1.d
                public final void a(r rVar, int i12) {
                    rVar.c0(this.f14246a.f14590c, i12, i10, i11);
                }
            });
            C0733o c0733oI0 = i0();
            H6 h10 = this.f14603p;
            if (h10.f14356r == i10 || c0733oI0.f3269b > i10) {
                return;
            }
            int i12 = c0733oI0.f3270c;
            if (i12 == 0 || i10 <= i12) {
                this.f14603p = h10.d(i10, h10.f14357s);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.I0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(i10, this.f14403a.f14603p.f14357s);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public int k() {
        return this.f14603p.f14346h;
    }

    @Override // R2.A.d
    public boolean k0() {
        return x3() != -1;
    }

    @Override // R2.A.d
    public void l(final long j10) {
        if (A3(5)) {
            k3(new d() { // from class: R2.c0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.J0(this.f14930a.f14590c, i10, j10);
                }
            });
            e4(w0(), j10);
        }
    }

    @Override // R2.A.d
    public int l0() {
        return this.f14603p.f14341c.f14715a.f2967j;
    }

    @Override // R2.A.d
    public void m(final float f10) {
        if (A3(24)) {
            k3(new d() { // from class: R2.j1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.P0(this.f15091a.f14590c, i10, f10);
                }
            });
            H6 h10 = this.f14603p;
            if (h10.f14352n != f10) {
                this.f14603p = h10.z(f10);
                this.f14596i.h(22, new C0898u.a() { // from class: R2.k1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).k0(f10);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public void m0(final List list, final int i10, final long j10) {
        if (A3(20)) {
            k3(new d() { // from class: R2.C1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.O(this.f14121a.f14590c, i11, new BinderC0727i(AbstractC0886h.i(list, new O())), i10, j10);
                }
            });
            j4(list, i10, j10, false);
        }
    }

    @Override // R2.A.d
    public void n(final Surface surface) {
        if (A3(27)) {
            d3();
            this.f14578A = surface;
            l3(new d() { // from class: R2.P
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.A1(this.f14649a.f14590c, i10, surface);
                }
            });
            int i10 = surface == null ? 0 : -1;
            H3(i10, i10);
        }
    }

    @Override // R2.A.d
    public void n0(final int i10) {
        if (A3(10)) {
            AbstractC0879a.a(i10 >= 0);
            k3(new d() { // from class: R2.q1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.Y1(this.f15221a.f14590c, i11, i10);
                }
            });
            e4(i10, -9223372036854775807L);
        }
    }

    @Override // R2.A.d
    public boolean o() {
        return this.f14603p.f14341c.f14716b;
    }

    @Override // R2.A.d
    public long o0() {
        return this.f14603p.f14335B;
    }

    public T6 o3() {
        return this.f14600m;
    }

    @Override // R2.A.d
    public void p(final D1.G g10) {
        if (A3(19)) {
            k3(new d() { // from class: R2.Y
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.E1(this.f14820a.f14590c, i10, g10.e());
                }
            });
            if (this.f14603p.f14351m.equals(g10)) {
                return;
            }
            this.f14603p = this.f14603p.n(g10);
            this.f14596i.h(15, new C0898u.a() { // from class: R2.Z
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).g0(g10);
                }
            });
            this.f14596i.f();
        }
    }

    @Override // R2.A.d
    public boolean p0() {
        return this.f14582E != null;
    }

    public Context p3() {
        return this.f14591d;
    }

    @Override // R2.A.d
    public void pause() {
        if (A3(1)) {
            k3(new d() { // from class: R2.J0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.W(this.f14426a.f14590c, i10);
                }
            });
            k4(false, 1);
        }
    }

    @Override // R2.A.d
    public long q() {
        return this.f14603p.f14341c.f14721g;
    }

    @Override // R2.A.d
    public long q0() {
        R6 r10 = this.f14603p.f14341c;
        return !r10.f14716b ? H0() : r10.f14715a.f2965h;
    }

    @Override // R2.A.d
    public void r(final boolean z10, final int i10) {
        if (A3(34)) {
            k3(new d() { // from class: R2.N0
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.j2(this.f14575a.f14590c, i11, z10, i10);
                }
            });
            H6 h10 = this.f14603p;
            if (h10.f14357s != z10) {
                this.f14603p = h10.d(h10.f14356r, z10);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.O0
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(this.f14632a.f14603p.f14356r, z10);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public void r0(final int i10, final List list) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0);
            k3(new d() { // from class: R2.I1
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    rVar.I0(this.f14405a.f14590c, i11, i10, new BinderC0727i(AbstractC0886h.i(list, new O())));
                }
            });
            c3(i10, list);
        }
    }

    A r3() {
        return this.f14588a;
    }

    @Override // R2.A.d
    public void s() {
        if (A3(20)) {
            k3(new d() { // from class: R2.V0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.e0(this.f14793a.f14590c, i10);
                }
            });
            X3(0, Integer.MAX_VALUE);
        }
    }

    @Override // R2.A.d
    public void s0(final D1.A a10, final boolean z10) {
        if (A3(31)) {
            k3(new d() { // from class: R2.L
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.a2(this.f14534a.f14590c, i10, a10.g(), z10);
                }
            });
            j4(Collections.singletonList(a10), -1, -9223372036854775807L, z10);
        }
    }

    @Override // R2.A.d
    public void stop() {
        if (A3(3)) {
            k3(new d() { // from class: R2.d1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.H1(this.f14990a.f14590c, i10);
                }
            });
            H6 h10 = this.f14603p;
            R6 r10 = this.f14603p.f14341c;
            D1.N.e eVar = r10.f14715a;
            boolean z10 = r10.f14716b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            R6 r11 = this.f14603p.f14341c;
            long j10 = r11.f14718d;
            long j11 = r11.f14715a.f2964g;
            int iC = G6.c(j11, j10);
            R6 r12 = this.f14603p.f14341c;
            H6 h6S = h10.s(new R6(eVar, z10, jElapsedRealtime, j10, j11, iC, 0L, r12.f14722h, r12.f14723i, r12.f14715a.f2964g));
            this.f14603p = h6S;
            if (h6S.f14363y != 1) {
                this.f14603p = h6S.l(1, h6S.f14339a);
                this.f14596i.h(4, new C0898u.a() { // from class: R2.e1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).H(1);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public int t() {
        return this.f14603p.f14341c.f14720f;
    }

    @Override // R2.A.d
    public long t0() {
        return this.f14603p.f14341c.f14719e;
    }

    public int t3() {
        if (this.f14603p.f14348j.u()) {
            return -1;
        }
        return this.f14603p.f14348j.i(w0(), e3(this.f14603p.f14346h), this.f14603p.f14347i);
    }

    @Override // R2.A.d
    public void u() {
        if (A3(6)) {
            k3(new d() { // from class: R2.B1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.w0(this.f14111a.f14590c, i10);
                }
            });
            if (x3() != -1) {
                e4(x3(), -9223372036854775807L);
            }
        }
    }

    @Override // R2.A.d
    public D1.G u0() {
        return this.f14603p.f14351m;
    }

    @Override // R2.A.d
    public void v() {
        if (A3(4)) {
            k3(new d() { // from class: R2.b0
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.Q1(this.f14897a.f14590c, i10);
                }
            });
            e4(w0(), -9223372036854775807L);
        }
    }

    @Override // R2.A.d
    public boolean v0() {
        return this.f14603p.f14360v;
    }

    @Override // R2.A.d
    public void w(final List list, final boolean z10) {
        if (A3(20)) {
            k3(new d() { // from class: R2.F1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.J1(this.f14219a.f14590c, i10, new BinderC0727i(AbstractC0886h.i(list, new O())), z10);
                }
            });
            j4(list, -1, -9223372036854775807L, z10);
        }
    }

    @Override // R2.A.d
    public int w0() {
        return q3(this.f14603p);
    }

    @Override // R2.A.d
    public void x(final D1.a0 a0Var) {
        if (A3(29)) {
            k3(new d() { // from class: R2.v1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.e2(this.f15282a.f14590c, i10, a0Var.K());
                }
            });
            H6 h10 = this.f14603p;
            if (a0Var != h10.f14338E) {
                this.f14603p = h10.x(a0Var);
                this.f14596i.h(19, new C0898u.a() { // from class: R2.w1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).b0(a0Var);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public void x0(final int i10, final int i11) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0 && i11 >= 0);
            k3(new d() { // from class: R2.m1
                @Override // R2.N1.d
                public final void a(r rVar, int i12) {
                    rVar.S0(this.f15168a.f14590c, i12, i10, i11);
                }
            });
            I3(i10, i10 + 1, i11);
        }
    }

    public int x3() {
        if (this.f14603p.f14348j.u()) {
            return -1;
        }
        return this.f14603p.f14348j.p(w0(), e3(this.f14603p.f14346h), this.f14603p.f14347i);
    }

    @Override // R2.A.d
    public void y() {
        if (A3(26)) {
            k3(new d() { // from class: R2.t1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.s1(this.f15261a.f14590c, i10);
                }
            });
            final int i10 = this.f14603p.f14356r - 1;
            if (i10 >= i0().f3269b) {
                H6 h10 = this.f14603p;
                this.f14603p = h10.d(i10, h10.f14357s);
                this.f14596i.h(30, new C0898u.a() { // from class: R2.u1
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        D1.N.d dVar = (D1.N.d) obj;
                        dVar.O(i10, this.f15269a.f14603p.f14357s);
                    }
                });
                this.f14596i.f();
            }
        }
    }

    @Override // R2.A.d
    public void y0(final int i10, final int i11, final int i12) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0 && i10 <= i11 && i12 >= 0);
            k3(new d() { // from class: R2.P0
                @Override // R2.N1.d
                public final void a(r rVar, int i13) {
                    rVar.E0(this.f14651a.f14590c, i13, i10, i11, i12);
                }
            });
            I3(i10, i11, i12);
        }
    }

    r y3(int i10) {
        AbstractC0879a.a(i10 != 0);
        if (this.f14610w.b(i10)) {
            return this.f14582E;
        }
        AbstractC0899v.i("MCImplBase", "Controller isn't allowed to call command, commandCode=" + i10);
        return null;
    }

    @Override // R2.A.d
    public void z(final int i10, final D1.A a10) {
        if (A3(20)) {
            AbstractC0879a.a(i10 >= 0);
            k3(new d() { // from class: R2.S
                @Override // R2.N1.d
                public final void a(r rVar, int i11) {
                    N1.N0(this.f14725a, i10, a10, rVar, i11);
                }
            });
            Y3(i10, i10 + 1, AbstractC1937u.G(a10));
        }
    }

    @Override // R2.A.d
    public void z0(final List list) {
        if (A3(20)) {
            k3(new d() { // from class: R2.M
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.C0(this.f14559a.f14590c, i10, new BinderC0727i(AbstractC0886h.i(list, new O())));
                }
            });
            c3(S().t(), list);
        }
    }

    r z3(O6 o10) {
        AbstractC0879a.a(o10.f14646a == 0);
        if (this.f14610w.c(o10)) {
            return this.f14582E;
        }
        AbstractC0899v.i("MCImplBase", "Controller isn't allowed to call custom session command:" + o10.f14647b);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        private f() {
        }

        public static /* synthetic */ void a(f fVar, r rVar, int i10) {
            N1 n10 = N1.this;
            rVar.A1(n10.f14590c, i10, n10.f14578A);
        }

        public static /* synthetic */ void b(f fVar, r rVar, int i10) {
            N1 n10 = N1.this;
            rVar.A1(n10.f14590c, i10, n10.f14578A);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            if (N1.this.f14580C == null || N1.this.f14580C.getSurfaceTexture() != surfaceTexture) {
                return;
            }
            N1.this.f14578A = new Surface(surfaceTexture);
            N1.this.l3(new d() { // from class: R2.R1
                @Override // R2.N1.d
                public final void a(r rVar, int i12) {
                    N1.f.a(this.f14688a, rVar, i12);
                }
            });
            N1.this.H3(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (N1.this.f14580C != null && N1.this.f14580C.getSurfaceTexture() == surfaceTexture) {
                N1.this.f14578A = null;
                N1.this.l3(new d() { // from class: R2.S1
                    @Override // R2.N1.d
                    public final void a(r rVar, int i10) {
                        rVar.A1(N1.this.f14590c, i10, null);
                    }
                });
                N1.this.H3(0, 0);
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            if (N1.this.f14580C == null || N1.this.f14580C.getSurfaceTexture() != surfaceTexture) {
                return;
            }
            N1.this.H3(i10, i11);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            if (N1.this.f14579B != surfaceHolder) {
                return;
            }
            N1.this.H3(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (N1.this.f14579B != surfaceHolder) {
                return;
            }
            N1.this.f14578A = surfaceHolder.getSurface();
            N1.this.l3(new d() { // from class: R2.P1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    N1.f.b(this.f14655a, rVar, i10);
                }
            });
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            N1.this.H3(surfaceFrame.width(), surfaceFrame.height());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (N1.this.f14579B != surfaceHolder) {
                return;
            }
            N1.this.f14578A = null;
            N1.this.l3(new d() { // from class: R2.Q1
                @Override // R2.N1.d
                public final void a(r rVar, int i10) {
                    rVar.A1(N1.this.f14590c, i10, null);
                }
            });
            N1.this.H3(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
