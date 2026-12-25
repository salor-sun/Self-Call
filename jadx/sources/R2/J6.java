package R2;

import G1.AbstractC0879a;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
final class J6 extends D1.V {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final J6 f14439g = new J6(AbstractC1937u.F(), null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f14440h = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC1937u f14441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f14442f;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D1.A f14443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f14445c;

        public a(D1.A a10, long j10, long j11) {
            this.f14443a = a10;
            this.f14444b = j10;
            this.f14445c = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f14444b == aVar.f14444b && this.f14443a.equals(aVar.f14443a) && this.f14445c == aVar.f14445c;
        }

        public int hashCode() {
            long j10 = this.f14444b;
            int iHashCode = (((217 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f14443a.hashCode()) * 31;
            long j11 = this.f14445c;
            return iHashCode + ((int) (j11 ^ (j11 >>> 32)));
        }
    }

    private J6(AbstractC1937u abstractC1937u, a aVar) {
        this.f14441e = abstractC1937u;
        this.f14442f = aVar;
    }

    public static J6 F(List list) {
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            S2.n.h hVar = (S2.n.h) list.get(i10);
            aVar.a(new a(AbstractC1412t.x(hVar), hVar.d(), -9223372036854775807L));
        }
        return new J6(aVar.k(), null);
    }

    private a I(int i10) {
        a aVar;
        return (i10 != this.f14441e.size() || (aVar = this.f14442f) == null) ? (a) this.f14441e.get(i10) : aVar;
    }

    public J6 A(D1.A a10, long j10) {
        return new J6(this.f14441e, new a(a10, -1L, j10));
    }

    public J6 B(int i10, int i11, int i12) {
        ArrayList arrayList = new ArrayList(this.f14441e);
        G1.Y.T0(arrayList, i10, i11, i12);
        return new J6(AbstractC1937u.z(arrayList), this.f14442f);
    }

    public J6 C(int i10, D1.A a10, long j10) {
        AbstractC0879a.a(i10 < this.f14441e.size() || (i10 == this.f14441e.size() && this.f14442f != null));
        if (i10 == this.f14441e.size()) {
            return new J6(this.f14441e, new a(a10, -1L, j10));
        }
        long j11 = ((a) this.f14441e.get(i10)).f14444b;
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        aVar.j(this.f14441e.subList(0, i10));
        aVar.a(new a(a10, j11, j10));
        AbstractC1937u abstractC1937u = this.f14441e;
        aVar.j(abstractC1937u.subList(i10 + 1, abstractC1937u.size()));
        return new J6(aVar.k(), this.f14442f);
    }

    public J6 D(int i10, List list) {
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        aVar.j(this.f14441e.subList(0, i10));
        for (int i11 = 0; i11 < list.size(); i11++) {
            aVar.a(new a((D1.A) list.get(i11), -1L, -9223372036854775807L));
        }
        AbstractC1937u abstractC1937u = this.f14441e;
        aVar.j(abstractC1937u.subList(i10, abstractC1937u.size()));
        return new J6(aVar.k(), this.f14442f);
    }

    public J6 E(int i10, int i11) {
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        aVar.j(this.f14441e.subList(0, i10));
        AbstractC1937u abstractC1937u = this.f14441e;
        aVar.j(abstractC1937u.subList(i11, abstractC1937u.size()));
        return new J6(aVar.k(), this.f14442f);
    }

    public D1.A G(int i10) {
        if (i10 >= t()) {
            return null;
        }
        return I(i10).f14443a;
    }

    public long H(int i10) {
        if (i10 < 0 || i10 >= this.f14441e.size()) {
            return -1L;
        }
        return ((a) this.f14441e.get(i10)).f14444b;
    }

    @Override // D1.V
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J6)) {
            return false;
        }
        J6 j10 = (J6) obj;
        return Objects.equals(this.f14441e, j10.f14441e) && Objects.equals(this.f14442f, j10.f14442f);
    }

    @Override // D1.V
    public int f(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // D1.V
    public int hashCode() {
        return Objects.hash(this.f14441e, this.f14442f);
    }

    @Override // D1.V
    public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
        a aVarI = I(i10);
        bVar.t(Long.valueOf(aVarI.f14444b), null, i10, G1.Y.U0(aVarI.f14445c), 0L);
        return bVar;
    }

    @Override // D1.V
    public int m() {
        return t();
    }

    @Override // D1.V
    public Object q(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // D1.V
    public D1.V.d s(int i10, D1.V.d dVar, long j10) {
        a aVarI = I(i10);
        dVar.h(f14440h, aVarI.f14443a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, G1.Y.U0(aVarI.f14445c), i10, i10, 0L);
        return dVar;
    }

    @Override // D1.V
    public int t() {
        return this.f14441e.size() + (this.f14442f == null ? 0 : 1);
    }

    public boolean x(D1.A a10) {
        a aVar = this.f14442f;
        if (aVar != null && a10.equals(aVar.f14443a)) {
            return true;
        }
        for (int i10 = 0; i10 < this.f14441e.size(); i10++) {
            if (a10.equals(((a) this.f14441e.get(i10)).f14443a)) {
                return true;
            }
        }
        return false;
    }

    public J6 y() {
        return new J6(this.f14441e, this.f14442f);
    }

    public J6 z() {
        return new J6(this.f14441e, null);
    }
}
