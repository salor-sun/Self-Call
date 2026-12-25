package p167lb;

import Jb.r;
import Ma.D;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.E;
import p026bb.K;
import p026bb.n;
import p026bb.x;
import p098gc.InterfaceC2455s;
import p098gc.InterfaceC2456t;
import p125ib.d;
import p125ib.k;
import p125ib.o;
import p125ib.q;
import p126ic.N0;
import p126ic.S;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.m0;
import p321wb.f;

/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements o, Y {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final /* synthetic */ k[] f38993t = {E.j(new x(W0.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m0 f38994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a1.a f38995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final X0 f38996s;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38997a;

        static {
            int[] iArr = new int[N0.values().length];
            try {
                iArr[N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38997a = iArr;
        }
    }

    public W0(X0 x10, m0 m0Var) {
        X xD;
        Object objU;
        n.g(m0Var, "descriptor");
        this.f38994q = m0Var;
        this.f38995r = a1.b(new V0(this));
        if (x10 == null) {
            InterfaceC2939m interfaceC2939mB = g().b();
            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (interfaceC2939mB instanceof InterfaceC2931e) {
                objU = d((InterfaceC2931e) interfaceC2939mB);
            } else {
                if (!(interfaceC2939mB instanceof InterfaceC2928b)) {
                    throw new Y0("Unknown type parameter container: " + interfaceC2939mB);
                }
                InterfaceC2939m interfaceC2939mB2 = ((InterfaceC2928b) interfaceC2939mB).b();
                n.f(interfaceC2939mB2, "getContainingDeclaration(...)");
                if (interfaceC2939mB2 instanceof InterfaceC2931e) {
                    xD = d((InterfaceC2931e) interfaceC2939mB2);
                } else {
                    InterfaceC2456t interfaceC2456t = interfaceC2939mB instanceof InterfaceC2456t ? (InterfaceC2456t) interfaceC2939mB : null;
                    if (interfaceC2456t == null) {
                        throw new Y0("Non-class callable descriptor must be deserialized: " + interfaceC2939mB);
                    }
                    d dVarE = Za.a.e(b(interfaceC2456t));
                    n.e(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    xD = (X) dVarE;
                }
                objU = interfaceC2939mB.U(new C2625j(xD), D.f10906a);
            }
            x10 = (X0) objU;
        }
        this.f38996s = x10;
    }

    private final Class b(InterfaceC2456t interfaceC2456t) {
        Class clsE;
        InterfaceC2455s interfaceC2455sP = interfaceC2456t.P();
        r rVar = interfaceC2455sP instanceof r ? (r) interfaceC2455sP : null;
        Jb.x xVarG = rVar != null ? rVar.g() : null;
        f fVar = xVarG instanceof f ? (f) xVarG : null;
        if (fVar != null && (clsE = fVar.e()) != null) {
            return clsE;
        }
        throw new Y0("Container of deserialized member is not resolved: " + interfaceC2456t);
    }

    private final X d(InterfaceC2931e interfaceC2931e) {
        Class clsQ = j1.q(interfaceC2931e);
        X x10 = (X) (clsQ != null ? Za.a.e(clsQ) : null);
        if (x10 != null) {
            return x10;
        }
        throw new Y0("Type parameter container is not resolved: " + interfaceC2931e.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(W0 w10) {
        List upperBounds = w10.g().getUpperBounds();
        n.f(upperBounds, "getUpperBounds(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new U0((S) it.next(), null, 2, null));
        }
        return arrayList;
    }

    @Override // p167lb.Y
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m0 g() {
        return this.f38994q;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof W0)) {
            return false;
        }
        W0 w10 = (W0) obj;
        return n.c(this.f38996s, w10.f38996s) && n.c(getName(), w10.getName());
    }

    @Override // p125ib.o
    public String getName() {
        String strF = g().getName().f();
        n.f(strF, "asString(...)");
        return strF;
    }

    @Override // p125ib.o
    public List getUpperBounds() {
        Object objB = this.f38995r.b(this, f38993t[0]);
        n.f(objB, "getValue(...)");
        return (List) objB;
    }

    public int hashCode() {
        return (this.f38996s.hashCode() * 31) + getName().hashCode();
    }

    @Override // p125ib.o
    public q o() {
        int i10 = a.f38997a[g().o().ordinal()];
        if (i10 == 1) {
            return q.INVARIANT;
        }
        if (i10 == 2) {
            return q.IN;
        }
        if (i10 == 3) {
            return q.OUT;
        }
        throw new Ma.n();
    }

    public String toString() {
        return K.f27322q.a(this);
    }
}
