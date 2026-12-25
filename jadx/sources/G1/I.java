package G1;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I f6114c = new I(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I f6115d = new I(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6117b;

    public I(int i10, int i11) {
        AbstractC0879a.a((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f6116a = i10;
        this.f6117b = i11;
    }

    public int a() {
        return this.f6117b;
    }

    public int b() {
        return this.f6116a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            I i10 = (I) obj;
            if (this.f6116a == i10.f6116a && this.f6117b == i10.f6117b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f6117b;
        int i11 = this.f6116a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f6116a + "x" + this.f6117b;
    }
}
