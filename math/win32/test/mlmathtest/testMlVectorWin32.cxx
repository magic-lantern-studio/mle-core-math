// COPYRIGHT_BEGIN
//
// The MIT License (MIT)
//
// Copyright (c) 2026 Wizzer Works
//
// Permission is hereby granted, free of charge, to any person obtaining a copy
// of this software and associated documentation files (the "Software"), to deal
// in the Software without restriction, including without limitation the rights
// to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
// copies of the Software, and to permit persons to whom the Software is
// furnished to do so, subject to the following conditions:
//
// The above copyright notice and this permission notice shall be included in all
// copies or substantial portions of the Software.
//
// THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
// IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
// FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
// AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
// LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
// OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
// SOFTWARE.
//
//  For information concerning this header file, contact Mark S. Millard,
//  of Wizzer Works at msm@wizzerworks.com.
//
//  More information concerning Wizzer Works may be found at
//
//      http://www.wizzerworks.com
//
// COPYRIGHT_END

#include "mlmathtest.h"

TEST(MlVector2Test, Arithmetic) {
    MlVector2 a(S(1), S(2));
    MlVector2 b(S(3), S(5));

    EXPECT_VEC2(a + b, 4, 7);
    EXPECT_VEC2(b - a, 2, 3);
    EXPECT_VEC2(-a, -1, -2);
    EXPECT_VEC2(a * S(3), 3, 6);
    EXPECT_VEC2(S(3) * a, 3, 6);
    EXPECT_VEC2(b / S(2), 1.5f, 2.5f);
    EXPECT_SCALAR(a.dot(b), 13);

    a += b;
    EXPECT_VEC2(a, 4, 7);
    a -= b;
    EXPECT_VEC2(a, 1, 2);
    a *= S(4);
    EXPECT_VEC2(a, 4, 8);
    a /= S(2);
    EXPECT_VEC2(a, 2, 4);
    a.negate();
    EXPECT_VEC2(a, -2, -4);
}

TEST(MlVector2Test, LengthAndComparison) {
    MlVector2 v(S(3), S(4));

    EXPECT_SCALAR(v.length(), 5);
    EXPECT_SCALAR(v.normalize(), 5);
    EXPECT_VEC2(v, 0.6f, 0.8f);
    EXPECT_TRUE(MlVector2::zero.isZero());
    EXPECT_FALSE(v.isZero());
    EXPECT_TRUE(v == MlVector2(v));
    EXPECT_TRUE(v != MlVector2::zero);
    EXPECT_TRUE(v.equals(v, S(0.001)));
    EXPECT_FALSE(v.equals(MlVector2::zero, S(0.001)));
}

TEST(MlVector3Test, Arithmetic) {
    MlVector3 a = V3(1, 2, 3);
    MlVector3 b = V3(4, 5, 6);

    EXPECT_VEC3(a + b, 5, 7, 9);
    EXPECT_VEC3(b - a, 3, 3, 3);
    EXPECT_VEC3(-a, -1, -2, -3);
    EXPECT_VEC3(a * S(2), 2, 4, 6);
    EXPECT_VEC3(S(2) * a, 2, 4, 6);
    EXPECT_VEC3(b / S(2), 2, 2.5f, 3);

    a += b;
    EXPECT_VEC3(a, 5, 7, 9);
    a -= b;
    EXPECT_VEC3(a, 1, 2, 3);
    a *= S(4);
    EXPECT_VEC3(a, 4, 8, 12);
    a /= S(4);
    EXPECT_VEC3(a, 1, 2, 3);
    a.negate();
    EXPECT_VEC3(a, -1, -2, -3);
}

TEST(MlVector3Test, Products) {
    MlVector3 x = V3(1, 0, 0);
    MlVector3 y = V3(0, 1, 0);

    EXPECT_VEC3(x.cross(y), 0, 0, 1);
    EXPECT_VEC3(y.cross(x), 0, 0, -1);
    EXPECT_SCALAR(V3(1, 2, 3).dot(V3(4, 5, 6)), 32);
}

TEST(MlVector3Test, Length) {
    MlVector3 v = V3(2, 3, 6);

    EXPECT_SCALAR(v.length(), 7);
    // The approximation is documented to be within 7.7 percent.
    EXPECT_NEAR(F(v.approximateLength()), 7.0f, 7.0f * 0.077f);
    EXPECT_SCALAR(v.normalize(), 7);
    EXPECT_SCALAR(v.length(), 1);

    v.scaleTo(S(14));
    EXPECT_VEC3(v, 4, 6, 12);
}

TEST(MlVector3Test, ZeroVector) {
    MlVector3 v(MlVector3::zero);

    EXPECT_TRUE(v.isZero());
    EXPECT_SCALAR(v.normalize(), 0);
    EXPECT_VEC3(v, 0, 0, 0);
}

TEST(MlVector3Test, Comparison) {
    MlVector3 v = V3(1, 2, 3);

    EXPECT_TRUE(v == V3(1, 2, 3));
    EXPECT_TRUE(v != V3(1, 2, 4));
    EXPECT_TRUE(v.equals(V3(1, 2, 3.001), S(0.001)));
    EXPECT_FALSE(v.equals(V3(1, 2, 4), S(0.001)));
}

TEST(MlVector3Test, Interpolation) {
    MlVector3 from = V3(0, 0, 0);
    MlVector3 to = V3(2, 4, 8);
    MlVector3 result;

    MlVector3::interpolate(S(0.25), &from, &to, &result);
    EXPECT_VEC3(result, 0.5f, 1, 2);

    result.setValue(V3(0.5, 0.25, 0.25), V3(4, 0, 0), V3(0, 4, 0),
                    V3(0, 0, 4));
    EXPECT_VEC3(result, 2, 1, 1);
}

TEST(MlVector3Test, ClosestAxis) {
    EXPECT_VEC3(V3(0.1, -5, 2).getClosestAxis(), 0, -1, 0);
    EXPECT_VEC3(V3(3, 1, 1).getClosestAxis(), 1, 0, 0);
}

TEST(MlVector4Test, Arithmetic) {
    MlVector4 a(S(1), S(2), S(3), S(4));
    MlVector4 b(S(5), S(6), S(7), S(8));

    EXPECT_VEC4(a + b, 6, 8, 10, 12);
    EXPECT_VEC4(b - a, 4, 4, 4, 4);
    EXPECT_VEC4(-a, -1, -2, -3, -4);
    EXPECT_VEC4(a * S(2), 2, 4, 6, 8);
    EXPECT_VEC4(b / S(2), 2.5f, 3, 3.5f, 4);
    EXPECT_SCALAR(a.dot(b), 70);

    a += b;
    EXPECT_VEC4(a, 6, 8, 10, 12);
    a -= b;
    EXPECT_VEC4(a, 1, 2, 3, 4);
    a.negate();
    EXPECT_VEC4(a, -1, -2, -3, -4);
}

TEST(MlVector4Test, LengthRealAndComparison) {
    MlVector4 v(S(2), S(4), S(5), S(6));
    MlVector3 real;

    EXPECT_SCALAR(v.length(), 9);
    v.getReal(real);
    EXPECT_VEC3(real, 2.0f / 6, 4.0f / 6, 5.0f / 6);
    EXPECT_SCALAR(v.normalize(), 9);
    EXPECT_SCALAR(v.length(), 1);
    EXPECT_TRUE(v == MlVector4(v));
    EXPECT_TRUE(v != MlVector4::zero);
    EXPECT_TRUE(MlVector4(MlVector4::zero).isZero());
    EXPECT_FALSE(v.isZero());
}
