package Jb;

import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public interface x {

    public interface a {
        void a();

        a b(Qb.f fVar, Qb.b bVar);

        void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2);

        void d(Qb.f fVar, Wb.f fVar2);

        b e(Qb.f fVar);

        void f(Qb.f fVar, Object obj);
    }

    public interface b {
        void a();

        a b(Qb.b bVar);

        void c(Wb.f fVar);

        void d(Object obj);

        void e(Qb.b bVar, Qb.f fVar);
    }

    public interface c {
        void a();

        a c(Qb.b bVar, h0 h0Var);
    }

    public interface d {
        e a(Qb.f fVar, String str);

        c b(Qb.f fVar, String str, Object obj);
    }

    public interface e extends c {
        a b(int i10, Qb.b bVar, h0 h0Var);
    }

    String a();

    void b(c cVar, byte[] bArr);

    void c(d dVar, byte[] bArr);

    Kb.a d();

    Qb.b o();
}
