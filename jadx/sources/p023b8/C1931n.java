package p023b8;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: b8.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1931n extends K implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Comparator[] f27261q;

    C1931n(Comparator comparator, Comparator comparator2) {
        this.f27261q = new Comparator[]{comparator, comparator2};
    }

    @Override // p023b8.K, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i10 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f27261q;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1931n) {
            return Arrays.equals(this.f27261q, ((C1931n) obj).f27261q);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f27261q);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f27261q) + ")";
    }
}
