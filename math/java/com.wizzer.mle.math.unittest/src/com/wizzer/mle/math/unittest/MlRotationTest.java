/*
 * MlRotationTest.java
 */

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
//  For information concerning this file, contact Mark S. Millard,
//  of Wizzer Works at msm@wizzerworks.com.
//
//  More information concerning Wizzer Works may be found at
//
//      http://www.wizzerworks.com
//
// COPYRIGHT_END

// Declare package.
package com.wizzer.mle.math.unittest;

// Import JUnit classes.
import junit.framework.TestCase;

// Import Magic Lantern math classes.
import com.wizzer.mle.math.MlRotation;
import com.wizzer.mle.math.MlTransform;
import com.wizzer.mle.math.MlVector3;

/**
 * This class is a unit test for com.wizzer.mle.math.MlRotation.
 */
public class MlRotationTest extends TestCase
{
    private static final float EPSILON = 1.0e-5f;
    private static final float SQRT_HALF = (float)Math.sqrt(0.5);
    private static final float HALF_PI = (float)(Math.PI / 2);

    // Assert that the rotation has the expected quaternion.
    private void assertQuat(float x, float y, float z, float w, MlRotation r)
    {
        assertEquals("x", x, r.m_quat[0], EPSILON);
        assertEquals("y", y, r.m_quat[1], EPSILON);
        assertEquals("z", z, r.m_quat[2], EPSILON);
        assertEquals("w", w, r.m_quat[3], EPSILON);
    }

    // Assert that a vector has the expected components.
    private void assertVec(float x, float y, float z, MlVector3 v)
    {
        assertEquals("x", x, v.m_vector[0], EPSILON);
        assertEquals("y", y, v.m_vector[1], EPSILON);
        assertEquals("z", z, v.m_vector[2], EPSILON);
    }

    // Assert that two rotations are the same rotation. A quaternion and its
    // negative are the same rotation.
    private void assertSameRotation(MlRotation expected, MlRotation actual)
    {
        float dot = 0.0f;
        for (int i = 0; i < 4; i++)
            dot += expected.m_quat[i] * actual.m_quat[i];
        assertEquals(1.0f, Math.abs(dot), 1.0e-4f);
    }

    // Make a rotation about an axis.
    private MlRotation rotation(float x, float y, float z, float radians)
    {
        return new MlRotation().setValue(new MlVector3(x, y, z), radians);
    }

    // Rotate a vector.
    private MlVector3 rotate(MlRotation r, float x, float y, float z)
    {
        MlVector3 result = new MlVector3();
        r.mulVec(new MlVector3(x, y, z), result);
        return result;
    }

    /**
     * Test the default constructor. It makes the identity rotation.
     */
    public void testDefaultConstructor()
    {
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, new MlRotation());
    }

    /**
     * Test the identity rotation.
     */
    public void testIdentity()
    {
        MlRotation identity = MlRotation.identity();
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, identity);
        assertNotSame(identity, MlRotation.identity());
        assertVec(1.0f, 2.0f, 3.0f, rotate(identity, 1.0f, 2.0f, 3.0f));
    }

    /**
     * Test the constructor that takes the quaternion components.
     * The quaternion is normalized.
     */
    public void testComponentConstructor()
    {
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, new MlRotation(0.0f, 0.0f, 0.0f, 1.0f));
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, new MlRotation(0.0f, 0.0f, 2.0f, 2.0f));
    }

    /**
     * Test the constructor that takes an array. The rotation has its own
     * copy of the values.
     */
    public void testArrayConstructor()
    {
        float[] values = { 0.0f, SQRT_HALF, 0.0f, SQRT_HALF };
        MlRotation r = new MlRotation(values);
        assertQuat(0.0f, SQRT_HALF, 0.0f, SQRT_HALF, r);
        values[1] = 99.0f;
        assertEquals(SQRT_HALF, r.m_quat[1], EPSILON);
    }

    /**
     * Test setting the rotation from an axis and an angle in radians.
     */
    public void testSetValueFromAxisAndAngle()
    {
        MlRotation r = new MlRotation();
        assertSame(r, r.setValue(new MlVector3(0.0f, 0.0f, 1.0f), HALF_PI));
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, r);
        // The axis does not have to be a unit vector.
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, rotation(0.0f, 0.0f, 5.0f, HALF_PI));
        // 60 degrees about the x axis.
        assertQuat(0.5f, 0.0f, 0.0f, (float)Math.sqrt(3.0) / 2.0f,
            rotation(1.0f, 0.0f, 0.0f, (float)(Math.PI / 3)));
        // 180 degrees about the y axis.
        assertQuat(0.0f, 1.0f, 0.0f, 0.0f, rotation(0.0f, 1.0f, 0.0f, (float)Math.PI));
        // No rotation.
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, rotation(1.0f, 2.0f, 3.0f, 0.0f));
    }

    /**
     * Test that the quaternion of a rotation has unit length.
     */
    public void testQuaternionIsNormalized()
    {
        MlRotation r = rotation(1.0f, 2.0f, 3.0f, 1.234f);
        float norm = 0.0f;
        for (int i = 0; i < 4; i++)
            norm += r.m_quat[i] * r.m_quat[i];
        assertEquals(1.0f, norm, EPSILON);
    }

    /**
     * Test getting the quaternion into an array.
     */
    public void testGetValueIntoArray()
    {
        MlRotation r = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        float[] q = new float[4];
        r.getValue(q);
        for (int i = 0; i < 4; i++)
            assertEquals(r.m_quat[i], q[i], 0.0f);
    }

    /**
     * Test setting the rotation from the components of a quaternion.
     */
    public void testSetValueFromComponentsAndArray()
    {
        MlRotation r = new MlRotation();
        assertSame(r, r.setValue(0.0f, SQRT_HALF, 0.0f, SQRT_HALF));
        assertQuat(0.0f, SQRT_HALF, 0.0f, SQRT_HALF, r);
        assertSame(r, r.setValue(new float[] { SQRT_HALF, 0.0f, 0.0f, SQRT_HALF }));
        assertQuat(SQRT_HALF, 0.0f, 0.0f, SQRT_HALF, r);
    }

    /**
     * Test getting the axis and the angle of a rotation.
     */
    public void testGetValueAxisAndAngle()
    {
        MlVector3 axis = new MlVector3();
        float[] radians = new float[1];
        rotation(0.0f, 0.0f, 1.0f, HALF_PI).getValue(axis, radians);
        assertVec(0.0f, 0.0f, 1.0f, axis);
        assertEquals(HALF_PI, radians[0], EPSILON);
    }

    /**
     * Test that the axis and the angle can be set and then read back.
     */
    public void testAxisAndAngleRoundTrip()
    {
        MlVector3 expectedAxis = new MlVector3(1.0f, 2.0f, 3.0f);
        expectedAxis.normalize();
        MlRotation r = new MlRotation().setValue(new MlVector3(1.0f, 2.0f, 3.0f), 1.0f);
        MlVector3 axis = new MlVector3();
        float[] radians = new float[1];
        r.getValue(axis, radians);
        assertVec(expectedAxis.m_vector[0], expectedAxis.m_vector[1], expectedAxis.m_vector[2], axis);
        assertEquals(1.0f, radians[0], EPSILON);
    }

    /**
     * Test the axis and the angle of the identity rotation. There is no
     * rotation, so the angle is zero and the axis is the z axis.
     */
    public void testGetValueAxisAndAngleOfIdentity()
    {
        MlVector3 axis = new MlVector3();
        float[] radians = new float[1];
        new MlRotation().getValue(axis, radians);
        assertVec(0.0f, 0.0f, 1.0f, axis);
        assertEquals(0.0f, radians[0], EPSILON);
    }

    /**
     * Test getting the rotation matrix.
     */
    public void testGetValueMatrix()
    {
        MlTransform m = new MlTransform();
        new MlRotation().getValue(m);
        assertTrue(m.isIdentity());

        rotation(0.0f, 0.0f, 1.0f, HALF_PI).getValue(m);
        float[][] expected = {
            {  0.0f, 1.0f, 0.0f },
            { -1.0f, 0.0f, 0.0f },
            {  0.0f, 0.0f, 1.0f },
            {  0.0f, 0.0f, 0.0f }
        };
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 3; j++)
                assertEquals("m[" + i + "][" + j + "]", expected[i][j], m.m_matrix[i][j], EPSILON);
    }

    /**
     * Test setting the rotation from a matrix.
     */
    public void testSetValueFromMatrix()
    {
        MlRotation r = new MlRotation(MlTransform.identity());
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, r);
        // The zero matrix is not a rotation, and it gives the identity.
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, new MlRotation(new MlTransform()));
    }

    /**
     * Test that a rotation can be converted to a matrix and back.
     */
    public void testMatrixRoundTrip()
    {
        MlRotation[] rotations = {
            rotation(0.0f, 0.0f, 1.0f, HALF_PI),
            rotation(1.0f, 0.0f, 0.0f, 0.5f),
            rotation(0.0f, 1.0f, 0.0f, -1.0f),
            rotation(1.0f, 2.0f, 3.0f, 2.0f),
            rotation(-3.0f, 1.0f, -2.0f, 3.0f),
            rotation(0.0f, 1.0f, 0.0f, (float)Math.PI)
        };
        for (MlRotation original : rotations)
        {
            MlTransform m = new MlTransform();
            original.getValue(m);
            assertSameRotation(original, new MlRotation(m));
        }
    }

    /**
     * Test setting the rotation to rotate one direction to another.
     */
    public void testSetValueFromTwoVectors()
    {
        MlRotation r = new MlRotation();
        assertSame(r, r.setValue(new MlVector3(1.0f, 0.0f, 0.0f), new MlVector3(0.0f, 1.0f, 0.0f)));
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, r);
        assertVec(0.0f, 1.0f, 0.0f, rotate(r, 1.0f, 0.0f, 0.0f));

        // The vectors do not have to be unit vectors.
        r.setValue(new MlVector3(0.0f, 0.0f, 3.0f), new MlVector3(0.0f, 2.0f, 0.0f));
        assertVec(0.0f, 1.0f, 0.0f, rotate(r, 0.0f, 0.0f, 1.0f));
    }

    /**
     * Test rotating one direction to the same direction. There is no rotation.
     */
    public void testSetValueFromParallelVectors()
    {
        MlRotation r = new MlRotation().setValue(new MlVector3(0.0f, 0.0f, 1.0f), new MlVector3(0.0f, 0.0f, 5.0f));
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, r);
    }

    /**
     * Test rotating one direction to the opposite direction.
     */
    public void testSetValueFromOppositeVectors()
    {
        MlRotation r = new MlRotation().setValue(new MlVector3(1.0f, 0.0f, 0.0f), new MlVector3(-1.0f, 0.0f, 0.0f));
        assertVec(-1.0f, 0.0f, 0.0f, rotate(r, 1.0f, 0.0f, 0.0f));
        r.setValue(new MlVector3(0.0f, 1.0f, 0.0f), new MlVector3(0.0f, -1.0f, 0.0f));
        assertVec(0.0f, -1.0f, 0.0f, rotate(r, 0.0f, 1.0f, 0.0f));
    }

    /**
     * Test inverting a rotation.
     */
    public void testInvert()
    {
        MlRotation r = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        assertSame(r, r.invert());
        assertQuat(0.0f, 0.0f, -SQRT_HALF, SQRT_HALF, r);
        assertVec(0.0f, -1.0f, 0.0f, rotate(r, 1.0f, 0.0f, 0.0f));
    }

    /**
     * Test that a rotation multiplied by its inverse is the identity rotation.
     */
    public void testRotationTimesInverseIsIdentity()
    {
        MlRotation original = rotation(1.0f, 2.0f, 3.0f, 1.5f);
        MlRotation copy = new MlRotation(original.m_quat);
        MlRotation inverse = new MlRotation(original.m_quat).invert();
        MlRotation product = copy.mul(inverse);
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, product);
    }

    /**
     * Test multiplying rotations about the same axis. The angles are added.
     */
    public void testMul()
    {
        MlRotation a = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        MlRotation b = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        assertSame(a, a.mul(b));
        assertSameRotation(rotation(0.0f, 0.0f, 1.0f, (float)Math.PI), a);
        // The operand is not changed.
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, b);
    }

    /**
     * Test multiplying two rotations into a new rotation.
     */
    public void testMulTwoRotations()
    {
        MlRotation a = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        MlRotation b = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        MlRotation product = new MlRotation().mul(a, b);
        assertSameRotation(rotation(0.0f, 0.0f, 1.0f, (float)Math.PI), product);
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, a);
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, b);
    }

    /**
     * Test that multiplying rotations about different axes depends on the order.
     */
    public void testMulIsNotCommutative()
    {
        MlRotation x = rotation(1.0f, 0.0f, 0.0f, HALF_PI);
        MlRotation z = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        MlRotation xz = new MlRotation().mul(x, z);
        MlRotation zx = new MlRotation().mul(z, x);
        assertFalse(xz.equals(zx, 1.0e-4f));
    }

    /**
     * Test rotating a vector.
     */
    public void testMulVec()
    {
        MlRotation z90 = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        assertVec(0.0f, 1.0f, 0.0f, rotate(z90, 1.0f, 0.0f, 0.0f));
        assertVec(-1.0f, 0.0f, 0.0f, rotate(z90, 0.0f, 1.0f, 0.0f));
        assertVec(0.0f, 0.0f, 1.0f, rotate(z90, 0.0f, 0.0f, 1.0f));

        MlRotation x180 = rotation(1.0f, 0.0f, 0.0f, (float)Math.PI);
        assertVec(0.0f, -1.0f, 0.0f, rotate(x180, 0.0f, 1.0f, 0.0f));
        assertVec(0.0f, 0.0f, -1.0f, rotate(x180, 0.0f, 0.0f, 1.0f));
    }

    /**
     * Test that rotating a vector does not change its length.
     */
    public void testMulVecKeepsLength()
    {
        MlRotation r = rotation(1.0f, 2.0f, 3.0f, 0.7f);
        MlVector3 v = new MlVector3(2.0f, -1.0f, 4.0f);
        MlVector3 result = new MlVector3();
        r.mulVec(v, result);
        assertEquals(v.length(), result.length(), 1.0e-4f);
    }

    /**
     * Test scaling the angle of a rotation.
     */
    public void testScaleAngle()
    {
        MlRotation r = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        r.scaleAngle(0.5f);
        assertSameRotation(rotation(0.0f, 0.0f, 1.0f, HALF_PI / 2), r);
        r.scaleAngle(4.0f);
        assertSameRotation(rotation(0.0f, 0.0f, 1.0f, HALF_PI * 2), r);
    }

    /**
     * Test the spherical linear interpolation of two rotations.
     */
    public void testSlerp()
    {
        MlRotation r0 = new MlRotation();
        MlRotation r1 = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        MlRotation start = new MlRotation().slerp(r0, r1, 0.0f);
        MlRotation end = new MlRotation().slerp(r0, r1, 1.0f);
        MlRotation middle = new MlRotation().slerp(r0, r1, 0.5f);
        assertSameRotation(r0, start);
        assertSameRotation(r1, end);
        assertSameRotation(rotation(0.0f, 0.0f, 1.0f, HALF_PI / 2), middle);
        // The operands are not changed.
        assertQuat(0.0f, 0.0f, 0.0f, 1.0f, r0);
        assertQuat(0.0f, 0.0f, SQRT_HALF, SQRT_HALF, r1);
    }

    /**
     * Test the interpolation of two rotations that are equal.
     */
    public void testSlerpOfEqualRotations()
    {
        MlRotation r = rotation(0.0f, 1.0f, 0.0f, 1.0f);
        MlRotation result = new MlRotation().slerp(r, new MlRotation(r.m_quat), 0.3f);
        assertSameRotation(r, result);
    }

    /**
     * Test exact equality.
     */
    public void testEquals()
    {
        MlRotation a = rotation(0.0f, 0.0f, 1.0f, HALF_PI);
        assertTrue(a.equals(rotation(0.0f, 0.0f, 1.0f, HALF_PI)));
        assertFalse(a.equals(new MlRotation()));
        assertTrue(new MlRotation().equals(MlRotation.identity()));
    }

    /**
     * Test equality within a tolerance. The tolerance is compared with the
     * squared distance between the quaternions.
     */
    public void testEqualsWithTolerance()
    {
        MlRotation a = new MlRotation();
        MlRotation b = new MlRotation();
        b.m_quat[0] = 0.1f;    // The squared distance is 0.01.
        assertTrue(a.equals(b, 0.02f));
        assertFalse(a.equals(b, 0.005f));
        assertTrue(a.equals(a, 0.0f));
    }
}
