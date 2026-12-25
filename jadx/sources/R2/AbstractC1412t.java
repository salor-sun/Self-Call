package R2;

import D1.C0719a;
import D1.C0720b;
import D1.C0733o;
import D1.C0741x;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1939w;

/* JADX INFO: renamed from: R2.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1412t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC1939w f15259a = AbstractC1939w.J("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");

    /* JADX INFO: renamed from: R2.t$b */
    public static class b extends Exception {
        private b(String str) {
            super(str);
        }
    }

    public static D1.G A(S2.l lVar, int i10) {
        return B(lVar, i10, false, true);
    }

    private static D1.G B(S2.l lVar, int i10, boolean z10, boolean z11) {
        byte[] bArrF;
        if (lVar == null) {
            return D1.G.f2813K;
        }
        D1.G.b bVar = new D1.G.b();
        bVar.o0(lVar.i()).W(lVar.b()).S(lVar.e()).u0(R(S2.w.m(i10)));
        Bitmap bitmapD = lVar.d();
        if (bitmapD != null) {
            try {
                bArrF = f(bitmapD);
            } catch (IOException e10) {
                AbstractC0899v.j("LegacyConversions", "Failed to convert iconBitmap to artworkData", e10);
                bArrF = null;
            }
            bVar.R(bArrF, 3);
        }
        Bundle bundleC = lVar.c();
        Bundle bundle = bundleC != null ? new Bundle(bundleC) : null;
        if (bundle != null && bundle.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            bVar.b0(Integer.valueOf(l(bundle.getLong("android.media.extra.BT_FOLDER_TYPE"))));
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        bVar.d0(Boolean.valueOf(z10));
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            bVar.f0(Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            bVar.p0(AbstractC1937u.z((Collection) AbstractC0879a.e(bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST"))));
        }
        if (bundle == null || !bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            bVar.q0(lVar.j());
        } else {
            bVar.q0(bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title"));
            bVar.Y(lVar.j());
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle != null && !bundle.isEmpty()) {
            bVar.a0(bundle);
        }
        bVar.e0(Boolean.valueOf(z11));
        return bVar.J();
    }

    public static D1.G C(S2.m mVar, int i10) {
        CharSequence charSequenceI;
        CharSequence charSequenceI2;
        if (mVar == null) {
            return D1.G.f2813K;
        }
        D1.G.b bVar = new D1.G.b();
        CharSequence charSequenceI3 = mVar.i("android.media.metadata.DISPLAY_TITLE");
        if (charSequenceI3 != null) {
            charSequenceI2 = mVar.i("android.media.metadata.DISPLAY_SUBTITLE");
            charSequenceI = mVar.i("android.media.metadata.DISPLAY_DESCRIPTION");
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i11 = 0;
            int i12 = 0;
            while (i11 < 3) {
                String[] strArr = S2.m.f16040t;
                if (i12 >= strArr.length) {
                    break;
                }
                int i13 = i12 + 1;
                CharSequence charSequenceI4 = mVar.i(strArr[i12]);
                if (!TextUtils.isEmpty(charSequenceI4)) {
                    charSequenceArr[i11] = charSequenceI4;
                    i11++;
                }
                i12 = i13;
            }
            CharSequence charSequence = charSequenceArr[0];
            CharSequence charSequence2 = charSequenceArr[1];
            charSequenceI = charSequenceArr[2];
            charSequenceI3 = charSequence;
            charSequenceI2 = charSequence2;
        }
        CharSequence charSequenceI5 = mVar.i("android.media.metadata.TITLE");
        if (charSequenceI5 == null) {
            charSequenceI5 = charSequenceI3;
        }
        bVar.q0(charSequenceI5).Y(charSequenceI3).o0(charSequenceI2).W(charSequenceI).Q(mVar.i("android.media.metadata.ARTIST")).P(mVar.i("android.media.metadata.ALBUM")).O(mVar.i("android.media.metadata.ALBUM_ARTIST")).g0(R(mVar.g("android.media.metadata.RATING")));
        if (mVar.a("android.media.metadata.DURATION")) {
            long jE = mVar.e("android.media.metadata.DURATION");
            if (jE >= 0) {
                bVar.Z(Long.valueOf(jE));
            }
        }
        D1.O oR = R(mVar.g("android.media.metadata.USER_RATING"));
        if (oR != null) {
            bVar.u0(oR);
        } else {
            bVar.u0(R(S2.w.m(i10)));
        }
        if (mVar.a("android.media.metadata.YEAR")) {
            bVar.j0(Integer.valueOf((int) mVar.e("android.media.metadata.YEAR")));
        }
        String strE0 = e0(mVar, "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI");
        if (strE0 != null) {
            bVar.S(Uri.parse(strE0));
        }
        Bitmap bitmapD0 = d0(mVar, "android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART", "android.media.metadata.ART");
        if (bitmapD0 != null) {
            try {
                bVar.R(f(bitmapD0), 3);
            } catch (IOException e10) {
                AbstractC0899v.j("LegacyConversions", "Failed to convert artworkBitmap to artworkData", e10);
            }
        }
        boolean zA = mVar.a("android.media.metadata.BT_FOLDER_TYPE");
        bVar.d0(Boolean.valueOf(zA));
        if (zA) {
            bVar.b0(Integer.valueOf(l(mVar.e("android.media.metadata.BT_FOLDER_TYPE"))));
        }
        if (mVar.a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            bVar.f0(Integer.valueOf((int) mVar.e("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")));
        }
        bVar.e0(Boolean.TRUE);
        Bundle bundleD = mVar.d();
        p023b8.Y it = f15259a.iterator();
        while (it.hasNext()) {
            bundleD.remove((String) it.next());
        }
        if (!bundleD.isEmpty()) {
            bVar.a0(bundleD);
        }
        return bVar.J();
    }

    public static D1.G D(CharSequence charSequence) {
        return charSequence == null ? D1.G.f2813K : new D1.G.b().q0(charSequence).J();
    }

    public static S2.m E(D1.G g10, String str, Uri uri, long j10, Bitmap bitmap) {
        Long l10;
        S2.m.b bVarE = new S2.m.b().e("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = g10.f2859a;
        if (charSequence != null) {
            bVarE.f("android.media.metadata.TITLE", charSequence);
        }
        CharSequence charSequence2 = g10.f2863e;
        if (charSequence2 != null) {
            bVarE.f("android.media.metadata.DISPLAY_TITLE", charSequence2);
        }
        CharSequence charSequence3 = g10.f2864f;
        if (charSequence3 != null) {
            bVarE.f("android.media.metadata.DISPLAY_SUBTITLE", charSequence3);
        }
        CharSequence charSequence4 = g10.f2865g;
        if (charSequence4 != null) {
            bVarE.f("android.media.metadata.DISPLAY_DESCRIPTION", charSequence4);
        }
        CharSequence charSequence5 = g10.f2860b;
        if (charSequence5 != null) {
            bVarE.f("android.media.metadata.ARTIST", charSequence5);
        }
        CharSequence charSequence6 = g10.f2861c;
        if (charSequence6 != null) {
            bVarE.f("android.media.metadata.ALBUM", charSequence6);
        }
        CharSequence charSequence7 = g10.f2862d;
        if (charSequence7 != null) {
            bVarE.f("android.media.metadata.ALBUM_ARTIST", charSequence7);
        }
        Integer num = g10.f2878t;
        if (num != null) {
            bVarE.c("android.media.metadata.YEAR", num.intValue());
        }
        if (uri != null) {
            bVarE.e("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = g10.f2871m;
        if (uri2 != null) {
            bVarE.e("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            bVarE.e("android.media.metadata.ALBUM_ART_URI", g10.f2871m.toString());
            bVarE.e("android.media.metadata.ART_URI", g10.f2871m.toString());
        }
        if (bitmap != null) {
            bVarE.b("android.media.metadata.DISPLAY_ICON", bitmap);
            bVarE.b("android.media.metadata.ALBUM_ART", bitmap);
        }
        Integer num2 = g10.f2874p;
        if (num2 != null && num2.intValue() != -1) {
            bVarE.c("android.media.metadata.BT_FOLDER_TYPE", k(g10.f2874p.intValue()));
        }
        if (j10 == -9223372036854775807L && (l10 = g10.f2866h) != null) {
            j10 = l10.longValue();
        }
        if (j10 == -9223372036854775807L) {
            j10 = -1;
        }
        bVarE.c("android.media.metadata.DURATION", j10);
        S2.w wVarS = S(g10.f2867i);
        if (wVarS != null) {
            bVarE.d("android.media.metadata.USER_RATING", wVarS);
        }
        S2.w wVarS2 = S(g10.f2868j);
        if (wVarS2 != null) {
            bVarE.d("android.media.metadata.RATING", wVarS2);
        }
        Integer num3 = g10.f2856H;
        if (num3 != null) {
            bVarE.c("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num3.intValue());
        }
        Bundle bundle = g10.f2857I;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = g10.f2857I.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    bVarE.f(str2, (CharSequence) obj);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    bVarE.c(str2, ((Number) obj).longValue());
                }
            }
        }
        return bVarE.a();
    }

    public static D1.V.b F(int i10) {
        D1.V.b bVar = new D1.V.b();
        bVar.u(null, null, i10, -9223372036854775807L, 0L, C0719a.f3046g, true);
        return bVar;
    }

    public static boolean G(S2.v vVar) {
        if (vVar == null) {
            return false;
        }
        switch (vVar.s()) {
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
                return true;
            case 7:
            case 8:
            default:
                return false;
        }
    }

    public static D1.L H(S2.v vVar, Context context) {
        if (vVar == null || vVar.s() != 7) {
            return null;
        }
        CharSequence charSequenceH = vVar.h();
        if (charSequenceH == null) {
            charSequenceH = i0(X(vVar.g()), context);
        }
        Bundle bundleI = vVar.i();
        String string = charSequenceH != null ? charSequenceH.toString() : null;
        int I10 = I(vVar.g());
        if (bundleI == null) {
            bundleI = Bundle.EMPTY;
        }
        return new D1.L(string, null, I10, bundleI);
    }

    private static int I(int i10) {
        int iX = X(i10);
        if (iX == -5) {
            return 2000;
        }
        if (iX != -1) {
            return iX;
        }
        return 1000;
    }

    public static D1.M J(S2.v vVar) {
        return vVar == null ? D1.M.f2939d : new D1.M(vVar.k());
    }

    public static int K(S2.v vVar, S2.m mVar, long j10) {
        if (vVar == null) {
            return 1;
        }
        boolean zN = n(vVar, mVar, j10);
        switch (vVar.s()) {
            case 1:
                if (zN) {
                    return 4;
                }
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            case 7:
            case 8:
                return 1;
            case 2:
                return zN ? 4 : 3;
            case 3:
                return 3;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
                return 2;
            default:
                throw new b("Invalid state of PlaybackStateCompat: " + vVar.s());
        }
    }

    public static int L(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                AbstractC0899v.i("LegacyConversions", "Unrecognized RepeatMode: " + i10 + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i11;
    }

    public static int N(D1.N n10, boolean z10) {
        if (n10.G() != null) {
            return 7;
        }
        int iC = n10.c();
        if (iC == 1) {
            return 0;
        }
        if (iC == 2) {
            return z10 ? 2 : 6;
        }
        if (iC == 3) {
            return z10 ? 2 : 3;
        }
        if (iC == 4) {
            return 1;
        }
        throw new IllegalArgumentException("Unrecognized State: " + iC);
    }

    public static D1.N.b O(S2.v vVar, int i10, long j10, boolean z10) {
        D1.N.b.a aVar = new D1.N.b.a();
        long jB = vVar == null ? 0L : vVar.b();
        boolean zG = G(vVar);
        if ((k0(jB, 4L) && !zG) || ((k0(jB, 2L) && zG) || k0(jB, 512L))) {
            aVar.a(1);
        }
        if (k0(jB, 16384L)) {
            aVar.a(2);
        }
        if ((k0(jB, 32768L) && k0(jB, 1024L)) || ((k0(jB, 65536L) && k0(jB, 2048L)) || (k0(jB, 131072L) && k0(jB, 8192L)))) {
            aVar.c(31, 2);
        }
        if (k0(jB, 8L)) {
            aVar.a(11);
        }
        if (k0(jB, 64L)) {
            aVar.a(12);
        }
        if (k0(jB, 256L)) {
            aVar.c(5, 4);
        }
        if (k0(jB, 32L)) {
            aVar.c(9, 8);
        }
        if (k0(jB, 16L)) {
            aVar.c(7, 6);
        }
        if (k0(jB, 4194304L)) {
            aVar.a(13);
        }
        if (k0(jB, 1L)) {
            aVar.a(3);
        }
        if (i10 == 1) {
            aVar.c(26, 34);
        } else if (i10 == 2) {
            aVar.c(26, 34, 25, 33);
        }
        aVar.c(23, 17, 18, 16, 21, 32);
        if ((j10 & 4) != 0) {
            aVar.a(20);
            if (k0(jB, 4096L)) {
                aVar.a(10);
            }
        }
        if (z10) {
            if (k0(jB, 262144L)) {
                aVar.a(15);
            }
            if (k0(jB, 2097152L)) {
                aVar.a(14);
            }
        }
        return aVar.f();
    }

    public static S2.n.h P(D1.A a10, int i10, Bitmap bitmap) {
        return new S2.n.h(t(a10, bitmap), Q(i10));
    }

    public static long Q(int i10) {
        if (i10 == -1) {
            return -1L;
        }
        return i10;
    }

    public static D1.O R(S2.w wVar) {
        if (wVar == null) {
            return null;
        }
        switch (wVar.d()) {
            case 1:
                return wVar.g() ? new C0741x(wVar.f()) : new C0741x();
            case 2:
                return wVar.g() ? new D1.S(wVar.h()) : new D1.S();
            case 3:
                return wVar.g() ? new D1.P(3, wVar.e()) : new D1.P(3);
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return wVar.g() ? new D1.P(4, wVar.e()) : new D1.P(4);
            case 5:
                return wVar.g() ? new D1.P(5, wVar.e()) : new D1.P(5);
            case 6:
                return wVar.g() ? new D1.K(wVar.b()) : new D1.K();
            default:
                return null;
        }
    }

    public static S2.w S(D1.O o10) {
        if (o10 == null) {
            return null;
        }
        int iH0 = h0(o10);
        if (!o10.b()) {
            return S2.w.m(iH0);
        }
        switch (iH0) {
            case 1:
                return S2.w.i(((C0741x) o10).e());
            case 2:
                return S2.w.l(((D1.S) o10).e());
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
                return S2.w.k(iH0, ((D1.P) o10).f());
            case 6:
                return S2.w.j(((D1.K) o10).e());
            default:
                return null;
        }
    }

    public static int T(int i10) {
        if (i10 == -1 || i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                AbstractC0899v.i("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i10 + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i11;
    }

    public static P6 U(S2.v vVar, boolean z10) {
        P6.b bVar = new P6.b();
        bVar.c();
        if (!z10) {
            bVar.f(40010);
        }
        if (vVar != null) {
            for (S2.v.d dVar : vVar.f()) {
                String strB = dVar.b();
                Bundle bundleD = dVar.d();
                if (bundleD == null) {
                    bundleD = Bundle.EMPTY;
                }
                bVar.a(new O6(strB, bundleD));
            }
        }
        return bVar.e();
    }

    static Q6 V(int i10, int i11, CharSequence charSequence, Bundle bundle, Context context) {
        if (i10 == 7 || i11 == 0) {
            return null;
        }
        int iX = X(i11);
        String string = charSequence != null ? charSequence.toString() : i0(iX, context);
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new Q6(iX, string, bundle);
    }

    public static Q6 W(S2.v vVar, Context context) {
        if (vVar == null) {
            return null;
        }
        return V(vVar.s(), vVar.g(), vVar.h(), vVar.i(), context);
    }

    private static int X(int i10) {
        switch (i10) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return -103;
            case 5:
                return -104;
            case 6:
                return -105;
            case 7:
                return -106;
            case 8:
                return -110;
            case 9:
                return -107;
            case 10:
                return 1;
            case 11:
                return -109;
            default:
                return -1;
        }
    }

    public static boolean Y(int i10) {
        if (i10 == -1 || i10 == 0) {
            return false;
        }
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized ShuffleMode: " + i10);
    }

    public static long Z(S2.v vVar, S2.m mVar, long j10) {
        return e(vVar, mVar, j10) - g(vVar, mVar, j10);
    }

    public static C0720b a(S2.a aVar) {
        return aVar == null ? C0720b.f3188h : new C0720b.e().c(aVar.a()).d(aVar.b()).g(aVar.d()).a();
    }

    public static D1.V.d a0(D1.A a10, int i10) {
        D1.V.d dVar = new D1.V.d();
        dVar.h(0, a10, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, i10, i10, 0L);
        return dVar;
    }

    public static C0720b b(S2.j.e eVar) {
        return eVar == null ? C0720b.f3188h : a(eVar.a());
    }

    public static int b0(Bundle bundle) {
        return Math.max(0, bundle.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0));
    }

    public static S2.a c(C0720b c0720b) {
        return new S2.a.d().b(c0720b.f3195a).c(c0720b.f3196b).d(c0720b.f3197c).a();
    }

    private static long c0(S2.v vVar, long j10) {
        return vVar.e(j10 == -9223372036854775807L ? null : Long.valueOf(j10));
    }

    public static int d(S2.v vVar, S2.m mVar, long j10) {
        return G6.c(e(vVar, mVar, j10), j(mVar));
    }

    private static Bitmap d0(S2.m mVar, String... strArr) {
        for (String str : strArr) {
            if (mVar.a(str)) {
                return mVar.c(str);
            }
        }
        return null;
    }

    public static long e(S2.v vVar, S2.m mVar, long j10) {
        long jD = vVar == null ? 0L : vVar.d();
        long jG = g(vVar, mVar, j10);
        long j11 = j(mVar);
        return j11 == -9223372036854775807L ? Math.max(jG, jD) : G1.Y.s(jD, jG, j11);
    }

    private static String e0(S2.m mVar, String... strArr) {
        for (String str : strArr) {
            if (mVar.a(str)) {
                return mVar.h(str);
            }
        }
        return null;
    }

    private static byte[] f(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static Object f0(Future future, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = false;
        long j11 = j10;
        while (true) {
            try {
                try {
                    Object obj = future.get(j11, TimeUnit.MILLISECONDS);
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    return obj;
                } catch (InterruptedException unused) {
                    z10 = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= j10) {
                        throw new TimeoutException();
                    }
                    j11 = j10 - jElapsedRealtime2;
                }
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
    }

    public static long g(S2.v vVar, S2.m mVar, long j10) {
        if (vVar == null) {
            return 0L;
        }
        long jC0 = vVar.s() == 3 ? c0(vVar, j10) : vVar.m();
        long j11 = j(mVar);
        return j11 == -9223372036854775807L ? Math.max(0L, jC0) : G1.Y.s(jC0, 0L, j11);
    }

    public static int g0(C0720b c0720b) {
        int iC = c(c0720b).c();
        if (iC == Integer.MIN_VALUE) {
            return 3;
        }
        return iC;
    }

    public static C0733o h(S2.j.e eVar, String str) {
        if (eVar == null) {
            return C0733o.f3263e;
        }
        return new C0733o.b(eVar.d() == 2 ? 1 : 0).f(eVar.c()).h(str).e();
    }

    public static int h0(D1.O o10) {
        if (o10 instanceof C0741x) {
            return 1;
        }
        if (o10 instanceof D1.S) {
            return 2;
        }
        if (!(o10 instanceof D1.P)) {
            return o10 instanceof D1.K ? 6 : 0;
        }
        int iE = ((D1.P) o10).e();
        int i10 = 3;
        if (iE != 3) {
            i10 = 4;
            if (iE != 4) {
                i10 = 5;
                if (iE != 5) {
                    return 0;
                }
            }
        }
        return i10;
    }

    public static int i(S2.j.e eVar) {
        if (eVar == null) {
            return 0;
        }
        return eVar.b();
    }

    private static String i0(int i10, Context context) {
        if (i10 == -100) {
            return context.getString(L6.f14546f);
        }
        if (i10 == 1) {
            return context.getString(L6.f14549i);
        }
        if (i10 == -6) {
            return context.getString(L6.f14553m);
        }
        if (i10 == -5) {
            return context.getString(L6.f14551k);
        }
        if (i10 == -4) {
            return context.getString(L6.f14555o);
        }
        if (i10 == -3) {
            return context.getString(L6.f14543c);
        }
        if (i10 == -2) {
            return context.getString(L6.f14550j);
        }
        switch (i10) {
            case -110:
                return context.getString(L6.f14545e);
            case -109:
                return context.getString(L6.f14547g);
            case -108:
                return context.getString(L6.f14557q);
            case -107:
                return context.getString(L6.f14558r);
            case -106:
                return context.getString(L6.f14552l);
            case -105:
                return context.getString(L6.f14554n);
            case -104:
                return context.getString(L6.f14544d);
            case -103:
                return context.getString(L6.f14556p);
            case -102:
                return context.getString(L6.f14542b);
            default:
                return context.getString(L6.f14548h);
        }
    }

    public static long j(S2.m mVar) {
        if (mVar == null || !mVar.a("android.media.metadata.DURATION")) {
            return -9223372036854775807L;
        }
        long jE = mVar.e("android.media.metadata.DURATION");
        if (jE <= 0) {
            return -9223372036854775807L;
        }
        return jE;
    }

    private static CharSequence j0(String str, D1.G g10) {
        str.getClass();
        switch (str) {
            case "android.media.metadata.ARTIST":
                return g10.f2860b;
            case "android.media.metadata.WRITER":
                return g10.f2884z;
            case "android.media.metadata.DISPLAY_SUBTITLE":
                return g10.f2864f;
            case "android.media.metadata.COMPOSER":
                return g10.f2849A;
            case "android.media.metadata.ALBUM":
                return g10.f2861c;
            case "android.media.metadata.TITLE":
                return g10.f2859a;
            case "android.media.metadata.ALBUM_ARTIST":
                return g10.f2862d;
            default:
                return null;
        }
    }

    private static long k(int i10) {
        switch (i10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                throw new IllegalArgumentException("Unrecognized FolderType: " + i10);
        }
    }

    private static boolean k0(long j10, long j11) {
        return (j10 & j11) != 0;
    }

    private static int l(long j10) {
        if (j10 == 0) {
            return 0;
        }
        if (j10 == 1) {
            return 1;
        }
        if (j10 == 2) {
            return 2;
        }
        if (j10 == 3) {
            return 3;
        }
        if (j10 == 4) {
            return 4;
        }
        if (j10 == 5) {
            return 5;
        }
        return j10 == 6 ? 6 : 0;
    }

    public static boolean m(S2.j.e eVar) {
        return eVar != null && eVar.b() == 0;
    }

    private static boolean n(S2.v vVar, S2.m mVar, long j10) {
        long j11 = j(mVar);
        return j11 != -9223372036854775807L && g(vVar, mVar, j10) >= j11;
    }

    public static boolean o(S2.v vVar) {
        return vVar != null && vVar.s() == 3;
    }

    public static boolean p(S2.m mVar) {
        return (mVar == null || mVar.e("android.media.metadata.ADVERTISEMENT") == 0) ? false : true;
    }

    public static int q(int i10) {
        if (i10 == -110) {
            return 8;
        }
        if (i10 == -109) {
            return 11;
        }
        if (i10 == -6) {
            return 2;
        }
        if (i10 == -2) {
            return 1;
        }
        if (i10 == 1) {
            return 10;
        }
        switch (i10) {
            case -107:
                return 9;
            case -106:
                return 7;
            case -105:
                return 6;
            case -104:
                return 5;
            case -103:
                return 4;
            case -102:
                return 3;
            default:
                return 0;
        }
    }

    public static int r(D1.L l10) {
        return q(l10.f2936q);
    }

    public static AbstractC1937u s(S2.v vVar, D1.N.b bVar, Bundle bundle) {
        if (vVar == null) {
            return AbstractC1937u.F();
        }
        List<S2.v.d> listF = vVar.f();
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        for (S2.v.d dVar : listF) {
            String strB = dVar.b();
            Bundle bundleD = dVar.d();
            C1269b.C0207b c0207bC = new C1269b.C0207b(bundleD != null ? bundleD.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0) : 0, dVar.e()).g(new O6(strB, bundleD == null ? Bundle.EMPTY : bundleD)).b(dVar.f()).c(true);
            String string = bundleD != null ? bundleD.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT") : null;
            if (string != null) {
                Uri uri = Uri.parse(string);
                String scheme = uri.getScheme();
                if (Objects.equals(scheme, "content") || Objects.equals(scheme, "android.resource")) {
                    c0207bC.e(uri);
                }
            }
            aVar.a(c0207bC.a());
        }
        return C1269b.i(aVar.k(), bVar, bundle);
    }

    public static S2.l t(D1.A a10, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        S2.l.c cVarF = new S2.l.c().f(a10.f2668a.equals("") ? null : a10.f2668a);
        D1.G g10 = a10.f2672e;
        if (bitmap != null) {
            cVarF.d(bitmap);
        }
        Bundle bundle = g10.f2857I;
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        Integer num = g10.f2874p;
        boolean z10 = (num == null || num.intValue() == -1) ? false : true;
        boolean z11 = g10.f2856H != null;
        if (z10 || z11) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (z10) {
                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", k(((Integer) AbstractC0879a.e(g10.f2874p)).intValue()));
            }
            if (z11) {
                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", ((Integer) AbstractC0879a.e(g10.f2856H)).intValue());
            }
        }
        if (!g10.f2858J.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(g10.f2858J));
        }
        CharSequence charSequence3 = g10.f2863e;
        if (charSequence3 != null) {
            charSequence = g10.f2864f;
            charSequence2 = g10.f2865g;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", g10.f2859a);
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i10 = 0;
            int i11 = 0;
            while (i10 < 3) {
                String[] strArr = S2.m.f16040t;
                if (i11 >= strArr.length) {
                    break;
                }
                int i12 = i11 + 1;
                CharSequence charSequenceJ0 = j0(strArr[i11], g10);
                if (!TextUtils.isEmpty(charSequenceJ0)) {
                    charSequenceArr[i10] = charSequenceJ0;
                    i10++;
                }
                i11 = i12;
            }
            charSequence3 = charSequenceArr[0];
            charSequence = charSequenceArr[1];
            charSequence2 = charSequenceArr[2];
        }
        return cVarF.i(charSequence3).h(charSequence).b(charSequence2).e(g10.f2871m).g(a10.f2675h.f2784a).c(bundle).a();
    }

    public static D1.A u(S2.l lVar) {
        AbstractC0879a.e(lVar);
        return v(lVar, false, true);
    }

    private static D1.A v(S2.l lVar, boolean z10, boolean z11) {
        String strG = lVar.g();
        D1.A.c cVar = new D1.A.c();
        if (strG == null) {
            strG = "";
        }
        return cVar.c(strG).e(new D1.A.i.a().f(lVar.h()).d()).d(B(lVar, 0, z10, z11)).a();
    }

    public static D1.A w(S2.m mVar, int i10) {
        return y(mVar.h("android.media.metadata.MEDIA_ID"), mVar, i10);
    }

    public static D1.A x(S2.n.h hVar) {
        return u(hVar.c());
    }

    public static D1.A y(String str, S2.m mVar, int i10) {
        D1.A.c cVar = new D1.A.c();
        if (str != null) {
            cVar.c(str);
        }
        String strH = mVar.h("android.media.metadata.MEDIA_URI");
        if (strH != null) {
            cVar.e(new D1.A.i.a().f(Uri.parse(strH)).d());
        }
        cVar.d(C(mVar, i10));
        return cVar.a();
    }

    public static List z(D1.V v10) {
        ArrayList arrayList = new ArrayList();
        D1.V.d dVar = new D1.V.d();
        for (int i10 = 0; i10 < v10.t(); i10++) {
            arrayList.add(v10.r(i10, dVar).f3021c);
        }
        return arrayList;
    }

    public static int M(boolean z10) {
        return z10 ? 1 : 0;
    }
}
