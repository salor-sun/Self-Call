package p181mb;

import Na.AbstractC1199u;
import Qb.b;
import Qb.f;
import Ub.k;
import Yb.e;
import Za.a;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.F0;
import p126ic.J0;
import p126ic.S;
import p167lb.Y0;
import p167lb.j1;
import p196nc.d;
import p209ob.i;
import p251rb.I;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.c0;
import p251rb.t0;
import p251rb.u0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    private static final boolean a(Member member) {
        Class<?> declaringClass = member.getDeclaringClass();
        if (declaringClass == null) {
            return false;
        }
        return !a.e(declaringClass).x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(h hVar, int i10, InterfaceC2928b interfaceC2928b, boolean z10) {
        if (j.a(hVar) == i10) {
            return;
        }
        throw new Y0("Inconsistent number of parameters in the descriptor and Java reflection object: " + j.a(hVar) + " != " + i10 + "\nCalling: " + interfaceC2928b + "\nParameter types: " + hVar.a() + ")\nDefault: " + z10);
    }

    public static final Object h(Object obj, InterfaceC2928b interfaceC2928b) {
        S sL;
        Class clsS;
        Method methodM;
        n.g(interfaceC2928b, "descriptor");
        return (((interfaceC2928b instanceof Z) && k.e((u0) interfaceC2928b)) || (sL = l(interfaceC2928b)) == null || (clsS = s(sL)) == null || (methodM = m(clsS, interfaceC2928b)) == null) ? obj : methodM.invoke(obj, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:21:0x0058->B:39:?, LOOP_END, SYNTHETIC] */
    public static final h i(h hVar, InterfaceC2928b interfaceC2928b, boolean z10) {
        List listK;
        Iterator it;
        S type;
        S sE;
        n.g(hVar, "<this>");
        n.g(interfaceC2928b, "descriptor");
        if (!k.a(interfaceC2928b)) {
            List listB0 = interfaceC2928b.B0();
            n.f(listB0, "getContextReceiverParameters(...)");
            if (listB0 != null && listB0.isEmpty()) {
                listK = interfaceC2928b.k();
                n.f(listK, "getValueParameters(...)");
                if (listK == null) {
                    it = listK.iterator();
                    while (it.hasNext()) {
                        type = ((t0) it.next()).getType();
                        n.f(type, "getType(...)");
                        if (k.h(type)) {
                        }
                    }
                    sE = interfaceC2928b.e();
                    if (sE != null) {
                    }
                }
                it = listK.iterator();
                while (it.hasNext()) {
                    type = ((t0) it.next()).getType();
                    n.f(type, "getType(...)");
                    if (k.h(type)) {
                    }
                }
                sE = interfaceC2928b.e();
                if (sE != null) {
                }
            }
            Iterator it2 = listB0.iterator();
            while (it2.hasNext()) {
                S type2 = ((c0) it2.next()).getType();
                n.f(type2, "getType(...)");
                if (k.h(type2)) {
                }
            }
            listK = interfaceC2928b.k();
            n.f(listK, "getValueParameters(...)");
            if (listK == null && listK.isEmpty()) {
                sE = interfaceC2928b.e();
                return sE != null ? hVar : hVar;
            }
            it = listK.iterator();
            while (it.hasNext()) {
                type = ((t0) it.next()).getType();
                n.f(type, "getType(...)");
                if (k.h(type)) {
                }
            }
            sE = interfaceC2928b.e();
            if ((sE != null || !k.c(sE)) && !q(interfaceC2928b)) {
            }
        }
        return new n(interfaceC2928b, hVar, z10);
    }

    public static /* synthetic */ h j(h hVar, InterfaceC2928b interfaceC2928b, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return i(hVar, interfaceC2928b, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method k(Class cls, InterfaceC2928b interfaceC2928b) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m(cls, interfaceC2928b).getReturnType());
            n.d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new Y0("No box method found in inline class: " + cls + " (calling " + interfaceC2928b + ')');
        }
    }

    private static final S l(InterfaceC2928b interfaceC2928b) {
        c0 c0VarT = interfaceC2928b.T();
        c0 c0VarQ = interfaceC2928b.Q();
        if (c0VarT != null) {
            return c0VarT.getType();
        }
        if (c0VarQ == null) {
            return null;
        }
        if (interfaceC2928b instanceof InterfaceC2938l) {
            return c0VarQ.getType();
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2928b.b();
        InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e != null) {
            return interfaceC2931e.r();
        }
        return null;
    }

    public static final Method m(Class cls, InterfaceC2928b interfaceC2928b) {
        n.g(cls, "<this>");
        n.g(interfaceC2928b, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            n.d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new Y0("No unbox method found in inline class: " + cls + " (calling " + interfaceC2928b + ')');
        }
    }

    public static final List n(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "type");
        List listO = o(F0.a(abstractC2530d0));
        if (listO == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC2934h interfaceC2934hR = abstractC2530d0.U0().r();
        n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsQ = j1.q((InterfaceC2931e) interfaceC2934hR);
        n.d(clsQ);
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsQ.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    private static final List o(AbstractC2530d0 abstractC2530d0) {
        Collection collectionE;
        if (!k.i(abstractC2530d0)) {
            return null;
        }
        InterfaceC2934h interfaceC2934hR = abstractC2530d0.U0().r();
        n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        I iT = e.t((InterfaceC2931e) interfaceC2934hR);
        n.d(iT);
        List<Pair> listC = iT.c();
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listC) {
            f fVar = (f) pair.getFirst();
            List listO = o((AbstractC2530d0) pair.getSecond());
            if (listO != null) {
                collectionE = new ArrayList(AbstractC1199u.w(listO, 10));
                Iterator it = listO.iterator();
                while (it.hasNext()) {
                    collectionE.add(fVar.h() + '-' + ((String) it.next()));
                }
            } else {
                collectionE = AbstractC1199u.e(fVar.h());
            }
            AbstractC1199u.B(arrayList, collectionE);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(AbstractC2530d0 abstractC2530d0, InterfaceC2928b interfaceC2928b) {
        Method methodM;
        List listN = n(abstractC2530d0);
        if (listN != null) {
            return listN;
        }
        Class clsS = s(abstractC2530d0);
        if (clsS == null || (methodM = m(clsS, interfaceC2928b)) == null) {
            return null;
        }
        return AbstractC1199u.e(methodM);
    }

    private static final boolean q(InterfaceC2928b interfaceC2928b) {
        S sL = l(interfaceC2928b);
        return sL != null && k.h(sL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(InterfaceC2928b interfaceC2928b, Member member, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        c0 c0VarT = interfaceC2928b.T();
        S type = c0VarT != null ? c0VarT.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (interfaceC2928b instanceof InterfaceC2938l) {
            InterfaceC2931e interfaceC2931eI0 = ((InterfaceC2938l) interfaceC2928b).i0();
            n.f(interfaceC2931eI0, "getConstructedClass(...)");
            if (interfaceC2931eI0.F()) {
                InterfaceC2939m interfaceC2939mB = interfaceC2931eI0.b();
                n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((InterfaceC2931e) interfaceC2939mB).r());
            }
        } else {
            InterfaceC2939m interfaceC2939mB2 = interfaceC2928b.b();
            n.f(interfaceC2939mB2, "getContainingDeclaration(...)");
            if ((interfaceC2939mB2 instanceof InterfaceC2931e) && ((Boolean) function1.c(interfaceC2939mB2)).booleanValue()) {
                if (member == null || !a(member)) {
                    arrayList.add(((InterfaceC2931e) interfaceC2939mB2).r());
                } else {
                    AbstractC2530d0 abstractC2530d0R = ((InterfaceC2931e) interfaceC2939mB2).r();
                    n.f(abstractC2530d0R, "getDefaultType(...)");
                    arrayList.add(d.B(abstractC2530d0R));
                }
            }
        }
        List listK = interfaceC2928b.k();
        n.f(listK, "getValueParameters(...)");
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(((t0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class s(S s10) {
        S sK;
        Class clsT = t(s10.U0().r());
        if (clsT == null) {
            return null;
        }
        if (J0.l(s10) && ((sK = k.k(s10)) == null || J0.l(sK) || i.t0(sK))) {
            return null;
        }
        return clsT;
    }

    public static final Class t(InterfaceC2939m interfaceC2939m) {
        if (!(interfaceC2939m instanceof InterfaceC2931e) || !k.b(interfaceC2939m)) {
            return null;
        }
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2939m;
        Class clsQ = j1.q(interfaceC2931e);
        if (clsQ != null) {
            return clsQ;
        }
        throw new Y0("Class object for the class " + interfaceC2931e.getName() + " cannot be found (classId=" + e.n((InterfaceC2934h) interfaceC2939m) + ')');
    }

    public static final String u(InterfaceC2934h interfaceC2934h) {
        n.g(interfaceC2934h, "<this>");
        b bVarN = e.n(interfaceC2934h);
        n.d(bVarN);
        return Pb.b.b(bVarN.b());
    }
}
