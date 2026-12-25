package p128j0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f37949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f37950b;

    public a(long j10, float f10) {
        this.f37949a = j10;
        this.f37950b = f10;
    }

    public final float a() {
        return this.f37950b;
    }

    public final long b() {
        return this.f37949a;
    }

    public final void c(float f10) {
        this.f37950b = f10;
    }

    public final void d(long j10) {
        this.f37949a = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37949a == aVar.f37949a && Float.compare(this.f37950b, aVar.f37950b) == 0;
    }

    public int hashCode() {
        return (Long.hashCode(this.f37949a) * 31) + Float.hashCode(this.f37950b);
    }

    public String toString() {
        return "DataPointAtTime(time=" + this.f37949a + ", dataPoint=" + this.f37950b + ')';
    }
}
