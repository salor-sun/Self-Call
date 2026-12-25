package L1;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J f8471c = new J(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8473b;

    public J(int i10, boolean z10) {
        this.f8472a = i10;
        this.f8473b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j10 = (J) obj;
            if (this.f8472a == j10.f8472a && this.f8473b == j10.f8473b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f8472a << 1) + (this.f8473b ? 1 : 0);
    }
}
