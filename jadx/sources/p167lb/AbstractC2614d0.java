package p167lb;

import Ma.D;
import Na.AbstractC1199u;
import Na.O;
import Qb.f;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;
import p026bb.E;
import p026bb.InterfaceC1947e;
import p026bb.n;
import p026bb.x;
import p125ib.k;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2935i;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p308vc.l;
import p308vc.o;
import p308vc.q;
import p335xb.AbstractC3126f;

/* JADX INFO: renamed from: lb.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2614d0 implements InterfaceC1947e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f39033q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Class f39034r = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final o f39035s = new o("<v#(\\d+)>");

    /* JADX INFO: renamed from: lb.d0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o a() {
            return AbstractC2614d0.f39035s;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: lb.d0$b */
    public abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ k[] f39036c = {E.j(new x(b.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a1.a f39037a;

        public b() {
            this.f39037a = a1.b(new C2616e0(AbstractC2614d0.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p321wb.k c(AbstractC2614d0 abstractC2614d0) {
            return Z0.a(abstractC2614d0.c());
        }

        public final p321wb.k b() {
            Object objB = this.f39037a.b(this, f39036c[0]);
            n.f(objB, "getValue(...)");
            return (p321wb.k) objB;
        }
    }

    /* JADX INFO: renamed from: lb.d0$c */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f39039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f39040b;

        public c(List list, Class cls) {
            n.g(list, "parameters");
            this.f39039a = list;
            this.f39040b = cls;
        }

        public final List a() {
            return this.f39039a;
        }

        public final Class b() {
            return this.f39040b;
        }
    }

    /* JADX INFO: renamed from: lb.d0$d */
    protected enum d {
        DECLARED,
        INHERITED;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f39044t = Ta.a.a(a());

        public final boolean f(InterfaceC2928b interfaceC2928b) {
            n.g(interfaceC2928b, "member");
            return interfaceC2928b.l().a() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: lb.d0$e */
    public static final class e extends C2625j {
        e(AbstractC2614d0 abstractC2614d0) {
            super(abstractC2614d0);
        }

        @Override // p293ub.AbstractC3024o, p251rb.InterfaceC2941o
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public A k(InterfaceC2938l interfaceC2938l, D d10) {
            n.g(interfaceC2938l, "descriptor");
            n.g(d10, "data");
            throw new IllegalStateException("No constructors should appear here: " + interfaceC2938l);
        }
    }

    private final void B(List list, List list2, boolean z10) {
        if (n.c(AbstractC1199u.x0(list2), f39034r)) {
            list2 = list2.subList(0, list2.size() - 1);
        }
        list.addAll(list2);
        int size = (list2.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class cls = Integer.TYPE;
            n.f(cls, "TYPE");
            list.add(cls);
        }
        Class<Object> cls2 = z10 ? f39034r : Object.class;
        n.d(cls2);
        list.add(cls2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence H(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "descriptor");
        return Tb.n.f16889k.M(interfaceC2951z) + " | " + f1.f39054a.g(interfaceC2951z).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int K(AbstractC2946u abstractC2946u, AbstractC2946u abstractC2946u2) {
        Integer numD = AbstractC2945t.d(abstractC2946u, abstractC2946u2);
        if (numD != null) {
            return numD.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int L(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.w(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence M(Z z10) {
        n.g(z10, "descriptor");
        return Tb.n.f16889k.M(z10) + " | " + f1.f39054a.f(z10).a();
    }

    private final Method T(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        String str2;
        Class[] clsArr2;
        Class cls3;
        boolean z11;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodX = X(cls, str, clsArr, cls2);
        if (methodX != null) {
            return methodX;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodT = T(superclass, str, clsArr, cls2, z10);
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z11 = z10;
            if (methodT != null) {
                return methodT;
            }
        } else {
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z11 = z10;
        }
        Iterator itA = AbstractC1945c.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class cls4 = (Class) itA.next();
            n.d(cls4);
            Method methodT2 = T(cls4, str2, clsArr2, cls3, z11);
            if (methodT2 != null) {
                return methodT2;
            }
            if (z11) {
                Class clsA = p321wb.e.a(AbstractC3126f.j(cls4), cls4.getName() + "$DefaultImpls");
                if (clsA != null) {
                    clsArr2[0] = cls4;
                    Method methodX2 = X(clsA, str2, clsArr2, cls3);
                    if (methodX2 != null) {
                        return methodX2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final c U(String str, boolean z10) {
        String str2;
        int iF0;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (true) {
            if (str.charAt(i10) == ')') {
                String str3 = str;
                return new c(arrayList, z10 ? V(str3, i10 + 1, str3.length()) : null);
            }
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (q.S("VZCBSIFJD", cCharAt, false, 2, null)) {
                int i12 = i11 + 1;
                str2 = str;
                iF0 = i12;
            } else {
                if (cCharAt != 'L') {
                    throw new Y0("Unknown type prefix in the method signature: " + str);
                }
                str2 = str;
                iF0 = q.f0(str2, ';', i10, false, 4, null) + 1;
            }
            arrayList.add(V(str2, i10, iF0));
            i10 = iF0;
            str = str2;
        }
    }

    private final Class V(String str, int i10, int i11) throws ClassNotFoundException {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderJ = AbstractC3126f.j(c());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            n.f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderJ.loadClass(q.G(strSubstring, '/', '.', false, 4, null));
            n.f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class cls = Void.TYPE;
            n.f(cls, "TYPE");
            return cls;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return j1.f(V(str, i10 + 1, i11));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new Y0("Unknown type prefix in the method signature: " + str);
        }
    }

    private final Constructor W(Class cls, List list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method X(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (n.c(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            n.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (n.c(method.getName(), str) && n.c(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    public final Constructor D(String str) {
        n.g(str, "desc");
        return W(c(), U(str, false).a());
    }

    public final Constructor E(String str) {
        n.g(str, "desc");
        Class clsC = c();
        ArrayList arrayList = new ArrayList();
        B(arrayList, U(str, false).a(), true);
        D d10 = D.f10906a;
        return W(clsC, arrayList);
    }

    public final Method F(String str, String str2, boolean z10) {
        n.g(str, "name");
        n.g(str2, "desc");
        if (n.c(str, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(c());
        }
        c cVarU = U(str2, true);
        B(arrayList, cVarU.a(), false);
        Class clsR = R();
        String str3 = str + "$default";
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class clsB = cVarU.b();
        n.d(clsB);
        return T(clsR, str3, clsArr, clsB, z10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a8  */
    public final InterfaceC2951z G(String str, String str2) {
        Collection collectionO;
        ArrayList arrayList;
        String strA;
        n.g(str, "name");
        n.g(str2, "signature");
        if (n.c(str, "<init>")) {
            collectionO = AbstractC1199u.U0(N());
            arrayList = new ArrayList();
            for (Object obj : collectionO) {
                InterfaceC2938l interfaceC2938l = (InterfaceC2938l) obj;
                if (interfaceC2938l.h0()) {
                    InterfaceC2935i interfaceC2935iB = interfaceC2938l.b();
                    n.f(interfaceC2935iB, "getContainingDeclaration(...)");
                    if (Ub.k.d(interfaceC2935iB)) {
                        String strA2 = f1.f39054a.g(interfaceC2938l).a();
                        if (!q.N(strA2, "constructor-impl", false, 2, null) || !q.x(strA2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + interfaceC2938l + ": " + strA2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(q.A0(strA2, "V"));
                        InterfaceC2935i interfaceC2935iB2 = interfaceC2938l.b();
                        n.f(interfaceC2935iB2, "getContainingDeclaration(...)");
                        sb2.append(p181mb.o.u(interfaceC2935iB2));
                        strA = sb2.toString();
                    } else {
                        strA = f1.f39054a.g(interfaceC2938l).a();
                    }
                } else {
                    strA = f1.f39054a.g(interfaceC2938l).a();
                }
                if (n.c(strA, str2)) {
                    arrayList.add(obj);
                }
            }
        } else {
            f fVarL = f.l(str);
            n.f(fVarL, "identifier(...)");
            collectionO = O(fVarL);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collectionO) {
                if (n.c(f1.f39054a.g((InterfaceC2951z) obj2).a(), str2)) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList.size() == 1) {
            return (InterfaceC2951z) AbstractC1199u.I0(arrayList);
        }
        String strT0 = AbstractC1199u.t0(collectionO, "\n", null, null, 0, null, C2612c0.f39030q, 30, null);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Function '");
        sb3.append(str);
        sb3.append("' (JVM signature: ");
        sb3.append(str2);
        sb3.append(") not resolved in ");
        sb3.append(this);
        sb3.append(':');
        sb3.append(strT0.length() == 0 ? " no members found" : '\n' + strT0);
        throw new Y0(sb3.toString());
    }

    public final Method I(String str, String str2) {
        Method methodT;
        n.g(str, "name");
        n.g(str2, "desc");
        if (n.c(str, "<init>")) {
            return null;
        }
        c cVarU = U(str2, true);
        Class[] clsArr = (Class[]) cVarU.a().toArray(new Class[0]);
        Class clsB = cVarU.b();
        n.d(clsB);
        Method methodT2 = T(R(), str, clsArr, clsB, false);
        if (methodT2 != null) {
            return methodT2;
        }
        if (!R().isInterface() || (methodT = T(Object.class, str, clsArr, clsB, false)) == null) {
            return null;
        }
        return methodT;
    }

    public final Z J(String str, String str2) {
        n.g(str, "name");
        n.g(str2, "signature");
        l lVarC = f39035s.c(str2);
        if (lVarC != null) {
            String str3 = (String) lVarC.a().a().b().get(1);
            Z zP = P(Integer.parseInt(str3));
            if (zP != null) {
                return zP;
            }
            throw new Y0("Local property #" + str3 + " not found in " + c());
        }
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        Collection collectionS = S(fVarL);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionS) {
            if (n.c(f1.f39054a.f((Z) obj).a(), str2)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Y0("Property '" + str + "' (JVM signature: " + str2 + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (Z) AbstractC1199u.I0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            AbstractC2946u abstractC2946uG = ((Z) obj2).g();
            Object arrayList2 = linkedHashMap.get(abstractC2946uG);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(abstractC2946uG, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = O.h(linkedHashMap, new C2608a0(Z.f39022q)).values();
        n.f(collectionValues, "<get-values>(...)");
        List list = (List) AbstractC1199u.u0(collectionValues);
        if (list.size() == 1) {
            n.d(list);
            return (Z) AbstractC1199u.j0(list);
        }
        f fVarL2 = f.l(str);
        n.f(fVarL2, "identifier(...)");
        String strT0 = AbstractC1199u.t0(S(fVarL2), "\n", null, null, 0, null, C2610b0.f39028q, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Property '");
        sb2.append(str);
        sb2.append("' (JVM signature: ");
        sb2.append(str2);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strT0.length() == 0 ? " no members found" : '\n' + strT0);
        throw new Y0(sb2.toString());
    }

    public abstract Collection N();

    public abstract Collection O(f fVar);

    public abstract Z P(int i10);

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    protected final Collection Q(p027bc.k kVar, d dVar) {
        A a10;
        n.g(kVar, "scope");
        n.g(dVar, "belonginess");
        e eVar = new e(this);
        Collection<InterfaceC2939m> collectionA = bc.n.a.a(kVar, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC2939m interfaceC2939m : collectionA) {
            if (interfaceC2939m instanceof InterfaceC2928b) {
                InterfaceC2928b interfaceC2928b = (InterfaceC2928b) interfaceC2939m;
                if (n.c(interfaceC2928b.g(), AbstractC2945t.f42555h) || !dVar.f(interfaceC2928b)) {
                    a10 = null;
                } else {
                    a10 = (A) interfaceC2939m.U(eVar, D.f10906a);
                }
            } else {
                a10 = null;
            }
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        return AbstractC1199u.U0(arrayList);
    }

    protected Class R() {
        Class clsK = AbstractC3126f.k(c());
        return clsK == null ? c() : clsK;
    }

    public abstract Collection S(f fVar);
}
