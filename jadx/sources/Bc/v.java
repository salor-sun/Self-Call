package Bc;

import Ac.InterfaceC0652d;
import Ma.D;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements InterfaceC0652d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p364zc.w f2231q;

    public v(p364zc.w wVar) {
        this.f2231q = wVar;
    }

    @Override // Ac.InterfaceC0652d
    public Object d(Object obj, Qa.e eVar) {
        Object objC = this.f2231q.c(obj, eVar);
        return objC == Ra.b.e() ? objC : D.f10906a;
    }
}
