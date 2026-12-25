package p114i0;

import android.view.MotionEvent;
import java.util.List;
import p225q.C2878x;

/* JADX INFO: renamed from: i0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2511g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2878x f37469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f37470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37471c;

    public C2511g(C2878x c2878x, E e10) {
        this.f37469a = c2878x;
        this.f37470b = e10;
    }

    public final boolean a(long j10) {
        Object obj;
        List listB = this.f37470b.b();
        int size = listB.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = listB.get(i10);
            if (B.b(((F) obj).d(), j10)) {
                break;
            }
            i10++;
        }
        F f10 = (F) obj;
        if (f10 != null) {
            return f10.a();
        }
        return false;
    }

    public final C2878x b() {
        return this.f37469a;
    }

    public final MotionEvent c() {
        return this.f37470b.a();
    }

    public final boolean d() {
        return this.f37471c;
    }
}
