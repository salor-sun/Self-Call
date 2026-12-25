package J3;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z3.h f7838a;

    class a extends Z3.h {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Z3.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f7840d = Z3.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f7843c;

        private b() {
        }

        static b a(Object obj, int i10, int i11) {
            b bVar;
            Queue queue = f7840d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i10, i11);
            return bVar;
        }

        private void b(Object obj, int i10, int i11) {
            this.f7843c = obj;
            this.f7842b = i10;
            this.f7841a = i11;
        }

        public void c() {
            Queue queue = f7840d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f7842b == bVar.f7842b && this.f7841a == bVar.f7841a && this.f7843c.equals(bVar.f7843c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f7841a * 31) + this.f7842b) * 31) + this.f7843c.hashCode();
        }
    }

    public m(long j10) {
        this.f7838a = new a(j10);
    }

    public Object a(Object obj, int i10, int i11) {
        b bVarA = b.a(obj, i10, i11);
        Object objG = this.f7838a.g(bVarA);
        bVarA.c();
        return objG;
    }

    public void b(Object obj, int i10, int i11, Object obj2) {
        this.f7838a.k(b.a(obj, i10, i11), obj2);
    }
}
