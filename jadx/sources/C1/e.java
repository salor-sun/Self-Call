package C1;

import androidx.lifecycle.InterfaceC1801i;
import androidx.lifecycle.S;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2399a = new e();

    private e() {
    }

    public final B1.a a(V v10) {
        n.g(v10, "owner");
        return v10 instanceof InterfaceC1801i ? ((InterfaceC1801i) v10).s() : B1.a.b.f1020c;
    }

    public final T.c b(V v10) {
        n.g(v10, "owner");
        return v10 instanceof InterfaceC1801i ? ((InterfaceC1801i) v10).r() : a.f2393b;
    }

    public final String c(p125ib.d dVar) {
        n.g(dVar, "modelClass");
        String strA = f.a(dVar);
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strA;
    }

    public final S d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
