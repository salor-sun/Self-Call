package p219p7;

import android.content.Intent;
import p205o7.InterfaceC2725h;

/* JADX INFO: renamed from: p7.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2818z extends A {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ Intent f41355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ InterfaceC2725h f41356r;

    C2818z(Intent intent, InterfaceC2725h interfaceC2725h, int i10) {
        this.f41355q = intent;
        this.f41356r = interfaceC2725h;
    }

    @Override // p219p7.A
    public final void a() {
        Intent intent = this.f41355q;
        if (intent != null) {
            this.f41356r.startActivityForResult(intent, 2);
        }
    }
}
