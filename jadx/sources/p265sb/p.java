package p265sb;

import Qb.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h f43073q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f43074r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Function1 f43075s;

    public p(h hVar, boolean z10, Function1 function1) {
        n.g(hVar, "delegate");
        n.g(function1, "fqNameFilter");
        this.f43073q = hVar;
        this.f43074r = z10;
        this.f43075s = function1;
    }

    private final boolean a(c cVar) {
        c cVarF = cVar.f();
        return cVarF != null && ((Boolean) this.f43075s.c(cVarF)).booleanValue();
    }

    @Override // p265sb.h
    public c h(c cVar) {
        n.g(cVar, "fqName");
        if (((Boolean) this.f43075s.c(cVar)).booleanValue()) {
            return this.f43073q.h(cVar);
        }
        return null;
    }

    @Override // p265sb.h
    public boolean isEmpty() {
        boolean z10;
        h hVar = this.f43073q;
        if (!(hVar instanceof Collection) || !((Collection) hVar).isEmpty()) {
            Iterator it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (a((c) it.next())) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (this.f43074r) {
            return !z10;
        }
        return z10;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        h hVar = this.f43073q;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hVar) {
            if (a((c) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // p265sb.h
    public boolean k(c cVar) {
        n.g(cVar, "fqName");
        if (((Boolean) this.f43075s.c(cVar)).booleanValue()) {
            return this.f43073q.k(cVar);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(h hVar, Function1 function1) {
        this(hVar, false, function1);
        n.g(hVar, "delegate");
        n.g(function1, "fqNameFilter");
    }
}
