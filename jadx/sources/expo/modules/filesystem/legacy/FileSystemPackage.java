package expo.modules.filesystem.legacy;

import Na.AbstractC1199u;
import android.content.Context;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.core.BasePackage;
import java.util.List;
import kotlin.Metadata;
import p026bb.n;
import p221p9.a;
import p221p9.e;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lexpo/modules/filesystem/legacy/FileSystemPackage;", "Lexpo/modules/core/BasePackage;", "<init>", "()V", "Landroid/content/Context;", "context", "", "Le9/d;", "f", "(Landroid/content/Context;)Ljava/util/List;", "expo-file-system_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class FileSystemPackage extends BasePackage {
    @Override // expo.modules.core.BasePackage, p067e9.g
    public List f(Context context) {
        n.g(context, "context");
        return AbstractC1199u.o(new e(), new a(context));
    }
}
