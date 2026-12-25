package p335xb;

import Hb.h;
import Hb.x;
import Qb.f;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC3128h implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f45258c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(f fVar, Class cls) {
        super(fVar, null);
        n.g(cls, "klass");
        this.f45258c = cls;
    }

    @Override // Hb.h
    public x b() {
        return E.f45211a.a(this.f45258c);
    }
}
