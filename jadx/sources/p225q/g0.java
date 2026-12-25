package p225q;

import Na.AbstractC1193n;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p239r.a;

/* JADX INFO: loaded from: classes.dex */
public class g0 implements Cloneable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ boolean f41750q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ int[] f41751r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object[] f41752s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ int f41753t;

    public g0() {
        this(0, 1, null);
    }

    public void c(int i10, Object obj) {
        int i11 = this.f41753t;
        if (i11 != 0 && i10 <= this.f41751r[i11 - 1]) {
            k(i10, obj);
            return;
        }
        if (this.f41750q && i11 >= this.f41751r.length) {
            h0.d(this);
        }
        int i12 = this.f41753t;
        if (i12 >= this.f41751r.length) {
            int iE = a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f41751r, iE);
            n.f(iArrCopyOf, "copyOf(...)");
            this.f41751r = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f41752s, iE);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41752s = objArrCopyOf;
        }
        this.f41751r[i12] = i10;
        this.f41752s[i12] = obj;
        this.f41753t = i12 + 1;
    }

    public void d() {
        int i10 = this.f41753t;
        Object[] objArr = this.f41752s;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f41753t = 0;
        this.f41750q = false;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g0 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        n.e(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        g0 g0Var = (g0) objClone;
        g0Var.f41751r = (int[]) this.f41751r.clone();
        g0Var.f41752s = (Object[]) this.f41752s.clone();
        return g0Var;
    }

    public boolean f(int i10) {
        return h(i10) >= 0;
    }

    public Object g(int i10) {
        return h0.c(this, i10);
    }

    public int h(int i10) {
        if (this.f41750q) {
            h0.d(this);
        }
        return a.a(this.f41751r, this.f41753t, i10);
    }

    public int i(Object obj) {
        if (this.f41750q) {
            h0.d(this);
        }
        int i10 = this.f41753t;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f41752s[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    public int j(int i10) {
        if (this.f41750q) {
            h0.d(this);
        }
        return this.f41751r[i10];
    }

    public void k(int i10, Object obj) {
        int iA = a.a(this.f41751r, this.f41753t, i10);
        if (iA >= 0) {
            this.f41752s[iA] = obj;
            return;
        }
        int i11 = ~iA;
        if (i11 < this.f41753t && this.f41752s[i11] == h0.f41754a) {
            this.f41751r[i11] = i10;
            this.f41752s[i11] = obj;
            return;
        }
        if (this.f41750q && this.f41753t >= this.f41751r.length) {
            h0.d(this);
            i11 = ~a.a(this.f41751r, this.f41753t, i10);
        }
        int i12 = this.f41753t;
        if (i12 >= this.f41751r.length) {
            int iE = a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f41751r, iE);
            n.f(iArrCopyOf, "copyOf(...)");
            this.f41751r = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f41752s, iE);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41752s = objArrCopyOf;
        }
        int i13 = this.f41753t;
        if (i13 - i11 != 0) {
            int[] iArr = this.f41751r;
            int i14 = i11 + 1;
            AbstractC1193n.j(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f41752s;
            AbstractC1193n.l(objArr, objArr, i14, i11, this.f41753t);
        }
        this.f41751r[i11] = i10;
        this.f41752s[i11] = obj;
        this.f41753t++;
    }

    public int l() {
        if (this.f41750q) {
            h0.d(this);
        }
        return this.f41753t;
    }

    public Object m(int i10) {
        if (this.f41750q) {
            h0.d(this);
        }
        Object[] objArr = this.f41752s;
        if (i10 < objArr.length) {
            return objArr[i10];
        }
        C2861f c2861f = C2861f.f41735a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f41753t * 28);
        sb2.append('{');
        int i10 = this.f41753t;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(j(i11));
            sb2.append('=');
            Object objM = m(i11);
            if (objM != this) {
                sb2.append(objM);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public g0(int i10) {
        if (i10 == 0) {
            this.f41751r = a.f42286a;
            this.f41752s = a.f42288c;
        } else {
            int iE = a.e(i10);
            this.f41751r = new int[iE];
            this.f41752s = new Object[iE];
        }
    }

    public /* synthetic */ g0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
