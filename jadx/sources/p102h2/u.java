package p102h2;

import E2.r;
import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f37040a = new u() { // from class: h2.t
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return u.e();
        }
    };

    static /* synthetic */ InterfaceC2472p[] e() {
        return new InterfaceC2472p[0];
    }

    default InterfaceC2472p[] d(Uri uri, Map map) {
        return f();
    }

    InterfaceC2472p[] f();

    default u a(r.a aVar) {
        return this;
    }

    default u b(boolean z10) {
        return this;
    }

    default u c(int i10) {
        return this;
    }
}
