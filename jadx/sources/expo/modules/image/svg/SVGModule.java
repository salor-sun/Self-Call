package expo.modules.image.svg;

import C9.a;
import T3.b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import com.swmansion.reanimated.BuildConfig;
import java.io.InputStream;
import kotlin.Metadata;
import p019b4.g;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lexpo/modules/image/svg/SVGModule;", "LT3/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/c;", "glide", "Lcom/bumptech/glide/i;", "registry", "LMa/D;", "a", "(Landroid/content/Context;Lcom/bumptech/glide/c;Lcom/bumptech/glide/i;)V", "expo-image_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class SVGModule extends b {
    @Override // T3.b
    public void a(Context context, c glide, i registry) {
        n.g(context, "context");
        n.g(glide, "glide");
        n.g(registry, "registry");
        super.a(context, glide, registry);
        registry.c(InputStream.class, g.class, new a()).t(g.class, Drawable.class, new C9.b(context));
    }
}
