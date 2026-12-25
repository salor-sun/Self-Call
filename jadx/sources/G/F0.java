package G;

/* JADX INFO: loaded from: classes.dex */
public final class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5667a;

    public F0(String str) {
        this.f5667a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F0) && p026bb.n.c(this.f5667a, ((F0) obj).f5667a);
    }

    public int hashCode() {
        return this.f5667a.hashCode();
    }

    public String toString() {
        return "OpaqueKey(key=" + this.f5667a + ')';
    }
}
