package p335xb;

import Hb.m;
import Qb.b;
import Qb.f;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends AbstractC3128h implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Enum f45262c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f fVar, Enum r10) {
        super(fVar, null);
        n.g(r10, "value");
        this.f45262c = r10;
    }

    @Override // Hb.m
    public b d() {
        Class<?> enclosingClass = this.f45262c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        n.d(enclosingClass);
        return AbstractC3126f.e(enclosingClass);
    }

    @Override // Hb.m
    public f e() {
        return f.l(this.f45262c.name());
    }
}
