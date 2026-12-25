package E;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4028a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f4029b = e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f4030c = e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f4031d = e(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f4032e = e(3);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return T.f4030c;
        }

        public final int b() {
            return T.f4031d;
        }

        public final int c() {
            return T.f4032e;
        }

        public final int d() {
            return T.f4029b;
        }

        private a() {
        }
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    private static int e(int i10) {
        return i10;
    }
}
