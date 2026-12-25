package Ub;

import kotlin.jvm.functions.Function2;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2939m;

/* JADX INFO: loaded from: classes2.dex */
class f implements Function2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2927a f17487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC2927a f17488r;

    public f(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        this.f17487q = interfaceC2927a;
        this.f17488r = interfaceC2927a2;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object w(Object obj, Object obj2) {
        return Boolean.valueOf(g.i(this.f17487q, this.f17488r, (InterfaceC2939m) obj, (InterfaceC2939m) obj2));
    }
}
