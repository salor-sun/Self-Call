package p167lb;

import Jb.x;
import Lb.j;
import Lb.o;
import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.O;
import Nb.d;
import Qb.b;
import Qb.c;
import Qb.f;
import Sb.p;
import Wb.C1561a;
import Wb.C1562b;
import Wb.g;
import Wb.s;
import Wb.z;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1953k;
import p026bb.G;
import p026bb.n;
import p026bb.y;
import p070ec.C2372n;
import p070ec.C2374p;
import p070ec.K;
import p126ic.B0;
import p126ic.S;
import p209ob.i;
import p209ob.l;
import p251rb.H;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.c0;
import p251rb.h0;
import p265sb.h;
import p308vc.q;
import p321wb.k;
import p335xb.AbstractC3126f;
import p335xb.C3127g;
import p335xb.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f39076a = new c("kotlin.jvm.JvmStatic");

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39077a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[l.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[l.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f39077a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Object a(C1562b c1562b, ClassLoader classLoader) {
        S sE;
        Class clsO;
        z zVar = c1562b instanceof z ? (z) c1562b : null;
        if (zVar == null || (sE = zVar.e()) == null) {
            return null;
        }
        Iterable iterable = (Iterable) c1562b.b();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(r((g) it.next(), classLoader));
        }
        l lVarO = i.O(sE);
        int i10 = 0;
        switch (lVarO == null ? -1 : a.f39077a[lVarO.ordinal()]) {
            case -1:
                if (!i.d0(sE)) {
                    throw new IllegalStateException(("Not an array type: " + sE).toString());
                }
                S type = ((B0) AbstractC1199u.I0(sE.S0())).getType();
                n.f(type, "getType(...)");
                InterfaceC2934h interfaceC2934hR = type.U0().r();
                InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
                if (interfaceC2931e == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (i.w0(type)) {
                    int size = ((List) c1562b.b()).size();
                    String[] strArr = new String[size];
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        n.e(obj, "null cannot be cast to non-null type kotlin.String");
                        strArr[i10] = obj;
                        i10++;
                    }
                    return strArr;
                }
                if (i.m0(interfaceC2931e)) {
                    int size2 = ((List) c1562b.b()).size();
                    Class[] clsArr = new Class[size2];
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        n.e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        clsArr[i10] = obj2;
                        i10++;
                    }
                    return clsArr;
                }
                b bVarN = e.n(interfaceC2931e);
                if (bVarN == null || (clsO = o(classLoader, bVarN, 0, 4, null)) == null) {
                    return null;
                }
                Object objNewInstance = Array.newInstance((Class<?>) clsO, ((List) c1562b.b()).size());
                n.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                Object[] objArr = (Object[]) objNewInstance;
                int size3 = arrayList.size();
                while (i10 < size3) {
                    objArr[i10] = arrayList.get(i10);
                    i10++;
                }
                return objArr;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                throw new Ma.n();
            case 1:
                int size4 = ((List) c1562b.b()).size();
                boolean[] zArr = new boolean[size4];
                while (i10 < size4) {
                    Object obj3 = arrayList.get(i10);
                    n.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    zArr[i10] = ((Boolean) obj3).booleanValue();
                    i10++;
                }
                return zArr;
            case 2:
                int size5 = ((List) c1562b.b()).size();
                char[] cArr = new char[size5];
                while (i10 < size5) {
                    Object obj4 = arrayList.get(i10);
                    n.e(obj4, "null cannot be cast to non-null type kotlin.Char");
                    cArr[i10] = ((Character) obj4).charValue();
                    i10++;
                }
                return cArr;
            case 3:
                int size6 = ((List) c1562b.b()).size();
                byte[] bArr = new byte[size6];
                while (i10 < size6) {
                    Object obj5 = arrayList.get(i10);
                    n.e(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    bArr[i10] = ((Byte) obj5).byteValue();
                    i10++;
                }
                return bArr;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                int size7 = ((List) c1562b.b()).size();
                short[] sArr = new short[size7];
                while (i10 < size7) {
                    Object obj6 = arrayList.get(i10);
                    n.e(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i10] = ((Short) obj6).shortValue();
                    i10++;
                }
                return sArr;
            case 5:
                int size8 = ((List) c1562b.b()).size();
                int[] iArr = new int[size8];
                while (i10 < size8) {
                    Object obj7 = arrayList.get(i10);
                    n.e(obj7, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i10] = ((Integer) obj7).intValue();
                    i10++;
                }
                return iArr;
            case 6:
                int size9 = ((List) c1562b.b()).size();
                float[] fArr = new float[size9];
                while (i10 < size9) {
                    Object obj8 = arrayList.get(i10);
                    n.e(obj8, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i10] = ((Float) obj8).floatValue();
                    i10++;
                }
                return fArr;
            case 7:
                int size10 = ((List) c1562b.b()).size();
                long[] jArr = new long[size10];
                while (i10 < size10) {
                    Object obj9 = arrayList.get(i10);
                    n.e(obj9, "null cannot be cast to non-null type kotlin.Long");
                    jArr[i10] = ((Long) obj9).longValue();
                    i10++;
                }
                return jArr;
            case 8:
                int size11 = ((List) c1562b.b()).size();
                double[] dArr = new double[size11];
                while (i10 < size11) {
                    Object obj10 = arrayList.get(i10);
                    n.e(obj10, "null cannot be cast to non-null type kotlin.Double");
                    dArr[i10] = ((Double) obj10).doubleValue();
                    i10++;
                }
                return dArr;
        }
    }

    public static final A b(Object obj) {
        A a10 = obj instanceof A ? (A) obj : null;
        if (a10 != null) {
            return a10;
        }
        C2624i0 c2624i0C = c(obj);
        return c2624i0C != null ? c2624i0C : d(obj);
    }

    public static final C2624i0 c(Object obj) {
        C2624i0 c2624i0 = obj instanceof C2624i0 ? (C2624i0) obj : null;
        if (c2624i0 != null) {
            return c2624i0;
        }
        AbstractC1953k abstractC1953k = obj instanceof AbstractC1953k ? (AbstractC1953k) obj : null;
        p125ib.c cVarO = abstractC1953k != null ? abstractC1953k.o() : null;
        if (cVarO instanceof C2624i0) {
            return (C2624i0) cVarO;
        }
        return null;
    }

    public static final K0 d(Object obj) {
        K0 k10 = obj instanceof K0 ? (K0) obj : null;
        if (k10 != null) {
            return k10;
        }
        y yVar = obj instanceof y ? (y) obj : null;
        p125ib.c cVarO = yVar != null ? yVar.o() : null;
        if (cVarO instanceof K0) {
            return (K0) cVarO;
        }
        return null;
    }

    public static final List e(p265sb.a aVar) {
        Annotation annotationP;
        n.g(aVar, "<this>");
        h<p265sb.c> annotations = aVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (p265sb.c cVar : annotations) {
            h0 h0VarM = cVar.m();
            if (h0VarM instanceof p321wb.b) {
                annotationP = ((p321wb.b) h0VarM).d();
            } else if (h0VarM instanceof wb.l.a) {
                u uVarC = ((wb.l.a) h0VarM).c();
                C3127g c3127g = uVarC instanceof C3127g ? (C3127g) uVarC : null;
                annotationP = c3127g != null ? c3127g.U() : null;
            } else {
                annotationP = p(cVar);
            }
            if (annotationP != null) {
                arrayList.add(annotationP);
            }
        }
        return s(arrayList);
    }

    public static final Class f(Class cls) {
        n.g(cls, "<this>");
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static final Object g(Type type) {
        n.g(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (n.c(cls, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (n.c(cls, Character.TYPE)) {
            return (char) 0;
        }
        if (n.c(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        if (n.c(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (n.c(cls, Integer.TYPE)) {
            return 0;
        }
        if (n.c(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (n.c(cls, Long.TYPE)) {
            return 0L;
        }
        if (n.c(cls, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (n.c(cls, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final InterfaceC2927a h(Class cls, p pVar, d dVar, Nb.h hVar, Nb.a aVar, Function2 function2) {
        List listQ0;
        n.g(cls, "moduleAnchor");
        n.g(pVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        n.g(aVar, "metadataVersion");
        n.g(function2, "createDescriptor");
        k kVarA = Z0.a(cls);
        if (pVar instanceof j) {
            listQ0 = ((j) pVar).p0();
        } else {
            if (!(pVar instanceof o)) {
                throw new IllegalStateException(("Unsupported message: " + pVar).toString());
            }
            listQ0 = ((o) pVar).q0();
        }
        List list = listQ0;
        C2372n c2372nA = kVarA.a();
        H hB = kVarA.b();
        Nb.i iVarB = Nb.i.f11744b.b();
        n.d(list);
        return (InterfaceC2927a) function2.w(new K(new C2374p(c2372nA, dVar, hB, hVar, iVarB, aVar, null, null, list)), pVar);
    }

    public static final c0 i(InterfaceC2927a interfaceC2927a) {
        n.g(interfaceC2927a, "<this>");
        if (interfaceC2927a.Q() == null) {
            return null;
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2927a.b();
        n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC2931e) interfaceC2939mB).Q0();
    }

    public static final c j() {
        return f39076a;
    }

    public static final boolean k(p125ib.n nVar) {
        S sE;
        n.g(nVar, "<this>");
        U0 u10 = nVar instanceof U0 ? (U0) nVar : null;
        return (u10 == null || (sE = u10.E()) == null || !Ub.k.i(sE)) ? false : true;
    }

    public static final boolean l(p125ib.n nVar) {
        S sE;
        n.g(nVar, "<this>");
        U0 u10 = nVar instanceof U0 ? (U0) nVar : null;
        return (u10 == null || (sE = u10.E()) == null || !Ub.k.c(sE)) ? false : true;
    }

    private static final Class m(ClassLoader classLoader, b bVar, int i10) {
        b bVarN = p237qb.c.f42196a.n(bVar.a().i());
        if (bVarN != null) {
            bVar = bVarN;
        }
        return n(classLoader, bVar.f().a(), bVar.g().a(), i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Class n(ClassLoader classLoader, String str, String str2, int i10) {
        if (n.c(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            sb2.append(str + '.');
        }
        sb2.append(q.G(str2, '.', '$', false, 4, null));
        if (i10 > 0) {
            sb2.append(";");
        }
        return p321wb.e.a(classLoader, sb2.toString());
    }

    static /* synthetic */ Class o(ClassLoader classLoader, b bVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m(classLoader, bVar, i10);
    }

    private static final Annotation p(p265sb.c cVar) {
        InterfaceC2931e interfaceC2931eL = e.l(cVar);
        Class clsQ = interfaceC2931eL != null ? q(interfaceC2931eL) : null;
        if (clsQ == null) {
            clsQ = null;
        }
        if (clsQ == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            f fVar = (f) entry.getKey();
            g gVar = (g) entry.getValue();
            ClassLoader classLoader = clsQ.getClassLoader();
            n.f(classLoader, "getClassLoader(...)");
            Object objR = r(gVar, classLoader);
            Pair pairA = objR != null ? v.a(fVar.f(), objR) : null;
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        return (Annotation) p181mb.f.h(clsQ, O.r(arrayList), null, 4, null);
    }

    public static final Class q(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "<this>");
        h0 h0VarM = interfaceC2931e.m();
        n.f(h0VarM, "getSource(...)");
        if (h0VarM instanceof Jb.z) {
            x xVarD = ((Jb.z) h0VarM).d();
            n.e(xVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((p321wb.f) xVarD).e();
        }
        if (h0VarM instanceof wb.l.a) {
            u uVarC = ((wb.l.a) h0VarM).c();
            n.e(uVarC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((p335xb.q) uVarC).u();
        }
        b bVarN = e.n(interfaceC2931e);
        if (bVarN == null) {
            return null;
        }
        return m(AbstractC3126f.j(interfaceC2931e.getClass()), bVarN, 0);
    }

    private static final Object r(g gVar, ClassLoader classLoader) {
        if (gVar instanceof C1561a) {
            return p((p265sb.c) ((C1561a) gVar).b());
        }
        if (gVar instanceof C1562b) {
            return a((C1562b) gVar, classLoader);
        }
        if (gVar instanceof Wb.k) {
            Pair pair = (Pair) ((Wb.k) gVar).b();
            b bVar = (b) pair.getFirst();
            f fVar = (f) pair.getSecond();
            Class clsO = o(classLoader, bVar, 0, 4, null);
            if (clsO != null) {
                return i1.a(clsO, fVar.f());
            }
            return null;
        }
        if (!(gVar instanceof s)) {
            if ((gVar instanceof Wb.l) || (gVar instanceof Wb.u)) {
                return null;
            }
            return gVar.b();
        }
        s.b bVar2 = (s.b) ((s) gVar).b();
        if (bVar2 instanceof s.b.C0267b) {
            s.b.C0267b c0267b = (s.b.C0267b) bVar2;
            return m(classLoader, c0267b.b(), c0267b.a());
        }
        if (!(bVar2 instanceof s.b.a)) {
            throw new Ma.n();
        }
        InterfaceC2934h interfaceC2934hR = ((s.b.a) bVar2).a().U0().r();
        InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
        if (interfaceC2931e != null) {
            return q(interfaceC2931e);
        }
        return null;
    }

    private static final List s(List list) throws IllegalAccessException, InvocationTargetException {
        List listE;
        if (list != null && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (n.c(Za.a.b(Za.a.a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Annotation annotation = (Annotation) it2.next();
                    Class clsB = Za.a.b(Za.a.a(annotation));
                    if (!n.c(clsB.getSimpleName(), "Container") || clsB.getAnnotation(G.class) == null) {
                        listE = AbstractC1199u.e(annotation);
                    } else {
                        Object objInvoke = clsB.getDeclaredMethod("value", null).invoke(annotation, null);
                        n.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listE = AbstractC1193n.e((Annotation[]) objInvoke);
                    }
                    AbstractC1199u.B(arrayList, listE);
                }
                return arrayList;
            }
        }
        return list;
    }
}
