package p100h0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f36821a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f36822b = d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36823c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f36824d = d(2);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return c.f36824d;
        }

        public final int b() {
            return c.f36823c;
        }

        public final int c() {
            return c.f36822b;
        }

        private a() {
        }
    }

    public static final boolean e(int i10, int i11) {
        return i10 == i11;
    }

    public static int d(int i10) {
        return i10;
    }
}
