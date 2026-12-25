package R2;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class T6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f14759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f14760c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f14761a;

    interface a {
        String a();

        int b();

        Object c();

        String d();

        int e();

        Bundle f();

        ComponentName g();

        Bundle getExtras();

        int getType();

        boolean h();

        MediaSession.Token i();
    }

    static {
        D1.F.a("media3.session");
        f14759b = G1.Y.G0(0);
        f14760c = G1.Y.G0(1);
    }

    T6(int i10, int i11, int i12, int i13, String str, r rVar, Bundle bundle, MediaSession.Token token) {
        this.f14761a = new U6(i10, i11, i12, i13, str, rVar, bundle, token);
    }

    Object a() {
        return this.f14761a.c();
    }

    ComponentName b() {
        return this.f14761a.g();
    }

    public Bundle c() {
        return this.f14761a.getExtras();
    }

    public int d() {
        return this.f14761a.e();
    }

    public String e() {
        return this.f14761a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof T6) {
            return this.f14761a.equals(((T6) obj).f14761a);
        }
        return false;
    }

    MediaSession.Token f() {
        return this.f14761a.i();
    }

    public String g() {
        return this.f14761a.d();
    }

    public int h() {
        return this.f14761a.getType();
    }

    public int hashCode() {
        return this.f14761a.hashCode();
    }

    public int i() {
        return this.f14761a.b();
    }

    boolean j() {
        return this.f14761a.h();
    }

    public Bundle k() {
        Bundle bundle = new Bundle();
        if (this.f14761a instanceof U6) {
            bundle.putInt(f14759b, 0);
        } else {
            bundle.putInt(f14759b, 1);
        }
        bundle.putBundle(f14760c, this.f14761a.f());
        return bundle;
    }

    public String toString() {
        return this.f14761a.toString();
    }
}
