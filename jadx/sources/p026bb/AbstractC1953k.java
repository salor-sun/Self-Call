package p026bb;

import p125ib.c;
import p125ib.g;

/* JADX INFO: renamed from: bb.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1953k extends AbstractC1946d implements InterfaceC1952j, g {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f27353x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f27354y;

    public AbstractC1953k(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.f27353x = i10;
        this.f27354y = i11 >> 1;
    }

    @Override // p026bb.AbstractC1946d
    protected c D() {
        return E.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p026bb.AbstractC1946d
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public g G() {
        return (g) super.G();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1953k) {
            AbstractC1953k abstractC1953k = (AbstractC1953k) obj;
            return getName().equals(abstractC1953k.getName()) && H().equals(abstractC1953k.H()) && this.f27354y == abstractC1953k.f27354y && this.f27353x == abstractC1953k.f27353x && n.c(E(), abstractC1953k.E()) && n.c(F(), abstractC1953k.F());
        }
        if (obj instanceof g) {
            return obj.equals(o());
        }
        return false;
    }

    public int hashCode() {
        return (((F() == null ? 0 : F().hashCode() * 31) + getName().hashCode()) * 31) + H().hashCode();
    }

    @Override // p026bb.InterfaceC1952j
    public int p() {
        return this.f27353x;
    }

    public String toString() {
        c cVarO = o();
        if (cVarO != this) {
            return cVarO.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
