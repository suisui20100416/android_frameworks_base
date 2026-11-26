/*
 * Compatibility stub for Broadcom FM native handler.
 *
 * libbluetooth_jni.so registers the native methods of this class and the
 * com.adapter.fm variant unconditionally; missing classes make
 * RegisterNatives abort the Bluetooth process. On CM11 the FM stack is not
 * shipped, so the methods are never invoked - they only need to exist for
 * JNI registration.
 */
package com.broadcom.fm.fmreceiver;

public class FmNativehandler {
    public native void classInitNative();
    public native void initializeNative();
    public native void cleanupNative();
    public native boolean enableFmNative(int i);
    public native boolean disableFmNative(boolean b);
    public native boolean tuneNative(int i);
    public native boolean muteNative(boolean b);
    public native boolean searchNative(int i1, int i2, int i3, int i4);
    public native boolean comboSearchNative(int i1, int i2, int i3, int i4,
            int i5, boolean b, int i6, int i7);
    public native boolean searchAbortNative();
    public native boolean setRdsModeNative(boolean b1, boolean b2, int i);
    public native boolean setAudioModeNative(int i);
    public native boolean setAudioPathNative(int i);
    public native boolean setScanStepNative(int i);
    public native boolean setRegionNative(int i);
    public native boolean configureDeemphasisNative(int i);
    public native boolean estimateNoiseFloorNative(int i);
    public native boolean getAudioQualityNative(boolean b);
    public native boolean configureSignalNotificationNative(int i);
    public native boolean setFMVolumeNative(int i);
    public native boolean setSnrThresholdNative(int i);
}
