package p245r5;

import android.util.SparseIntArray;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseIntArray f42364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42368g;

    public E(int i10, int i11, SparseIntArray sparseIntArray) {
        this(i10, i11, sparseIntArray, 0, Integer.MAX_VALUE, -1);
    }

    public E(int i10, int i11, SparseIntArray sparseIntArray, int i12, int i13, int i14) {
        k.i(i10 >= 0 && i11 >= i10);
        this.f42363b = i10;
        this.f42362a = i11;
        this.f42364c = sparseIntArray;
        this.f42365d = i12;
        this.f42366e = i13;
        this.f42368g = i14;
    }
}
