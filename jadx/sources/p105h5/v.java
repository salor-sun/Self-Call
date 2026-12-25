package p105h5;

import p048d4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f37159a;

        a(t tVar) {
            this.f37159a = tVar;
        }

        @Override // p105h5.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(d dVar) {
            this.f37159a.e(dVar);
        }

        @Override // p105h5.z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(d dVar) {
            this.f37159a.l(dVar);
        }

        @Override // p105h5.z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(d dVar) {
            this.f37159a.j(dVar);
        }
    }

    public static u a(x xVar, t tVar) {
        tVar.k(xVar);
        return new u(xVar, new a(tVar));
    }
}
