package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import p198o0.E;
import p198o0.T;

/* JADX INFO: renamed from: androidx.compose.ui.layout.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1682b implements p170m0.h, j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final E f21945q;

    /* JADX INFO: renamed from: androidx.compose.ui.layout.b$a */
    public static final class a implements p170m0.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f21948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Function1 f21949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f21950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C1682b f21951f;

        a(int i10, int i11, Map map, Function1 function1, Function1 function2, C1682b c1682b) {
            this.f21950e = function2;
            this.f21951f = c1682b;
            this.f21946a = i10;
            this.f21947b = i11;
            this.f21948c = map;
            this.f21949d = function1;
        }

        @Override // p170m0.t
        public Function1 A() {
            return this.f21949d;
        }

        @Override // p170m0.t
        public int getHeight() {
            return this.f21947b;
        }

        @Override // p170m0.t
        public int getWidth() {
            return this.f21946a;
        }

        @Override // p170m0.t
        public Map y() {
            return this.f21948c;
        }

        @Override // p170m0.t
        public void z() {
            this.f21950e.c(this.f21951f.b().s1());
        }
    }

    public C1682b(E e10, InterfaceC1681a interfaceC1681a) {
        this.f21945q = e10;
    }

    @Override // K0.d
    public float L0(int i10) {
        return this.f21945q.L0(i10);
    }

    @Override // K0.l
    public long M(float f10) {
        return this.f21945q.M(f10);
    }

    @Override // K0.d
    public float M0(float f10) {
        return this.f21945q.M0(f10);
    }

    @Override // K0.l
    public float O(long j10) {
        return this.f21945q.O(j10);
    }

    @Override // K0.l
    public float P0() {
        return this.f21945q.P0();
    }

    @Override // K0.d
    public float S0(float f10) {
        return this.f21945q.S0(f10);
    }

    @Override // K0.d
    public long T(float f10) {
        return this.f21945q.T(f10);
    }

    @Override // androidx.compose.ui.layout.j
    public p170m0.t V0(int i10, int i11, Map map, Function1 function1, Function1 function2) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            p156l0.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i10, i11, map, function1, function2, this);
    }

    @Override // K0.d
    public long Z0(long j10) {
        return this.f21945q.Z0(j10);
    }

    public final InterfaceC1681a a() {
        return null;
    }

    public final E b() {
        return this.f21945q;
    }

    @Override // p170m0.h
    public boolean c0() {
        return false;
    }

    @Override // K0.d
    public float getDensity() {
        return this.f21945q.getDensity();
    }

    @Override // p170m0.h
    public K0.t getLayoutDirection() {
        return this.f21945q.getLayoutDirection();
    }

    @Override // K0.d
    public int i0(float f10) {
        return this.f21945q.i0(f10);
    }

    @Override // K0.d
    public float m0(long j10) {
        return this.f21945q.m0(j10);
    }

    public long o() {
        T tM2 = this.f21945q.m2();
        p026bb.n.d(tM2);
        p170m0.t tVarQ1 = tM2.q1();
        return K0.r.c((((long) tVarQ1.getWidth()) << 32) | (((long) tVarQ1.getHeight()) & 4294967295L));
    }

    public final void y(InterfaceC1681a interfaceC1681a) {
    }

    @Override // androidx.compose.ui.layout.j
    public p170m0.t z0(int i10, int i11, Map map, Function1 function1) {
        return this.f21945q.z0(i10, i11, map, function1);
    }
}
