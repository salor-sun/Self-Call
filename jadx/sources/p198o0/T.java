package p198o0;

import K0.n;
import Ma.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p156l0.a;
import p170m0.AbstractC2658a;
import p170m0.i;
import p170m0.p;
import p170m0.r;
import p170m0.t;
import p225q.K;

/* JADX INFO: loaded from: classes.dex */
public abstract class T extends S implements r {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final AbstractC2691d0 f40080G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Map f40082I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private t f40084K;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f40081H = n.f8087b.b();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p f40083J = new p(this);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final K f40085L = p225q.T.b();

    public T(AbstractC2691d0 abstractC2691d0) {
        this.f40080G = abstractC2691d0;
    }

    private final void P1(long j10) {
        if (!n.f(t1(), j10)) {
            S1(j10);
            U u10 = p1().b0().u();
            if (u10 != null) {
                u10.C1();
            }
            v1(this.f40080G);
        }
        if (y1()) {
            return;
        }
        k1(q1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T1(t tVar) {
        Map map;
        if (tVar != null) {
            K0(K0.r.c((((long) tVar.getHeight()) & 4294967295L) | (((long) tVar.getWidth()) << 32)));
        } else {
            K0(K0.r.f8097b.a());
        }
        if (!p026bb.n.c(this.f40084K, tVar) && tVar != null && ((((map = this.f40082I) != null && !map.isEmpty()) || !tVar.y().isEmpty()) && !p026bb.n.c(tVar.y(), this.f40082I))) {
            I1().y().m();
            Map linkedHashMap = this.f40082I;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.f40082I = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(tVar.y());
        }
        this.f40084K = tVar;
    }

    @Override // p198o0.S
    public void C1() {
        J0(t1(), 0.0f, null);
    }

    public InterfaceC2686b I1() {
        InterfaceC2686b interfaceC2686bO = this.f40080G.p1().b0().o();
        p026bb.n.d(interfaceC2686bO);
        return interfaceC2686bO;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public final void J0(long j10, float f10, Function1 function1) {
        P1(j10);
        if (z1()) {
            return;
        }
        O1();
    }

    public final int J1(AbstractC2658a abstractC2658a) {
        return this.f40085L.e(abstractC2658a, Integer.MIN_VALUE);
    }

    protected final K K1() {
        return this.f40085L;
    }

    public final long L1() {
        return B0();
    }

    public final AbstractC2691d0 M1() {
        return this.f40080G;
    }

    public final p N1() {
        return this.f40083J;
    }

    protected void O1() {
        q1().z();
    }

    @Override // K0.l
    public float P0() {
        return this.f40080G.P0();
    }

    public final void Q1(long j10) {
        P1(n.k(j10, s0()));
    }

    public final long R1(T t10, boolean z10) {
        long jB = n.f8087b.b();
        T tM2 = this;
        while (!p026bb.n.c(tM2, t10)) {
            if (!tM2.x1() || !z10) {
                jB = n.k(jB, tM2.t1());
            }
            AbstractC2691d0 abstractC2691d0T2 = tM2.f40080G.t2();
            p026bb.n.d(abstractC2691d0T2);
            tM2 = abstractC2691d0T2.m2();
            p026bb.n.d(tM2);
        }
        return jB;
    }

    public void S1(long j10) {
        this.f40081H = j10;
    }

    @Override // p170m0.u, p170m0.g
    public Object b() {
        return this.f40080G.b();
    }

    @Override // p198o0.S, p170m0.h
    public boolean c0() {
        return true;
    }

    @Override // K0.d
    public float getDensity() {
        return this.f40080G.getDensity();
    }

    @Override // p170m0.h
    public K0.t getLayoutDirection() {
        return this.f40080G.getLayoutDirection();
    }

    @Override // p198o0.S
    public S n1() {
        AbstractC2691d0 abstractC2691d0S2 = this.f40080G.s2();
        if (abstractC2691d0S2 != null) {
            return abstractC2691d0S2.m2();
        }
        return null;
    }

    @Override // p198o0.S
    public boolean o1() {
        return this.f40084K != null;
    }

    @Override // p198o0.S
    public I p1() {
        return this.f40080G.p1();
    }

    @Override // p198o0.S
    public t q1() {
        t tVar = this.f40084K;
        if (tVar != null) {
            return tVar;
        }
        a.c("LookaheadDelegate has not been measured yet when measureResult is requested.");
        throw new g();
    }

    @Override // p198o0.S
    public S r1() {
        AbstractC2691d0 abstractC2691d0T2 = this.f40080G.t2();
        if (abstractC2691d0T2 != null) {
            return abstractC2691d0T2.m2();
        }
        return null;
    }

    @Override // p198o0.S
    public long t1() {
        return this.f40081H;
    }

    @Override // p198o0.S
    public i v() {
        return this.f40083J;
    }
}
