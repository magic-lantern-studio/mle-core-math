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

// Helpers that let one set of tests run against both builds of libmlmath:
// MlScalar is a float in the Release library, and a class in the Debug
// library (ML_MATH_DEBUG=1). ML_SCALAR() and mlScalarToFloat() work with both.

#ifndef MLMATHTEST_H
#define MLMATHTEST_H

#include "gtest/gtest.h"

#include "math/angle.h"
#include "math/rotation.h"
#include "math/scalar.h"
#include "math/transfrm.h"
#include "math/trig.h"
#include "math/vector.h"

const float TOLERANCE = 1.0e-4f;

inline MlScalar S(double value) { return ML_SCALAR(static_cast<float>(value)); }
inline float F(const MlScalar &value) { return mlScalarToFloat(value); }

#define EXPECT_SCALAR(value, expected) \
    EXPECT_NEAR(F(value), expected, TOLERANCE)

#define EXPECT_VEC2(v, x, y)    \
    do {                        \
        EXPECT_SCALAR((v)[0], x); \
        EXPECT_SCALAR((v)[1], y); \
    } while (0)

#define EXPECT_VEC3(v, x, y, z) \
    do {                        \
        EXPECT_SCALAR((v)[0], x); \
        EXPECT_SCALAR((v)[1], y); \
        EXPECT_SCALAR((v)[2], z); \
    } while (0)

#define EXPECT_VEC4(v, x, y, z, w) \
    do {                           \
        EXPECT_SCALAR((v)[0], x);  \
        EXPECT_SCALAR((v)[1], y);  \
        EXPECT_SCALAR((v)[2], z);  \
        EXPECT_SCALAR((v)[3], w);  \
    } while (0)

inline MlVector3 V3(double x, double y, double z)
{
    return MlVector3(S(x), S(y), S(z));
}

#endif /* MLMATHTEST_H */
