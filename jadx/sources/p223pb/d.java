package p223pb;

import Na.AbstractC1199u;
import java.util.List;
import p027bc.f;
import p112hc.n;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, b bVar) {
        super(nVar, bVar);
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(bVar, "containingClass");
    }

    @Override // p027bc.f
    protected List j() {
        InterfaceC2931e interfaceC2931eM = m();
        p026bb.n.e(interfaceC2931eM, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        f fVarB1 = ((b) interfaceC2931eM).b1();
        if (p026bb.n.c(fVarB1, f.a.f41513f)) {
            return AbstractC1199u.e(e.f41507U.a((b) m(), false));
        }
        return p026bb.n.c(fVarB1, f.d.f41516f) ? AbstractC1199u.e(e.f41507U.a((b) m(), true)) : AbstractC1199u.l();
    }
}
