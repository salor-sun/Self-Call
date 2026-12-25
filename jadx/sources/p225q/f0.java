package p225q;

import Na.AbstractC1193n;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p239r.a;
import p239r.d;

/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f41736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f41737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f41738s;

    public f0() {
        this(0, 1, null);
    }

    private final int c(Object obj, int i10) {
        int i11 = this.f41738s;
        if (i11 == 0) {
            return -1;
        }
        int iA = a.a(this.f41736q, i11, i10);
        if (iA < 0 || n.c(obj, this.f41737r[iA << 1])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f41736q[i12] == i10) {
            if (n.c(obj, this.f41737r[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f41736q[i13] == i10; i13--) {
            if (n.c(obj, this.f41737r[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    private final int e() {
        int i10 = this.f41738s;
        if (i10 == 0) {
            return -1;
        }
        int iA = a.a(this.f41736q, i10, 0);
        if (iA < 0 || this.f41737r[iA << 1] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f41736q[i11] == 0) {
            if (this.f41737r[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f41736q[i12] == 0; i12--) {
            if (this.f41737r[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int a(Object obj) {
        int i10 = this.f41738s * 2;
        Object[] objArr = this.f41737r;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (n.c(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public void b(int i10) {
        int i11 = this.f41738s;
        int[] iArr = this.f41736q;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            n.f(iArrCopyOf, "copyOf(...)");
            this.f41736q = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f41737r, i10 * 2);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41737r = objArrCopyOf;
        }
        if (this.f41738s != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f41738s > 0) {
            this.f41736q = a.f42286a;
            this.f41737r = a.f42288c;
            this.f41738s = 0;
        }
        if (this.f41738s > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public int d(Object obj) {
        return obj == null ? e() : c(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof f0) {
                if (size() != ((f0) obj).size()) {
                    return false;
                }
                f0 f0Var = (f0) obj;
                int i10 = this.f41738s;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objG = g(i11);
                    Object objL = l(i11);
                    Object obj2 = f0Var.get(objG);
                    if (objL == null) {
                        if (obj2 != null || !f0Var.containsKey(objG)) {
                            return false;
                        }
                    } else if (!n.c(objL, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f41738s;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objG2 = g(i13);
                Object objL2 = l(i13);
                Object obj3 = ((Map) obj).get(objG2);
                if (objL2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objG2)) {
                        return false;
                    }
                } else if (!n.c(objL2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object g(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f41738s) {
            z10 = true;
        }
        if (!z10) {
            d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return this.f41737r[i10 << 1];
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f41737r[(iD << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f41737r[(iD << 1) + 1] : obj2;
    }

    public void h(f0 f0Var) {
        n.g(f0Var, "map");
        int i10 = f0Var.f41738s;
        b(this.f41738s + i10);
        if (this.f41738s != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(f0Var.g(i11), f0Var.l(i11));
            }
        } else if (i10 > 0) {
            AbstractC1193n.j(f0Var.f41736q, this.f41736q, 0, 0, i10);
            AbstractC1193n.l(f0Var.f41737r, this.f41737r, 0, 0, i10 << 1);
            this.f41738s = i10;
        }
    }

    public int hashCode() {
        int[] iArr = this.f41736q;
        Object[] objArr = this.f41737r;
        int i10 = this.f41738s;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public Object i(int i10) {
        if (!(i10 >= 0 && i10 < this.f41738s)) {
            d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        Object[] objArr = this.f41737r;
        int i11 = i10 << 1;
        Object obj = objArr[i11 + 1];
        int i12 = this.f41738s;
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f41736q;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                AbstractC1193n.j(iArr, iArr, i10, i14, i12);
                Object[] objArr2 = this.f41737r;
                AbstractC1193n.l(objArr2, objArr2, i11, i14 << 1, i12 << 1);
            }
            Object[] objArr3 = this.f41737r;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            n.f(iArrCopyOf, "copyOf(...)");
            this.f41736q = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f41737r, i16 << 1);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41737r = objArrCopyOf;
            if (i12 != this.f41738s) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                AbstractC1193n.j(iArr, this.f41736q, 0, 0, i10);
                AbstractC1193n.l(objArr, this.f41737r, 0, 0, i11);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                AbstractC1193n.j(iArr, this.f41736q, i10, i17, i12);
                AbstractC1193n.l(objArr, this.f41737r, i11, i17 << 1, i12 << 1);
            }
        }
        if (i12 != this.f41738s) {
            throw new ConcurrentModificationException();
        }
        this.f41738s = i13;
        return obj;
    }

    public boolean isEmpty() {
        return this.f41738s <= 0;
    }

    public Object k(int i10, Object obj) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f41738s) {
            z10 = true;
        }
        if (!z10) {
            d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f41737r;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public Object l(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f41738s) {
            z10 = true;
        }
        if (!z10) {
            d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return this.f41737r[(i10 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i10 = this.f41738s;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(obj, iHashCode) : e();
        if (iC >= 0) {
            int i11 = (iC << 1) + 1;
            Object[] objArr = this.f41737r;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iC;
        int[] iArr = this.f41736q;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            n.f(iArrCopyOf, "copyOf(...)");
            this.f41736q = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f41737r, i13 << 1);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41737r = objArrCopyOf;
            if (i10 != this.f41738s) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f41736q;
            int i14 = i12 + 1;
            AbstractC1193n.j(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f41737r;
            AbstractC1193n.l(objArr2, objArr2, i14 << 1, i12 << 1, this.f41738s << 1);
        }
        int i15 = this.f41738s;
        if (i10 == i15) {
            int[] iArr3 = this.f41736q;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f41737r;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f41738s = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return i(iD);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return k(iD, obj2);
        }
        return null;
    }

    public int size() {
        return this.f41738s;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f41738s * 28);
        sb2.append('{');
        int i10 = this.f41738s;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object objG = g(i11);
            if (objG != sb2) {
                sb2.append(objG);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objL = l(i11);
            if (objL != sb2) {
                sb2.append(objL);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public f0(int i10) {
        this.f41736q = i10 == 0 ? a.f42286a : new int[i10];
        this.f41737r = i10 == 0 ? a.f42288c : new Object[i10 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !n.c(obj2, l(iD))) {
            return false;
        }
        i(iD);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !n.c(obj2, l(iD))) {
            return false;
        }
        k(iD, obj3);
        return true;
    }

    public /* synthetic */ f0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public f0(f0 f0Var) {
        this(0, 1, null);
        if (f0Var != null) {
            h(f0Var);
        }
    }
}
