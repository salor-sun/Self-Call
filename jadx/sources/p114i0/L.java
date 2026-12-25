package p114i0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f37405a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f37406b = f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f37407c = f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f37408d = f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37409e = f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f37410f = f(4);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return L.f37410f;
        }

        public final int b() {
            return L.f37408d;
        }

        public final int c() {
            return L.f37409e;
        }

        public final int d() {
            return L.f37407c;
        }

        public final int e() {
            return L.f37406b;
        }

        private a() {
        }
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    public static String i(int i10) {
        if (i10 == 1) {
            return "Touch";
        }
        if (i10 == 2) {
            return "Mouse";
        }
        if (i10 != 3) {
            return i10 != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }

    private static int f(int i10) {
        return i10;
    }
}
