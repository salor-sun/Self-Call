package p251rb;

import java.util.Collection;

/* JADX INFO: renamed from: rb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2928b extends InterfaceC2927a, D {

    /* JADX INFO: renamed from: rb.b$a */
    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean a() {
            return this != FAKE_OVERRIDE;
        }
    }

    void I0(Collection collection);

    InterfaceC2928b O(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, a aVar, boolean z10);

    @Override // p251rb.InterfaceC2927a, p251rb.InterfaceC2939m
    InterfaceC2928b a();

    @Override // p251rb.InterfaceC2927a
    Collection d();

    a l();
}
