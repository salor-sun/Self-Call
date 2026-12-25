package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
final class v extends AbstractC0649a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function2 f797q;

    public v(Function2 function2) {
        this.f797q = function2;
    }

    @Override // Ac.AbstractC0649a
    public Object c(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        Object objW = this.f797q.w(interfaceC0652d, eVar);
        return objW == Ra.b.e() ? objW : Ma.D.f10906a;
    }
}
