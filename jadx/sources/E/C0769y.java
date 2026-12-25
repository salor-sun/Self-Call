package E;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: E.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0769y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4414b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f4415c = c(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f4416d = c(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4417a;

    /* JADX INFO: renamed from: E.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return C0769y.f4416d;
        }

        private a() {
        }
    }

    private /* synthetic */ C0769y(int i10) {
        this.f4417a = i10;
    }

    public static final /* synthetic */ C0769y b(int i10) {
        return new C0769y(i10);
    }

    public static boolean d(int i10, Object obj) {
        return (obj instanceof C0769y) && i10 == ((C0769y) obj).h();
    }

    public static final boolean e(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return Integer.hashCode(i10);
    }

    public static String g(int i10) {
        return e(i10, f4415c) ? "FabPosition.Center" : "FabPosition.End";
    }

    public boolean equals(Object obj) {
        return d(h(), obj);
    }

    public final /* synthetic */ int h() {
        return this.f4417a;
    }

    public int hashCode() {
        return f(h());
    }

    public String toString() {
        return g(h());
    }

    public static int c(int i10) {
        return i10;
    }
}
