package p105h5;

import p048d4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f37156a;

        a(t tVar) {
            this.f37156a = tVar;
        }

        @Override // p105h5.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(d dVar) {
            this.f37156a.b(dVar);
        }

        @Override // p105h5.z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(d dVar) {
            this.f37156a.c(dVar);
        }

        @Override // p105h5.z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(d dVar) {
            this.f37156a.m(dVar);
        }
    }

    public static u a(x xVar, t tVar) {
        tVar.g(xVar);
        return new u(xVar, new a(tVar));
    }
}
