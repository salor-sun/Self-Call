package p167lb;

import Ma.m;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Qa.e;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import p026bb.n;
import p125ib.c;
import p125ib.j;
import p126ic.F0;
import p126ic.S;
import p153kb.b;
import p181mb.h;
import p181mb.o;
import p251rb.InterfaceC2928b;
import p251rb.W;
import p251rb.c0;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A implements c, X0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a1.a f38912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a1.a f38913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a1.a f38914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a1.a f38915t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a1.a f38916u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lazy f38917v;

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(((j) obj).getName(), ((j) obj2).getName());
        }
    }

    public A() {
        a1.a aVarB = a1.b(new C2639q(this));
        n.f(aVarB, "lazySoft(...)");
        this.f38912q = aVarB;
        a1.a aVarB2 = a1.b(new r(this));
        n.f(aVarB2, "lazySoft(...)");
        this.f38913r = aVarB2;
        a1.a aVarB3 = a1.b(new C2642s(this));
        n.f(aVarB3, "lazySoft(...)");
        this.f38914s = aVarB3;
        a1.a aVarB4 = a1.b(new C2644t(this));
        n.f(aVarB4, "lazySoft(...)");
        this.f38915t = aVarB4;
        a1.a aVarB5 = a1.b(new C2646u(this));
        n.f(aVarB5, "lazySoft(...)");
        this.f38916u = aVarB5;
        this.f38917v = Ma.j.a(m.PUBLICATION, new C2648v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] D(A a10) {
        int iF0;
        List<j> listB = a10.b();
        int size = listB.size() + (a10.s() ? 1 : 0);
        if (((Boolean) a10.f38917v.getValue()).booleanValue()) {
            iF0 = 0;
            for (j jVar : listB) {
                iF0 += jVar.l() == j.a.VALUE ? a10.f0(jVar) : 0;
            }
        } else if (listB.isEmpty()) {
            iF0 = 0;
        } else {
            Iterator it = listB.iterator();
            iF0 = 0;
            while (it.hasNext()) {
                if (((j) it.next()).l() == j.a.VALUE && (iF0 = iF0 + 1) < 0) {
                    AbstractC1199u.u();
                }
            }
        }
        int i10 = (iF0 + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (j jVar2 : listB) {
            if (jVar2.C() && !j1.l(jVar2.getType())) {
                objArr[jVar2.getIndex()] = j1.g(p153kb.c.f(jVar2.getType()));
            } else if (jVar2.a()) {
                objArr[jVar2.getIndex()] = a10.Y(jVar2.getType());
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[size + i11] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List E(A a10) {
        return j1.e(a10.j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList F(A a10) {
        int i10;
        InterfaceC2928b interfaceC2928bE0 = a10.j0();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (a10.h0()) {
            i10 = 0;
        } else {
            c0 c0VarI = j1.i(interfaceC2928bE0);
            if (c0VarI != null) {
                arrayList.add(new C2655y0(a10, 0, j.a.INSTANCE, new C2650w(c0VarI)));
                i10 = 1;
            } else {
                i10 = 0;
            }
            c0 c0VarT = interfaceC2928bE0.T();
            if (c0VarT != null) {
                arrayList.add(new C2655y0(a10, i10, j.a.EXTENSION_RECEIVER, new C2652x(c0VarT)));
                i10++;
            }
        }
        int size = interfaceC2928bE0.k().size();
        while (i11 < size) {
            arrayList.add(new C2655y0(a10, i10, j.a.VALUE, new C2654y(interfaceC2928bE0, i11)));
            i11++;
            i10++;
        }
        if (a10.g0() && (interfaceC2928bE0 instanceof Cb.a) && arrayList.size() > 1) {
            AbstractC1199u.A(arrayList, new a());
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final W I(InterfaceC2928b interfaceC2928b, int i10) {
        Object obj = interfaceC2928b.k().get(i10);
        n.f(obj, "get(...)");
        return (W) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U0 J(A a10) {
        S sE = a10.j0().e();
        n.d(sE);
        return new U0(sE, new C2656z(a10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type K(A a10) {
        Type typeZ = a10.Z();
        return typeZ == null ? a10.b0().e() : typeZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List L(A a10) {
        List<m0> typeParameters = a10.j0().getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(typeParameters, 10));
        for (m0 m0Var : typeParameters) {
            n.d(m0Var);
            arrayList.add(new W0(a10, m0Var));
        }
        return arrayList;
    }

    private final Object W(Map map) throws p139jb.a {
        Object objY;
        List<j> listB = b();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
        for (j jVar : listB) {
            if (map.containsKey(jVar)) {
                objY = map.get(jVar);
                if (objY == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + jVar + ')');
                }
            } else if (jVar.C()) {
                objY = null;
            } else {
                if (!jVar.a()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + jVar);
                }
                objY = Y(jVar.getType());
            }
            arrayList.add(objY);
        }
        h hVarD0 = d0();
        if (hVarD0 != null) {
            try {
                return hVarD0.t(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e10) {
                throw new p139jb.a(e10);
            }
        }
        throw new Y0("This callable does not support a default call: " + j0());
    }

    private final Object Y(p125ib.n nVar) {
        Class clsB = Za.a.b(b.b(nVar));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            n.f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new Y0("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    private final Type Z() {
        Type[] lowerBounds;
        if (s()) {
            Object objX0 = AbstractC1199u.x0(b0().a());
            ParameterizedType parameterizedType = objX0 instanceof ParameterizedType ? (ParameterizedType) objX0 : null;
            if (n.c(parameterizedType != null ? parameterizedType.getRawType() : null, e.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                n.f(actualTypeArguments, "getActualTypeArguments(...)");
                Object objV0 = AbstractC1193n.v0(actualTypeArguments);
                WildcardType wildcardType = objV0 instanceof WildcardType ? (WildcardType) objV0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) AbstractC1193n.R(lowerBounds);
                }
            }
        }
        return null;
    }

    private final Object[] a0() {
        return (Object[]) ((Object[]) this.f38916u.invoke()).clone();
    }

    private final int f0(j jVar) {
        if (!((Boolean) this.f38917v.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!j1.k(jVar.getType())) {
            return 1;
        }
        p125ib.n type = jVar.getType();
        n.e(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List listN = o.n(F0.a(((U0) type).E()));
        n.d(listN);
        return listN.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i0(A a10) {
        List listB = a10.b();
        if (listB != null && listB.isEmpty()) {
            return false;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (j1.k(((j) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    public final Object X(Map map, e eVar) throws p139jb.a {
        n.g(map, "args");
        List<j> listB = b();
        boolean z10 = false;
        if (listB.isEmpty()) {
            try {
                return b0().t(s() ? new e[]{eVar} : new e[0]);
            } catch (IllegalAccessException e10) {
                throw new p139jb.a(e10);
            }
        }
        int size = listB.size() + (s() ? 1 : 0);
        Object[] objArrA0 = a0();
        if (s()) {
            objArrA0[listB.size()] = eVar;
        }
        boolean zBooleanValue = ((Boolean) this.f38917v.getValue()).booleanValue();
        int i10 = 0;
        for (j jVar : listB) {
            int iF0 = zBooleanValue ? f0(jVar) : 1;
            if (map.containsKey(jVar)) {
                objArrA0[jVar.getIndex()] = map.get(jVar);
            } else if (jVar.C()) {
                if (zBooleanValue) {
                    int i11 = i10 + iF0;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArrA0[i13];
                        n.e(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrA0[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                } else {
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArrA0[i14];
                    n.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrA0[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z10 = true;
            } else if (!jVar.a()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + jVar);
            }
            if (jVar.l() == j.a.VALUE) {
                i10 += iF0;
            }
        }
        if (!z10) {
            try {
                h hVarB0 = b0();
                Object[] objArrCopyOf = Arrays.copyOf(objArrA0, size);
                n.f(objArrCopyOf, "copyOf(...)");
                return hVarB0.t(objArrCopyOf);
            } catch (IllegalAccessException e11) {
                throw new p139jb.a(e11);
            }
        }
        h hVarD0 = d0();
        if (hVarD0 != null) {
            try {
                return hVarD0.t(objArrA0);
            } catch (IllegalAccessException e12) {
                throw new p139jb.a(e12);
            }
        }
        throw new Y0("This callable does not support a default call: " + j0());
    }

    @Override // p125ib.c
    public List b() {
        Object objInvoke = this.f38913r.invoke();
        n.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    public abstract h b0();

    public abstract AbstractC2614d0 c0();

    public abstract h d0();

    @Override // p125ib.c
    public p125ib.n e() {
        Object objInvoke = this.f38914s.invoke();
        n.f(objInvoke, "invoke(...)");
        return (p125ib.n) objInvoke;
    }

    /* JADX INFO: renamed from: e0 */
    public abstract InterfaceC2928b j0();

    protected final boolean g0() {
        return n.c(getName(), "<init>") && c0().c().isAnnotation();
    }

    @Override // p125ib.b
    public List getAnnotations() {
        Object objInvoke = this.f38912q.invoke();
        n.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    public abstract boolean h0();

    @Override // p125ib.c
    public Object t(Object... objArr) throws p139jb.a {
        n.g(objArr, "args");
        try {
            return b0().t(objArr);
        } catch (IllegalAccessException e10) {
            throw new p139jb.a(e10);
        }
    }

    @Override // p125ib.c
    public Object u(Map map) {
        n.g(map, "args");
        return g0() ? W(map) : X(map, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final W G(c0 c0Var) {
        return c0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final W H(c0 c0Var) {
        return c0Var;
    }
}
