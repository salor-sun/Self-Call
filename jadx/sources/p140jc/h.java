package p140jc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p126ic.S;
import p251rb.G;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f38410a = new G("KotlinTypeRefiner");

    public static final G a() {
        return f38410a;
    }

    public static final List b(g gVar, Iterable iterable) {
        n.g(gVar, "<this>");
        n.g(iterable, "types");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.a((S) it.next()));
        }
        return arrayList;
    }
}
