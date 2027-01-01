package com.deos.droidnix.core;

/** Tiny JNI probe used for diagnostics; it does not execute Linux commands. */
public final class NativeInfo {
    static {
        try {
            System.loadLibrary("droidnix");
        } catch (UnsatisfiedLinkError ignored) {
            // The app remains usable if the native diagnostic library is unavailable.
        }
    }

    private NativeInfo() {}
    public static native String cpuAbi();
    public static native int nativeApi();
}
