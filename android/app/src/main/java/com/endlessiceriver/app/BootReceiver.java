package com.endlessiceriver.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent in) {
        if (in != null && Intent.ACTION_BOOT_COMPLETED.equals(in.getAction())) Reminder.restore(c);
    }
}
