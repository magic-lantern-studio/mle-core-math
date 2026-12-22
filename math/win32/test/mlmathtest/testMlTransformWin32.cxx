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

// A transform with a non-singular 3x3 part and a translation.
static MlTransform sample()
{
    return MlTransform(S(2), S(0), S(1),
                       S(1), S(3), S(0),
                       S(0), S(1), S(4),
                       S(5), S(6), S(7));
}

static void expectTransform(const MlTransform &actual,
                            const MlTransform &expected)
{
    for (int row = 0; row < 4; row++)
        for (int column = 0; column < 3; column++)
            EXPECT_NEAR(F(actual[row][column]), F(expected[row][column]),
                        TOLERANCE)
                << "at [" << row << "][" << column << "]";
}

TEST(MlTransformTest, IdentityAndZero) {
    MlTransform identity = MlTransform::identity();
    MlTransform zero(S(0), S(0), S(0), S(0), S(0), S(0),
                     S(0), S(0), S(0), S(0), S(0), S(0));

    EXPECT_TRUE(identity.isIdentity());
    EXPECT_FALSE(identity.isZero());
    EXPECT_TRUE(zero.isZero());
    EXPECT_FALSE(zero.isIdentity());
}

TEST(MlTransformTest, CopyAndCompare) {
    MlTransform a = sample();
    MlTransform b(a);
    MlTransform c;
    c = a;

    EXPECT_TRUE(a == b);
    EXPECT_TRUE(a == c);
    EXPECT_TRUE(a != MlTransform::identity());
    EXPECT_TRUE(a.equals(b, S(0.001)));
    EXPECT_FALSE(a.equals(MlTransform::identity(), S(0.001)));
}

TEST(MlTransformTest, Transpose) {
    MlTransform t = sample().transpose();

    EXPECT_VEC3(t[0], 2, 1, 0);
    EXPECT_VEC3(t[1], 0, 3, 1);
    EXPECT_VEC3(t[2], 1, 0, 4);
    EXPECT_VEC3(t[3], 0, 0, 0);
}

TEST(MlTransformTest, DeterminantOfSample) {
    EXPECT_SCALAR(sample().det(), 25);
}

TEST(MlTransformTest, MultiplyByIdentity) {
    MlTransform identity = MlTransform::identity();

    expectTransform(sample() * identity, sample());
    expectTransform(identity * sample(), sample());
}

TEST(MlTransformTest, Inverse) {
    MlTransform t = sample();

    expectTransform(t * t.inverse(), MlTransform::identity());
    expectTransform(t.inverse() * t, MlTransform::identity());
}

TEST(MlTransformTest, MultRightAndMultLeft) {
    MlTransform scale = MlTransform::identity();
    scale.setScale(S(2));
    MlTransform move = MlTransform::identity();
    move.setTranslation(V3(1, 2, 3));

    // Row vectors: the left transform applies first.
    MlTransform scaleThenMove = scale;
    scaleThenMove.multRight(move);
    EXPECT_VEC3(scaleThenMove[3], 1, 2, 3);

    MlTransform moveThenScale = scale;
    moveThenScale.multLeft(move);
    EXPECT_VEC3(moveThenScale[3], 2, 4, 6);
}

TEST(MlTransformTest, MultiplyVectors) {
    MlTransform t = sample();
    MlVector3 result;

    t.multVecMatrix(V3(1, 1, 1), result);
    EXPECT_VEC3(result, 8, 10, 12);

    t.multMatrixVec(V3(1, 1, 1), result);
    EXPECT_VEC3(result, 3, 4, 5);
}

TEST(MlTransformTest, ApplyTranslation) {
    MlTransform t = MlTransform::identity();

    t.setTranslation(V3(1, 2, 3));
    t.applyTranslation(V3(10, 20, 30));

    MlVector3 translation;
    t.getTranslation(translation);
    EXPECT_VEC3(translation, 11, 22, 33);
}

TEST(MlTransformTest, FactorScaleAndTranslation) {
    MlTransform t = MlTransform::identity();
    t.setScale(V3(2, 3, 4));
    t.setTranslationOnly(V3(5, 6, 7));

    MlTransform r, u, proj;
    MlVector3 s, translation;
    ASSERT_TRUE(t.factor(r, s, u, translation, proj));

    EXPECT_VEC3(translation, 5, 6, 7);
    // The order of the scale factors depends on the eigenvectors.
    EXPECT_NEAR(F(s[0]) * F(s[1]) * F(s[2]), 24.0f, 1.0e-3f);
    EXPECT_NEAR(F(s[0]) + F(s[1]) + F(s[2]), 9.0f, 1.0e-3f);
}

TEST(MlRotationTest, Identity) {
    MlVector3 result;

    MlRotation::identity().multVec(V3(1, 2, 3), result);
    EXPECT_VEC3(result, 1, 2, 3);
}

TEST(MlRotationTest, QuarterTurn) {
    MlRotation r(V3(0, 0, 1), S(1.57079632679));
    MlVector3 result;

    r.multVec(V3(1, 0, 0), result);
    EXPECT_VEC3(result, 0, 1, 0);

    MlVector3 axis;
    MlScalar radians;
    r.getValue(axis, radians);
    EXPECT_VEC3(axis, 0, 0, 1);
    EXPECT_NEAR(F(radians), 1.57079632679f, 1.0e-3f);
}

TEST(MlRotationTest, FromVectors) {
    MlRotation r(V3(1, 0, 0), V3(0, 1, 0));
    MlVector3 result;

    r.multVec(V3(1, 0, 0), result);
    EXPECT_VEC3(result, 0, 1, 0);
}

TEST(MlRotationTest, FromOppositeVectors) {
    MlRotation r(V3(1, 0, 0), V3(-1, 0, 0));
    MlVector3 result;

    r.multVec(V3(1, 0, 0), result);
    EXPECT_VEC3(result, -1, 0, 0);
}

TEST(MlRotationTest, Inverse) {
    MlRotation r(V3(1, 2, 3), S(0.7));
    MlRotation product = r * r.inverse();

    EXPECT_VEC4(product, 0, 0, 0, 1);
}

TEST(MlRotationTest, TransformRoundTrip) {
    MlRotation r(V3(0, 1, 0), S(0.5));
    MlTransform t;
    r.getValue(t);

    MlRotation back(t);
    EXPECT_VEC4(back, F(r[0]), F(r[1]), F(r[2]), F(r[3]));
    EXPECT_TRUE(back.equals(r, S(0.001)));
}

TEST(MlRotationTest, ScaleAngle) {
    MlRotation r(V3(0, 0, 1), S(0.5));
    r.scaleAngle(S(2));

    MlVector3 axis;
    MlScalar radians;
    r.getValue(axis, radians);
    EXPECT_NEAR(F(radians), 1.0f, 1.0e-3f);
}

TEST(MlRotationTest, Slerp) {
    MlRotation from = MlRotation::identity();
    MlRotation to(V3(0, 0, 1), S(1.0));
    MlRotation half(V3(0, 0, 1), S(0.5));

    MlRotation result = MlRotation::slerp(from, to, S(0.5));
    EXPECT_VEC4(result, F(half[0]), F(half[1]), F(half[2]), F(half[3]));
}
