package p180ma;

import Qa.e;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final Object a(Context context, String str, e eVar) {
        return d.f(context, "media_type != 0 AND bucket_display_name=?", new String[]{str}, eVar);
    }
}
