package p039ca;

import L9.c;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.types.a;
import p026bb.n;

/* JADX INFO: renamed from: ca.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1988x extends a {
    @Override // expo.modules.kotlin.types.a
    public Object d(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return obj instanceof Dynamic ? f((Dynamic) obj, cVar, z10) : e(obj, cVar, z10);
    }

    public abstract Object e(Object obj, c cVar, boolean z10);

    public abstract Object f(Dynamic dynamic, c cVar, boolean z10);
}
