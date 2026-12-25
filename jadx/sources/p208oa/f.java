package p208oa;

import Qa.e;
import Xa.c;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Parcelable;
import expo.modules.medialibrary.AssetsOptions;
import java.io.IOException;
import java.util.ArrayList;
import p026bb.n;
import p166la.g;
import p166la.j;
import p166la.s;
import p166la.w;
import p336xc.AbstractC3179z0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final Object a(Context context, AssetsOptions assetsOptions, e eVar) throws Exception {
        Throwable wVar;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            g gVarC = h.c(assetsOptions);
            String strA = gVarC.a();
            String strB = gVarC.b();
            double dC = gVarC.c();
            int iD = gVarC.d();
            Cursor cursorQuery = contentResolver.query(j.c(), j.a(), strA, null, strB);
            try {
                AbstractC3179z0.i(eVar.a());
                if (cursorQuery == null) {
                    throw new g();
                }
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                n.d(contentResolver);
                int i10 = (int) dC;
                Boolean resolveWithFullInfo = assetsOptions.getResolveWithFullInfo();
                a.g(contentResolver, cursorQuery, arrayList, i10, iD, resolveWithFullInfo != null ? resolveWithFullInfo.booleanValue() : false);
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("assets", arrayList);
                bundle.putBoolean("hasNextPage", !cursorQuery.isAfterLast());
                bundle.putString("endCursor", String.valueOf(cursorQuery.getPosition()));
                bundle.putInt("totalCount", cursorQuery.getCount());
                c.a(cursorQuery, null);
                return bundle;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            if (e10 instanceof SecurityException) {
                wVar = new w("Could not get asset: need read_external_storage permission", e10);
            } else if (e10 instanceof IOException) {
                wVar = new w("Could not read file: " + e10.getMessage(), e10);
            } else if (e10 instanceof IllegalArgumentException) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "Invalid MediaType " + e10.getMessage();
                }
                wVar = new w(message, e10);
            } else {
                if (!(e10 instanceof UnsupportedOperationException)) {
                    throw e10;
                }
                String message2 = e10.getMessage();
                if (message2 == null) {
                    message2 = "Permission denied: " + e10.getMessage();
                }
                wVar = new s(message2);
            }
            throw wVar;
        }
    }
}
