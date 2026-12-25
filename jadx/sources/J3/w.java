package J3;

/* JADX INFO: loaded from: classes.dex */
public class w implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f7880a = new w();

    public static w c() {
        return f7880a;
    }

    @Override // J3.n
    public n.a a(Object obj, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(obj), new b(obj));
    }

    @Override // J3.n
    public boolean b(Object obj) {
        return true;
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f7881a = new a();

        public static a a() {
            return f7881a;
        }

        @Override // J3.o
        public n c(r rVar) {
            return w.c();
        }

        @Override // J3.o
        public void e() {
        }
    }

    private static class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f7882q;

        b(Object obj) {
            this.f7882q = obj;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f7882q.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            aVar.e(this.f7882q);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
