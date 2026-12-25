package p181mb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.N;
import Ub.k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p111hb.f;
import p111hb.g;
import p126ic.F0;
import p126ic.S;
import p167lb.AbstractC2614d0;
import p167lb.j1;
import p209ob.i;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.W;
import p251rb.c0;
import p251rb.t0;
import p308vc.q;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f39561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f39562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Member f39563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f39564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f39565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f39566f;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f39567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List[] f39568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f39569c;

        public a(f fVar, List[] listArr, Method method) {
            p026bb.n.g(fVar, "argumentRange");
            p026bb.n.g(listArr, "unboxParameters");
            this.f39567a = fVar;
            this.f39568b = listArr;
            this.f39569c = method;
        }

        public final f a() {
            return this.f39567a;
        }

        public final Method b() {
            return this.f39569c;
        }

        public final List[] c() {
            return this.f39568b;
        }
    }

    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f39570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f39571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f39572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f39573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f39574e;

        public b(InterfaceC2951z interfaceC2951z, AbstractC2614d0 abstractC2614d0, String str, List list) {
            Collection collectionE;
            p026bb.n.g(interfaceC2951z, "descriptor");
            p026bb.n.g(abstractC2614d0, "container");
            p026bb.n.g(str, "constructorDesc");
            p026bb.n.g(list, "originalParameters");
            Method methodI = abstractC2614d0.I("constructor-impl", str);
            p026bb.n.d(methodI);
            this.f39570a = methodI;
            Method methodI2 = abstractC2614d0.I("box-impl", q.A0(str, "V") + AbstractC3126f.f(abstractC2614d0.c()));
            p026bb.n.d(methodI2);
            this.f39571b = methodI2;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                S type = ((W) it.next()).getType();
                p026bb.n.f(type, "getType(...)");
                arrayList.add(o.p(F0.a(type), interfaceC2951z));
            }
            this.f39572c = arrayList;
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list, 10));
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC1199u.v();
                }
                InterfaceC2934h interfaceC2934hR = ((W) obj).getType().U0().r();
                p026bb.n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2934hR;
                List list2 = (List) this.f39572c.get(i10);
                if (list2 != null) {
                    collectionE = new ArrayList(AbstractC1199u.w(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        collectionE.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class clsQ = j1.q(interfaceC2931e);
                    p026bb.n.d(clsQ);
                    collectionE = AbstractC1199u.e(clsQ);
                }
                arrayList2.add(collectionE);
                i10 = i11;
            }
            this.f39573d = arrayList2;
            this.f39574e = AbstractC1199u.y(arrayList2);
        }

        @Override // p181mb.h
        public List a() {
            return this.f39574e;
        }

        @Override // p181mb.h
        public /* bridge */ /* synthetic */ Member b() {
            return (Member) d();
        }

        @Override // p181mb.h
        public boolean c() {
            return h.a.b(this);
        }

        public Void d() {
            return null;
        }

        @Override // p181mb.h
        public Type e() {
            Class<?> returnType = this.f39571b.getReturnType();
            p026bb.n.f(returnType, "getReturnType(...)");
            return returnType;
        }

        public final List f() {
            return this.f39573d;
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            Collection collectionE;
            p026bb.n.g(objArr, "args");
            List<Pair> listZ0 = AbstractC1193n.Z0(objArr, this.f39572c);
            ArrayList arrayList = new ArrayList();
            for (Pair pair : listZ0) {
                Object first = pair.getFirst();
                List list = (List) pair.getSecond();
                if (list != null) {
                    collectionE = new ArrayList(AbstractC1199u.w(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionE.add(((Method) it.next()).invoke(first, null));
                    }
                } else {
                    collectionE = AbstractC1199u.e(first);
                }
                AbstractC1199u.B(arrayList, collectionE);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.f39570a.invoke(null, Arrays.copyOf(array, array.length));
            return this.f39571b.invoke(null, Arrays.copyOf(array, array.length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[LOOP:1: B:25:0x0073->B:27:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    public n(InterfaceC2928b interfaceC2928b, h hVar, boolean z10) {
        Class clsS;
        a aVar;
        S sJ;
        ArrayList arrayList;
        Iterator it;
        p026bb.n.g(interfaceC2928b, "descriptor");
        p026bb.n.g(hVar, "oldCaller");
        this.f39561a = z10;
        boolean z11 = false;
        if (hVar instanceof i.h.c) {
            c0 c0VarT = interfaceC2928b.T();
            c0VarT = c0VarT == null ? interfaceC2928b.Q() : c0VarT;
            S type = c0VarT != null ? c0VarT.getType() : null;
            if (type != null && k.i(type)) {
                if (z10) {
                    List listK = interfaceC2928b.k();
                    p026bb.n.f(listK, "getValueParameters(...)");
                    if (listK == null || !listK.isEmpty()) {
                        Iterator it2 = listK.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((t0) it2.next()).F0()) {
                                    List listN = o.n(F0.a(type));
                                    p026bb.n.d(listN);
                                    arrayList = new ArrayList(AbstractC1199u.w(listN, 10));
                                    it = listN.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((i.h.c) hVar).i(), null));
                                    }
                                    hVar = new i.h.d((Method) ((i.h) hVar).b(), arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    List listN2 = o.n(F0.a(type));
                    p026bb.n.d(listN2);
                    arrayList = new ArrayList(AbstractC1199u.w(listN2, 10));
                    it = listN2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((i.h.c) hVar).i(), null));
                    }
                    hVar = new i.h.d((Method) ((i.h) hVar).b(), arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f39562b = hVar;
        this.f39563c = hVar.b();
        S sE = interfaceC2928b.e();
        p026bb.n.d(sE);
        boolean z12 = interfaceC2928b instanceof InterfaceC2951z;
        Method methodK = ((z12 && ((InterfaceC2951z) interfaceC2928b).s() && (sJ = k.j(sE)) != null && i.t0(sJ)) || (clsS = o.s(sE)) == null) ? null : o.k(clsS, interfaceC2928b);
        if (k.a(interfaceC2928b)) {
            aVar = new a(f.f37326u.a(), new List[0], methodK);
        } else {
            int i10 = -1;
            if ((!(hVar instanceof i.h.c) || ((i.h.c) hVar).j()) && !(hVar instanceof i.h.d)) {
                if (interfaceC2928b instanceof InterfaceC2938l) {
                    if (!(hVar instanceof g)) {
                        i10 = 0;
                    }
                } else if (interfaceC2928b.Q() == null || (hVar instanceof g)) {
                    i10 = 0;
                } else {
                    InterfaceC2939m interfaceC2939mB = interfaceC2928b.b();
                    p026bb.n.f(interfaceC2939mB, "getContainingDeclaration(...)");
                    if (k.g(interfaceC2939mB)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = hVar instanceof i.h.d ? -((i.h.d) hVar).j() : i10;
            List listR = o.r(interfaceC2928b, hVar.b(), m.f39560q);
            Iterator it3 = listR.iterator();
            int size = 0;
            while (it3.hasNext()) {
                List listN3 = o.n(F0.a((S) it3.next()));
                size += listN3 != null ? listN3.size() : 1;
            }
            int i12 = size + i11 + (this.f39561a ? ((size + 31) / 32) + 1 : 0) + ((z12 && ((InterfaceC2951z) interfaceC2928b).s()) ? 1 : 0);
            o.g(this, i12, interfaceC2928b, this.f39561a);
            f fVarQ = g.q(Math.max(i10, 0), listR.size() + i10);
            List[] listArr = new List[i12];
            int i13 = 0;
            while (i13 < i12) {
                listArr[i13] = (i13 > fVarQ.o() || fVarQ.n() > i13) ? null : o.p(F0.a((S) listR.get(i13 - i10)), interfaceC2928b);
                i13++;
            }
            aVar = new a(fVarQ, listArr, methodK);
        }
        this.f39564d = aVar;
        List listC = AbstractC1199u.c();
        h hVar2 = this.f39562b;
        int length = hVar2 instanceof i.h.d ? ((i.h.d) hVar2).i().length : hVar2 instanceof i.h.c ? 1 : 0;
        if (length > 0) {
            listC.add(g.q(0, length));
        }
        List[] listArrC = aVar.c();
        int length2 = listArrC.length;
        int i14 = 0;
        while (i14 < length2) {
            List list = listArrC[i14];
            int size2 = (list != null ? list.size() : 1) + length;
            listC.add(g.q(length, size2));
            i14++;
            length = size2;
        }
        this.f39565e = (f[]) AbstractC1199u.a(listC).toArray(new f[0]);
        Iterable iterableA = this.f39564d.a();
        if (!(iterableA instanceof Collection) || !((Collection) iterableA).isEmpty()) {
            Iterator it4 = iterableA.iterator();
            while (it4.hasNext()) {
                List list2 = this.f39564d.c()[((N) it4).nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f39566f = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2931e, "$this$makeKotlinParameterTypes");
        return k.g(interfaceC2931e);
    }

    @Override // p181mb.h
    public List a() {
        return this.f39562b.a();
    }

    @Override // p181mb.h
    public Member b() {
        return this.f39563c;
    }

    @Override // p181mb.h
    public boolean c() {
        return this.f39562b instanceof i.h.a;
    }

    @Override // p181mb.h
    public Type e() {
        return this.f39562b.e();
    }

    public final f g(int i10) {
        if (i10 >= 0) {
            f[] fVarArr = this.f39565e;
            if (i10 < fVarArr.length) {
                return fVarArr[i10];
            }
        }
        f[] fVarArr2 = this.f39565e;
        if (fVarArr2.length == 0) {
            return new f(i10, i10);
        }
        int length = (i10 - fVarArr2.length) + ((f) AbstractC1193n.o0(fVarArr2)).o() + 1;
        return new f(length, length);
    }

    @Override // p181mb.h
    public Object t(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objG;
        Object objG2;
        p026bb.n.g(objArr, "args");
        f fVarA = this.f39564d.a();
        List[] listArrC = this.f39564d.c();
        Method methodB = this.f39564d.b();
        if (!fVarA.isEmpty()) {
            if (this.f39566f) {
                List listD = AbstractC1199u.d(objArr.length);
                int iN = fVarA.n();
                for (int i10 = 0; i10 < iN; i10++) {
                    listD.add(objArr[i10]);
                }
                int iN2 = fVarA.n();
                int iO = fVarA.o();
                if (iN2 <= iO) {
                    while (true) {
                        List<Method> list = listArrC[iN2];
                        Object obj = objArr[iN2];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj != null) {
                                    objG2 = method.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    p026bb.n.f(returnType, "getReturnType(...)");
                                    objG2 = j1.g(returnType);
                                }
                                listD.add(objG2);
                            }
                        } else {
                            listD.add(obj);
                        }
                        if (iN2 == iO) {
                            break;
                        }
                        iN2++;
                    }
                }
                int iO2 = fVarA.o() + 1;
                int iX = AbstractC1193n.X(objArr);
                if (iO2 <= iX) {
                    while (true) {
                        listD.add(objArr[iO2]);
                        if (iO2 == iX) {
                            break;
                        }
                        iO2++;
                    }
                }
                objArr = AbstractC1199u.a(listD).toArray(new Object[0]);
            } else {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int iN3 = fVarA.n();
                    if (i11 > fVarA.o() || iN3 > i11) {
                        objG = objArr[i11];
                    } else {
                        List list2 = listArrC[i11];
                        Method method2 = list2 != null ? (Method) AbstractC1199u.I0(list2) : null;
                        objG = objArr[i11];
                        if (method2 != null) {
                            if (objG != null) {
                                objG = method2.invoke(objG, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                p026bb.n.f(returnType2, "getReturnType(...)");
                                objG = j1.g(returnType2);
                            }
                        }
                    }
                    objArr2[i11] = objG;
                }
                objArr = objArr2;
            }
        }
        Object objT = this.f39562b.t(objArr);
        return (objT == Ra.b.e() || methodB == null || (objInvoke = methodB.invoke(null, objT)) == null) ? objT : objInvoke;
    }
}
