package R2;

import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0898u;
import G1.InterfaceC0885g;
import G1.InterfaceC0887i;
import G1.InterfaceC0891m;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: R2.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1439w2 implements A.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f15305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f15306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T6 f15307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0898u f15308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f15309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0885g f15310f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Bundle f15312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f15313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private S2.j f15314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private S2.e f15315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15316l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15317m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f15320p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f15318n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e f15319o = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f15321q = new d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f15322r = -9223372036854775807L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f15323s = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC1937u f15311g = AbstractC1937u.F();

    /* JADX INFO: renamed from: R2.w2$a */
    class a extends ResultReceiver {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.v f15324q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Handler handler, com.google.common.util.concurrent.v vVar) {
            super(handler);
            this.f15324q = vVar;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i10, Bundle bundle) {
            com.google.common.util.concurrent.v vVar = this.f15324q;
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            vVar.E(new S6(i10, bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2.w2$b */
    class b extends S2.e.b {
        private b() {
        }

        @Override // S2.e.b
        public void a() {
            S2.e eVarO1 = C1439w2.this.O1();
            if (eVarO1 != null) {
                C1439w2.this.G1(eVarO1.c());
            }
        }

        @Override // S2.e.b
        public void b() {
            C1439w2.this.P1().a();
        }

        @Override // S2.e.b
        public void c() {
            C1439w2.this.P1().a();
        }

        /* synthetic */ b(C1439w2 c1439w2, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2.w2$c */
    final class c extends S2.j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f15327d;

        public c(Looper looper) {
            this.f15327d = new Handler(looper, new Handler.Callback() { // from class: R2.y2
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return C1439w2.c.o(this.f15372q, message);
                }
            });
        }

        public static /* synthetic */ boolean o(c cVar, Message message) {
            cVar.getClass();
            if (message.what == 1) {
                C1439w2 c1439w2 = C1439w2.this;
                c1439w2.T1(false, c1439w2.f15319o);
            }
            return true;
        }

        public static /* synthetic */ void p(c cVar, String str, Bundle bundle, A.c cVar2) {
            A aP1 = C1439w2.this.P1();
            Bundle bundle2 = Bundle.EMPTY;
            O6 o10 = new O6(str, bundle2);
            if (bundle == null) {
                bundle = bundle2;
            }
            C1439w2.V1(cVar2.j0(aP1, o10, bundle));
        }

        public static /* synthetic */ void q(c cVar, boolean z10, A.c cVar2) {
            cVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z10);
            C1439w2.V1(cVar2.j0(C1439w2.this.P1(), new O6("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY), bundle));
        }

        private void s() {
            if (this.f15327d.hasMessages(1)) {
                return;
            }
            this.f15327d.sendEmptyMessageDelayed(1, C1439w2.this.f15313i);
        }

        @Override // S2.j.a
        public void a(S2.j.e eVar) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.c(eVar);
            s();
        }

        @Override // S2.j.a
        public void b(final boolean z10) {
            C1439w2.this.P1().a1(new InterfaceC0891m() { // from class: R2.x2
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    C1439w2.c.q(this.f15358a, z10, (A.c) obj);
                }
            });
        }

        @Override // S2.j.a
        public void c(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.h(bundle);
            C1439w2.this.f15320p = true;
            s();
        }

        @Override // S2.j.a
        public void d(S2.m mVar) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.b(mVar);
            s();
        }

        @Override // S2.j.a
        public void e(S2.v vVar) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.d(C1439w2.I1(vVar));
            s();
        }

        @Override // S2.j.a
        public void f(List list) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.e(C1439w2.H1(list));
            s();
        }

        @Override // S2.j.a
        public void g(CharSequence charSequence) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.f(charSequence);
            s();
        }

        @Override // S2.j.a
        public void h(int i10) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.g(i10);
            s();
        }

        @Override // S2.j.a
        public void i() {
            C1439w2.this.P1().a();
        }

        @Override // S2.j.a
        public void j(final String str, final Bundle bundle) {
            if (str == null) {
                return;
            }
            C1439w2.this.P1().a1(new InterfaceC0891m() { // from class: R2.z2
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    C1439w2.c.p(this.f15386a, str, bundle, (A.c) obj);
                }
            });
        }

        @Override // S2.j.a
        public void k() {
            if (!C1439w2.this.f15317m) {
                C1439w2.this.Y1();
                return;
            }
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.a(C1439w2.I1(C1439w2.this.f15314j.j()), C1439w2.this.f15314j.n(), C1439w2.this.f15314j.o());
            b(C1439w2.this.f15314j.q());
            this.f15327d.removeMessages(1);
            C1439w2 c1439w3 = C1439w2.this;
            c1439w3.T1(false, c1439w3.f15319o);
        }

        @Override // S2.j.a
        public void l(int i10) {
            C1439w2 c1439w2 = C1439w2.this;
            c1439w2.f15319o = c1439w2.f15319o.i(i10);
            s();
        }

        public void r() {
            this.f15327d.removeCallbacksAndMessages(null);
        }
    }

    public C1439w2(Context context, A a10, T6 t10, Bundle bundle, Looper looper, InterfaceC0885g interfaceC0885g, long j10) {
        this.f15308d = new C0898u(looper, InterfaceC0887i.f6170a, new C0898u.b() { // from class: R2.p2
            @Override // G1.C0898u.b
            public final void a(Object obj, D1.r rVar) {
                ((D1.N.d) obj).p0(this.f15211a.P1(), new D1.N.c(rVar));
            }
        });
        this.f15305a = context;
        this.f15306b = a10;
        this.f15309e = new c(looper);
        this.f15307c = t10;
        this.f15312h = bundle;
        this.f15310f = interfaceC0885g;
        this.f15313i = j10;
    }

    private void A1(final List list, final int i10) {
        final ArrayList arrayList = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Runnable runnable = new Runnable() { // from class: R2.l2
            @Override // java.lang.Runnable
            public final void run() {
                C1439w2.h1(this.f15123q, atomicInteger, list, arrayList, i10);
            }
        };
        for (int i11 = 0; i11 < list.size(); i11++) {
            byte[] bArr = ((D1.A) list.get(i11)).f2672e.f2869k;
            if (bArr == null) {
                arrayList.add(null);
                runnable.run();
            } else {
                com.google.common.util.concurrent.o oVarC = this.f15310f.c(bArr);
                arrayList.add(oVarC);
                Handler handler = P1().f14081e;
                Objects.requireNonNull(handler);
                oVarC.l(runnable, new N1.V(handler));
            }
        }
    }

    private static d B1(boolean z10, e eVar, d dVar, e eVar2, String str, long j10, boolean z11, int i10, long j11, String str2, boolean z12, Context context) {
        int iM1;
        D1.G gA;
        D1.G g10;
        P6 p6U;
        AbstractC1937u abstractC1937uS;
        int iK;
        List list = eVar.f15338d;
        List list2 = eVar2.f15338d;
        boolean z13 = list != list2;
        J6 j6F = z13 ? J6.F(list2) : ((J6) dVar.f15329a.f14348j).y();
        boolean z14 = eVar.f15337c != eVar2.f15337c || z10;
        long jN1 = N1(eVar.f15336b);
        long jN2 = N1(eVar2.f15336b);
        boolean z15 = jN1 != jN2 || z10;
        long j12 = AbstractC1412t.j(eVar2.f15337c);
        boolean z16 = z13;
        if (z14 || z15 || z16) {
            boolean z17 = z14;
            iM1 = M1(eVar2.f15338d, jN2);
            S2.m mVar = eVar2.f15337c;
            boolean z18 = mVar != null;
            if (z18 && z17) {
                gA = AbstractC1412t.C(mVar, i10);
            } else if (z18 || !z15) {
                gA = dVar.f15329a.f14364z;
            } else {
                gA = iM1 == -1 ? D1.G.f2813K : AbstractC1412t.A(((S2.n.h) eVar2.f15338d.get(iM1)).c(), i10);
            }
            if (iM1 == -1 && z17) {
                if (z18) {
                    AbstractC0899v.i("MCImplLegacy", "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                    j6F = j6F.A(AbstractC1412t.w(eVar2.f15337c, i10), j12);
                    iM1 = j6F.t() - 1;
                } else {
                    j6F = j6F.z();
                    iM1 = 0;
                }
            } else if (iM1 != -1) {
                j6F = j6F.z();
                if (z18) {
                    j6F = j6F.C(iM1, AbstractC1412t.y(((D1.A) AbstractC0879a.e(j6F.G(iM1))).f2668a, eVar2.f15337c, i10), j12);
                }
            } else {
                iM1 = 0;
            }
            g10 = gA;
        } else {
            H6 h10 = dVar.f15329a;
            iM1 = h10.f14341c.f14715a.f2960c;
            g10 = h10.f14364z;
        }
        J6 j13 = j6F;
        int i11 = iM1;
        S2.j.e eVar3 = eVar2.f15335a;
        D1.N.b bVarO = AbstractC1412t.O(eVar2.f15336b, eVar3 != null ? eVar3.e() : 0, j10, z11);
        CharSequence charSequence = eVar.f15339e;
        CharSequence charSequence2 = eVar2.f15339e;
        D1.G gD = charSequence == charSequence2 ? dVar.f15329a.f14351m : AbstractC1412t.D(charSequence2);
        int iT = AbstractC1412t.T(eVar2.f15340f);
        boolean zY = AbstractC1412t.Y(eVar2.f15341g);
        S2.v vVar = eVar.f15336b;
        S2.v vVar2 = eVar2.f15336b;
        if (vVar != vVar2 || z12) {
            p6U = AbstractC1412t.U(vVar2, z11);
            abstractC1937uS = AbstractC1412t.s(eVar2.f15336b, bVarO, eVar2.f15342h);
        } else {
            p6U = dVar.f15330b;
            abstractC1937uS = dVar.f15332d;
        }
        P6 p10 = p6U;
        AbstractC1937u abstractC1937u = abstractC1937uS;
        D1.L lH = AbstractC1412t.H(eVar2.f15336b, context);
        Q6 q6W = AbstractC1412t.W(eVar2.f15336b, context);
        long jG = AbstractC1412t.g(eVar2.f15336b, eVar2.f15337c, j11);
        long jE = AbstractC1412t.e(eVar2.f15336b, eVar2.f15337c, j11);
        int iD = AbstractC1412t.d(eVar2.f15336b, eVar2.f15337c, j11);
        long jZ = AbstractC1412t.Z(eVar2.f15336b, eVar2.f15337c, j11);
        boolean zP = AbstractC1412t.p(eVar2.f15337c);
        D1.M mJ = AbstractC1412t.J(eVar2.f15336b);
        C0720b c0720bB = AbstractC1412t.b(eVar2.f15335a);
        boolean zG = AbstractC1412t.G(eVar2.f15336b);
        try {
            iK = AbstractC1412t.K(eVar2.f15336b, eVar2.f15337c, j11);
        } catch (AbstractC1412t.b unused) {
            AbstractC0899v.d("MCImplLegacy", String.format("Received invalid playback state %s from package %s. Keeping the previous state.", Integer.valueOf(eVar2.f15336b.s()), str));
            iK = dVar.f15329a.f14363y;
        }
        int i12 = iK;
        boolean zO = AbstractC1412t.o(eVar2.f15336b);
        C0733o c0733oH = AbstractC1412t.h(eVar2.f15335a, str2);
        int i13 = AbstractC1412t.i(eVar2.f15335a);
        boolean zM = AbstractC1412t.m(eVar2.f15335a);
        H6 h11 = dVar.f15329a;
        return J1(j13, g10, i11, gD, iT, zY, p10, bVarO, abstractC1937u, eVar2.f15342h, lH, q6W, j12, jG, jE, iD, jZ, zP, mJ, c0720bB, zG, i12, zO, c0733oH, i13, zM, h11.f14334A, h11.f14335B, h11.f14336C);
    }

    private static int C1(int i10, int i11, int i12) {
        return i10 < i11 ? i10 : i10 + i12;
    }

    private static int D1(int i10, int i11, int i12) {
        int i13 = i12 - i11;
        if (i10 < i11) {
            return i10;
        }
        if (i10 < i12) {
            return -1;
        }
        return i10 - i13;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x001f  */
    private static Pair E1(e eVar, d dVar, e eVar2, d dVar2, long j10) {
        Integer num = 3;
        Integer num2 = 0;
        boolean zU = dVar.f15329a.f14348j.u();
        boolean zU2 = dVar2.f15329a.f14348j.u();
        if (zU && zU2) {
            num = null;
            num2 = null;
        } else if (!zU || zU2) {
            D1.A a10 = (D1.A) AbstractC0879a.i(dVar.f15329a.C());
            if (!((J6) dVar2.f15329a.f14348j).x(a10)) {
                num2 = 4;
            } else if (a10.equals(dVar2.f15329a.C())) {
                long jG = AbstractC1412t.g(eVar.f15336b, eVar.f15337c, j10);
                long jG2 = AbstractC1412t.g(eVar2.f15336b, eVar2.f15337c, j10);
                if (jG2 == 0 && dVar2.f15329a.f14346h == 1) {
                    num = num2;
                } else if (Math.abs(jG - jG2) > 100) {
                    num2 = 5;
                    num = null;
                } else {
                    num = null;
                    num2 = null;
                }
            } else {
                num = 1;
            }
        }
        return Pair.create(num2, num);
    }

    private void F1() {
        P1().c1(new Runnable() { // from class: R2.k2
            @Override // java.lang.Runnable
            public final void run() {
                C1439w2.P0(this.f15110q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G1(final S2.n.j jVar) {
        P1().c1(new Runnable() { // from class: R2.e2
            @Override // java.lang.Runnable
            public final void run() {
                C1439w2.R0(this.f15004q, jVar);
            }
        });
        P1().f14081e.postDelayed(new Runnable() { // from class: R2.o2
            @Override // java.lang.Runnable
            public final void run() {
                C1439w2.Y0(this.f15203q);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List H1(List list) {
        return list == null ? Collections.EMPTY_LIST : G6.h(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static S2.v I1(S2.v vVar) {
        if (vVar == null) {
            return null;
        }
        if (vVar.k() > 0.0f) {
            return vVar;
        }
        AbstractC0899v.i("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        return new S2.v.c(vVar).h(vVar.s(), vVar.m(), 1.0f, vVar.j()).b();
    }

    private static d J1(J6 j10, D1.G g10, int i10, D1.G g11, int i11, boolean z10, P6 p10, D1.N.b bVar, AbstractC1937u abstractC1937u, Bundle bundle, D1.L l10, Q6 q10, long j11, long j12, long j13, int i12, long j14, boolean z11, D1.M m10, C0720b c0720b, boolean z12, int i13, boolean z13, C0733o c0733o, int i14, boolean z14, long j15, long j16, long j17) {
        R6 r10 = new R6(K1(i10, j10.G(i10), j12, z11), z11, SystemClock.elapsedRealtime(), j11, j13, i12, j14, -9223372036854775807L, j11, j13);
        D1.N.e eVar = R6.f14703k;
        return new d(new H6(l10, 0, r10, eVar, eVar, 0, m10, i11, z10, D1.i0.f3228e, j10, 0, g11, 1.0f, c0720b, F1.e.f5048d, c0733o, i14, z14, z12, 1, 0, i13, z13, false, g10, j15, j16, j17, D1.e0.f3209b, D1.a0.f3080F), p10, bVar, abstractC1937u, bundle, q10);
    }

    private static D1.N.e K1(int i10, D1.A a10, long j10, boolean z10) {
        return new D1.N.e(null, i10, a10, null, i10, j10, j10, z10 ? 0 : -1, z10 ? 0 : -1);
    }

    private static R6 L1(D1.N.e eVar, boolean z10, long j10, long j11, int i10, long j12) {
        return new R6(eVar, z10, SystemClock.elapsedRealtime(), j10, j11, i10, j12, -9223372036854775807L, j10, j11);
    }

    private static int M1(List list, long j10) {
        if (list != null && j10 != -1) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (((S2.n.h) list.get(i10)).d() == j10) {
                    return i10;
                }
            }
        }
        return -1;
    }

    private static long N1(S2.v vVar) {
        if (vVar == null) {
            return -1L;
        }
        return vVar.c();
    }

    public static /* synthetic */ void P0(C1439w2 c1439w2) {
        c1439w2.getClass();
        S2.e eVar = new S2.e(c1439w2.f15305a, c1439w2.f15307c.b(), new b(c1439w2, null), c1439w2.f15306b.V0());
        c1439w2.f15315k = eVar;
        eVar.a();
    }

    private static Bundle Q1(Bundle bundle) {
        return bundle == null ? Bundle.EMPTY : bundle;
    }

    public static /* synthetic */ void R0(C1439w2 c1439w2, S2.n.j jVar) {
        S2.j jVar2 = new S2.j(c1439w2.f15305a, jVar);
        c1439w2.f15314j = jVar2;
        jVar2.s(c1439w2.f15309e, c1439w2.P1().f14081e);
    }

    private static String R1(S2.j jVar) {
        MediaController.PlaybackInfo playbackInfo;
        if (Build.VERSION.SDK_INT >= 30 && (playbackInfo = ((MediaController) jVar.f()).getPlaybackInfo()) != null) {
            return playbackInfo.getVolumeControlId();
        }
        return null;
    }

    private void S1(List list, List list2, int i10) {
        Bitmap bitmap;
        for (int i11 = 0; i11 < list.size(); i11++) {
            com.google.common.util.concurrent.o oVar = (com.google.common.util.concurrent.o) list.get(i11);
            if (oVar != null) {
                try {
                    bitmap = (Bitmap) com.google.common.util.concurrent.i.b(oVar);
                } catch (CancellationException | ExecutionException e10) {
                    AbstractC0899v.c("MCImplLegacy", "Failed to get bitmap", e10);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            this.f15314j.a(AbstractC1412t.t((D1.A) list2.get(i11), bitmap), i10 + i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T1(boolean z10, final e eVar) {
        if (this.f15316l || !this.f15317m) {
            return;
        }
        d dVarB1 = B1(z10, this.f15318n, this.f15321q, eVar, this.f15314j.h(), this.f15314j.e(), this.f15314j.r(), this.f15314j.m(), P1().X0(), R1(this.f15314j), this.f15320p, this.f15305a);
        Pair pairE1 = E1(this.f15318n, this.f15321q, eVar, dVarB1, P1().X0());
        c2(z10, eVar, true, dVarB1, (Integer) pairE1.first, (Integer) pairE1.second);
        if (this.f15320p) {
            this.f15320p = false;
            P1().a1(new InterfaceC0891m() { // from class: R2.n2
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((A.c) obj).l0(this.f15182a.P1(), eVar.f15342h);
                }
            });
        }
    }

    private boolean U1() {
        return !this.f15321q.f15329a.f14348j.u();
    }

    public static /* synthetic */ void W0(d dVar, D1.N.d dVar2) {
        H6 h10 = dVar.f15329a;
        dVar2.O(h10.f14356r, h10.f14357s);
    }

    private void W1() {
        D1.V.d dVar = new D1.V.d();
        AbstractC0879a.g(X1() && U1());
        H6 h10 = this.f15321q.f15329a;
        J6 j10 = (J6) h10.f14348j;
        int i10 = h10.f14341c.f14715a.f2960c;
        D1.A a10 = j10.r(i10, dVar).f3021c;
        if (j10.H(i10) == -1) {
            D1.A.i iVar = a10.f2675h;
            if (iVar.f2784a != null) {
                if (this.f15321q.f15329a.f14358t) {
                    S2.j.f fVarP = this.f15314j.p();
                    D1.A.i iVar2 = a10.f2675h;
                    fVarP.f(iVar2.f2784a, Q1(iVar2.f2786c));
                } else {
                    S2.j.f fVarP2 = this.f15314j.p();
                    D1.A.i iVar3 = a10.f2675h;
                    fVarP2.j(iVar3.f2784a, Q1(iVar3.f2786c));
                }
            } else if (iVar.f2785b != null) {
                if (this.f15321q.f15329a.f14358t) {
                    S2.j.f fVarP3 = this.f15314j.p();
                    D1.A.i iVar4 = a10.f2675h;
                    fVarP3.e(iVar4.f2785b, Q1(iVar4.f2786c));
                } else {
                    S2.j.f fVarP4 = this.f15314j.p();
                    D1.A.i iVar5 = a10.f2675h;
                    fVarP4.i(iVar5.f2785b, Q1(iVar5.f2786c));
                }
            } else if (this.f15321q.f15329a.f14358t) {
                this.f15314j.p().d(a10.f2668a, Q1(a10.f2675h.f2786c));
            } else {
                this.f15314j.p().h(a10.f2668a, Q1(a10.f2675h.f2786c));
            }
        } else if (this.f15321q.f15329a.f14358t) {
            this.f15314j.p().c();
        } else {
            this.f15314j.p().g();
        }
        if (this.f15321q.f15329a.f14341c.f14715a.f2964g != 0) {
            this.f15314j.p().l(this.f15321q.f15329a.f14341c.f14715a.f2964g);
        }
        if (Z().c(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < j10.t(); i11++) {
                if (i11 != i10 && j10.H(i11) == -1) {
                    arrayList.add(j10.r(i11, dVar).f3021c);
                }
            }
            A1(arrayList, 0);
        }
    }

    private boolean X1() {
        return this.f15321q.f15329a.f14363y != 1;
    }

    public static /* synthetic */ void Y0(C1439w2 c1439w2) {
        if (c1439w2.f15316l || c1439w2.f15314j.r()) {
            return;
        }
        c1439w2.Y1();
    }

    public static /* synthetic */ void Z0(C1439w2 c1439w2, d dVar, A.c cVar) {
        V1(cVar.R(c1439w2.P1(), dVar.f15332d));
        cVar.h0(c1439w2.P1(), dVar.f15332d);
        cVar.U(c1439w2.P1(), dVar.f15332d);
    }

    private void Z1(int i10, long j10) {
        Integer num;
        Integer num2;
        int i11;
        long j11;
        long j12;
        long j13;
        int i12 = i10;
        long j14 = j10;
        AbstractC0879a.a(i12 >= 0);
        int iW0 = w0();
        D1.V v10 = this.f15321q.f15329a.f14348j;
        if ((v10.u() || i12 < v10.t()) && !o()) {
            if (i12 != iW0) {
                long jH = ((J6) this.f15321q.f15329a.f14348j).H(i12);
                if (jH != -1) {
                    this.f15314j.p().s(jH);
                    num = 2;
                } else {
                    AbstractC0899v.i("MCImplLegacy", "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=" + i12);
                    i12 = iW0;
                    num = null;
                }
            } else {
                i12 = iW0;
                num = null;
            }
            long jH0 = H0();
            if (j14 == -9223372036854775807L) {
                num2 = null;
                j14 = jH0;
            } else {
                this.f15314j.p().l(j14);
                num2 = 1;
            }
            if (num == null) {
                long jT0 = t0();
                long duration = getDuration();
                long jMax = j14 < jH0 ? j14 : Math.max(j14, jT0);
                j11 = jMax;
                i11 = duration == -9223372036854775807L ? 0 : (int) ((100 * jMax) / duration);
                j12 = jMax - j14;
                j13 = duration;
            } else {
                i11 = 0;
                j11 = 0;
                j12 = 0;
                j13 = -9223372036854775807L;
            }
            H6 h6S = this.f15321q.f15329a.s(L1(K1(i12, !v10.u() ? v10.r(i12, new D1.V.d()).f3021c : null, j14, false), false, j13, j11, i11, j12));
            if (h6S.f14363y != 1) {
                h6S = h6S.l(2, null);
            }
            H6 h10 = h6S;
            d dVar = this.f15321q;
            d2(new d(h10, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), num2, num);
        }
    }

    public static /* synthetic */ void c1(C1439w2 c1439w2, d dVar, A.c cVar) {
        V1(cVar.R(c1439w2.P1(), dVar.f15332d));
        cVar.h0(c1439w2.P1(), dVar.f15332d);
        cVar.U(c1439w2.P1(), dVar.f15332d);
    }

    private void c2(boolean z10, e eVar, boolean z11, final d dVar, final Integer num, final Integer num2) {
        e eVar2 = this.f15318n;
        final d dVar2 = this.f15321q;
        if (eVar2 != eVar) {
            this.f15318n = new e(eVar);
        }
        if (z11) {
            this.f15319o = this.f15318n;
        }
        this.f15321q = dVar;
        if (z10) {
            P1().Z0();
            if (dVar2.f15332d.equals(dVar.f15332d)) {
                return;
            }
            P1().f14081e.post(new Runnable() { // from class: R2.q2
                @Override // java.lang.Runnable
                public final void run() {
                    C1439w2 c1439w2 = this.f15223q;
                    c1439w2.P1().a1(new InterfaceC0891m() { // from class: R2.m2
                        @Override // G1.InterfaceC0891m
                        public final void accept(Object obj) {
                            C1439w2.Z0(this.f15171a, dVar, (A.c) obj);
                        }
                    });
                }
            });
            return;
        }
        if (!dVar2.f15329a.f14348j.equals(dVar.f15329a.f14348j)) {
            this.f15308d.h(0, new C0898u.a() { // from class: R2.Z1
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    C1439w2.n1(dVar, (D1.N.d) obj);
                }
            });
        }
        if (!Objects.equals(eVar2.f15339e, eVar.f15339e)) {
            this.f15308d.h(15, new C0898u.a() { // from class: R2.b2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).g0(dVar.f15329a.f14351m);
                }
            });
        }
        if (num != null) {
            this.f15308d.h(11, new C0898u.a() { // from class: R2.c2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).F(dVar2.f15329a.f14341c.f14715a, dVar.f15329a.f14341c.f14715a, num.intValue());
                }
            });
        }
        if (num2 != null) {
            this.f15308d.h(1, new C0898u.a() { // from class: R2.d2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).V(dVar.f15329a.C(), num2.intValue());
                }
            });
        }
        if (!G6.a(eVar2.f15336b, eVar.f15336b)) {
            final D1.L lH = AbstractC1412t.H(eVar.f15336b, this.f15305a);
            this.f15308d.h(10, new C0898u.a() { // from class: R2.f2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).m0(lH);
                }
            });
            if (lH != null) {
                this.f15308d.h(10, new C0898u.a() { // from class: R2.g2
                    @Override // G1.C0898u.a
                    public final void c(Object obj) {
                        ((D1.N.d) obj).P(lH);
                    }
                });
            }
        }
        if (eVar2.f15337c != eVar.f15337c) {
            this.f15308d.h(14, new C0898u.a() { // from class: R2.h2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).Y(this.f15066a.f15321q.f15329a.f14364z);
                }
            });
        }
        if (dVar2.f15329a.f14363y != dVar.f15329a.f14363y) {
            this.f15308d.h(4, new C0898u.a() { // from class: R2.i2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).H(dVar.f15329a.f14363y);
                }
            });
        }
        if (dVar2.f15329a.f14358t != dVar.f15329a.f14358t) {
            this.f15308d.h(5, new C0898u.a() { // from class: R2.j2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).w0(dVar.f15329a.f14358t, 4);
                }
            });
        }
        if (dVar2.f15329a.f14360v != dVar.f15329a.f14360v) {
            this.f15308d.h(7, new C0898u.a() { // from class: R2.r2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).x0(dVar.f15329a.f14360v);
                }
            });
        }
        if (!dVar2.f15329a.f14345g.equals(dVar.f15329a.f14345g)) {
            this.f15308d.h(12, new C0898u.a() { // from class: R2.s2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).p(dVar.f15329a.f14345g);
                }
            });
        }
        if (dVar2.f15329a.f14346h != dVar.f15329a.f14346h) {
            this.f15308d.h(8, new C0898u.a() { // from class: R2.t2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).w(dVar.f15329a.f14346h);
                }
            });
        }
        if (dVar2.f15329a.f14347i != dVar.f15329a.f14347i) {
            this.f15308d.h(9, new C0898u.a() { // from class: R2.u2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).L(dVar.f15329a.f14347i);
                }
            });
        }
        if (!dVar2.f15329a.f14353o.equals(dVar.f15329a.f14353o)) {
            this.f15308d.h(20, new C0898u.a() { // from class: R2.v2
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).X(dVar.f15329a.f14353o);
                }
            });
        }
        if (!dVar2.f15329a.f14355q.equals(dVar.f15329a.f14355q)) {
            this.f15308d.h(29, new C0898u.a() { // from class: R2.U1
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).a0(dVar.f15329a.f14355q);
                }
            });
        }
        H6 h10 = dVar2.f15329a;
        int i10 = h10.f14356r;
        H6 h11 = dVar.f15329a;
        if (i10 != h11.f14356r || h10.f14357s != h11.f14357s) {
            this.f15308d.h(30, new C0898u.a() { // from class: R2.V1
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    C1439w2.W0(dVar, (D1.N.d) obj);
                }
            });
        }
        if (!dVar2.f15331c.equals(dVar.f15331c)) {
            this.f15308d.h(13, new C0898u.a() { // from class: R2.W1
                @Override // G1.C0898u.a
                public final void c(Object obj) {
                    ((D1.N.d) obj).I(dVar.f15331c);
                }
            });
        }
        if (!dVar2.f15330b.equals(dVar.f15330b)) {
            P1().a1(new InterfaceC0891m() { // from class: R2.X1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((A.c) obj).J(this.f14811a.P1(), dVar.f15330b);
                }
            });
        }
        if (!dVar2.f15332d.equals(dVar.f15332d)) {
            P1().a1(new InterfaceC0891m() { // from class: R2.Y1
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    C1439w2.c1(this.f14824a, dVar, (A.c) obj);
                }
            });
        }
        if (dVar.f15334f != null) {
            P1().a1(new InterfaceC0891m() { // from class: R2.a2
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    ((A.c) obj).N(this.f14860a.P1(), dVar.f15334f);
                }
            });
        }
        this.f15308d.f();
    }

    private void d2(d dVar, Integer num, Integer num2) {
        c2(false, this.f15318n, false, dVar, num, num2);
    }

    public static /* synthetic */ void h1(C1439w2 c1439w2, AtomicInteger atomicInteger, List list, List list2, int i10) {
        c1439w2.getClass();
        if (atomicInteger.incrementAndGet() == list.size()) {
            c1439w2.S1(list2, list, i10);
        }
    }

    public static /* synthetic */ void n1(d dVar, D1.N.d dVar2) {
        H6 h10 = dVar.f15329a;
        dVar2.M(h10.f14348j, h10.f14349k);
    }

    @Override // R2.A.d
    public void A(int i10) {
        int iW = W();
        int i11 = i0().f3270c;
        if (i11 == 0 || iW + 1 <= i11) {
            H6 h6D = this.f15321q.f15329a.d(iW + 1, A0());
            d dVar = this.f15321q;
            d2(new d(h6D, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.b(1, i10);
    }

    @Override // R2.A.d
    public boolean A0() {
        H6 h10 = this.f15321q.f15329a;
        if (h10.f14355q.f3268a == 1) {
            return h10.f14357s;
        }
        S2.j jVar = this.f15314j;
        return jVar != null && AbstractC1412t.m(jVar.i());
    }

    @Override // R2.A.d
    public void B(int i10, int i11, List list) {
        AbstractC0879a.a(i10 >= 0 && i10 <= i11);
        int iT = ((J6) this.f15321q.f15329a.f14348j).t();
        if (i10 > iT) {
            return;
        }
        int iMin = Math.min(i11, iT);
        r0(iMin, list);
        E(i10, iMin);
    }

    @Override // R2.A.d
    public boolean B0() {
        return this.f15321q.f15329a.f14347i;
    }

    @Override // R2.A.d
    public void C(int i10) {
        E(i10, i10 + 1);
    }

    @Override // R2.A.d
    public long C0() {
        return t0();
    }

    @Override // R2.A.d
    public void D(D1.N.d dVar) {
        this.f15308d.c(dVar);
    }

    @Override // R2.A.d
    public void D0(int i10) {
        j0(i10, 1);
    }

    @Override // R2.A.d
    public void E(int i10, int i11) {
        AbstractC0879a.a(i10 >= 0 && i11 >= i10);
        int iT = S().t();
        int iMin = Math.min(i11, iT);
        if (i10 >= iT || i10 == iMin) {
            return;
        }
        J6 j6E = ((J6) this.f15321q.f15329a.f14348j).E(i10, iMin);
        int iD1 = D1(w0(), i10, iMin);
        if (iD1 == -1) {
            iD1 = G1.Y.r(i10, 0, j6E.t() - 1);
            AbstractC0899v.i("MCImplLegacy", "Currently playing item is removed. Assumes item at " + iD1 + " is the new current item");
        }
        H6 h6V = this.f15321q.f15329a.v(j6E, iD1, 0);
        d dVar = this.f15321q;
        d2(new d(h6V, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        if (X1()) {
            while (i10 < iMin && i10 < this.f15318n.f15338d.size()) {
                this.f15314j.t(((S2.n.h) this.f15318n.f15338d.get(i10)).c());
                i10++;
            }
        }
    }

    @Override // R2.A.d
    public void E0() {
        this.f15314j.p().a();
    }

    @Override // R2.A.d
    public void F() {
        this.f15314j.p().r();
    }

    @Override // R2.A.d
    public void F0() {
        this.f15314j.p().k();
    }

    @Override // R2.A.d
    public D1.L G() {
        return this.f15321q.f15329a.f14339a;
    }

    @Override // R2.A.d
    public D1.G G0() {
        D1.A aC = this.f15321q.f15329a.C();
        return aC == null ? D1.G.f2813K : aC.f2672e;
    }

    @Override // R2.A.d
    public void H(boolean z10) {
        H6 h10 = this.f15321q.f15329a;
        if (h10.f14358t == z10) {
            return;
        }
        this.f15322r = G6.e(h10, this.f15322r, this.f15323s, P1().X0());
        this.f15323s = SystemClock.elapsedRealtime();
        H6 h6J = this.f15321q.f15329a.j(z10, 1, 0);
        d dVar = this.f15321q;
        d2(new d(h6J, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        if (X1() && U1()) {
            if (z10) {
                this.f15314j.p().c();
            } else {
                this.f15314j.p().b();
            }
        }
    }

    @Override // R2.A.d
    public long H0() {
        long jE = G6.e(this.f15321q.f15329a, this.f15322r, this.f15323s, P1().X0());
        this.f15322r = jE;
        return jE;
    }

    @Override // R2.A.d
    public void I() {
        this.f15314j.p().q();
    }

    @Override // R2.A.d
    public long I0() {
        return this.f15321q.f15329a.f14334A;
    }

    @Override // R2.A.d
    public void J(C0720b c0720b, boolean z10) {
        AbstractC0899v.i("MCImplLegacy", "Legacy session doesn't support setting audio attributes remotely");
    }

    @Override // R2.A.d
    public void J0(D1.A a10, long j10) {
        m0(AbstractC1937u.G(a10), 0, j10);
    }

    @Override // R2.A.d
    public void K(int i10) {
        int iW = W() - 1;
        if (iW >= i0().f3269b) {
            H6 h6D = this.f15321q.f15329a.d(iW, A0());
            d dVar = this.f15321q;
            d2(new d(h6D, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.b(-1, i10);
    }

    @Override // R2.A.d
    public P6 K0() {
        return this.f15321q.f15330b;
    }

    @Override // R2.A.d
    public D1.e0 L() {
        return D1.e0.f3209b;
    }

    @Override // R2.A.d
    public com.google.common.util.concurrent.o L0(O6 o10, Bundle bundle) {
        if (this.f15321q.f15330b.c(o10)) {
            this.f15314j.p().m(o10.f14647b, bundle);
            return com.google.common.util.concurrent.i.d(new S6(0));
        }
        com.google.common.util.concurrent.v vVarI = com.google.common.util.concurrent.v.I();
        this.f15314j.u(o10.f14647b, bundle, new a(P1().f14081e, vVarI));
        return vVarI;
    }

    @Override // R2.A.d
    public boolean M() {
        return this.f15317m;
    }

    @Override // R2.A.d
    public Bundle M0() {
        return this.f15312h;
    }

    @Override // R2.A.d
    public F1.e N() {
        AbstractC0899v.i("MCImplLegacy", "Session doesn't support getting Cue");
        return F1.e.f5048d;
    }

    @Override // R2.A.d
    public void O(D1.N.d dVar) {
        this.f15308d.j(dVar);
    }

    public S2.e O1() {
        return this.f15315k;
    }

    @Override // R2.A.d
    public int P() {
        return -1;
    }

    A P1() {
        return this.f15306b;
    }

    @Override // R2.A.d
    public void Q(boolean z10) {
        r(z10, 1);
    }

    @Override // R2.A.d
    public int R() {
        return 0;
    }

    @Override // R2.A.d
    public D1.V S() {
        return this.f15321q.f15329a.f14348j;
    }

    @Override // R2.A.d
    public void T() {
        A(1);
    }

    @Override // R2.A.d
    public D1.a0 U() {
        return D1.a0.f3080F;
    }

    @Override // R2.A.d
    public void V() {
        this.f15314j.p().q();
    }

    @Override // R2.A.d
    public int W() {
        H6 h10 = this.f15321q.f15329a;
        if (h10.f14355q.f3268a == 1) {
            return h10.f14356r;
        }
        S2.j jVar = this.f15314j;
        if (jVar != null) {
            return AbstractC1412t.i(jVar.i());
        }
        return 0;
    }

    @Override // R2.A.d
    public long X() {
        return -9223372036854775807L;
    }

    @Override // R2.A.d
    public void Y(int i10, long j10) {
        Z1(i10, j10);
    }

    void Y1() {
        if (this.f15316l || this.f15317m) {
            return;
        }
        this.f15317m = true;
        T1(true, new e(this.f15314j.i(), I1(this.f15314j.j()), this.f15314j.g(), H1(this.f15314j.k()), this.f15314j.l(), this.f15314j.n(), this.f15314j.o(), this.f15314j.d()));
    }

    @Override // R2.A.d
    public D1.N.b Z() {
        return this.f15321q.f15331c;
    }

    @Override // R2.A.d
    public void a() {
        if (this.f15316l) {
            return;
        }
        this.f15316l = true;
        S2.e eVar = this.f15315k;
        if (eVar != null) {
            eVar.b();
            this.f15315k = null;
        }
        S2.j jVar = this.f15314j;
        if (jVar != null) {
            jVar.w(this.f15309e);
            this.f15309e.r();
            this.f15314j = null;
        }
        this.f15317m = false;
        this.f15308d.i();
    }

    @Override // R2.A.d
    public boolean a0() {
        return this.f15321q.f15329a.f14358t;
    }

    public void a2(D1.A a10) {
        J0(a10, -9223372036854775807L);
    }

    @Override // R2.A.d
    public void b() {
        if (this.f15307c.h() == 0) {
            G1((S2.n.j) AbstractC0879a.i(this.f15307c.a()));
        } else {
            F1();
        }
    }

    @Override // R2.A.d
    public void b0(boolean z10) {
        if (z10 != B0()) {
            H6 h6T = this.f15321q.f15329a.t(z10);
            d dVar = this.f15321q;
            d2(new d(h6T, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.p().p(AbstractC1412t.M(z10));
    }

    public void b2(List list) {
        m0(list, 0, -9223372036854775807L);
    }

    @Override // R2.A.d
    public int c() {
        return this.f15321q.f15329a.f14363y;
    }

    @Override // R2.A.d
    public long c0() {
        return this.f15321q.f15329a.f14336C;
    }

    @Override // R2.A.d
    public boolean d() {
        return false;
    }

    @Override // R2.A.d
    public long d0() {
        return getDuration();
    }

    @Override // R2.A.d
    public D1.M e() {
        return this.f15321q.f15329a.f14345g;
    }

    @Override // R2.A.d
    public int e0() {
        return w0();
    }

    @Override // R2.A.d
    public void f(D1.M m10) {
        if (!m10.equals(e())) {
            H6 h6K = this.f15321q.f15329a.k(m10);
            d dVar = this.f15321q;
            d2(new d(h6K, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.p().n(m10.f2942a);
    }

    @Override // R2.A.d
    public D1.i0 f0() {
        AbstractC0899v.i("MCImplLegacy", "Session doesn't support getting VideoSize");
        return D1.i0.f3228e;
    }

    @Override // R2.A.d
    public void g() {
        H6 h10 = this.f15321q.f15329a;
        if (h10.f14363y != 1) {
            return;
        }
        H6 h6L = h10.l(h10.f14348j.u() ? 4 : 2, null);
        d dVar = this.f15321q;
        d2(new d(h6L, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        if (U1()) {
            W1();
        }
    }

    @Override // R2.A.d
    public float g0() {
        return 1.0f;
    }

    @Override // R2.A.d
    public long getDuration() {
        return this.f15321q.f15329a.f14341c.f14718d;
    }

    @Override // R2.A.d
    public void h(float f10) {
        if (f10 != e().f2942a) {
            H6 h6K = this.f15321q.f15329a.k(new D1.M(f10));
            d dVar = this.f15321q;
            d2(new d(h6K, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.p().n(f10);
    }

    @Override // R2.A.d
    public C0720b h0() {
        return this.f15321q.f15329a.f14353o;
    }

    @Override // R2.A.d
    public void i() {
        H(true);
    }

    @Override // R2.A.d
    public C0733o i0() {
        return this.f15321q.f15329a.f14355q;
    }

    @Override // R2.A.d
    public void j(int i10) {
        if (i10 != k()) {
            H6 h6P = this.f15321q.f15329a.p(i10);
            d dVar = this.f15321q;
            d2(new d(h6P, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.p().o(AbstractC1412t.L(i10));
    }

    @Override // R2.A.d
    public void j0(int i10, int i11) {
        C0733o c0733oI0 = i0();
        int i12 = c0733oI0.f3269b;
        int i13 = c0733oI0.f3270c;
        if (i12 <= i10 && (i13 == 0 || i10 <= i13)) {
            H6 h6D = this.f15321q.f15329a.d(i10, A0());
            d dVar = this.f15321q;
            d2(new d(h6D, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.v(i10, i11);
    }

    @Override // R2.A.d
    public int k() {
        return this.f15321q.f15329a.f14346h;
    }

    @Override // R2.A.d
    public boolean k0() {
        return this.f15317m;
    }

    @Override // R2.A.d
    public void l(long j10) {
        Z1(w0(), j10);
    }

    @Override // R2.A.d
    public int l0() {
        return -1;
    }

    @Override // R2.A.d
    public void m(float f10) {
        AbstractC0899v.i("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // R2.A.d
    public void m0(List list, int i10, long j10) {
        if (list.isEmpty()) {
            s();
            return;
        }
        H6 h6W = this.f15321q.f15329a.w(J6.f14439g.D(0, list), L1(K1(i10, (D1.A) list.get(i10), j10 == -9223372036854775807L ? 0L : j10, false), false, -9223372036854775807L, 0L, 0, 0L), 0);
        d dVar = this.f15321q;
        d2(new d(h6W, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        if (X1()) {
            W1();
        }
    }

    @Override // R2.A.d
    public void n(Surface surface) {
        AbstractC0899v.i("MCImplLegacy", "Session doesn't support setting Surface");
    }

    @Override // R2.A.d
    public void n0(int i10) {
        Z1(i10, 0L);
    }

    @Override // R2.A.d
    public boolean o() {
        return this.f15321q.f15329a.f14341c.f14716b;
    }

    @Override // R2.A.d
    public long o0() {
        return this.f15321q.f15329a.f14335B;
    }

    @Override // R2.A.d
    public void p(D1.G g10) {
        AbstractC0899v.i("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    @Override // R2.A.d
    public boolean p0() {
        return this.f15317m;
    }

    @Override // R2.A.d
    public void pause() {
        H(false);
    }

    @Override // R2.A.d
    public long q() {
        return this.f15321q.f15329a.f14341c.f14721g;
    }

    @Override // R2.A.d
    public long q0() {
        return H0();
    }

    @Override // R2.A.d
    public void r(boolean z10, int i10) {
        if (z10 != A0()) {
            H6 h6D = this.f15321q.f15329a.d(W(), z10);
            d dVar = this.f15321q;
            d2(new d(h6D, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        }
        this.f15314j.b(z10 ? -100 : 100, i10);
    }

    @Override // R2.A.d
    public void r0(int i10, List list) {
        AbstractC0879a.a(i10 >= 0);
        if (list.isEmpty()) {
            return;
        }
        J6 j10 = (J6) this.f15321q.f15329a.f14348j;
        if (j10.u()) {
            b2(list);
            return;
        }
        int iMin = Math.min(i10, S().t());
        H6 h6V = this.f15321q.f15329a.v(j10.D(iMin, list), C1(w0(), iMin, list.size()), 0);
        d dVar = this.f15321q;
        d2(new d(h6V, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        if (X1()) {
            A1(list, iMin);
        }
    }

    @Override // R2.A.d
    public void s() {
        E(0, Integer.MAX_VALUE);
    }

    @Override // R2.A.d
    public void s0(D1.A a10, boolean z10) {
        a2(a10);
    }

    @Override // R2.A.d
    public void stop() {
        H6 h10 = this.f15321q.f15329a;
        if (h10.f14363y == 1) {
            return;
        }
        R6 r10 = h10.f14341c;
        D1.N.e eVar = r10.f14715a;
        long j10 = r10.f14718d;
        long j11 = eVar.f2964g;
        H6 h6S = h10.s(L1(eVar, false, j10, j11, G6.c(j11, j10), 0L));
        H6 h11 = this.f15321q.f15329a;
        if (h11.f14363y != 1) {
            h6S = h6S.l(1, h11.f14339a);
        }
        H6 h12 = h6S;
        d dVar = this.f15321q;
        d2(new d(h12, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        this.f15314j.p().t();
    }

    @Override // R2.A.d
    public int t() {
        return this.f15321q.f15329a.f14341c.f14720f;
    }

    @Override // R2.A.d
    public long t0() {
        return this.f15321q.f15329a.f14341c.f14719e;
    }

    @Override // R2.A.d
    public void u() {
        this.f15314j.p().r();
    }

    @Override // R2.A.d
    public D1.G u0() {
        return this.f15321q.f15329a.f14351m;
    }

    @Override // R2.A.d
    public void v() {
        Z1(w0(), 0L);
    }

    @Override // R2.A.d
    public boolean v0() {
        return this.f15321q.f15329a.f14360v;
    }

    @Override // R2.A.d
    public void w(List list, boolean z10) {
        b2(list);
    }

    @Override // R2.A.d
    public int w0() {
        return this.f15321q.f15329a.f14341c.f14715a.f2960c;
    }

    @Override // R2.A.d
    public void x0(int i10, int i11) {
        y0(i10, i10 + 1, i11);
    }

    @Override // R2.A.d
    public void y() {
        K(1);
    }

    @Override // R2.A.d
    public void y0(int i10, int i11, int i12) {
        AbstractC0879a.a(i10 >= 0 && i10 <= i11 && i12 >= 0);
        J6 j10 = (J6) this.f15321q.f15329a.f14348j;
        int iT = j10.t();
        int iMin = Math.min(i11, iT);
        int i13 = iMin - i10;
        int i14 = iT - i13;
        int i15 = i14 - 1;
        int iMin2 = Math.min(i12, i14);
        if (i10 >= iT || i10 == iMin || i10 == iMin2) {
            return;
        }
        int iD1 = D1(w0(), i10, iMin);
        if (iD1 == -1) {
            iD1 = G1.Y.r(i10, 0, i15);
            AbstractC0899v.i("MCImplLegacy", "Currently playing item will be removed and added back to mimic move. Assumes item at " + iD1 + " would be the new current item");
        }
        H6 h6V = this.f15321q.f15329a.v(j10.B(i10, iMin, iMin2), C1(iD1, iMin2, i13), 0);
        d dVar = this.f15321q;
        d2(new d(h6V, dVar.f15330b, dVar.f15331c, dVar.f15332d, dVar.f15333e, null), null, null);
        if (X1()) {
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < i13; i16++) {
                arrayList.add((S2.n.h) this.f15318n.f15338d.get(i10));
                this.f15314j.t(((S2.n.h) this.f15318n.f15338d.get(i10)).c());
            }
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                this.f15314j.a(((S2.n.h) arrayList.get(i17)).c(), i17 + iMin2);
            }
        }
    }

    @Override // R2.A.d
    public void z(int i10, D1.A a10) {
        B(i10, i10 + 1, AbstractC1937u.G(a10));
    }

    @Override // R2.A.d
    public void z0(List list) {
        r0(Integer.MAX_VALUE, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2.w2$d */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final H6 f15329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final P6 f15330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final D1.N.b f15331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC1937u f15332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f15333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Q6 f15334f;

        public d() {
            this.f15329a = H6.f14301F.u(J6.f14439g);
            this.f15330b = P6.f14661b;
            this.f15331c = D1.N.b.f2945b;
            this.f15332d = AbstractC1937u.F();
            this.f15333e = Bundle.EMPTY;
            this.f15334f = null;
        }

        public d(H6 h10, P6 p10, D1.N.b bVar, AbstractC1937u abstractC1937u, Bundle bundle, Q6 q10) {
            this.f15329a = h10;
            this.f15330b = p10;
            this.f15331c = bVar;
            this.f15332d = abstractC1937u;
            this.f15333e = bundle == null ? Bundle.EMPTY : bundle;
            this.f15334f = q10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2.w2$e */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S2.j.e f15335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S2.v f15336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final S2.m f15337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f15338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CharSequence f15339e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f15340f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f15341g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Bundle f15342h;

        public e() {
            this.f15335a = null;
            this.f15336b = null;
            this.f15337c = null;
            this.f15338d = Collections.EMPTY_LIST;
            this.f15339e = null;
            this.f15340f = 0;
            this.f15341g = 0;
            this.f15342h = Bundle.EMPTY;
        }

        public e a(S2.v vVar, int i10, int i11) {
            return new e(this.f15335a, vVar, this.f15337c, this.f15338d, this.f15339e, i10, i11, this.f15342h);
        }

        public e b(S2.m mVar) {
            return new e(this.f15335a, this.f15336b, mVar, this.f15338d, this.f15339e, this.f15340f, this.f15341g, this.f15342h);
        }

        public e c(S2.j.e eVar) {
            return new e(eVar, this.f15336b, this.f15337c, this.f15338d, this.f15339e, this.f15340f, this.f15341g, this.f15342h);
        }

        public e d(S2.v vVar) {
            return new e(this.f15335a, vVar, this.f15337c, this.f15338d, this.f15339e, this.f15340f, this.f15341g, this.f15342h);
        }

        public e e(List list) {
            return new e(this.f15335a, this.f15336b, this.f15337c, list, this.f15339e, this.f15340f, this.f15341g, this.f15342h);
        }

        public e f(CharSequence charSequence) {
            return new e(this.f15335a, this.f15336b, this.f15337c, this.f15338d, charSequence, this.f15340f, this.f15341g, this.f15342h);
        }

        public e g(int i10) {
            return new e(this.f15335a, this.f15336b, this.f15337c, this.f15338d, this.f15339e, i10, this.f15341g, this.f15342h);
        }

        public e h(Bundle bundle) {
            return new e(this.f15335a, this.f15336b, this.f15337c, this.f15338d, this.f15339e, this.f15340f, this.f15341g, bundle);
        }

        public e i(int i10) {
            return new e(this.f15335a, this.f15336b, this.f15337c, this.f15338d, this.f15339e, this.f15340f, i10, this.f15342h);
        }

        public e(S2.j.e eVar, S2.v vVar, S2.m mVar, List list, CharSequence charSequence, int i10, int i11, Bundle bundle) {
            this.f15335a = eVar;
            this.f15336b = vVar;
            this.f15337c = mVar;
            this.f15338d = (List) AbstractC0879a.e(list);
            this.f15339e = charSequence;
            this.f15340f = i10;
            this.f15341g = i11;
            this.f15342h = bundle == null ? Bundle.EMPTY : bundle;
        }

        public e(e eVar) {
            this.f15335a = eVar.f15335a;
            this.f15336b = eVar.f15336b;
            this.f15337c = eVar.f15337c;
            this.f15338d = eVar.f15338d;
            this.f15339e = eVar.f15339e;
            this.f15340f = eVar.f15340f;
            this.f15341g = eVar.f15341g;
            this.f15342h = eVar.f15342h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V1(Future future) {
    }

    @Override // R2.A.d
    public void x(D1.a0 a0Var) {
    }
}
