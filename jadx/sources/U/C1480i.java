package U;

/* JADX INFO: renamed from: U.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1480i implements I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17048b;

    private /* synthetic */ C1480i(int i10) {
        this.f17048b = i10;
    }

    public static final /* synthetic */ C1480i a(int i10) {
        return new C1480i(i10);
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof C1480i) && i10 == ((C1480i) obj).f();
    }

    public static int d(int i10) {
        return Integer.hashCode(i10);
    }

    public static String e(int i10) {
        return "AndroidContentDataType(androidAutofillType=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f17048b, obj);
    }

    public final /* synthetic */ int f() {
        return this.f17048b;
    }

    public int hashCode() {
        return d(this.f17048b);
    }

    public String toString() {
        return e(this.f17048b);
    }

    public static int b(int i10) {
        return i10;
    }
}
