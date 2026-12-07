package com.appsflyer;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/DebugLogQueue.smali */
public final class DebugLogQueue {
    private static final DebugLogQueue INSTANCE = new DebugLogQueue();
    final List<Item> queue = new ArrayList();

    private DebugLogQueue() {
    }

    public static DebugLogQueue getInstance() {
        return INSTANCE;
    }

    public synchronized void push(String str) {
        this.queue.add(new Item(str));
    }

    public synchronized Item pop() {
        return this.queue.isEmpty() ? null : this.queue.remove(0);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/DebugLogQueue$Item.smali */
    public static final class Item {
        private final String msg;
        private final long timestamp = new Date().getTime();

        public Item(String str) {
            this.msg = str;
        }

        public String getMsg() {
            return this.msg;
        }

        public long getTimestamp() {
            return this.timestamp;
        }
    }
}
