package Wc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Wc.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1581p extends AbstractC1580o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC1580o f18390e;

    public AbstractC1581p(AbstractC1580o abstractC1580o) {
        p026bb.n.g(abstractC1580o, "delegate");
        this.f18390e = abstractC1580o;
    }

    @Override // Wc.AbstractC1580o
    public Y b(Q q10, boolean z10) {
        p026bb.n.g(q10, "file");
        return this.f18390e.b(r(q10, "appendingSink", "file"), z10);
    }

    @Override // Wc.AbstractC1580o
    public void c(Q q10, Q q11) {
        p026bb.n.g(q10, "source");
        p026bb.n.g(q11, "target");
        this.f18390e.c(r(q10, "atomicMove", "source"), r(q11, "atomicMove", "target"));
    }

    @Override // Wc.AbstractC1580o
    public void g(Q q10, boolean z10) {
        p026bb.n.g(q10, "dir");
        this.f18390e.g(r(q10, "createDirectory", "dir"), z10);
    }

    @Override // Wc.AbstractC1580o
    public void i(Q q10, boolean z10) {
        p026bb.n.g(q10, "path");
        this.f18390e.i(r(q10, "delete", "path"), z10);
    }

    @Override // Wc.AbstractC1580o
    public List k(Q q10) {
        p026bb.n.g(q10, "dir");
        List listK = this.f18390e.k(r(q10, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(s((Q) it.next(), "list"));
        }
        AbstractC1199u.z(arrayList);
        return arrayList;
    }

    @Override // Wc.AbstractC1580o
    public C1579n m(Q q10) {
        p026bb.n.g(q10, "path");
        C1579n c1579nM = this.f18390e.m(r(q10, "metadataOrNull", "path"));
        if (c1579nM == null) {
            return null;
        }
        return c1579nM.e() == null ? c1579nM : C1579n.b(c1579nM, false, false, s(c1579nM.e(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // Wc.AbstractC1580o
    public AbstractC1578m n(Q q10) {
        p026bb.n.g(q10, "file");
        return this.f18390e.n(r(q10, "openReadOnly", "file"));
    }

    @Override // Wc.AbstractC1580o
    public Y p(Q q10, boolean z10) {
        p026bb.n.g(q10, "file");
        return this.f18390e.p(r(q10, "sink", "file"), z10);
    }

    @Override // Wc.AbstractC1580o
    public a0 q(Q q10) {
        p026bb.n.g(q10, "file");
        return this.f18390e.q(r(q10, "source", "file"));
    }

    public Q r(Q q10, String str, String str2) {
        p026bb.n.g(q10, "path");
        p026bb.n.g(str, "functionName");
        p026bb.n.g(str2, "parameterName");
        return q10;
    }

    public Q s(Q q10, String str) {
        p026bb.n.g(q10, "path");
        p026bb.n.g(str, "functionName");
        return q10;
    }

    public String toString() {
        return p026bb.E.b(getClass()).A() + '(' + this.f18390e + ')';
    }
}
