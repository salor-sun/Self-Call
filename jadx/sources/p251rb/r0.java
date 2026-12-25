package p251rb;

import Ma.v;
import Na.AbstractC1199u;
import Qb.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p182mc.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r0 {
    public /* synthetic */ r0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean a(f fVar);

    public final r0 b(Function1 function1) {
        n.g(function1, "transform");
        if (this instanceof A) {
            A a10 = (A) this;
            return new A(a10.c(), (j) function1.c(a10.d()));
        }
        if (!(this instanceof I)) {
            throw new Ma.n();
        }
        List<Pair> listC = ((I) this).c();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listC, 10));
        for (Pair pair : listC) {
            arrayList.add(v.a((f) pair.getFirst(), function1.c((j) pair.getSecond())));
        }
        return new I(arrayList);
    }

    private r0() {
    }
}
