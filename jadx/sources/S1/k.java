package S1;

import B2.p;
import D1.AbstractC0728j;
import D1.C0734p;
import D1.C0739v;
import D1.H;
import D1.I;
import D1.J;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.O;
import G1.Y;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p046d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class k implements o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f15872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f15873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f15828c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f15830d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f15832e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f15834f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f15836g = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f15838h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f15840i = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f15842j = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f15844k = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f15846l = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f15848m = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f15850n = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f15852o = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f15854p = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f15856q = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f15858r = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f15860s = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f15862t = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f15864u = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f15866v = c("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Pattern f15868w = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Pattern f15869x = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f15870y = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f15871z = c("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Pattern f15800A = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Pattern f15801B = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Pattern f15802C = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Pattern f15803D = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Pattern f15804E = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Pattern f15805F = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Pattern f15806G = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Pattern f15807H = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Pattern f15808I = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Pattern f15809J = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final Pattern f15810K = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final Pattern f15811L = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Pattern f15812M = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Pattern f15813N = Pattern.compile("URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final Pattern f15814O = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final Pattern f15815P = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final Pattern f15816Q = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final Pattern f15817R = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Pattern f15818S = Pattern.compile("NAME=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final Pattern f15819T = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final Pattern f15820U = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final Pattern f15821V = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final Pattern f15822W = c("AUTOSELECT");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final Pattern f15823X = c("DEFAULT");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Pattern f15824Y = c("FORCED");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Pattern f15825Z = c("INDEPENDENT");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final Pattern f15826a0 = c("GAP");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Pattern f15827b0 = c("PRECISE");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final Pattern f15829c0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final Pattern f15831d0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final Pattern f15833e0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Pattern f15835f0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Pattern f15837g0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Pattern f15839h0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Pattern f15841i0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final Pattern f15843j0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Pattern f15845k0 = c("END-ON-NEXT");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Pattern f15847l0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final Pattern f15849m0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final Pattern f15851n0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Pattern f15853o0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final Pattern f15855p0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final Pattern f15857q0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final Pattern f15859r0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Pattern f15861s0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f15863t0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f15865u0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Pattern f15867v0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public static final class a extends IOException {
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedReader f15874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue f15875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f15876c;

        public b(Queue queue, BufferedReader bufferedReader) {
            this.f15875b = queue;
            this.f15874a = bufferedReader;
        }

        public boolean a() throws IOException {
            String strTrim;
            if (this.f15876c != null) {
                return true;
            }
            if (!this.f15875b.isEmpty()) {
                this.f15876c = (String) AbstractC0879a.e((String) this.f15875b.poll());
                return true;
            }
            do {
                String line = this.f15874a.readLine();
                this.f15876c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f15876c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f15876c;
            this.f15876c = null;
            return str;
        }
    }

    public k() {
        this(i.f15776n, null);
    }

    private static f.h A(String str) {
        double dT = t(str, f15864u, -9.223372036854776E18d);
        long j10 = dT == -9.223372036854776E18d ? -9223372036854775807L : (long) (dT * 1000000.0d);
        boolean zS = s(str, f15866v, false);
        double dT2 = t(str, f15869x, -9.223372036854776E18d);
        long j11 = dT2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dT2 * 1000000.0d);
        double dT3 = t(str, f15870y, -9.223372036854776E18d);
        return new f.h(j10, zS, j11, dT3 != -9.223372036854776E18d ? (long) (dT3 * 1000000.0d) : -9223372036854775807L, s(str, f15871z, false));
    }

    private static String B(String str, Pattern pattern, Map map) throws J {
        String strX = x(str, pattern, map);
        if (strX != null) {
            return strX;
        }
        throw J.c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    private static long C(String str, Pattern pattern) {
        return new BigDecimal(B(str, pattern, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
    }

    private static String D(String str, Map map) {
        Matcher matcher = f15865u0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int E(BufferedReader bufferedReader, boolean z10, int i10) throws IOException {
        while (i10 != -1 && Character.isWhitespace(i10) && (z10 || !Y.M0(i10))) {
            i10 = bufferedReader.read();
        }
        return i10;
    }

    private static boolean b(BufferedReader bufferedReader) throws IOException {
        int i10 = bufferedReader.read();
        if (i10 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i10 = bufferedReader.read();
        }
        int iE = E(bufferedReader, true, i10);
        for (int i11 = 0; i11 < 7; i11++) {
            if (iE != "#EXTM3U".charAt(i11)) {
                return false;
            }
            iE = bufferedReader.read();
        }
        return Y.M0(E(bufferedReader, false, iE));
    }

    private static Pattern c(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    private static C0734p d(String str, C0734p.b[] bVarArr) {
        C0734p.b[] bVarArr2 = new C0734p.b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            bVarArr2[i10] = bVarArr[i10].b(null);
        }
        return new C0734p(str, bVarArr2);
    }

    private static String e(long j10, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j10);
    }

    private static i.b f(ArrayList arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            i.b bVar = (i.b) arrayList.get(i10);
            if (str.equals(bVar.f15794d)) {
                return bVar;
            }
        }
        return null;
    }

    private static i.b g(ArrayList arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            i.b bVar = (i.b) arrayList.get(i10);
            if (str.equals(bVar.f15795e)) {
                return bVar;
            }
        }
        return null;
    }

    private static i.b h(ArrayList arrayList, String str) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            i.b bVar = (i.b) arrayList.get(i10);
            if (str.equals(bVar.f15793c)) {
                return bVar;
            }
        }
        return null;
    }

    private static boolean i(String str, String str2, String str3, String str4) {
        if (!I.p(str2, str3)) {
            return false;
        }
        if (str3 == null) {
            return true;
        }
        if (str == null || str4 == null) {
            return false;
        }
        return (!str.equals("PQ") || str4.equals("db1p")) && (!str.equals("SDR") || str4.equals("db2g")) && (!str.equals("HLG") || str4.startsWith("db4"));
    }

    private static f.b k(String str, String str2, Map map) {
        String str3 = str2 + "=";
        int iIndexOf = str.indexOf(str3) + str3.length();
        String strSubstring = str.substring(iIndexOf, (str.length() == iIndexOf + 1 ? 1 : 2) + iIndexOf);
        if (strSubstring.startsWith("\"")) {
            return new f.b(str2, B(str, Pattern.compile(str2 + "=\"((?:.|\f)+?)\""), map), 0);
        }
        if (strSubstring.equals("0x") || strSubstring.equals("0X")) {
            return new f.b(str2, B(str, Pattern.compile(str2 + "=(0[xX][A-F0-9]+)"), map), 1);
        }
        return new f.b(str2, l(str, Pattern.compile(str2 + "=([\\d\\.]+)\\b")));
    }

    private static double l(String str, Pattern pattern) {
        return Double.parseDouble(B(str, pattern, Collections.EMPTY_MAP));
    }

    private static C0734p.b m(String str, String str2, Map map) throws J {
        String strW = w(str, f15812M, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strB = B(str, f15813N, map);
            return new C0734p.b(AbstractC0728j.f3239d, "video/mp4", Base64.decode(strB.substring(strB.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new C0734p.b(AbstractC0728j.f3239d, "hls", Y.y0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strW)) {
            return null;
        }
        String strB2 = B(str, f15813N, map);
        byte[] bArrDecode = Base64.decode(strB2.substring(strB2.indexOf(44)), 0);
        UUID uuid = AbstractC0728j.f3240e;
        return new C0734p.b(uuid, "video/mp4", p.a(uuid, bArrDecode));
    }

    private static String n(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    private static int o(String str, Pattern pattern) {
        return Integer.parseInt(B(str, pattern, Collections.EMPTY_MAP));
    }

    private static long p(String str, Pattern pattern) {
        return Long.parseLong(B(str, pattern, Collections.EMPTY_MAP));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 29541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private static S1.f q(S1.i r91, S1.f r92, S1.k.b r93, java.lang.String r94) {
        /*
            Method dump skipped, instruction units count: 2954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.k.q(S1.i, S1.f, S1.k$b, java.lang.String):S1.f");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:168:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0155  */
    /* JADX WARN: Code duplicated, block: B:47:0x015c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0170  */
    /* JADX WARN: Code duplicated, block: B:51:0x0179  */
    /* JADX WARN: Code duplicated, block: B:56:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x019c  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01da  */
    /* JADX WARN: Code duplicated, block: B:72:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0366  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x015c, please report this as an issue */
    private static i r(b bVar, String str) throws J {
        ArrayList arrayList;
        String strG;
        ArrayList arrayList2;
        int i10;
        String str2;
        String strG2;
        int i11;
        String str3;
        String str4;
        String strW;
        String strX;
        int i12;
        int i13;
        String strX2;
        float f10;
        Uri uriG;
        Uri uri;
        ArrayList arrayList3;
        int i14;
        int i15;
        int i16;
        String strX3;
        String str5 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            ArrayList arrayList12 = arrayList8;
            if (!bVar.a()) {
                ArrayList arrayList13 = arrayList9;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList6;
                ArrayList arrayList16 = arrayList7;
                ArrayList arrayList17 = arrayList11;
                ArrayList arrayList18 = arrayList10;
                boolean z12 = z11;
                ArrayList arrayList19 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                    i.b bVar2 = (i.b) arrayList4.get(i17);
                    if (hashSet.add(bVar2.f15791a)) {
                        AbstractC0879a.g(bVar2.f15792b.f3354l == null);
                        arrayList19.add(bVar2.a(bVar2.f15792b.b().r0(new H(new R1.h(null, null, (List) AbstractC0879a.e((ArrayList) map.get(bVar2.f15791a))))).P()));
                    }
                }
                ArrayList arrayList20 = null;
                C0739v c0739vP = null;
                int i18 = 0;
                while (i18 < arrayList13.size()) {
                    ArrayList arrayList21 = arrayList13;
                    String str6 = (String) arrayList21.get(i18);
                    String strB = B(str6, f15819T, map2);
                    String strB2 = B(str6, f15818S, map2);
                    C0739v.b bVar3 = new C0739v.b();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strB);
                    ArrayList arrayList22 = arrayList20;
                    sb2.append(":");
                    sb2.append(strB2);
                    C0739v.b bVarN0 = bVar3.j0(sb2.toString()).l0(strB2).W("application/x-mpegURL").A0(z(str6)).w0(y(str6, map2)).n0(x(str6, f15817R, map2));
                    String strX4 = x(str6, f15813N, map2);
                    Uri uriG2 = strX4 == null ? null : O.g(str5, strX4);
                    ArrayList arrayList23 = arrayList19;
                    H h10 = new H(new R1.h(strB, strB2, Collections.EMPTY_LIST));
                    String strB3 = B(str6, f15815P, map2);
                    strB3.getClass();
                    switch (strB3) {
                        case "SUBTITLES":
                            arrayList = arrayList15;
                            i.b bVarG = g(arrayList4, strB);
                            if (bVarG != null) {
                                String strW2 = Y.W(bVarG.f15792b.f3353k, 3);
                                bVarN0.U(strW2);
                                strG = I.g(strW2);
                            } else {
                                strG = null;
                            }
                            if (strG == null) {
                                strG = "text/vtt";
                            }
                            bVarN0.y0(strG).r0(h10);
                            if (uriG2 != null) {
                                arrayList2 = arrayList16;
                                arrayList2.add(new i.a(uriG2, bVarN0.P(), strB, strB2));
                            } else {
                                arrayList2 = arrayList16;
                                AbstractC0899v.i("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList20 = arrayList22;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList = arrayList15;
                            String strB4 = B(str6, f15821V, map2);
                            if (strB4.startsWith("CC")) {
                                i10 = Integer.parseInt(strB4.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i10 = Integer.parseInt(strB4.substring(7));
                                str2 = "application/cea-708";
                            }
                            ArrayList arrayList24 = arrayList22 == null ? new ArrayList() : arrayList22;
                            bVarN0.y0(str2).Q(i10);
                            arrayList24.add(bVarN0.P());
                            arrayList20 = arrayList24;
                            arrayList2 = arrayList16;
                            break;
                        case "AUDIO":
                            arrayList14 = arrayList14;
                            i.b bVarF = f(arrayList4, strB);
                            if (bVarF != null) {
                                String strW3 = Y.W(bVarF.f15792b.f3353k, 1);
                                bVarN0.U(strW3);
                                strG2 = I.g(strW3);
                            } else {
                                strG2 = null;
                            }
                            String strX5 = x(str6, f15840i, map2);
                            if (strX5 != null) {
                                bVarN0.T(Integer.parseInt(Y.u1(strX5, "/")[0]));
                                if ("audio/eac3".equals(strG2) && strX5.endsWith("/JOC")) {
                                    bVarN0.U("ec+3");
                                    strG2 = "audio/eac3-joc";
                                }
                            }
                            bVarN0.y0(strG2);
                            if (uriG2 != null) {
                                bVarN0.r0(h10);
                                arrayList = arrayList15;
                                arrayList.add(new i.a(uriG2, bVarN0.P(), strB, strB2));
                            } else {
                                arrayList = arrayList15;
                                if (bVarF != null) {
                                    c0739vP = bVarN0.P();
                                }
                            }
                            arrayList2 = arrayList16;
                            arrayList20 = arrayList22;
                            break;
                        case "VIDEO":
                            i.b bVarH = h(arrayList4, strB);
                            if (bVarH != null) {
                                C0739v c0739v = bVarH.f15792b;
                                String strW4 = Y.W(c0739v.f3353k, 2);
                                bVarN0.U(strW4).y0(I.g(strW4)).F0(c0739v.f3364v).h0(c0739v.f3365w).f0(c0739v.f3368z);
                            }
                            if (uriG2 != null) {
                                bVarN0.r0(h10);
                                arrayList14.add(new i.a(uriG2, bVarN0.P(), strB, strB2));
                                break;
                            }
                        default:
                            arrayList2 = arrayList16;
                            arrayList = arrayList15;
                            arrayList20 = arrayList22;
                            break;
                    }
                    i18++;
                    str5 = str;
                    arrayList15 = arrayList;
                    arrayList13 = arrayList21;
                    arrayList16 = arrayList2;
                    arrayList19 = arrayList23;
                }
                return new i(str, arrayList17, arrayList19, arrayList14, arrayList15, arrayList16, arrayList12, c0739vP, z10 ? Collections.EMPTY_LIST : arrayList20, z12, map2, arrayList18);
            }
            String strB5 = bVar.b();
            if (strB5.startsWith("#EXT")) {
                arrayList11.add(strB5);
            }
            boolean zStartsWith = strB5.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (strB5.startsWith("#EXT-X-DEFINE")) {
                map2.put(B(strB5, f15818S, map2), B(strB5, f15829c0, map2));
            } else {
                if (strB5.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList9 = arrayList9;
                    arrayList5 = arrayList5;
                    z11 = true;
                } else if (strB5.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strB5);
                } else if (strB5.startsWith("#EXT-X-SESSION-KEY")) {
                    C0734p.b bVarM = m(strB5, w(strB5, f15811L, "identity", map2), map2);
                    if (bVarM != null) {
                        arrayList10.add(new C0734p(n(B(strB5, f15810K, map2)), bVarM));
                    }
                } else if (strB5.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z10 | strB5.contains("CLOSED-CAPTIONS=NONE");
                    int i19 = zStartsWith ? 16384 : 0;
                    int iO = o(strB5, f15838h);
                    int iU = u(strB5, f15828c, -1);
                    String strX6 = x(strB5, f15842j, map2);
                    boolean z13 = z11;
                    String strX7 = x(strB5, f15844k, map2);
                    String strX8 = x(strB5, f15846l, map2);
                    if (strX8 != null) {
                        String[] strArrT1 = Y.t1(Y.u1(strX8, ",")[0], "/");
                        String str7 = strArrT1[0];
                        if (strArrT1.length > 1) {
                            str4 = strArrT1[1];
                            arrayList9 = arrayList9;
                            arrayList5 = arrayList5;
                            str3 = str7;
                            i11 = 2;
                        } else {
                            str3 = str7;
                            i11 = 2;
                        }
                        strW = Y.W(strX7, i11);
                        if (i(strX6, strW, str3, str4)) {
                            if (str3 == null) {
                                str3 = strW;
                            }
                            strX3 = Y.X(strX7, i11);
                            if (strX3 != null) {
                                strX7 = str3 + "," + strX3;
                            } else {
                                strX7 = str3;
                            }
                        }
                        strX = x(strB5, f15848m, map2);
                        if (strX != null) {
                            String[] strArrT2 = Y.t1(strX, "x");
                            i14 = Integer.parseInt(strArrT2[0]);
                            i15 = Integer.parseInt(strArrT2[1]);
                            if (i14 > 0 || i15 <= 0) {
                                i15 = -1;
                                i16 = -1;
                            } else {
                                i16 = i14;
                            }
                            i13 = i15;
                            i12 = i16;
                        } else {
                            i12 = -1;
                            i13 = -1;
                        }
                        strX2 = x(strB5, f15850n, map2);
                        if (strX2 != null) {
                            f10 = Float.parseFloat(strX2);
                        } else {
                            f10 = -1.0f;
                        }
                        String strX9 = x(strB5, f15830d, map2);
                        String strX10 = x(strB5, f15832e, map2);
                        String strX11 = x(strB5, f15834f, map2);
                        String strX12 = x(strB5, f15836g, map2);
                        if (zStartsWith) {
                            uriG = O.g(str5, B(strB5, f15813N, map2));
                        } else {
                            if (bVar.a()) {
                                throw J.c("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            uriG = O.g(str5, D(bVar.b(), map2));
                        }
                        uri = uriG;
                        arrayList4.add(new i.b(uri, new C0739v.b().i0(arrayList4.size()).W("application/x-mpegURL").U(strX7).S(iU).t0(iO).F0(i12).h0(i13).f0(f10).w0(i19).P(), strX9, strX10, strX11, strX12));
                        arrayList3 = (ArrayList) map.get(uri);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uri, arrayList3);
                        }
                        arrayList3.add(new R1.h.a(iU, iO, strX9, strX10, strX11, strX12));
                        z10 = zContains;
                        z11 = z13;
                    } else {
                        i11 = 2;
                        str3 = null;
                    }
                    str4 = null;
                    strW = Y.W(strX7, i11);
                    if (i(strX6, strW, str3, str4)) {
                        if (str3 == null) {
                            str3 = strW;
                        }
                        strX3 = Y.X(strX7, i11);
                        if (strX3 != null) {
                            strX7 = str3 + "," + strX3;
                        } else {
                            strX7 = str3;
                        }
                    }
                    strX = x(strB5, f15848m, map2);
                    if (strX != null) {
                        String[] strArrT3 = Y.t1(strX, "x");
                        i14 = Integer.parseInt(strArrT3[0]);
                        i15 = Integer.parseInt(strArrT3[1]);
                        if (i14 > 0) {
                            i15 = -1;
                            i16 = -1;
                        } else {
                            i15 = -1;
                            i16 = -1;
                        }
                        i13 = i15;
                        i12 = i16;
                    } else {
                        i12 = -1;
                        i13 = -1;
                    }
                    strX2 = x(strB5, f15850n, map2);
                    if (strX2 != null) {
                        f10 = Float.parseFloat(strX2);
                    } else {
                        f10 = -1.0f;
                    }
                    String strX13 = x(strB5, f15830d, map2);
                    String strX14 = x(strB5, f15832e, map2);
                    String strX15 = x(strB5, f15834f, map2);
                    String strX16 = x(strB5, f15836g, map2);
                    if (zStartsWith) {
                        uriG = O.g(str5, B(strB5, f15813N, map2));
                    } else {
                        if (bVar.a()) {
                            throw J.c("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriG = O.g(str5, D(bVar.b(), map2));
                    }
                    uri = uriG;
                    arrayList4.add(new i.b(uri, new C0739v.b().i0(arrayList4.size()).W("application/x-mpegURL").U(strX7).S(iU).t0(iO).F0(i12).h0(i13).f0(f10).w0(i19).P(), strX13, strX14, strX15, strX16));
                    arrayList3 = (ArrayList) map.get(uri);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(uri, arrayList3);
                    }
                    arrayList3.add(new R1.h.a(iU, iO, strX13, strX14, strX15, strX16));
                    z10 = zContains;
                    z11 = z13;
                }
                arrayList8 = arrayList12;
                arrayList11 = arrayList11;
                arrayList10 = arrayList10;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList9 = arrayList9;
            }
            arrayList9 = arrayList9;
            arrayList5 = arrayList5;
            arrayList8 = arrayList12;
            arrayList11 = arrayList11;
            arrayList10 = arrayList10;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList9 = arrayList9;
        }
    }

    private static boolean s(String str, Pattern pattern, boolean z10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z10;
    }

    private static double t(String str, Pattern pattern, double d10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) AbstractC0879a.e(matcher.group(1))) : d10;
    }

    private static int u(String str, Pattern pattern, int i10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) AbstractC0879a.e(matcher.group(1))) : i10;
    }

    private static long v(String str, Pattern pattern, long j10) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) AbstractC0879a.e(matcher.group(1))) : j10;
    }

    private static String w(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) AbstractC0879a.e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : D(str2, map);
    }

    private static String x(String str, Pattern pattern, Map map) {
        return w(str, pattern, null, map);
    }

    private static int y(String str, Map map) {
        String strX = x(str, f15820U, map);
        if (TextUtils.isEmpty(strX)) {
            return 0;
        }
        String[] strArrT1 = Y.t1(strX, ",");
        int i10 = Y.u(strArrT1, "public.accessibility.describes-video") ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING : 0;
        if (Y.u(strArrT1, "public.accessibility.transcribes-spoken-dialog")) {
            i10 |= 4096;
        }
        if (Y.u(strArrT1, "public.accessibility.describes-music-and-sound")) {
            i10 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        }
        return Y.u(strArrT1, "public.easy-to-read") ? i10 | 8192 : i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int z(String str) {
        boolean zS = s(str, f15823X, false);
        ?? r10 = zS;
        if (s(str, f15824Y, false)) {
            r10 = (zS ? 1 : 0) | 2;
        }
        return s(str, f15822W, false) ? r10 | 4 : r10;
    }

    @Override // d2.o.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public j a(Uri uri, InputStream inputStream) throws J {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!b(bufferedReader)) {
                throw J.c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    Y.p(bufferedReader);
                    throw J.c("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        i iVarR = r(new b(arrayDeque, bufferedReader), uri.toString());
                        Y.p(bufferedReader);
                        return iVarR;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    f fVarQ = q(this.f15872a, this.f15873b, new b(arrayDeque, bufferedReader), uri.toString());
                    Y.p(bufferedReader);
                    return fVarQ;
                }
            }
        } catch (Throwable th) {
            Y.p(bufferedReader);
            throw th;
        }
    }

    public k(i iVar, f fVar) {
        this.f15872a = iVar;
        this.f15873b = fVar;
    }
}
