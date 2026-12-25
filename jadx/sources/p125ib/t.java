package p125ib;

import Na.AbstractC1199u;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.n;
import p026bb.o;
import p294uc.i;
import p294uc.l;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37764a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37764a = iArr;
        }
    }

    static final /* synthetic */ class b extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f37765z = new b();

        b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Class c(Class cls) {
            n.g(cls, "p0");
            return cls.getComponentType();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type c(n nVar, boolean z10) {
        e eVarD = nVar.d();
        if (eVarD instanceof o) {
            return new s((o) eVarD);
        }
        if (!(eVarD instanceof d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + nVar);
        }
        d dVar = (d) eVarD;
        Class clsC = z10 ? Za.a.c(dVar) : Za.a.b(dVar);
        List listN = nVar.n();
        if (listN.isEmpty()) {
            return clsC;
        }
        if (!clsC.isArray()) {
            return e(clsC, listN);
        }
        if (clsC.getComponentType().isPrimitive()) {
            return clsC;
        }
        p pVar = (p) AbstractC1199u.K0(listN);
        if (pVar == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + nVar);
        }
        q qVarA = pVar.a();
        n nVarB = pVar.b();
        int i10 = qVarA == null ? -1 : a.f37764a[qVarA.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsC;
        }
        if (i10 != 2 && i10 != 3) {
            throw new Ma.n();
        }
        n.d(nVarB);
        Type typeD = d(nVarB, false, 1, null);
        return typeD instanceof Class ? clsC : new p125ib.a(typeD);
    }

    static /* synthetic */ Type d(n nVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(nVar, z10);
    }

    private static final Type e(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g((p) it.next()));
            }
            return new r(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(g((p) it2.next()));
            }
            return new r(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeE = e(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(g((p) it3.next()));
        }
        return new r(cls, typeE, arrayList3);
    }

    public static final Type f(n nVar) {
        Type typeK;
        n.g(nVar, "<this>");
        return (!(nVar instanceof o) || (typeK = ((o) nVar).k()) == null) ? d(nVar, false, 1, null) : typeK;
    }

    private static final Type g(p pVar) {
        q qVarD = pVar.d();
        if (qVarD == null) {
            return u.f37766s.a();
        }
        n nVarC = pVar.c();
        n.d(nVarC);
        int i10 = a.f37764a[qVarD.ordinal()];
        if (i10 == 1) {
            return new u(null, c(nVarC, true));
        }
        if (i10 == 2) {
            return c(nVarC, true);
        }
        if (i10 == 3) {
            return new u(c(nVarC, true), null);
        }
        throw new Ma.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            n.f(name, "getName(...)");
            return name;
        }
        i iVarO = l.o(type, b.f37765z);
        return ((Class) l.I(iVarO)).getName() + q.D("[]", l.v(iVarO));
    }
}
