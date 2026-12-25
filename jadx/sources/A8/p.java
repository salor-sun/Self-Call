package A8;

import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends AbstractC0627d {

    public static final class a extends AbstractC0627d.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f345b = p.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f346c = "ManualGestureHandler";

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f346c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f345b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public p a(Context context) {
            return new p();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.e c(p pVar) {
            p026bb.n.g(pVar, "handler");
            return new B8.e(pVar);
        }
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (S() == 0) {
            p();
        }
    }
}
