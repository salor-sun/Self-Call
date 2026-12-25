package p265sb;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Qb.b;
import Qb.c;
import Qb.f;
import Wb.C1561a;
import Wb.C1562b;
import Wb.k;
import Wb.x;
import kotlin.Pair;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.N0;
import p126ic.S;
import p209ob.i;
import p209ob.o;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f43055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f43056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f43057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f f43058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f f43059e;

    static {
        f fVarL = f.l("message");
        n.f(fVarL, "identifier(...)");
        f43055a = fVarL;
        f fVarL2 = f.l("replaceWith");
        n.f(fVarL2, "identifier(...)");
        f43056b = fVarL2;
        f fVarL3 = f.l("level");
        n.f(fVarL3, "identifier(...)");
        f43057c = fVarL3;
        f fVarL4 = f.l("expression");
        n.f(fVarL4, "identifier(...)");
        f43058d = fVarL4;
        f fVarL5 = f.l("imports");
        n.f(fVarL5, "identifier(...)");
        f43059e = fVarL5;
    }

    public static final c b(i iVar, String str, String str2, String str3, boolean z10) {
        n.g(iVar, "<this>");
        n.g(str, "message");
        n.g(str2, "replaceWith");
        n.g(str3, "level");
        l lVar = new l(iVar, o.a.f40877B, O.l(v.a(f43058d, new x(str2)), v.a(f43059e, new C1562b(AbstractC1199u.l(), new f(iVar)))), false, 8, null);
        c cVar = o.a.f40971y;
        Pair pairA = v.a(f43055a, new x(str));
        Pair pairA2 = v.a(f43056b, new C1561a(lVar));
        f fVar = f43057c;
        b bVarC = b.f13822d.c(o.a.f40875A);
        f fVarL = f.l(str3);
        n.f(fVarL, "identifier(...)");
        return new l(iVar, cVar, O.l(pairA, pairA2, v.a(fVar, new k(bVarC, fVarL))), z10);
    }

    public static /* synthetic */ c c(i iVar, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return b(iVar, str, str2, str3, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S d(i iVar, H h10) {
        n.g(h10, "module");
        AbstractC2530d0 abstractC2530d0M = h10.p().m(N0.INVARIANT, iVar.X());
        n.f(abstractC2530d0M, "getArrayType(...)");
        return abstractC2530d0M;
    }
}
