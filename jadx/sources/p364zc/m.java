package p364zc;

import Cc.A;
import Cc.w;
import Qa.i;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p336xc.a1;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f46188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f46189f;

    public m(long j10, m mVar, e eVar, int i10) {
        super(j10, mVar, i10);
        this.f46188e = eVar;
        this.f46189f = new AtomicReferenceArray(f.f46161b * 2);
    }

    private final void E(int i10, Object obj) {
        z().set(i10 * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f46189f;
    }

    public final Object A(int i10) {
        return z().get(i10 * 2);
    }

    public final Object B(int i10) {
        return z().get((i10 * 2) + 1);
    }

    public final void C(int i10, boolean z10) {
        if (z10) {
            y().b1((this.f2601c * ((long) f.f46161b)) + ((long) i10));
        }
        t();
    }

    public final Object D(int i10) {
        Object objA = A(i10);
        w(i10);
        return objA;
    }

    public final void F(int i10, Object obj) {
        z().set((i10 * 2) + 1, obj);
    }

    public final void G(int i10, Object obj) {
        E(i10, obj);
    }

    @Override // Cc.A
    public int r() {
        return f.f46161b;
    }

    @Override // Cc.A
    public void s(int i10, Throwable th, i iVar) {
        Function1 function1;
        Function1 function2;
        int i11 = f.f46161b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        Object objA = A(i10);
        while (true) {
            Object objB = B(i10);
            if ((objB instanceof a1) || (objB instanceof x)) {
                if (v(i10, objB, z10 ? f.f46169j : f.f46170k)) {
                    w(i10);
                    C(i10, !z10);
                    if (!z10 || (function1 = y().f46155r) == null) {
                        return;
                    }
                    w.a(function1, objA, iVar);
                    return;
                }
            } else {
                if (objB == f.f46169j || objB == f.f46170k) {
                    break;
                }
                if (objB != f.f46166g && objB != f.f46165f) {
                    if (objB == f.f46168i || objB == f.f46163d || objB == f.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objB).toString());
                }
            }
        }
        w(i10);
        if (!z10 || (function2 = y().f46155r) == null) {
            return;
        }
        w.a(function2, objA, iVar);
    }

    public final boolean v(int i10, Object obj, Object obj2) {
        return l.a(z(), (i10 * 2) + 1, obj, obj2);
    }

    public final void w(int i10) {
        E(i10, null);
    }

    public final Object x(int i10, Object obj) {
        return z().getAndSet((i10 * 2) + 1, obj);
    }

    public final e y() {
        e eVar = this.f46188e;
        n.d(eVar);
        return eVar;
    }
}
