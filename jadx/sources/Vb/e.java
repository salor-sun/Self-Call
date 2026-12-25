package Vb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p026bb.n;
import p112hc.f;
import p126ic.AbstractC2562z;
import p126ic.B0;
import p126ic.D0;
import p126ic.E0;
import p126ic.M;
import p126ic.N0;
import p126ic.S;
import p126ic.Y;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    public static final class a extends AbstractC2562z {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f18030d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(E0 e10, boolean z10) {
            super(e10);
            this.f18030d = z10;
        }

        @Override // p126ic.E0
        public boolean b() {
            return this.f18030d;
        }

        @Override // p126ic.AbstractC2562z, p126ic.E0
        public B0 e(S s10) {
            n.g(s10, "key");
            B0 b0E = super.e(s10);
            if (b0E == null) {
                return null;
            }
            InterfaceC2934h interfaceC2934hR = s10.U0().r();
            return e.c(b0E, interfaceC2934hR instanceof m0 ? (m0) interfaceC2934hR : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B0 c(B0 b10, m0 m0Var) {
        if (m0Var == null || b10.b() == N0.INVARIANT) {
            return b10;
        }
        if (m0Var.o() != b10.b()) {
            return new D0(e(b10));
        }
        if (!b10.a()) {
            return new D0(b10.getType());
        }
        p112hc.n nVar = f.f37333e;
        n.f(nVar, "NO_LOCKS");
        return new D0(new Y(nVar, new d(b10)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S d(B0 b10) {
        S type = b10.getType();
        n.f(type, "getType(...)");
        return type;
    }

    public static final S e(B0 b10) {
        n.g(b10, "typeProjection");
        return new Vb.a(b10, null, false, null, 14, null);
    }

    public static final boolean f(S s10) {
        n.g(s10, "<this>");
        return s10.U0() instanceof b;
    }

    public static final E0 g(E0 e10, boolean z10) {
        n.g(e10, "<this>");
        if (!(e10 instanceof M)) {
            return new a(e10, z10);
        }
        M m10 = (M) e10;
        m0[] m0VarArrJ = m10.j();
        List<Pair> listA1 = AbstractC1193n.a1(m10.i(), m10.j());
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listA1, 10));
        for (Pair pair : listA1) {
            arrayList.add(c((B0) pair.c(), (m0) pair.d()));
        }
        return new M(m0VarArrJ, (B0[]) arrayList.toArray(new B0[0]), z10);
    }

    public static /* synthetic */ E0 h(E0 e10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return g(e10, z10);
    }
}
