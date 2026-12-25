package p114i0;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37404a;

    private /* synthetic */ K(int i10) {
        this.f37404a = i10;
    }

    public static final /* synthetic */ K a(int i10) {
        return new K(i10);
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof K) && i10 == ((K) obj).f();
    }

    public static int d(int i10) {
        return Integer.hashCode(i10);
    }

    public static String e(int i10) {
        return "PointerKeyboardModifiers(packedValue=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f37404a, obj);
    }

    public final /* synthetic */ int f() {
        return this.f37404a;
    }

    public int hashCode() {
        return d(this.f37404a);
    }

    public String toString() {
        return e(this.f37404a);
    }

    public static int b(int i10) {
        return i10;
    }
}
