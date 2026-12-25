package Y6;

/* JADX INFO: loaded from: classes2.dex */
abstract class n {

    public static abstract class a {
        public abstract n a();

        abstract a b(W6.b bVar);

        abstract a c(W6.c cVar);

        abstract a d(W6.e eVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract W6.b b();

    abstract W6.c c();

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }

    abstract W6.e e();

    public abstract o f();

    public abstract String g();
}
