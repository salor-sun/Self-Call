package R0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f14016h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f14019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f14020d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f14022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f14023g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14017a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14018b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f14021e = new ArrayList();

    public k(m mVar, int i10) {
        this.f14019c = null;
        this.f14020d = null;
        int i11 = f14016h;
        this.f14022f = i11;
        f14016h = i11 + 1;
        this.f14019c = mVar;
        this.f14020d = mVar;
        this.f14023g = i10;
    }

    private long c(f fVar, long j10) {
        m mVar = fVar.f13995d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f14002k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f14002k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f13995d != mVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f13997f) + j10));
                }
            }
        }
        if (fVar != mVar.f14035i) {
            return jMin;
        }
        long j11 = j10 - mVar.j();
        return Math.min(Math.min(jMin, c(mVar.f14034h, j11)), j11 - ((long) mVar.f14034h.f13997f));
    }

    private long d(f fVar, long j10) {
        m mVar = fVar.f13995d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f14002k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f14002k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f13995d != mVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f13997f) + j10));
                }
            }
        }
        if (fVar != mVar.f14034h) {
            return jMax;
        }
        long j11 = j10 + mVar.j();
        return Math.max(Math.max(jMax, d(mVar.f14035i, j11)), j11 - ((long) mVar.f14035i.f13997f));
    }

    public void a(m mVar) {
        this.f14021e.add(mVar);
        this.f14020d = mVar;
    }

    public long b(Q0.f fVar, int i10) {
        long j10;
        int i11;
        m mVar = this.f14019c;
        if (mVar instanceof c) {
            if (((c) mVar).f14032f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(mVar instanceof j)) {
                return 0L;
            }
        } else if (!(mVar instanceof l)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f13353e : fVar.f13355f).f14034h;
        f fVar3 = (i10 == 0 ? fVar.f13353e : fVar.f13355f).f14035i;
        boolean zContains = mVar.f14034h.f14003l.contains(fVar2);
        boolean zContains2 = this.f14019c.f14035i.f14003l.contains(fVar3);
        long j11 = this.f14019c.j();
        if (zContains && zContains2) {
            long jD = d(this.f14019c.f14034h, 0L);
            long jC = c(this.f14019c.f14035i, 0L);
            long j12 = jD - j11;
            m mVar2 = this.f14019c;
            int i12 = mVar2.f14035i.f13997f;
            if (j12 >= (-i12)) {
                j12 += (long) i12;
            }
            int i13 = mVar2.f14034h.f13997f;
            long j13 = ((-jC) - j11) - ((long) i13);
            if (j13 >= i13) {
                j13 -= (long) i13;
            }
            float fO = mVar2.f14028b.o(i10);
            float f10 = fO > 0.0f ? (long) ((j13 / fO) + (j12 / (1.0f - fO))) : 0L;
            long j14 = ((long) ((f10 * fO) + 0.5f)) + j11 + ((long) ((f10 * (1.0f - fO)) + 0.5f));
            m mVar3 = this.f14019c;
            j10 = ((long) mVar3.f14034h.f13997f) + j14;
            i11 = mVar3.f14035i.f13997f;
        } else {
            if (zContains) {
                f fVar4 = this.f14019c.f14034h;
                return Math.max(d(fVar4, fVar4.f13997f), ((long) this.f14019c.f14034h.f13997f) + j11);
            }
            if (zContains2) {
                f fVar5 = this.f14019c.f14035i;
                return Math.max(-c(fVar5, fVar5.f13997f), ((long) (-this.f14019c.f14035i.f13997f)) + j11);
            }
            m mVar4 = this.f14019c;
            j10 = ((long) mVar4.f14034h.f13997f) + mVar4.j();
            i11 = this.f14019c.f14035i.f13997f;
        }
        return j10 - ((long) i11);
    }
}
