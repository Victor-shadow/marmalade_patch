package com.nikka.sf2re;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2MultipartHttpTransport.smali */
public final class Sf2MultipartHttpTransport {
    private Sf2MultipartHttpTransport() {
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2MultipartHttpTransport$Event.smali */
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

    public static Job post(String str, String str2, boolean z, String str3, byte[] bArr) {
        if (bArr == null || str3 == null || str2 == null || z) {
            return null;
        }
        return new Job(str, str2, str3, (byte[]) bArr.clone(), true);
    }

    public static Job fixedPost(String str, String str2, boolean z, String str3, byte[] bArr) {
        if (bArr == null || str3 == null || str2 == null || z) {
            return null;
        }
        return new Job(str, str2, str3, (byte[]) bArr.clone(), false);
    }

    public static Job get(String str, String str2, boolean z) {
        if (str2 == null || z) {
            return null;
        }
        return new Job(str, str2, null, null, false);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2MultipartHttpTransport$Job.smali */
    public static final class Job implements Runnable {
        private final String agent;
        private int allocationBound;
        private final byte[] body;
        private int chunkRemaining;
        private boolean closed;
        private final String contentType;
        private ByteArrayOutputStream currentBytes;
        private Timer deadline;
        private int expectedBytes;
        private boolean finished;
        private InputStream input;
        private int interval;
        private int maximum;
        private int pendingPosition;
        private boolean reading;
        private final boolean requestChunked;
        private boolean responseChunked;
        private Socket socket;
        private int statusCode;
        private boolean timedOut;
        private int totalReceived;
        private final String url;
        private final ArrayDeque<Event> events = new ArrayDeque<>();
        private byte[] pending = new byte[0];

        Job(String str, String str2, String str3, byte[] bArr, boolean z) {
            this.url = str;
            this.agent = str2;
            this.contentType = str3;
            this.body = bArr;
            this.requestChunked = z;
            Thread thread = new Thread(this, "SF2 multipart HTTP transport");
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
                    Timer timer = new Timer("SF2 multipart read deadline", true);
                    this.deadline = timer;
                    timer.schedule(new TimerTask() { // from class: com.nikka.sf2re.Sf2MultipartHttpTransport.Job.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            synchronized (Job.this) {
                                if (!Job.this.closed && Job.this.reading) {
                                    Job.this.timedOut = true;
                                    Job.this.reading = false;
                                    Job.this.events.add(new Event(false, false, true, Job.this.statusCode, Job.this.totalReceived, Job.this.expectedBytes, Job.this.allocationBound, Job.this.currentBytes.toByteArray(), false));
                                    if (Job.this.deadline != null) {
                                        Job.this.deadline.cancel();
                                        Job.this.deadline = null;
                                    }
                                    Socket socket = Job.this.socket;
                                    Job.this.notifyAll();
                                    Job.closeSocket(socket);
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
            Socket socket;
            synchronized (this) {
                this.closed = true;
                this.events.clear();
                notifyAll();
                socket = this.socket;
                Timer timer = this.deadline;
                if (timer != null) {
                    timer.cancel();
                    this.deadline = null;
                }
            }
            closeSocket(socket);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void closeSocket(Socket socket) {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                }
            }
        }

        private synchronized void publish(Event event) {
            if (!this.closed && !this.timedOut) {
                this.events.add(event);
            }
        }

        private static int boundary(byte[] bArr, int i, boolean z) {
            int i2;
            while (true) {
                int i3 = i + 1;
                if (i3 < bArr.length) {
                    if (bArr[i] == 13 && bArr[i3] == 10 && (!z || ((i2 = i + 3) < bArr.length && bArr[i + 2] == 13 && bArr[i2] == 10))) {
                        return i;
                    }
                    i = i3;
                } else {
                    return -1;
                }
            }
        }

        private void appendPending(byte[] bArr, int i) throws IOException {
            byte[] bArr2 = this.pending;
            int length = bArr2.length;
            int i2 = this.pendingPosition;
            int i3 = length - i2;
            if (i < 0 || i3 > 65536 - i) {
                throw new IOException("HTTP chunk header bound");
            }
            byte[] bArr3 = new byte[i3 + i];
            System.arraycopy(bArr2, i2, bArr3, 0, i3);
            System.arraycopy(bArr, 0, bArr3, i3, i);
            this.pending = bArr3;
            this.pendingPosition = 0;
        }

        private boolean parseChunk() throws IOException {
            int iDigit;
            boolean z = false;
            int iBoundary = boundary(this.pending, this.pendingPosition, false);
            if (iBoundary < 0) {
                return false;
            }
            byte[] bArr = this.pending;
            int i = this.pendingPosition;
            String str = new String(bArr, i, iBoundary - i, "ISO-8859-1");
            int i2 = 0;
            while (i2 < str.length() && str.charAt(i2) <= ' ') {
                i2++;
            }
            if (i2 < str.length() && (str.charAt(i2) == '+' || str.charAt(i2) == '-')) {
                int i3 = i2 + 1;
                z = str.charAt(i2) == '-';
                i2 = i3;
            }
            int i4 = i2 + 1;
            if (i4 < str.length() && str.charAt(i2) == '0' && (str.charAt(i4) == 'x' || str.charAt(i4) == 'X')) {
                i2 += 2;
            }
            int i5 = i2;
            long j = 0;
            while (i5 < str.length() && (iDigit = Character.digit(str.charAt(i5), 16)) >= 0) {
                if (j > ((long) (2147483645 - iDigit)) / 16) {
                    throw new IOException("HTTP chunk length bound");
                }
                j = (j * 16) + ((long) iDigit);
                i5++;
            }
            if (i2 != i5 && !z) {
                this.pendingPosition = iBoundary + 2;
                this.chunkRemaining = ((int) j) + 2;
                if (j == 0) {
                    this.finished = true;
                    synchronized (this) {
                        this.expectedBytes = this.totalReceived;
                    }
                }
                return true;
            }
            throw new IOException("invalid HTTP chunk length");
        }

        private boolean nextChunk(boolean z) throws IOException {
            if (parseChunk()) {
                return true;
            }
            int iAvailable = this.input.available();
            if (!z && iAvailable <= 0) {
                return false;
            }
            byte[] bArr = new byte[128];
            int i = this.input.read(bArr, 0, iAvailable > 0 ? Math.min(128, iAvailable) : 128);
            if (i < 0) {
                throw new IOException("incomplete HTTP chunk header");
            }
            if (i > 0) {
                appendPending(bArr, i);
            }
            return parseChunk();
        }

        private int raw(byte[] bArr, int i) throws IOException {
            int length = this.pending.length - this.pendingPosition;
            if (length <= 0) {
                return this.input.read(bArr, 0, i);
            }
            int iMin = Math.min(length, i);
            System.arraycopy(this.pending, this.pendingPosition, bArr, 0, iMin);
            this.pendingPosition += iMin;
            return iMin;
        }

        /* JADX WARN: Code duplicated, block: B:94:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
        private void decoded(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
            int i2;
            int i3;
            int iMin = Math.min(1024, Math.max(2, i));
            byte[] bArr = new byte[iMin];
            while (byteArrayOutputStream.size() < i) {
                if (this.responseChunked) {
                    if (!this.finished) {
                        if (this.chunkRemaining == 0) {
                            while (!nextChunk(true)) {
                            }
                            if (this.finished) {
                                return;
                            }
                        }
                        if (this.chunkRemaining > 2) {
                            int iRaw = raw(bArr, Math.min(iMin, Math.min(i - byteArrayOutputStream.size(), this.chunkRemaining - 2)));
                            if (iRaw < 0) {
                                throw new IOException("incomplete HTTP chunk payload");
                            }
                            if (iRaw != 0) {
                                synchronized (this) {
                                    if (!this.closed && !this.timedOut) {
                                        byteArrayOutputStream.write(bArr, 0, iRaw);
                                        this.totalReceived += iRaw;
                                        this.chunkRemaining -= iRaw;
                                    }
                                    return;
                                }
                            }
                            continue;
                        }
                        while (true) {
                            i2 = this.chunkRemaining;
                            if (i2 <= 0 || i2 > 2) {
                                break;
                            }
                            int iRaw2 = raw(bArr, i2);
                            if (iRaw2 < 0) {
                                throw new IOException("incomplete HTTP chunk separator");
                            }
                            this.chunkRemaining -= iRaw2;
                        }
                        if (i2 == 0) {
                            nextChunk(false);
                        }
                        synchronized (this) {
                            i3 = this.expectedBytes;
                            if (i3 == 0 && this.totalReceived == i3) {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    int iRaw3 = raw(bArr, Math.min(iMin, i - byteArrayOutputStream.size()));
                    if (iRaw3 < 0) {
                        synchronized (this) {
                            int i4 = this.expectedBytes;
                            if (i4 != 0 && i4 != this.totalReceived) {
                                throw new IOException("incomplete HTTP content");
                            }
                            this.expectedBytes = this.totalReceived;
                        }
                        return;
                    }
                    if (iRaw3 != 0) {
                        synchronized (this) {
                            if (!this.closed && !this.timedOut) {
                                byteArrayOutputStream.write(bArr, 0, iRaw3);
                                this.totalReceived += iRaw3;
                                synchronized (this) {
                                    i3 = this.expectedBytes;
                                    if (i3 == 0) {
                                    }
                                }
                            }
                            return;
                        }
                    }
                    continue;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            int i;
            Socket socket;
            String str;
            int i2;
            int iMax;
            boolean z2;
            Socket socket2;
            boolean z3;
            boolean z4;
            try {
                try {
                    URL url = new URL(this.url);
                    String protocol = url.getProtocol();
                    String host = url.getHost();
                    if ((!protocol.equals("http") && !protocol.equals("https")) || host.length() == 0 || url.getUserInfo() != null) {
                        throw new IOException("unsupported HTTP endpoint");
                    }
                    boolean zEquals = protocol.equals("https");
                    int port = url.getPort() >= 0 ? url.getPort() : zEquals ? 443 : 80;
                    Socket socket3 = new Socket();
                    synchronized (this) {
                        if (this.closed) {
                            closeSocket(socket3);
                            synchronized (this) {
                                socket2 = this.socket;
                                this.socket = null;
                            }
                        } else {
                            this.socket = socket3;
                            socket3.connect(new InetSocketAddress(host, port));
                            Socket socket4 = socket3;
                            if (zEquals) {
                                SSLSocket sSLSocket = (SSLSocket) ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(socket3, host, port, true);
                                synchronized (this) {
                                    if (this.closed) {
                                        closeSocket(sSLSocket);
                                        synchronized (this) {
                                            socket2 = this.socket;
                                            this.socket = null;
                                        }
                                    } else {
                                        this.socket = sSLSocket;
                                        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                                        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
                                        sSLSocket.setSSLParameters(sSLParameters);
                                        sSLSocket.startHandshake();
                                        socket4 = sSLSocket;
                                    }
                                }
                            }
                            String file = url.getFile();
                            if (file.length() == 0) {
                                file = "/";
                            }
                            if (file.indexOf(13) >= 0 || file.indexOf(10) >= 0 || this.agent.indexOf(13) >= 0 || this.agent.indexOf(10) >= 0 || ((str = this.contentType) != null && (str.indexOf(13) >= 0 || this.contentType.indexOf(10) >= 0))) {
                                throw new IOException("invalid HTTP header bytes");
                            }
                            if (host.indexOf(58) >= 0 && !host.startsWith("[")) {
                                host = "[" + host + "]";
                            }
                            if (url.getPort() >= 0) {
                                host = String.valueOf(host) + ":" + port;
                            }
                            OutputStream outputStream = socket4.getOutputStream();
                            String str2 = String.valueOf(this.body == null ? "GET " : "POST ") + file + " HTTP/1.1\r\nHost: " + host + "\r\nUser-Agent: " + this.agent;
                            if (this.body != null) {
                                str2 = String.valueOf(str2) + (this.requestChunked ? "\r\nTransfer-Encoding: chunked" : "\r\nContent-Length: " + this.body.length) + "\r\nContent-Type: " + this.contentType;
                            }
                            outputStream.write((String.valueOf(str2) + "\r\n\r\n").getBytes("ISO-8859-1"));
                            byte[] bArr = this.body;
                            if (bArr != null) {
                                outputStream.write(bArr);
                            }
                            outputStream.flush();
                            this.input = socket4.getInputStream();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[64];
                            int iBoundary = -1;
                            while (iBoundary < 0) {
                                int i3 = this.input.read(bArr2);
                                if (i3 < 0) {
                                    throw new IOException("incomplete HTTP header");
                                }
                                byteArrayOutputStream.write(bArr2, 0, i3);
                                if (byteArrayOutputStream.size() > 65536) {
                                    throw new IOException("HTTP header bound");
                                }
                                iBoundary = boundary(byteArrayOutputStream.toByteArray(), 0, true);
                            }
                            if (zEquals) {
                                while (this.input.available() > 0) {
                                    InputStream inputStream = this.input;
                                    int i4 = inputStream.read(bArr2, 0, Math.min(64, inputStream.available()));
                                    if (i4 < 0) {
                                        throw new IOException("incomplete TLS HTTP header");
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i4);
                                    if (byteArrayOutputStream.size() > 65536) {
                                        throw new IOException("TLS HTTP pending bound");
                                    }
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            this.pending = Arrays.copyOfRange(byteArray, iBoundary + 4, byteArray.length);
                            String[] strArrSplit = new String(byteArray, 0, iBoundary, "ISO-8859-1").split("\r\n");
                            String str3 = strArrSplit[0];
                            int iIndexOf = str3.indexOf(32);
                            if (!str3.startsWith("HTTP/") || iIndexOf < 0 || str3.length() < (i2 = iIndexOf + 4)) {
                                throw new IOException("invalid HTTP status");
                            }
                            int i5 = Integer.parseInt(str3.substring(iIndexOf + 1, i2));
                            int i6 = 0;
                            boolean z5 = false;
                            for (int i7 = 1; i7 < strArrSplit.length; i7++) {
                                try {
                                    String str4 = strArrSplit[i7];
                                    int iIndexOf2 = str4.indexOf(58);
                                    if (iIndexOf2 < 0) {
                                        throw new IOException("invalid HTTP field");
                                    }
                                    String lowerCase = str4.substring(0, iIndexOf2).toLowerCase(Locale.US);
                                    String strTrim = str4.substring(iIndexOf2 + 1).trim();
                                    if (lowerCase.equals("content-length") && !z5) {
                                        long j = Long.parseLong(strTrim);
                                        if (j < 0 || j > 2147483647L) {
                                            throw new IOException("HTTP length bound");
                                        }
                                        i6 = (int) j;
                                        z5 = true;
                                    } else if (lowerCase.equals("transfer-encoding") && strTrim.indexOf("chunked") >= 0) {
                                        this.responseChunked = true;
                                    }
                                } catch (Exception e) {
                                    i = i5;
                                    z = false;
                                }
                            }
                            synchronized (this) {
                                this.statusCode = i5;
                                this.expectedBytes = i6;
                            }
                            if (this.responseChunked) {
                                parseChunk();
                            }
                            synchronized (this) {
                                iMax = this.expectedBytes;
                                if (iMax == 0) {
                                    iMax = Math.max(0, this.chunkRemaining - 2);
                                }
                                this.allocationBound = iMax;
                            }
                            try {
                                publish(new Event(true, false, false, i5, 0, this.expectedBytes, iMax, null, false));
                                while (true) {
                                    synchronized (this) {
                                        while (true) {
                                            z2 = this.closed;
                                            if (z2 || this.reading) {
                                                break;
                                                break;
                                            }
                                            wait();
                                        }
                                        if (z2 || this.timedOut) {
                                            break;
                                        }
                                        int i8 = this.maximum;
                                        int i9 = this.interval;
                                        ByteArrayOutputStream byteArrayOutputStream2 = this.currentBytes;
                                        try {
                                            socket4.setSoTimeout(i9);
                                            decoded(byteArrayOutputStream2, i8);
                                            z3 = false;
                                            z4 = false;
                                        } catch (SocketTimeoutException e2) {
                                            z3 = false;
                                            z4 = true;
                                        } catch (IOException e3) {
                                            z3 = true;
                                            z4 = false;
                                        }
                                        synchronized (this) {
                                            if (!this.closed && !this.timedOut) {
                                                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                this.reading = false;
                                                Timer timer = this.deadline;
                                                if (timer != null) {
                                                    timer.cancel();
                                                    this.deadline = null;
                                                }
                                                this.events.add(new Event(false, z3, z4, i5, this.totalReceived, this.expectedBytes, this.allocationBound, byteArray2, false));
                                            }
                                        }
                                        synchronized (this) {
                                            socket2 = this.socket;
                                            this.socket = null;
                                        }
                                    }
                                }
                                synchronized (this) {
                                    socket2 = this.socket;
                                    this.socket = null;
                                }
                            } catch (Exception e4) {
                                i = i5;
                                z = true;
                                publish(new Event(!z, true, false, i, this.totalReceived, this.expectedBytes, this.allocationBound, null, false));
                                synchronized (this) {
                                    socket = this.socket;
                                    this.socket = null;
                                }
                                closeSocket(socket);
                                return;
                            }
                        }
                    }
                    closeSocket(socket2);
                } catch (Exception e5) {
                    z = false;
                    i = 0;
                }
            } catch (Throwable th) {
                synchronized (this) {
                    Socket socket5 = this.socket;
                    this.socket = null;
                    closeSocket(socket5);
                    throw th;
                }
            }
        }
    }
}
