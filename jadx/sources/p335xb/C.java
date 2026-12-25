package p335xb;

import Hb.v;
import Na.AbstractC1199u;
import Zb.e;
import java.util.Collection;
import p026bb.n;
import p209ob.l;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends E implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f45207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f45208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45209d;

    public C(Class cls) {
        n.g(cls, "reflectType");
        this.f45207b = cls;
        this.f45208c = AbstractC1199u.l();
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return this.f45209d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p335xb.E
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Class U() {
        return this.f45207b;
    }

    @Override // Hb.InterfaceC0916d
    public Collection getAnnotations() {
        return this.f45208c;
    }

    @Override // Hb.v
    public l getType() {
        if (n.c(U(), Void.TYPE)) {
            return null;
        }
        return e.f(U().getName()).l();
    }
}
