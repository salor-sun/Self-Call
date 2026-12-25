package p044d0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: d0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2330b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33988a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f33989b = d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f33990c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f33991d = d(2);

    /* JADX INFO: renamed from: d0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return AbstractC2330b.f33989b;
        }

        public final int b() {
            return AbstractC2330b.f33991d;
        }

        public final int c() {
            return AbstractC2330b.f33990c;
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
