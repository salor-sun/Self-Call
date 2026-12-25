package Bc;

import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import Ma.D;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends g {
    public /* synthetic */ h(InterfaceC0651c interfaceC0651c, Qa.i iVar, int i10, p364zc.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0651c, (i11 & 2) != 0 ? Qa.j.f13810q : iVar, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? p364zc.a.SUSPEND : aVar);
    }

    @Override // Bc.e
    protected e h(Qa.i iVar, int i10, p364zc.a aVar) {
        return new h(this.f2192t, iVar, i10, aVar);
    }

    @Override // Bc.e
    public InterfaceC0651c j() {
        return this.f2192t;
    }

    @Override // Bc.g
    protected Object s(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        Object objA = this.f2192t.a(interfaceC0652d, eVar);
        return objA == Ra.b.e() ? objA : D.f10906a;
    }

    public h(InterfaceC0651c interfaceC0651c, Qa.i iVar, int i10, p364zc.a aVar) {
        super(interfaceC0651c, iVar, i10, aVar);
    }
}
