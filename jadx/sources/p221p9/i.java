package p221p9;

import android.net.Uri;
import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Uri uri, Uri uri2) {
        super("File '" + uri + "' could not be moved to '" + uri2 + "'", null, 2, null);
        n.g(uri, "fromUri");
        n.g(uri2, "toUri");
    }
}
