package p336xc;

import Cc.A;
import Cc.C0710h;
import Ma.D;
import Ma.g;
import Qa.i;
import Sa.e;
import androidx.concurrent.futures.b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import p012ab.o;
import p026bb.n;

/* JADX INFO: renamed from: xc.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3157o extends AbstractC3130a0 implements InterfaceC3153m, e, a1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45375v = AtomicIntegerFieldUpdater.newUpdater(C3157o.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f45376w = AtomicReferenceFieldUpdater.newUpdater(C3157o.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f45377x = AtomicReferenceFieldUpdater.newUpdater(C3157o.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Qa.e f45378t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i f45379u;

    public C3157o(Qa.e eVar, int i10) {
        super(i10);
        this.f45378t = eVar;
        this.f45379u = eVar.a();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C3135d.f45344a;
    }

    private final InterfaceC3136d0 E() {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) a().m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 == null) {
            return null;
        }
        InterfaceC3136d0 interfaceC3136d0M = A0.m(interfaceC3173w0, false, new C3164s(this), 1, null);
        b.a(f45377x, this, null, interfaceC3136d0M);
        return interfaceC3136d0M;
    }

    private final void F(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45376w;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C3135d) {
                if (b.a(f45376w, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC3151l) || (obj2 instanceof A)) {
                M(obj, obj2);
            } else {
                if (obj2 instanceof B) {
                    B b10 = (B) obj2;
                    if (!b10.c()) {
                        M(obj, obj2);
                    }
                    if (obj2 instanceof r) {
                        if (obj2 == null) {
                            b10 = null;
                        }
                        Throwable th = b10 != null ? b10.f45272a : null;
                        if (obj instanceof InterfaceC3151l) {
                            m((InterfaceC3151l) obj, th);
                            return;
                        } else {
                            n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            p((A) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof A) {
                    A a10 = (A) obj2;
                    if (a10.f45267b != null) {
                        M(obj, obj2);
                    }
                    if (obj instanceof A) {
                        return;
                    }
                    n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC3151l interfaceC3151l = (InterfaceC3151l) obj;
                    if (a10.c()) {
                        m(interfaceC3151l, a10.f45270e);
                        return;
                    } else {
                        if (b.a(f45376w, this, obj2, A.b(a10, null, interfaceC3151l, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof A) {
                        return;
                    }
                    n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (b.a(f45376w, this, obj2, new A(obj2, (InterfaceC3151l) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!AbstractC3132b0.c(this.f45338s)) {
            return false;
        }
        Qa.e eVar = this.f45378t;
        n.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C0710h) eVar).p();
    }

    private final void M(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D W(Function1 function1, Throwable th, Object obj, i iVar) {
        function1.c(th);
        return D.f10906a;
    }

    public static /* synthetic */ void Y(C3157o c3157o, Object obj, int i10, o oVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            oVar = null;
        }
        c3157o.X(obj, i10, oVar);
    }

    private final Object Z(K0 k10, Object obj, int i10, o oVar, Object obj2) {
        if (obj instanceof B) {
            return obj;
        }
        if ((AbstractC3132b0.b(i10) || obj2 != null) && !(oVar == null && !(k10 instanceof InterfaceC3151l) && obj2 == null)) {
            return new A(obj, k10 instanceof InterfaceC3151l ? (InterfaceC3151l) k10 : null, oVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean a0() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45375v;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f45375v.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final Cc.D b0(Object obj, Object obj2, o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45376w;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof K0)) {
                Object obj4 = obj2;
                if ((obj3 instanceof A) && obj4 != null && ((A) obj3).f45269d == obj4) {
                    return AbstractC3159p.f45381a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            o oVar2 = oVar;
            if (b.a(f45376w, this, obj3, Z((K0) obj3, obj5, this.f45338s, oVar2, obj6))) {
                s();
                return AbstractC3159p.f45381a;
            }
            obj = obj5;
            oVar = oVar2;
            obj2 = obj6;
        }
    }

    private final boolean c0() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45375v;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f45375v.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void l(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void p(A a10, Throwable th) {
        int i10 = f45375v.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            a10.s(i10, th, a());
        } catch (Throwable th2) {
            L.a(a(), new C("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean q(Throwable th) {
        if (!J()) {
            return false;
        }
        Qa.e eVar = this.f45378t;
        n.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C0710h) eVar).q(th);
    }

    private final void s() {
        if (J()) {
            return;
        }
        r();
    }

    private final void t(int i10) {
        if (a0()) {
            return;
        }
        AbstractC3132b0.a(this, i10);
    }

    private final InterfaceC3136d0 v() {
        return (InterfaceC3136d0) f45377x.get(this);
    }

    private final String z() {
        Object objX = x();
        if (objX instanceof K0) {
            return "Active";
        }
        return objX instanceof r ? "Cancelled" : "Completed";
    }

    public void D() {
        InterfaceC3136d0 interfaceC3136d0E = E();
        if (interfaceC3136d0E != null && o()) {
            interfaceC3136d0E.a();
            f45377x.set(this, J0.f45303q);
        }
    }

    public final void G(InterfaceC3151l interfaceC3151l) {
        F(interfaceC3151l);
    }

    @Override // Qa.e
    public void H(Object obj) {
        Y(this, D.c(obj, this), this.f45338s, null, 4, null);
    }

    @Override // p336xc.InterfaceC3153m
    public void I(Object obj, o oVar) {
        X(obj, this.f45338s, oVar);
    }

    @Override // p336xc.InterfaceC3153m
    public void K(J j10, Object obj) {
        Qa.e eVar = this.f45378t;
        C0710h c0710h = eVar instanceof C0710h ? (C0710h) eVar : null;
        Y(this, obj, (c0710h != null ? c0710h.f2624t : null) == j10 ? 4 : this.f45338s, null, 4, null);
    }

    @Override // p336xc.InterfaceC3153m
    public void L(Function1 function1) {
        AbstractC3161q.c(this, new InterfaceC3151l.a(function1));
    }

    @Override // p336xc.InterfaceC3153m
    public Object N(Throwable th) {
        return b0(new B(th, false, 2, null), null, null);
    }

    protected String O() {
        return "CancellableContinuation";
    }

    public final void P(Throwable th) {
        if (q(th)) {
            return;
        }
        Q(th);
        s();
    }

    @Override // p336xc.InterfaceC3153m
    public boolean Q(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45376w;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof K0)) {
                return false;
            }
        } while (!b.a(f45376w, this, obj, new r(this, th, (obj instanceof InterfaceC3151l) || (obj instanceof A))));
        K0 k10 = (K0) obj;
        if (k10 instanceof InterfaceC3151l) {
            m((InterfaceC3151l) obj, th);
        } else if (k10 instanceof A) {
            p((A) obj, th);
        }
        s();
        t(this.f45338s);
        return true;
    }

    public final void R() {
        Throwable thS;
        Qa.e eVar = this.f45378t;
        C0710h c0710h = eVar instanceof C0710h ? (C0710h) eVar : null;
        if (c0710h == null || (thS = c0710h.s(this)) == null) {
            return;
        }
        r();
        Q(thS);
    }

    public final boolean S() {
        Object obj = f45376w.get(this);
        if ((obj instanceof A) && ((A) obj).f45269d != null) {
            r();
            return false;
        }
        f45375v.set(this, 536870911);
        f45376w.set(this, C3135d.f45344a);
        return true;
    }

    public void T(Object obj, final Function1 function1) {
        X(obj, this.f45338s, function1 != null ? new o() { // from class: xc.n
            @Override // p012ab.o
            public final Object r(Object obj2, Object obj3, Object obj4) {
                return C3157o.W(function1, (Throwable) obj2, obj3, (i) obj4);
            }
        } : null);
    }

    @Override // p336xc.InterfaceC3153m
    public Object U(Object obj, Object obj2, o oVar) {
        return b0(obj, obj2, oVar);
    }

    @Override // p336xc.InterfaceC3153m
    public void V(Object obj) {
        t(this.f45338s);
    }

    public final void X(Object obj, int i10, o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45376w;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof K0)) {
                Object obj3 = obj;
                o oVar2 = oVar;
                if (obj2 instanceof r) {
                    r rVar = (r) obj2;
                    if (rVar.e()) {
                        if (oVar2 != null) {
                            n(oVar2, rVar.f45272a, obj3);
                            return;
                        }
                        return;
                    }
                }
                l(obj3);
                throw new g();
            }
            Object obj4 = obj;
            int i11 = i10;
            o oVar3 = oVar;
            if (b.a(f45376w, this, obj2, Z((K0) obj2, obj4, i11, oVar3, null))) {
                s();
                t(i11);
                return;
            } else {
                obj = obj4;
                i10 = i11;
                oVar = oVar3;
            }
        }
    }

    @Override // Qa.e
    public i a() {
        return this.f45379u;
    }

    @Override // p336xc.InterfaceC3153m
    public boolean b() {
        return x() instanceof K0;
    }

    @Override // p336xc.a1
    public void c(A a10, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45375v;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        F(a10);
    }

    @Override // p336xc.AbstractC3130a0
    public void d(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45376w;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof K0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof B) {
                return;
            }
            if (obj2 instanceof A) {
                A a10 = (A) obj2;
                if (a10.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (b.a(f45376w, this, obj2, A.b(a10, null, null, null, null, th3, 15, null))) {
                    a10.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (b.a(f45376w, this, obj2, new A(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // p336xc.AbstractC3130a0
    public final Qa.e e() {
        return this.f45378t;
    }

    @Override // Sa.e
    public e f() {
        Qa.e eVar = this.f45378t;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    @Override // p336xc.AbstractC3130a0
    public Throwable g(Object obj) {
        Throwable thG = super.g(obj);
        if (thG != null) {
            return thG;
        }
        return null;
    }

    @Override // p336xc.AbstractC3130a0
    public Object h(Object obj) {
        return obj instanceof A ? ((A) obj).f45266a : obj;
    }

    @Override // p336xc.InterfaceC3153m
    public boolean isCancelled() {
        return x() instanceof r;
    }

    @Override // p336xc.AbstractC3130a0
    public Object j() {
        return x();
    }

    public final void m(InterfaceC3151l interfaceC3151l, Throwable th) {
        try {
            interfaceC3151l.a(th);
        } catch (Throwable th2) {
            L.a(a(), new C("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(o oVar, Throwable th, Object obj) {
        try {
            oVar.r(th, obj, a());
        } catch (Throwable th2) {
            L.a(a(), new C("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // p336xc.InterfaceC3153m
    public boolean o() {
        return !(x() instanceof K0);
    }

    public final void r() {
        InterfaceC3136d0 interfaceC3136d0V = v();
        if (interfaceC3136d0V == null) {
            return;
        }
        interfaceC3136d0V.a();
        f45377x.set(this, J0.f45303q);
    }

    public String toString() {
        return O() + '(' + S.c(this.f45378t) + "){" + z() + "}@" + S.b(this);
    }

    public Throwable u(InterfaceC3173w0 interfaceC3173w0) {
        return interfaceC3173w0.J();
    }

    public final Object w() {
        InterfaceC3173w0 interfaceC3173w0;
        boolean zJ = J();
        if (c0()) {
            if (v() == null) {
                E();
            }
            if (zJ) {
                R();
            }
            return Ra.b.e();
        }
        if (zJ) {
            R();
        }
        Object objX = x();
        if (objX instanceof B) {
            throw ((B) objX).f45272a;
        }
        if (!AbstractC3132b0.b(this.f45338s) || (interfaceC3173w0 = (InterfaceC3173w0) a().m(InterfaceC3173w0.f45394o)) == null || interfaceC3173w0.b()) {
            return h(objX);
        }
        CancellationException cancellationExceptionJ = interfaceC3173w0.J();
        d(objX, cancellationExceptionJ);
        throw cancellationExceptionJ;
    }

    public final Object x() {
        return f45376w.get(this);
    }

    @Override // p336xc.InterfaceC3153m
    public Object y(Object obj, Object obj2) {
        return b0(obj, obj2, null);
    }
}
