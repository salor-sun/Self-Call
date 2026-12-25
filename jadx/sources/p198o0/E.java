package p198o0;

import K0.r;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.C1682b;
import androidx.compose.ui.layout.m;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.K;
import p001a0.S;
import p001a0.Z;
import p001a0.m0;
import p001a0.n0;
import p026bb.n;
import p044d0.C2331c;
import p170m0.AbstractC2658a;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC2691d0 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final a f39952q0 = new a(null);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final m0 f39953r0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private D f39954m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private K0.b f39955n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private T f39956o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private C1682b f39957p0;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b extends T {
        public b() {
            super(E.this);
        }

        @Override // p170m0.r
        public m U(long j10) {
            E e10 = E.this;
            N0(j10);
            e10.r3(K0.b.a(j10));
            D dN3 = e10.n3();
            T tM2 = e10.o3().m2();
            n.d(tM2);
            T1(dN3.d0(this, tM2, j10));
            return this;
        }

        @Override // p198o0.S
        public int c1(AbstractC2658a abstractC2658a) {
            int iB = F.b(this, abstractC2658a);
            K1().u(abstractC2658a, iB);
            return iB;
        }
    }

    static {
        m0 m0VarA = K.a();
        m0VarA.t(Z.f19739b.b());
        m0VarA.E(1.0f);
        m0VarA.D(n0.f19767a.b());
        f39953r0 = m0VarA;
    }

    public E(I i10, D d10) {
        super(i10);
        this.f39954m0 = d10;
        C1682b c1682b = null;
        this.f39956o0 = i10.h0() != null ? new b() : null;
        if ((d10.e0().o1() & AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING)) != 0) {
            n.e(d10, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            android.support.v4.media.session.b.a(d10);
            c1682b = new C1682b(this, null);
        }
        this.f39957p0 = c1682b;
    }

    private final void p3() {
        if (z1()) {
            return;
        }
        M2();
        C1682b c1682b = this.f39957p0;
        if (c1682b == null) {
            q1().z();
            o3().W2(false);
            return;
        }
        c1682b.a();
        s1();
        T tM2 = m2();
        n.d(tM2);
        tM2.N1();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p198o0.AbstractC2691d0, androidx.compose.ui.layout.m
    public void I0(long j10, float f10, C2331c c2331c) {
        super.I0(j10, f10, c2331c);
        p3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p198o0.AbstractC2691d0, androidx.compose.ui.layout.m
    public void J0(long j10, float f10, Function1 function1) {
        super.J0(j10, f10, function1);
        p3();
    }

    @Override // p198o0.AbstractC2691d0
    public void Q2(S s10, C2331c c2331c) {
        AbstractC2691d0 abstractC2691d0S2;
        o3().Y1(s10, c2331c);
        if (!M.b(p1()).getShowLayoutBounds() || (abstractC2691d0S2 = s2()) == null) {
            return;
        }
        if (r.e(g(), abstractC2691d0S2.g()) && K0.n.f(abstractC2691d0S2.t1(), K0.n.f8087b.b())) {
            return;
        }
        Z1(s10, f39953r0);
    }

    @Override // p170m0.r
    public m U(long j10) {
        if (i2()) {
            K0.b bVar = this.f39955n0;
            if (bVar == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j10 = bVar.q();
        }
        N0(j10);
        C1682b c1682b = this.f39957p0;
        if (c1682b == null) {
            X2(n3().d0(this, o3(), j10));
            L2();
            return this;
        }
        c1682b.a();
        c1682b.o();
        throw null;
    }

    @Override // p198o0.AbstractC2691d0
    public void b2() {
        if (m2() == null) {
            s3(new b());
        }
    }

    @Override // p198o0.S
    public int c1(AbstractC2658a abstractC2658a) {
        T tM2 = m2();
        return tM2 != null ? tM2.J1(abstractC2658a) : F.b(this, abstractC2658a);
    }

    @Override // p198o0.AbstractC2691d0
    public T m2() {
        return this.f39956o0;
    }

    public final D n3() {
        return this.f39954m0;
    }

    public final AbstractC2691d0 o3() {
        AbstractC2691d0 abstractC2691d0S2 = s2();
        n.d(abstractC2691d0S2);
        return abstractC2691d0S2;
    }

    public final void q3(D d10) {
        if (!n.c(d10, this.f39954m0)) {
            e.c cVarE0 = d10.e0();
            if ((cVarE0.o1() & AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING)) != 0) {
                n.e(d10, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                android.support.v4.media.session.b.a(d10);
                C1682b c1682b = this.f39957p0;
                if (c1682b != null) {
                    android.support.v4.media.session.b.a(d10);
                    c1682b.y(null);
                } else {
                    android.support.v4.media.session.b.a(d10);
                    c1682b = new C1682b(this, null);
                }
                this.f39957p0 = c1682b;
            } else {
                this.f39957p0 = null;
            }
        }
        this.f39954m0 = d10;
    }

    @Override // p198o0.AbstractC2691d0
    public e.c r2() {
        return this.f39954m0.e0();
    }

    public final void r3(K0.b bVar) {
        this.f39955n0 = bVar;
    }

    protected void s3(T t10) {
        this.f39956o0 = t10;
    }
}
