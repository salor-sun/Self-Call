package B0;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f979b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f980c = d(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f981d = d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f982a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return p.f981d;
        }

        public final int b() {
            return p.f980c;
        }

        private a() {
        }
    }

    private /* synthetic */ p(int i10) {
        this.f982a = i10;
    }

    public static final /* synthetic */ p c(int i10) {
        return new p(i10);
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof p) && i10 == ((p) obj).i();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return Integer.hashCode(i10);
    }

    public static String h(int i10) {
        if (f(i10, f980c)) {
            return ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        return f(i10, f981d) ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return e(this.f982a, obj);
    }

    public int hashCode() {
        return g(this.f982a);
    }

    public final /* synthetic */ int i() {
        return this.f982a;
    }

    public String toString() {
        return h(this.f982a);
    }

    public static int d(int i10) {
        return i10;
    }
}
