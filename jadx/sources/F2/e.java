package F2;

import E2.j;
import E2.k;
import E2.o;
import E2.p;
import G1.AbstractC0879a;
import G1.Y;
import K1.g;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
abstract class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f5158a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f5159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f5160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f5161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f5163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f5164g;

    private static final class b extends o implements Comparable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private long f5165A;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (o() != bVar.o()) {
                return o() ? 1 : -1;
            }
            long j10 = this.f8133v - bVar.f8133v;
            if (j10 == 0) {
                j10 = this.f5165A - bVar.f5165A;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends p {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private g.a f5166w;

        public c(g.a aVar) {
            this.f5166w = aVar;
        }

        @Override // K1.g
        public final void x() {
            this.f5166w.a(this);
        }
    }

    public e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f5158a.add(new b());
        }
        this.f5159b = new ArrayDeque();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f5159b.add(new c(new g.a() { // from class: F2.d
                @Override // K1.g.a
                public final void a(g gVar) {
                    this.f5157a.q((e.c) gVar);
                }
            }));
        }
        this.f5160c = new ArrayDeque();
        this.f5164g = -9223372036854775807L;
    }

    private void p(b bVar) {
        bVar.l();
        this.f5158a.add(bVar);
    }

    @Override // E2.k
    public void c(long j10) {
        this.f5162e = j10;
    }

    @Override // K1.d
    public final void f(long j10) {
        this.f5164g = j10;
    }

    @Override // K1.d
    public void flush() {
        this.f5163f = 0L;
        this.f5162e = 0L;
        while (!this.f5160c.isEmpty()) {
            p((b) Y.l((b) this.f5160c.poll()));
        }
        b bVar = this.f5161d;
        if (bVar != null) {
            p(bVar);
            this.f5161d = null;
        }
    }

    protected abstract j h();

    protected abstract void i(o oVar);

    @Override // K1.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public o g() {
        AbstractC0879a.g(this.f5161d == null);
        if (this.f5158a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f5158a.pollFirst();
        this.f5161d = bVar;
        return bVar;
    }

    @Override // K1.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p b() {
        if (this.f5159b.isEmpty()) {
            return null;
        }
        while (!this.f5160c.isEmpty() && ((b) Y.l((b) this.f5160c.peek())).f8133v <= this.f5162e) {
            b bVar = (b) Y.l((b) this.f5160c.poll());
            if (bVar.o()) {
                p pVar = (p) Y.l((p) this.f5159b.pollFirst());
                pVar.j(4);
                p(bVar);
                return pVar;
            }
            i(bVar);
            if (n()) {
                j jVarH = h();
                p pVar2 = (p) Y.l((p) this.f5159b.pollFirst());
                pVar2.y(bVar.f8133v, jVarH, Long.MAX_VALUE);
                p(bVar);
                return pVar2;
            }
            p(bVar);
        }
        return null;
    }

    protected final p l() {
        return (p) this.f5159b.pollFirst();
    }

    protected final long m() {
        return this.f5162e;
    }

    protected abstract boolean n();

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // K1.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void d(o oVar) {
        AbstractC0879a.a(oVar == this.f5161d);
        b bVar = (b) oVar;
        if (bVar.o()) {
            long j10 = this.f5163f;
            this.f5163f = 1 + j10;
            bVar.f5165A = j10;
            this.f5160c.add(bVar);
        } else {
            long j11 = bVar.f8133v;
            if (j11 != Long.MIN_VALUE) {
                long j12 = this.f5164g;
                if (j12 == -9223372036854775807L || j11 >= j12) {
                    long j13 = this.f5163f;
                    this.f5163f = 1 + j13;
                    bVar.f5165A = j13;
                    this.f5160c.add(bVar);
                } else {
                    p(bVar);
                }
            } else {
                long j14 = this.f5163f;
                this.f5163f = 1 + j14;
                bVar.f5165A = j14;
                this.f5160c.add(bVar);
            }
        }
        this.f5161d = null;
    }

    protected void q(p pVar) {
        pVar.l();
        this.f5159b.add(pVar);
    }

    @Override // K1.d
    public void a() {
    }
}
