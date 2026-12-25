package p313w3;

import Wc.AbstractC1580o;
import Wc.Q;
import android.os.StatFs;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final long a(AbstractC1580o abstractC1580o, Q q10) {
        File file = q10.toFile();
        file.mkdir();
        StatFs statFs = new StatFs(file.getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }
}
