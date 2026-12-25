package K;

import G.S0;
import Na.AbstractC1187h;
import Na.AbstractC1193n;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC1187h implements J.e.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private J.e f8046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f8047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object[] f8048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8049t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private N.e f8050u = new N.e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object[] f8051v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object[] f8052w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f8053x;

    public h(J.e eVar, Object[] objArr, Object[] objArr2, int i10) {
        this.f8046q = eVar;
        this.f8047r = objArr;
        this.f8048s = objArr2;
        this.f8049t = i10;
        this.f8051v = this.f8047r;
        this.f8052w = this.f8048s;
        this.f8053x = this.f8046q.size();
    }

    private final void B(Object[] objArr, int i10, Object obj) {
        int iE0 = e0();
        Object[] objArrF = F(this.f8052w);
        if (iE0 < 32) {
            AbstractC1193n.l(this.f8052w, objArrF, i10 + 1, i10, iE0);
            objArrF[i10] = obj;
            this.f8051v = objArr;
            this.f8052w = objArrF;
            this.f8053x = size() + 1;
            return;
        }
        Object[] objArr2 = this.f8052w;
        Object obj2 = objArr2[31];
        AbstractC1193n.l(objArr2, objArrF, i10 + 1, i10, 31);
        objArrF[i10] = obj;
        P(objArr, objArrF, I(obj2));
    }

    private final boolean C(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f8050u;
    }

    private final ListIterator E(int i10) {
        Object[] objArr = this.f8051v;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iA0 = a0() >> 5;
        N.d.b(i10, iA0);
        int i11 = this.f8049t;
        return i11 == 0 ? new k(objArr, i10) : new m(objArr, i10, iA0, i11 / 5);
    }

    private final Object[] F(Object[] objArr) {
        if (objArr == null) {
            return H();
        }
        return C(objArr) ? objArr : AbstractC1193n.q(objArr, H(), 0, 0, p111hb.g.i(objArr.length, 32), 6, null);
    }

    private final Object[] G(Object[] objArr, int i10) {
        return C(objArr) ? AbstractC1193n.l(objArr, objArr, i10, 0, 32 - i10) : AbstractC1193n.l(objArr, H(), i10, 0, 32 - i10);
    }

    private final Object[] H() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f8050u;
        return objArr;
    }

    private final Object[] I(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f8050u;
        return objArr;
    }

    private final Object[] J(Object[] objArr, int i10, int i11) {
        if (!(i11 >= 0)) {
            S0.a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iA = n.a(i10, i11);
        Object obj = objArr[iA];
        p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objJ = J((Object[]) obj, i10, i11 - 5);
        if (iA < 31) {
            int i12 = iA + 1;
            if (objArr[i12] != null) {
                if (C(objArr)) {
                    AbstractC1193n.v(objArr, null, i12, 32);
                }
                objArr = AbstractC1193n.l(objArr, H(), 0, 0, i12);
            }
        }
        if (objJ == objArr[iA]) {
            return objArr;
        }
        Object[] objArrF = F(objArr);
        objArrF[iA] = objJ;
        return objArrF;
    }

    private final Object[] L(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrL;
        int iA = n.a(i11 - 1, i10);
        if (i10 == 5) {
            eVar.b(objArr[iA]);
            objArrL = null;
        } else {
            Object obj = objArr[iA];
            p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrL = L((Object[]) obj, i10 - 5, i11, eVar);
        }
        if (objArrL == null && iA == 0) {
            return null;
        }
        Object[] objArrF = F(objArr);
        objArrF[iA] = objArrL;
        return objArrF;
    }

    private final void M(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.f8051v = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f8052w = objArr;
            this.f8053x = i10;
            this.f8049t = i11;
            return;
        }
        e eVar = new e(null);
        p026bb.n.d(objArr);
        Object[] objArrL = L(objArr, i11, i10, eVar);
        p026bb.n.d(objArrL);
        Object objA = eVar.a();
        p026bb.n.e(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f8052w = (Object[]) objA;
        this.f8053x = i10;
        if (objArrL[1] == null) {
            this.f8051v = (Object[]) objArrL[0];
            this.f8049t = i11 - 5;
        } else {
            this.f8051v = objArrL;
            this.f8049t = i11;
        }
    }

    private final Object[] N(Object[] objArr, int i10, int i11, Iterator it) {
        if (!it.hasNext()) {
            S0.a("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            S0.a("negative shift");
        }
        if (i11 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrF = F(objArr);
        int iA = n.a(i10, i11);
        int i12 = i11 - 5;
        objArrF[iA] = N((Object[]) objArrF[iA], i10, i12, it);
        while (true) {
            iA++;
            if (iA >= 32 || !it.hasNext()) {
                break;
            }
            objArrF[iA] = N((Object[]) objArrF[iA], 0, i12, it);
        }
        return objArrF;
    }

    private final Object[] O(Object[] objArr, int i10, Object[][] objArr2) {
        Iterator itA = AbstractC1945c.a(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f8049t;
        Object[] objArrN = i11 < (1 << i12) ? N(objArr, i10, i12, itA) : F(objArr);
        while (itA.hasNext()) {
            this.f8049t += 5;
            objArrN = I(objArrN);
            int i13 = this.f8049t;
            N(objArrN, 1 << i13, i13, itA);
        }
        return objArrN;
    }

    private final void P(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.f8049t;
        if (size > (1 << i10)) {
            this.f8051v = Q(I(objArr), objArr2, this.f8049t + 5);
            this.f8052w = objArr3;
            this.f8049t += 5;
            this.f8053x = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f8051v = objArr2;
            this.f8052w = objArr3;
            this.f8053x = size() + 1;
        } else {
            this.f8051v = Q(objArr, objArr2, i10);
            this.f8052w = objArr3;
            this.f8053x = size() + 1;
        }
    }

    private final Object[] Q(Object[] objArr, Object[] objArr2, int i10) {
        int iA = n.a(size() - 1, i10);
        Object[] objArrF = F(objArr);
        if (i10 == 5) {
            objArrF[iA] = objArr2;
            return objArrF;
        }
        objArrF[iA] = Q((Object[]) objArrF[iA], objArr2, i10 - 5);
        return objArrF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int R(Function1 function1, Object[] objArr, int i10, int i11, e eVar, List list, List list2) {
        if (C(objArr)) {
            list.add(objArr);
        }
        Object objA = eVar.a();
        p026bb.n.e(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        Object[] objArrH = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (!((Boolean) function1.c(obj)).booleanValue()) {
                if (i11 == 32) {
                    objArrH = !list.isEmpty() ? (Object[]) list.remove(list.size() - 1) : H();
                    i11 = 0;
                }
                objArrH[i11] = obj;
                i11++;
            }
        }
        eVar.b(objArrH);
        if (objArr2 != eVar.a()) {
            list2.add(objArr2);
        }
        return i11;
    }

    private final int S(Function1 function1, Object[] objArr, int i10, e eVar) {
        Object[] objArrF = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) function1.c(obj)).booleanValue()) {
                if (!z10) {
                    objArrF = F(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrF[i11] = obj;
                i11++;
            }
        }
        eVar.b(objArrF);
        return i11;
    }

    private final boolean T(Function1 function1) {
        Object[] objArrN;
        int iE0 = e0();
        e eVar = new e(null);
        if (this.f8051v == null) {
            return V(function1, iE0, eVar) != iE0;
        }
        ListIterator listIteratorE = E(0);
        int iS = 32;
        while (iS == 32 && listIteratorE.hasNext()) {
            iS = S(function1, (Object[]) listIteratorE.next(), 32, eVar);
        }
        if (iS == 32) {
            N.a.a(!listIteratorE.hasNext());
            int iV = V(function1, iE0, eVar);
            if (iV == 0) {
                M(this.f8051v, size(), this.f8049t);
            }
            return iV != iE0;
        }
        int iPreviousIndex = listIteratorE.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iR = iS;
        while (listIteratorE.hasNext()) {
            iR = R(function1, (Object[]) listIteratorE.next(), 32, iR, eVar, arrayList2, arrayList);
        }
        int iR2 = R(function1, this.f8052w, iE0, iR, eVar, arrayList2, arrayList);
        Object objA = eVar.a();
        p026bb.n.e(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        AbstractC1193n.v(objArr, null, iR2, 32);
        if (arrayList.isEmpty()) {
            objArrN = this.f8051v;
            p026bb.n.d(objArrN);
        } else {
            objArrN = N(this.f8051v, iPreviousIndex, this.f8049t, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.f8051v = Z(objArrN, size);
        this.f8052w = objArr;
        this.f8053x = size + iR2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final int V(Function1 function1, int i10, e eVar) {
        int iS = S(function1, this.f8052w, i10, eVar);
        if (iS == i10) {
            N.a.a(eVar.a() == this.f8052w);
            return i10;
        }
        Object objA = eVar.a();
        p026bb.n.e(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        AbstractC1193n.v(objArr, null, iS, i10);
        this.f8052w = objArr;
        this.f8053x = size() - (i10 - iS);
        return iS;
    }

    private final Object[] X(Object[] objArr, int i10, int i11, e eVar) {
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iA];
            Object[] objArrL = AbstractC1193n.l(objArr, F(objArr), iA, iA + 1, 32);
            objArrL[31] = eVar.a();
            eVar.b(obj);
            return objArrL;
        }
        int iA2 = objArr[31] == null ? n.a(a0() - 1, i10) : 31;
        Object[] objArrF = F(objArr);
        int i12 = i10 - 5;
        int i13 = iA + 1;
        if (i13 <= iA2) {
            while (true) {
                Object obj2 = objArrF[iA2];
                p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrF[iA2] = X((Object[]) obj2, i12, 0, eVar);
                if (iA2 == i13) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrF[iA];
        p026bb.n.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrF[iA] = X((Object[]) obj3, i12, i11, eVar);
        return objArrF;
    }

    private final Object Y(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        N.a.a(i12 < size);
        if (size == 1) {
            Object obj = this.f8052w[0];
            M(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.f8052w;
        Object obj2 = objArr2[i12];
        Object[] objArrL = AbstractC1193n.l(objArr2, F(objArr2), i12, i12 + 1, size);
        objArrL[size - 1] = null;
        this.f8051v = objArr;
        this.f8052w = objArrL;
        this.f8053x = (i10 + size) - 1;
        this.f8049t = i11;
        return obj2;
    }

    private final Object[] Z(Object[] objArr, int i10) {
        if (!((i10 & 31) == 0)) {
            S0.a("invalid size");
        }
        if (i10 == 0) {
            this.f8049t = 0;
            return null;
        }
        int i11 = i10 - 1;
        while (true) {
            int i12 = this.f8049t;
            if ((i11 >> i12) != 0) {
                return J(objArr, i11, i12);
            }
            this.f8049t = i12 - 5;
            Object[] objArr2 = objArr[0];
            p026bb.n.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    private final int a0() {
        if (size() <= 32) {
            return 0;
        }
        return n.d(size());
    }

    private final Object[] b0(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        int iA = n.a(i11, i10);
        Object[] objArrF = F(objArr);
        if (i10 != 0) {
            Object obj2 = objArrF[iA];
            p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrF[iA] = b0((Object[]) obj2, i10 - 5, i11, obj, eVar);
            return objArrF;
        }
        if (objArrF != objArr) {
            ((AbstractList) this).modCount++;
        }
        eVar.b(objArrF[iA]);
        objArrF[iA] = obj;
        return objArrF;
    }

    private final Object[] c0(int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f8051v == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator listIteratorE = E(a0() >> 5);
        while (listIteratorE.previousIndex() != i10) {
            Object[] objArr3 = (Object[]) listIteratorE.previous();
            AbstractC1193n.l(objArr3, objArr2, 0, 32 - i11, 32);
            objArr2 = G(objArr3, i11);
            i12--;
            objArr[i12] = objArr2;
        }
        return (Object[]) listIteratorE.previous();
    }

    private final void d0(Collection collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrH;
        if (!(i12 >= 1)) {
            S0.a("requires at least one nullBuffer");
        }
        Object[] objArrF = F(objArr);
        objArr2[0] = objArrF;
        int i13 = i10 & 31;
        int size = ((i10 + collection.size()) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            AbstractC1193n.l(objArrF, objArr3, size + 1, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrH = objArrF;
            } else {
                objArrH = H();
                i12--;
                objArr2[i12] = objArrH;
            }
            int i16 = i11 - i15;
            AbstractC1193n.l(objArrF, objArr3, 0, i16, i11);
            AbstractC1193n.l(objArrF, objArrH, size + 1, i13, i16);
            objArr3 = objArrH;
        }
        Iterator it = collection.iterator();
        p(objArrF, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            objArr2[i17] = p(H(), 0, it);
        }
        p(objArr3, 0, it);
    }

    private final int e0() {
        return f0(size());
    }

    private final int f0(int i10) {
        return i10 <= 32 ? i10 : i10 - n.d(i10);
    }

    private final Object[] o(int i10) {
        if (a0() <= i10) {
            return this.f8052w;
        }
        Object[] objArr = this.f8051v;
        p026bb.n.d(objArr);
        for (int i11 = this.f8049t; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[n.a(i10, i11)];
            p026bb.n.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] p(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return objArr;
    }

    private final void y(Collection collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        Object[] objArr3;
        if (this.f8051v == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        Object[] objArrC0 = c0(i13, i11, objArr, i12, objArr2);
        int iA0 = i12 - (((a0() >> 5) - 1) - i13);
        if (iA0 < i12) {
            Object[] objArr4 = objArr[iA0];
            p026bb.n.d(objArr4);
            objArr3 = objArr4;
        } else {
            objArr3 = objArr2;
        }
        d0(collection, i10, objArrC0, 32, objArr, iA0, objArr3);
    }

    private final Object[] z(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        Object obj2;
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            eVar.b(objArr[31]);
            Object[] objArrL = AbstractC1193n.l(objArr, F(objArr), iA + 1, iA, 31);
            objArrL[iA] = obj;
            return objArrL;
        }
        Object[] objArrF = F(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrF[iA];
        p026bb.n.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrF[iA] = z((Object[]) obj3, i12, i11, obj, eVar);
        while (true) {
            iA++;
            if (iA >= 32 || (obj2 = objArrF[iA]) == null) {
                break;
            }
            p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrF[iA] = z((Object[]) obj2, i12, 0, eVar.a(), eVar);
        }
        return objArrF;
    }

    public final boolean W(Function1 function1) {
        boolean zT = T(function1);
        if (zT) {
            ((AbstractList) this).modCount++;
        }
        return zT;
    }

    @Override // Na.AbstractC1187h
    public int a() {
        return this.f8053x;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE0 = e0();
        if (iE0 < 32) {
            Object[] objArrF = F(this.f8052w);
            objArrF[iE0] = obj;
            this.f8052w = objArrF;
            this.f8053x = size() + 1;
        } else {
            P(this.f8051v, this.f8052w, I(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE0 = e0();
        Iterator it = collection.iterator();
        if (32 - iE0 >= collection.size()) {
            this.f8052w = p(F(this.f8052w), iE0, it);
            this.f8053x = size() + collection.size();
        } else {
            int size = ((collection.size() + iE0) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = p(F(this.f8052w), iE0, it);
            for (int i10 = 1; i10 < size; i10++) {
                objArr[i10] = p(H(), 0, it);
            }
            this.f8051v = O(this.f8051v, a0(), objArr);
            this.f8052w = p(H(), 0, it);
            this.f8053x = size() + collection.size();
        }
        return true;
    }

    @Override // Na.AbstractC1187h
    public Object b(int i10) {
        N.d.a(i10, size());
        ((AbstractList) this).modCount++;
        int iA0 = a0();
        if (i10 >= iA0) {
            return Y(this.f8051v, iA0, this.f8049t, i10 - iA0);
        }
        e eVar = new e(this.f8052w[0]);
        Object[] objArr = this.f8051v;
        p026bb.n.d(objArr);
        Y(X(objArr, this.f8049t, i10, eVar), iA0, this.f8049t, 0);
        return eVar.a();
    }

    @Override // J.e.a
    public J.e build() {
        J.e fVar;
        if (this.f8051v == this.f8047r && this.f8052w == this.f8048s) {
            fVar = this.f8046q;
        } else {
            this.f8050u = new N.e();
            Object[] objArr = this.f8051v;
            this.f8047r = objArr;
            Object[] objArr2 = this.f8052w;
            this.f8048s = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.f8051v;
                p026bb.n.d(objArr3);
                fVar = new f(objArr3, this.f8052w, size(), this.f8049t);
            } else if (objArr2.length == 0) {
                fVar = n.b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f8052w, size());
                p026bb.n.f(objArrCopyOf, "copyOf(...)");
                fVar = new l(objArrCopyOf);
            }
        }
        this.f8046q = fVar;
        return fVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        N.d.a(i10, size());
        return o(i10)[i10 & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final int q() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] r() {
        return this.f8051v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(final Collection collection) {
        return W(new Function1() { // from class: K.g
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(h.U(collection, obj));
            }
        });
    }

    public final int s() {
        return this.f8049t;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        N.d.a(i10, size());
        if (a0() > i10) {
            e eVar = new e(null);
            Object[] objArr = this.f8051v;
            p026bb.n.d(objArr);
            this.f8051v = b0(objArr, this.f8049t, i10, obj, eVar);
            return eVar.a();
        }
        Object[] objArrF = F(this.f8052w);
        if (objArrF != this.f8052w) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        Object obj2 = objArrF[i11];
        objArrF[i11] = obj;
        this.f8052w = objArrF;
        return obj2;
    }

    public final Object[] x() {
        return this.f8052w;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        N.d.b(i10, size());
        return new j(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        N.d.b(i10, size());
        if (i10 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iA0 = a0();
        if (i10 >= iA0) {
            B(this.f8051v, i10 - iA0, obj);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f8051v;
        p026bb.n.d(objArr);
        B(z(objArr, this.f8049t, i10, obj, eVar), 0, eVar.a());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        h hVar;
        Collection collection2;
        Object[] objArrL;
        Object[][] objArr;
        N.d.b(i10, size());
        if (i10 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = (((size() - i11) + collection.size()) - 1) / 32;
        if (size == 0) {
            N.a.a(i10 >= a0());
            int i12 = i10 & 31;
            int size2 = ((i10 + collection.size()) - 1) & 31;
            Object[] objArr2 = this.f8052w;
            Object[] objArrL2 = AbstractC1193n.l(objArr2, F(objArr2), size2 + 1, i12, e0());
            p(objArrL2, i12, collection.iterator());
            this.f8052w = objArrL2;
            this.f8053x = size() + collection.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iE0 = e0();
        int iF0 = f0(size() + collection.size());
        if (i10 >= a0()) {
            objArrL = H();
            objArr = objArr3;
            hVar = this;
            collection2 = collection;
            hVar.d0(collection2, i10, this.f8052w, iE0, objArr, size, objArrL);
        } else {
            hVar = this;
            collection2 = collection;
            if (iF0 > iE0) {
                int i13 = iF0 - iE0;
                Object[] objArrG = G(hVar.f8052w, i13);
                hVar.y(collection2, i10, i13, objArr3, size, objArrG);
                objArr = objArr3;
                objArrL = objArrG;
            } else {
                int i14 = iE0 - iF0;
                objArrL = AbstractC1193n.l(hVar.f8052w, H(), 0, i14, iE0);
                int i15 = 32 - i14;
                Object[] objArrG2 = G(hVar.f8052w, i15);
                int i16 = size - 1;
                objArr3[i16] = objArrG2;
                hVar.y(collection2, i10, i15, objArr3, i16, objArrG2);
                collection2 = collection2;
                objArr = objArr3;
                hVar = hVar;
            }
        }
        hVar.f8051v = O(hVar.f8051v, i11, objArr);
        hVar.f8052w = objArrL;
        hVar.f8053x = size() + collection2.size();
        return true;
    }
}
