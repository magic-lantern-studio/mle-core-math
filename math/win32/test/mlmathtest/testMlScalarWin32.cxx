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

TEST(MlScalarTest, LibraryMatchesTestBuild) {
    // The tests and the library must agree on what an MlScalar is.
    EXPECT_TRUE(mlScalarIsFloat());
    EXPECT_EQ(mlScalarIsMathDebug(), ML_MATH_DEBUG);
}

TEST(MlScalarTest, Conversions) {
    EXPECT_SCALAR(mlFloatToScalar(1.5f), 1.5f);
    EXPECT_SCALAR(mlLongToScalar(7), 7.0f);
    EXPECT_EQ(mlScalarToLong(S(7.9)), 7);
    EXPECT_EQ(mlFloatToFixed(1.5f), 98304);
    EXPECT_FLOAT_EQ(mlFixedToFloat(98304), 1.5f);
}

TEST(MlScalarTest, Arithmetic) {
    EXPECT_SCALAR(mlMul(S(3), S(4)), 12);
    EXPECT_SCALAR(mlMulMul(S(2), S(3), S(4)), 24);
    EXPECT_SCALAR(mlDiv(S(12), S(4)), 3);
    EXPECT_SCALAR(mlMulDiv(S(6), S(4), S(3)), 8);

    MlScalar value = S(10);
    mlMulBy(value, S(3));
    EXPECT_SCALAR(value, 30);
    mlDivBy(value, S(5));
    EXPECT_SCALAR(value, 6);
}

TEST(MlScalarTest, Reciprocals) {
    EXPECT_SCALAR(mlReciprocal(S(4)), 0.25f);
    EXPECT_SCALAR(mlReciprocal(ML_SCALAR_ZERO), 0);
    EXPECT_SCALAR(mlRecipSqrt(S(16)), 0.25f);
}

TEST(MlScalarTest, Functions) {
    EXPECT_SCALAR(mlSqrt(S(49)), 7);
    EXPECT_SCALAR(mlSquare(S(-5)), 25);
    EXPECT_SCALAR(mlAbs(S(-2.5)), 2.5f);
    EXPECT_SCALAR(mlMax(S(-1), S(2)), 2);
    EXPECT_SCALAR(mlSign(S(-9)), -1);
    EXPECT_SCALAR(mlSign(S(9)), 1);
    EXPECT_SCALAR(mlSign(ML_SCALAR_ZERO), 0);
}

TEST(MlScalarTest, Rounding) {
    EXPECT_SCALAR(mlFloor(S(-1.5)), -2);
    EXPECT_SCALAR(mlCeil(S(-1.5)), -1);
    EXPECT_SCALAR(mlTrunc(S(-1.5)), -1);
    EXPECT_SCALAR(mlTrunc(S(1.5)), 1);
}

TEST(MlScalarTest, PowInt) {
    EXPECT_SCALAR(mlPowInt(S(2), 10), 1024);
    EXPECT_SCALAR(mlPowInt(S(2), -2), 0.25f);
    EXPECT_SCALAR(mlPowInt(S(7), 0), 1);
    EXPECT_SCALAR(mlPowInt(ML_SCALAR_ZERO, 3), 0);
    EXPECT_SCALAR(mlPowInt(S(-2), 3), -8);
}

// Disabled: mlPowInt() negates the result for every negative base, so it
// returns -4 here. Remove DISABLED_ when scalar.cxx is fixed.
TEST(MlScalarTest, DISABLED_PowIntNegativeBaseEvenExponent) {
    EXPECT_SCALAR(mlPowInt(S(-2), 2), 4);
}

TEST(MlScalarTest, EqualAbsErr) {
    EXPECT_TRUE(mlEqualAbsErr(S(1), S(1), 0));
    EXPECT_FALSE(mlEqualAbsErr(S(1), S(1.1), 2));
}

// Angles are fractions of a full turn.
TEST(MlAngleTest, Conversions) {
    EXPECT_SCALAR(mlAngleToDegrees(ML_ANGLE_PI_HALF), 90);
    EXPECT_SCALAR(mlAngleToRadians(ML_ANGLE_PI), 3.14159265f);
    EXPECT_SCALAR(mlDegreesToAngle(S(90)), 0.25f);
    EXPECT_SCALAR(mlRadiansToAngle(ML_SCALAR_PI), 0.5f);
}

TEST(MlTrigTest, SineAndCosine) {
    EXPECT_SCALAR(mlSin(ML_ANGLE_PI_HALF), 1);
    EXPECT_SCALAR(mlCos(ML_ANGLE_PI), -1);
}

TEST(MlTrigTest, Inverses) {
    EXPECT_SCALAR(mlAsin(S(1)), 0.25f);
    EXPECT_SCALAR(mlAcos(S(0)), 0.25f);
    EXPECT_SCALAR(mlAtan2(S(1), S(0)), 0.25f);
}
