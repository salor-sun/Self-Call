package p066e8;

import java.io.Serializable;
import java.util.Arrays;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final e f34629t = new e(new int[0]);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int[] f34630q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final transient int f34631r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f34632s;

    private e(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static e b(int[] iArr) {
        return iArr.length == 0 ? f34629t : new e(Arrays.copyOf(iArr, iArr.length));
    }

    public static e g() {
        return f34629t;
    }

    public static e h(int i10) {
        return new e(new int[]{i10});
    }

    public static e i(int i10, int i11) {
        return new e(new int[]{i10, i11});
    }

    public static e j(int i10, int i11, int i12) {
        return new e(new int[]{i10, i11, i12});
    }

    public boolean a(int i10) {
        return d(i10) >= 0;
    }

    public int c(int i10) {
        l.h(i10, f());
        return this.f34630q[this.f34631r + i10];
    }

    public int d(int i10) {
        for (int i11 = this.f34631r; i11 < this.f34632s; i11++) {
            if (this.f34630q[i11] == i10) {
                return i11 - this.f34631r;
            }
        }
        return -1;
    }

    public boolean e() {
        return this.f34632s == this.f34631r;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (f() != eVar.f()) {
            return false;
        }
        for (int i10 = 0; i10 < f(); i10++) {
            if (c(i10) != eVar.c(i10)) {
                return false;
            }
        }
        return true;
    }

    public int f() {
        return this.f34632s - this.f34631r;
    }

    public int hashCode() {
        int iJ = 1;
        for (int i10 = this.f34631r; i10 < this.f34632s; i10++) {
            iJ = (iJ * 31) + f.j(this.f34630q[i10]);
        }
        return iJ;
    }

    public int[] k() {
        return Arrays.copyOfRange(this.f34630q, this.f34631r, this.f34632s);
    }

    public String toString() {
        if (e()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(f() * 5);
        sb2.append('[');
        sb2.append(this.f34630q[this.f34631r]);
        int i10 = this.f34631r;
        while (true) {
            i10++;
            if (i10 >= this.f34632s) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f34630q[i10]);
        }
    }

    private e(int[] iArr, int i10, int i11) {
        this.f34630q = iArr;
        this.f34631r = i10;
        this.f34632s = i11;
    }
}
