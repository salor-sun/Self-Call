package androidx.core.view;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class W implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function1 f23398q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f23399r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Iterator f23400s;

    public W(Iterator it, Function1 function1) {
        this.f23398q = function1;
        this.f23400s = it;
    }

    private final void a(Object obj) {
        Iterator it = (Iterator) this.f23398q.c(obj);
        if (it != null && it.hasNext()) {
            this.f23399r.add(this.f23400s);
            this.f23400s = it;
        } else {
            while (!this.f23400s.hasNext() && !this.f23399r.isEmpty()) {
                this.f23400s = (Iterator) AbstractC1199u.v0(this.f23399r);
                AbstractC1199u.K(this.f23399r);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f23400s.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.f23400s.next();
        a(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
