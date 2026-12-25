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
public final class a implements N9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y9.a f2577a;

    public a(Y9.a aVar) {
        n.g(aVar, "appContextProvider");
        this.f2577a = aVar;
    }

    private final ContentResolver d() throws f {
        ContentResolver contentResolver;
        Context contextY = this.f2577a.a().y();
        if (contextY == null || (contentResolver = contextY.getContentResolver()) == null) {
            throw new f(null, 1, null);
        }
        return contentResolver;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Intent b(Context context, b bVar) {
        n.g(context, "context");
        n.g(bVar, "input");
        PendingIntent pendingIntentCreateDeleteRequest = MediaStore.createDeleteRequest(d(), bVar.a());
        n.f(pendingIntentCreateDeleteRequest, "createDeleteRequest(...)");
        IntentSender intentSender = pendingIntentCreateDeleteRequest.getIntentSender();
        n.f(intentSender, "getIntentSender(...)");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", new g.a(intentSender).a());
        n.f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // N9.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Boolean a(b bVar, int i10, Intent intent) {
        n.g(bVar, "input");
        return Boolean.valueOf(i10 == -1);
    }
}
