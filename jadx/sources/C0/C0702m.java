package C0;

/* JADX INFO: renamed from: C0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0702m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2352b;

    public C0702m(int i10, int i11) {
        this.f2351a = i10;
        this.f2352b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        D0.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0702m)) {
            return false;
        }
        C0702m c0702m = (C0702m) obj;
        return this.f2351a == c0702m.f2351a && this.f2352b == c0702m.f2352b;
    }

    public int hashCode() {
        return (this.f2351a * 31) + this.f2352b;
    }

    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.f2351a + ", lengthAfterCursor=" + this.f2352b + ')';
    }
}
