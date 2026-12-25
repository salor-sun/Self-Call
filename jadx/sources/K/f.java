package K;

import G.S0;
import Na.AbstractC1193n;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c implements J.e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object[] f8041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object[] f8042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f8043t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f8044u;

    public f(Object[] objArr, Object[] objArr2, int i10, int i11) {
        this.f8041r = objArr;
        this.f8042s = objArr2;
        this.f8043t = i10;
        this.f8044u = i11;
        if (!(size() > 32)) {
            S0.a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        N.a.a(size() - n.d(size()) <= p111hb.g.i(objArr2.length, 32));
    }

    private final f B(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.f8044u;
        if (size <= (1 << i10)) {
            return new f(C(objArr, i10, objArr2), objArr3, size() + 1, this.f8044u);
        }
        Object[] objArrC = n.c(objArr);
        int i11 = this.f8044u + 5;
        return new f(C(objArrC, i11, objArr2), objArr3, size() + 1, i11);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    private final Object[] C(Object[] objArr, int i10, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iA = n.a(size() - 1, i10);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            p026bb.n.f(objArrCopyOf, "copyOf(...)");
            if (objArrCopyOf == null) {
                objArrCopyOf = new Object[32];
            }
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i10 == 5) {
            objArrCopyOf[iA] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iA] = C((Object[]) objArrCopyOf[iA], i10 - 5, objArr2);
        return objArrCopyOf;
    }

    private final Object[] E(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrCopyOf;
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                p026bb.n.f(objArrCopyOf, "copyOf(...)");
            }
            AbstractC1193n.l(objArr, objArrCopyOf, iA, iA + 1, 32);
            objArrCopyOf[31] = eVar.a();
            eVar.b(objArr[iA]);
            return objArrCopyOf;
        }
        int iA2 = objArr[31] == null ? n.a(G() - 1, i10) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        p026bb.n.f(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        int i13 = iA + 1;
        if (i13 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iA2] = E((Object[]) obj, i12, 0, eVar);
                if (iA2 == i13) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = E((Object[]) obj2, i12, i11, eVar);
        return objArrCopyOf2;
    }

    private final J.e F(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        N.a.a(i12 < size);
        if (size == 1) {
            return z(objArr, i10, i11);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f8042s, 32);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        int i13 = size - 1;
        if (i12 < i13) {
            AbstractC1193n.l(this.f8042s, objArrCopyOf, i12, i12 + 1, size);
        }
        objArrCopyOf[i13] = null;
        return new f(objArr, objArrCopyOf, (i10 + size) - 1, i11);
    }

    private final int G() {
        return n.d(size());
    }

    private final Object[] H(Object[] objArr, int i10, int i11, Object obj) {
        int iA = n.a(i11, i10);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        if (i10 == 0) {
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iA];
        p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iA] = H((Object[]) obj2, i10 - 5, i11, obj);
        return objArrCopyOf;
    }

    private final Object[] q(int i10) {
        if (G() <= i10) {
            return this.f8042s;
        }
        Object[] objArr = this.f8041r;
        for (int i11 = this.f8044u; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[n.a(i10, i11)];
            p026bb.n.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] s(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        Object[] objArrCopyOf;
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                p026bb.n.f(objArrCopyOf, "copyOf(...)");
            }
            AbstractC1193n.l(objArr, objArrCopyOf, iA + 1, iA, 31);
            eVar.b(objArr[31]);
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        p026bb.n.f(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        Object obj2 = objArr[iA];
        p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = s((Object[]) obj2, i12, i11, obj, eVar);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj3 = objArr[iA];
            p026bb.n.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iA] = s((Object[]) obj3, i12, 0, eVar.a(), eVar);
        }
        return objArrCopyOf2;
    }

    private final f x(Object[] objArr, int i10, Object obj) {
        int size = size() - G();
        Object[] objArrCopyOf = Arrays.copyOf(this.f8042s, 32);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        if (size < 32) {
            AbstractC1193n.l(this.f8042s, objArrCopyOf, i10 + 1, i10, size);
            objArrCopyOf[i10] = obj;
            return new f(objArr, objArrCopyOf, size() + 1, this.f8044u);
        }
        Object[] objArr2 = this.f8042s;
        Object obj2 = objArr2[31];
        AbstractC1193n.l(objArr2, objArrCopyOf, i10 + 1, i10, size - 1);
        objArrCopyOf[i10] = obj;
        return B(objArr, objArrCopyOf, n.c(obj2));
    }

    private final Object[] y(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrY;
        int iA = n.a(i11, i10);
        if (i10 == 5) {
            eVar.b(objArr[iA]);
            objArrY = null;
        } else {
            Object obj = objArr[iA];
            p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrY = y((Object[]) obj, i10 - 5, i11, eVar);
        }
        if (objArrY == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iA] = objArrY;
        return objArrCopyOf;
    }

    private final J.e z(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                p026bb.n.f(objArr, "copyOf(...)");
            }
            return new l(objArr);
        }
        e eVar = new e(null);
        Object[] objArrY = y(objArr, i11, i10 - 1, eVar);
        p026bb.n.d(objArrY);
        Object objA = eVar.a();
        p026bb.n.e(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        if (objArrY[1] != null) {
            return new f(objArrY, objArr2, i10, i11);
        }
        Object obj = objArrY[0];
        p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new f((Object[]) obj, objArr2, i10, i11 - 5);
    }

    @Override // J.e
    public J.e D(Function1 function1) {
        h hVarBuilder = builder();
        hVarBuilder.W(function1);
        return hVarBuilder.build();
    }

    @Override // java.util.Collection, java.util.List, J.e
    public J.e add(Object obj) {
        int size = size() - G();
        if (size >= 32) {
            return B(this.f8041r, this.f8042s, n.c(obj));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f8042s, 32);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size] = obj;
        return new f(this.f8041r, objArrCopyOf, size() + 1, this.f8044u);
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f8043t;
    }

    @Override // Na.AbstractC1183d, java.util.List
    public Object get(int i10) {
        N.d.a(i10, size());
        return q(i10)[i10 & 31];
    }

    @Override // J.e
    public J.e l(int i10) {
        N.d.a(i10, size());
        int iG = G();
        return i10 >= iG ? F(this.f8041r, iG, this.f8044u, i10 - iG) : F(E(this.f8041r, this.f8044u, i10, new e(this.f8042s[0])), iG, this.f8044u, 0);
    }

    @Override // Na.AbstractC1183d, java.util.List
    public ListIterator listIterator(int i10) {
        N.d.b(i10, size());
        return new i(this.f8041r, this.f8042s, i10, size(), (this.f8044u / 5) + 1);
    }

    @Override // J.e
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public h builder() {
        return new h(this, this.f8041r, this.f8042s, this.f8044u);
    }

    @Override // Na.AbstractC1183d, java.util.List, J.e
    public J.e set(int i10, Object obj) {
        N.d.a(i10, size());
        if (G() > i10) {
            return new f(H(this.f8041r, this.f8044u, i10, obj), this.f8042s, size(), this.f8044u);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f8042s, 32);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 & 31] = obj;
        return new f(this.f8041r, objArrCopyOf, size(), this.f8044u);
    }

    @Override // java.util.List, J.e
    public J.e add(int i10, Object obj) {
        N.d.b(i10, size());
        if (i10 == size()) {
            return add(obj);
        }
        int iG = G();
        if (i10 >= iG) {
            return x(this.f8041r, i10 - iG, obj);
        }
        e eVar = new e(null);
        return x(s(this.f8041r, this.f8044u, i10, obj, eVar), 0, eVar.a());
    }
}
