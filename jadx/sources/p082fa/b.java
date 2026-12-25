package p082fa;

import L9.c;
import V9.a;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import java.net.URL;
import p026bb.n;
import p039ca.AbstractC1988x;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1988x {
    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(a.f17996y);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public URL e(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return new URL((String) obj);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public URL f(Dynamic dynamic, c cVar, boolean z10) {
        n.g(dynamic, "value");
        return new URL(dynamic.asString());
    }
}
