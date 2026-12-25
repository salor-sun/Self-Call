package Fb;

import kotlin.jvm.functions.Function1;
import p126ic.AbstractC2530d0;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2931e f5576q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i f5577r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC2530d0 f5578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final a f5579t;

    public h(InterfaceC2931e interfaceC2931e, i iVar, AbstractC2530d0 abstractC2530d0, a aVar) {
        this.f5576q = interfaceC2931e;
        this.f5577r = iVar;
        this.f5578s = abstractC2530d0;
        this.f5579t = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return i.k(this.f5576q, this.f5577r, this.f5578s, this.f5579t, (p140jc.g) obj);
    }
}
