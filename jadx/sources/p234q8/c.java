package p234q8;

import java.sql.Timestamp;
import java.util.Date;
import p150k8.d;
import p150k8.q;
import p150k8.r;

/* JADX INFO: loaded from: classes2.dex */
class c extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final r f42034b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f42035a;

    class a implements r {
        a() {
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            a aVar2 = null;
            if (aVar.c() == Timestamp.class) {
                return new c(dVar.l(Date.class), aVar2);
            }
            return null;
        }
    }

    /* synthetic */ c(q qVar, a aVar) {
        this(qVar);
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(p262s8.a aVar) {
        Date date = (Date) this.f42035a.b(aVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(p262s8.c cVar, Timestamp timestamp) {
        this.f42035a.d(cVar, timestamp);
    }

    private c(q qVar) {
        this.f42035a = qVar;
    }
}
