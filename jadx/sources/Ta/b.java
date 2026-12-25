package Ta;

import Na.AbstractC1183d;
import Na.AbstractC1193n;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class b extends AbstractC1183d implements EnumEntries, Serializable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Enum[] f16835r;

    public b(Enum[] enumArr) {
        n.g(enumArr, "entries");
        this.f16835r = enumArr;
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f16835r.length;
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return o((Enum) obj);
        }
        return false;
    }

    @Override // Na.AbstractC1183d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return q((Enum) obj);
        }
        return -1;
    }

    @Override // Na.AbstractC1183d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return r((Enum) obj);
        }
        return -1;
    }

    public boolean o(Enum r10) {
        n.g(r10, "element");
        return ((Enum) AbstractC1193n.a0(this.f16835r, r10.ordinal())) == r10;
    }

    @Override // Na.AbstractC1183d, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Enum get(int i10) {
        AbstractC1183d.f11663q.b(i10, this.f16835r.length);
        return this.f16835r[i10];
    }

    public int q(Enum r10) {
        n.g(r10, "element");
        int iOrdinal = r10.ordinal();
        if (((Enum) AbstractC1193n.a0(this.f16835r, iOrdinal)) == r10) {
            return iOrdinal;
        }
        return -1;
    }

    public int r(Enum r10) {
        n.g(r10, "element");
        return q(r10);
    }
}
