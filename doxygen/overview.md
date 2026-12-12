# Overview

**libmlmath** is the Math Library of [Magic Lantern](https://github.com/magic-lantern-studio). It gives C++ programs a scalar type with its arithmetic, trigonometry, and the vectors, rotations and transforms of 3D graphics. These pages describe the public headers of [mle-core-math](https://github.com/magic-lantern-studio/mle-core-math), which are installed in `$MLE_ROOT/include/math`.

Include a header as `#include "math/scalar.h"` (with `$MLE_ROOT/include` on the include path), and link with `libmlmath`, or with `libmlmathd` for a Debug build.

## Scalars

MlScalar, declared in scalar.h, is the number type of the library. It is a `float` in the floating point build (`ML_FIXED_POINT=0`), which these pages describe and which is how the Linux library is built. With `ML_FIXED_POINT=1` it is a fixed point integer.

| Header | Provides |
|--------|----------|
| scalar.h | MlScalar and its operations, such as mlMul(), mlDiv(), mlMulDiv(), mlReciprocal(), mlSqrt(), mlSquare() and mlAbs(), and the scalar constants |
| recip.h | the reciprocal of a fixed point scalar (declares nothing in the floating point build) |
| sqrt.h | the square root of a fixed point scalar (declares nothing in the floating point build) |

## Angles and trigonometry

| Header | Provides |
|--------|----------|
| angle.h | angle constants and conversions, such as mlDegreesToAngle() and mlRadiansToAngle() |
| sine.h | mlSin(), mlCos() and mlSinCos() |
| asine.h | mlAsin() and mlAcos() |
| atan.h | mlAtan2(), and the faster and less accurate mlAtan2Quick() |
| trig.h | includes the trigonometry headers |

## 3D math

| Header | Provides |
|--------|----------|
| vector.h | MlVector2, MlVector3 and MlVector4 |
| rotation.h | MlRotation |
| transfrm.h | MlTransform, and MlTrans, a 4x3 affine transformation matrix |
| 3dmath.h | includes the 3D math headers |

mlmath.h holds the definition of MLMATH_API, which exports and imports the symbols of the library.

## Unix manual pages

The same reference is available as section 3 manual pages: [download mlmath-man-pages.tar.gz](mlmath-man-pages.tar.gz). To read them:

~~~~{.sh}
mkdir -p mlmath-man && tar -xzf mlmath-man-pages.tar.gz -C mlmath-man
man -M "$PWD/mlmath-man" mlAtan2
~~~~

## About these pages

The reference is generated from the headers as they are. Some declarations have no description yet.
