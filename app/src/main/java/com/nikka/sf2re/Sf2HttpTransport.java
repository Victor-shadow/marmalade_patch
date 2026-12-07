package com.nikka.sf2re;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayDeque;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2HttpTransport.smali */
public final class Sf2HttpTransport {
    private Sf2HttpTransport() {
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2HttpTransport$Event.smali */
    public static final class Event {
        public final byte[] bytes;
        public final int contentLength;
        public final boolean error;
        public final int expected;
        public final boolean headers;
        public final boolean readTimeout;
        public final int received;
        public final int status;
        public final boolean unsupportedChunked;

        Event(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, byte[] bArr, boolean z4) {
            this.headers = z;
            this.error = z2;
            this.readTimeout = z3;
            this.status = i;
            this.received = i2;
            this.expected = i3;
            this.contentLength = i4;
            this.bytes = bArr;
            this.unsupportedChunked = z4;
        }
    }

    public static Job get(String str, String str2, boolean z) {
        return new Job(str, str2, z, null, null);
    }

    public static Job post(String str, String str2, boolean z, String str3, byte[] bArr) {
        if (bArr == null || str3 == null) {
            return null;
        }
        return new Job(str, str2, z, str3, (byte[]) bArr.clone());
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2HttpTransport$Job.smali */
    public static final class Job implements Runnable {
        private final String agent;
        private final byte[] body;
        private boolean closed;
        private HttpURLConnection connection;
        private final String contentType;
        private ByteArrayOutputStream currentBytes;
        private Timer deadline;
        private final ArrayDeque<Event> events = new ArrayDeque<>();
        private int expectedBytes;
        private InputStream input;
        private int interval;
        private int maximum;
        private boolean reading;
        private final boolean redirects;
        private int statusCode;
        private boolean timedOut;
        private int totalReceived;
        private final String url;

        Job(String str, String str2, boolean z, String str3, byte[] bArr) {
            this.url = str;
            this.agent = str2;
            this.redirects = z;
            this.contentType = str3;
            this.body = bArr;
            Thread thread = new Thread(this, "SF2 HTTP transport");
            thread.setDaemon(true);
            thread.start();
        }

        public synchronized Event take() {
            return this.events.poll();
        }

        public synchronized boolean read(int i, int i2) {
            if (!this.closed && !this.reading && i >= 0 && i2 >= 0) {
                this.maximum = i;
                this.interval = i2;
                this.reading = true;
                this.timedOut = false;
                this.currentBytes = new ByteArrayOutputStream();
                if (i2 > 0) {
                    Timer timer = new Timer("SF2 HTTP read deadline", true);
                    this.deadline = timer;
                    timer.schedule(new TimerTask() { // from class: com.nikka.sf2re.Sf2HttpTransport.Job.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            synchronized (Job.this) {
                                if (!Job.this.closed && Job.this.reading) {
                                    Job.this.timedOut = true;
                                    Job.this.reading = false;
                                    byte[] byteArray = Job.this.currentBytes.toByteArray();
                                    Job.this.totalReceived += byteArray.length;
                                    Job.this.events.add(new Event(false, false, true, Job.this.statusCode, Job.this.totalReceived, Job.this.expectedBytes, Job.this.expectedBytes, byteArray, false));
                                    if (Job.this.deadline != null) {
                                        Job.this.deadline.cancel();
                                        Job.this.deadline = null;
                                    }
                                    HttpURLConnection httpURLConnection = Job.this.connection;
                                    Job.this.notifyAll();
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                }
                            }
                        }
                    }, i2);
                }
                notifyAll();
                return true;
            }
            return false;
        }

        public void close() {
            HttpURLConnection httpURLConnection;
            synchronized (this) {
                this.closed = true;
                this.events.clear();
                notifyAll();
                httpURLConnection = this.connection;
                Timer timer = this.deadline;
                if (timer != null) {
                    timer.cancel();
                    this.deadline = null;
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }

        private synchronized void publish(Event event) {
            if (!this.closed) {
                this.events.add(event);
            }
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x01fb */
        /* JADX WARN: Code duplicated, block: B:215:0x0219  */
        /* JADX WARN: Code duplicated, block: B:216:0x021b  */
        /* JADX WARN: Code duplicated, block: B:220:0x022c A[Catch: IOException -> 0x0230, TRY_LEAVE, TryCatch #5 {IOException -> 0x0230, blocks: (B:218:0x0228, B:220:0x022c), top: B:256:0x0228 }] */
        /* JADX WARN: Code duplicated, block: B:227:0x0239  */
        /* JADX WARN: Code duplicated, block: B:277:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:322:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 600
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.nikka.sf2re.Sf2HttpTransport.Job.run():void");
        }
    }
}
