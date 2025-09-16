package net.fxgear.fitnshop.a;

import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: FXDiskCache */
public class FXDiskCache {

    /* renamed from: a  reason: collision with root package name */
    private static final String f882a = "c";

    /* renamed from: b  reason: collision with root package name */
    private final String f883b;
    private final String c;
    private Context d;
    /* access modifiers changed from: private */
    public File e;
    /* access modifiers changed from: private */
    public long f;
    private Handler g;
    private HandlerThread h;
    /* access modifiers changed from: private */
    public Object i;
    private Handler.Callback j;

    /* compiled from: FXDiskCache */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f886a = "FXDiskCache";

        /* renamed from: b  reason: collision with root package name */
        public long f887b = 10485760;
    }

    public c(Context context, String str) {
        this(context, str, (a) null);
    }

    public c(Context context, String str, a aVar) {
        this.i = new Object();
        this.j = new Handler.Callback() {
            public boolean handleMessage(Message message) {
                switch (message.what) {
                    case 98:
                        c.this.b();
                        return false;
                    case 99:
                        long j = 0;
                        synchronized (c.this.i) {
                            ArrayList a2 = c.this.b(c.this.e);
                            if (a2 != null) {
                                Iterator it = a2.iterator();
                                while (it.hasNext()) {
                                    j += ((File) it.next()).length();
                                }
                            }
                        }
                        if (j < c.this.f) {
                            return false;
                        }
                        c.this.d();
                        return false;
                    default:
                        return false;
                }
            }
        };
        this.d = context.getApplicationContext();
        this.f883b = str;
        this.c = f882a + "_" + this.f883b;
        if (aVar == null) {
            this.f = 10485760;
            this.e = a(context, "FXDiskCache");
        } else {
            this.f = aVar.f887b;
            this.e = a(context, aVar.f886a);
        }
        this.h = new HandlerThread(this.c);
        this.h.start();
        this.g = new Handler(this.h.getLooper(), this.j);
        c();
    }

    public void a() {
        Log.d(this.c, "Destroy()+");
        if (this.g != null) {
            this.g.removeCallbacksAndMessages((Object) null);
            this.g = null;
        }
        if (this.h != null) {
            this.h.quitSafely();
            this.h = null;
        }
    }

    private File a(Context context, String str) {
        String str2;
        if ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) {
            str2 = a(context);
        } else {
            str2 = context.getCacheDir().getPath();
        }
        return new File(str2, str);
    }

    private String a(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return externalCacheDir.getAbsolutePath();
        }
        return Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache/");
    }

    private void c() {
        Log.d(this.c, "calculateCurrentSize()+");
        if (this.g != null) {
            this.g.removeMessages(99);
            this.g.sendEmptyMessage(99);
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        Log.d(this.c, "removeOldCacheFiles()+");
        synchronized (this.i) {
            ArrayList<File> b2 = b(this.e);
            if (b2 != null && !b2.isEmpty()) {
                Collections.sort(b2, new Comparator<File>() {
                    /* renamed from: a */
                    public int compare(File file, File file2) {
                        if (file.lastModified() > file2.lastModified()) {
                            return -1;
                        }
                        return file.lastModified() < file2.lastModified() ? 1 : 0;
                    }
                });
                int i2 = 0;
                long j2 = 0;
                while (true) {
                    if (i2 >= b2.size()) {
                        break;
                    }
                    File file = b2.get(i2);
                    j2 += file.length();
                    if (this.f == 0) {
                        break;
                    } else if (j2 >= this.f / 2) {
                        break;
                    } else {
                        b2.remove(file);
                        i2++;
                    }
                }
                if (!b2.isEmpty()) {
                    Iterator<File> it = b2.iterator();
                    while (it.hasNext()) {
                        File next = it.next();
                        if (next.exists()) {
                            if (next.isFile()) {
                                if (next.delete()) {
                                    a(next.getParentFile());
                                }
                            } else if (next.isDirectory()) {
                                a(next);
                            }
                        }
                    }
                }
            }
        }
    }

    private void a(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                file.delete();
            }
        }
    }

    /* access modifiers changed from: private */
    public ArrayList<File> b(File file) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        ArrayList<File> arrayList = new ArrayList<>();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return arrayList;
        }
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                arrayList.add(file2);
            } else if (file2.isDirectory()) {
                arrayList.addAll(b(file2));
            }
        }
        return arrayList;
    }

    private boolean b(String str) {
        boolean z;
        synchronized (this.i) {
            String c2 = c(str);
            z = c2 != null && new File(c2).exists();
        }
        return z;
    }

    private String c(String str) {
        if (str != null) {
            try {
                StringBuilder sb = new StringBuilder(32);
                MessageDigest instance = MessageDigest.getInstance("MD5");
                instance.update(str.getBytes());
                byte[] digest = instance.digest();
                for (int i2 = 0; i2 < 16; i2++) {
                    sb.append(String.format("%02X", new Object[]{Byte.valueOf(digest[i2])}));
                }
                String sb2 = sb.toString();
                return (this.e.getAbsolutePath() + File.separator + sb2.substring(0, 2)) + File.separator + sb2;
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public String a(String str) {
        String c2 = c(str);
        if (!b(str)) {
            synchronized (this.i) {
                File parentFile = new File(c2).getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                if (a(str, c2)) {
                    c();
                } else {
                    Log.e(this.c, "ERROR :: download file fail.");
                    File file = new File(c2);
                    if (file.exists()) {
                        file.delete();
                    }
                    c2 = null;
                }
            }
        }
        return c2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0187 A[Catch:{ Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x018c A[Catch:{ Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01a0 A[SYNTHETIC, Splitter:B:110:0x01a0] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x01a5 A[Catch:{ Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01aa A[Catch:{ Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01b1 A[SYNTHETIC, Splitter:B:118:0x01b1] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x01b9 A[Catch:{ Exception -> 0x01b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x01be A[Catch:{ Exception -> 0x01b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x016a A[SYNTHETIC, Splitter:B:88:0x016a] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x016f A[Catch:{ Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0174 A[Catch:{ Exception -> 0x0133 }] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0182 A[SYNTHETIC, Splitter:B:99:0x0182] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:107:0x0194=Splitter:B:107:0x0194, B:85:0x0165=Splitter:B:85:0x0165, B:96:0x017d=Splitter:B:96:0x017d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = f882a
            java.lang.String r1 = "DownloadFile()+"
            android.util.Log.i(r0, r1)
            r0 = 0
            if (r11 == 0) goto L_0x01ce
            if (r12 != 0) goto L_0x000e
            goto L_0x01ce
        L_0x000e:
            android.content.Context r1 = r10.d
            boolean r1 = net.fxgear.fitnshop.h.d(r1)
            if (r1 == 0) goto L_0x01c6
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.Thread r2 = r2.getThread()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0031
            java.lang.String r11 = f882a
            java.lang.String r12 = "ERROR :: illegal state"
            android.util.Log.e(r11, r12)
            goto L_0x01ec
        L_0x0031:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            boolean r1 = r1.isInterrupted()
            if (r1 == 0) goto L_0x0044
            java.lang.String r11 = f882a
            java.lang.String r12 = "cancel download"
            android.util.Log.e(r11, r12)
            goto L_0x01ec
        L_0x0044:
            java.io.File r1 = new java.io.File
            r1.<init>(r12)
            java.io.File r12 = r1.getParentFile()
            boolean r12 = r12.exists()
            if (r12 != 0) goto L_0x005b
            java.io.File r12 = r1.getParentFile()
            r12.mkdirs()
            goto L_0x0064
        L_0x005b:
            boolean r12 = r1.exists()
            if (r12 == 0) goto L_0x0064
            r1.delete()
        L_0x0064:
            r12 = 0
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch:{ NumberFormatException -> 0x0190, MalformedURLException -> 0x0179, IOException -> 0x0161, all -> 0x015c }
            java.lang.String r3 = "rw"
            r2.<init>(r1, r3)     // Catch:{ NumberFormatException -> 0x0190, MalformedURLException -> 0x0179, IOException -> 0x0161, all -> 0x015c }
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            boolean r3 = r3.isInterrupted()     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            if (r3 == 0) goto L_0x0080
            java.lang.String r11 = f882a     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            java.lang.String r1 = "cancel download"
            android.util.Log.e(r11, r1)     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            r11 = r12
            goto L_0x012d
        L_0x0080:
            java.net.URL r3 = new java.net.URL     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            r3.<init>(r11)     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            java.net.URLConnection r11 = r3.openConnection()     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            java.net.HttpURLConnection r11 = (java.net.HttpURLConnection) r11     // Catch:{ NumberFormatException -> 0x0158, MalformedURLException -> 0x0154, IOException -> 0x0150, all -> 0x014b }
            r3 = 5000(0x1388, float:7.006E-42)
            r11.setConnectTimeout(r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r3 = 10000(0x2710, float:1.4013E-41)
            r11.setReadTimeout(r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r11.connect()     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.lang.String r3 = "Content-Length"
            java.lang.String r3 = r11.getHeaderField(r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            long r3 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x0117
            java.lang.Thread r7 = java.lang.Thread.currentThread()     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            boolean r7 = r7.isInterrupted()     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            if (r7 == 0) goto L_0x00bb
            java.lang.String r1 = f882a     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.lang.String r3 = "cancel download"
            android.util.Log.e(r1, r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            goto L_0x012d
        L_0x00bb:
            long r7 = net.fxgear.fitnshop.h.a((java.io.File) r1)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 <= 0) goto L_0x00cc
            java.lang.String r1 = f882a     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.lang.String r3 = "ERROR :: insufficient space"
            android.util.Log.e(r1, r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            goto L_0x012d
        L_0x00cc:
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.io.BufferedInputStream r7 = new java.io.BufferedInputStream     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.io.InputStream r8 = r11.getInputStream()     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r7.<init>(r8)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r12 = 0
        L_0x00da:
            int r8 = r7.read(r1)     // Catch:{ NumberFormatException -> 0x0112, MalformedURLException -> 0x010d, IOException -> 0x0108, all -> 0x0103 }
            r9 = -1
            if (r8 == r9) goto L_0x0100
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch:{ NumberFormatException -> 0x0112, MalformedURLException -> 0x010d, IOException -> 0x0108, all -> 0x0103 }
            boolean r9 = r9.isInterrupted()     // Catch:{ NumberFormatException -> 0x0112, MalformedURLException -> 0x010d, IOException -> 0x0108, all -> 0x0103 }
            if (r9 == 0) goto L_0x00f3
            java.lang.String r12 = f882a     // Catch:{ NumberFormatException -> 0x0112, MalformedURLException -> 0x010d, IOException -> 0x0108, all -> 0x0103 }
            java.lang.String r1 = "cancel download"
            android.util.Log.e(r12, r1)     // Catch:{ NumberFormatException -> 0x0112, MalformedURLException -> 0x010d, IOException -> 0x0108, all -> 0x0103 }
            goto L_0x0101
        L_0x00f3:
            if (r8 <= 0) goto L_0x00fa
            r2.write(r1, r0, r8)     // Catch:{ NumberFormatException -> 0x0112, MalformedURLException -> 0x010d, IOException -> 0x0108, all -> 0x0103 }
            long r8 = (long) r8
            long r5 = r5 + r8
        L_0x00fa:
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 != 0) goto L_0x00da
            r12 = 1
            goto L_0x00da
        L_0x0100:
            r0 = r12
        L_0x0101:
            r12 = r7
            goto L_0x012d
        L_0x0103:
            r12 = move-exception
            r0 = r12
            r12 = r7
            goto L_0x01af
        L_0x0108:
            r12 = move-exception
            r1 = r12
            r12 = r7
            goto L_0x0165
        L_0x010d:
            r12 = move-exception
            r1 = r12
            r12 = r7
            goto L_0x017d
        L_0x0112:
            r12 = move-exception
            r1 = r12
            r12 = r7
            goto L_0x0194
        L_0x0117:
            java.lang.String r1 = f882a     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r5.<init>()     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.lang.String r6 = "ERROR :: invalid download file length : "
            r5.append(r6)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            r5.append(r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            java.lang.String r3 = r5.toString()     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
            android.util.Log.e(r1, r3)     // Catch:{ NumberFormatException -> 0x0148, MalformedURLException -> 0x0146, IOException -> 0x0144 }
        L_0x012d:
            if (r12 == 0) goto L_0x0135
            r12.close()     // Catch:{ Exception -> 0x0133 }
            goto L_0x0135
        L_0x0133:
            r11 = move-exception
            goto L_0x013f
        L_0x0135:
            if (r11 == 0) goto L_0x013a
            r11.disconnect()     // Catch:{ Exception -> 0x0133 }
        L_0x013a:
            r2.close()     // Catch:{ Exception -> 0x0133 }
            goto L_0x01ec
        L_0x013f:
            r11.printStackTrace()
            goto L_0x01ec
        L_0x0144:
            r1 = move-exception
            goto L_0x0165
        L_0x0146:
            r1 = move-exception
            goto L_0x017d
        L_0x0148:
            r1 = move-exception
            goto L_0x0194
        L_0x014b:
            r11 = move-exception
            r0 = r11
            r11 = r12
            goto L_0x01af
        L_0x0150:
            r11 = move-exception
            r1 = r11
            r11 = r12
            goto L_0x0165
        L_0x0154:
            r11 = move-exception
            r1 = r11
            r11 = r12
            goto L_0x017d
        L_0x0158:
            r11 = move-exception
            r1 = r11
            r11 = r12
            goto L_0x0194
        L_0x015c:
            r11 = move-exception
            r0 = r11
            r11 = r12
            r2 = r11
            goto L_0x01af
        L_0x0161:
            r11 = move-exception
            r1 = r11
            r11 = r12
            r2 = r11
        L_0x0165:
            r1.printStackTrace()     // Catch:{ all -> 0x01ae }
            if (r12 == 0) goto L_0x016d
            r12.close()     // Catch:{ Exception -> 0x0133 }
        L_0x016d:
            if (r11 == 0) goto L_0x0172
            r11.disconnect()     // Catch:{ Exception -> 0x0133 }
        L_0x0172:
            if (r2 == 0) goto L_0x01ec
            r2.close()     // Catch:{ Exception -> 0x0133 }
            goto L_0x01ec
        L_0x0179:
            r11 = move-exception
            r1 = r11
            r11 = r12
            r2 = r11
        L_0x017d:
            r1.printStackTrace()     // Catch:{ all -> 0x01ae }
            if (r12 == 0) goto L_0x0185
            r12.close()     // Catch:{ Exception -> 0x0133 }
        L_0x0185:
            if (r11 == 0) goto L_0x018a
            r11.disconnect()     // Catch:{ Exception -> 0x0133 }
        L_0x018a:
            if (r2 == 0) goto L_0x01ec
            r2.close()     // Catch:{ Exception -> 0x0133 }
            goto L_0x01ec
        L_0x0190:
            r11 = move-exception
            r1 = r11
            r11 = r12
            r2 = r11
        L_0x0194:
            java.lang.String r3 = f882a     // Catch:{ all -> 0x01ae }
            java.lang.String r4 = "ERROR :: invalid download file length."
            android.util.Log.e(r3, r4)     // Catch:{ all -> 0x01ae }
            r1.printStackTrace()     // Catch:{ all -> 0x01ae }
            if (r12 == 0) goto L_0x01a3
            r12.close()     // Catch:{ Exception -> 0x0133 }
        L_0x01a3:
            if (r11 == 0) goto L_0x01a8
            r11.disconnect()     // Catch:{ Exception -> 0x0133 }
        L_0x01a8:
            if (r2 == 0) goto L_0x01ec
            r2.close()     // Catch:{ Exception -> 0x0133 }
            goto L_0x01ec
        L_0x01ae:
            r0 = move-exception
        L_0x01af:
            if (r12 == 0) goto L_0x01b7
            r12.close()     // Catch:{ Exception -> 0x01b5 }
            goto L_0x01b7
        L_0x01b5:
            r11 = move-exception
            goto L_0x01c2
        L_0x01b7:
            if (r11 == 0) goto L_0x01bc
            r11.disconnect()     // Catch:{ Exception -> 0x01b5 }
        L_0x01bc:
            if (r2 == 0) goto L_0x01c5
            r2.close()     // Catch:{ Exception -> 0x01b5 }
            goto L_0x01c5
        L_0x01c2:
            r11.printStackTrace()
        L_0x01c5:
            throw r0
        L_0x01c6:
            java.lang.String r11 = f882a
            java.lang.String r12 = "ERROR :: network disconnected"
            android.util.Log.e(r11, r12)
            goto L_0x01ec
        L_0x01ce:
            java.lang.String r1 = f882a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "ERROR :: param error, url : "
            r2.append(r3)
            r2.append(r11)
            java.lang.String r11 = ", filePath : "
            r2.append(r11)
            r2.append(r12)
            java.lang.String r11 = r2.toString()
            android.util.Log.e(r1, r11)
        L_0x01ec:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.a.c.a(java.lang.String, java.lang.String):boolean");
    }

    public void b() {
        synchronized (this.i) {
            ArrayList<File> b2 = b(this.e);
            if (b2 != null && !b2.isEmpty()) {
                Iterator<File> it = b2.iterator();
                while (it.hasNext()) {
                    File next = it.next();
                    if (next.exists()) {
                        if (next.isFile()) {
                            if (next.delete()) {
                                a(next.getParentFile());
                            }
                        } else if (next.isDirectory()) {
                            a(next);
                        }
                    }
                }
            }
        }
    }
}
