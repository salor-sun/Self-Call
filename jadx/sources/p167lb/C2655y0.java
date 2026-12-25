package p167lb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Yb.e;
import Za.b;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p111hb.f;
import p125ib.j;
import p125ib.k;
import p126ic.S;
import p181mb.h;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.W;
import p251rb.c0;
import p251rb.t0;

/* JADX INFO: renamed from: lb.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2655y0 implements j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final /* synthetic */ k[] f39141v = {E.j(new x(C2655y0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0)), E.j(new x(C2655y0.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A f39142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f39143r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j.a f39144s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a1.a f39145t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a1.a f39146u;

    /* JADX INFO: renamed from: lb.y0$a */
    private static final class a implements Type {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Type[] f39147q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f39148r;

        public a(Type[] typeArr) {
            n.g(typeArr, "types");
            this.f39147q = typeArr;
            this.f39148r = Arrays.hashCode(typeArr);
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Arrays.equals(this.f39147q, ((a) obj).f39147q);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return AbstractC1193n.n0(this.f39147q, ", ", "[", "]", 0, null, null, 56, null);
        }

        public int hashCode() {
            return this.f39148r;
        }

        public String toString() {
            return getTypeName();
        }
    }

    public C2655y0(A a10, int i10, j.a aVar, p012ab.a aVar2) {
        n.g(a10, "callable");
        n.g(aVar, "kind");
        n.g(aVar2, "computeDescriptor");
        this.f39142q = a10;
        this.f39143r = i10;
        this.f39144s = aVar;
        this.f39145t = a1.b(aVar2);
        this.f39146u = a1.b(new C2651w0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type c(C2655y0 c2655y0) {
        List listL0;
        W wV = c2655y0.v();
        if ((wV instanceof c0) && n.c(j1.i(c2655y0.f39142q.j0()), wV) && c2655y0.f39142q.j0().l() == InterfaceC2928b.a.FAKE_OVERRIDE) {
            InterfaceC2939m interfaceC2939mB = c2655y0.f39142q.j0().b();
            n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class clsQ = j1.q((InterfaceC2931e) interfaceC2939mB);
            if (clsQ != null) {
                return clsQ;
            }
            throw new Y0("Cannot determine receiver Java type of inherited declaration: " + wV);
        }
        h hVarB0 = c2655y0.f39142q.b0();
        if (!(hVarB0 instanceof p181mb.n)) {
            if (!(hVarB0 instanceof mb.n.b)) {
                return (Type) hVarB0.a().get(c2655y0.getIndex());
            }
            Class[] clsArr = (Class[]) ((Collection) ((mb.n.b) hVarB0).f().get(c2655y0.getIndex())).toArray(new Class[0]);
            return c2655y0.q((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        if (c2655y0.f39142q.h0()) {
            p181mb.n nVar = (p181mb.n) hVarB0;
            f fVarG = nVar.g(c2655y0.getIndex() + 1);
            int iO = nVar.g(0).o() + 1;
            listL0 = AbstractC1199u.L0(nVar.a(), new f(fVarG.n() - iO, fVarG.o() - iO));
        } else {
            p181mb.n nVar2 = (p181mb.n) hVarB0;
            listL0 = AbstractC1199u.L0(nVar2.a(), nVar2.g(c2655y0.getIndex()));
        }
        Type[] typeArr = (Type[]) listL0.toArray(new Type[0]);
        return c2655y0.q((Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(C2655y0 c2655y0) {
        return j1.e(c2655y0.v());
    }

    private final Type q(Type... typeArr) {
        int length = typeArr.length;
        if (length != 0) {
            return length != 1 ? new a(typeArr) : (Type) AbstractC1193n.v0(typeArr);
        }
        throw new b("Expected at least 1 type for compound type");
    }

    private final W v() {
        Object objB = this.f39145t.b(this, f39141v[0]);
        n.f(objB, "getValue(...)");
        return (W) objB;
    }

    @Override // p125ib.j
    public boolean C() {
        W wV = v();
        t0 t0Var = wV instanceof t0 ? (t0) wV : null;
        if (t0Var != null) {
            return e.f(t0Var);
        }
        return false;
    }

    @Override // p125ib.j
    public boolean a() {
        W wV = v();
        return (wV instanceof t0) && ((t0) wV).y0() != null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2655y0)) {
            return false;
        }
        C2655y0 c2655y0 = (C2655y0) obj;
        return n.c(this.f39142q, c2655y0.f39142q) && getIndex() == c2655y0.getIndex();
    }

    @Override // p125ib.b
    public List getAnnotations() {
        Object objB = this.f39146u.b(this, f39141v[1]);
        n.f(objB, "getValue(...)");
        return (List) objB;
    }

    @Override // p125ib.j
    public int getIndex() {
        return this.f39143r;
    }

    @Override // p125ib.j
    public String getName() {
        W wV = v();
        t0 t0Var = wV instanceof t0 ? (t0) wV : null;
        if (t0Var == null || t0Var.b().l0()) {
            return null;
        }
        Qb.f name = t0Var.getName();
        n.f(name, "getName(...)");
        if (name.m()) {
            return null;
        }
        return name.f();
    }

    @Override // p125ib.j
    public p125ib.n getType() {
        S type = v().getType();
        n.f(type, "getType(...)");
        return new U0(type, new C2653x0(this));
    }

    public int hashCode() {
        return (this.f39142q.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // p125ib.j
    public j.a l() {
        return this.f39144s;
    }

    public final A r() {
        return this.f39142q;
    }

    public String toString() {
        return e1.f39048a.j(this);
    }
}
