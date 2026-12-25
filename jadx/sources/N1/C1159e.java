package N1;

import D1.C0720b;
import D1.C0739v;
import G1.AbstractC0879a;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;
import p023b8.AbstractC1939w;

/* JADX INFO: renamed from: N1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1159e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1159e f11301c = new C1159e(AbstractC1937u.G(C0160e.f11306d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC1937u f11302d = AbstractC1937u.I(2, 5, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC1938v f11303e = new AbstractC1938v.a().f(5, 6).f(17, 6).f(7, 6).f(30, 10).f(18, 6).f(6, 8).f(8, 8).f(14, 8).c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f11304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11305b;

    /* JADX INFO: renamed from: N1.e$b */
    private static final class b {
        private static AbstractC1939w a() {
            AbstractC1939w.a aVarI = new AbstractC1939w.a().i(8, 7);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                aVarI.i(26, 27);
            }
            if (i10 >= 33) {
                aVarI.a(30);
            }
            return aVarI.l();
        }

        public static boolean b(AudioManager audioManager, C1164j c1164j) {
            AudioDeviceInfo[] devices = c1164j == null ? ((AudioManager) AbstractC0879a.e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{c1164j.f11333a};
            AbstractC1939w abstractC1939wA = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (abstractC1939wA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: N1.e$c */
    private static final class c {
        public static AbstractC1937u a(C0720b c0720b) {
            AbstractC1937u.a aVarS = AbstractC1937u.s();
            p023b8.Y it = C1159e.f11303e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= G1.Y.N(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c0720b.b().f3202a)) {
                    aVarS.a(num);
                }
            }
            aVarS.a(2);
            return aVarS.k();
        }

        public static int b(int i10, int i11, C0720b c0720b) {
            for (int i12 = 10; i12 > 0; i12--) {
                int iP = G1.Y.P(i12);
                if (iP != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(iP).build(), c0720b.b().f3202a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: N1.e$d */
    private static final class d {
        public static C1159e a(AudioManager audioManager, C0720b c0720b) {
            return new C1159e(C1159e.c(audioManager.getDirectProfilesForAttributes(c0720b.b().f3202a)));
        }

        public static C1164j b(AudioManager audioManager, C0720b c0720b) {
            List audioDevicesForAttributes = ((AudioManager) AbstractC0879a.e(audioManager)).getAudioDevicesForAttributes(c0720b.b().f3202a);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new C1164j((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        }
    }

    private static boolean b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1937u c(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(p066e8.f.c(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileA = AbstractC1155a.a(list.get(i10));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (G1.Y.K0(format) || f11303e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) AbstractC0879a.e((Set) map.get(Integer.valueOf(format)))).addAll(p066e8.f.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(p066e8.f.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (Map.Entry entry : map.entrySet()) {
            aVarS.a(new C0160e(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return aVarS.k();
    }

    private static AbstractC1937u d(int[] iArr, int i10) {
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarS.a(new C0160e(i11, i10));
        }
        return aVarS.k();
    }

    static C1159e e(Context context, C0720b c0720b, C1164j c1164j) {
        return f(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c0720b, c1164j);
    }

    static C1159e f(Context context, Intent intent, C0720b c0720b, C1164j c1164j) {
        AudioManager audioManagerC = E1.m.c(context);
        if (c1164j == null) {
            c1164j = Build.VERSION.SDK_INT >= 33 ? d.b(audioManagerC, c0720b) : null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && (G1.Y.O0(context) || G1.Y.H0(context))) {
            return d.a(audioManagerC, c0720b);
        }
        if (b.b(audioManagerC, c1164j)) {
            return f11301c;
        }
        AbstractC1939w.a aVar = new AbstractC1939w.a();
        aVar.a(2);
        if (i10 >= 29 && (G1.Y.O0(context) || G1.Y.H0(context))) {
            aVar.j(c.a(c0720b));
            return new C1159e(d(p066e8.f.o(aVar.l()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.j(f11302d);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C1159e(d(p066e8.f.o(aVar.l()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.j(p066e8.f.c(intArrayExtra));
        }
        return new C1159e(d(p066e8.f.o(aVar.l()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    private static int g(int i10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(Build.DEVICE) && i10 == 1) {
            i10 = 2;
        }
        return G1.Y.P(i10);
    }

    static Uri i() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1159e)) {
            return false;
        }
        C1159e c1159e = (C1159e) obj;
        return G1.Y.v(this.f11304a, c1159e.f11304a) && this.f11305b == c1159e.f11305b;
    }

    public Pair h(C0739v c0739v, C0720b c0720b) {
        int iF = D1.I.f((String) AbstractC0879a.e(c0739v.f3357o), c0739v.f3353k);
        if (!f11303e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !k(18)) {
            iF = 6;
        } else if ((iF == 8 && !k(8)) || (iF == 30 && !k(30))) {
            iF = 7;
        }
        if (!k(iF)) {
            return null;
        }
        C0160e c0160e = (C0160e) AbstractC0879a.e((C0160e) this.f11304a.get(iF));
        int iB = c0739v.f3332G;
        if (iB == -1 || iF == 18) {
            int i10 = c0739v.f3333H;
            if (i10 == -1) {
                i10 = 48000;
            }
            iB = c0160e.b(i10, c0720b);
        } else if (!c0739v.f3357o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!c0160e.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iG = g(iB);
        if (iG == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iG));
    }

    public int hashCode() {
        return this.f11305b + (G1.Y.w(this.f11304a) * 31);
    }

    public boolean j(C0739v c0739v, C0720b c0720b) {
        return h(c0739v, c0720b) != null;
    }

    public boolean k(int i10) {
        return G1.Y.t(this.f11304a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f11305b + ", audioProfiles=" + this.f11304a + "]";
    }

    private C1159e(List list) {
        this.f11304a = new SparseArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C0160e c0160e = (C0160e) list.get(i10);
            this.f11304a.put(c0160e.f11307a, c0160e);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f11304a.size(); i11++) {
            iMax = Math.max(iMax, ((C0160e) this.f11304a.valueAt(i11)).f11308b);
        }
        this.f11305b = iMax;
    }

    /* JADX INFO: renamed from: N1.e$e, reason: collision with other inner class name */
    private static final class C0160e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0160e f11306d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AbstractC1939w f11309c;

        static {
            f11306d = Build.VERSION.SDK_INT >= 33 ? new C0160e(2, a(10)) : new C0160e(2, 10);
        }

        public C0160e(int i10, Set set) {
            this.f11307a = i10;
            AbstractC1939w abstractC1939wY = AbstractC1939w.y(set);
            this.f11309c = abstractC1939wY;
            p023b8.Y it = abstractC1939wY.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.f11308b = iMax;
        }

        private static AbstractC1939w a(int i10) {
            AbstractC1939w.a aVar = new AbstractC1939w.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.a(Integer.valueOf(G1.Y.P(i11)));
            }
            return aVar.l();
        }

        public int b(int i10, C0720b c0720b) {
            if (this.f11309c != null) {
                return this.f11308b;
            }
            return Build.VERSION.SDK_INT >= 29 ? c.b(this.f11307a, i10, c0720b) : ((Integer) AbstractC0879a.e((Integer) C1159e.f11303e.getOrDefault(Integer.valueOf(this.f11307a), 0))).intValue();
        }

        public boolean c(int i10) {
            if (this.f11309c == null) {
                return i10 <= this.f11308b;
            }
            int iP = G1.Y.P(i10);
            if (iP == 0) {
                return false;
            }
            return this.f11309c.contains(Integer.valueOf(iP));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0160e)) {
                return false;
            }
            C0160e c0160e = (C0160e) obj;
            return this.f11307a == c0160e.f11307a && this.f11308b == c0160e.f11308b && Objects.equals(this.f11309c, c0160e.f11309c);
        }

        public int hashCode() {
            int i10 = ((this.f11307a * 31) + this.f11308b) * 31;
            AbstractC1939w abstractC1939w = this.f11309c;
            return i10 + (abstractC1939w == null ? 0 : abstractC1939w.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f11307a + ", maxChannelCount=" + this.f11308b + ", channelMasks=" + this.f11309c + "]";
        }

        public C0160e(int i10, int i11) {
            this.f11307a = i10;
            this.f11308b = i11;
            this.f11309c = null;
        }
    }
}
