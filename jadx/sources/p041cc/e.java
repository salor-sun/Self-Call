package p041cc;

import p026bb.n;
import p126ic.AbstractC2530d0;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public class e implements g, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2931e f27939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f27940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2931e f27941c;

    public e(InterfaceC2931e interfaceC2931e, e eVar) {
        n.g(interfaceC2931e, "classDescriptor");
        this.f27939a = interfaceC2931e;
        this.f27940b = eVar == null ? this : eVar;
        this.f27941c = interfaceC2931e;
    }

    @Override // p041cc.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 getType() {
        AbstractC2530d0 abstractC2530d0R = this.f27939a.r();
        n.f(abstractC2530d0R, "getDefaultType(...)");
        return abstractC2530d0R;
    }

    public boolean equals(Object obj) {
        InterfaceC2931e interfaceC2931e = this.f27939a;
        e eVar = obj instanceof e ? (e) obj : null;
        return n.c(interfaceC2931e, eVar != null ? eVar.f27939a : null);
    }

    public int hashCode() {
        return this.f27939a.hashCode();
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }

    @Override // p041cc.h
    public final InterfaceC2931e y() {
        return this.f27939a;
    }
}
