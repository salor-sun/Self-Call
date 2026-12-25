package p026bb;

import p125ib.c;
import p125ib.k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y extends AbstractC1946d implements k {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f27358x;

    public y(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f27358x = (i10 & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p026bb.AbstractC1946d
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public k G() {
        if (this.f27358x) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (k) super.G();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            return F().equals(yVar.F()) && getName().equals(yVar.getName()) && H().equals(yVar.H()) && n.c(E(), yVar.E());
        }
        if (obj instanceof k) {
            return obj.equals(o());
        }
        return false;
    }

    public int hashCode() {
        return (((F().hashCode() * 31) + getName().hashCode()) * 31) + H().hashCode();
    }

    @Override // p026bb.AbstractC1946d
    public c o() {
        return this.f27358x ? this : super.o();
    }

    public String toString() {
        c cVarO = o();
        if (cVarO != this) {
            return cVarO.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
