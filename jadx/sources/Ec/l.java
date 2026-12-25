package Ec;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p026bb.D;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f4835b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f4836c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f4837d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f4838e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f4839a = new AtomicReferenceArray(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final h b(h hVar) {
        if (e() == 127) {
            return hVar;
        }
        if (hVar.f4826r) {
            f4838e.incrementAndGet(this);
        }
        int i10 = f4836c.get(this) & 127;
        while (this.f4839a.get(i10) != null) {
            Thread.yield();
        }
        this.f4839a.lazySet(i10, hVar);
        f4836c.incrementAndGet(this);
        return null;
    }

    private final void c(h hVar) {
        if (hVar == null || !hVar.f4826r) {
            return;
        }
        f4838e.decrementAndGet(this);
    }

    private final int e() {
        return f4836c.get(this) - f4837d.get(this);
    }

    private final h m() {
        h hVar;
        while (true) {
            int i10 = f4837d.get(this);
            if (i10 - f4836c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f4837d.compareAndSet(this, i10, i10 + 1) && (hVar = (h) this.f4839a.getAndSet(i11, null)) != null) {
                c(hVar);
                return hVar;
            }
        }
    }

    private final boolean n(d dVar) {
        h hVarM = m();
        if (hVarM == null) {
            return false;
        }
        dVar.a(hVarM);
        return true;
    }

    private final h o(boolean z10) {
        h hVar;
        do {
            hVar = (h) f4835b.get(this);
            if (hVar == null || hVar.f4826r != z10) {
                int i10 = f4837d.get(this);
                int i11 = f4836c.get(this);
                while (i10 != i11) {
                    if (z10 && f4838e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    h hVarQ = q(i11, z10);
                    if (hVarQ != null) {
                        return hVarQ;
                    }
                }
                return null;
            }
        } while (!androidx.concurrent.futures.b.a(f4835b, this, hVar, null));
        return hVar;
    }

    private final h p(int i10) {
        int i11 = f4837d.get(this);
        int i12 = f4836c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f4838e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            h hVarQ = q(i11, z10);
            if (hVarQ != null) {
                return hVarQ;
            }
            i11 = i13;
        }
        return null;
    }

    private final h q(int i10, boolean z10) {
        int i11 = i10 & 127;
        h hVar = (h) this.f4839a.get(i11);
        if (hVar == null || hVar.f4826r != z10 || !p364zc.l.a(this.f4839a, i11, hVar, null)) {
            return null;
        }
        if (z10) {
            f4838e.decrementAndGet(this);
        }
        return hVar;
    }

    private final long s(int i10, D d10) {
        h hVar;
        do {
            hVar = (h) f4835b.get(this);
            if (hVar == null) {
                return -2L;
            }
            if (((hVar.f4826r ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jA = j.f4833f.a() - hVar.f4825q;
            long j10 = j.f4829b;
            if (jA < j10) {
                return j10 - jA;
            }
        } while (!androidx.concurrent.futures.b.a(f4835b, this, hVar, null));
        d10.f27317q = hVar;
        return -1L;
    }

    public final h a(h hVar, boolean z10) {
        if (z10) {
            return b(hVar);
        }
        h hVar2 = (h) f4835b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int i() {
        return f4835b.get(this) != null ? e() + 1 : e();
    }

    public final void j(d dVar) {
        h hVar = (h) f4835b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (n(dVar)) {
        }
    }

    public final h k() {
        h hVar = (h) f4835b.getAndSet(this, null);
        return hVar == null ? m() : hVar;
    }

    public final h l() {
        return o(true);
    }

    public final long r(int i10, D d10) {
        h hVarM = i10 == 3 ? m() : p(i10);
        if (hVarM == null) {
            return s(i10, d10);
        }
        d10.f27317q = hVarM;
        return -1L;
    }
}
