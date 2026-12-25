package H1;

import G1.AbstractC0879a;
import G1.H;
import G1.Y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f6656b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f6657c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityQueue f6658d = new PriorityQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6659e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f6660f;

    private static final class a implements Comparable {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public long f6662r = -9223372036854775807L;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final List f6661q = new ArrayList();

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f6662r, aVar.f6662r);
        }

        public void f(long j10, H h10) {
            AbstractC0879a.a(j10 != -9223372036854775807L);
            AbstractC0879a.g(this.f6661q.isEmpty());
            this.f6662r = j10;
            this.f6661q.add(h10);
        }
    }

    public interface b {
        void a(long j10, H h10);
    }

    public k(b bVar) {
        this.f6655a = bVar;
    }

    private H c(H h10) {
        H h11 = this.f6656b.isEmpty() ? new H() : (H) this.f6656b.pop();
        h11.X(h10.a());
        System.arraycopy(h10.f(), h10.g(), h11.f(), 0, h11.a());
        return h11;
    }

    private void e(int i10) {
        while (this.f6658d.size() > i10) {
            a aVar = (a) Y.l((a) this.f6658d.poll());
            for (int i11 = 0; i11 < aVar.f6661q.size(); i11++) {
                this.f6655a.a(aVar.f6662r, (H) aVar.f6661q.get(i11));
                this.f6656b.push((H) aVar.f6661q.get(i11));
            }
            aVar.f6661q.clear();
            a aVar2 = this.f6660f;
            if (aVar2 != null && aVar2.f6662r == aVar.f6662r) {
                this.f6660f = null;
            }
            this.f6657c.push(aVar);
        }
    }

    public void a(long j10, H h10) {
        int i10 = this.f6659e;
        if (i10 == 0 || (i10 != -1 && this.f6658d.size() >= this.f6659e && j10 < ((a) Y.l((a) this.f6658d.peek())).f6662r)) {
            this.f6655a.a(j10, h10);
            return;
        }
        H hC = c(h10);
        a aVar = this.f6660f;
        if (aVar != null && j10 == aVar.f6662r) {
            aVar.f6661q.add(hC);
            return;
        }
        a aVar2 = this.f6657c.isEmpty() ? new a() : (a) this.f6657c.pop();
        aVar2.f(j10, hC);
        this.f6658d.add(aVar2);
        this.f6660f = aVar2;
        int i11 = this.f6659e;
        if (i11 != -1) {
            e(i11);
        }
    }

    public void b() {
        this.f6658d.clear();
    }

    public void d() {
        e(0);
    }

    public int f() {
        return this.f6659e;
    }

    public void g(int i10) {
        AbstractC0879a.g(i10 >= 0);
        this.f6659e = i10;
        e(i10);
    }
}
