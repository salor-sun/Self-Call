package p133j5;

import android.util.Log;
import java.io.Closeable;
import p188n4.a;
import p188n4.h;
import p188n4.i;

/* JADX INFO: renamed from: j5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2563a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.c f38122a;

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    class C0495a implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p161l5.a f38123a;

        C0495a(p161l5.a aVar) {
            this.f38123a = aVar;
        }

        @Override // n4.a.c
        public boolean a() {
            return this.f38123a.b();
        }

        @Override // n4.a.c
        public void b(i iVar, Throwable th) {
            this.f38123a.a(iVar, th);
            Object objF = iVar.f();
            p146k4.a.K("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(iVar)), objF != null ? objF.getClass().getName() : "<value is null>", C2563a.d(th));
        }
    }

    public C2563a(p161l5.a aVar) {
        this.f38122a = new C0495a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    public a b(Closeable closeable) {
        return a.Y(closeable, this.f38122a);
    }

    public a c(Object obj, h hVar) {
        return a.b0(obj, hVar, this.f38122a);
    }
}
