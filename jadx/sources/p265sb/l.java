package p265sb;

import Ma.j;
import Ma.m;
import Qb.c;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p209ob.i;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f43065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f43066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f43067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f43068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f43069e;

    public l(i iVar, c cVar, Map map, boolean z10) {
        n.g(iVar, "builtIns");
        n.g(cVar, "fqName");
        n.g(map, "allValueArguments");
        this.f43065a = iVar;
        this.f43066b = cVar;
        this.f43067c = map;
        this.f43068d = z10;
        this.f43069e = j.a(m.PUBLICATION, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 d(l lVar) {
        return lVar.f43065a.p(lVar.f()).r();
    }

    @Override // p265sb.c
    public Map a() {
        return this.f43067c;
    }

    @Override // p265sb.c
    public c f() {
        return this.f43066b;
    }

    @Override // p265sb.c
    public S getType() {
        Object value = this.f43069e.getValue();
        n.f(value, "getValue(...)");
        return (S) value;
    }

    @Override // p265sb.c
    public h0 m() {
        h0 h0Var = h0.f42540a;
        n.f(h0Var, "NO_SOURCE");
        return h0Var;
    }

    public /* synthetic */ l(i iVar, c cVar, Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, cVar, map, (i10 & 8) != 0 ? false : z10);
    }
}
