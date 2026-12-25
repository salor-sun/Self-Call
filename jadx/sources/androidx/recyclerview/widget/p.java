package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import p225q.C2878x;
import p225q.f0;

/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final f0 f25956a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C2878x f25957b = new C2878x();

    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static p073f1.e f25958d = new Pools$SimplePool(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.m.b f25960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.m.b f25961c;

        private a() {
        }

        static void a() {
            while (f25958d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) f25958d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f25959a = 0;
            aVar.f25960b = null;
            aVar.f25961c = null;
            f25958d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.E e10, RecyclerView.m.b bVar, RecyclerView.m.b bVar2);

        void b(RecyclerView.E e10);

        void c(RecyclerView.E e10, RecyclerView.m.b bVar, RecyclerView.m.b bVar2);

        void d(RecyclerView.E e10, RecyclerView.m.b bVar, RecyclerView.m.b bVar2);
    }

    p() {
    }

    private RecyclerView.m.b l(RecyclerView.E e10, int i10) {
        a aVar;
        RecyclerView.m.b bVar;
        int iD = this.f25956a.d(e10);
        if (iD >= 0 && (aVar = (a) this.f25956a.l(iD)) != null) {
            int i11 = aVar.f25959a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f25959a = i12;
                if (i10 == 4) {
                    bVar = aVar.f25960b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f25961c;
                }
                if ((i12 & 12) == 0) {
                    this.f25956a.i(iD);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    void a(RecyclerView.E e10, RecyclerView.m.b bVar) {
        a aVarB = (a) this.f25956a.get(e10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f25956a.put(e10, aVarB);
        }
        aVarB.f25959a |= 2;
        aVarB.f25960b = bVar;
    }

    void b(RecyclerView.E e10) {
        a aVarB = (a) this.f25956a.get(e10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f25956a.put(e10, aVarB);
        }
        aVarB.f25959a |= 1;
    }

    void c(long j10, RecyclerView.E e10) {
        this.f25957b.j(j10, e10);
    }

    void d(RecyclerView.E e10, RecyclerView.m.b bVar) {
        a aVarB = (a) this.f25956a.get(e10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f25956a.put(e10, aVarB);
        }
        aVarB.f25961c = bVar;
        aVarB.f25959a |= 8;
    }

    void e(RecyclerView.E e10, RecyclerView.m.b bVar) {
        a aVarB = (a) this.f25956a.get(e10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f25956a.put(e10, aVarB);
        }
        aVarB.f25960b = bVar;
        aVarB.f25959a |= 4;
    }

    void f() {
        this.f25956a.clear();
        this.f25957b.c();
    }

    RecyclerView.E g(long j10) {
        return (RecyclerView.E) this.f25957b.f(j10);
    }

    boolean h(RecyclerView.E e10) {
        a aVar = (a) this.f25956a.get(e10);
        return (aVar == null || (aVar.f25959a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.E e10) {
        a aVar = (a) this.f25956a.get(e10);
        return (aVar == null || (aVar.f25959a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.E e10) {
        p(e10);
    }

    RecyclerView.m.b m(RecyclerView.E e10) {
        return l(e10, 8);
    }

    RecyclerView.m.b n(RecyclerView.E e10) {
        return l(e10, 4);
    }

    void o(b bVar) {
        for (int size = this.f25956a.size() - 1; size >= 0; size--) {
            RecyclerView.E e10 = (RecyclerView.E) this.f25956a.g(size);
            a aVar = (a) this.f25956a.i(size);
            int i10 = aVar.f25959a;
            if ((i10 & 3) == 3) {
                bVar.b(e10);
            } else if ((i10 & 1) != 0) {
                RecyclerView.m.b bVar2 = aVar.f25960b;
                if (bVar2 == null) {
                    bVar.b(e10);
                } else {
                    bVar.c(e10, bVar2, aVar.f25961c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.a(e10, aVar.f25960b, aVar.f25961c);
            } else if ((i10 & 12) == 12) {
                bVar.d(e10, aVar.f25960b, aVar.f25961c);
            } else if ((i10 & 4) != 0) {
                bVar.c(e10, aVar.f25960b, null);
            } else if ((i10 & 8) != 0) {
                bVar.a(e10, aVar.f25960b, aVar.f25961c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.E e10) {
        a aVar = (a) this.f25956a.get(e10);
        if (aVar == null) {
            return;
        }
        aVar.f25959a &= -2;
    }

    void q(RecyclerView.E e10) {
        for (int iM = this.f25957b.m() - 1; iM >= 0; iM--) {
            if (e10 == this.f25957b.n(iM)) {
                this.f25957b.l(iM);
                break;
            }
        }
        a aVar = (a) this.f25956a.remove(e10);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
