package C0;

/* JADX INFO: loaded from: classes.dex */
public final class D implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2295b;

    public D(int i10, int i11) {
        this.f2294a = i10;
        this.f2295b = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f2294a == d10.f2294a && this.f2295b == d10.f2295b;
    }

    public int hashCode() {
        return (this.f2294a * 31) + this.f2295b;
    }

    public String toString() {
        return "SetSelectionCommand(start=" + this.f2294a + ", end=" + this.f2295b + ')';
    }
}
