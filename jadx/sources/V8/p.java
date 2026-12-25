package V8;

import android.media.AudioDeviceInfo;
import android.os.Bundle;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static final File a(File file) throws IOException {
        p026bb.n.g(file, "dir");
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        throw new IOException("Couldn't create directory '" + file + "'");
    }

    public static final Bundle b(AudioDeviceInfo audioDeviceInfo) {
        String str;
        p026bb.n.g(audioDeviceInfo, "deviceInfo");
        Bundle bundle = new Bundle();
        int type = audioDeviceInfo.getType();
        if (type == 3) {
            str = "MicrophoneWired";
        } else if (type == 15) {
            str = "MicrophoneBuiltIn";
        } else if (type == 18) {
            str = "Telephony";
        } else if (type != 7) {
            str = type != 8 ? "Unknown device type" : "BluetoothA2DP";
        } else {
            str = "BluetoothSCO";
        }
        bundle.putString("name", audioDeviceInfo.getProductName().toString());
        bundle.putString("type", str);
        bundle.putString("uid", String.valueOf(audioDeviceInfo.getId()));
        return bundle;
    }
}
