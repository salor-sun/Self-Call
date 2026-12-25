package p039ca;

import L9.c;
import V9.a;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.b;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class U implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f27859a;

    public U(b bVar) {
        n.g(bVar, "innerConverter");
        this.f27859a = bVar;
    }

    @Override // expo.modules.kotlin.types.b
    public Object a(Object obj, c cVar, boolean z10) {
        if (obj == null) {
            return null;
        }
        boolean z11 = obj instanceof Dynamic;
        if (z11 && ((Dynamic) obj).isNull()) {
            return null;
        }
        return (!this.f27859a.b() || z10 || z11) ? this.f27859a.a(obj, cVar, z10) : obj;
    }

    @Override // expo.modules.kotlin.types.b
    public boolean b() {
        return this.f27859a.b();
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(new SingleType(a.f17986N, new ExpectedType[]{this.f27859a.c()}));
    }
}
