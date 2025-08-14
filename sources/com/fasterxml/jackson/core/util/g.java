package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

public class g extends JsonParser {

    /* renamed from: b  reason: collision with root package name */
    protected JsonParser f9361b;

    public g(JsonParser jsonParser) {
        this.f9361b = jsonParser;
    }

    public byte[] A(Base64Variant base64Variant) throws IOException {
        return this.f9361b.A(base64Variant);
    }

    @Deprecated
    public JsonParser A1(int i10) {
        this.f9361b.A1(i10);
        return this;
    }

    public void B1(b bVar) {
        this.f9361b.B1(bVar);
    }

    public byte D() throws IOException {
        return this.f9361b.D();
    }

    public i E() {
        return this.f9361b.E();
    }

    public com.fasterxml.jackson.core.g J0() {
        return this.f9361b.J0();
    }

    public JsonLocation L() {
        return this.f9361b.L();
    }

    public short T0() throws IOException {
        return this.f9361b.T0();
    }

    public String V() throws IOException {
        return this.f9361b.V();
    }

    public h W() {
        return this.f9361b.W();
    }

    public int X() {
        return this.f9361b.X();
    }

    public String X0() throws IOException {
        return this.f9361b.X0();
    }

    public BigDecimal Y() throws IOException {
        return this.f9361b.Y();
    }

    public char[] Y0() throws IOException {
        return this.f9361b.Y0();
    }

    public int Z0() throws IOException {
        return this.f9361b.Z0();
    }

    public boolean a() {
        return this.f9361b.a();
    }

    public double a0() throws IOException {
        return this.f9361b.a0();
    }

    public int a1() throws IOException {
        return this.f9361b.a1();
    }

    public boolean b() {
        return this.f9361b.b();
    }

    public Object b0() throws IOException {
        return this.f9361b.b0();
    }

    public JsonLocation b1() {
        return this.f9361b.b1();
    }

    public float c0() throws IOException {
        return this.f9361b.c0();
    }

    public Object c1() throws IOException {
        return this.f9361b.c1();
    }

    public void close() throws IOException {
        this.f9361b.close();
    }

    public void d() {
        this.f9361b.d();
    }

    public int d1() throws IOException {
        return this.f9361b.d1();
    }

    public int e1(int i10) throws IOException {
        return this.f9361b.e1(i10);
    }

    public int f0() throws IOException {
        return this.f9361b.f0();
    }

    public long f1() throws IOException {
        return this.f9361b.f1();
    }

    public h g() {
        return this.f9361b.g();
    }

    public long g0() throws IOException {
        return this.f9361b.g0();
    }

    public long g1(long j10) throws IOException {
        return this.f9361b.g1(j10);
    }

    public JsonParser.b h0() throws IOException {
        return this.f9361b.h0();
    }

    public String h1() throws IOException {
        return this.f9361b.h1();
    }

    public String i1(String str) throws IOException {
        return this.f9361b.i1(str);
    }

    public boolean j1() {
        return this.f9361b.j1();
    }

    public boolean k1() {
        return this.f9361b.k1();
    }

    public boolean l1(h hVar) {
        return this.f9361b.l1(hVar);
    }

    public JsonParser m(JsonParser.a aVar) {
        this.f9361b.m(aVar);
        return this;
    }

    public boolean m1(int i10) {
        return this.f9361b.m1(i10);
    }

    public boolean o1() {
        return this.f9361b.o1();
    }

    public BigInteger p() throws IOException {
        return this.f9361b.p();
    }

    public boolean p1() {
        return this.f9361b.p1();
    }

    public Number q0() throws IOException {
        return this.f9361b.q0();
    }

    public boolean q1() throws IOException {
        return this.f9361b.q1();
    }

    public h u1() throws IOException {
        return this.f9361b.u1();
    }

    public JsonParser v1(int i10, int i11) {
        this.f9361b.v1(i10, i11);
        return this;
    }

    public JsonParser w1(int i10, int i11) {
        this.f9361b.w1(i10, i11);
        return this;
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        return this.f9361b.x1(base64Variant, outputStream);
    }

    public boolean y1() {
        return this.f9361b.y1();
    }

    public Object z0() throws IOException {
        return this.f9361b.z0();
    }

    public void z1(Object obj) {
        this.f9361b.z1(obj);
    }
}
