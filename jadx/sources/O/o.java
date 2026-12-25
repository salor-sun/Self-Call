package O;

import G.C0804a1;
import G.C0854r1;
import G.InterfaceC0826i;
import G.InterfaceC0849p1;
import G.InterfaceC0852q1;
import G.b2;
import Ma.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p225q.O;
import p225q.P;
import p225q.a0;
import p225q.b0;
import p225q.c0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC0849p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set f11800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private S.f f11801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I.c f11802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private P f11803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private I.c f11804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final I.c f11805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final I.c f11806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private P f11807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f11808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f11809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b0 f11810k;

    public o() {
        I.c cVar = new I.c(new C0854r1[16], 0);
        this.f11802c = cVar;
        this.f11803d = c0.b();
        this.f11804e = cVar;
        this.f11805f = new I.c(new Object[16], 0);
        this.f11806g = new I.c(new p012ab.a[16], 0);
    }

    private final void l(I.c cVar) {
        Set set = this.f11800a;
        if (set == null) {
            return;
        }
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            C0854r1 c0854r1 = (C0854r1) objArr[i10];
            InterfaceC0852q1 interfaceC0852q1B = c0854r1.b();
            set.remove(interfaceC0852q1B);
            try {
                interfaceC0852q1B.a();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                S.f fVar = this.f11801b;
                if (fVar != null) {
                    fVar.a(th, c0854r1);
                }
                throw th;
            }
        }
    }

    private static final boolean p(C0854r1 c0854r1, I.c cVar) {
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            InterfaceC0852q1 interfaceC0852q1B = ((C0854r1) objArr[i10]).b();
            if (interfaceC0852q1B instanceof j) {
                I.c cVarB = ((j) interfaceC0852q1B).b();
                if (cVarB.r(c0854r1) || p(c0854r1, cVarB)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object obj) {
        this.f11805f.b(obj);
    }

    @Override // G.InterfaceC0849p1
    public void a(InterfaceC0826i interfaceC0826i) {
        s(interfaceC0826i);
    }

    @Override // G.InterfaceC0849p1
    public void b(C0854r1 c0854r1) {
        if (this.f11803d.a(c0854r1)) {
            this.f11803d.y(c0854r1);
            if (!this.f11804e.r(c0854r1) && !this.f11802c.r(c0854r1)) {
                p(c0854r1, this.f11802c);
            }
            Set set = this.f11800a;
            if (set == null) {
                return;
            } else {
                set.add(c0854r1.b());
            }
        }
        b0 b0Var = this.f11810k;
        if (b0Var == null || !b0Var.a(c0854r1)) {
            s(c0854r1);
        }
    }

    @Override // G.InterfaceC0849p1
    public void c(C0804a1 c0804a1) {
        I.c cVar;
        O o10 = this.f11808i;
        if (o10 == null || ((j) o10.e(c0804a1)) == null) {
            return;
        }
        ArrayList arrayList = this.f11809j;
        if (arrayList != null && (cVar = (I.c) b2.i(arrayList)) != null) {
            this.f11804e = cVar;
        }
        o10.u(c0804a1);
    }

    @Override // G.InterfaceC0849p1
    public void d(C0804a1 c0804a1) {
        Set set = this.f11800a;
        if (set == null) {
            return;
        }
        j jVar = new j(set);
        O oB = this.f11808i;
        if (oB == null) {
            oB = a0.b();
            this.f11808i = oB;
        }
        oB.x(c0804a1, jVar);
        this.f11804e.b(new C0854r1(jVar, null));
    }

    @Override // G.InterfaceC0849p1
    public void e(InterfaceC0826i interfaceC0826i) {
        P pB = this.f11807h;
        if (pB == null) {
            pB = c0.b();
            this.f11807h = pB;
        }
        pB.w(interfaceC0826i);
        s(interfaceC0826i);
    }

    @Override // G.InterfaceC0849p1
    public void f(C0804a1 c0804a1) {
        O o10 = this.f11808i;
        j jVar = o10 != null ? (j) o10.e(c0804a1) : null;
        if (jVar != null) {
            ArrayList arrayListC = this.f11809j;
            if (arrayListC == null) {
                arrayListC = b2.c(null, 1, null);
                this.f11809j = arrayListC;
            }
            b2.j(arrayListC, this.f11804e);
            this.f11804e = jVar.b();
        }
    }

    @Override // G.InterfaceC0849p1
    public void g(C0854r1 c0854r1) {
        this.f11804e.b(c0854r1);
        this.f11803d.h(c0854r1);
    }

    @Override // G.InterfaceC0849p1
    public void h(p012ab.a aVar) {
        this.f11806g.b(aVar);
    }

    public final void i() {
        this.f11800a = null;
        this.f11801b = null;
        this.f11802c.l();
        this.f11803d.m();
        this.f11804e = this.f11802c;
        this.f11805f.l();
        this.f11806g.l();
        this.f11807h = null;
        this.f11808i = null;
        this.f11809j = null;
    }

    public final void j() {
        Set set = this.f11800a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Object objA = v.f11819a.a("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                InterfaceC0852q1 interfaceC0852q1 = (InterfaceC0852q1) it.next();
                it.remove();
                interfaceC0852q1.c();
            }
            D d10 = D.f10906a;
        } finally {
            v.f11819a.b(objA);
        }
    }

    public final void k(InterfaceC0826i interfaceC0826i) {
        if (this.f11805f.r(interfaceC0826i)) {
            interfaceC0826i.h();
        }
    }

    public final void m() {
        Set set = this.f11800a;
        if (set == null) {
            return;
        }
        this.f11810k = null;
        if (this.f11805f.o() != 0) {
            Object objA = v.f11819a.a("Compose:onForgotten");
            try {
                P p10 = this.f11807h;
                int iO = this.f11805f.o();
                while (true) {
                    iO--;
                    if (-1 >= iO) {
                        break;
                    }
                    Object obj = this.f11805f.f7230q[iO];
                    try {
                        if (obj instanceof C0854r1) {
                            InterfaceC0852q1 interfaceC0852q1B = ((C0854r1) obj).b();
                            set.remove(interfaceC0852q1B);
                            interfaceC0852q1B.d();
                        }
                        if (obj instanceof InterfaceC0826i) {
                            if (p10 == null || !p10.a(obj)) {
                                ((InterfaceC0826i) obj).h();
                            } else {
                                ((InterfaceC0826i) obj).c();
                            }
                        }
                        D d10 = D.f10906a;
                    } catch (Throwable th) {
                        S.f fVar = this.f11801b;
                        if (fVar != null) {
                            fVar.a(th, obj);
                        }
                        throw th;
                    }
                }
                D d11 = D.f10906a;
                v.f11819a.b(objA);
            } catch (Throwable th2) {
                v.f11819a.b(objA);
                throw th2;
            }
        }
        if (this.f11802c.o() != 0) {
            Object objA2 = v.f11819a.a("Compose:onRemembered");
            try {
                l(this.f11802c);
                D d12 = D.f10906a;
            } finally {
                v.f11819a.b(objA2);
            }
        }
    }

    public final void n() {
        if (this.f11806g.o() != 0) {
            Object objA = v.f11819a.a("Compose:sideeffects");
            try {
                I.c cVar = this.f11806g;
                Object[] objArr = cVar.f7230q;
                int iO = cVar.o();
                for (int i10 = 0; i10 < iO; i10++) {
                    ((p012ab.a) objArr[i10]).invoke();
                }
                this.f11806g.l();
                D d10 = D.f10906a;
            } finally {
                v.f11819a.b(objA);
            }
        }
    }

    public final b0 o() {
        if (!this.f11803d.e()) {
            return null;
        }
        P p10 = this.f11803d;
        this.f11803d = c0.b();
        this.f11802c.l();
        return p10;
    }

    public final void q(b0 b0Var) {
        this.f11810k = b0Var;
    }

    public final void r(Set set, S.f fVar) {
        i();
        this.f11800a = set;
        this.f11801b = fVar;
    }
}
