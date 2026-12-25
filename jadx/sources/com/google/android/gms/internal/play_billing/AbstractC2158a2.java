package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2158a2 extends AbstractC2240p1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2170c2 f31656q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected AbstractC2170c2 f31657r;

    protected AbstractC2158a2(AbstractC2170c2 abstractC2170c2) {
        this.f31656q = abstractC2170c2;
        if (abstractC2170c2.k()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f31657r = abstractC2170c2.u();
    }

    private static void g(Object obj, Object obj2) {
        H2.a().b(obj.getClass()).f(obj, obj2);
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final AbstractC2158a2 clone() {
        AbstractC2158a2 abstractC2158a2 = (AbstractC2158a2) this.f31656q.o(5, null, null);
        abstractC2158a2.f31657r = z();
        return abstractC2158a2;
    }

    public final AbstractC2158a2 i(AbstractC2170c2 abstractC2170c2) {
        AbstractC2170c2 abstractC2170c3 = this.f31656q;
        if (!abstractC2170c3.getClass().isInstance(abstractC2170c2)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (!abstractC2170c3.equals(abstractC2170c2)) {
            if (!this.f31657r.k()) {
                m();
            }
            g(this.f31657r, abstractC2170c2);
        }
        return this;
    }

    public final AbstractC2170c2 j() {
        AbstractC2170c2 abstractC2170c2Z = z();
        if (abstractC2170c2Z.q()) {
            return abstractC2170c2Z;
        }
        throw new Y2(abstractC2170c2Z);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2290z2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC2170c2 z() {
        if (!this.f31657r.k()) {
            return this.f31657r;
        }
        this.f31657r.B();
        return this.f31657r;
    }

    protected final void l() {
        if (this.f31657r.k()) {
            return;
        }
        m();
    }

    protected void m() {
        AbstractC2170c2 abstractC2170c2U = this.f31656q.u();
        g(abstractC2170c2U, this.f31657r);
        this.f31657r = abstractC2170c2U;
    }
}
