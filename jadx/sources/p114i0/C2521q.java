package p114i0;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: renamed from: i0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2521q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f37489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2511g f37490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f37493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f37494f;

    public C2521q(List list, C2511g c2511g) {
        MotionEvent motionEventE;
        this.f37489a = list;
        this.f37490b = c2511g;
        this.f37491c = (Build.VERSION.SDK_INT < 29 || (motionEventE = e()) == null) ? 0 : motionEventE.getClassification();
        MotionEvent motionEventE2 = e();
        this.f37492d = AbstractC2519o.a(motionEventE2 != null ? motionEventE2.getButtonState() : 0);
        MotionEvent motionEventE3 = e();
        this.f37493e = K.b(motionEventE3 != null ? motionEventE3.getMetaState() : 0);
        this.f37494f = a();
    }

    private final int a() {
        MotionEvent motionEventE = e();
        if (motionEventE == null) {
            List list = this.f37489a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C c10 = (C) list.get(i10);
                if (r.d(c10)) {
                    return u.f37500a.e();
                }
                if (r.b(c10)) {
                    return u.f37500a.d();
                }
            }
            return u.f37500a.c();
        }
        int actionMasked = motionEventE.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return u.f37500a.f();
                        case 9:
                            return u.f37500a.a();
                        case 10:
                            return u.f37500a.b();
                        default:
                            return u.f37500a.g();
                    }
                }
                return u.f37500a.c();
            }
            return u.f37500a.e();
        }
        return u.f37500a.d();
    }

    public final int b() {
        return this.f37492d;
    }

    public final List c() {
        return this.f37489a;
    }

    public final int d() {
        return this.f37491c;
    }

    public final MotionEvent e() {
        C2511g c2511g = this.f37490b;
        if (c2511g != null) {
            return c2511g.c();
        }
        return null;
    }

    public final int f() {
        return this.f37494f;
    }

    public final void g(int i10) {
        this.f37494f = i10;
    }

    public C2521q(List list) {
        this(list, null);
    }
}
