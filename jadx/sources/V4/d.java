package V4;

import Ma.D;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class d extends V4.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f17713t = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f17714s = new ArrayList(2);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // V4.a, V4.b
    public void a(String str, Object obj) {
        p026bb.n.g(str, "id");
        int size = this.f17714s.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f17714s.get(i10)).a(str, obj);
                    D d10 = D.f10906a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageSet", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // V4.a, V4.b
    public void b(String str, Object obj, b.a aVar) {
        p026bb.n.g(str, "id");
        int size = this.f17714s.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f17714s.get(i10)).b(str, obj, aVar);
                    D d10 = D.f10906a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFinalImageSet", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // V4.a, V4.b
    public void e(String str, Throwable th, b.a aVar) {
        p026bb.n.g(str, "id");
        int size = this.f17714s.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f17714s.get(i10)).e(str, th, aVar);
                    D d10 = D.f10906a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFailure", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // V4.a, V4.b
    public void j(String str, b.a aVar) {
        p026bb.n.g(str, "id");
        int size = this.f17714s.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f17714s.get(i10)).j(str, aVar);
                    D d10 = D.f10906a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onRelease", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // V4.a, V4.b
    public void m(String str) {
        p026bb.n.g(str, "id");
        int size = this.f17714s.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f17714s.get(i10)).m(str);
                    D d10 = D.f10906a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageFailed", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // V4.a, V4.b
    public void s(String str, Object obj, b.a aVar) {
        p026bb.n.g(str, "id");
        int size = this.f17714s.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((b) this.f17714s.get(i10)).s(str, obj, aVar);
                    D d10 = D.f10906a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onSubmit", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    public final synchronized void u(b bVar) {
        p026bb.n.g(bVar, "listener");
        this.f17714s.add(bVar);
    }

    public final synchronized void z(b bVar) {
        p026bb.n.g(bVar, "listener");
        this.f17714s.remove(bVar);
    }
}
