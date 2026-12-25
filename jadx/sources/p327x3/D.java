package p327x3;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45161b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f45163b = false;

        /* synthetic */ a(X x10) {
        }

        public D a() {
            String str = this.f45162a;
            if (str == null) {
                throw new IllegalArgumentException("Product type must be set");
            }
            if (!this.f45163b || str.equals("subs")) {
                return new D(this, null);
            }
            throw new IllegalArgumentException("includeSuspendedSubscriptions is only supported for subscription purchases");
        }

        public a b(String str) {
            this.f45162a = str;
            return this;
        }
    }

    /* synthetic */ D(a aVar, X x10) {
        this.f45160a = aVar.f45162a;
        this.f45161b = aVar.f45163b;
    }

    public static a b() {
        return new a(null);
    }

    public boolean a() {
        return this.f45161b;
    }

    public final String c() {
        return this.f45160a;
    }
}
