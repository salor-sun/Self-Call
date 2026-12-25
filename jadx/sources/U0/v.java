package U0;

import android.app.RemoteInput;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    static class a {
        public static RemoteInput a(v vVar) {
            throw null;
        }
    }

    static RemoteInput a(v vVar) {
        return a.a(vVar);
    }

    static RemoteInput[] b(v[] vVarArr) {
        if (vVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[vVarArr.length];
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            v vVar = vVarArr[i10];
            remoteInputArr[i10] = a(null);
        }
        return remoteInputArr;
    }
}
