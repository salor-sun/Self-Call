package X6;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    public static abstract class a {
        public abstract k a();

        public abstract a b(X6.a aVar);

        public abstract a c(b bVar);
    }

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f18548q;

        b(int i10) {
            this.f18548q = i10;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract X6.a b();

    public abstract b c();
}
