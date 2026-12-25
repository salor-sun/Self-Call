package Db;

import Eb.c0;
import Hb.y;
import Hb.z;
import java.util.Map;
import p251rb.InterfaceC2939m;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f3787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2939m f3788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f3790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p112hc.h f3791e;

    public m(k kVar, InterfaceC2939m interfaceC2939m, z zVar, int i10) {
        p026bb.n.g(kVar, "c");
        p026bb.n.g(interfaceC2939m, "containingDeclaration");
        p026bb.n.g(zVar, "typeParameterOwner");
        this.f3787a = kVar;
        this.f3788b = interfaceC2939m;
        this.f3789c = i10;
        this.f3790d = p266sc.a.d(zVar.getTypeParameters());
        this.f3791e = kVar.e().e(new l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 c(m mVar, y yVar) {
        p026bb.n.g(yVar, "typeParameter");
        Integer num = (Integer) mVar.f3790d.get(yVar);
        if (num == null) {
            return null;
        }
        return new c0(c.k(c.c(mVar.f3787a, mVar), mVar.f3788b.getAnnotations()), yVar, mVar.f3789c + num.intValue(), mVar.f3788b);
    }

    @Override // Db.p
    public m0 a(y yVar) {
        p026bb.n.g(yVar, "javaTypeParameter");
        c0 c0Var = (c0) this.f3791e.c(yVar);
        return c0Var != null ? c0Var : this.f3787a.f().a(yVar);
    }
}
