package p041cc;

import Qb.f;
import p026bb.n;
import p126ic.S;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2931e f27934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f27935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InterfaceC2931e interfaceC2931e, S s10, f fVar, g gVar) {
        super(s10, gVar);
        n.g(interfaceC2931e, "classDescriptor");
        n.g(s10, "receiverType");
        this.f27934c = interfaceC2931e;
        this.f27935d = fVar;
    }

    @Override // p041cc.f
    public f a() {
        return this.f27935d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f27934c + " }";
    }
}
