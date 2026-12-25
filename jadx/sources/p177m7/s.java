package p177m7;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p303v7.h;

/* JADX INFO: loaded from: classes2.dex */
final class s extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f39386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i f39387c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i iVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f39387c = iVar;
        this.f39386b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i10);
            return;
        }
        i iVar = this.f39387c;
        int iE = iVar.e(this.f39386b);
        if (iVar.h(iE)) {
            this.f39387c.m(this.f39386b, iE);
        }
    }
}
