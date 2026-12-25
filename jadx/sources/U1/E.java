package U1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f17242a = new E() { // from class: U1.C
        @Override // U1.E
        public final List b(String str, boolean z10, boolean z11) {
            return N.k(str, z10, z11);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E f17243b = new E() { // from class: U1.D
        @Override // U1.E
        public final List b(String str, boolean z10, boolean z11) {
            return N.o(E.f17242a.b(str, z10, z11));
        }
    };

    List b(String str, boolean z10, boolean z11);
}
