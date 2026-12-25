package Wb;

import p126ic.AbstractC2530d0;
import p251rb.H;

/* JADX INFO: renamed from: Wb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1564d extends r {
    public C1564d(byte b10) {
        super(Byte.valueOf(b10));
    }

    @Override // Wb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 a(H h10) {
        p026bb.n.g(h10, "module");
        AbstractC2530d0 abstractC2530d0U = h10.p().u();
        p026bb.n.f(abstractC2530d0U, "getByteType(...)");
        return abstractC2530d0U;
    }

    @Override // Wb.g
    public String toString() {
        return ((Number) b()).intValue() + ".toByte()";
    }
}
