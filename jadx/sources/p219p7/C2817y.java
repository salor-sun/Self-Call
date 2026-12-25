package p219p7;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: p7.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2817y extends A {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ Intent f41352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ Activity f41353r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ int f41354s;

    C2817y(Intent intent, Activity activity, int i10) {
        this.f41352q = intent;
        this.f41353r = activity;
        this.f41354s = i10;
    }

    @Override // p219p7.A
    public final void a() {
        Intent intent = this.f41352q;
        if (intent != null) {
            this.f41353r.startActivityForResult(intent, this.f41354s);
        }
    }
}
