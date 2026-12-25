package Wb;

import java.util.Arrays;
import p126ic.AbstractC2530d0;
import p251rb.H;

/* JADX INFO: renamed from: Wb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1565e extends r {
    public C1565e(char c10) {
        super(Character.valueOf(c10));
    }

    private final String c(char c10) {
        switch (c10) {
            case '\b':
                return "\\b";
            case '\t':
                return "\\t";
            case '\n':
                return "\\n";
            case 11:
            default:
                return e(c10) ? String.valueOf(c10) : "?";
            case '\f':
                return "\\f";
            case '\r':
                return "\\r";
        }
    }

    private final boolean e(char c10) {
        byte type = (byte) Character.getType(c10);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // Wb.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 a(H h10) {
        p026bb.n.g(h10, "module");
        AbstractC2530d0 abstractC2530d0V = h10.p().v();
        p026bb.n.f(abstractC2530d0V, "getCharType(...)");
        return abstractC2530d0V;
    }

    @Override // Wb.g
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(((Character) b()).charValue()), c(((Character) b()).charValue())}, 2));
        p026bb.n.f(str, "format(...)");
        return str;
    }
}
