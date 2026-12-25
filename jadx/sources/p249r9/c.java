package p249r9;

import L9.s;
import Ma.D;
import Ma.v;
import Na.O;
import T9.k;
import U9.f;
import W9.d;
import W9.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import expo.modules.font.RenderToImageOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lr9/c;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "expo-font_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class c extends W9.c {

    public static final class a implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f42481q = new a();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(String.class);
        }
    }

    public static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f42482q = new b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(RenderToImageOptions.class);
        }
    }

    /* JADX INFO: renamed from: r9.c$c, reason: collision with other inner class name */
    public static final class C0566c implements Function2 {
        public C0566c() {
        }

        public final void a(Object[] objArr, s sVar) {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            RenderToImageOptions renderToImageOptions = (RenderToImageOptions) objArr[1];
            String str = (String) obj;
            Typeface typefaceD = H5.a.f6717c.c().d(renderToImageOptions.getFontFamily(), 0, c.this.o().getAssets());
            float f10 = c.this.o().getResources().getDisplayMetrics().density;
            float size = renderToImageOptions.getSize() * f10;
            Paint paint = new Paint();
            paint.setTypeface(typefaceD);
            paint.setColor(renderToImageOptions.getColor());
            paint.setTextSize(size);
            paint.setAntiAlias(true);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(paint.measureText(str)), (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent), Bitmap.Config.ARGB_8888);
            p026bb.n.f(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawText(str, 0.0f, -fontMetrics.ascent, paint);
            File file = new File(c.this.o().getCacheDir(), UUID.randomUUID() + ".png");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    Xa.c.a(fileOutputStream, null);
                    sVar.f(O.l(v.a("uri", Uri.fromFile(file).toString()), v.a(Snapshot.WIDTH, Float.valueOf(bitmapCreateBitmap.getWidth() / f10)), v.a(Snapshot.HEIGHT, Float.valueOf(bitmapCreateBitmap.getHeight() / f10)), v.a("scale", Float.valueOf(f10))));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e10) {
                String absolutePath = file.getAbsolutePath();
                p026bb.n.f(absolutePath, "getAbsolutePath(...)");
                sVar.h(new d(absolutePath, e10));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context o() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    @Override // W9.c
    public e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            d dVar = new d(this);
            dVar.u("ExpoFontUtils");
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), false, a.f42481q), a0VarP);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(RenderToImageOptions.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(RenderToImageOptions.class), false, b.f42482q), a0VarP);
            }
            dVar.n().put("renderToImageAsync", new f("renderToImageAsync", new C1967b[]{c1967b, c1967b2}, new C0566c()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
