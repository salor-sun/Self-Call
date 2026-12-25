package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;
import p044d0.C2331c;
import p198o0.Y;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements p170m0.u {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22028q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22029r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f22030s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f22031t = n.f22035b;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f22032u = K0.n.f8087b.b();

    public static abstract class a implements K0.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f22033q;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void I(m mVar) {
            if (mVar instanceof Y) {
                ((Y) mVar).K(this.f22033q);
            }
        }

        public static /* synthetic */ void L(a aVar, m mVar, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.K(mVar, i10, i11, f10);
        }

        public static /* synthetic */ void P(a aVar, m mVar, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.N(mVar, j10, f10);
        }

        public static /* synthetic */ void S(a aVar, m mVar, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.Q(mVar, i10, i11, f10);
        }

        public static /* synthetic */ void V(a aVar, m mVar, int i10, int i11, float f10, Function1 function1, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                function1 = n.f22034a;
            }
            aVar.U(mVar, i10, i11, f11, function1);
        }

        public static /* synthetic */ void Y(a aVar, m mVar, int i10, int i11, float f10, Function1 function1, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                function1 = n.f22034a;
            }
            aVar.X(mVar, i10, i11, f11, function1);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int H();

        public final void K(m mVar, int i10, int i11, float f10) {
            long jD = K0.n.d((((long) i11) & 4294967295L) | (((long) i10) << 32));
            I(mVar);
            mVar.J0(K0.n.k(jD, mVar.f22032u), f10, null);
        }

        public final void N(m mVar, long j10, float f10) {
            I(mVar);
            mVar.J0(K0.n.k(j10, mVar.f22032u), f10, null);
        }

        public final void Q(m mVar, int i10, int i11, float f10) {
            long jD = K0.n.d((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (z() == K0.t.Ltr || H() == 0) {
                I(mVar);
                mVar.J0(K0.n.k(jD, mVar.f22032u), f10, null);
            } else {
                long jD2 = K0.n.d((((long) ((H() - mVar.C0()) - K0.n.g(jD))) << 32) | (((long) K0.n.h(jD)) & 4294967295L));
                I(mVar);
                mVar.J0(K0.n.k(jD2, mVar.f22032u), f10, null);
            }
        }

        public final void U(m mVar, int i10, int i11, float f10, Function1 function1) {
            long jD = K0.n.d((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (z() == K0.t.Ltr || H() == 0) {
                I(mVar);
                mVar.J0(K0.n.k(jD, mVar.f22032u), f10, function1);
            } else {
                long jD2 = K0.n.d((((long) ((H() - mVar.C0()) - K0.n.g(jD))) << 32) | (((long) K0.n.h(jD)) & 4294967295L));
                I(mVar);
                mVar.J0(K0.n.k(jD2, mVar.f22032u), f10, function1);
            }
        }

        public final void X(m mVar, int i10, int i11, float f10, Function1 function1) {
            long jD = K0.n.d((((long) i11) & 4294967295L) | (((long) i10) << 32));
            I(mVar);
            mVar.J0(K0.n.k(jD, mVar.f22032u), f10, function1);
        }

        public final void a0(m mVar, long j10, float f10, Function1 function1) {
            I(mVar);
            mVar.J0(K0.n.k(j10, mVar.f22032u), f10, function1);
        }

        public final void b0(m mVar, long j10, C2331c c2331c, float f10) {
            I(mVar);
            mVar.I0(K0.n.k(j10, mVar.f22032u), f10, c2331c);
        }

        public float y(s sVar, float f10) {
            return f10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract K0.t z();
    }

    public m() {
        long j10 = 0;
        this.f22030s = K0.r.c((j10 & 4294967295L) | (j10 << 32));
    }

    private final void E0() {
        this.f22028q = p111hb.g.m((int) (this.f22030s >> 32), K0.b.n(this.f22031t), K0.b.l(this.f22031t));
        int iM = p111hb.g.m((int) (this.f22030s & 4294967295L), K0.b.m(this.f22031t), K0.b.k(this.f22031t));
        this.f22029r = iM;
        int i10 = this.f22028q;
        long j10 = this.f22030s;
        this.f22032u = K0.n.d((((long) ((i10 - ((int) (j10 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iM - ((int) (j10 & 4294967295L))) / 2))));
    }

    public int A0() {
        return (int) (this.f22030s >> 32);
    }

    protected final long B0() {
        return this.f22031t;
    }

    public final int C0() {
        return this.f22028q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void I0(long j10, float f10, C2331c c2331c) {
        J0(j10, f10, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void J0(long j10, float f10, Function1 function1);

    protected final void K0(long j10) {
        if (K0.r.e(this.f22030s, j10)) {
            return;
        }
        this.f22030s = j10;
        E0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void N0(long j10) {
        if (K0.b.f(this.f22031t, j10)) {
            return;
        }
        this.f22031t = j10;
        E0();
    }

    protected final long s0() {
        return this.f22032u;
    }

    public final int t0() {
        return this.f22029r;
    }

    public int v0() {
        return (int) (this.f22030s & 4294967295L);
    }

    protected final long x0() {
        return this.f22030s;
    }
}
