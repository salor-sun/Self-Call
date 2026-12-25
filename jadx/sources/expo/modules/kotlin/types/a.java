package expo.modules.kotlin.types;

import T9.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements b {
    @Override // expo.modules.kotlin.types.b
    public Object a(Object obj, L9.c cVar, boolean z10) throws u {
        if (obj != null) {
            return d(obj, cVar, z10);
        }
        throw new u();
    }

    @Override // expo.modules.kotlin.types.b
    public boolean b() {
        return b.a.b(this);
    }

    public abstract Object d(Object obj, L9.c cVar, boolean z10);
}
