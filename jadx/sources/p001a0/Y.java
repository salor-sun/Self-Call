package p001a0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19736a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f19737b = c(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19738c = c(1);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return Y.f19737b;
        }

        public final int b() {
            return Y.f19738c;
        }

        private a() {
        }
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static int c(int i10) {
        return i10;
    }
}
