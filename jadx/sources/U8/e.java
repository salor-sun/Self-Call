package U8;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    private static final Integer a(Context context, String str) {
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        Integer numValueOf = Integer.valueOf(resources.getIdentifier(str, "raw", packageName));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        Integer numValueOf2 = Integer.valueOf(resources.getIdentifier(str, "drawable", packageName));
        if (numValueOf2.intValue() != 0) {
            return numValueOf2;
        }
        return null;
    }

    private static final Integer b(Context context, String str) {
        if (!q.N(str, "file:///android_res/", false, 2, null)) {
            throw new p053d9.e("Invalid resource file path: " + str);
        }
        List<String> pathSegments = Uri.parse(str).getPathSegments();
        if (pathSegments.size() < 3) {
            throw new p053d9.e("Invalid resource file path: " + str);
        }
        String str2 = pathSegments.get(1);
        n.f(str2, "get(...)");
        String strZ0 = q.Z0(str2, '-', null, 2, null);
        String str3 = pathSegments.get(2);
        n.d(str3);
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(q.b1(str3, '.', str3), strZ0, context.getPackageName()));
        if (numValueOf.intValue() != 0) {
            return numValueOf;
        }
        return null;
    }

    public static final InputStream c(Context context, String str) {
        n.g(context, "context");
        n.g(str, "resourceFilePath");
        Integer numB = b(context, str);
        if (numB == null) {
            throw new Resources.NotFoundException(str);
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(numB.intValue());
        n.f(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    public static final InputStream d(Context context, String str) {
        n.g(context, "context");
        n.g(str, "assetName");
        Integer numA = a(context, str);
        if (numA == null) {
            throw new Resources.NotFoundException(str);
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(numA.intValue());
        n.f(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }
}
