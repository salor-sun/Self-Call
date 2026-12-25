package p039ca;

import L9.c;
import V9.a;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import p026bb.E;
import p026bb.n;
import p038c9.b;

/* JADX INFO: loaded from: classes2.dex */
public final class W extends AbstractC1988x {
    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(a.f17975C);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b e(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return new p038c9.a(((ReadableMap) obj).toHashMap());
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b f(Dynamic dynamic, c cVar, boolean z10) throws DynamicCastException {
        n.g(dynamic, "value");
        ReadableMap readableMapAsMap = dynamic.asMap();
        if (readableMapAsMap != null) {
            return new p038c9.a(readableMapAsMap.toHashMap());
        }
        throw new DynamicCastException(E.b(ReadableMap.class));
    }
}
