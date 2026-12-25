package p336xc;

import Cc.C0717o;
import Ma.AbstractC1151c;
import Ma.D;
import Qa.e;
import Qa.i;
import Sa.h;
import Sa.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
public class C0 implements InterfaceC3173w0, InterfaceC3170v, L0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f45274q = AtomicReferenceFieldUpdater.newUpdater(C0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f45275r = AtomicReferenceFieldUpdater.newUpdater(C0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    private static final class a extends C3157o {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final C0 f45276y;

        public a(e eVar, C0 c10) {
            super(eVar, 1);
            this.f45276y = c10;
        }

        @Override // p336xc.C3157o
        protected String O() {
            return "AwaitContinuation";
        }

        @Override // p336xc.C3157o
        public Throwable u(InterfaceC3173w0 interfaceC3173w0) {
            Throwable thF;
            Object objH0 = this.f45276y.h0();
            if (!(objH0 instanceof c) || (thF = ((c) objH0).f()) == null) {
                return objH0 instanceof B ? ((B) objH0).f45272a : interfaceC3173w0.J();
            }
            return thF;
        }
    }

    private static final class b extends B0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final C0 f45277u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final c f45278v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final C3168u f45279w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final Object f45280x;

        public b(C0 c10, c cVar, C3168u c3168u, Object obj) {
            this.f45277u = c10;
            this.f45278v = cVar;
            this.f45279w = c3168u;
            this.f45280x = obj;
        }

        @Override // p336xc.B0
        public boolean w() {
            return false;
        }

        @Override // p336xc.B0
        public void x(Throwable th) {
            this.f45277u.F(this.f45278v, this.f45279w, this.f45280x);
        }
    }

    private static final class c implements InterfaceC3163r0 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f45281r = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f45282s = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f45283t = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final H0 f45284q;

        public c(H0 h10, boolean z10, Throwable th) {
            this.f45284q = h10;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList d() {
            return new ArrayList(4);
        }

        private final Object e() {
            return f45283t.get(this);
        }

        private final void o(Object obj) {
            f45283t.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                p(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                o(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList arrayListD = d();
                arrayListD.add(objE);
                arrayListD.add(th);
                o(arrayListD);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // p336xc.InterfaceC3163r0
        public boolean b() {
            return f() == null;
        }

        @Override // p336xc.InterfaceC3163r0
        public H0 c() {
            return this.f45284q;
        }

        public final Throwable f() {
            return (Throwable) f45282s.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f45281r.get(this) != 0;
        }

        public final boolean l() {
            return e() == D0.f45294e;
        }

        public final List m(Throwable th) {
            ArrayList arrayListD;
            Object objE = e();
            if (objE == null) {
                arrayListD = d();
            } else if (objE instanceof Throwable) {
                ArrayList arrayListD2 = d();
                arrayListD2.add(objE);
                arrayListD = arrayListD2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListD = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListD.add(0, thF);
            }
            if (th != null && !n.c(th, thF)) {
                arrayListD.add(th);
            }
            o(D0.f45294e);
            return arrayListD;
        }

        public final void n(boolean z10) {
            f45281r.set(this, z10 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f45282s.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + c() + ']';
        }
    }

    static final class d extends k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f45285s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f45286t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f45287u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f45288v;

        d(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            d dVar = C0.this.new d(eVar);
            dVar.f45288v = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r5.f45287u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f45286t
                Cc.o r1 = (Cc.C0717o) r1
                java.lang.Object r3 = r5.f45285s
                Cc.n r3 = (Cc.AbstractC0716n) r3
                java.lang.Object r4 = r5.f45288v
                uc.k r4 = (p294uc.k) r4
                Ma.r.b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L26:
                Ma.r.b(r6)
                goto L86
            L2a:
                Ma.r.b(r6)
                java.lang.Object r6 = r5.f45288v
                uc.k r6 = (p294uc.k) r6
                xc.C0 r1 = p336xc.C0.this
                java.lang.Object r1 = r1.h0()
                boolean r4 = r1 instanceof p336xc.C3168u
                if (r4 == 0) goto L48
                xc.u r1 = (p336xc.C3168u) r1
                xc.v r1 = r1.f45390u
                r5.f45287u = r3
                java.lang.Object r6 = r6.d(r1, r5)
                if (r6 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof p336xc.InterfaceC3163r0
                if (r3 == 0) goto L86
                xc.r0 r1 = (p336xc.InterfaceC3163r0) r1
                xc.H0 r1 = r1.c()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.l()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                p026bb.n.e(r3, r4)
                Cc.o r3 = (Cc.C0717o) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = p026bb.n.c(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof p336xc.C3168u
                if (r6 == 0) goto L81
                r6 = r1
                xc.u r6 = (p336xc.C3168u) r6
                xc.v r6 = r6.f45390u
                r5.f45288v = r4
                r5.f45285s = r3
                r5.f45286t = r1
                r5.f45287u = r2
                java.lang.Object r6 = r4.d(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                Cc.o r1 = r1.m()
                goto L63
            L86:
                Ma.D r6 = Ma.D.f10906a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: xc.C0.d.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, e eVar) {
            return ((d) m(kVar, eVar)).t(D.f10906a);
        }
    }

    public C0(boolean z10) {
        this._state$volatile = z10 ? D0.f45296g : D0.f45295f;
    }

    private final void A0(H0 h10, Throwable th) throws Throwable {
        h10.h(1);
        Object objL = h10.l();
        n.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C c10 = null;
        for (C0717o c0717oM = (C0717o) objL; !n.c(c0717oM, h10); c0717oM = c0717oM.m()) {
            if (c0717oM instanceof B0) {
                try {
                    ((B0) c0717oM).x(th);
                } catch (Throwable th2) {
                    if (c10 != null) {
                        AbstractC1151c.a(c10, th2);
                    } else {
                        c10 = new C("Exception in completion handler " + c0717oM + " for " + this, th2);
                        D d10 = D.f10906a;
                    }
                }
            }
        }
        if (c10 != null) {
            l0(c10);
        }
    }

    private final void D(InterfaceC3163r0 interfaceC3163r0, Object obj) throws Throwable {
        InterfaceC3166t interfaceC3166tG0 = g0();
        if (interfaceC3166tG0 != null) {
            interfaceC3166tG0.a();
            I0(J0.f45303q);
        }
        B b10 = obj instanceof B ? (B) obj : null;
        Throwable th = b10 != null ? b10.f45272a : null;
        if (!(interfaceC3163r0 instanceof B0)) {
            H0 h0C = interfaceC3163r0.c();
            if (h0C != null) {
                A0(h0C, th);
                return;
            }
            return;
        }
        try {
            ((B0) interfaceC3163r0).x(th);
        } catch (Throwable th2) {
            l0(new C("Exception in completion handler " + interfaceC3163r0 + " for " + this, th2));
        }
    }

    private final void E0(C3142g0 c3142g0) {
        H0 h10 = new H0();
        Object c3162q0 = h10;
        if (!c3142g0.b()) {
            c3162q0 = new C3162q0(h10);
        }
        androidx.concurrent.futures.b.a(f45274q, this, c3142g0, c3162q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(c cVar, C3168u c3168u, Object obj) {
        C3168u c3168uY0 = y0(c3168u);
        if (c3168uY0 == null || !W0(cVar, c3168uY0, obj)) {
            cVar.c().h(2);
            C3168u c3168uY1 = y0(c3168u);
            if (c3168uY1 == null || !W0(cVar, c3168uY1, obj)) {
                p(O(cVar, obj));
            }
        }
    }

    private final void F0(B0 b10) {
        b10.g(new H0());
        androidx.concurrent.futures.b.a(f45274q, this, b10, b10.m());
    }

    private final Throwable G(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C3175x0(A(), null, this) : th;
        }
        n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((L0) obj).b0();
    }

    private final int J0(Object obj) {
        if (obj instanceof C3142g0) {
            if (((C3142g0) obj).b()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f45274q, this, obj, D0.f45296g)) {
                return -1;
            }
            D0();
            return 1;
        }
        if (!(obj instanceof C3162q0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f45274q, this, obj, ((C3162q0) obj).c())) {
            return -1;
        }
        D0();
        return 1;
    }

    private final String K0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC3163r0) {
                return ((InterfaceC3163r0) obj).b() ? "Active" : "New";
            }
            return obj instanceof B ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.j()) {
            return "Cancelling";
        }
        return cVar.k() ? "Completing" : "Active";
    }

    private final Object O(c cVar, Object obj) throws Throwable {
        boolean zJ;
        Throwable thZ;
        B b10 = obj instanceof B ? (B) obj : null;
        Throwable th = b10 != null ? b10.f45272a : null;
        synchronized (cVar) {
            zJ = cVar.j();
            List listM = cVar.m(th);
            thZ = Z(cVar, listM);
            if (thZ != null) {
                n(thZ, listM);
            }
        }
        if (thZ != null && thZ != th) {
            obj = new B(thZ, false, 2, null);
        }
        if (thZ != null && (x(thZ) || k0(thZ))) {
            n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((B) obj).c();
        }
        if (!zJ) {
            B0(thZ);
        }
        C0(obj);
        androidx.concurrent.futures.b.a(f45274q, this, cVar, D0.g(obj));
        D(cVar, obj);
        return obj;
    }

    public static /* synthetic */ CancellationException O0(C0 c10, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return c10.L0(th, str);
    }

    private final boolean S0(InterfaceC3163r0 interfaceC3163r0, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f45274q, this, interfaceC3163r0, D0.g(obj))) {
            return false;
        }
        B0(null);
        C0(obj);
        D(interfaceC3163r0, obj);
        return true;
    }

    private final boolean T0(InterfaceC3163r0 interfaceC3163r0, Throwable th) throws Throwable {
        H0 h0E0 = e0(interfaceC3163r0);
        if (h0E0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f45274q, this, interfaceC3163r0, new c(h0E0, false, th))) {
            return false;
        }
        z0(h0E0, th);
        return true;
    }

    private final Object U0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC3163r0)) {
            return D0.f45290a;
        }
        if ((!(obj instanceof C3142g0) && !(obj instanceof B0)) || (obj instanceof C3168u) || (obj2 instanceof B)) {
            return V0((InterfaceC3163r0) obj, obj2);
        }
        return S0((InterfaceC3163r0) obj, obj2) ? obj2 : D0.f45292c;
    }

    private final Object V0(InterfaceC3163r0 interfaceC3163r0, Object obj) throws Throwable {
        H0 h0E0 = e0(interfaceC3163r0);
        if (h0E0 == null) {
            return D0.f45292c;
        }
        c cVar = interfaceC3163r0 instanceof c ? (c) interfaceC3163r0 : null;
        if (cVar == null) {
            cVar = new c(h0E0, false, null);
        }
        p026bb.D d10 = new p026bb.D();
        synchronized (cVar) {
            if (cVar.k()) {
                return D0.f45290a;
            }
            cVar.n(true);
            if (cVar != interfaceC3163r0 && !androidx.concurrent.futures.b.a(f45274q, this, interfaceC3163r0, cVar)) {
                return D0.f45292c;
            }
            boolean zJ = cVar.j();
            B b10 = obj instanceof B ? (B) obj : null;
            if (b10 != null) {
                cVar.a(b10.f45272a);
            }
            Throwable thF = zJ ? null : cVar.f();
            d10.f27317q = thF;
            D d11 = D.f10906a;
            if (thF != null) {
                z0(h0E0, thF);
            }
            C3168u c3168uY0 = y0(h0E0);
            if (c3168uY0 != null && W0(cVar, c3168uY0, obj)) {
                return D0.f45291b;
            }
            h0E0.h(2);
            C3168u c3168uY1 = y0(h0E0);
            return (c3168uY1 == null || !W0(cVar, c3168uY1, obj)) ? O(cVar, obj) : D0.f45291b;
        }
    }

    private final boolean W0(c cVar, C3168u c3168u, Object obj) {
        while (AbstractC3179z0.l(c3168u.f45390u, false, new b(this, cVar, c3168u, obj)) == J0.f45303q) {
            c3168u = y0(c3168u);
            if (c3168u == null) {
                return false;
            }
        }
        return true;
    }

    private final Throwable X(Object obj) {
        B b10 = obj instanceof B ? (B) obj : null;
        if (b10 != null) {
            return b10.f45272a;
        }
        return null;
    }

    private final Throwable Z(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.j()) {
                return new C3175x0(A(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof U0) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof U0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final H0 e0(InterfaceC3163r0 interfaceC3163r0) {
        H0 h0C = interfaceC3163r0.c();
        if (h0C != null) {
            return h0C;
        }
        if (interfaceC3163r0 instanceof C3142g0) {
            return new H0();
        }
        if (interfaceC3163r0 instanceof B0) {
            F0((B0) interfaceC3163r0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC3163r0).toString());
    }

    private final void n(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                AbstractC1151c.a(th, th2);
            }
        }
    }

    private final boolean q0() {
        Object objH0;
        do {
            objH0 = h0();
            if (!(objH0 instanceof InterfaceC3163r0)) {
                return false;
            }
        } while (J0(objH0) < 0);
        return true;
    }

    private final Object r(e eVar) {
        a aVar = new a(Ra.b.c(eVar), this);
        aVar.D();
        AbstractC3161q.a(aVar, A0.m(this, false, new M0(aVar), 1, null));
        Object objW = aVar.w();
        if (objW == Ra.b.e()) {
            h.c(eVar);
        }
        return objW;
    }

    private final Object r0(e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        AbstractC3161q.a(c3157o, A0.m(this, false, new N0(c3157o), 1, null));
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            h.c(eVar);
        }
        return objW == Ra.b.e() ? objW : D.f10906a;
    }

    private final Object s0(Object obj) throws Throwable {
        Throwable thG = null;
        while (true) {
            Object objH0 = h0();
            if (objH0 instanceof c) {
                synchronized (objH0) {
                    if (((c) objH0).l()) {
                        return D0.f45293d;
                    }
                    boolean zJ = ((c) objH0).j();
                    if (obj != null || !zJ) {
                        if (thG == null) {
                            thG = G(obj);
                        }
                        ((c) objH0).a(thG);
                    }
                    Throwable thF = zJ ? null : ((c) objH0).f();
                    if (thF != null) {
                        z0(((c) objH0).c(), thF);
                    }
                    return D0.f45290a;
                }
            }
            if (!(objH0 instanceof InterfaceC3163r0)) {
                return D0.f45293d;
            }
            if (thG == null) {
                thG = G(obj);
            }
            InterfaceC3163r0 interfaceC3163r0 = (InterfaceC3163r0) objH0;
            if (!interfaceC3163r0.b()) {
                Object objU0 = U0(objH0, new B(thG, false, 2, null));
                if (objU0 == D0.f45290a) {
                    throw new IllegalStateException(("Cannot happen in " + objH0).toString());
                }
                if (objU0 != D0.f45292c) {
                    return objU0;
                }
            } else if (T0(interfaceC3163r0, thG)) {
                return D0.f45290a;
            }
        }
    }

    private final Object w(Object obj) {
        Object objU0;
        do {
            Object objH0 = h0();
            if (!(objH0 instanceof InterfaceC3163r0) || ((objH0 instanceof c) && ((c) objH0).k())) {
                return D0.f45290a;
            }
            objU0 = U0(objH0, new B(G(obj), false, 2, null));
        } while (objU0 == D0.f45292c);
        return objU0;
    }

    private final boolean x(Throwable th) {
        if (o0()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        InterfaceC3166t interfaceC3166tG0 = g0();
        if (interfaceC3166tG0 == null || interfaceC3166tG0 == J0.f45303q) {
            return z10;
        }
        return interfaceC3166tG0.f(th) || z10;
    }

    private final C3168u y0(C0717o c0717o) {
        while (c0717o.r()) {
            c0717o = c0717o.n();
        }
        while (true) {
            c0717o = c0717o.m();
            if (!c0717o.r()) {
                if (c0717o instanceof C3168u) {
                    return (C3168u) c0717o;
                }
                if (c0717o instanceof H0) {
                    return null;
                }
            }
        }
    }

    private final void z0(H0 h10, Throwable th) throws Throwable {
        B0(th);
        h10.h(4);
        Object objL = h10.l();
        n.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C c10 = null;
        for (C0717o c0717oM = (C0717o) objL; !n.c(c0717oM, h10); c0717oM = c0717oM.m()) {
            if ((c0717oM instanceof B0) && ((B0) c0717oM).w()) {
                try {
                    ((B0) c0717oM).x(th);
                } catch (Throwable th2) {
                    if (c10 != null) {
                        AbstractC1151c.a(c10, th2);
                    } else {
                        c10 = new C("Exception in completion handler " + c0717oM + " for " + this, th2);
                        D d10 = D.f10906a;
                    }
                }
            }
        }
        if (c10 != null) {
            l0(c10);
        }
        x(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String A() {
        return "Job was cancelled";
    }

    public boolean C(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return t(th) && c0();
    }

    @Override // p336xc.InterfaceC3173w0
    public final InterfaceC3136d0 E(boolean z10, boolean z11, Function1 function1) {
        return n0(z11, z10 ? new C3169u0(function1) : new C3171v0(function1));
    }

    public final void H0(B0 b10) {
        Object objH0;
        do {
            objH0 = h0();
            if (!(objH0 instanceof B0)) {
                if (!(objH0 instanceof InterfaceC3163r0) || ((InterfaceC3163r0) objH0).c() == null) {
                    return;
                }
                b10.s();
                return;
            }
            if (objH0 != b10) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f45274q, this, objH0, D0.f45296g));
    }

    public final void I0(InterfaceC3166t interfaceC3166t) {
        f45275r.set(this, interfaceC3166t);
    }

    @Override // p336xc.InterfaceC3173w0
    public final CancellationException J() {
        Object objH0 = h0();
        if (!(objH0 instanceof c)) {
            if (objH0 instanceof InterfaceC3163r0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objH0 instanceof B) {
                return O0(this, ((B) objH0).f45272a, null, 1, null);
            }
            return new C3175x0(S.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objH0).f();
        if (thF != null) {
            CancellationException cancellationExceptionL0 = L0(thF, S.a(this) + " is cancelling");
            if (cancellationExceptionL0 != null) {
                return cancellationExceptionL0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected final CancellationException L0(Throwable th, String str) {
        CancellationException c3175x0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c3175x0 == null) {
            if (str == null) {
                str = A();
            }
            c3175x0 = new C3175x0(str, th, this);
        }
        return c3175x0;
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return InterfaceC3173w0.a.b(this, obj, function2);
    }

    @Override // p336xc.InterfaceC3173w0
    public final Object N0(e eVar) {
        if (q0()) {
            Object objR0 = r0(eVar);
            return objR0 == Ra.b.e() ? objR0 : D.f10906a;
        }
        AbstractC3179z0.i(eVar.a());
        return D.f10906a;
    }

    @Override // p336xc.InterfaceC3173w0
    public final InterfaceC3166t P(InterfaceC3170v interfaceC3170v) {
        C3168u c3168u = new C3168u(interfaceC3170v);
        c3168u.y(this);
        while (true) {
            Object objH0 = h0();
            if (objH0 instanceof C3142g0) {
                C3142g0 c3142g0 = (C3142g0) objH0;
                if (!c3142g0.b()) {
                    E0(c3142g0);
                } else if (androidx.concurrent.futures.b.a(f45274q, this, objH0, c3168u)) {
                    return c3168u;
                }
            } else {
                Throwable thF = null;
                if (!(objH0 instanceof InterfaceC3163r0)) {
                    Object objH1 = h0();
                    B b10 = objH1 instanceof B ? (B) objH1 : null;
                    c3168u.x(b10 != null ? b10.f45272a : null);
                    return J0.f45303q;
                }
                H0 h0C = ((InterfaceC3163r0) objH0).c();
                if (h0C != null) {
                    if (!h0C.d(c3168u, 7)) {
                        boolean zD = h0C.d(c3168u, 3);
                        Object objH2 = h0();
                        if (objH2 instanceof c) {
                            thF = ((c) objH2).f();
                        } else {
                            B b11 = objH2 instanceof B ? (B) objH2 : null;
                            if (b11 != null) {
                                thF = b11.f45272a;
                            }
                        }
                        c3168u.x(thF);
                        if (!zD) {
                            return J0.f45303q;
                        }
                    }
                    return c3168u;
                }
                n.e(objH0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                F0((B0) objH0);
            }
        }
    }

    public final String P0() {
        return w0() + '{' + K0(h0()) + '}';
    }

    public final Object R() throws Throwable {
        Object objH0 = h0();
        if (objH0 instanceof InterfaceC3163r0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objH0 instanceof B) {
            throw ((B) objH0).f45272a;
        }
        return D0.h(objH0);
    }

    @Override // Qa.i
    public i R0(i iVar) {
        return InterfaceC3173w0.a.e(this, iVar);
    }

    @Override // p336xc.InterfaceC3173w0
    public final InterfaceC3136d0 S(Function1 function1) {
        return n0(true, new C3171v0(function1));
    }

    @Override // p336xc.InterfaceC3173w0
    public boolean b() {
        Object objH0 = h0();
        return (objH0 instanceof InterfaceC3163r0) && ((InterfaceC3163r0) objH0).b();
    }

    @Override // p336xc.L0
    public CancellationException b0() {
        Throwable thF;
        Object objH0 = h0();
        if (objH0 instanceof c) {
            thF = ((c) objH0).f();
        } else if (objH0 instanceof B) {
            thF = ((B) objH0).f45272a;
        } else {
            if (objH0 instanceof InterfaceC3163r0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objH0).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C3175x0("Parent job is " + K0(objH0), thF, this);
    }

    public boolean c0() {
        return true;
    }

    public boolean d0() {
        return false;
    }

    @Override // p336xc.InterfaceC3173w0
    public final p294uc.i e() {
        return l.b(new d(null));
    }

    public InterfaceC3173w0 f0() {
        InterfaceC3166t interfaceC3166tG0 = g0();
        if (interfaceC3166tG0 != null) {
            return interfaceC3166tG0.getParent();
        }
        return null;
    }

    public final InterfaceC3166t g0() {
        return (InterfaceC3166t) f45275r.get(this);
    }

    @Override // Qa.i.b
    public final i.c getKey() {
        return InterfaceC3173w0.f45394o;
    }

    public final Object h0() {
        return f45274q.get(this);
    }

    public final boolean isCancelled() {
        Object objH0 = h0();
        if (objH0 instanceof B) {
            return true;
        }
        return (objH0 instanceof c) && ((c) objH0).j();
    }

    @Override // p336xc.InterfaceC3173w0
    public void j(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new C3175x0(A(), null, this);
        }
        v(cancellationException);
    }

    protected boolean k0(Throwable th) {
        return false;
    }

    @Override // Qa.i.b, Qa.i
    public i.b m(i.c cVar) {
        return InterfaceC3173w0.a.c(this, cVar);
    }

    protected final void m0(InterfaceC3173w0 interfaceC3173w0) {
        if (interfaceC3173w0 == null) {
            I0(J0.f45303q);
            return;
        }
        interfaceC3173w0.start();
        InterfaceC3166t interfaceC3166tP = interfaceC3173w0.P(this);
        I0(interfaceC3166tP);
        if (o()) {
            interfaceC3166tP.a();
            I0(J0.f45303q);
        }
    }

    public final InterfaceC3136d0 n0(boolean z10, B0 b10) {
        boolean z11;
        boolean zD;
        b10.y(this);
        while (true) {
            Object objH0 = h0();
            z11 = true;
            if (!(objH0 instanceof C3142g0)) {
                if (!(objH0 instanceof InterfaceC3163r0)) {
                    z11 = false;
                    break;
                }
                InterfaceC3163r0 interfaceC3163r0 = (InterfaceC3163r0) objH0;
                H0 h0C = interfaceC3163r0.c();
                if (h0C == null) {
                    n.e(objH0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    F0((B0) objH0);
                } else {
                    if (b10.w()) {
                        c cVar = interfaceC3163r0 instanceof c ? (c) interfaceC3163r0 : null;
                        Throwable thF = cVar != null ? cVar.f() : null;
                        if (thF != null) {
                            if (z10) {
                                b10.x(thF);
                            }
                            return J0.f45303q;
                        }
                        zD = h0C.d(b10, 5);
                    } else {
                        zD = h0C.d(b10, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                C3142g0 c3142g0 = (C3142g0) objH0;
                if (!c3142g0.b()) {
                    E0(c3142g0);
                } else if (androidx.concurrent.futures.b.a(f45274q, this, objH0, b10)) {
                    break;
                }
            }
        }
        if (z11) {
            return b10;
        }
        if (z10) {
            Object objH1 = h0();
            B b11 = objH1 instanceof B ? (B) objH1 : null;
            b10.x(b11 != null ? b11.f45272a : null);
        }
        return J0.f45303q;
    }

    @Override // p336xc.InterfaceC3173w0
    public final boolean o() {
        return !(h0() instanceof InterfaceC3163r0);
    }

    protected boolean o0() {
        return false;
    }

    @Override // Qa.i
    public i p0(i.c cVar) {
        return InterfaceC3173w0.a.d(this, cVar);
    }

    protected final Object q(e eVar) throws Throwable {
        Object objH0;
        do {
            objH0 = h0();
            if (!(objH0 instanceof InterfaceC3163r0)) {
                if (objH0 instanceof B) {
                    throw ((B) objH0).f45272a;
                }
                return D0.h(objH0);
            }
        } while (J0(objH0) < 0);
        return r(eVar);
    }

    public final boolean s(Throwable th) {
        return t(th);
    }

    @Override // p336xc.InterfaceC3173w0
    public final boolean start() {
        int iJ0;
        do {
            iJ0 = J0(h0());
            if (iJ0 == 0) {
                return false;
            }
        } while (iJ0 != 1);
        return true;
    }

    public final boolean t(Object obj) throws Throwable {
        Object objS0 = D0.f45290a;
        if (d0() && (objS0 = w(obj)) == D0.f45291b) {
            return true;
        }
        if (objS0 == D0.f45290a) {
            objS0 = s0(obj);
        }
        if (objS0 == D0.f45290a || objS0 == D0.f45291b) {
            return true;
        }
        if (objS0 == D0.f45293d) {
            return false;
        }
        p(objS0);
        return true;
    }

    public final boolean t0(Object obj) {
        Object objU0;
        do {
            objU0 = U0(h0(), obj);
            if (objU0 == D0.f45290a) {
                return false;
            }
            if (objU0 == D0.f45291b) {
                return true;
            }
        } while (objU0 == D0.f45292c);
        p(objU0);
        return true;
    }

    public String toString() {
        return P0() + '@' + S.b(this);
    }

    public final Object u0(Object obj) {
        Object objU0;
        do {
            objU0 = U0(h0(), obj);
            if (objU0 == D0.f45290a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, X(obj));
            }
        } while (objU0 == D0.f45292c);
        return objU0;
    }

    public void v(Throwable th) throws Throwable {
        t(th);
    }

    public String w0() {
        return S.a(this);
    }

    @Override // p336xc.InterfaceC3170v
    public final void x0(L0 l10) throws Throwable {
        t(l10);
    }

    protected void D0() {
    }

    protected void B0(Throwable th) {
    }

    protected void C0(Object obj) {
    }

    public void l0(Throwable th) throws Throwable {
        throw th;
    }

    protected void p(Object obj) {
    }
}
