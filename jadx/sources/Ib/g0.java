package Ib;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f7674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f7675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f7677d;

    public g0(r0 r0Var, List list, String str) {
        p026bb.n.g(list, "parametersInfo");
        this.f7674a = r0Var;
        this.f7675b = list;
        this.f7676c = str;
        g0 g0Var = null;
        if (str != null) {
            r0 r0VarA = r0Var != null ? r0Var.a() : null;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r0 r0Var2 = (r0) it.next();
                arrayList.add(r0Var2 != null ? r0Var2.a() : null);
            }
            g0Var = new g0(r0VarA, arrayList, null);
        }
        this.f7677d = g0Var;
    }

    public final String a() {
        return this.f7676c;
    }

    public final List b() {
        return this.f7675b;
    }

    public final r0 c() {
        return this.f7674a;
    }

    public final g0 d() {
        return this.f7677d;
    }
}
