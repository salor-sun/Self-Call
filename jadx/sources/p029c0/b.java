package p029c0;

import p001a0.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f27559a;

        a(d dVar) {
            this.f27559a = dVar;
        }

        @Override // p029c0.h
        public void a(o0 o0Var, int i10) {
            this.f27559a.F().a(o0Var, i10);
        }

        @Override // p029c0.h
        public void b(float f10, float f11, float f12, float f13, int i10) {
            this.f27559a.F().b(f10, f11, f12, f13, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b(d dVar) {
        return new a(dVar);
    }
}
