package Z1;

import G1.AbstractC0879a;
import androidx.media3.exoplayer.C1849q0;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: Z1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1599i implements d0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1937u f19414q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f19415r;

    /* JADX INFO: renamed from: Z1.i$a */
    private static final class a implements d0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final d0 f19416q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final AbstractC1937u f19417r;

        public a(d0 d0Var, List list) {
            this.f19416q = d0Var;
            this.f19417r = AbstractC1937u.z(list);
        }

        @Override // Z1.d0
        public boolean a(C1849q0 c1849q0) {
            return this.f19416q.a(c1849q0);
        }

        public AbstractC1937u b() {
            return this.f19417r;
        }

        @Override // Z1.d0
        public long c() {
            return this.f19416q.c();
        }

        @Override // Z1.d0
        public boolean d() {
            return this.f19416q.d();
        }

        @Override // Z1.d0
        public long h() {
            return this.f19416q.h();
        }

        @Override // Z1.d0
        public void i(long j10) {
            this.f19416q.i(j10);
        }
    }

    public C1599i(List list, List list2) {
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        AbstractC0879a.a(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(new a((d0) list.get(i10), (List) list2.get(i10)));
        }
        this.f19414q = aVarS.k();
        this.f19415r = -9223372036854775807L;
    }

    @Override // Z1.d0
    public boolean a(C1849q0 c1849q0) {
        boolean zA;
        boolean z10 = false;
        do {
            long jC = c();
            if (jC == Long.MIN_VALUE) {
                return z10;
            }
            zA = false;
            for (int i10 = 0; i10 < this.f19414q.size(); i10++) {
                long jC2 = ((a) this.f19414q.get(i10)).c();
                boolean z11 = jC2 != Long.MIN_VALUE && jC2 <= c1849q0.f25186a;
                if (jC2 == jC || z11) {
                    zA |= ((a) this.f19414q.get(i10)).a(c1849q0);
                }
            }
            z10 |= zA;
        } while (zA);
        return z10;
    }

    @Override // Z1.d0
    public long c() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f19414q.size(); i10++) {
            long jC = ((a) this.f19414q.get(i10)).c();
            if (jC != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jC);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // Z1.d0
    public boolean d() {
        for (int i10 = 0; i10 < this.f19414q.size(); i10++) {
            if (((a) this.f19414q.get(i10)).d()) {
                return true;
            }
        }
        return false;
    }

    @Override // Z1.d0
    public long h() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f19414q.size(); i10++) {
            a aVar = (a) this.f19414q.get(i10);
            long jH = aVar.h();
            if ((aVar.b().contains(1) || aVar.b().contains(2) || aVar.b().contains(4)) && jH != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jH);
            }
            if (jH != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jH);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f19415r = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f19415r;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // Z1.d0
    public void i(long j10) {
        for (int i10 = 0; i10 < this.f19414q.size(); i10++) {
            ((a) this.f19414q.get(i10)).i(j10);
        }
    }
}
