package p126ic;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p224pc.c;
import p224pc.e;
import p224pc.z;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends e implements Iterable, p040cb.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f37907r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final r0 f37908s = new r0(AbstractC1199u.l());

    public static final class a extends z {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p224pc.z
        public int c(ConcurrentHashMap concurrentHashMap, String str, Function1 function1) {
            int iIntValue;
            n.g(concurrentHashMap, "<this>");
            n.g(str, "key");
            n.g(function1, "compute");
            Integer num = (Integer) concurrentHashMap.get(str);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(str);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objC = function1.c(str);
                        concurrentHashMap.putIfAbsent(str, Integer.valueOf(((Number) objC).intValue()));
                        iIntValue = ((Number) objC).intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        public final r0 j(List list) {
            n.g(list, "attributes");
            return list.isEmpty() ? k() : new r0(list, null);
        }

        public final r0 k() {
            return r0.f37908s;
        }

        private a() {
        }
    }

    public /* synthetic */ r0(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @Override // p224pc.AbstractC2855a
    protected z b() {
        return f37907r;
    }

    public final r0 r(r0 r0Var) {
        p0 p0VarA;
        n.g(r0Var, "other");
        if (isEmpty() && r0Var.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f37907r.h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            p0 p0Var = (p0) a().get(iIntValue);
            p0 p0Var2 = (p0) r0Var.a().get(iIntValue);
            if (p0Var == null) {
                p0VarA = p0Var2 != null ? p0Var2.a(p0Var) : null;
            } else {
                p0VarA = p0Var.a(p0Var2);
            }
            p266sc.a.a(arrayList, p0VarA);
        }
        return f37907r.j(arrayList);
    }

    public final boolean s(p0 p0Var) {
        n.g(p0Var, "attribute");
        return a().get(f37907r.e(p0Var.b())) != null;
    }

    public final r0 x(r0 r0Var) {
        p0 p0VarC;
        n.g(r0Var, "other");
        if (isEmpty() && r0Var.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f37907r.h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            p0 p0Var = (p0) a().get(iIntValue);
            p0 p0Var2 = (p0) r0Var.a().get(iIntValue);
            if (p0Var == null) {
                p0VarC = p0Var2 != null ? p0Var2.c(p0Var) : null;
            } else {
                p0VarC = p0Var.c(p0Var2);
            }
            p266sc.a.a(arrayList, p0VarC);
        }
        return f37907r.j(arrayList);
    }

    public final r0 y(p0 p0Var) {
        n.g(p0Var, "attribute");
        if (s(p0Var)) {
            return this;
        }
        if (isEmpty()) {
            return new r0(p0Var);
        }
        return f37907r.j(AbstractC1199u.G0(AbstractC1199u.U0(this), p0Var));
    }

    public final r0 z(p0 p0Var) {
        n.g(p0Var, "attribute");
        if (!isEmpty()) {
            c cVarA = a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : cVarA) {
                if (!n.c((p0) obj, p0Var)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != a().a()) {
                return f37907r.j(arrayList);
            }
        }
        return this;
    }

    private r0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p0 p0Var = (p0) it.next();
            n(p0Var.b(), p0Var);
        }
    }

    private r0(p0 p0Var) {
        this(AbstractC1199u.e(p0Var));
    }
}
