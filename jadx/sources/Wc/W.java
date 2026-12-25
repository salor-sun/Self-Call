package Wc;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W f18312a = new W();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f18313b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final V f18314c = new V(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f18315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f18316e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f18315d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f18316e = atomicReferenceArr;
    }

    private W() {
    }

    private final AtomicReference a() {
        return f18316e[(int) (Thread.currentThread().getId() & (((long) f18315d) - 1))];
    }

    public static final void b(V v10) {
        p026bb.n.g(v10, "segment");
        if (v10.f18310f != null || v10.f18311g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (v10.f18308d) {
            return;
        }
        AtomicReference atomicReferenceA = f18312a.a();
        V v11 = f18314c;
        V v12 = (V) atomicReferenceA.getAndSet(v11);
        if (v12 == v11) {
            return;
        }
        int i10 = v12 != null ? v12.f18307c : 0;
        if (i10 >= f18313b) {
            atomicReferenceA.set(v12);
            return;
        }
        v10.f18310f = v12;
        v10.f18306b = 0;
        v10.f18307c = i10 + 8192;
        atomicReferenceA.set(v10);
    }

    public static final V c() {
        AtomicReference atomicReferenceA = f18312a.a();
        V v10 = f18314c;
        V v11 = (V) atomicReferenceA.getAndSet(v10);
        if (v11 == v10) {
            return new V();
        }
        if (v11 == null) {
            atomicReferenceA.set(null);
            return new V();
        }
        atomicReferenceA.set(v11.f18310f);
        v11.f18310f = null;
        v11.f18307c = 0;
        return v11;
    }
}
