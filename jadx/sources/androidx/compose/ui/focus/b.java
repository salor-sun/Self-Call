package androidx.compose.ui.focus;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21752b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f21753c = j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f21754d = j(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f21755e = j(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f21756f = j(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f21757g = j(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f21758h = j(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f21759i = j(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f21760j = j(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21761a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return b.f21758h;
        }

        public final int b() {
            return b.f21759i;
        }

        public final int c() {
            return b.f21760j;
        }

        public final int d() {
            return b.f21755e;
        }

        public final int e() {
            return b.f21753c;
        }

        public final int f() {
            return b.f21754d;
        }

        public final int g() {
            return b.f21756f;
        }

        public final int h() {
            return b.f21757g;
        }

        private a() {
        }
    }

    private /* synthetic */ b(int i10) {
        this.f21761a = i10;
    }

    public static final /* synthetic */ b i(int i10) {
        return new b(i10);
    }

    public static int j(int i10) {
        return i10;
    }

    public static boolean k(int i10, Object obj) {
        return (obj instanceof b) && i10 == ((b) obj).o();
    }

    public static final boolean l(int i10, int i11) {
        return i10 == i11;
    }

    public static int m(int i10) {
        return Integer.hashCode(i10);
    }

    public static String n(int i10) {
        if (l(i10, f21753c)) {
            return "Next";
        }
        if (l(i10, f21754d)) {
            return "Previous";
        }
        if (l(i10, f21755e)) {
            return "Left";
        }
        if (l(i10, f21756f)) {
            return "Right";
        }
        if (l(i10, f21757g)) {
            return "Up";
        }
        if (l(i10, f21758h)) {
            return "Down";
        }
        if (l(i10, f21759i)) {
            return "Enter";
        }
        return l(i10, f21760j) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return k(this.f21761a, obj);
    }

    public int hashCode() {
        return m(this.f21761a);
    }

    public final /* synthetic */ int o() {
        return this.f21761a;
    }

    public String toString() {
        return n(this.f21761a);
    }
}
