package p335xb;

import Hb.o;
import Qb.f;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC3128h implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f45264c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f fVar, Object obj) {
        super(fVar, null);
        n.g(obj, "value");
        this.f45264c = obj;
    }

    @Override // Hb.o
    public Object getValue() {
        return this.f45264c;
    }
}
