package p305v9;

import V3.c;
import android.util.Log;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import java.lang.reflect.Field;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A {
    private static final Object a(ThumbnailRequestCoordinator thumbnailRequestCoordinator, String str) {
        try {
            Field declaredField = thumbnailRequestCoordinator.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(thumbnailRequestCoordinator);
        } catch (Throwable th) {
            Log.e("ExpoImage", "Couldn't receive the `" + str + "` field", th);
            return null;
        }
    }

    public static final c b(ThumbnailRequestCoordinator thumbnailRequestCoordinator) {
        n.g(thumbnailRequestCoordinator, "<this>");
        return (c) a(thumbnailRequestCoordinator, "full");
    }
}
