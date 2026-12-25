package Ca;

import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.provider.MediaStore;
import p026bb.n;
import p071f.g;
import p250ra.f;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements N9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y9.a f2579a;

    public c(Y9.a aVar) {
        n.g(aVar, "appContextProvider");
        this.f2579a = aVar;
    }

    private final ContentResolver d() throws f {
        ContentResolver contentResolver;
        Context contextY = this.f2579a.a().y();
        if (contextY == null || (contentResolver = contextY.getContentResolver()) == null) {
            throw new f(null, 1, null);
        }
        return contentResolver;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Intent b(Context context, d dVar) {
        n.g(context, "context");
        n.g(dVar, "input");
        PendingIntent pendingIntentCreateWriteRequest = MediaStore.createWriteRequest(d(), dVar.a());
        n.f(pendingIntentCreateWriteRequest, "createWriteRequest(...)");
        IntentSender intentSender = pendingIntentCreateWriteRequest.getIntentSender();
        n.f(intentSender, "getIntentSender(...)");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", new g.a(intentSender).a());
        n.f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Boolean a(d dVar, int i10, Intent intent) {
        n.g(dVar, "input");
        return Boolean.valueOf(i10 == -1);
    }
}
