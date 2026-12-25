package p233q7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb2.append(str);
            sb2.append(" Parcel: pos=");
            sb2.append(iDataPosition);
            sb2.append(" size=");
            sb2.append(iDataSize);
            super(sb2.toString());
        }
    }

    public static Bundle a(Parcel parcel, int i10) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iP);
        return bundle;
    }

    public static int[] b(Parcel parcel, int i10) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iP);
        return iArrCreateIntArray;
    }

    public static Parcelable c(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iP);
        return parcelable;
    }

    public static String d(Parcel parcel, int i10) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iP);
        return string;
    }

    public static ArrayList e(Parcel parcel, int i10) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iP);
        return arrayListCreateStringArrayList;
    }

    public static Object[] f(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iP);
        return objArrCreateTypedArray;
    }

    public static ArrayList g(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iP);
        return arrayListCreateTypedArrayList;
    }

    public static void h(Parcel parcel, int i10) {
        if (parcel.dataPosition() == i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i10);
        throw new a(sb2.toString(), parcel);
    }

    public static int i(int i10) {
        return (char) i10;
    }

    public static boolean j(Parcel parcel, int i10) {
        s(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static int k(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder l(Parcel parcel, int i10) {
        int iP = p(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iP == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iP);
        return strongBinder;
    }

    public static int m(Parcel parcel, int i10) {
        s(parcel, i10, 4);
        return parcel.readInt();
    }

    public static Integer n(Parcel parcel, int i10) {
        int iP = p(parcel, i10);
        if (iP == 0) {
            return null;
        }
        t(parcel, i10, iP, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long o(Parcel parcel, int i10) {
        s(parcel, i10, 8);
        return parcel.readLong();
    }

    public static int p(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static void q(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + p(parcel, i10));
    }

    public static int r(Parcel parcel) {
        int iK = k(parcel);
        int iP = p(parcel, iK);
        int i10 = i(iK);
        int iDataPosition = parcel.dataPosition();
        if (i10 != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iK))), parcel);
        }
        int i11 = iP + iDataPosition;
        if (i11 >= iDataPosition && i11 <= parcel.dataSize()) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i11).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i11);
        throw new a(sb2.toString(), parcel);
    }

    private static void s(Parcel parcel, int i10, int i11) {
        int iP = p(parcel, i10);
        if (iP == i11) {
            return;
        }
        String hexString = Integer.toHexString(iP);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(iP).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i11);
        sb2.append(" got ");
        sb2.append(iP);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new a(sb2.toString(), parcel);
    }

    private static void t(Parcel parcel, int i10, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        String hexString = Integer.toHexString(i11);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i11).length() + 4 + String.valueOf(hexString).length() + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(i11);
        sb2.append(" (0x");
        sb2.append(hexString);
        sb2.append(")");
        throw new a(sb2.toString(), parcel);
    }
}
