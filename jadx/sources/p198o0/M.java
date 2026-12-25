package p198o0;

import K0.d;
import K0.f;
import Ma.g;
import p156l0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f40033a = f.b(1.0f, 0.0f, 2, null);

    public static final n0 b(I i10) {
        n0 n0VarV0 = i10.v0();
        if (n0VarV0 != null) {
            return n0VarV0;
        }
        a.c("LayoutNode should be attached to an owner");
        throw new g();
    }
}
