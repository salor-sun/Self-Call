package p102h2;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f36869c = new K(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36871b;

    public K(long j10, long j11) {
        this.f36870a = j10;
        this.f36871b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k10 = (K) obj;
            if (this.f36870a == k10.f36870a && this.f36871b == k10.f36871b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f36870a) * 31) + ((int) this.f36871b);
    }

    public String toString() {
        return "[timeUs=" + this.f36870a + ", position=" + this.f36871b + "]";
    }
}
