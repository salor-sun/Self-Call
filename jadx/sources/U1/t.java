package U1;

import D1.C0729k;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import L1.C0966c;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f17328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f17334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f17335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f17336l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f17339o = -3.4028235E38f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17337m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17338n = -1;

    t(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f17325a = (String) AbstractC0879a.e(str);
        this.f17326b = str2;
        this.f17327c = str3;
        this.f17328d = codecCapabilities;
        this.f17332h = z10;
        this.f17333i = z11;
        this.f17334j = z12;
        this.f17329e = z13;
        this.f17330f = z14;
        this.f17331g = z15;
        this.f17335k = z16;
        this.f17336l = D1.I.t(str2);
    }

    private static boolean A() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO") || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO");
    }

    private static boolean B(String str) {
        return false;
    }

    private static boolean C(String str, int i10) {
        if (!"video/hevc".equals(str) || 2 != i10) {
            return false;
        }
        String str2 = Build.DEVICE;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    private static boolean D(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    public static t E(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new t(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !i(codecCapabilities) || B(str)) ? false : true, codecCapabilities != null && u(codecCapabilities), z14 || (codecCapabilities != null && t(codecCapabilities)), n(codecCapabilities));
    }

    private static int a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((Build.VERSION.SDK_INT >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        AbstractC0899v.i("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + "]");
        return i11;
    }

    private static Point b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Y.n(i10, widthAlignment) * widthAlignment, Y.n(i11, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointB = b(videoCapabilities, i10, i11);
        int i12 = pointB.x;
        int i13 = pointB.y;
        if (d10 == -1.0d || d10 < 1.0d) {
            return videoCapabilities.isSizeSupported(i12, i13);
        }
        double dFloor = Math.floor(d10);
        if (!videoCapabilities.areSizeAndRateSupported(i12, i13, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i12, i13);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    private float f(int i10, int i11) {
        float f10 = 1024.0f;
        if (v(i10, i11, 1024.0f)) {
            return 1024.0f;
        }
        float f11 = 0.0f;
        while (true) {
            float f12 = f10 - f11;
            if (Math.abs(f12) <= 5.0f) {
                return f11;
            }
            float f13 = (f12 / 2.0f) + f11;
            if (v(i10, i11, f13)) {
                f11 = f13;
            } else {
                f10 = f13;
            }
        }
    }

    private static boolean i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean l(C0739v c0739v, boolean z10) {
        Pair pairI = N.i(c0739v);
        String str = c0739v.f3357o;
        if (str != null && str.equals("video/mv-hevc")) {
            String strU = D1.I.u(this.f17327c);
            if (strU.equals("video/mv-hevc")) {
                return true;
            }
            if (strU.equals("video/hevc")) {
                pairI = N.q(c0739v);
            }
        }
        if (pairI == null) {
            return true;
        }
        int iIntValue = ((Integer) pairI.first).intValue();
        int iIntValue2 = ((Integer) pairI.second).intValue();
        if ("video/dolby-vision".equals(c0739v.f3357o)) {
            String str2 = this.f17326b;
            str2.getClass();
            switch (str2) {
                case "video/av01":
                case "video/hevc":
                    iIntValue2 = 0;
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    iIntValue2 = 0;
                    break;
            }
        }
        if (!this.f17336l && iIntValue != 42) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : h()) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z10) && !C(this.f17326b, iIntValue))) {
                return true;
            }
        }
        x("codec.profileLevel, " + c0739v.f3353k + ", " + this.f17327c);
        return false;
    }

    private boolean m(C0739v c0739v) {
        return (Objects.equals(c0739v.f3357o, "audio/flac") && c0739v.f3334I == 22 && Build.VERSION.SDK_INT < 34 && this.f17325a.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static boolean n(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !A();
    }

    private boolean r(C0739v c0739v) {
        return this.f17326b.equals(c0739v.f3357o) || this.f17326b.equals(N.f(c0739v));
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean u(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void w(String str) {
        AbstractC0899v.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f17325a + ", " + this.f17326b + "] [" + Y.f6144e + "]");
    }

    private void x(String str) {
        AbstractC0899v.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f17325a + ", " + this.f17326b + "] [" + Y.f6144e + "]");
    }

    private static boolean y(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean z(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public Point c(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17328d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return b(videoCapabilities, i10, i11);
    }

    public C0966c e(C0739v c0739v, C0739v c0739v2) {
        C0739v c0739v3;
        C0739v c0739v4;
        int i10;
        int i11 = !Objects.equals(c0739v.f3357o, c0739v2.f3357o) ? 8 : 0;
        if (this.f17336l) {
            if (c0739v.f3326A != c0739v2.f3326A) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            }
            boolean z10 = (c0739v.f3364v == c0739v2.f3364v && c0739v.f3365w == c0739v2.f3365w) ? false : true;
            if (!this.f17329e && z10) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
            if ((!C0729k.i(c0739v.f3330E) || !C0729k.i(c0739v2.f3330E)) && !Objects.equals(c0739v.f3330E, c0739v2.f3330E)) {
                i11 |= 2048;
            }
            if (z(this.f17325a) && !c0739v.h(c0739v2)) {
                i11 |= 2;
            }
            int i12 = c0739v.f3366x;
            if (i12 != -1 && (i10 = c0739v.f3367y) != -1 && i12 == c0739v2.f3366x && i10 == c0739v2.f3367y && z10) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C0966c(this.f17325a, c0739v, c0739v2, c0739v.h(c0739v2) ? 3 : 2, 0);
            }
            c0739v3 = c0739v;
            c0739v4 = c0739v2;
        } else {
            c0739v3 = c0739v;
            c0739v4 = c0739v2;
            if (c0739v3.f3332G != c0739v4.f3332G) {
                i11 |= 4096;
            }
            if (c0739v3.f3333H != c0739v4.f3333H) {
                i11 |= 8192;
            }
            if (c0739v3.f3334I != c0739v4.f3334I) {
                i11 |= 16384;
            }
            if (i11 == 0 && "audio/mp4a-latm".equals(this.f17326b)) {
                Pair pairI = N.i(c0739v3);
                Pair pairI2 = N.i(c0739v4);
                if (pairI != null && pairI2 != null) {
                    int iIntValue = ((Integer) pairI.first).intValue();
                    int iIntValue2 = ((Integer) pairI2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C0966c(this.f17325a, c0739v3, c0739v4, 3, 0);
                    }
                }
            }
            if (!c0739v3.h(c0739v4)) {
                i11 |= 32;
            }
            if (y(this.f17326b)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C0966c(this.f17325a, c0739v3, c0739v4, 1, 0);
            }
        }
        return new C0966c(this.f17325a, c0739v3, c0739v4, 0, i11);
    }

    public float g(int i10, int i11) {
        if (!this.f17336l) {
            return -3.4028235E38f;
        }
        float f10 = this.f17339o;
        if (f10 != -3.4028235E38f && this.f17337m == i10 && this.f17338n == i11) {
            return f10;
        }
        float f11 = f(i10, i11);
        this.f17339o = f11;
        this.f17337m = i10;
        this.f17338n = i11;
        return f11;
    }

    public MediaCodecInfo.CodecProfileLevel[] h() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17328d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean j(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17328d;
        if (codecCapabilities == null) {
            x("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            x("channelCount.aCaps");
            return false;
        }
        if (a(this.f17325a, this.f17326b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        x("channelCount.support, " + i10);
        return false;
    }

    public boolean k(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17328d;
        if (codecCapabilities == null) {
            x("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            x("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        x("sampleRate.support, " + i10);
        return false;
    }

    public boolean o(C0739v c0739v) {
        return r(c0739v) && l(c0739v, false) && m(c0739v);
    }

    public boolean p(C0739v c0739v) {
        int i10;
        int i11;
        if (!r(c0739v) || !l(c0739v, true) || !m(c0739v)) {
            return false;
        }
        if (!this.f17336l) {
            int i12 = c0739v.f3333H;
            return (i12 == -1 || k(i12)) && ((i10 = c0739v.f3332G) == -1 || j(i10));
        }
        int i13 = c0739v.f3364v;
        if (i13 <= 0 || (i11 = c0739v.f3365w) <= 0) {
            return true;
        }
        return v(i13, i11, c0739v.f3368z);
    }

    public boolean q() {
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(this.f17326b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : h()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean s(C0739v c0739v) {
        if (this.f17336l) {
            return this.f17329e;
        }
        Pair pairI = N.i(c0739v);
        return pairI != null && ((Integer) pairI.first).intValue() == 42;
    }

    public String toString() {
        return this.f17325a;
    }

    public boolean v(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f17328d;
        if (codecCapabilities == null) {
            x("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            x("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iC = z.c(videoCapabilities, i10, i11, d10);
            if (iC == 2) {
                return true;
            }
            if (iC == 1) {
                x("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!d(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !D(this.f17325a) || !d(videoCapabilities, i11, i10, d10)) {
                x("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            w("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }
}
