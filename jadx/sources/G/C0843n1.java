package G;

/* JADX INFO: renamed from: G.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0843n1 implements P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0843n1 f5965a = new C0843n1();

    private C0843n1() {
    }

    @Override // G.P1
    public boolean b(Object obj, Object obj2) {
        return obj == obj2;
    }

    public String toString() {
        return "ReferentialEqualityPolicy";
    }
}
