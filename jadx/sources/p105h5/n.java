package p105h5;

import p132j4.k;
import p174m4.c;

/* JADX INFO: loaded from: classes.dex */
public interface n extends x, c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f37144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p188n4.a f37145b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f37148e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f37150g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37146c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f37147d = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37149f = 0;

        private a(Object obj, p188n4.a aVar, b bVar, int i10) {
            this.f37144a = k.g(obj);
            this.f37145b = (p188n4.a) k.g(p188n4.a.u(aVar));
            this.f37148e = bVar;
            this.f37150g = i10;
        }

        public static a a(Object obj, p188n4.a aVar, int i10, b bVar) {
            return new a(obj, aVar, bVar, i10);
        }

        public static a b(Object obj, p188n4.a aVar, b bVar) {
            return a(obj, aVar, -1, bVar);
        }
    }

    public interface b {
        void a(Object obj, boolean z10);
    }

    p188n4.a d(Object obj, p188n4.a aVar, b bVar);

    p188n4.a e(Object obj);
}
