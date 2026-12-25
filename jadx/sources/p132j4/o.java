package p132j4;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f38033a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f38034b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f38035c = new d();

    class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f38036a;

        a(Object obj) {
            this.f38036a = obj;
        }

        @Override // p132j4.n
        public Object get() {
            return this.f38036a;
        }
    }

    class b implements n {
        b() {
        }

        @Override // p132j4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    class c implements n {
        c() {
        }

        @Override // p132j4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    class d implements n {
        d() {
        }

        @Override // p132j4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get() {
            return "";
        }
    }

    public static n a(Object obj) {
        return new a(obj);
    }
}
