package com.squareup.picasso;

import java.io.PrintWriter;

public class c0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f32256a;

    /* renamed from: b  reason: collision with root package name */
    public final int f32257b;

    /* renamed from: c  reason: collision with root package name */
    public final long f32258c;

    /* renamed from: d  reason: collision with root package name */
    public final long f32259d;

    /* renamed from: e  reason: collision with root package name */
    public final long f32260e;

    /* renamed from: f  reason: collision with root package name */
    public final long f32261f;

    /* renamed from: g  reason: collision with root package name */
    public final long f32262g;

    /* renamed from: h  reason: collision with root package name */
    public final long f32263h;

    /* renamed from: i  reason: collision with root package name */
    public final long f32264i;

    /* renamed from: j  reason: collision with root package name */
    public final long f32265j;

    /* renamed from: k  reason: collision with root package name */
    public final int f32266k;

    /* renamed from: l  reason: collision with root package name */
    public final int f32267l;

    /* renamed from: m  reason: collision with root package name */
    public final int f32268m;

    /* renamed from: n  reason: collision with root package name */
    public final long f32269n;

    public c0(int i10, int i11, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, int i12, int i13, int i14, long j18) {
        this.f32256a = i10;
        this.f32257b = i11;
        this.f32258c = j10;
        this.f32259d = j11;
        this.f32260e = j12;
        this.f32261f = j13;
        this.f32262g = j14;
        this.f32263h = j15;
        this.f32264i = j16;
        this.f32265j = j17;
        this.f32266k = i12;
        this.f32267l = i13;
        this.f32268m = i14;
        this.f32269n = j18;
    }

    public void a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f32256a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f32257b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((double) ((((float) this.f32257b) / ((float) this.f32256a)) * 100.0f)));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f32258c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f32259d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f32266k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f32260e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f32263h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f32267l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f32261f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f32268m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f32262g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f32264i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f32265j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.f32256a + ", size=" + this.f32257b + ", cacheHits=" + this.f32258c + ", cacheMisses=" + this.f32259d + ", downloadCount=" + this.f32266k + ", totalDownloadSize=" + this.f32260e + ", averageDownloadSize=" + this.f32263h + ", totalOriginalBitmapSize=" + this.f32261f + ", totalTransformedBitmapSize=" + this.f32262g + ", averageOriginalBitmapSize=" + this.f32264i + ", averageTransformedBitmapSize=" + this.f32265j + ", originalBitmapCount=" + this.f32267l + ", transformedBitmapCount=" + this.f32268m + ", timeStamp=" + this.f32269n + '}';
    }
}
