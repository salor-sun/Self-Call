package Z1;

import G1.AbstractC0879a;
import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: Z1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1598h extends AbstractC1591a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HashMap f19388x = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f19389y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private I1.B f19390z;

    /* JADX INFO: renamed from: Z1.h$a */
    private final class a implements L, Q1.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f19391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private L.a f19392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Q1.t.a f19393c;

        public a(Object obj) {
            this.f19392b = AbstractC1598h.this.z(null);
            this.f19393c = AbstractC1598h.this.x(null);
            this.f19391a = obj;
        }

        private boolean b(int i10, D.b bVar) {
            D.b bVarI;
            if (bVar != null) {
                bVarI = AbstractC1598h.this.I(this.f19391a, bVar);
                if (bVarI == null) {
                    return false;
                }
            } else {
                bVarI = null;
            }
            int iK = AbstractC1598h.this.K(this.f19391a, i10);
            L.a aVar = this.f19392b;
            if (aVar.f19121a != iK || !Objects.equals(aVar.f19122b, bVarI)) {
                this.f19392b = AbstractC1598h.this.y(iK, bVarI);
            }
            Q1.t.a aVar2 = this.f19393c;
            if (aVar2.f13615a == iK && Objects.equals(aVar2.f13616b, bVarI)) {
                return true;
            }
            this.f19393c = AbstractC1598h.this.v(iK, bVarI);
            return true;
        }

        private B c(B b10, D.b bVar) {
            long J10 = AbstractC1598h.this.J(this.f19391a, b10.f19091f, bVar);
            long J11 = AbstractC1598h.this.J(this.f19391a, b10.f19092g, bVar);
            return (J10 == b10.f19091f && J11 == b10.f19092g) ? b10 : new B(b10.f19086a, b10.f19087b, b10.f19088c, b10.f19089d, b10.f19090e, J10, J11);
        }

        @Override // Z1.L
        public void G(int i10, D.b bVar, B b10) {
            if (b(i10, bVar)) {
                this.f19392b.k(c(b10, bVar));
            }
        }

        @Override // Q1.t
        public void N(int i10, D.b bVar) {
            if (b(i10, bVar)) {
                this.f19393c.j();
            }
        }

        @Override // Z1.L
        public void R(int i10, D.b bVar, C1614y c1614y, B b10, IOException iOException, boolean z10) {
            if (b(i10, bVar)) {
                this.f19392b.t(c1614y, c(b10, bVar), iOException, z10);
            }
        }

        @Override // Q1.t
        public void U(int i10, D.b bVar) {
            if (b(i10, bVar)) {
                this.f19393c.i();
            }
        }

        @Override // Z1.L
        public void h0(int i10, D.b bVar, B b10) {
            if (b(i10, bVar)) {
                this.f19392b.z(c(b10, bVar));
            }
        }

        @Override // Z1.L
        public void i0(int i10, D.b bVar, C1614y c1614y, B b10) {
            if (b(i10, bVar)) {
                this.f19392b.n(c1614y, c(b10, bVar));
            }
        }

        @Override // Z1.L
        public void j0(int i10, D.b bVar, C1614y c1614y, B b10) {
            if (b(i10, bVar)) {
                this.f19392b.q(c1614y, c(b10, bVar));
            }
        }

        @Override // Q1.t
        public void l0(int i10, D.b bVar) {
            if (b(i10, bVar)) {
                this.f19393c.h();
            }
        }

        @Override // Q1.t
        public void n0(int i10, D.b bVar, Exception exc) {
            if (b(i10, bVar)) {
                this.f19393c.l(exc);
            }
        }

        @Override // Z1.L
        public void r0(int i10, D.b bVar, C1614y c1614y, B b10, int i11) {
            if (b(i10, bVar)) {
                this.f19392b.w(c1614y, c(b10, bVar), i11);
            }
        }

        @Override // Q1.t
        public void t0(int i10, D.b bVar) {
            if (b(i10, bVar)) {
                this.f19393c.m();
            }
        }

        @Override // Q1.t
        public void u0(int i10, D.b bVar, int i11) {
            if (b(i10, bVar)) {
                this.f19393c.k(i11);
            }
        }
    }

    /* JADX INFO: renamed from: Z1.h$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f19395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.c f19396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f19397c;

        public b(D d10, D.c cVar, a aVar) {
            this.f19395a = d10;
            this.f19396b = cVar;
            this.f19397c = aVar;
        }
    }

    protected AbstractC1598h() {
    }

    @Override // Z1.AbstractC1591a
    protected void A() {
        for (b bVar : this.f19388x.values()) {
            bVar.f19395a.d(bVar.f19396b);
        }
    }

    @Override // Z1.AbstractC1591a
    protected void B() {
        for (b bVar : this.f19388x.values()) {
            bVar.f19395a.h(bVar.f19396b);
        }
    }

    @Override // Z1.AbstractC1591a
    protected void E(I1.B b10) {
        this.f19390z = b10;
        this.f19389y = G1.Y.C();
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
        for (b bVar : this.f19388x.values()) {
            bVar.f19395a.e(bVar.f19396b);
            bVar.f19395a.s(bVar.f19397c);
            bVar.f19395a.q(bVar.f19397c);
        }
        this.f19388x.clear();
    }

    protected abstract D.b I(Object obj, D.b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void L(Object obj, D d10, D1.V v10);

    protected final void M(final Object obj, D d10) {
        AbstractC0879a.a(!this.f19388x.containsKey(obj));
        D.c cVar = new D.c() { // from class: Z1.g
            @Override // Z1.D.c
            public final void a(D d11, D1.V v10) {
                this.f19365a.L(obj, d11, v10);
            }
        };
        a aVar = new a(obj);
        this.f19388x.put(obj, new b(d10, cVar, aVar));
        d10.j((Handler) AbstractC0879a.e(this.f19389y), aVar);
        d10.l((Handler) AbstractC0879a.e(this.f19389y), aVar);
        d10.r(cVar, this.f19390z, C());
        if (D()) {
            return;
        }
        d10.d(cVar);
    }

    @Override // Z1.D
    public void k() {
        Iterator it = this.f19388x.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f19395a.k();
        }
    }

    protected int K(Object obj, int i10) {
        return i10;
    }

    protected long J(Object obj, long j10, D.b bVar) {
        return j10;
    }
}
