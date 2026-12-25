package p296v0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: v0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3040g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f44400b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f44401c = k(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44402d = k(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f44403e = k(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44404f = k(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f44405g = k(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f44406h = k(5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f44407i = k(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f44408j = k(7);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f44409k = k(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44410a;

    /* JADX INFO: renamed from: v0.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return C3040g.f44401c;
        }

        public final int b() {
            return C3040g.f44409k;
        }

        public final int c() {
            return C3040g.f44402d;
        }

        public final int d() {
            return C3040g.f44407i;
        }

        public final int e() {
            return C3040g.f44406h;
        }

        public final int f() {
            return C3040g.f44404f;
        }

        public final int g() {
            return C3040g.f44403e;
        }

        public final int h() {
            return C3040g.f44405g;
        }

        public final int i() {
            return C3040g.f44408j;
        }

        private a() {
        }
    }

    private /* synthetic */ C3040g(int i10) {
        this.f44410a = i10;
    }

    public static final /* synthetic */ C3040g j(int i10) {
        return new C3040g(i10);
    }

    public static boolean l(int i10, Object obj) {
        return (obj instanceof C3040g) && i10 == ((C3040g) obj).p();
    }

    public static final boolean m(int i10, int i11) {
        return i10 == i11;
    }

    public static int n(int i10) {
        return Integer.hashCode(i10);
    }

    public static String o(int i10) {
        if (m(i10, f44401c)) {
            return "Button";
        }
        if (m(i10, f44402d)) {
            return "Checkbox";
        }
        if (m(i10, f44403e)) {
            return "Switch";
        }
        if (m(i10, f44404f)) {
            return "RadioButton";
        }
        if (m(i10, f44405g)) {
            return "Tab";
        }
        if (m(i10, f44406h)) {
            return "Image";
        }
        if (m(i10, f44407i)) {
            return "DropdownList";
        }
        if (m(i10, f44408j)) {
            return "Picker";
        }
        return m(i10, f44409k) ? "Carousel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return l(this.f44410a, obj);
    }

    public int hashCode() {
        return n(this.f44410a);
    }

    public final /* synthetic */ int p() {
        return this.f44410a;
    }

    public String toString() {
        return o(this.f44410a);
    }

    private static int k(int i10) {
        return i10;
    }
}
