package C0;

/* JADX INFO: renamed from: C0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0701l implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2350b;

    public C0701l(int i10, int i11) {
        this.f2349a = i10;
        this.f2350b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        D0.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0701l)) {
            return false;
        }
        C0701l c0701l = (C0701l) obj;
        return this.f2349a == c0701l.f2349a && this.f2350b == c0701l.f2350b;
    }

    public int hashCode() {
        return (this.f2349a * 31) + this.f2350b;
    }

    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.f2349a + ", lengthAfterCursor=" + this.f2350b + ')';
    }
}
