package androidx.media3.exoplayer;

import D1.C0719a;
import L1.AbstractC0964a;
import Z1.AbstractC1612w;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class M0 extends AbstractC0964a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f24448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f24449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f24450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f24451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final D1.V[] f24452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f24453m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap f24454n;

    class a extends AbstractC1612w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final D1.V.d f24455f;

        a(D1.V v10) {
            super(v10);
            this.f24455f = new D1.V.d();
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            D1.V.b bVarK = super.k(i10, bVar, z10);
            if (super.r(bVarK.f2994c, this.f24455f).g()) {
                bVarK.u(bVar.f2992a, bVar.f2993b, bVar.f2994c, bVar.f2995d, bVar.f2996e, C0719a.f3046g, true);
                return bVarK;
            }
            bVarK.f2997f = true;
            return bVarK;
        }
    }

    public M0(Collection collection, Z1.e0 e0Var) {
        this(L(collection), M(collection), e0Var);
    }

    private static D1.V[] L(Collection collection) {
        D1.V[] vArr = new D1.V[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            vArr[i10] = ((InterfaceC1858v0) it.next()).a();
            i10++;
        }
        return vArr;
    }

    private static Object[] M(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = ((InterfaceC1858v0) it.next()).b();
            i10++;
        }
        return objArr;
    }

    @Override // L1.AbstractC0964a
    protected Object C(int i10) {
        return this.f24453m[i10];
    }

    @Override // L1.AbstractC0964a
    protected int E(int i10) {
        return this.f24450j[i10];
    }

    @Override // L1.AbstractC0964a
    protected int F(int i10) {
        return this.f24451k[i10];
    }

    @Override // L1.AbstractC0964a
    protected D1.V I(int i10) {
        return this.f24452l[i10];
    }

    public M0 J(Z1.e0 e0Var) {
        D1.V[] vArr = new D1.V[this.f24452l.length];
        int i10 = 0;
        while (true) {
            D1.V[] vArr2 = this.f24452l;
            if (i10 >= vArr2.length) {
                return new M0(vArr, this.f24453m, e0Var);
            }
            vArr[i10] = new a(vArr2[i10]);
            i10++;
        }
    }

    List K() {
        return Arrays.asList(this.f24452l);
    }

    @Override // D1.V
    public int m() {
        return this.f24449i;
    }

    @Override // D1.V
    public int t() {
        return this.f24448h;
    }

    @Override // L1.AbstractC0964a
    protected int x(Object obj) {
        Integer num = (Integer) this.f24454n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // L1.AbstractC0964a
    protected int y(int i10) {
        return G1.Y.j(this.f24450j, i10 + 1, false, false);
    }

    @Override // L1.AbstractC0964a
    protected int z(int i10) {
        return G1.Y.j(this.f24451k, i10 + 1, false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private M0(D1.V[] vArr, Object[] objArr, Z1.e0 e0Var) {
        super(false, e0Var);
        int i10 = 0;
        int length = vArr.length;
        this.f24452l = vArr;
        this.f24450j = new int[length];
        this.f24451k = new int[length];
        this.f24453m = objArr;
        this.f24454n = new HashMap();
        int length2 = vArr.length;
        int iT = 0;
        int iM = 0;
        int i11 = 0;
        while (i10 < length2) {
            D1.V v10 = vArr[i10];
            this.f24452l[i11] = v10;
            this.f24451k[i11] = iT;
            this.f24450j[i11] = iM;
            iT += v10.t();
            iM += this.f24452l[i11].m();
            this.f24454n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f24448h = iT;
        this.f24449i = iM;
    }
}
