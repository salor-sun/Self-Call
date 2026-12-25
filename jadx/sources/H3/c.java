package H3;

import Z3.k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6676a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6677b = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f6678a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6679b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f6680a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVar;
            synchronized (this.f6680a) {
                aVar = (a) this.f6680a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        void b(a aVar) {
            synchronized (this.f6680a) {
                try {
                    if (this.f6680a.size() < 10) {
                        this.f6680a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = (a) this.f6676a.get(str);
                if (aVarA == null) {
                    aVarA = this.f6677b.a();
                    this.f6676a.put(str, aVarA);
                }
                aVarA.f6679b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f6678a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) k.d(this.f6676a.get(str));
                int i10 = aVar.f6679b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f6679b);
                }
                int i11 = i10 - 1;
                aVar.f6679b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f6676a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f6677b.b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f6678a.unlock();
    }
}
