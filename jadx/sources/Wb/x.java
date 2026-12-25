package Wb;

import p126ic.AbstractC2530d0;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String str) {
        super(str);
        p026bb.n.g(str, "value");
    }

    @Override // Wb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 a(H h10) {
        p026bb.n.g(h10, "module");
        AbstractC2530d0 abstractC2530d0X = h10.p().X();
        p026bb.n.f(abstractC2530d0X, "getStringType(...)");
        return abstractC2530d0X;
    }

    @Override // Wb.g
    public String toString() {
        return '\"' + ((String) b()) + '\"';
    }
}
