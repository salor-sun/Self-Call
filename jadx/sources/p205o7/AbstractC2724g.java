package p205o7;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p219p7.AbstractC2807n;

/* JADX INFO: renamed from: o7.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2724g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final InterfaceC2725h f40624q;

    protected AbstractC2724g(InterfaceC2725h interfaceC2725h) {
        this.f40624q = interfaceC2725h;
    }

    public static InterfaceC2725h c(Activity activity) {
        return d(new C2723f(activity));
    }

    protected static InterfaceC2725h d(C2723f c2723f) {
        if (c2723f.a()) {
            return c0.W1(c2723f.d());
        }
        if (c2723f.b()) {
            return Z.a(c2723f.c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public Activity b() {
        Activity activityP = this.f40624q.p();
        AbstractC2807n.f(activityP);
        return activityP;
    }

    public abstract void e(int i10, int i11, Intent intent);

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
