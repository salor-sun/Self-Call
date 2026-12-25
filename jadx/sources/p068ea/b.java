package p068ea;

import L9.c;
import V9.a;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import java.nio.file.Path;
import java.nio.file.Paths;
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
    public Path e(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        Path path = Paths.get((String) obj, new String[0]);
        n.f(path, "get(...)");
        return path;
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Path f(Dynamic dynamic, c cVar, boolean z10) {
        n.g(dynamic, "value");
        Path path = Paths.get(dynamic.asString(), new String[0]);
        n.f(path, "get(...)");
        return path;
    }
}
