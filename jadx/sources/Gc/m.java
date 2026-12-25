package Gc;

import Cc.A;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
final class m extends A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f6451e;

    public m(long j10, m mVar, int i10) {
        super(j10, mVar, i10);
        this.f6451e = new AtomicReferenceArray(l.f6450f);
    }

    @Override // Cc.A
    public int r() {
        return l.f6450f;
    }

    @Override // Cc.A
    public void s(int i10, Throwable th, Qa.i iVar) {
        v().set(i10, l.f6449e);
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f2601c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.f6451e;
    }
}
