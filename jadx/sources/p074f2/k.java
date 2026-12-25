package p074f2;

import D1.C0739v;
import D1.V;
import D1.g0;
import D1.i0;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.AbstractC0902y;
import G1.I;
import G1.Y;
import L1.C0965b;
import L1.C0966c;
import L1.F;
import L1.L;
import U1.A;
import U1.E;
import U1.InterfaceC1507q;
import U1.N;
import U1.s;
import U1.t;
import Z1.D;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.C1851s;
import androidx.media3.exoplayer.N0;
import androidx.media3.exoplayer.O0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.common.util.concurrent.r;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public class k extends A implements t.b {

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    private static final int[] f35222S1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    private static boolean f35223T1;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    private static boolean f35224U1;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    private int f35225A1;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    private int f35226B1;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private L f35227C1;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    private boolean f35228D1;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    private long f35229E1;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    private int f35230F1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    private long f35231G1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    private i0 f35232H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    private i0 f35233I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    private int f35234J1;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    private boolean f35235K1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    private int f35236L1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    f f35237M1;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    private s f35238N1;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    private long f35239O1;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    private long f35240P1;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    private boolean f35241Q1;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    private int f35242R1;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private final Context f35243Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final boolean f35244a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final I.a f35245b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final int f35246c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final boolean f35247d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private final t f35248e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private final t.a f35249f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private final C2384a f35250g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private final long f35251h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final u f35252i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private final PriorityQueue f35253j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final boolean f35254k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private e f35255l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f35256m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private boolean f35257n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private J f35258o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f35259p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private int f35260q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private List f35261r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private Surface f35262s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private m f35263t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private I f35264u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f35265v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private int f35266w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f35267x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private long f35268y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private int f35269z1;

    class b implements J.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1507q f35271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f35272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f35273c;

        b(InterfaceC1507q interfaceC1507q, int i10, long j10) {
            this.f35271a = interfaceC1507q;
            this.f35272b = i10;
            this.f35273c = j10;
        }

        @Override // f2.J.b
        public void a(long j10) {
            k.this.X2(this.f35271a, this.f35272b, this.f35273c, j10);
        }

        @Override // f2.J.b
        public void b() {
            k.this.k3(this.f35271a, this.f35272b, this.f35273c);
        }
    }

    private static final class c {
        public static boolean a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i10 == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f35275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f35276b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC1507q.b f35278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f35279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f35280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Handler f35281g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private I f35282h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f35283i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private J f35285k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f35286l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f35288n;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private E f35277c = E.f17242a;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f35284j = 30.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f35287m = -9223372036854775807L;

        public d(Context context) {
            this.f35275a = context;
            this.f35278d = InterfaceC1507q.b.a(context);
        }

        public k n() {
            AbstractC0879a.g(!this.f35276b);
            Handler handler = this.f35281g;
            AbstractC0879a.g((handler == null && this.f35282h == null) || !(handler == null || this.f35282h == null));
            this.f35276b = true;
            return new k(this);
        }

        public d o(boolean z10) {
            this.f35288n = z10;
            return this;
        }

        public d p(long j10) {
            this.f35287m = j10;
            return this;
        }

        public d q(boolean z10) {
            this.f35286l = z10;
            return this;
        }

        public d r(long j10) {
            this.f35279e = j10;
            return this;
        }

        public d s(InterfaceC1507q.b bVar) {
            this.f35278d = bVar;
            return this;
        }

        public d t(boolean z10) {
            this.f35280f = z10;
            return this;
        }

        public d u(Handler handler) {
            this.f35281g = handler;
            return this;
        }

        public d v(I i10) {
            this.f35282h = i10;
            return this;
        }

        public d w(int i10) {
            this.f35283i = i10;
            return this;
        }

        public d x(E e10) {
            this.f35277c = e10;
            return this;
        }
    }

    protected static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35291c;

        public e(int i10, int i11, int i12) {
            this.f35289a = i10;
            this.f35290b = i11;
            this.f35291c = i12;
        }
    }

    private final class f implements InterfaceC1507q.d, Handler.Callback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Handler f35292q;

        public f(InterfaceC1507q interfaceC1507q) {
            Handler handlerD = Y.D(this);
            this.f35292q = handlerD;
            interfaceC1507q.p(this, handlerD);
        }

        private void b(long j10) {
            k kVar = k.this;
            if (this != kVar.f35237M1 || kVar.O0() == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                k.this.U2();
                return;
            }
            try {
                k.this.T2(j10);
            } catch (C1851s e10) {
                k.this.R1(e10);
            }
        }

        @Override // U1.InterfaceC1507q.d
        public void a(InterfaceC1507q interfaceC1507q, long j10, long j11) {
            if (Build.VERSION.SDK_INT >= 30) {
                b(j10);
            } else {
                this.f35292q.sendMessageAtFrontOfQueue(Message.obtain(this.f35292q, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(Y.y1(message.arg1, message.arg2));
            return true;
        }
    }

    protected k(d dVar) {
        super(2, dVar.f35278d, dVar.f35277c, dVar.f35280f, dVar.f35284j);
        Context applicationContext = dVar.f35275a.getApplicationContext();
        this.f35243Z0 = applicationContext;
        this.f35246c1 = dVar.f35283i;
        this.f35258o1 = dVar.f35285k;
        this.f35245b1 = new I.a(dVar.f35281g, dVar.f35282h);
        this.f35244a1 = this.f35258o1 == null;
        this.f35248e1 = new t(applicationContext, this, dVar.f35279e);
        this.f35249f1 = new t.a();
        this.f35247d1 = t2();
        this.f35264u1 = I.f6114c;
        this.f35266w1 = 1;
        this.f35267x1 = 0;
        this.f35232H1 = i0.f3228e;
        this.f35236L1 = 0;
        this.f35233I1 = null;
        this.f35234J1 = -1000;
        this.f35239O1 = -9223372036854775807L;
        this.f35240P1 = -9223372036854775807L;
        this.f35250g1 = dVar.f35286l ? new C2384a() : null;
        this.f35253j1 = new PriorityQueue();
        if (dVar.f35287m != -9223372036854775807L) {
            this.f35251h1 = -dVar.f35287m;
            this.f35252i1 = new u(1.0f);
        } else {
            this.f35251h1 = -9223372036854775807L;
            this.f35252i1 = null;
        }
        this.f35254k1 = dVar.f35288n;
        this.f35227C1 = null;
    }

    private static List A2(Context context, E e10, C0739v c0739v, boolean z10, boolean z11) {
        String str = c0739v.f3357o;
        if (str == null) {
            return AbstractC1937u.F();
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !c.a(context)) {
            List listG = N.g(e10, c0739v, z10, z11);
            if (!listG.isEmpty()) {
                return listG;
            }
        }
        return N.m(e10, c0739v, z10, z11);
    }

    protected static int B2(t tVar, C0739v c0739v) {
        if (c0739v.f3358p == -1) {
            return x2(tVar, c0739v);
        }
        int size = c0739v.f3360r.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) c0739v.f3360r.get(i10)).length;
        }
        return c0739v.f3358p + length;
    }

    private static int C2(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    private Surface E2(t tVar) {
        J j10 = this.f35258o1;
        if (j10 != null) {
            return j10.p();
        }
        Surface surface = this.f35262s1;
        if (surface != null) {
            return surface;
        }
        if (i3(tVar)) {
            return null;
        }
        AbstractC0879a.g(j3(tVar));
        m mVar = this.f35263t1;
        if (mVar != null && mVar.f35296q != tVar.f17331g) {
            W2();
        }
        if (this.f35263t1 == null) {
            this.f35263t1 = m.c(this.f35243Z0, tVar.f17331g);
        }
        return this.f35263t1;
    }

    private boolean F2(t tVar) {
        if (this.f35258o1 != null) {
            return true;
        }
        Surface surface = this.f35262s1;
        return (surface != null && surface.isValid()) || i3(tVar) || j3(tVar);
    }

    private boolean G2(K1.f fVar) {
        return fVar.f8133v < Y();
    }

    private boolean H2(K1.f fVar) {
        if (j() || fVar.r() || this.f35240P1 == -9223372036854775807L) {
            return true;
        }
        return this.f35240P1 - (fVar.f8133v - Z0()) <= 100000;
    }

    private void J2() {
        if (this.f35269z1 > 0) {
            long jE = U().e();
            this.f35245b1.n(this.f35269z1, jE - this.f35268y1);
            this.f35269z1 = 0;
            this.f35268y1 = jE;
        }
    }

    private void K2() {
        if (!this.f35248e1.g() || this.f35262s1 == null) {
            return;
        }
        S2();
    }

    private void L2() {
        int i10 = this.f35230F1;
        if (i10 != 0) {
            this.f35245b1.r(this.f35229E1, i10);
            this.f35229E1 = 0L;
            this.f35230F1 = 0;
        }
    }

    private void M2(i0 i0Var) {
        if (i0Var.equals(i0.f3228e) || i0Var.equals(this.f35233I1)) {
            return;
        }
        this.f35233I1 = i0Var;
        this.f35245b1.t(i0Var);
    }

    private void N2() {
        Surface surface = this.f35262s1;
        if (surface == null || !this.f35265v1) {
            return;
        }
        this.f35245b1.q(surface);
    }

    private void O2() {
        i0 i0Var = this.f35233I1;
        if (i0Var != null) {
            this.f35245b1.t(i0Var);
        }
    }

    private void P2(MediaFormat mediaFormat) {
        if (this.f35258o1 == null || Y.L0(this.f35243Z0)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void Q2() {
        if (this.f35235K1) {
            int i10 = Build.VERSION.SDK_INT;
            InterfaceC1507q interfaceC1507qO0 = O0();
            if (interfaceC1507qO0 == null) {
                return;
            }
            this.f35237M1 = new f(interfaceC1507qO0);
            if (i10 >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                interfaceC1507qO0.d(bundle);
            }
        }
    }

    private void R2(long j10, long j11, C0739v c0739v) {
        s sVar = this.f35238N1;
        if (sVar != null) {
            sVar.e(j10, j11, c0739v, U0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S2() {
        this.f35245b1.q(this.f35262s1);
        this.f35265v1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U2() {
        Q1();
    }

    private void V2(InterfaceC1507q interfaceC1507q, int i10, long j10, C0739v c0739v) {
        k kVar;
        long jG = this.f35249f1.g();
        long jF = this.f35249f1.f();
        if (h3() && jG == this.f35231G1) {
            k3(interfaceC1507q, i10, j10);
            kVar = this;
        } else {
            kVar = this;
            kVar.R2(j10, jG, c0739v);
            kVar.Y2(interfaceC1507q, i10, j10, jG);
            jG = jG;
        }
        q3(jF);
        kVar.f35231G1 = jG;
    }

    private void W2() {
        m mVar = this.f35263t1;
        if (mVar != null) {
            mVar.release();
            this.f35263t1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(InterfaceC1507q interfaceC1507q, int i10, long j10, long j11) {
        Y2(interfaceC1507q, i10, j10, j11);
    }

    private static void Z2(InterfaceC1507q interfaceC1507q, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        interfaceC1507q.d(bundle);
    }

    private void a3(Object obj) throws C1851s {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.f35262s1 == surface) {
            if (surface != null) {
                O2();
                N2();
                return;
            }
            return;
        }
        this.f35262s1 = surface;
        if (this.f35258o1 == null) {
            this.f35248e1.o(surface);
        }
        this.f35265v1 = false;
        int state = getState();
        InterfaceC1507q interfaceC1507qO0 = O0();
        if (interfaceC1507qO0 != null && this.f35258o1 == null) {
            t tVar = (t) AbstractC0879a.e(Q0());
            if (!F2(tVar) || this.f35256m1) {
                G1();
                o1();
            } else {
                b3(interfaceC1507qO0, E2(tVar));
            }
        }
        if (surface != null) {
            O2();
        } else {
            this.f35233I1 = null;
            J j10 = this.f35258o1;
            if (j10 != null) {
                j10.v();
            }
        }
        if (state == 2) {
            J j11 = this.f35258o1;
            if (j11 != null) {
                j11.x(true);
            } else {
                this.f35248e1.e(true);
            }
        }
        Q2();
    }

    private void b3(InterfaceC1507q interfaceC1507q, Surface surface) {
        int i10 = Build.VERSION.SDK_INT;
        if (surface != null) {
            c3(interfaceC1507q, surface);
        } else {
            if (i10 < 35) {
                throw new IllegalStateException();
            }
            s2(interfaceC1507q);
        }
    }

    private static int l3(Context context, E e10, C0739v c0739v) {
        boolean z10;
        int i10 = 0;
        if (!D1.I.t(c0739v.f3357o)) {
            return O0.t(0);
        }
        boolean z11 = c0739v.f3361s != null;
        List listA2 = A2(context, e10, c0739v, z11, false);
        if (z11 && listA2.isEmpty()) {
            listA2 = A2(context, e10, c0739v, false, false);
        }
        if (listA2.isEmpty()) {
            return O0.t(1);
        }
        if (!A.c2(c0739v)) {
            return O0.t(2);
        }
        t tVar = (t) listA2.get(0);
        boolean zP = tVar.p(c0739v);
        if (!zP) {
            int i11 = 1;
            while (true) {
                if (i11 >= listA2.size()) {
                    z10 = true;
                    break;
                }
                t tVar2 = (t) listA2.get(i11);
                if (tVar2.p(c0739v)) {
                    z10 = false;
                    zP = true;
                    tVar = tVar2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = zP ? 4 : 3;
        int i13 = tVar.s(c0739v) ? 16 : 8;
        int i14 = tVar.f17332h ? 64 : 0;
        int i15 = z10 ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(c0739v.f3357o) && !c.a(context)) {
            i15 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        }
        if (zP) {
            List listA3 = A2(context, e10, c0739v, z11, true);
            if (!listA3.isEmpty()) {
                t tVar3 = (t) N.n(listA3, c0739v).get(0);
                if (tVar3.p(c0739v) && tVar3.s(c0739v)) {
                    i10 = 32;
                }
            }
        }
        return O0.o(i12, i13, i10, i14, i15);
    }

    private void m3() {
        InterfaceC1507q interfaceC1507qO0 = O0();
        if (interfaceC1507qO0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f35234J1));
            interfaceC1507qO0.d(bundle);
        }
    }

    private void o3(long j10) {
        int i10 = 0;
        while (true) {
            Long l10 = (Long) this.f35253j1.peek();
            if (l10 == null || l10.longValue() >= j10) {
                break;
            }
            i10++;
            this.f35253j1.poll();
        }
        n3(i10, 0);
    }

    private void p3(D.b bVar) {
        V vC0 = c0();
        if (vC0.u()) {
            this.f35240P1 = -9223372036854775807L;
        } else {
            this.f35240P1 = vC0.l(((D.b) AbstractC0879a.e(bVar)).f19094a, new V.b()).k();
        }
    }

    private void q2() {
        this.f35258o1.s(new a(), r.a());
        s sVar = this.f35238N1;
        if (sVar != null) {
            this.f35258o1.n(sVar);
        }
        if (this.f35262s1 != null && !this.f35264u1.equals(I.f6114c)) {
            this.f35258o1.j(this.f35262s1, this.f35264u1);
        }
        this.f35258o1.t(this.f35267x1);
        this.f35258o1.h(b1());
        List list = this.f35261r1;
        if (list != null) {
            this.f35258o1.k(list);
        }
    }

    private static boolean t2() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean v2() {
        int i10 = Build.VERSION.SDK_INT;
        byte b10 = 7;
        if (i10 <= 28) {
            String str = Build.DEVICE;
            str.getClass();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i10 <= 27 && "HWEML".equals(Build.DEVICE)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.getClass();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i10 <= 26) {
                    String str3 = Build.DEVICE;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            if (!str3.equals("PGN528")) {
                                b10 = -1;
                            }
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            b10 = !str3.equals("A10-70L") ? (byte) -1 : (byte) 26;
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : (byte) 63;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str2.getClass();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                        case 1:
                        case 2:
                        case 3:
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public static int x2(t tVar, C0739v c0739v) {
        int i10 = c0739v.f3364v;
        int i11 = c0739v.f3365w;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = (String) AbstractC0879a.e(c0739v.f3357o);
        if ("video/dolby-vision".equals(str)) {
            Pair pairI = N.i(c0739v);
            if (pairI == null) {
                str = "video/hevc";
            } else {
                int iIntValue = ((Integer) pairI.first).intValue();
                if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                    str = "video/avc";
                } else if (iIntValue == 1024) {
                    str = "video/av01";
                } else {
                    str = "video/hevc";
                }
            }
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return C2(i10 * i11, 2);
            case "video/hevc":
                return Math.max(2097152, C2(i10 * i11, 2));
            case "video/avc":
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && tVar.f17331g)))) {
                    return -1;
                }
                return C2(Y.n(i10, 16) * Y.n(i11, 16) * IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, 2);
            case "video/x-vnd.on2.vp9":
                return C2(i10 * i11, 4);
            default:
                return -1;
        }
    }

    private static Point y2(t tVar, C0739v c0739v) {
        int i10 = c0739v.f3365w;
        int i11 = c0739v.f3364v;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f35222S1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            int i15 = z10 ? i14 : i13;
            if (!z10) {
                i13 = i14;
            }
            Point pointC = tVar.c(i15, i13);
            float f11 = c0739v.f3368z;
            if (pointC != null && tVar.v(pointC.x, pointC.y, f11)) {
                return pointC;
            }
        }
        return null;
    }

    @Override // f2.t.b
    public boolean A(long j10, long j11, long j12, boolean z10, boolean z11) {
        if (this.f35258o1 != null && this.f35244a1) {
            j11 -= w2();
        }
        return e3(j10, j12, z10) && I2(j11, z11);
    }

    @Override // U1.A
    protected s B0(Throwable th, t tVar) {
        return new C2393j(th, tVar, this.f35262s1);
    }

    @Override // U1.A
    protected boolean C1(long j10, long j11, InterfaceC1507q interfaceC1507q, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C0739v c0739v) {
        AbstractC0879a.e(interfaceC1507q);
        long jZ0 = j12 - Z0();
        o3(j12);
        J j13 = this.f35258o1;
        if (j13 != null) {
            if (!z10 || z11) {
                return j13.b(j12, new b(interfaceC1507q, i10, jZ0));
            }
            k3(interfaceC1507q, i10, jZ0);
            return true;
        }
        int iC = this.f35248e1.c(j12, j10, j11, a1(), z10, z11, this.f35249f1);
        u uVar = this.f35252i1;
        if (uVar != null && iC != 5 && iC != 4) {
            uVar.b(j12, this.f35249f1.f());
        }
        if (iC == 0) {
            long jA = U().a();
            R2(jZ0, jA, c0739v);
            X2(interfaceC1507q, i10, jZ0, jA);
            q3(this.f35249f1.f());
            return true;
        }
        if (iC == 1) {
            V2((InterfaceC1507q) AbstractC0879a.i(interfaceC1507q), i10, jZ0, c0739v);
            return true;
        }
        if (iC == 2) {
            u2(interfaceC1507q, i10, jZ0);
            q3(this.f35249f1.f());
            return true;
        }
        if (iC == 3) {
            k3(interfaceC1507q, i10, jZ0);
            q3(this.f35249f1.f());
            return true;
        }
        if (iC == 4 || iC == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iC));
    }

    protected MediaFormat D2(C0739v c0739v, String str, e eVar, float f10, boolean z10, int i10) {
        Pair pairI;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(Snapshot.WIDTH, c0739v.f3364v);
        mediaFormat.setInteger(Snapshot.HEIGHT, c0739v.f3365w);
        AbstractC0902y.e(mediaFormat, c0739v.f3360r);
        AbstractC0902y.c(mediaFormat, "frame-rate", c0739v.f3368z);
        AbstractC0902y.d(mediaFormat, "rotation-degrees", c0739v.f3326A);
        AbstractC0902y.b(mediaFormat, c0739v.f3330E);
        if ("video/dolby-vision".equals(c0739v.f3357o) && (pairI = N.i(c0739v)) != null) {
            AbstractC0902y.d(mediaFormat, "profile", ((Integer) pairI.first).intValue());
        }
        mediaFormat.setInteger("max-width", eVar.f35289a);
        mediaFormat.setInteger("max-height", eVar.f35290b);
        AbstractC0902y.d(mediaFormat, "max-input-size", eVar.f35291c);
        int i11 = Build.VERSION.SDK_INT;
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i10);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f35234J1));
        }
        return mediaFormat;
    }

    @Override // U1.A
    protected void H1() {
        J j10 = this.f35258o1;
        if (j10 != null) {
            j10.g();
        }
    }

    protected boolean I2(long j10, boolean z10) throws C1851s {
        int iR0 = r0(j10);
        if (iR0 == 0) {
            return false;
        }
        if (z10) {
            C0965b c0965b = this.f17188Q0;
            int i10 = c0965b.f8508d + iR0;
            c0965b.f8508d = i10;
            c0965b.f8510f += this.f35226B1;
            c0965b.f8508d = i10 + this.f35253j1.size();
        } else {
            this.f17188Q0.f8514j++;
            n3(iR0 + this.f35253j1.size(), this.f35226B1);
        }
        L0();
        J j11 = this.f35258o1;
        if (j11 != null) {
            j11.w(false);
        }
        return true;
    }

    @Override // U1.A, androidx.media3.exoplayer.N0
    public void J(float f10, float f11) throws C1851s {
        super.J(f10, f11);
        J j10 = this.f35258o1;
        if (j10 != null) {
            j10.h(f10);
        } else {
            this.f35248e1.p(f10);
        }
        u uVar = this.f35252i1;
        if (uVar != null) {
            uVar.e(f10);
        }
    }

    @Override // U1.A
    protected void J1() {
        super.J1();
        this.f35253j1.clear();
        this.f35226B1 = 0;
        this.f35242R1 = 0;
        this.f35228D1 = false;
        C2384a c2384a = this.f35250g1;
        if (c2384a != null) {
            c2384a.c();
        }
    }

    @Override // f2.t.b
    public boolean K(long j10, long j11, boolean z10) {
        return f3(j10, j11, z10);
    }

    @Override // U1.A
    protected int P0(K1.f fVar) {
        L l10;
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.f35254k1 || (((l10 = this.f35227C1) != null && l10.f8482h) || this.f35235K1)) && G2(fVar) && !H2(fVar)) ? 32 : 0;
        }
        return 0;
    }

    @Override // U1.A
    protected boolean S0() {
        return false;
    }

    @Override // U1.A
    protected float T0(float f10, C0739v c0739v, C0739v[] c0739vArr) {
        t tVarQ0;
        float fMax = -1.0f;
        for (C0739v c0739v2 : c0739vArr) {
            float f11 = c0739v2.f3368z;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        float f12 = fMax == -1.0f ? -1.0f : fMax * f10;
        if (this.f35227C1 == null || (tVarQ0 = Q0()) == null) {
            return f12;
        }
        float fG = tVarQ0.g(c0739v.f3364v, c0739v.f3365w);
        return f12 != -1.0f ? Math.max(f12, fG) : fG;
    }

    protected void T2(long j10) {
        g2(j10);
        M2(this.f35232H1);
        this.f17188Q0.f8509e++;
        K2();
        x1(j10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    @Override // U1.A
    protected boolean U1(K1.f fVar) {
        boolean z10;
        ByteBuffer byteBuffer;
        boolean z11 = false;
        if (H2(fVar)) {
            return false;
        }
        boolean zG2 = G2(fVar);
        u uVar = this.f35252i1;
        if (uVar != null) {
            long jC = uVar.c(fVar.f8133v);
            if (jC == -9223372036854775807L || jC >= this.f35251h1) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if ((!zG2 && !z10) || fVar.n()) {
            return false;
        }
        if (!fVar.s()) {
            if (this.f35250g1 != null && ((t) AbstractC0879a.e(Q0())).f17326b.equals("video/av01") && (byteBuffer = fVar.f8131t) != null) {
                boolean z12 = zG2 || this.f35242R1 <= 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                byteBufferAsReadOnlyBuffer.flip();
                int iD = this.f35250g1.d(byteBufferAsReadOnlyBuffer, z12);
                if (iD == 0) {
                    fVar.l();
                } else if (iD != byteBufferAsReadOnlyBuffer.limit() && ((e) AbstractC0879a.e(this.f35255l1)).f35291c + iD < byteBufferAsReadOnlyBuffer.capacity() && !fVar.A()) {
                    ((ByteBuffer) AbstractC0879a.e(fVar.f8131t)).position(iD);
                }
            }
            if (z11) {
                if (zG2) {
                    this.f17188Q0.f8508d++;
                    return z11;
                }
                this.f35253j1.add(Long.valueOf(fVar.f8133v));
                this.f35242R1++;
            }
            return z11;
        }
        fVar.l();
        z11 = true;
        if (z11) {
            if (zG2) {
                this.f17188Q0.f8508d++;
                return z11;
            }
            this.f35253j1.add(Long.valueOf(fVar.f8133v));
            this.f35242R1++;
        }
        return z11;
    }

    @Override // U1.A
    protected List V0(E e10, C0739v c0739v, boolean z10) {
        return N.n(A2(this.f35243Z0, e10, c0739v, z10, this.f35235K1), c0739v);
    }

    @Override // U1.A
    protected final boolean V1() {
        C0739v c0739vR0 = R0();
        L l10 = this.f35227C1;
        if (l10 == null) {
            return super.V1();
        }
        if (!l10.f8480f || this.f35228D1 || this.f35235K1) {
            return true;
        }
        return (c0739vR0 != null && c0739vR0.f3359q > 0) || f1() || X0() != -9223372036854775807L;
    }

    @Override // U1.A
    protected boolean W1(t tVar) {
        return F2(tVar);
    }

    @Override // U1.A
    protected InterfaceC1507q.a Y0(t tVar, C0739v c0739v, MediaCrypto mediaCrypto, float f10) {
        String str = tVar.f17327c;
        e eVarZ2 = z2(tVar, c0739v, a0());
        this.f35255l1 = eVarZ2;
        MediaFormat mediaFormatD2 = D2(c0739v, str, eVarZ2, f10, this.f35247d1, this.f35235K1 ? this.f35236L1 : 0);
        Surface surfaceE2 = E2(tVar);
        P2(mediaFormatD2);
        return InterfaceC1507q.a.b(tVar, mediaFormatD2, c0739v, surfaceE2, mediaCrypto);
    }

    @Override // U1.A
    protected final boolean Y1() {
        t tVarQ0 = Q0();
        if (this.f35258o1 == null || tVarQ0 == null || !(tVarQ0.f17325a.equals("c2.mtk.avc.decoder") || tVarQ0.f17325a.equals("c2.mtk.hevc.decoder"))) {
            return super.Y1();
        }
        return true;
    }

    protected void Y2(InterfaceC1507q interfaceC1507q, int i10, long j10, long j11) {
        G1.N.a("releaseOutputBuffer");
        interfaceC1507q.l(i10, j11);
        G1.N.b();
        this.f17188Q0.f8509e++;
        this.f35225A1 = 0;
        if (this.f35258o1 == null) {
            M2(this.f35232H1);
            K2();
        }
    }

    @Override // U1.A
    protected int b2(E e10, C0739v c0739v) {
        return l3(this.f35243Z0, e10, c0739v);
    }

    @Override // U1.A, androidx.media3.exoplayer.N0
    public boolean c() {
        if (!super.c()) {
            return false;
        }
        J j10 = this.f35258o1;
        return j10 == null || j10.c();
    }

    protected void c3(InterfaceC1507q interfaceC1507q, Surface surface) {
        interfaceC1507q.j(surface);
    }

    @Override // U1.A
    protected void d1(K1.f fVar) {
        if (this.f35257n1) {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(fVar.f8134w);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        Z2((InterfaceC1507q) AbstractC0879a.e(O0()), bArr);
                    }
                }
            }
        }
    }

    public void d3(List list) {
        if (list.equals(g0.f3225a)) {
            J j10 = this.f35258o1;
            if (j10 == null || !j10.d()) {
                return;
            }
            this.f35258o1.m();
            return;
        }
        this.f35261r1 = list;
        J j11 = this.f35258o1;
        if (j11 != null) {
            j11.k(list);
        }
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        this.f35233I1 = null;
        this.f35240P1 = -9223372036854775807L;
        Q2();
        this.f35265v1 = false;
        this.f35237M1 = null;
        this.f35228D1 = true;
        try {
            super.e0();
        } finally {
            this.f35245b1.m(this.f17188Q0);
            this.f35245b1.t(i0.f3228e);
        }
    }

    protected boolean e3(long j10, long j11, boolean z10) {
        return j10 < -500000 && !z10;
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void f0(boolean z10, boolean z11) {
        super.f0(z10, z11);
        boolean z12 = V().f8473b;
        AbstractC0879a.g((z12 && this.f35236L1 == 0) ? false : true);
        if (this.f35235K1 != z12) {
            this.f35235K1 = z12;
            G1();
        }
        this.f35245b1.o(this.f17188Q0);
        if (!this.f35259p1) {
            if (this.f35261r1 != null && this.f35258o1 == null) {
                q qVarR2 = r2(this.f35243Z0, this.f35248e1);
                qVarR2.Q(1);
                this.f35258o1 = qVarR2.D(0);
            }
            this.f35259p1 = true;
        }
        if (this.f35258o1 == null) {
            this.f35248e1.m(U());
            this.f35248e1.j(!z11 ? 1 : 0);
        } else {
            q2();
            this.f35260q1 = !z11 ? 1 : 0;
            I0();
        }
    }

    protected boolean f3(long j10, long j11, boolean z10) {
        return j10 < -30000 && !z10;
    }

    @Override // U1.A, androidx.media3.exoplayer.N0
    public boolean g() {
        boolean zG = super.g();
        J j10 = this.f35258o1;
        if (j10 != null) {
            return j10.l(zG);
        }
        if (zG && (O0() == null || this.f35235K1)) {
            return true;
        }
        return this.f35248e1.d(zG);
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void g0() {
        super.g0();
    }

    protected boolean g3(long j10, long j11) {
        return j10 < -30000 && j11 > 100000;
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) throws C1851s {
        J j11 = this.f35258o1;
        if (j11 != null && !z10) {
            j11.w(true);
        }
        super.h0(j10, z10);
        if (this.f35258o1 == null) {
            this.f35248e1.k();
        }
        u uVar = this.f35252i1;
        if (uVar != null) {
            uVar.d();
        }
        if (z10) {
            J j12 = this.f35258o1;
            if (j12 != null) {
                j12.x(false);
            } else {
                this.f35248e1.e(false);
            }
        }
        Q2();
        this.f35225A1 = 0;
    }

    protected boolean h3() {
        return true;
    }

    @Override // U1.A, androidx.media3.exoplayer.N0
    public void i(long j10, long j11) throws C1851s {
        J j12 = this.f35258o1;
        if (j12 != null) {
            try {
                j12.i(j10, j11);
            } catch (J.c e10) {
                throw S(e10, e10.f35188q, 7001);
            }
        }
        super.i(j10, j11);
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void i0() {
        super.i0();
        J j10 = this.f35258o1;
        if (j10 == null || !this.f35244a1) {
            return;
        }
        j10.a();
    }

    protected boolean i3(t tVar) {
        return Build.VERSION.SDK_INT >= 35 && tVar.f17335k;
    }

    protected boolean j3(t tVar) {
        if (this.f35235K1 || p2(tVar.f17325a)) {
            return false;
        }
        return !tVar.f17331g || m.b(this.f35243Z0);
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void k0() {
        try {
            super.k0();
        } finally {
            this.f35259p1 = false;
            this.f35239O1 = -9223372036854775807L;
            W2();
        }
    }

    protected void k3(InterfaceC1507q interfaceC1507q, int i10, long j10) {
        G1.N.a("skipVideoBuffer");
        interfaceC1507q.o(i10, false);
        G1.N.b();
        this.f17188Q0.f8510f++;
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void l0() {
        super.l0();
        this.f35269z1 = 0;
        this.f35268y1 = U().e();
        this.f35229E1 = 0L;
        this.f35230F1 = 0;
        J j10 = this.f35258o1;
        if (j10 != null) {
            j10.r();
        } else {
            this.f35248e1.h();
        }
    }

    @Override // androidx.media3.exoplayer.N0
    public void m() {
        J j10 = this.f35258o1;
        if (j10 == null) {
            this.f35248e1.a();
            return;
        }
        int i10 = this.f35260q1;
        if (i10 == 0 || i10 == 1) {
            this.f35260q1 = 0;
        } else {
            j10.o();
        }
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void m0() {
        J2();
        L2();
        J j10 = this.f35258o1;
        if (j10 != null) {
            j10.q();
        } else {
            this.f35248e1.i();
        }
        u uVar = this.f35252i1;
        if (uVar != null) {
            uVar.d();
        }
        super.m0();
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void n0(C0739v[] c0739vArr, long j10, long j11, D.b bVar) {
        super.n0(c0739vArr, j10, j11, bVar);
        p3(bVar);
        u uVar = this.f35252i1;
        if (uVar != null) {
            uVar.d();
        }
    }

    protected void n3(int i10, int i11) {
        C0965b c0965b = this.f17188Q0;
        c0965b.f8512h += i10;
        int i12 = i10 + i11;
        c0965b.f8511g += i12;
        this.f35269z1 += i12;
        int i13 = this.f35225A1 + i12;
        this.f35225A1 = i13;
        c0965b.f8513i = Math.max(i13, c0965b.f8513i);
        int i14 = this.f35246c1;
        if (i14 <= 0 || this.f35269z1 < i14) {
            return;
        }
        J2();
    }

    protected void o2(J j10, int i10, C0739v c0739v, int i11) {
        List listF = this.f35261r1;
        if (listF == null) {
            listF = AbstractC1937u.F();
        }
        j10.e(i10, c0739v, a1(), i11, listF);
    }

    protected boolean p2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!f35223T1) {
                    f35224U1 = v2();
                    f35223T1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f35224U1;
    }

    @Override // U1.A
    protected boolean q1(C0739v c0739v) throws C1851s {
        J j10 = this.f35258o1;
        if (j10 == null || j10.d()) {
            return true;
        }
        try {
            return this.f35258o1.u(c0739v);
        } catch (J.c e10) {
            throw S(e10, c0739v, 7000);
        }
    }

    protected void q3(long j10) {
        this.f17188Q0.a(j10);
        this.f35229E1 += j10;
        this.f35230F1++;
    }

    @Override // U1.A
    protected void r1(Exception exc) {
        AbstractC0899v.e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f35245b1.s(exc);
    }

    protected q r2(Context context, t tVar) {
        return new q.b(context, tVar).h(true).g(U()).f();
    }

    @Override // U1.A
    protected void s1(String str, InterfaceC1507q.a aVar, long j10, long j11) {
        this.f35245b1.k(str, j10, j11);
        this.f35256m1 = p2(str);
        this.f35257n1 = ((t) AbstractC0879a.e(Q0())).q();
        Q2();
    }

    protected void s2(InterfaceC1507q interfaceC1507q) {
        interfaceC1507q.f();
    }

    @Override // U1.A
    protected void t1(String str) {
        this.f35245b1.l(str);
    }

    @Override // U1.A
    protected C0966c u1(F f10) throws C1851s {
        C0966c c0966cU1 = super.u1(f10);
        this.f35245b1.p((C0739v) AbstractC0879a.e(f10.f8466b), c0966cU1);
        u uVar = this.f35252i1;
        if (uVar != null) {
            uVar.d();
        }
        return c0966cU1;
    }

    protected void u2(InterfaceC1507q interfaceC1507q, int i10, long j10) {
        G1.N.a("dropVideoBuffer");
        interfaceC1507q.o(i10, false);
        G1.N.b();
        n3(0, 1);
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.L0.b
    public void v(int i10, Object obj) throws C1851s {
        if (i10 == 1) {
            a3(obj);
            return;
        }
        if (i10 == 7) {
            s sVar = (s) AbstractC0879a.e(obj);
            this.f35238N1 = sVar;
            J j10 = this.f35258o1;
            if (j10 != null) {
                j10.n(sVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) AbstractC0879a.e(obj)).intValue();
            if (this.f35236L1 != iIntValue) {
                this.f35236L1 = iIntValue;
                if (this.f35235K1) {
                    G1();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            this.f35266w1 = ((Integer) AbstractC0879a.e(obj)).intValue();
            InterfaceC1507q interfaceC1507qO0 = O0();
            if (interfaceC1507qO0 != null) {
                interfaceC1507qO0.g(this.f35266w1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            int iIntValue2 = ((Integer) AbstractC0879a.e(obj)).intValue();
            this.f35267x1 = iIntValue2;
            J j11 = this.f35258o1;
            if (j11 != null) {
                j11.t(iIntValue2);
                return;
            } else {
                this.f35248e1.l(iIntValue2);
                return;
            }
        }
        if (i10 == 13) {
            d3((List) AbstractC0879a.e(obj));
            return;
        }
        if (i10 == 14) {
            I i11 = (I) AbstractC0879a.e(obj);
            if (i11.b() == 0 || i11.a() == 0) {
                return;
            }
            this.f35264u1 = i11;
            J j12 = this.f35258o1;
            if (j12 != null) {
                j12.j((Surface) AbstractC0879a.i(this.f35262s1), i11);
                return;
            }
            return;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                this.f35234J1 = ((Integer) AbstractC0879a.e(obj)).intValue();
                m3();
                break;
            case 17:
                Surface surface = this.f35262s1;
                a3(null);
                ((k) AbstractC0879a.e(obj)).v(1, surface);
                break;
            case 18:
                L l10 = this.f35227C1;
                boolean z10 = l10 != null && l10.f8478d;
                L l11 = (L) obj;
                this.f35227C1 = l11;
                if (z10 != (l11 != null && l11.f8478d)) {
                    d2();
                }
                break;
            default:
                super.v(i10, obj);
                break;
        }
    }

    @Override // U1.A
    protected C0966c v0(t tVar, C0739v c0739v, C0739v c0739v2) {
        C0966c c0966cE = tVar.e(c0739v, c0739v2);
        int i10 = c0966cE.f8521e;
        e eVar = (e) AbstractC0879a.e(this.f35255l1);
        if (c0739v2.f3364v > eVar.f35289a || c0739v2.f3365w > eVar.f35290b) {
            i10 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        }
        if (B2(tVar, c0739v2) > eVar.f35291c) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C0966c(tVar.f17325a, c0739v, c0739v2, i11 != 0 ? 0 : c0966cE.f8520d, i11);
    }

    @Override // U1.A
    protected void v1(C0739v c0739v, MediaFormat mediaFormat) {
        int integer;
        int i10;
        InterfaceC1507q interfaceC1507qO0 = O0();
        if (interfaceC1507qO0 != null) {
            interfaceC1507qO0.g(this.f35266w1);
        }
        if (this.f35235K1) {
            i10 = c0739v.f3364v;
            integer = c0739v.f3365w;
        } else {
            AbstractC0879a.e(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(Snapshot.WIDTH);
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(Snapshot.HEIGHT);
            i10 = integer2;
        }
        float f10 = c0739v.f3327B;
        int i11 = c0739v.f3326A;
        if (i11 == 90 || i11 == 270) {
            f10 = 1.0f / f10;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.f35232H1 = new i0(i10, integer, f10);
        J j10 = this.f35258o1;
        if (j10 == null || !this.f35241Q1) {
            this.f35248e1.n(c0739v.f3368z);
        } else {
            o2(j10, 1, c0739v.b().F0(i10).h0(integer).u0(f10).P(), this.f35260q1);
            this.f35260q1 = 2;
        }
        this.f35241Q1 = false;
    }

    protected long w2() {
        return -this.f35239O1;
    }

    @Override // U1.A
    protected void x1(long j10) {
        super.x1(j10);
        if (this.f35235K1) {
            return;
        }
        this.f35226B1--;
    }

    @Override // f2.t.b
    public boolean y(long j10, long j11) {
        return g3(j10, j11);
    }

    @Override // U1.A
    protected void y1() {
        super.y1();
        J j10 = this.f35258o1;
        if (j10 != null) {
            j10.g();
            if (this.f35239O1 == -9223372036854775807L) {
                this.f35239O1 = a1();
            }
            this.f35258o1.f(w2());
        } else {
            this.f35248e1.j(2);
        }
        this.f35241Q1 = true;
        Q2();
    }

    @Override // U1.A
    protected void z1(K1.f fVar) {
        ByteBuffer byteBuffer;
        if (this.f35250g1 != null && ((t) AbstractC0879a.e(Q0())).f17326b.equals("video/av01") && (byteBuffer = fVar.f8131t) != null) {
            this.f35250g1.b(byteBuffer);
        }
        this.f35242R1 = 0;
        int iP0 = P0(fVar);
        if ((Build.VERSION.SDK_INT < 34 || (iP0 & 32) == 0) && !this.f35235K1) {
            this.f35226B1++;
        }
    }

    protected e z2(t tVar, C0739v c0739v, C0739v[] c0739vArr) {
        int iX2;
        int iMax = c0739v.f3364v;
        int iMax2 = c0739v.f3365w;
        int iB2 = B2(tVar, c0739v);
        if (c0739vArr.length == 1) {
            if (iB2 != -1 && (iX2 = x2(tVar, c0739v)) != -1) {
                iB2 = Math.min((int) (iB2 * 1.5f), iX2);
            }
            return new e(iMax, iMax2, iB2);
        }
        int length = c0739vArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            C0739v c0739vP = c0739vArr[i10];
            if (c0739v.f3330E != null && c0739vP.f3330E == null) {
                c0739vP = c0739vP.b().V(c0739v.f3330E).P();
            }
            if (tVar.e(c0739v, c0739vP).f8520d != 0) {
                int i11 = c0739vP.f3364v;
                z10 |= i11 == -1 || c0739vP.f3365w == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, c0739vP.f3365w);
                iB2 = Math.max(iB2, B2(tVar, c0739vP));
            }
        }
        if (z10) {
            AbstractC0899v.i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointY2 = y2(tVar, c0739v);
            if (pointY2 != null) {
                iMax = Math.max(iMax, pointY2.x);
                iMax2 = Math.max(iMax2, pointY2.y);
                iB2 = Math.max(iB2, x2(tVar, c0739v.b().F0(iMax).h0(iMax2).P()));
                AbstractC0899v.i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new e(iMax, iMax2, iB2);
    }

    class a implements J.a {
        a() {
        }

        @Override // f2.J.a
        public void a() {
            if (k.this.f35262s1 != null) {
                k.this.S2();
            }
        }

        @Override // f2.J.a
        public void c() {
            if (k.this.f35262s1 != null) {
                k.this.n3(0, 1);
            }
        }

        @Override // f2.J.a
        public void d() {
            N0.a aVarC1 = k.this.c1();
            if (aVarC1 != null) {
                aVarC1.b();
            }
        }

        @Override // f2.J.a
        public void b(i0 i0Var) {
        }
    }
}
