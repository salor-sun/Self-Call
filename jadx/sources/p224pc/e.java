package p224pc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends AbstractC2855a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f41534q;

    protected e(c cVar) {
        n.g(cVar, "arrayMap");
        this.f41534q = cVar;
    }

    private final String p(c cVar, int i10, String str) {
        Object next;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i10 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Type: ");
        sb3.append(cVar.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        Map mapB = b().b();
        sb4.append("[");
        sb4.append('\n');
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(cVar, 10));
        int i11 = 0;
        for (Object obj : cVar) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC1199u.v();
            }
            Iterator it = mapB.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) ((Map.Entry) next).getValue()).intValue() != i11);
            sb4.append("  " + ((Map.Entry) next) + '[' + i11 + "]: " + obj);
            sb4.append('\n');
            arrayList.add(sb4);
            i11 = i12;
        }
        sb4.append("]");
        sb4.append('\n');
        sb2.append("Content: " + sb4.toString());
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // p224pc.AbstractC2855a
    protected final c a() {
        return this.f41534q;
    }

    @Override // p224pc.AbstractC2855a
    protected final void o(String str, Object obj) {
        n.g(str, "keyQualifiedName");
        n.g(obj, "value");
        int iF = b().f(str);
        int iA = this.f41534q.a();
        if (iA == 0) {
            c cVar = this.f41534q;
            if (!(cVar instanceof i)) {
                throw new IllegalStateException(p(cVar, 0, "EmptyArrayMap"));
            }
            this.f41534q = new o(obj, iF);
            return;
        }
        if (iA == 1) {
            c cVar2 = this.f41534q;
            try {
                n.e(cVar2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                o oVar = (o) cVar2;
                if (oVar.n() == iF) {
                    this.f41534q = new o(obj, iF);
                    return;
                } else {
                    d dVar = new d();
                    dVar.b(oVar.n(), oVar.o());
                    this.f41534q = dVar;
                }
            } catch (ClassCastException e10) {
                throw new IllegalStateException(p(cVar2, 1, "OneElementArrayMap"), e10);
            }
        }
        this.f41534q.b(iF, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        i iVar = i.f41547q;
        n.e(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(iVar);
    }
}
