package p009a8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class a implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EnumC0287a f19954q = EnumC0287a.NOT_READY;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f19955r;

    /* JADX INFO: renamed from: a8.a$a, reason: collision with other inner class name */
    private enum EnumC0287a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected a() {
    }

    private boolean d() {
        this.f19954q = EnumC0287a.FAILED;
        this.f19955r = a();
        if (this.f19954q == EnumC0287a.DONE) {
            return false;
        }
        this.f19954q = EnumC0287a.READY;
        return true;
    }

    protected abstract Object a();

    protected final Object b() {
        this.f19954q = EnumC0287a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        l.o(this.f19954q != EnumC0287a.FAILED);
        int iOrdinal = this.f19954q.ordinal();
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
        this.f19954q = EnumC0287a.NOT_READY;
        Object objA = h.a(this.f19955r);
        this.f19955r = null;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
