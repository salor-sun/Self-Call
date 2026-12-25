package p195nb;

import Ab.H;
import Ab.I;
import Jb.x;
import Na.AbstractC1199u;
import Qb.b;
import Qb.c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p026bb.n;
import p026bb.z;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39913a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f39914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f39915c;

    static {
        List listO = AbstractC1199u.o(I.f508a, I.f519l, I.f520m, I.f511d, I.f513f, I.f516i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = b.f13822d;
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(aVar.c((c) it.next()));
        }
        f39914b = linkedHashSet;
        b.a aVar2 = b.f13822d;
        c cVar = I.f517j;
        n.f(cVar, "REPEATABLE_ANNOTATION");
        f39915c = aVar2.c(cVar);
    }

    private a() {
    }

    public final b a() {
        return f39915c;
    }

    public final Set b() {
        return f39914b;
    }

    public final boolean c(x xVar) {
        n.g(xVar, "klass");
        z zVar = new z();
        xVar.b(new C0533a(zVar), null);
        return zVar.f27359q;
    }

    /* JADX INFO: renamed from: nb.a$a, reason: collision with other inner class name */
    public static final class C0533a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f39916a;

        C0533a(z zVar) {
            this.f39916a = zVar;
        }

        @Override // Jb.x.c
        public x.a c(b bVar, h0 h0Var) {
            n.g(bVar, "classId");
            n.g(h0Var, "source");
            if (!n.c(bVar, H.f503a.a())) {
                return null;
            }
            this.f39916a.f27359q = true;
            return null;
        }

        @Override // Jb.x.c
        public void a() {
        }
    }
}
