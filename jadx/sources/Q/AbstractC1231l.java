package Q;

import G.S0;
import Na.AbstractC1199u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Q.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1231l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f13229e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13230f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1236q f13231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f13232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13234d;

    /* JADX INFO: renamed from: Q.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(Function2 function2) {
            synchronized (AbstractC1241w.O()) {
                AbstractC1241w.f13269i = AbstractC1199u.C0(AbstractC1241w.f13269i, function2);
                Ma.D d10 = Ma.D.f10906a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(Function1 function1) {
            synchronized (AbstractC1241w.O()) {
                AbstractC1241w.f13270j = AbstractC1199u.C0(AbstractC1241w.f13270j, function1);
                Ma.D d10 = Ma.D.f10906a;
            }
            AbstractC1241w.G();
        }

        public static /* synthetic */ C1223d o(a aVar, Function1 function1, Function1 function2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            if ((i10 & 2) != 0) {
                function2 = null;
            }
            return aVar.n(function1, function2);
        }

        public final AbstractC1231l c() {
            return AbstractC1241w.M();
        }

        public final AbstractC1231l d() {
            return (AbstractC1231l) AbstractC1241w.f13263c.a();
        }

        public final AbstractC1231l e(AbstractC1231l abstractC1231l) {
            if (abstractC1231l instanceof Z) {
                Z z10 = (Z) abstractC1231l;
                if (z10.V() == O.u.a()) {
                    z10.Y(null);
                    return abstractC1231l;
                }
            }
            if (abstractC1231l instanceof a0) {
                a0 a0Var = (a0) abstractC1231l;
                if (a0Var.C() == O.u.a()) {
                    a0Var.F(null);
                    return abstractC1231l;
                }
            }
            AbstractC1231l abstractC1231lJ = AbstractC1241w.J(abstractC1231l, null, false, 6, null);
            abstractC1231lJ.l();
            return abstractC1231lJ;
        }

        public final void f() {
            AbstractC1241w.M().o();
        }

        public final Object g(Function1 function1, Function1 function2, p012ab.a aVar) {
            AbstractC1231l z10;
            if (function1 == null && function2 == null) {
                return aVar.invoke();
            }
            AbstractC1231l abstractC1231l = (AbstractC1231l) AbstractC1241w.f13263c.a();
            if (abstractC1231l instanceof Z) {
                Z z11 = (Z) abstractC1231l;
                if (z11.V() == O.u.a()) {
                    Function1 function1H = z11.g();
                    Function1 function1K = z11.k();
                    try {
                        ((Z) abstractC1231l).Y(AbstractC1241w.Q(function1, function1H, false, 4, null));
                        ((Z) abstractC1231l).Z(AbstractC1241w.S(function2, function1K));
                        return aVar.invoke();
                    } finally {
                        z11.Y(function1H);
                        z11.Z(function1K);
                    }
                }
            }
            if (abstractC1231l == null || (abstractC1231l instanceof C1223d)) {
                z10 = new Z(abstractC1231l instanceof C1223d ? (C1223d) abstractC1231l : null, function1, function2, true, false);
            } else {
                if (function1 == null) {
                    return aVar.invoke();
                }
                z10 = abstractC1231l.x(function1);
            }
            try {
                AbstractC1231l abstractC1231lL = z10.l();
                try {
                    Object objInvoke = aVar.invoke();
                    z10.s(abstractC1231lL);
                    z10.d();
                    return objInvoke;
                } catch (Throwable th) {
                    z10.s(abstractC1231lL);
                    throw th;
                }
            } catch (Throwable th2) {
                z10.d();
                throw th2;
            }
        }

        public final InterfaceC1226g h(final Function2 function2) {
            AbstractC1241w.F(AbstractC1241w.f13261a);
            synchronized (AbstractC1241w.O()) {
                AbstractC1241w.f13269i = AbstractC1199u.G0(AbstractC1241w.f13269i, function2);
                Ma.D d10 = Ma.D.f10906a;
            }
            return new InterfaceC1226g() { // from class: Q.k
                @Override // Q.InterfaceC1226g
                public final void a() {
                    AbstractC1231l.a.i(function2);
                }
            };
        }

        public final InterfaceC1226g j(final Function1 function1) {
            synchronized (AbstractC1241w.O()) {
                AbstractC1241w.f13270j = AbstractC1199u.G0(AbstractC1241w.f13270j, function1);
                Ma.D d10 = Ma.D.f10906a;
            }
            AbstractC1241w.G();
            return new InterfaceC1226g() { // from class: Q.j
                @Override // Q.InterfaceC1226g
                public final void a() {
                    AbstractC1231l.a.k(function1);
                }
            };
        }

        public final void l(AbstractC1231l abstractC1231l, AbstractC1231l abstractC1231l2, Function1 function1) {
            if (abstractC1231l != abstractC1231l2) {
                abstractC1231l2.s(abstractC1231l);
                abstractC1231l2.d();
            } else if (abstractC1231l instanceof Z) {
                ((Z) abstractC1231l).Y(function1);
            } else {
                if (abstractC1231l instanceof a0) {
                    ((a0) abstractC1231l).F(function1);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC1231l).toString());
            }
        }

        public final void m() {
            boolean zI;
            synchronized (AbstractC1241w.O()) {
                zI = AbstractC1241w.f13271k.I();
            }
            if (zI) {
                AbstractC1241w.G();
            }
        }

        public final C1223d n(Function1 function1, Function1 function2) {
            C1223d c1223dR;
            AbstractC1231l abstractC1231lM = AbstractC1241w.M();
            C1223d c1223d = abstractC1231lM instanceof C1223d ? (C1223d) abstractC1231lM : null;
            if (c1223d == null || (c1223dR = c1223d.R(function1, function2)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return c1223dR;
        }

        public final AbstractC1231l p(Function1 function1) {
            return AbstractC1241w.M().x(function1);
        }

        private a() {
        }
    }

    public /* synthetic */ AbstractC1231l(long j10, C1236q c1236q, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, c1236q);
    }

    public final void b() {
        synchronized (AbstractC1241w.O()) {
            c();
            r();
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    public void c() {
        AbstractC1241w.f13265e = AbstractC1241w.f13265e.r(i());
    }

    public void d() {
        this.f13233c = true;
        synchronized (AbstractC1241w.O()) {
            q();
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    public final boolean e() {
        return this.f13233c;
    }

    public C1236q f() {
        return this.f13231a;
    }

    public abstract Function1 g();

    public abstract boolean h();

    public long i() {
        return this.f13232b;
    }

    public int j() {
        return 0;
    }

    public abstract Function1 k();

    public AbstractC1231l l() {
        AbstractC1231l abstractC1231l = (AbstractC1231l) AbstractC1241w.f13263c.a();
        AbstractC1241w.f13263c.b(this);
        return abstractC1231l;
    }

    public abstract void m(AbstractC1231l abstractC1231l);

    public abstract void n(AbstractC1231l abstractC1231l);

    public abstract void o();

    public abstract void p(V v10);

    public final void q() {
        int i10 = this.f13234d;
        if (i10 >= 0) {
            AbstractC1241w.f0(i10);
            this.f13234d = -1;
        }
    }

    public void r() {
        q();
    }

    public void s(AbstractC1231l abstractC1231l) {
        AbstractC1241w.f13263c.b(abstractC1231l);
    }

    public final void t(boolean z10) {
        this.f13233c = z10;
    }

    public void u(C1236q c1236q) {
        this.f13231a = c1236q;
    }

    public void v(long j10) {
        this.f13232b = j10;
    }

    public void w(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract AbstractC1231l x(Function1 function1);

    public final int y() {
        int i10 = this.f13234d;
        this.f13234d = -1;
        return i10;
    }

    public final void z() {
        if (this.f13233c) {
            S0.a("Cannot use a disposed snapshot");
        }
    }

    private AbstractC1231l(long j10, C1236q c1236q) {
        this.f13231a = c1236q;
        this.f13232b = j10;
        this.f13234d = j10 != AbstractC1241w.f13262b ? AbstractC1241w.k0(j10, f()) : -1;
    }
}
