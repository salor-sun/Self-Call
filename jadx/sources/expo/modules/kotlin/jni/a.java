package expo.modules.kotlin.jni;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(List list) {
        Iterator it = list.iterator();
        int iF = 0;
        while (it.hasNext()) {
            iF |= ((JavaScriptObject.a) it.next()).f();
        }
        return iF;
    }
}
