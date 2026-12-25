package p027bc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27363a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f27364b;

        static {
            d.a aVar = d.f27366c;
            f27364b = (~(aVar.i() | aVar.d())) & aVar.b();
        }

        private a() {
        }

        @Override // p027bc.c
        public int a() {
            return f27364b;
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f27365a = new b();

        private b() {
        }

        @Override // p027bc.c
        public int a() {
            return 0;
        }
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
