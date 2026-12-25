package p111hb;

import Na.N;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends N {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f37322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f37323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f37324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f37325t;

    public e(int i10, int i11, int i12) {
        this.f37322q = i12;
        this.f37323r = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f37324s = z10;
        this.f37325t = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f37324s;
    }

    @Override // Na.N
    public int nextInt() {
        int i10 = this.f37325t;
        if (i10 != this.f37323r) {
            this.f37325t = this.f37322q + i10;
            return i10;
        }
        if (!this.f37324s) {
            throw new NoSuchElementException();
        }
        this.f37324s = false;
        return i10;
    }
}
