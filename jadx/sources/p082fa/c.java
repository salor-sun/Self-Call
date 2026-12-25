package p082fa;

import V9.a;
import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import p026bb.E;
import p026bb.n;
import p039ca.AbstractC1988x;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC1988x {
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
    public Uri e(Object obj, L9.c cVar, boolean z10) {
        n.g(obj, "value");
        return Uri.parse((String) obj);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Uri f(Dynamic dynamic, L9.c cVar, boolean z10) throws DynamicCastException {
        Uri uri;
        n.g(dynamic, "value");
        String strAsString = dynamic.asString();
        if (strAsString == null || (uri = Uri.parse(strAsString)) == null) {
            throw new DynamicCastException(E.b(Uri.class));
        }
        return uri;
    }
}
