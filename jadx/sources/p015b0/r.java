package p015b0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26449a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f26450b = d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f26451c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f26452d = d(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f26453e = d(3);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return r.f26453e;
        }

        public final int b() {
            return r.f26450b;
        }

        public final int c() {
            return r.f26451c;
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
