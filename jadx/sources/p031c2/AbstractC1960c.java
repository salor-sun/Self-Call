package p031c2;

import D1.C0739v;
import D1.X;
import G1.AbstractC0879a;
import G1.Y;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: c2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1960c implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final X f27667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f27668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f27669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0739v[] f27671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f27672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f27674h;

    public AbstractC1960c(X x10, int... iArr) {
        this(x10, iArr, 0);
    }

    public static /* synthetic */ int t(C0739v c0739v, C0739v c0739v2) {
        return c0739v2.f3352j - c0739v.f3352j;
    }

    @Override // p031c2.A
    public boolean a(int i10, long j10) {
        return this.f27672f[i10] > j10;
    }

    @Override // p031c2.E
    public final int d(C0739v c0739v) {
        for (int i10 = 0; i10 < this.f27668b; i10++) {
            if (this.f27671e[i10] == c0739v) {
                return i10;
            }
        }
        return -1;
    }

    @Override // p031c2.E
    public final C0739v e(int i10) {
        return this.f27671e[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC1960c abstractC1960c = (AbstractC1960c) obj;
            if (this.f27667a.equals(abstractC1960c.f27667a) && Arrays.equals(this.f27669c, abstractC1960c.f27669c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p031c2.E
    public final int f(int i10) {
        return this.f27669c[i10];
    }

    @Override // p031c2.A
    public boolean g(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f27668b && !zA) {
            zA = (i11 == i10 || a(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.f27672f;
        jArr[i10] = Math.max(jArr[i10], Y.f(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    public int hashCode() {
        if (this.f27673g == 0) {
            this.f27673g = (System.identityHashCode(this.f27667a) * 31) + Arrays.hashCode(this.f27669c);
        }
        return this.f27673g;
    }

    @Override // p031c2.E
    public final int k(int i10) {
        for (int i11 = 0; i11 < this.f27668b; i11++) {
            if (this.f27669c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // p031c2.E
    public final X l() {
        return this.f27667a;
    }

    @Override // p031c2.E
    public final int length() {
        return this.f27669c.length;
    }

    @Override // p031c2.A
    public void m(boolean z10) {
        this.f27674h = z10;
    }

    @Override // p031c2.A
    public int n(long j10, List list) {
        return list.size();
    }

    @Override // p031c2.A
    public final int o() {
        return this.f27669c[c()];
    }

    @Override // p031c2.A
    public final C0739v p() {
        return this.f27671e[c()];
    }

    public AbstractC1960c(X x10, int[] iArr, int i10) {
        AbstractC0879a.g(iArr.length > 0);
        this.f27670d = i10;
        this.f27667a = (X) AbstractC0879a.e(x10);
        int length = iArr.length;
        this.f27668b = length;
        this.f27671e = new C0739v[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f27671e[i11] = x10.c(iArr[i11]);
        }
        Arrays.sort(this.f27671e, new Comparator() { // from class: c2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC1960c.t((C0739v) obj, (C0739v) obj2);
            }
        });
        this.f27669c = new int[this.f27668b];
        int i12 = 0;
        while (true) {
            int i13 = this.f27668b;
            if (i12 >= i13) {
                this.f27672f = new long[i13];
                this.f27674h = false;
                return;
            } else {
                this.f27669c[i12] = x10.d(this.f27671e[i12]);
                i12++;
            }
        }
    }

    @Override // p031c2.A
    public void disable() {
    }

    @Override // p031c2.A
    public void enable() {
    }

    @Override // p031c2.A
    public void h(float f10) {
    }
}
