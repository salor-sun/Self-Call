package G3;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f6296a = Z3.l.g(20);

    c() {
    }

    abstract l a();

    l b() {
        l lVar = (l) this.f6296a.poll();
        return lVar == null ? a() : lVar;
    }

    public void c(l lVar) {
        if (this.f6296a.size() < 20) {
            this.f6296a.offer(lVar);
        }
    }
}
