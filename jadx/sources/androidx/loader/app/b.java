package androidx.loader.app;

import androidx.lifecycle.S;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import androidx.lifecycle.r;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p225q.g0;

/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f24292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24293b;

    static class a extends S {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T.c f24294d = new C0336a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g0 f24295b = new g0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24296c = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$a$a, reason: collision with other inner class name */
        static class C0336a implements T.c {
            C0336a() {
            }

            @Override // androidx.lifecycle.T.c
            public S c(Class cls) {
                return new a();
            }
        }

        a() {
        }

        static a f(U u10) {
            return (a) new T(u10, f24294d).b(a.class);
        }

        @Override // androidx.lifecycle.S
        protected void d() {
            super.d();
            if (this.f24295b.l() <= 0) {
                this.f24295b.d();
            } else {
                android.support.v4.media.session.b.a(this.f24295b.m(0));
                throw null;
            }
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f24295b.l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("    ");
                if (this.f24295b.l() <= 0) {
                    return;
                }
                android.support.v4.media.session.b.a(this.f24295b.m(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f24295b.j(0));
                printWriter.print(": ");
                throw null;
            }
        }

        void g() {
            if (this.f24295b.l() <= 0) {
                return;
            }
            android.support.v4.media.session.b.a(this.f24295b.m(0));
            throw null;
        }
    }

    b(r rVar, U u10) {
        this.f24292a = rVar;
        this.f24293b = a.f(u10);
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f24293b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f24293b.g();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        p073f1.b.a(this.f24292a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
