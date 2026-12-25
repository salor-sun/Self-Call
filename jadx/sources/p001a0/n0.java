package p001a0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19767a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f19768b = c(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19769c = c(1);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return n0.f19768b;
        }

        public final int b() {
            return n0.f19769c;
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
