package Q1;

import D1.C0739v;
import M1.K1;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f13620a = new a();

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13621a = new b() { // from class: Q1.v
            @Override // Q1.u.b
            public final void a() {
                u.b.b();
            }
        };

        static /* synthetic */ void b() {
        }

        void a();
    }

    int b(C0739v c0739v);

    default b c(t.a aVar, C0739v c0739v) {
        return b.f13621a;
    }

    void d(Looper looper, K1 k10);

    InterfaceC1257m e(t.a aVar, C0739v c0739v);

    default void a() {
    }

    default void g() {
    }

    class a implements u {
        a() {
        }

        @Override // Q1.u
        public int b(C0739v c0739v) {
            return c0739v.f3361s != null ? 1 : 0;
        }

        @Override // Q1.u
        public InterfaceC1257m e(t.a aVar, C0739v c0739v) {
            if (c0739v.f3361s == null) {
                return null;
            }
            return new z(new InterfaceC1257m.a(new O(1), 6001));
        }

        @Override // Q1.u
        public void d(Looper looper, K1 k10) {
        }
    }
}
