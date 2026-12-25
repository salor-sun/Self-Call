package p167lb;

import Ab.AbstractC0642o;
import Ma.j;
import Ma.m;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1946d;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p125ib.g;
import p125ib.k;
import p181mb.h;
import p181mb.o;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.Y;
import p251rb.Z;
import p251rb.a0;
import p251rb.b0;
import p293ub.L;
import p293ub.M;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K0 extends A implements k {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final b f38944C = new b(null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Object f38945D = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Lazy f38946A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final a1.a f38947B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AbstractC2614d0 f38948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f38949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f38950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object f38951z;

    public static abstract class a extends A implements g, k.a {
        @Override // p167lb.A
        public AbstractC2614d0 c0() {
            return o().c0();
        }

        @Override // p167lb.A
        public h d0() {
            return null;
        }

        @Override // p167lb.A
        public boolean h0() {
            return o().h0();
        }

        public abstract Y j0();

        /* JADX INFO: renamed from: k0 */
        public abstract K0 o();

        @Override // p125ib.c
        public boolean s() {
            return j0().s();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static abstract class c extends a implements k.b {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final /* synthetic */ k[] f38952y = {E.j(new x(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final a1.a f38953w = a1.b(new L0(this));

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final Lazy f38954x = j.a(m.PUBLICATION, new M0(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final h n0(c cVar) {
            return P0.b(cVar, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final a0 o0(c cVar) {
            a0 a0VarH = cVar.o().j0().h();
            if (a0VarH != null) {
                return a0VarH;
            }
            L lD = Ub.h.d(cVar.o().j0(), p265sb.h.f43060m.b());
            n.f(lD, "createDefaultGetter(...)");
            return lD;
        }

        @Override // p167lb.A
        public h b0() {
            return (h) this.f38954x.getValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && n.c(o(), ((c) obj).o());
        }

        @Override // p125ib.c
        public String getName() {
            return "<get-" + o().getName() + '>';
        }

        public int hashCode() {
            return o().hashCode();
        }

        @Override // lb.K0.a
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a0 j0() {
            Object objB = this.f38953w.b(this, f38952y[0]);
            n.f(objB, "getValue(...)");
            return (a0) objB;
        }

        public String toString() {
            return "getter of " + o();
        }
    }

    public static abstract class d extends a implements ib.h.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final /* synthetic */ k[] f38955y = {E.j(new x(d.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final a1.a f38956w = a1.b(new N0(this));

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final Lazy f38957x = j.a(m.PUBLICATION, new O0(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final h n0(d dVar) {
            return P0.b(dVar, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b0 o0(d dVar) {
            b0 b0VarJ = dVar.o().j0().j();
            if (b0VarJ != null) {
                return b0VarJ;
            }
            Z zJ0 = dVar.o().j0();
            sb.h.a aVar = p265sb.h.f43060m;
            M mE = Ub.h.e(zJ0, aVar.b(), aVar.b());
            n.f(mE, "createDefaultSetter(...)");
            return mE;
        }

        @Override // p167lb.A
        public h b0() {
            return (h) this.f38957x.getValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && n.c(o(), ((d) obj).o());
        }

        @Override // p125ib.c
        public String getName() {
            return "<set-" + o().getName() + '>';
        }

        public int hashCode() {
            return o().hashCode();
        }

        @Override // lb.K0.a
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public b0 j0() {
            Object objB = this.f38956w.b(this, f38955y[0]);
            n.f(objB, "getValue(...)");
            return (b0) objB;
        }

        public String toString() {
            return "setter of " + o();
        }
    }

    private K0(AbstractC2614d0 abstractC2614d0, String str, String str2, Z z10, Object obj) {
        this.f38948w = abstractC2614d0;
        this.f38949x = str;
        this.f38950y = str2;
        this.f38951z = obj;
        this.f38946A = j.a(m.PUBLICATION, new I0(this));
        a1.a aVarC = a1.c(z10, new J0(this));
        n.f(aVarC, "lazySoft(...)");
        this.f38947B = aVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Z j0(K0 k10) {
        return k10.c0().J(k10.getName(), k10.f38950y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field k0(K0 k10) {
        Class<?> enclosingClass;
        AbstractC2637p abstractC2637pF = f1.f39054a.f(k10.j0());
        if (!(abstractC2637pF instanceof AbstractC2637p.c)) {
            if (abstractC2637pF instanceof AbstractC2637p.a) {
                return ((AbstractC2637p.a) abstractC2637pF).b();
            }
            if ((abstractC2637pF instanceof AbstractC2637p.b) || (abstractC2637pF instanceof AbstractC2637p.d)) {
                return null;
            }
            throw new Ma.n();
        }
        AbstractC2637p.c cVar = (AbstractC2637p.c) abstractC2637pF;
        Z zB = cVar.b();
        Pb.d.a aVarD = Pb.h.d(Pb.h.f12919a, cVar.e(), cVar.d(), cVar.g(), false, 8, null);
        if (aVarD == null) {
            return null;
        }
        if (AbstractC0642o.e(zB) || Pb.h.f(cVar.e())) {
            enclosingClass = k10.c0().c().getEnclosingClass();
        } else {
            InterfaceC2939m interfaceC2939mB = zB.b();
            enclosingClass = interfaceC2939mB instanceof InterfaceC2931e ? j1.q((InterfaceC2931e) interfaceC2939mB) : k10.c0().c();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarD.e());
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // p167lb.A
    public h b0() {
        return r0().b0();
    }

    @Override // p167lb.A
    public AbstractC2614d0 c0() {
        return this.f38948w;
    }

    @Override // p167lb.A
    public h d0() {
        return r0().d0();
    }

    public boolean equals(Object obj) {
        K0 k0D = j1.d(obj);
        return k0D != null && n.c(c0(), k0D.c0()) && n.c(getName(), k0D.getName()) && n.c(this.f38950y, k0D.f38950y) && n.c(this.f38951z, k0D.f38951z);
    }

    @Override // p125ib.c
    public String getName() {
        return this.f38949x;
    }

    @Override // p167lb.A
    public boolean h0() {
        return this.f38951z != AbstractC1946d.f27340w;
    }

    public int hashCode() {
        return (((c0().hashCode() * 31) + getName().hashCode()) * 31) + this.f38950y.hashCode();
    }

    protected final Member n0() {
        if (!j0().H()) {
            return null;
        }
        AbstractC2637p abstractC2637pF = f1.f39054a.f(j0());
        if (abstractC2637pF instanceof AbstractC2637p.c) {
            AbstractC2637p.c cVar = (AbstractC2637p.c) abstractC2637pF;
            if (cVar.f().E()) {
                Ob.a.c cVarZ = cVar.f().z();
                if (!cVarZ.z() || !cVarZ.y()) {
                    return null;
                }
                return c0().I(cVar.d().getString(cVarZ.x()), cVar.d().getString(cVarZ.w()));
            }
        }
        return s0();
    }

    public final Object o0() {
        return o.h(this.f38951z, j0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final Object p0(Member member, Object obj, Object obj2) throws p139jb.b {
        try {
            Object obj3 = f38945D;
            if ((obj == obj3 || obj2 == obj3) && j0().T() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objO0 = h0() ? o0() : obj;
            if (objO0 == obj3) {
                objO0 = null;
            }
            if (!h0()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(p153kb.a.a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objO0);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objO0 == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    n.f(cls, "get(...)");
                    objO0 = j1.g(cls);
                }
                return method.invoke(null, objO0);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                n.f(cls2, "get(...)");
                obj = j1.g(cls2);
            }
            return method2.invoke(null, objO0, obj);
        } catch (IllegalAccessException e10) {
            throw new p139jb.b(e10);
        }
    }

    @Override // p167lb.A
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public Z j0() {
        Object objInvoke = this.f38947B.invoke();
        n.f(objInvoke, "invoke(...)");
        return (Z) objInvoke;
    }

    public abstract c r0();

    @Override // p125ib.c
    public boolean s() {
        return false;
    }

    public final Field s0() {
        return (Field) this.f38946A.getValue();
    }

    public final String t0() {
        return this.f38950y;
    }

    public String toString() {
        return e1.f39048a.k(j0());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K0(AbstractC2614d0 abstractC2614d0, String str, String str2, Object obj) {
        this(abstractC2614d0, str, str2, null, obj);
        n.g(abstractC2614d0, "container");
        n.g(str, "name");
        n.g(str2, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public K0(AbstractC2614d0 abstractC2614d0, Z z10) {
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        String strF = z10.getName().f();
        n.f(strF, "asString(...)");
        this(abstractC2614d0, strF, f1.f39054a.f(z10).a(), z10, AbstractC1946d.f27340w);
    }
}
