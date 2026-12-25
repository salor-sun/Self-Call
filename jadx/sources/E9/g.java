package E9;

import Na.O;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle b(Map map) {
        Pair[] pairArr = (Pair[]) O.x(map).toArray(new Pair[0]);
        return p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
