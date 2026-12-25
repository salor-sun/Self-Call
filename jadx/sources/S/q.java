package S;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f15632b;

    public q(int i10, Integer num) {
        this.f15631a = i10;
        this.f15632b = num;
    }

    public final int a() {
        return this.f15631a;
    }

    public final Integer b() {
        return this.f15632b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f15631a == qVar.f15631a && p026bb.n.c(this.f15632b, qVar.f15632b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f15631a) * 31;
        Integer num = this.f15632b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ObjectLocation(group=" + this.f15631a + ", dataOffset=" + this.f15632b + ')';
    }
}
