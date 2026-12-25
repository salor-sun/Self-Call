package p335xb;

import Hb.e;
import Qb.f;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends AbstractC3128h implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f45244c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f fVar, Object[] objArr) {
        super(fVar, null);
        n.g(objArr, "values");
        this.f45244c = objArr;
    }

    @Override // Hb.e
    public List c() {
        Object[] objArr = this.f45244c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            AbstractC3128h.a aVar = AbstractC3128h.f45241b;
            n.d(obj);
            arrayList.add(aVar.a(obj, null));
        }
        return arrayList;
    }
}
