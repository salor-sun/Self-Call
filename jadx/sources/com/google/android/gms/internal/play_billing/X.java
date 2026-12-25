package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X extends N implements Set {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private transient S f31592r;

    X() {
    }

    static int p(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static X s() {
        return C2198h0.f31692y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static X y(int i10, Object... objArr) {
        if (i10 == 0) {
            return C2198h0.f31692y;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C2209j0(obj);
        }
        int iP = p(i10);
        Object[] objArr2 = new Object[iP];
        int i11 = iP - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            AbstractC2156a0.a(obj2, i14);
            int iHashCode = obj2.hashCode();
            int iA = K.a(iHashCode);
            while (true) {
                int i15 = iA & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C2209j0(obj4);
        }
        if (p(i13) < iP / 2) {
            return y(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C2198h0(objArr, i12, objArr2, i11, i13);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof X) && x() && ((X) obj).x() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC2204i0.a(this);
    }

    @Override // com.google.android.gms.internal.play_billing.N
    public S j() {
        S s10 = this.f31592r;
        if (s10 != null) {
            return s10;
        }
        S sQ = q();
        this.f31592r = sQ;
        return sQ;
    }

    S q() {
        Object[] array = toArray();
        int i10 = S.f31566s;
        return S.q(array, array.length);
    }

    boolean x() {
        return false;
    }
}
