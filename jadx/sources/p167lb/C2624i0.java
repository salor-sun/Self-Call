package p167lb;

import Ma.m;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Yb.e;
import Zb.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1946d;
import p026bb.E;
import p026bb.InterfaceC1952j;
import p026bb.n;
import p026bb.x;
import p125ib.g;
import p125ib.j;
import p125ib.k;
import p126ic.S;
import p181mb.a;
import p181mb.h;
import p181mb.i;
import p181mb.o;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.t0;

/* JADX INFO: renamed from: lb.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2624i0 extends A implements InterfaceC1952j, g, InterfaceC2629l {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final /* synthetic */ k[] f39067C = {E.j(new x(C2624i0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Lazy f39068A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Lazy f39069B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AbstractC2614d0 f39070w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f39071x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Object f39072y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final a1.a f39073z;

    /* synthetic */ C2624i0(AbstractC2614d0 abstractC2614d0, String str, String str2, InterfaceC2951z interfaceC2951z, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2614d0, str, str2, interfaceC2951z, (i10 & 16) != 0 ? AbstractC1946d.f27340w : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m0(C2624i0 c2624i0) {
        Object objD;
        h hVarP0;
        AbstractC2633n abstractC2633nG = f1.f39054a.g(c2624i0.j0());
        if (abstractC2633nG instanceof AbstractC2633n.d) {
            if (c2624i0.g0()) {
                Class clsC = c2624i0.c0().c();
                List listB = c2624i0.b();
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    String name = ((j) it.next()).getName();
                    n.d(name);
                    arrayList.add(name);
                }
                return new a(clsC, arrayList, a.EnumC0522a.POSITIONAL_CALL, a.b.KOTLIN, null, 16, null);
            }
            objD = c2624i0.c0().D(((AbstractC2633n.d) abstractC2633nG).b());
        } else if (abstractC2633nG instanceof AbstractC2633n.e) {
            InterfaceC2951z interfaceC2951zJ0 = c2624i0.j0();
            InterfaceC2939m interfaceC2939mB = interfaceC2951zJ0.b();
            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (Ub.k.d(interfaceC2939mB) && (interfaceC2951zJ0 instanceof InterfaceC2938l) && ((InterfaceC2938l) interfaceC2951zJ0).h0()) {
                InterfaceC2951z interfaceC2951zJ1 = c2624i0.j0();
                AbstractC2614d0 abstractC2614d0C0 = c2624i0.c0();
                String strB = ((AbstractC2633n.e) abstractC2633nG).b();
                List listK = c2624i0.j0().k();
                n.f(listK, "getValueParameters(...)");
                return new mb.n.b(interfaceC2951zJ1, abstractC2614d0C0, strB, listK);
            }
            AbstractC2633n.e eVar = (AbstractC2633n.e) abstractC2633nG;
            objD = c2624i0.c0().I(eVar.c(), eVar.b());
        } else if (abstractC2633nG instanceof AbstractC2633n.c) {
            objD = ((AbstractC2633n.c) abstractC2633nG).b();
            n.e(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(abstractC2633nG instanceof AbstractC2633n.b)) {
                if (!(abstractC2633nG instanceof AbstractC2633n.a)) {
                    throw new Ma.n();
                }
                List listD = ((AbstractC2633n.a) abstractC2633nG).d();
                Class clsC2 = c2624i0.c0().c();
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listD, 10));
                Iterator it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new a(clsC2, arrayList2, a.EnumC0522a.POSITIONAL_CALL, a.b.JAVA, listD);
            }
            objD = ((AbstractC2633n.b) abstractC2633nG).d();
            n.e(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objD instanceof Constructor) {
            hVarP0 = c2624i0.n0((Constructor) objD, c2624i0.j0(), false);
        } else {
            if (!(objD instanceof Method)) {
                throw new Y0("Could not compute caller for function: " + c2624i0.j0() + " (member = " + objD + ')');
            }
            Method method = (Method) objD;
            if (Modifier.isStatic(method.getModifiers())) {
                hVarP0 = c2624i0.j0().getAnnotations().h(j1.j()) != null ? c2624i0.p0(method) : c2624i0.q0(method, false);
            } else {
                hVarP0 = c2624i0.o0(method);
            }
        }
        return o.j(hVarP0, c2624i0.j0(), false, 2, null);
    }

    private final i n0(Constructor constructor, InterfaceC2951z interfaceC2951z, boolean z10) {
        if (z10 || !b.f(interfaceC2951z)) {
            return h0() ? new i.c(constructor, t0()) : new i.e(constructor);
        }
        return h0() ? new i.a(constructor, t0()) : new i.b(constructor);
    }

    private final i.h o0(Method method) {
        return h0() ? new i.h.a(method, t0()) : new i.h.e(method);
    }

    private final i.h p0(Method method) {
        return h0() ? new i.h.b(method) : new i.h.f(method);
    }

    private final h q0(Method method, boolean z10) {
        if (h0()) {
            return new i.h.c(method, z10, w0(method) ? this.f39072y : t0());
        }
        return new i.h.g(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0176  */
    public static final h r0(C2624i0 c2624i0) {
        GenericDeclaration genericDeclarationE;
        h hVarQ0;
        f1 f1Var = f1.f39054a;
        AbstractC2633n abstractC2633nG = f1Var.g(c2624i0.j0());
        if (abstractC2633nG instanceof AbstractC2633n.e) {
            InterfaceC2951z interfaceC2951zJ0 = c2624i0.j0();
            InterfaceC2939m interfaceC2939mB = interfaceC2951zJ0.b();
            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (Ub.k.d(interfaceC2939mB) && (interfaceC2951zJ0 instanceof InterfaceC2938l) && ((InterfaceC2938l) interfaceC2951zJ0).h0()) {
                throw new Y0(c2624i0.j0().b() + " cannot have default arguments");
            }
            InterfaceC2951z interfaceC2951zV0 = c2624i0.v0(c2624i0.j0());
            if (interfaceC2951zV0 != null) {
                AbstractC2633n abstractC2633nG2 = f1Var.g(interfaceC2951zV0);
                n.e(abstractC2633nG2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction");
                AbstractC2633n.e eVar = (AbstractC2633n.e) abstractC2633nG2;
                genericDeclarationE = c2624i0.c0().F(eVar.c(), eVar.b(), true);
            } else {
                AbstractC2614d0 abstractC2614d0C0 = c2624i0.c0();
                AbstractC2633n.e eVar2 = (AbstractC2633n.e) abstractC2633nG;
                String strC = eVar2.c();
                String strB = eVar2.b();
                Member memberB = c2624i0.b0().b();
                n.d(memberB);
                genericDeclarationE = abstractC2614d0C0.F(strC, strB, !Modifier.isStatic(memberB.getModifiers()));
            }
        } else if (abstractC2633nG instanceof AbstractC2633n.d) {
            if (c2624i0.g0()) {
                Class clsC = c2624i0.c0().c();
                List listB = c2624i0.b();
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    String name = ((j) it.next()).getName();
                    n.d(name);
                    arrayList.add(name);
                }
                return new a(clsC, arrayList, a.EnumC0522a.CALL_BY_NAME, a.b.KOTLIN, null, 16, null);
            }
            genericDeclarationE = c2624i0.c0().E(((AbstractC2633n.d) abstractC2633nG).b());
        } else {
            if (abstractC2633nG instanceof AbstractC2633n.a) {
                List listD = ((AbstractC2633n.a) abstractC2633nG).d();
                Class clsC2 = c2624i0.c0().c();
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listD, 10));
                Iterator it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new a(clsC2, arrayList2, a.EnumC0522a.CALL_BY_NAME, a.b.JAVA, listD);
            }
            genericDeclarationE = null;
        }
        if (genericDeclarationE instanceof Constructor) {
            hVarQ0 = c2624i0.n0((Constructor) genericDeclarationE, c2624i0.j0(), true);
        } else if (!(genericDeclarationE instanceof Method)) {
            hVarQ0 = null;
        } else if (c2624i0.j0().getAnnotations().h(j1.j()) != null) {
            InterfaceC2939m interfaceC2939mB2 = c2624i0.j0().b();
            n.e(interfaceC2939mB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((InterfaceC2931e) interfaceC2939mB2).f0()) {
                hVarQ0 = c2624i0.q0((Method) genericDeclarationE, c2624i0.b0().c());
            } else {
                hVarQ0 = c2624i0.p0((Method) genericDeclarationE);
            }
        } else {
            hVarQ0 = c2624i0.q0((Method) genericDeclarationE, c2624i0.b0().c());
        }
        if (hVarQ0 != null) {
            return o.i(hVarQ0, c2624i0.j0(), true);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2951z s0(C2624i0 c2624i0, String str) {
        return c2624i0.c0().G(str, c2624i0.f39071x);
    }

    private final Object t0() {
        return o.h(this.f39072y, j0());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[EDGE_INSN: B:40:0x008c->B:32:0x008c BREAK  A[LOOP:0: B:18:0x0057->B:41:0x0057, LOOP_LABEL: LOOP:0: B:18:0x0057->B:41:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:26:0x0078->B:44:?, LOOP_END, SYNTHETIC] */
    private final InterfaceC2951z v0(InterfaceC2951z interfaceC2951z) {
        InterfaceC2939m interfaceC2939mB;
        Member memberB;
        Iterator it;
        Object next;
        List listK;
        Iterator it2;
        List listK2 = interfaceC2951z.k();
        n.f(listK2, "getValueParameters(...)");
        if (listK2 == null || !listK2.isEmpty()) {
            Iterator it3 = listK2.iterator();
            while (it3.hasNext()) {
                if (((t0) it3.next()).F0()) {
                }
            }
            interfaceC2939mB = interfaceC2951z.b();
            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (Ub.k.g(interfaceC2939mB)) {
                memberB = b0().b();
                n.d(memberB);
                if (Modifier.isStatic(memberB.getModifiers())) {
                    it = e.z(interfaceC2951z, false).iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        listK = ((InterfaceC2928b) next).k();
                        n.f(listK, "getValueParameters(...)");
                        if (listK != null || !listK.isEmpty()) {
                            it2 = listK.iterator();
                            while (it2.hasNext()) {
                                if (((t0) it2.next()).F0()) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    if (next instanceof InterfaceC2951z) {
                        return (InterfaceC2951z) next;
                    }
                }
            }
        } else {
            interfaceC2939mB = interfaceC2951z.b();
            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (Ub.k.g(interfaceC2939mB)) {
                memberB = b0().b();
                n.d(memberB);
                if (Modifier.isStatic(memberB.getModifiers())) {
                    it = e.z(interfaceC2951z, false).iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        listK = ((InterfaceC2928b) next).k();
                        n.f(listK, "getValueParameters(...)");
                        if (listK != null) {
                        }
                        it2 = listK.iterator();
                        while (it2.hasNext()) {
                            if (((t0) it2.next()).F0()) {
                                break loop0;
                                break loop0;
                            }
                        }
                    }
                    if (next instanceof InterfaceC2951z) {
                        return (InterfaceC2951z) next;
                    }
                }
            }
        }
        return null;
    }

    private final boolean w0(Method method) {
        S type;
        c0 c0VarQ = j0().Q();
        if (c0VarQ == null || (type = c0VarQ.getType()) == null || !Ub.k.c(type)) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        n.f(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) AbstractC1193n.S(parameterTypes);
        return cls != null && cls.isInterface();
    }

    @Override // p012ab.q
    public Object B(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return InterfaceC2629l.a.f(this, obj, obj2, obj3, obj4, obj5);
    }

    @Override // p167lb.A
    public h b0() {
        return (h) this.f39068A.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return InterfaceC2629l.a.b(this, obj);
    }

    @Override // p167lb.A
    public AbstractC2614d0 c0() {
        return this.f39070w;
    }

    @Override // p167lb.A
    public h d0() {
        return (h) this.f39069B.getValue();
    }

    public boolean equals(Object obj) {
        C2624i0 c2624i0C = j1.c(obj);
        return c2624i0C != null && n.c(c0(), c2624i0C.c0()) && n.c(getName(), c2624i0C.getName()) && n.c(this.f39071x, c2624i0C.f39071x) && n.c(this.f39072y, c2624i0C.f39072y);
    }

    @Override // p012ab.p
    public Object g(Object obj, Object obj2, Object obj3, Object obj4) {
        return InterfaceC2629l.a.e(this, obj, obj2, obj3, obj4);
    }

    @Override // p125ib.c
    public String getName() {
        String strF = j0().getName().f();
        n.f(strF, "asString(...)");
        return strF;
    }

    @Override // p167lb.A
    public boolean h0() {
        return this.f39072y != AbstractC1946d.f27340w;
    }

    public int hashCode() {
        return (((c0().hashCode() * 31) + getName().hashCode()) * 31) + this.f39071x.hashCode();
    }

    @Override // p012ab.a
    public Object invoke() {
        return InterfaceC2629l.a.a(this);
    }

    @Override // p026bb.InterfaceC1952j
    public int p() {
        return p181mb.j.a(b0());
    }

    @Override // p012ab.o
    public Object r(Object obj, Object obj2, Object obj3) {
        return InterfaceC2629l.a.d(this, obj, obj2, obj3);
    }

    @Override // p125ib.c
    public boolean s() {
        return j0().s();
    }

    public String toString() {
        return e1.f39048a.f(j0());
    }

    @Override // p167lb.A
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2951z j0() {
        Object objB = this.f39073z.b(this, f39067C[0]);
        n.f(objB, "getValue(...)");
        return (InterfaceC2951z) objB;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object w(Object obj, Object obj2) {
        return InterfaceC2629l.a.c(this, obj, obj2);
    }

    private C2624i0(AbstractC2614d0 abstractC2614d0, String str, String str2, InterfaceC2951z interfaceC2951z, Object obj) {
        this.f39070w = abstractC2614d0;
        this.f39071x = str2;
        this.f39072y = obj;
        this.f39073z = a1.c(interfaceC2951z, new C2618f0(this, str));
        m mVar = m.PUBLICATION;
        this.f39068A = Ma.j.a(mVar, new C2620g0(this));
        this.f39069B = Ma.j.a(mVar, new C2622h0(this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2624i0(AbstractC2614d0 abstractC2614d0, String str, String str2, Object obj) {
        this(abstractC2614d0, str, str2, null, obj);
        n.g(abstractC2614d0, "container");
        n.g(str, "name");
        n.g(str2, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2624i0(AbstractC2614d0 abstractC2614d0, InterfaceC2951z interfaceC2951z) {
        n.g(abstractC2614d0, "container");
        n.g(interfaceC2951z, "descriptor");
        String strF = interfaceC2951z.getName().f();
        n.f(strF, "asString(...)");
        this(abstractC2614d0, strF, f1.f39054a.g(interfaceC2951z).a(), interfaceC2951z, null, 16, null);
    }
}
