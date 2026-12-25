package p023b8;

import java.util.NoSuchElementException;
import p009a8.l;

/* JADX INFO: renamed from: b8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1919b extends Y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f27181q = a.NOT_READY;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f27182r;

    /* JADX INFO: renamed from: b8.b$a */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1919b() {
    }

    private boolean d() {
        this.f27181q = a.FAILED;
        this.f27182r = a();
        if (this.f27181q == a.DONE) {
            return false;
        }
        this.f27181q = a.READY;
        return true;
    }

    protected abstract Object a();

    protected final Object b() {
        this.f27181q = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        l.o(this.f27181q != a.FAILED);
        int iOrdinal = this.f27181q.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return d();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f27181q = a.NOT_READY;
        Object objA = I.a(this.f27182r);
        this.f27182r = null;
        return objA;
    }
}
