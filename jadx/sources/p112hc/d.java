package p112hc;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class d implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f37330b;

    public d(Lock lock) {
        n.g(lock, "lock");
        this.f37330b = lock;
    }

    protected final Lock a() {
        return this.f37330b;
    }

    @Override // p112hc.k
    public void lock() {
        this.f37330b.lock();
    }

    @Override // p112hc.k
    public void unlock() {
        this.f37330b.unlock();
    }

    public /* synthetic */ d(Lock lock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
