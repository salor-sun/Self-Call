package p039ca;

import L9.c;
import V9.a;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.jni.ExpectedType;
import p026bb.n;
import p322wc.d;

/* JADX INFO: renamed from: ca.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1987w extends AbstractC1988x {
    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(a.f17991t);
    }

    @Override // p039ca.AbstractC1988x
    public /* bridge */ /* synthetic */ Object e(Object obj, c cVar, boolean z10) {
        return p322wc.a.f(g(obj, cVar, z10));
    }

    @Override // p039ca.AbstractC1988x
    public /* bridge */ /* synthetic */ Object f(Dynamic dynamic, c cVar, boolean z10) {
        return p322wc.a.f(h(dynamic, cVar, z10));
    }

    public long g(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return p322wc.c.i(((Double) obj).doubleValue(), d.SECONDS);
    }

    public long h(Dynamic dynamic, c cVar, boolean z10) {
        n.g(dynamic, "value");
        if (dynamic.getType() == ReadableType.Number) {
            return p322wc.c.i(dynamic.asDouble(), d.SECONDS);
        }
        throw new IllegalArgumentException("Expected a number, but received " + dynamic.getType());
    }
}
