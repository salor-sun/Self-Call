package p327x3;

/* JADX INFO: renamed from: x3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3111p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45183a;

    /* JADX INFO: renamed from: x3.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45184a;

        /* synthetic */ a(N n10) {
        }

        public C3111p a() {
            String str = this.f45184a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C3111p c3111p = new C3111p(null);
            c3111p.f45183a = str;
            return c3111p;
        }

        public a b(String str) {
            this.f45184a = str;
            return this;
        }
    }

    /* synthetic */ C3111p(N n10) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f45183a;
    }
}
