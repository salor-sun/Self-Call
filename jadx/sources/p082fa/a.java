package p082fa;

import L9.c;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import java.net.URI;
import p026bb.n;
import p039ca.AbstractC1988x;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC1988x {
    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17996y);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public URI e(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        URI uriCreate = URI.create((String) obj);
        n.f(uriCreate, "create(...)");
        return uriCreate;
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public URI f(Dynamic dynamic, c cVar, boolean z10) {
        n.g(dynamic, "value");
        URI uriCreate = URI.create(dynamic.asString());
        n.f(uriCreate, "create(...)");
        return uriCreate;
    }
}
