package p068ea;

import L9.c;
import T9.f;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import java.io.File;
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
    public File e(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return new File((String) obj);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public File f(Dynamic dynamic, c cVar, boolean z10) throws f {
        n.g(dynamic, "value");
        String strAsString = dynamic.asString();
        if (strAsString != null) {
            return new File(strAsString);
        }
        throw new f("Cannot convert " + dynamic.getType() + " to File", null, 2, null);
    }
}
