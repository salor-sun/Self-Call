package p222pa;

import N9.d;
import T9.k;
import Y9.a;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.provider.MediaStore;
import p026bb.n;
import p071f.g;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f41481a;

    public b(a aVar) {
        n.g(aVar, "appContextProvider");
        this.f41481a = aVar;
    }

    private final ContentResolver d() throws k {
        ContentResolver contentResolver;
        Context contextY = this.f41481a.a().y();
        if (contextY == null || (contentResolver = contextY.getContentResolver()) == null) {
            throw new k();
        }
        return contentResolver;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Intent b(Context context, c cVar) {
        n.g(context, "context");
        n.g(cVar, "input");
        PendingIntent pendingIntentCreateDeleteRequest = MediaStore.createDeleteRequest(d(), cVar.a());
        n.f(pendingIntentCreateDeleteRequest, "createDeleteRequest(...)");
        IntentSender intentSender = pendingIntentCreateDeleteRequest.getIntentSender();
        n.f(intentSender, "getIntentSender(...)");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", new g.a(intentSender).a());
        n.f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Boolean a(c cVar, int i10, Intent intent) {
        n.g(cVar, "input");
        return Boolean.valueOf(i10 == -1);
    }
}
