package com.deos.droidnix.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/** Starts a user-approved command in the Termux app context via its documented RUN_COMMAND API. */
public final class TermuxCommandBridge {
    private static final String TERMUX_PACKAGE = "com.termux";
    private static final String ACTION_RUN_COMMAND = "com.termux.RUN_COMMAND";
    private static final String EXTRA_PATH = "com.termux.RUN_COMMAND_PATH";
    private static final String EXTRA_ARGS = "com.termux.RUN_COMMAND_ARGUMENTS";
    private static final String EXTRA_WORKDIR = "com.termux.RUN_COMMAND_WORKDIR";
    private static final String EXTRA_BACKGROUND = "com.termux.RUN_COMMAND_BACKGROUND";
    private static final String EXTRA_SESSION_ACTION = "com.termux.RUN_COMMAND_SESSION_ACTION";
    private static final String TERMUX_BASH = "/data/data/com.termux/files/usr/bin/bash";

    private TermuxCommandBridge() {}

    public static boolean isTermuxInstalled(Context context) {
        try {
            context.getPackageManager().getPackageInfo(TERMUX_PACKAGE, 0);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    public static void run(Context context, String script) {
        if (!isTermuxInstalled(context)) {
            throw new IllegalStateException("Termux is not installed. Install Termux first.");
        }
        Intent intent = new Intent(ACTION_RUN_COMMAND);
        intent.setComponent(new ComponentName(TERMUX_PACKAGE, "com.termux.app.RunCommandService"));
        intent.putExtra(EXTRA_PATH, TERMUX_BASH);
        intent.putExtra(EXTRA_ARGS, new String[]{"-lc", script});
        intent.putExtra(EXTRA_WORKDIR, "/data/data/com.termux/files/home");
        intent.putExtra(EXTRA_BACKGROUND, false);
        intent.putExtra(EXTRA_SESSION_ACTION, "0");
        context.startService(intent);
    }
}
