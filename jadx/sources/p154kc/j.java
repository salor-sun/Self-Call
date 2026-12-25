package p154kc;

import Na.AbstractC1199u;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p026bb.n;
import p126ic.v0;
import p209ob.g;
import p209ob.i;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f38614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f38615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38616c;

    public j(k kVar, String... strArr) {
        n.g(kVar, "kind");
        n.g(strArr, "formatParams");
        this.f38614a = kVar;
        this.f38615b = strArr;
        String strF = b.ERROR_TYPE.f();
        String strF2 = kVar.f();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        String str = String.format(strF2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        n.f(str, "format(...)");
        String str2 = String.format(strF, Arrays.copyOf(new Object[]{str}, 1));
        n.f(str2, "format(...)");
        this.f38616c = str2;
    }

    @Override // p126ic.v0
    public List b() {
        return AbstractC1199u.l();
    }

    public final k c() {
        return this.f38614a;
    }

    public final String d(int i10) {
        return this.f38615b[i10];
    }

    @Override // p126ic.v0
    public Collection m() {
        return AbstractC1199u.l();
    }

    @Override // p126ic.v0
    public i p() {
        return g.f40790h.a();
    }

    @Override // p126ic.v0
    public v0 q(p140jc.g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override // p126ic.v0
    public InterfaceC2934h r() {
        return l.f38704a.h();
    }

    @Override // p126ic.v0
    public boolean s() {
        return false;
    }

    public String toString() {
        return this.f38616c;
    }
}
