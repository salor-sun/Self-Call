package p126ic;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p140jc.i;
import p140jc.r;
import p182mc.e;
import p251rb.InterfaceC2934h;
import p251rb.m0;
import p293ub.U;

/* JADX INFO: renamed from: ic.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2561y extends A implements InterfaceC2559w, e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f37942t = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC2530d0 f37943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f37944s;

    /* JADX INFO: renamed from: ic.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(M0 m10) {
            m10.U0();
            return (m10.U0().r() instanceof m0) || (m10 instanceof i);
        }

        public static /* synthetic */ C2561y c(a aVar, M0 m10, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return aVar.b(m10, z10, z11);
        }

        private final boolean d(M0 m10, boolean z10) {
            if (!a(m10)) {
                return false;
            }
            InterfaceC2934h interfaceC2934hR = m10.U0().r();
            U u10 = interfaceC2934hR instanceof U ? (U) interfaceC2934hR : null;
            if (u10 == null || u10.a1()) {
                return (z10 && (m10.U0().r() instanceof m0)) ? J0.l(m10) : !r.f38433a.a(m10);
            }
            return true;
        }

        public final C2561y b(M0 m10, boolean z10, boolean z11) {
            n.g(m10, "type");
            if (m10 instanceof C2561y) {
                return (C2561y) m10;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z11 && !d(m10, z10)) {
                return null;
            }
            if (m10 instanceof I) {
                I i10 = (I) m10;
                n.c(i10.c1().U0(), i10.d1().U0());
            }
            return new C2561y(L.c(m10).Y0(false), z10, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ C2561y(AbstractC2530d0 abstractC2530d0, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2530d0, z10);
    }

    @Override // p126ic.InterfaceC2559w
    public boolean J0() {
        d1().U0();
        return d1().U0().r() instanceof m0;
    }

    @Override // p126ic.A, p126ic.S
    public boolean V0() {
        return false;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: b1 */
    public AbstractC2530d0 Y0(boolean z10) {
        return z10 ? d1().Y0(z10) : this;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return new C2561y(d1().a1(r0Var), this.f37944s);
    }

    @Override // p126ic.A
    protected AbstractC2530d0 d1() {
        return this.f37943r;
    }

    public final AbstractC2530d0 g1() {
        return this.f37943r;
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C2561y f1(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        return new C2561y(abstractC2530d0, this.f37944s);
    }

    @Override // p126ic.AbstractC2530d0
    public String toString() {
        return d1() + " & Any";
    }

    @Override // p126ic.InterfaceC2559w
    public S x0(S s10) {
        n.g(s10, "replacement");
        return AbstractC2538h0.e(s10.X0(), this.f37944s);
    }

    private C2561y(AbstractC2530d0 abstractC2530d0, boolean z10) {
        this.f37943r = abstractC2530d0;
        this.f37944s = z10;
    }
}
