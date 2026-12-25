package P1;

import B2.p;
import D1.AbstractC0728j;
import D1.C0734p;
import D1.C0739v;
import D1.C0743z;
import D1.I;
import D1.J;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.O;
import G1.Y;
import G1.Z;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p023b8.A;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public class d extends DefaultHandler implements d2.o.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f12660b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f12661c = Pattern.compile("CC([1-4])=.*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f12662d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f12663e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f12664f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f12665a;

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0739v f12666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC1937u f12667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k f12668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12669d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f12670e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f12671f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f12672g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f12673h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final List f12674i;

        public a(C0739v c0739v, List list, k kVar, String str, ArrayList arrayList, ArrayList arrayList2, List list2, List list3, long j10) {
            this.f12666a = c0739v;
            this.f12667b = AbstractC1937u.z(list);
            this.f12668c = kVar;
            this.f12669d = str;
            this.f12670e = arrayList;
            this.f12671f = arrayList2;
            this.f12673h = list2;
            this.f12674i = list3;
            this.f12672g = j10;
        }
    }

    public d() {
        try {
            this.f12665a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    protected static int D(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f12675a) && (str = eVar.f12676b) != null) {
                Matcher matcher = f12661c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                AbstractC0899v.i("MpdParser", "Unable to parse CEA-608 channel number from: " + eVar.f12676b);
            }
        }
        return -1;
    }

    protected static int E(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f12675a) && (str = eVar.f12676b) != null) {
                Matcher matcher = f12662d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                AbstractC0899v.i("MpdParser", "Unable to parse CEA-708 service block number from: " + eVar.f12676b);
            }
        }
        return -1;
    }

    protected static long H(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Y.c1(attributeValue);
    }

    protected static e I(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strU0 = u0(xmlPullParser, "schemeIdUri", "");
        String strU1 = u0(xmlPullParser, "value", null);
        String strU2 = u0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!Z.d(xmlPullParser, str));
        return new e(strU0, strU1, strU2);
    }

    protected static int J(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || attributeValue.length() != 6) {
            return -1;
        }
        int i10 = Integer.parseInt(attributeValue, 16);
        return (8388608 & i10) != 0 ? L(str) : K(i10);
    }

    private static int K(int i10) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = f12663e;
            if (i11 >= iArr.length) {
                break;
            }
            i12 += ((i10 >> i11) & 1) * iArr[i11];
            i11++;
        }
        if (i12 == 0) {
            return -1;
        }
        return i12;
    }

    private static int L(String str) {
        String[] strArrV1 = Y.v1(str);
        if (strArrV1.length == 0) {
            return -1;
        }
        List listF = p009a8.o.d('.').f(p009a8.b.e(strArrV1[0].trim()));
        if (listF.size() != 4 || !((String) listF.get(0)).equals("ac-4")) {
            return -1;
        }
        String str2 = (String) listF.get(3);
        str2.getClass();
        if (str2.equals("03")) {
            return 18;
        }
        return !str2.equals("04") ? -1 : 21;
    }

    protected static int M(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String strE = p009a8.b.e(attributeValue);
        strE.getClass();
        switch (strE) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f800":
                return 5;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    protected static int N(XmlPullParser xmlPullParser) {
        int iX = X(xmlPullParser, "value", -1);
        if (iX <= 0 || iX >= 33) {
            return -1;
        }
        return iX;
    }

    protected static int O(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long P(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Y.d1(attributeValue);
    }

    protected static String Q(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            String str = eVar.f12675a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(eVar.f12676b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(eVar.f12676b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float U(XmlPullParser xmlPullParser, String str, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f10 : Float.parseFloat(attributeValue);
    }

    protected static float V(XmlPullParser xmlPullParser, float f10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f12660b.matcher(attributeValue);
            if (matcher.matches()) {
                int i10 = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i10 / Integer.parseInt(strGroup) : i10;
            }
        }
        return f10;
    }

    protected static int X(XmlPullParser xmlPullParser, String str, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i10 : Integer.parseInt(attributeValue);
    }

    protected static long Z(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if (p009a8.b.a("http://dashif.org/guidelines/last-segment-number", eVar.f12675a)) {
                return Long.parseLong(eVar.f12676b);
            }
        }
        return -1L;
    }

    protected static long a0(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j10 : Long.parseLong(attributeValue);
    }

    private long b(List list, long j10, long j11, int i10, long j12) {
        int iO = i10 >= 0 ? i10 + 1 : (int) Y.o(j12 - j10, j11);
        for (int i11 = 0; i11 < iO; i11++) {
            list.add(m(j10, j11));
            j10 += j11;
        }
        return j10;
    }

    protected static int c0(XmlPullParser xmlPullParser) {
        int iX = X(xmlPullParser, "value", -1);
        if (iX >= 0) {
            int[] iArr = f12664f;
            if (iX < iArr.length) {
                return iArr[iX];
            }
        }
        return -1;
    }

    private static int p(int i10, int i11) {
        if (i10 == -1) {
            return i11;
        }
        if (i11 == -1) {
            return i10;
        }
        AbstractC0879a.g(i10 == i11);
        return i10;
    }

    private static String q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        AbstractC0879a.g(str.equals(str2));
        return str;
    }

    private static void r(ArrayList arrayList) {
        String str;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                str = null;
                break;
            }
            C0734p.b bVar = (C0734p.b) arrayList.get(i10);
            if (AbstractC0728j.f3238c.equals(bVar.f3281r) && (str = bVar.f3282s) != null) {
                arrayList.remove(i10);
                break;
            }
            i10++;
        }
        if (str == null) {
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C0734p.b bVar2 = (C0734p.b) arrayList.get(i11);
            if (AbstractC0728j.f3237b.equals(bVar2.f3281r) && bVar2.f3282s == null) {
                arrayList.set(i11, new C0734p.b(AbstractC0728j.f3238c, str, bVar2.f3283t, bVar2.f3284u));
            }
        }
    }

    private static void s(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0734p.b bVar = (C0734p.b) arrayList.get(size);
            if (!bVar.c()) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (((C0734p.b) arrayList.get(i10)).a(bVar)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    private static long t(long j10, long j11) {
        if (j11 != -9223372036854775807L) {
            j10 = j11;
        }
        if (j10 == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j10;
    }

    private static String u(String str, String str2) {
        if (I.o(str)) {
            return I.c(str2);
        }
        if (I.t(str)) {
            return I.n(str2);
        }
        if (I.s(str) || I.q(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String strG = I.g(str2);
        return "text/vtt".equals(strG) ? "application/x-mp4-vtt" : strG;
    }

    protected static String u0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private boolean v(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    protected static String v0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                w(xmlPullParser);
            }
        } while (!Z.d(xmlPullParser, str));
        return text;
    }

    public static void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (Z.e(xmlPullParser)) {
            int i10 = 1;
            while (i10 != 0) {
                xmlPullParser.next();
                if (Z.e(xmlPullParser)) {
                    i10++;
                } else if (Z.c(xmlPullParser)) {
                    i10--;
                }
            }
        }
    }

    protected int A(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strU0 = u0(xmlPullParser, "schemeIdUri", null);
        strU0.getClass();
        int iN = -1;
        switch (strU0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iN = N(xmlPullParser);
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                iN = J(xmlPullParser, str);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iN = X(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iN = M(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iN = c0(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iN = O(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!Z.d(xmlPullParser, "AudioChannelConfiguration"));
        return iN;
    }

    protected long B(XmlPullParser xmlPullParser, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j10;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List C(XmlPullParser xmlPullParser, List list, boolean z10) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : z10 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i11 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strV0 = v0(xmlPullParser, "BaseURL");
        if (O.c(strV0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strV0;
            }
            return A.j(new b(strV0, attributeValue3, i10, i11));
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            b bVar = (b) list.get(i12);
            String strF = O.f(bVar.f12643a, strV0);
            String str = attributeValue3 == null ? strF : attributeValue3;
            if (z10) {
                i10 = bVar.f12645c;
                i11 = bVar.f12646d;
                str = bVar.f12644b;
            }
            arrayList.add(new b(strF, str, i10, i11));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9 */
    protected Pair F(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? text;
        ?? B10;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            String strE = p009a8.b.e(attributeValue2);
            strE.getClass();
            switch (strE) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = AbstractC0728j.f3238c;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    B10 = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = AbstractC0728j.f3240e;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    B10 = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = AbstractC0728j.f3239d;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    B10 = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strB = Z.b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strB) && !"00000000-0000-0000-0000-000000000000".equals(strB)) {
                        String[] strArrSplit = strB.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                            uuidArr[i10] = UUID.fromString(strArrSplit[i10]);
                        }
                        uuid = AbstractC0728j.f3237b;
                        text = 0;
                        B10 = p.b(uuid, uuidArr, null);
                        break;
                    } else {
                        AbstractC0899v.i("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        uuid2 = uuid;
                        text = uuid2;
                        B10 = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    text = uuid2;
                    B10 = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            text = uuid2;
            B10 = uuid2;
        }
        do {
            xmlPullParser.next();
            if ((Z.f(xmlPullParser, "clearkey:Laurl") || Z.f(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                B10 = B10;
                text = xmlPullParser.getText();
            } else if (Z.f(xmlPullParser, "ms:laurl")) {
                B10 = B10;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (B10 == 0 && Z.g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidF = p.f(bArrDecode);
                if (uuidF == null) {
                    AbstractC0899v.i("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidF;
                    B10 = 0;
                    text = text;
                } else {
                    B10 = bArrDecode;
                    uuid = uuidF;
                    text = text;
                }
            } else if (B10 == 0) {
                UUID uuid3 = AbstractC0728j.f3240e;
                if (uuid3.equals(uuid) && Z.f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    B10 = p.a(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    w(xmlPullParser);
                    B10 = B10;
                    text = text;
                }
            } else {
                w(xmlPullParser);
                B10 = B10;
                text = text;
            }
        } while (!Z.d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new C0734p.b(uuid, text, "video/mp4", B10) : null);
    }

    protected int G(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair R(XmlPullParser xmlPullParser, String str, String str2, long j10, long j11, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jA0 = a0(xmlPullParser, "id", 0L);
        long jA1 = a0(xmlPullParser, "duration", -9223372036854775807L);
        long jA2 = a0(xmlPullParser, "presentationTime", 0L);
        long jL1 = Y.l1(jA1, 1000L, j10);
        long jL2 = Y.l1(jA2 - j11, 1000000L, j10);
        String strU0 = u0(xmlPullParser, "messageData", null);
        byte[] bArrS = S(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jL2);
        if (strU0 != null) {
            bArrS = Y.y0(strU0);
        }
        return Pair.create(lValueOf, d(str, str2, jA0, jL1, bArrS));
    }

    protected byte[] S(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, StandardCharsets.UTF_8.name());
        xmlPullParser.nextToken();
        while (!Z.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i10), xmlPullParser.getAttributeName(i10), xmlPullParser.getAttributeValue(i10));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected f T(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long j10;
        String str;
        String str2;
        XmlPullParser xmlPullParser2;
        String strU0 = u0(xmlPullParser, "schemeIdUri", "");
        String strU1 = u0(xmlPullParser, "value", "");
        long jA0 = a0(xmlPullParser, "timescale", 1L);
        long jA1 = a0(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "Event")) {
                j10 = jA0;
                str = strU1;
                str2 = strU0;
                xmlPullParser2 = xmlPullParser;
                arrayList.add(R(xmlPullParser2, str2, str, j10, jA1, byteArrayOutputStream));
            } else {
                j10 = jA0;
                str = strU1;
                str2 = strU0;
                xmlPullParser2 = xmlPullParser;
                w(xmlPullParser2);
            }
            if (Z.d(xmlPullParser2, "EventStream")) {
                break;
            }
            xmlPullParser = xmlPullParser2;
            strU0 = str2;
            strU1 = str;
            jA0 = j10;
        }
        long[] jArr = new long[arrayList.size()];
        p256s2.a[] aVarArr = new p256s2.a[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            jArr[i10] = ((Long) pair.first).longValue();
            aVarArr[i10] = (p256s2.a) pair.second;
        }
        return e(str2, str, j10, jArr, aVarArr);
    }

    protected i W(XmlPullParser xmlPullParser) {
        return g0(xmlPullParser, "sourceURL", "range");
    }

    protected C0743z Y(XmlPullParser xmlPullParser) {
        return new C0743z(xmlPullParser.getAttributeValue(null, "lang"), v0(xmlPullParser, "Label"));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e0 A[LOOP:0: B:24:0x00a5->B:81:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x019c A[SYNTHETIC] */
    protected c b0(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        long j10;
        ArrayList arrayList5;
        long j11;
        Throwable th;
        long j12;
        d dVar = this;
        boolean zV = dVar.v(dVar.e0(xmlPullParser, "profiles", new String[0]));
        long jH = H(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long jP = P(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jP2 = P(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jP3 = zEquals ? P(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jP4 = zEquals ? P(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jP5 = zEquals ? P(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long jH2 = H(xmlPullParser, "publishTime", -9223372036854775807L);
        long j13 = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListJ = A.j(new b(uri.toString(), uri.toString(), zV ? 1 : Integer.MIN_VALUE, 1));
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        long j14 = zEquals ? -9223372036854775807L : 0L;
        ArrayList arrayList8 = arrayListJ;
        long jB = j13;
        boolean z10 = false;
        boolean z11 = false;
        h hVarF0 = null;
        o oVarZ0 = null;
        Uri uriG = null;
        l lVarT0 = null;
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "BaseURL")) {
                if (!z11) {
                    jB = dVar.B(xmlPullParser, jB);
                    z11 = true;
                }
                arrayList = arrayList8;
                arrayList2 = arrayList6;
                arrayList7.addAll(dVar.C(xmlPullParser, arrayList, zV));
            } else {
                arrayList = arrayList8;
                arrayList2 = arrayList6;
                if (Z.f(xmlPullParser, "ProgramInformation")) {
                    hVarF0 = f0(xmlPullParser);
                } else if (Z.f(xmlPullParser, "UTCTiming")) {
                    oVarZ0 = z0(xmlPullParser);
                } else if (Z.f(xmlPullParser, "Location")) {
                    uriG = O.g(uri.toString(), xmlPullParser.nextText());
                } else {
                    if (Z.f(xmlPullParser, "ServiceDescription")) {
                        lVarT0 = t0(xmlPullParser);
                    } else if (!Z.f(xmlPullParser, "Period") || z10) {
                        arrayList3 = arrayList7;
                        arrayList8 = arrayList;
                        long j15 = j14;
                        long j16 = jB;
                        arrayList4 = arrayList2;
                        w(xmlPullParser);
                        j14 = j15;
                        j10 = j16;
                    } else {
                        if (arrayList7.isEmpty()) {
                            arrayList3 = arrayList7;
                            arrayList5 = arrayList;
                            arrayList4 = arrayList2;
                            arrayList8 = arrayList5;
                        } else {
                            arrayList5 = arrayList7;
                            arrayList3 = arrayList5;
                            arrayList8 = arrayList;
                            arrayList4 = arrayList2;
                        }
                        Pair pairD0 = d0(xmlPullParser, arrayList5, j14, jB, jH, jP4, zV);
                        g gVar = (g) pairD0.first;
                        if (gVar.f12684b != -9223372036854775807L) {
                            long jLongValue = ((Long) pairD0.second).longValue();
                            j11 = jLongValue == -9223372036854775807L ? -9223372036854775807L : gVar.f12684b + jLongValue;
                            arrayList4.add(gVar);
                        } else {
                            if (!zEquals) {
                                throw J.c("Unable to determine start of period " + arrayList4.size(), null);
                            }
                            j11 = j14;
                            z10 = true;
                        }
                        j10 = jB;
                        j14 = j11;
                    }
                    if (Z.d(xmlPullParser, "MPD")) {
                        if (jP != -9223372036854775807L) {
                            th = null;
                            j12 = jP;
                        } else if (j14 != -9223372036854775807L) {
                            j12 = j14;
                            th = null;
                        } else {
                            if (!zEquals) {
                                throw J.c("Unable to determine duration of static manifest.", null);
                            }
                            th = null;
                            j12 = jP;
                        }
                        if (arrayList4.isEmpty()) {
                            throw J.c("No periods found.", th);
                        }
                        return g(jH, j12, jP2, zEquals, jP3, jP4, jP5, jH2, hVarF0, oVarZ0, lVarT0, uriG, arrayList4);
                    }
                    long j17 = jP4;
                    long j18 = jP2;
                    ArrayList arrayList9 = arrayList4;
                    dVar = this;
                    zEquals = zEquals;
                    jP3 = jP3;
                    jB = j10;
                    arrayList6 = arrayList9;
                    arrayList7 = arrayList3;
                    jP2 = j18;
                    jP4 = j17;
                    jP = jP;
                }
            }
            arrayList3 = arrayList7;
            j10 = jB;
            arrayList4 = arrayList2;
            arrayList8 = arrayList;
            if (Z.d(xmlPullParser, "MPD")) {
                if (jP != -9223372036854775807L) {
                    th = null;
                    j12 = jP;
                } else if (j14 != -9223372036854775807L) {
                    j12 = j14;
                    th = null;
                } else {
                    if (!zEquals) {
                        throw J.c("Unable to determine duration of static manifest.", null);
                    }
                    th = null;
                    j12 = jP;
                }
                if (arrayList4.isEmpty()) {
                    return g(jH, j12, jP2, zEquals, jP3, jP4, jP5, jH2, hVarF0, oVarZ0, lVarT0, uriG, arrayList4);
                }
                throw J.c("No periods found.", th);
            }
            long j19 = jP4;
            long j110 = jP2;
            ArrayList arrayList10 = arrayList4;
            dVar = this;
            zEquals = zEquals;
            jP3 = jP3;
            jB = j10;
            arrayList6 = arrayList10;
            arrayList7 = arrayList3;
            jP2 = j110;
            jP4 = j19;
            jP = jP;
        }
    }

    protected P1.a c(long j10, int i10, List list, List list2, List list3, List list4) {
        return new P1.a(j10, i10, list, list2, list3, list4);
    }

    protected p256s2.a d(String str, String str2, long j10, long j11, byte[] bArr) {
        return new p256s2.a(str, str2, j11, j10, bArr);
    }

    protected Pair d0(XmlPullParser xmlPullParser, List list, long j10, long j11, long j12, long j13, boolean z10) throws XmlPullParserException, IOException {
        long jB;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j14;
        Object obj;
        long j15;
        k kVarO0;
        long j16;
        long j17;
        k kVar;
        ArrayList arrayList3;
        boolean z11;
        long j18;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        List list2;
        ArrayList arrayList7;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jP = P(xmlPullParser2, "start", j10);
        long j19 = j12 != -9223372036854775807L ? j12 + jP : -9223372036854775807L;
        long jP2 = P(xmlPullParser2, "duration", -9223372036854775807L);
        ArrayList arrayList8 = new ArrayList();
        long j20 = -9223372036854775807L;
        ArrayList arrayList9 = new ArrayList();
        boolean z12 = false;
        e eVarI = null;
        long jB2 = j11;
        ArrayList arrayList10 = arrayList8;
        k kVar2 = null;
        long j21 = -9223372036854775807L;
        ArrayList arrayList11 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            if (Z.f(xmlPullParser2, "BaseURL")) {
                if (!z12) {
                    jB2 = B(xmlPullParser2, jB2);
                    z12 = true;
                }
                arrayList11.addAll(C(xmlPullParser2, list, z10));
                arrayList2 = arrayList10;
                j16 = jB2;
                arrayList = arrayList9;
                z11 = z12;
                j14 = j20;
                obj = null;
                jP2 = jP2;
                arrayList7 = arrayList11;
                eVarI = eVarI;
                xmlPullParser2 = xmlPullParser2;
                kVar = kVar2;
                j18 = j21;
                j19 = j19;
            } else {
                ArrayList arrayList12 = arrayList10;
                if (Z.f(xmlPullParser2, "AdaptationSet")) {
                    if (arrayList11.isEmpty()) {
                        arrayList6 = arrayList11;
                        list2 = list;
                    } else {
                        ArrayList arrayList13 = arrayList11;
                        arrayList6 = arrayList13;
                        list2 = arrayList13;
                    }
                    ArrayList arrayList14 = arrayList9;
                    long j22 = jB2;
                    long j23 = j19;
                    long j24 = jP2;
                    P1.a aVarY = y(xmlPullParser2, list2, kVar2, j24, j22, j21, j23, j13, z10);
                    j19 = j23;
                    jB = j21;
                    arrayList12.add(aVarY);
                    jP2 = j24;
                    arrayList = arrayList14;
                    obj = null;
                    j15 = j22;
                    arrayList2 = arrayList12;
                    j14 = -9223372036854775807L;
                    arrayList5 = arrayList6;
                } else {
                    ArrayList arrayList15 = arrayList11;
                    ArrayList arrayList16 = arrayList9;
                    long j25 = jB2;
                    jB = j21;
                    if (Z.f(xmlPullParser2, "EventStream")) {
                        arrayList16.add(T(xmlPullParser));
                        jP2 = jP2;
                        arrayList = arrayList16;
                        arrayList2 = arrayList12;
                        j14 = -9223372036854775807L;
                        obj = null;
                        j15 = j25;
                        arrayList5 = arrayList15;
                    } else {
                        if (Z.f(xmlPullParser2, "SegmentBase")) {
                            kVarO0 = m0(xmlPullParser2, null);
                            j16 = j25;
                            obj = null;
                            arrayList = arrayList16;
                            arrayList2 = arrayList12;
                            j14 = -9223372036854775807L;
                        } else if (Z.f(xmlPullParser2, "SegmentList")) {
                            long j26 = j19;
                            long j27 = jP2;
                            long jB3 = B(xmlPullParser2, -9223372036854775807L);
                            arrayList = arrayList16;
                            arrayList2 = arrayList12;
                            j14 = -9223372036854775807L;
                            k.b bVarN0 = n0(xmlPullParser2, null, j26, j27, j25, jB3, j13);
                            j16 = j25;
                            obj = null;
                            j19 = j26;
                            jP2 = j27;
                            eVarI = eVarI;
                            xmlPullParser2 = xmlPullParser2;
                            j17 = jB3;
                            kVar = bVarN0;
                            arrayList3 = arrayList15;
                        } else {
                            kVar2 = kVar2;
                            arrayList = arrayList16;
                            arrayList2 = arrayList12;
                            j14 = -9223372036854775807L;
                            if (Z.f(xmlPullParser2, "SegmentTemplate")) {
                                jB = B(xmlPullParser2, -9223372036854775807L);
                                obj = null;
                                kVarO0 = o0(xmlPullParser2, null, AbstractC1937u.F(), j19, jP2, j25, jB, j13);
                                j16 = j25;
                            } else {
                                obj = null;
                                jP2 = jP2;
                                xmlPullParser2 = xmlPullParser2;
                                j15 = j25;
                                j19 = j19;
                                if (Z.f(xmlPullParser2, "AssetIdentifier")) {
                                    eVarI = I(xmlPullParser2, "AssetIdentifier");
                                    arrayList4 = arrayList15;
                                } else {
                                    w(xmlPullParser2);
                                    arrayList4 = arrayList15;
                                }
                                j16 = j15;
                                eVarI = eVarI;
                                j17 = jB;
                                kVar = kVar2;
                                arrayList3 = arrayList4;
                            }
                        }
                        j17 = jB;
                        kVar = kVarO0;
                        arrayList3 = arrayList15;
                    }
                    z11 = z12;
                    j18 = j17;
                    arrayList7 = arrayList3;
                }
                j19 = j19;
                arrayList4 = arrayList5;
                j16 = j15;
                eVarI = eVarI;
                j17 = jB;
                kVar = kVar2;
                arrayList3 = arrayList4;
                z11 = z12;
                j18 = j17;
                arrayList7 = arrayList3;
            }
            if (Z.d(xmlPullParser2, "Period")) {
                return Pair.create(h(attributeValue, jP, arrayList2, arrayList, eVarI), Long.valueOf(jP2));
            }
            xmlPullParser2 = xmlPullParser2;
            j19 = j19;
            kVar2 = kVar;
            j21 = j18;
            arrayList11 = arrayList7;
            arrayList10 = arrayList2;
            eVarI = eVarI;
            z12 = z11;
            jP2 = jP2;
            j20 = j14;
            jB2 = j16;
            arrayList9 = arrayList;
        }
    }

    protected f e(String str, String str2, long j10, long[] jArr, p256s2.a[] aVarArr) {
        return new f(str, str2, j10, jArr, aVarArr);
    }

    protected String[] e0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    protected C0739v f(String str, String str2, int i10, int i11, float f10, int i12, int i13, int i14, String str3, List list, List list2, String str4, String str5, String str6, List list3, List list4) {
        String str7 = str5;
        String str8 = str4;
        String strU = u(str2, str8);
        if ("audio/eac3".equals(strU)) {
            strU = Q(list4);
            if ("audio/eac3-joc".equals(strU)) {
                str8 = "ec+3";
            }
        }
        if (I.p(str8, str7)) {
            if (str7 == null) {
                str7 = str8;
            }
            strU = "video/dolby-vision";
            str8 = str7;
        }
        int iS0 = s0(list);
        int iL0 = l0(list) | i0(list2) | k0(list3) | k0(list4);
        Pair pairW0 = w0(list3);
        C0739v.b bVarN0 = new C0739v.b().j0(str).W(str2).y0(strU).U(str8).t0(i14).A0(iS0).w0(iL0).n0(str3);
        int iE = -1;
        C0739v.b bVarE0 = bVarN0.D0(pairW0 != null ? ((Integer) pairW0.first).intValue() : -1).E0(pairW0 != null ? ((Integer) pairW0.second).intValue() : -1);
        if (I.t(strU)) {
            bVarE0.F0(i10).h0(i11).f0(f10);
        } else if (I.o(strU)) {
            bVarE0.T(i12).z0(i13);
        } else if (I.s(strU)) {
            if ("application/cea-608".equals(strU)) {
                iE = D(list2);
            } else if ("application/cea-708".equals(strU)) {
                iE = E(list2);
            }
            bVarE0.Q(iE);
        } else if (I.q(strU)) {
            bVarE0.F0(i10).h0(i11);
        }
        return bVarE0.P();
    }

    protected h f0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strU0 = u0(xmlPullParser, "moreInformationURL", null);
        String strU1 = u0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (Z.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (Z.f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                w(xmlPullParser);
            }
            String str = strNextText2;
            String str2 = strNextText;
            String str3 = strNextText3;
            if (Z.d(xmlPullParser, "ProgramInformation")) {
                return new h(str2, str, str3, strU0, strU1);
            }
            strNextText = str2;
            strNextText2 = str;
            strNextText3 = str3;
        }
    }

    protected c g(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, List list) {
        return new c(j10, j11, j12, z10, j13, j14, j15, j16, hVar, oVar, lVar, uri, list);
    }

    protected i g0(XmlPullParser xmlPullParser, String str, String str2) {
        long j10;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j11 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j10 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j11 = (Long.parseLong(strArrSplit[1]) - j10) + 1;
            }
        } else {
            j10 = 0;
        }
        return i(attributeValue, j10, j11);
    }

    protected g h(String str, long j10, List list, List list2, e eVar) {
        return new g(str, j10, list, list2, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x025f A[LOOP:0: B:3:0x007a->B:56:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0204 A[EDGE_INSN: B:57:0x0204->B:46:0x0204 BREAK  A[LOOP:0: B:3:0x007a->B:56:0x025f], SYNTHETIC] */
    protected a h0(XmlPullParser xmlPullParser, List list, String str, String str2, String str3, String str4, int i10, int i11, float f10, int i12, int i13, String str5, List list2, List list3, List list4, List list5, k kVar, long j10, long j11, long j12, long j13, long j14, boolean z10) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        String str6;
        long j15;
        int iA;
        k kVarM0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        int iX = X(xmlPullParser2, "bandwidth", -1);
        String strU0 = u0(xmlPullParser2, "mimeType", str);
        String strU1 = u0(xmlPullParser2, "codecs", str2);
        String strU2 = u0(xmlPullParser2, "scte214:supplementalCodecs", str3);
        String strU3 = u0(xmlPullParser2, "scte214:supplementalProfiles", str4);
        int iX2 = X(xmlPullParser2, Snapshot.WIDTH, i10);
        int iX3 = X(xmlPullParser2, Snapshot.HEIGHT, i11);
        float fV = V(xmlPullParser2, f10);
        int iX4 = X(xmlPullParser2, "audioSamplingRate", i13);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList(list4);
        ArrayList arrayList7 = new ArrayList(list5);
        int i14 = i12;
        long j16 = j13;
        String str7 = null;
        boolean z11 = false;
        k kVar2 = kVar;
        long jB = j12;
        ArrayList arrayList8 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            arrayList = arrayList4;
            if (Z.f(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jB = B(xmlPullParser2, jB);
                    z11 = true;
                }
                str6 = attributeValue;
                arrayList8.addAll(C(xmlPullParser2, list, z10));
                iA = i14;
                z11 = z11;
                kVarM0 = kVar2;
            } else {
                k kVar3 = kVar2;
                str6 = attributeValue;
                if (Z.f(xmlPullParser2, "AudioChannelConfiguration")) {
                    kVarM0 = kVar3;
                    iA = A(xmlPullParser2, strU1);
                    z11 = z11;
                } else if (Z.f(xmlPullParser2, "SegmentBase")) {
                    arrayList = arrayList;
                    xmlPullParser2 = xmlPullParser2;
                    arrayList6 = arrayList6;
                    arrayList3 = arrayList8;
                    j16 = j16;
                    strU1 = strU1;
                    iX = iX;
                    iA = i14;
                    str7 = str7;
                    z11 = z11;
                    kVarM0 = m0(xmlPullParser2, (k.e) kVar3);
                    arrayList7 = arrayList7;
                    j15 = jB;
                    arrayList2 = arrayList3;
                } else if (Z.f(xmlPullParser2, "SegmentList")) {
                    long j17 = jB;
                    long jB2 = B(xmlPullParser2, j16);
                    arrayList = arrayList;
                    arrayList2 = arrayList8;
                    iX = iX;
                    arrayList5 = arrayList5;
                    k.b bVarN0 = n0(xmlPullParser2, (k.b) kVar3, j10, j11, j17, jB2, j14);
                    xmlPullParser2 = xmlPullParser2;
                    strU1 = strU1;
                    str7 = str7;
                    z11 = z11;
                    arrayList7 = arrayList7;
                    j15 = j17;
                    iA = i14;
                    kVarM0 = bVarN0;
                    arrayList6 = arrayList6;
                    j16 = jB2;
                } else {
                    arrayList = arrayList;
                    ArrayList arrayList9 = arrayList6;
                    ArrayList arrayList10 = arrayList7;
                    ArrayList arrayList11 = arrayList8;
                    j15 = jB;
                    iX = iX;
                    arrayList5 = arrayList5;
                    if (Z.f(xmlPullParser2, "SegmentTemplate")) {
                        long jB3 = B(xmlPullParser2, j16);
                        strU1 = strU1;
                        k.c cVarO0 = o0(xmlPullParser2, (k.c) kVar3, list5, j10, j11, j15, jB3, j14);
                        xmlPullParser2 = xmlPullParser2;
                        str7 = str7;
                        z11 = z11;
                        arrayList7 = arrayList10;
                        j15 = j15;
                        iA = i14;
                        kVarM0 = cVarO0;
                        arrayList6 = arrayList9;
                        j16 = jB3;
                        arrayList2 = arrayList11;
                    } else {
                        xmlPullParser2 = xmlPullParser2;
                        strU1 = strU1;
                        if (Z.f(xmlPullParser2, "ContentProtection")) {
                            Pair pairF = F(xmlPullParser);
                            Object obj = pairF.first;
                            if (obj != null) {
                                str7 = (String) obj;
                            }
                            Object obj2 = pairF.second;
                            if (obj2 != null) {
                                arrayList.add((C0734p.b) obj2);
                            }
                            str7 = str7;
                            arrayList6 = arrayList9;
                            arrayList7 = arrayList10;
                        } else {
                            if (Z.f(xmlPullParser2, "InbandEventStream")) {
                                arrayList5.add(I(xmlPullParser2, "InbandEventStream"));
                                arrayList6 = arrayList9;
                            } else {
                                if (Z.f(xmlPullParser2, "EssentialProperty")) {
                                    arrayList6 = arrayList9;
                                    arrayList6.add(I(xmlPullParser2, "EssentialProperty"));
                                } else {
                                    arrayList6 = arrayList9;
                                    if (Z.f(xmlPullParser2, "SupplementalProperty")) {
                                        arrayList7 = arrayList10;
                                        arrayList7.add(I(xmlPullParser2, "SupplementalProperty"));
                                    } else {
                                        arrayList7 = arrayList10;
                                        w(xmlPullParser2);
                                    }
                                }
                                str7 = str7;
                            }
                            arrayList7 = arrayList10;
                            str7 = str7;
                        }
                        iA = i14;
                        kVarM0 = kVar3;
                        arrayList2 = arrayList11;
                    }
                }
                if (Z.d(xmlPullParser2, "Representation")) {
                    break;
                }
                int i15 = iX2;
                ArrayList arrayList12 = arrayList5;
                String str8 = strU3;
                iX2 = i15;
                arrayList5 = arrayList12;
                arrayList6 = arrayList6;
                arrayList7 = arrayList7;
                arrayList4 = arrayList;
                kVar2 = kVarM0;
                jB = j15;
                j16 = j16;
                arrayList8 = arrayList2;
                strU1 = strU1;
                z11 = z11;
                str7 = str7;
                i14 = iA;
                strU2 = strU2;
                strU3 = str8;
                attributeValue = str6;
                iX = iX;
                xmlPullParser2 = xmlPullParser2;
            }
            arrayList3 = arrayList8;
            j15 = jB;
            arrayList2 = arrayList3;
            if (Z.d(xmlPullParser2, "Representation")) {
                break;
                break;
            }
            int i16 = iX2;
            ArrayList arrayList13 = arrayList5;
            String str9 = strU3;
            iX2 = i16;
            arrayList5 = arrayList13;
            arrayList6 = arrayList6;
            arrayList7 = arrayList7;
            arrayList4 = arrayList;
            kVar2 = kVarM0;
            jB = j15;
            j16 = j16;
            arrayList8 = arrayList2;
            strU1 = strU1;
            z11 = z11;
            str7 = str7;
            i14 = iA;
            strU2 = strU2;
            strU3 = str9;
            attributeValue = str6;
            iX = iX;
            xmlPullParser2 = xmlPullParser2;
        }
        ArrayList arrayList14 = arrayList5;
        String str10 = strU3;
        ArrayList arrayList15 = arrayList;
        String str11 = strU2;
        List list6 = arrayList7;
        List list7 = arrayList6;
        C0739v c0739vF = f(str6, strU0, iX2, iX3, fV, iA, iX4, iX, str5, list2, list3, strU1, str11, str10, list7, list6);
        if (kVarM0 == null) {
            kVarM0 = new k.e();
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        List list8 = arrayList2;
        if (zIsEmpty) {
            list8 = list;
        }
        return new a(c0739vF, list8, kVarM0, str7, arrayList15, arrayList14, list7, list6, -1L);
    }

    protected i i(String str, long j10, long j11) {
        return new i(str, j10, j11);
    }

    protected int i0(List list) {
        int iX0;
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            e eVar = (e) list.get(i11);
            if (p009a8.b.a("urn:mpeg:dash:role:2011", eVar.f12675a)) {
                iX0 = j0(eVar.f12676b);
            } else {
                if (p009a8.b.a("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar.f12675a)) {
                    iX0 = x0(eVar.f12676b);
                }
            }
            i10 |= iX0;
        }
        return i10;
    }

    protected j j(a aVar, String str, List list, String str2, ArrayList arrayList, ArrayList arrayList2) {
        C0739v.b bVarB = aVar.f12666a.b();
        if (str == null || !list.isEmpty()) {
            bVarB.m0(list);
        } else {
            bVarB.l0(str);
        }
        String str3 = aVar.f12669d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList arrayList3 = aVar.f12670e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            r(arrayList3);
            s(arrayList3);
            bVarB.c0(new C0734p(str3, arrayList3));
        }
        ArrayList arrayList4 = aVar.f12671f;
        arrayList4.addAll(arrayList2);
        return j.o(aVar.f12672g, bVarB.P(), aVar.f12667b, aVar.f12668c, arrayList4, aVar.f12673h, aVar.f12674i, null);
    }

    protected int j0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "subtitle":
            case "forced_subtitle":
            case "forced-subtitle":
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            case "description":
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            case "enhanced-audio-intelligibility":
                return 2048;
            case "alternate":
                return 2;
            case "dub":
                return 16;
            case "main":
                return 1;
            case "sign":
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            case "caption":
                return 64;
            case "commentary":
                return 8;
            case "emergency":
                return 32;
            case "supplementary":
                return 4;
            default:
                return 0;
        }
    }

    protected k.b k(i iVar, long j10, long j11, long j12, long j13, List list, long j14, List list2, long j15, long j16) {
        return new k.b(iVar, j10, j11, j12, j13, list, j14, list2, Y.U0(j15), Y.U0(j16));
    }

    protected int k0(List list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (p009a8.b.a("http://dashif.org/guidelines/trickmode", ((e) list.get(i11)).f12675a)) {
                i10 = 16384;
            }
        }
        return i10;
    }

    protected k.c l(i iVar, long j10, long j11, long j12, long j13, long j14, List list, long j15, n nVar, n nVar2, long j16, long j17) {
        return new k.c(iVar, j10, j11, j12, j13, j14, list, j15, nVar, nVar2, Y.U0(j16), Y.U0(j17));
    }

    protected int l0(List list) {
        int iJ0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if (p009a8.b.a("urn:mpeg:dash:role:2011", eVar.f12675a)) {
                iJ0 |= j0(eVar.f12676b);
            }
        }
        return iJ0;
    }

    protected k.d m(long j10, long j11) {
        return new k.d(j10, j11);
    }

    protected k.e m0(XmlPullParser xmlPullParser, k.e eVar) throws XmlPullParserException, IOException {
        long jA0 = a0(xmlPullParser, "timescale", eVar != null ? eVar.f12712b : 1L);
        long jA1 = a0(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f12713c : 0L);
        long j10 = eVar != null ? eVar.f12726d : 0L;
        long j11 = eVar != null ? eVar.f12727e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j10 = Long.parseLong(strArrSplit[0]);
            j11 = (Long.parseLong(strArrSplit[1]) - j10) + 1;
        }
        long j12 = j11;
        i iVarW = eVar != null ? eVar.f12711a : null;
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "Initialization")) {
                iVarW = W(xmlPullParser);
            } else {
                w(xmlPullParser);
            }
            i iVar = iVarW;
            if (Z.d(xmlPullParser, "SegmentBase")) {
                return n(iVar, jA0, jA1, j10, j12);
            }
            iVarW = iVar;
        }
    }

    protected k.e n(i iVar, long j10, long j11, long j12, long j13) {
        return new k.e(iVar, j10, j11, j12, j13);
    }

    protected k.b n0(XmlPullParser xmlPullParser, k.b bVar, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long j15;
        long jA0 = a0(xmlPullParser, "timescale", bVar != null ? bVar.f12712b : 1L);
        long jA1 = a0(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f12713c : 0L);
        long jA2 = a0(xmlPullParser, "duration", bVar != null ? bVar.f12715e : -9223372036854775807L);
        long jA3 = a0(xmlPullParser, "startNumber", bVar != null ? bVar.f12714d : 1L);
        long jT = t(j12, j13);
        List arrayList = null;
        i iVarW = null;
        List listP0 = null;
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "Initialization")) {
                iVarW = W(xmlPullParser);
                j15 = jA0;
            } else if (Z.f(xmlPullParser, "SegmentTimeline")) {
                j15 = jA0;
                listP0 = p0(xmlPullParser, j15, j11);
            } else {
                j15 = jA0;
                if (Z.f(xmlPullParser, "SegmentURL")) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(q0(xmlPullParser));
                } else {
                    w(xmlPullParser);
                }
            }
            if (Z.d(xmlPullParser, "SegmentList")) {
                break;
            }
            jA0 = j15;
        }
        if (bVar != null) {
            if (iVarW == null) {
                iVarW = bVar.f12711a;
            }
            if (listP0 == null) {
                listP0 = bVar.f12716f;
            }
            if (arrayList == null) {
                arrayList = bVar.f12720j;
            }
        }
        return k(iVarW, j15, jA1, jA3, jA2, listP0, jT, arrayList, j14, j10);
    }

    protected o o(String str, String str2) {
        return new o(str, str2);
    }

    protected k.c o0(XmlPullParser xmlPullParser, k.c cVar, List list, long j10, long j11, long j12, long j13, long j14) throws XmlPullParserException, IOException {
        long j15;
        d dVar = this;
        long jA0 = a0(xmlPullParser, "timescale", cVar != null ? cVar.f12712b : 1L);
        long jA1 = a0(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f12713c : 0L);
        long jA2 = a0(xmlPullParser, "duration", cVar != null ? cVar.f12715e : -9223372036854775807L);
        long jA3 = a0(xmlPullParser, "startNumber", cVar != null ? cVar.f12714d : 1L);
        long jZ = Z(list);
        long jT = t(j12, j13);
        n nVarY0 = dVar.y0(xmlPullParser, "media", cVar != null ? cVar.f12722k : null);
        n nVarY1 = dVar.y0(xmlPullParser, "initialization", cVar != null ? cVar.f12721j : null);
        i iVarW = null;
        List listP0 = null;
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "Initialization")) {
                iVarW = W(xmlPullParser);
                j15 = jA0;
            } else if (Z.f(xmlPullParser, "SegmentTimeline")) {
                j15 = jA0;
                listP0 = dVar.p0(xmlPullParser, j15, j11);
            } else {
                j15 = jA0;
                w(xmlPullParser);
            }
            if (Z.d(xmlPullParser, "SegmentTemplate")) {
                break;
            }
            dVar = this;
            jT = jT;
            jZ = jZ;
            jA3 = jA3;
            jA1 = jA1;
            jA0 = j15;
        }
        if (cVar != null) {
            if (iVarW == null) {
                iVarW = cVar.f12711a;
            }
            if (listP0 == null) {
                listP0 = cVar.f12716f;
            }
        }
        return l(iVarW, j15, jA1, jA3, jZ, jA2, listP0, jT, nVarY1, nVarY0, j14, j10);
    }

    protected List p0(XmlPullParser xmlPullParser, long j10, long j11) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jB = 0;
        long jA0 = -9223372036854775807L;
        boolean z10 = false;
        int iX = 0;
        do {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "S")) {
                long jA1 = a0(xmlPullParser, "t", -9223372036854775807L);
                if (z10) {
                    ArrayList arrayList2 = arrayList;
                    jB = b(arrayList2, jB, jA0, iX, jA1);
                    arrayList = arrayList2;
                }
                if (jA1 != -9223372036854775807L) {
                    jB = jA1;
                }
                jA0 = a0(xmlPullParser, "d", -9223372036854775807L);
                iX = X(xmlPullParser, "r", 0);
                z10 = true;
            } else {
                w(xmlPullParser);
            }
        } while (!Z.d(xmlPullParser, "SegmentTimeline"));
        if (z10) {
            b(arrayList, jB, jA0, iX, Y.l1(j11, j10, 1000L));
        }
        return arrayList;
    }

    protected i q0(XmlPullParser xmlPullParser) {
        return g0(xmlPullParser, "media", "mediaRange");
    }

    protected int r0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int s0(List list) {
        int iR0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if (p009a8.b.a("urn:mpeg:dash:role:2011", eVar.f12675a)) {
                iR0 |= r0(eVar.f12676b);
            }
        }
        return iR0;
    }

    protected l t0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jA0 = -9223372036854775807L;
        long jA1 = -9223372036854775807L;
        long jA2 = -9223372036854775807L;
        float fU = -3.4028235E38f;
        float fU2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, "Latency")) {
                jA0 = a0(xmlPullParser, "target", -9223372036854775807L);
                jA1 = a0(xmlPullParser, "min", -9223372036854775807L);
                jA2 = a0(xmlPullParser, "max", -9223372036854775807L);
            } else if (Z.f(xmlPullParser, "PlaybackRate")) {
                fU = U(xmlPullParser, "min", -3.4028235E38f);
                fU2 = U(xmlPullParser, "max", -3.4028235E38f);
            }
            long j10 = jA0;
            long j11 = jA1;
            long j12 = jA2;
            float f10 = fU;
            float f11 = fU2;
            if (Z.d(xmlPullParser, "ServiceDescription")) {
                return new l(j10, j11, j12, f10, f11);
            }
            jA0 = j10;
            jA1 = j11;
            jA2 = j12;
            fU = f10;
            fU2 = f11;
        }
    }

    protected Pair w0(List list) {
        String str;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            if ((p009a8.b.a("http://dashif.org/thumbnail_tile", eVar.f12675a) || p009a8.b.a("http://dashif.org/guidelines/thumbnail_tile", eVar.f12675a)) && (str = eVar.f12676b) != null) {
                String[] strArrT1 = Y.t1(str, "x");
                if (strArrT1.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrT1[0])), Integer.valueOf(Integer.parseInt(strArrT1[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Override // d2.o.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public c a(Uri uri, InputStream inputStream) throws J {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f12665a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return b0(xmlPullParserNewPullParser, uri);
            }
            throw J.c("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e10) {
            throw J.c(null, e10);
        }
    }

    protected int x0(String str) {
        if (str == null) {
            return 0;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    b10 = 0;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b10 = 1;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    b10 = 2;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    b10 = 3;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b10 = 4;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            case 1:
                return 2048;
            case 2:
                return 4;
            case 3:
                return 8;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x03cb A[LOOP:0: B:3:0x00a2->B:75:0x03cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x037b A[EDGE_INSN: B:76:0x037b->B:69:0x037b BREAK  A[LOOP:0: B:3:0x00a2->B:75:0x03cb], SYNTHETIC] */
    protected P1.a y(XmlPullParser xmlPullParser, List list, k kVar, long j10, long j11, long j12, long j13, long j14, boolean z10) throws XmlPullParserException, IOException {
        String str;
        int i10;
        int iP;
        long j15;
        String str2;
        long j16;
        int i11;
        List list2;
        ArrayList arrayList;
        List list3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long jA0 = a0(xmlPullParser2, "id", -1L);
        int iG = G(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "scte214:supplementalCodecs");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "scte214:supplementalProfiles");
        int iX = X(xmlPullParser2, Snapshot.WIDTH, -1);
        int iX2 = X(xmlPullParser2, Snapshot.HEIGHT, -1);
        float fV = V(xmlPullParser2, -1.0f);
        int iX3 = X(xmlPullParser2, "audioSamplingRate", -1);
        String str3 = "lang";
        String attributeValue5 = xmlPullParser2.getAttributeValue(null, "lang");
        String attributeValue6 = xmlPullParser2.getAttributeValue(null, "label");
        List arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        List list4 = arrayList8;
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = arrayList10;
        ArrayList arrayList15 = new ArrayList();
        String str4 = attributeValue;
        ArrayList arrayList16 = new ArrayList();
        long j17 = j12;
        String str5 = attributeValue4;
        int i12 = iX;
        int i13 = iX2;
        float f10 = fV;
        int iP2 = iG;
        String str6 = attributeValue5;
        boolean z11 = false;
        int iA = -1;
        String str7 = null;
        k kVarO0 = kVar;
        String str8 = attributeValue3;
        long jB = j11;
        ArrayList arrayList17 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            iA = iA;
            if (Z.f(xmlPullParser2, "BaseURL")) {
                if (!z11) {
                    jB = B(xmlPullParser2, jB);
                    z11 = true;
                }
                arrayList17.addAll(C(xmlPullParser2, list, z10));
                List list5 = list4;
                arrayList13 = arrayList13;
                list2 = list5;
                iA = iA;
                jB = jB;
                arrayList6 = arrayList17;
                arrayList9 = arrayList9;
                str3 = str3;
                arrayList11 = arrayList11;
                kVarO0 = kVarO0;
                arrayList16 = arrayList16;
                arrayList15 = arrayList15;
                iX3 = iX3;
                arrayList14 = arrayList14;
            } else {
                jB = jB;
                if (Z.f(xmlPullParser2, "ContentProtection")) {
                    Pair pairF = F(xmlPullParser);
                    arrayList5 = arrayList17;
                    Object obj = pairF.first;
                    if (obj != null) {
                        str7 = (String) obj;
                    }
                    Object obj2 = pairF.second;
                    if (obj2 != null) {
                        arrayList9.add((C0734p.b) obj2);
                    }
                    List list6 = list4;
                    arrayList13 = arrayList13;
                    list2 = list6;
                    iA = iA;
                } else {
                    ArrayList arrayList18 = arrayList17;
                    if (Z.f(xmlPullParser2, "ContentComponent")) {
                        String strQ = q(str6, xmlPullParser2.getAttributeValue(null, str3));
                        iP2 = p(iP2, G(xmlPullParser));
                        list2 = list4;
                        iA = iA;
                        str6 = strQ;
                    } else {
                        if (Z.f(xmlPullParser2, "Role")) {
                            arrayList12.add(I(xmlPullParser2, "Role"));
                        } else {
                            if (Z.f(xmlPullParser2, "AudioChannelConfiguration")) {
                                list2 = list4;
                                iA = A(xmlPullParser2, attributeValue2);
                            } else if (Z.f(xmlPullParser2, "Accessibility")) {
                                arrayList11.add(I(xmlPullParser2, "Accessibility"));
                            } else if (Z.f(xmlPullParser2, "EssentialProperty")) {
                                arrayList13.add(I(xmlPullParser2, "EssentialProperty"));
                            } else if (Z.f(xmlPullParser2, "SupplementalProperty")) {
                                arrayList15.add(I(xmlPullParser2, "SupplementalProperty"));
                            } else {
                                if (Z.f(xmlPullParser2, "Representation")) {
                                    if (arrayList18.isEmpty()) {
                                        list3 = list;
                                        arrayList2 = arrayList18;
                                    } else {
                                        ArrayList arrayList19 = arrayList18;
                                        arrayList2 = arrayList19;
                                        list3 = arrayList19;
                                    }
                                    a aVarH0 = h0(xmlPullParser2, list3, str4, attributeValue2, str8, str5, i12, i13, f10, iA, iX3, str6, arrayList12, arrayList11, arrayList13, arrayList15, kVarO0, j13, j10, jB, j17, j14, z10);
                                    str4 = str4;
                                    str8 = str8;
                                    str5 = str5;
                                    i13 = i13;
                                    f10 = f10;
                                    kVarO0 = kVarO0;
                                    arrayList12 = arrayList12;
                                    arrayList13 = arrayList13;
                                    str2 = attributeValue2;
                                    arrayList11 = arrayList11;
                                    iX3 = iX3;
                                    i12 = i12;
                                    iP = p(iP2, I.k(aVarH0.f12666a.f3357o));
                                    ArrayList arrayList20 = arrayList16;
                                    arrayList20.add(aVarH0);
                                    xmlPullParser2 = xmlPullParser2;
                                    jB = jB;
                                    arrayList16 = arrayList20;
                                    arrayList15 = arrayList15;
                                    str6 = str6;
                                    arrayList = arrayList2;
                                } else {
                                    str3 = str3;
                                    arrayList11 = arrayList11;
                                    list4 = list4;
                                    arrayList14 = arrayList14;
                                    ArrayList arrayList21 = arrayList15;
                                    arrayList13 = arrayList13;
                                    str = str6;
                                    iX3 = iX3;
                                    ArrayList arrayList22 = arrayList16;
                                    i10 = iA;
                                    XmlPullParser xmlPullParser3 = xmlPullParser2;
                                    iP = iP2;
                                    j15 = jB;
                                    arrayList9 = arrayList9;
                                    kVarO0 = kVarO0;
                                    ArrayList arrayList23 = arrayList18;
                                    arrayList12 = arrayList12;
                                    str2 = attributeValue2;
                                    j16 = j17;
                                    if (Z.f(xmlPullParser3, "SegmentBase")) {
                                        xmlPullParser2 = xmlPullParser3;
                                        kVarO0 = m0(xmlPullParser3, (k.e) kVarO0);
                                        j17 = j16;
                                        jB = j15;
                                        arrayList16 = arrayList22;
                                        arrayList15 = arrayList21;
                                        str6 = str;
                                        iA = i10;
                                        arrayList = arrayList23;
                                    } else if (Z.f(xmlPullParser3, "SegmentList")) {
                                        long jB2 = B(xmlPullParser3, j16);
                                        arrayList16 = arrayList22;
                                        xmlPullParser2 = xmlPullParser;
                                        kVarO0 = n0(xmlPullParser2, (k.b) kVarO0, j13, j10, j15, jB2, j14);
                                        jB = j15;
                                        arrayList15 = arrayList21;
                                        iA = i10;
                                        iP2 = iP;
                                        arrayList14 = arrayList14;
                                        j17 = jB2;
                                        str6 = str;
                                        list2 = list4;
                                        arrayList7 = arrayList23;
                                    } else {
                                        i11 = iP;
                                        xmlPullParser2 = xmlPullParser3;
                                        arrayList16 = arrayList22;
                                        if (Z.f(xmlPullParser2, "SegmentTemplate")) {
                                            long jB3 = B(xmlPullParser2, j16);
                                            arrayList15 = arrayList21;
                                            kVarO0 = o0(xmlPullParser2, (k.c) kVarO0, arrayList15, j13, j10, j15, jB3, j14);
                                            jB = j15;
                                            iP2 = i11;
                                            list2 = list4;
                                            arrayList14 = arrayList14;
                                            j17 = jB3;
                                            arrayList3 = arrayList23;
                                        } else {
                                            arrayList15 = arrayList21;
                                            if (Z.f(xmlPullParser2, "InbandEventStream")) {
                                                arrayList14 = arrayList14;
                                                arrayList14.add(I(xmlPullParser2, "InbandEventStream"));
                                                list2 = list4;
                                                arrayList4 = arrayList23;
                                            } else {
                                                arrayList14 = arrayList14;
                                                if (Z.f(xmlPullParser2, "Label")) {
                                                    list2 = list4;
                                                    list2.add(Y(xmlPullParser));
                                                    arrayList4 = arrayList23;
                                                } else {
                                                    list2 = list4;
                                                    arrayList4 = arrayList23;
                                                    if (Z.e(xmlPullParser2)) {
                                                        z(xmlPullParser);
                                                        arrayList4 = arrayList23;
                                                    }
                                                }
                                            }
                                            iP2 = i11;
                                            j17 = j16;
                                            jB = j15;
                                            arrayList3 = arrayList4;
                                        }
                                        str6 = str;
                                        iA = i10;
                                        arrayList7 = arrayList3;
                                    }
                                }
                                list2 = list4;
                                arrayList14 = arrayList14;
                                iP2 = iP;
                                arrayList7 = arrayList;
                            }
                            if (Z.d(xmlPullParser2, "AdaptationSet")) {
                                break;
                            }
                            ArrayList arrayList24 = arrayList13;
                            list4 = list2;
                            arrayList13 = arrayList24;
                            arrayList16 = arrayList16;
                            arrayList14 = arrayList14;
                            arrayList15 = arrayList15;
                            attributeValue2 = str2;
                            iX3 = iX3;
                            arrayList11 = arrayList11;
                            arrayList12 = arrayList12;
                            arrayList17 = arrayList7;
                            str3 = str3;
                            kVarO0 = kVarO0;
                            arrayList9 = arrayList9;
                        }
                        arrayList9 = arrayList9;
                        kVarO0 = kVarO0;
                        arrayList12 = arrayList12;
                        str2 = attributeValue2;
                        j16 = j17;
                        i11 = iP2;
                        j15 = jB;
                        List list7 = list4;
                        arrayList13 = arrayList13;
                        list2 = list7;
                        str3 = str3;
                        arrayList11 = arrayList11;
                        arrayList16 = arrayList16;
                        arrayList4 = arrayList18;
                        i10 = iA;
                        arrayList15 = arrayList15;
                        iX3 = iX3;
                        arrayList14 = arrayList14;
                        str = str6;
                        iP2 = i11;
                        j17 = j16;
                        jB = j15;
                        arrayList3 = arrayList4;
                        str6 = str;
                        iA = i10;
                        arrayList7 = arrayList3;
                        if (Z.d(xmlPullParser2, "AdaptationSet")) {
                            break;
                            break;
                        }
                        ArrayList arrayList25 = arrayList13;
                        list4 = list2;
                        arrayList13 = arrayList25;
                        arrayList16 = arrayList16;
                        arrayList14 = arrayList14;
                        arrayList15 = arrayList15;
                        attributeValue2 = str2;
                        iX3 = iX3;
                        arrayList11 = arrayList11;
                        arrayList12 = arrayList12;
                        arrayList17 = arrayList7;
                        str3 = str3;
                        kVarO0 = kVarO0;
                        arrayList9 = arrayList9;
                    }
                    arrayList5 = arrayList18;
                }
                arrayList6 = arrayList5;
            }
            str2 = attributeValue2;
            arrayList7 = arrayList6;
            if (Z.d(xmlPullParser2, "AdaptationSet")) {
                break;
                break;
            }
            ArrayList arrayList26 = arrayList13;
            list4 = list2;
            arrayList13 = arrayList26;
            arrayList16 = arrayList16;
            arrayList14 = arrayList14;
            arrayList15 = arrayList15;
            attributeValue2 = str2;
            iX3 = iX3;
            arrayList11 = arrayList11;
            arrayList12 = arrayList12;
            arrayList17 = arrayList7;
            str3 = str3;
            kVarO0 = kVarO0;
            arrayList9 = arrayList9;
        }
        List arrayList27 = new ArrayList(arrayList16.size());
        int i14 = 0;
        while (i14 < arrayList16.size()) {
            ArrayList arrayList28 = arrayList14;
            List list8 = list2;
            String str9 = attributeValue6;
            arrayList27.add(j((a) arrayList16.get(i14), str9, list8, str7, arrayList9, arrayList28));
            i14++;
            attributeValue6 = str9;
            arrayList14 = arrayList28;
            list2 = list8;
        }
        return c(jA0, iP2, arrayList27, arrayList11, arrayList13, arrayList15);
    }

    protected n y0(XmlPullParser xmlPullParser, String str, n nVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? n.b(attributeValue) : nVar;
    }

    protected void z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        w(xmlPullParser);
    }

    protected o z0(XmlPullParser xmlPullParser) {
        return o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }
}
