package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Deprecated
final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    @Documented
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... subMeshArr) {
            this.subMeshes = subMeshArr;
        }

        public SubMesh getSubMesh(int i10) {
            return this.subMeshes[i10];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }
    }

    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int i10, float[] fArr, float[] fArr2, int i11) {
            boolean z10;
            this.textureId = i10;
            if (((long) fArr.length) * 2 == ((long) fArr2.length) * 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            Assertions.checkArgument(z10);
            this.vertices = fArr;
            this.textureCoords = fArr2;
            this.mode = i11;
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    public Projection(Mesh mesh, int i10) {
        this(mesh, mesh, i10);
    }

    public static Projection createEquirectangular(int i10) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i10);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i10) {
        this.leftMesh = mesh;
        this.rightMesh = mesh2;
        this.stereoMode = i10;
        this.singleMesh = mesh == mesh2;
    }

    public static Projection createEquirectangular(float f10, int i10, int i11, float f11, float f12, int i12) {
        int i13;
        float f13;
        float[] fArr;
        int i14;
        int i15;
        int i16;
        float f14 = f10;
        int i17 = i10;
        int i18 = i11;
        float f15 = f11;
        float f16 = f12;
        Assertions.checkArgument(f14 > 0.0f);
        Assertions.checkArgument(i17 >= 1);
        Assertions.checkArgument(i18 >= 1);
        Assertions.checkArgument(f15 > 0.0f && f15 <= 180.0f);
        Assertions.checkArgument(f16 > 0.0f && f16 <= 360.0f);
        float radians = (float) Math.toRadians((double) f15);
        float radians2 = (float) Math.toRadians((double) f16);
        float f17 = radians / ((float) i17);
        float f18 = radians2 / ((float) i18);
        int i19 = i18 + 1;
        int i20 = ((i19 * 2) + 2) * i17;
        float[] fArr2 = new float[(i20 * 3)];
        float[] fArr3 = new float[(i20 * 2)];
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i21 < i17) {
            float f19 = radians / 2.0f;
            float f20 = (((float) i21) * f17) - f19;
            int i24 = i21 + 1;
            float f21 = (((float) i24) * f17) - f19;
            int i25 = 0;
            while (i25 < i19) {
                float f22 = f20;
                int i26 = i24;
                int i27 = 0;
                while (i27 < 2) {
                    if (i27 == 0) {
                        f13 = f22;
                        i13 = i19;
                    } else {
                        i13 = i19;
                        f13 = f21;
                    }
                    float f23 = ((float) i25) * f18;
                    float f24 = f18;
                    int i28 = i22 + 1;
                    int i29 = i25;
                    double d10 = (double) f14;
                    float f25 = f17;
                    int i30 = i27;
                    double d11 = (double) ((f23 + 3.1415927f) - (radians2 / 2.0f));
                    double d12 = (double) f13;
                    float[] fArr4 = fArr3;
                    float f26 = f21;
                    fArr2[i22] = -((float) (Math.sin(d11) * d10 * Math.cos(d12)));
                    int i31 = i28 + 1;
                    int i32 = i21;
                    fArr2[i28] = (float) (d10 * Math.sin(d12));
                    int i33 = i31 + 1;
                    fArr2[i31] = (float) (d10 * Math.cos(d11) * Math.cos(d12));
                    int i34 = i23 + 1;
                    fArr4[i23] = f23 / radians2;
                    int i35 = i34 + 1;
                    fArr4[i34] = (((float) (i32 + i30)) * f25) / radians;
                    if (i29 == 0 && i30 == 0) {
                        i16 = i11;
                        i15 = i29;
                        i14 = i30;
                    } else {
                        i16 = i11;
                        i15 = i29;
                        i14 = i30;
                        if (!(i15 == i16 && i14 == 1)) {
                            fArr = fArr4;
                            i23 = i35;
                            i22 = i33;
                            i27 = i14 + 1;
                            i18 = i16;
                            i25 = i15;
                            fArr3 = fArr;
                            i21 = i32;
                            i19 = i13;
                            f18 = f24;
                            f17 = f25;
                            f21 = f26;
                        }
                    }
                    System.arraycopy(fArr2, i33 - 3, fArr2, i33, 3);
                    i33 += 3;
                    fArr = fArr4;
                    System.arraycopy(fArr, i35 - 2, fArr, i35, 2);
                    i35 += 2;
                    i23 = i35;
                    i22 = i33;
                    i27 = i14 + 1;
                    i18 = i16;
                    i25 = i15;
                    fArr3 = fArr;
                    i21 = i32;
                    i19 = i13;
                    f18 = f24;
                    f17 = f25;
                    f21 = f26;
                }
                float f27 = f17;
                float f28 = f18;
                float[] fArr5 = fArr3;
                float f29 = f21;
                int i36 = i21;
                int i37 = i25;
                int i38 = i18;
                int i39 = i37 + 1;
                f20 = f22;
                i24 = i26;
                i19 = i19;
                f18 = f28;
                f17 = f27;
                f21 = f29;
                int i40 = i39;
                i18 = i38;
                i25 = i40;
            }
            i17 = i10;
            i21 = i24;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr2, fArr3, 1)), i12);
    }
}
