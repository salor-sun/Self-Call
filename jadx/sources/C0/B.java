package C0;

/* JADX INFO: loaded from: classes.dex */
public final class B implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2291b;

    public B(int i10, int i11) {
        this.f2290a = i10;
        this.f2291b = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return this.f2290a == b10.f2290a && this.f2291b == b10.f2291b;
    }

    public int hashCode() {
        return (this.f2290a * 31) + this.f2291b;
    }

    public String toString() {
        return "SetComposingRegionCommand(start=" + this.f2290a + ", end=" + this.f2291b + ')';
    }
}
