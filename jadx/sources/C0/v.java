package C0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2376a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2377b = e(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2378c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2379d = e(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2380e = e(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2381f = e(3);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return v.f2379d;
        }

        public final int b() {
            return v.f2378c;
        }

        public final int c() {
            return v.f2381f;
        }

        public final int d() {
            return v.f2380e;
        }

        private a() {
        }
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return Integer.hashCode(i10);
    }

    public static String h(int i10) {
        if (f(i10, f2377b)) {
            return "Unspecified";
        }
        if (f(i10, f2378c)) {
            return "None";
        }
        if (f(i10, f2379d)) {
            return "Characters";
        }
        if (f(i10, f2380e)) {
            return "Words";
        }
        return f(i10, f2381f) ? "Sentences" : "Invalid";
    }

    private static int e(int i10) {
        return i10;
    }
}
