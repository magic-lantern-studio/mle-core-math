/*
 * MlVector3Test.java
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
import com.wizzer.mle.math.MlVector3;

/**
 * This class is a unit test for com.wizzer.mle.math.MlVector3.
 */
public class MlVector3Test extends TestCase
{
    private static final float EPSILON = 1.0e-5f;

    // Assert that the vector has the expected components.
    private void assertVector(float[] expected, MlVector3 v)
    {
        assertEquals(expected.length, v.m_vector.length);
        for (int i = 0; i < expected.length; i++)
            assertEquals("component " + i, expected[i], v.m_vector[i], EPSILON);
    }

    /**
     * Test the default constructor. All components are zero.
     */
    public void testDefaultConstructor()
    {
        MlVector3 v = new MlVector3();
        assertVector(new float[] { 0.0f, 0.0f, 0.0f }, v);
    }

    /**
     * Test the array constructor. The vector has its own copy of the values.
     */
    public void testArrayConstructor()
    {
        float[] values = new float[] { 1.0f, 2.0f, 2.0f };
        MlVector3 v = new MlVector3(values);
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, v);
        values[0] = 99.0f;
        assertEquals(1.0f, v.m_vector[0], 0.0f);
    }

    /**
     * Test the constructor that takes the individual components.
     */
    public void testComponentConstructor()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, v);
    }

    /**
     * Test the copy constructor. The new vector is independent of the original.
     */
    public void testCopyConstructor()
    {
        MlVector3 original = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 copy = new MlVector3(original);
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, copy);
        original.m_vector[0] = 99.0f;
        assertEquals(1.0f, copy.m_vector[0], 0.0f);
    }

    /**
     * Test determining if a vector is zero.
     */
    public void testIsZero()
    {
        assertTrue(new MlVector3().isZero());
        assertTrue(new MlVector3(0f, 0f, 0f).isZero());
        assertFalse(new MlVector3(1.0f, 2.0f, 2.0f).isZero());
        MlVector3 v = new MlVector3();
        v.m_vector[2] = 0.5f;
        assertFalse(v.isZero());
    }

    /**
     * Test the dot product.
     */
    public void testDot()
    {
        MlVector3 a = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 b = new MlVector3(4.0f, 5.0f, 6.0f);
        assertEquals(26.0f, a.dot(b), EPSILON);
        assertEquals(b.dot(a), a.dot(b), EPSILON);
        assertEquals(9.0f, a.dot(a), EPSILON);
        assertEquals(0.0f, a.dot(new MlVector3()), EPSILON);
    }

    /**
     * Test getting the components into an array.
     */
    public void testGetValue()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        float[] values = new float[3];
        v.getValue(values);
        for (int i = 0; i < 3; i++)
            assertEquals(v.m_vector[i], values[i], 0.0f);
    }

    /**
     * Test setting the value from an array.
     */
    public void testSetValueFromArray()
    {
        MlVector3 v = new MlVector3();
        assertSame(v, v.setValue(new float[] { 1.0f, 2.0f, 2.0f }));
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, v);
    }

    /**
     * Test setting the value from another vector.
     */
    public void testSetValueFromVector()
    {
        MlVector3 v = new MlVector3();
        MlVector3 other = new MlVector3(4.0f, 5.0f, 6.0f);
        assertSame(v, v.setValue(other));
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, v);
        other.m_vector[0] = 99.0f;
        assertEquals(4.0f, v.m_vector[0], 0.0f);
    }

    /**
     * Test setting the value from the individual components.
     */
    public void testSetValueFromComponents()
    {
        MlVector3 v = new MlVector3();
        assertSame(v, v.setValue(4.0f, 5.0f, 6.0f));
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, v);
    }

    /**
     * Test the length of a vector.
     */
    public void testLength()
    {
        assertEquals(3.0f, new MlVector3(1.0f, 2.0f, 2.0f).length(), EPSILON);
        assertEquals(0.0f, new MlVector3().length(), 0.0f);
    }

    /**
     * Test normalizing a vector. The original length is returned.
     */
    public void testNormalize()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        assertEquals(3.0f, v.normalize(), EPSILON);
        assertVector(new float[] { 0.3333333333333333f, 0.6666666666666666f, 0.6666666666666666f }, v);
        assertEquals(1.0f, v.length(), EPSILON);
    }

    /**
     * Test normalizing the zero vector. It stays zero and the length is zero.
     */
    public void testNormalizeZeroVector()
    {
        MlVector3 v = new MlVector3();
        assertEquals(0.0f, v.normalize(), 0.0f);
        assertTrue(v.isZero());
    }

    /**
     * Test negating a vector in place.
     */
    public void testNegate()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        v.negate();
        assertVector(new float[] { -1.0f, -2.0f, -2.0f }, v);
    }

    /**
     * Test the unary negate. A new vector is returned and the original is not changed.
     */
    public void testUnaryNegate()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 negative = v.unaryNegate();
        assertNotSame(v, negative);
        assertVector(new float[] { -1.0f, -2.0f, -2.0f }, negative);
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, v);
    }

    /**
     * Test getting the scale. A vector is not scaled, so the scales are one.
     */
    public void testGetScale()
    {
        float[] scale = new float[1];
        float[] recip = new float[1];
        new MlVector3(1.0f, 2.0f, 2.0f).getScale(scale, recip);
        assertEquals(1.0f, scale[0], 0.0f);
        assertEquals(1.0f, recip[0], 0.0f);
    }

    /**
     * Test exact equality.
     */
    public void testEquals()
    {
        MlVector3 a = new MlVector3(1.0f, 2.0f, 2.0f);
        assertTrue(a.equals(new MlVector3(1.0f, 2.0f, 2.0f)));
        assertFalse(a.equals(new MlVector3(4.0f, 5.0f, 6.0f)));
        MlVector3 nearly = new MlVector3(a);
        nearly.m_vector[0] += 0.001f;
        assertFalse(a.equals(nearly));
    }

    /**
     * Test equality within a tolerance. The tolerance is compared with the
     * squared distance between the vectors.
     */
    public void testEqualsWithTolerance()
    {
        MlVector3 a = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 b = new MlVector3(a);
        b.m_vector[0] += 0.1f;    // The squared distance is 0.01.
        assertTrue(a.equals(b, 0.02f));
        assertFalse(a.equals(b, 0.005f));
        assertTrue(a.equals(a, 0.0f));
    }

    /**
     * Test multiplying by a scalar. The vector is changed and returned.
     */
    public void testMulScalar()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        assertSame(v, v.mul(2.0f));
        assertVector(new float[] { 2.0f, 4.0f, 4.0f }, v);
    }

    /**
     * Test multiplying another vector by a scalar. A new vector is returned.
     */
    public void testMulVectorAndScalar()
    {
        MlVector3 b = new MlVector3(4.0f, 5.0f, 6.0f);
        MlVector3 result = new MlVector3().mul(b, 3.0f);
        assertVector(new float[] { 12.0f, 15.0f, 18.0f }, result);
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, b);
    }

    /**
     * Test dividing by a scalar. The vector is changed and returned.
     */
    public void testDiv()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        assertSame(v, v.div(2.0f));
        assertVector(new float[] { 0.5f, 1.0f, 1.0f }, v);
    }

    /**
     * Test adding a vector. The vector is changed and returned.
     */
    public void testAdd()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 b = new MlVector3(4.0f, 5.0f, 6.0f);
        assertSame(v, v.add(b));
        assertVector(new float[] { 5.0f, 7.0f, 8.0f }, v);
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, b);
    }

    /**
     * Test adding two vectors. A new vector is returned.
     */
    public void testAddTwoVectors()
    {
        MlVector3 a = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 b = new MlVector3(4.0f, 5.0f, 6.0f);
        MlVector3 result = new MlVector3().add(a, b);
        assertVector(new float[] { 5.0f, 7.0f, 8.0f }, result);
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, a);
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, b);
    }

    /**
     * Test subtracting a vector. The vector is changed and returned.
     */
    public void testSub()
    {
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 b = new MlVector3(4.0f, 5.0f, 6.0f);
        assertSame(v, v.sub(b));
        assertVector(new float[] { -3.0f, -3.0f, -4.0f }, v);
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, b);
    }

    /**
     * Test subtracting two vectors. A new vector is returned.
     */
    public void testSubTwoVectors()
    {
        MlVector3 a = new MlVector3(1.0f, 2.0f, 2.0f);
        MlVector3 b = new MlVector3(4.0f, 5.0f, 6.0f);
        MlVector3 result = new MlVector3().sub(a, b);
        assertVector(new float[] { -3.0f, -3.0f, -4.0f }, result);
        assertVector(new float[] { 1.0f, 2.0f, 2.0f }, a);
        assertVector(new float[] { 4.0f, 5.0f, 6.0f }, b);
    }

    /**
     * Test the cross product. It is right-handed, anti-commutative and a new vector.
     */
    public void testCross()
    {
        MlVector3 x = new MlVector3(1.0f, 0.0f, 0.0f);
        MlVector3 y = new MlVector3(0.0f, 1.0f, 0.0f);
        MlVector3 z = new MlVector3(0.0f, 0.0f, 1.0f);
        assertVector(new float[] { 0.0f, 0.0f, 1.0f }, x.cross(y));
        assertVector(new float[] { 1.0f, 0.0f, 0.0f }, y.cross(z));
        assertVector(new float[] { 0.0f, 1.0f, 0.0f }, z.cross(x));
        assertVector(new float[] { 0.0f, 0.0f, -1.0f }, y.cross(x));
        // The operands are not changed.
        assertVector(new float[] { 1.0f, 0.0f, 0.0f }, x);
        assertVector(new float[] { 0.0f, 1.0f, 0.0f }, y);
        // A general case, (1, 2, 3) x (4, 5, 6) = (-3, 6, -3).
        assertVector(new float[] { -3.0f, 6.0f, -3.0f },
            new MlVector3(1.0f, 2.0f, 3.0f).cross(new MlVector3(4.0f, 5.0f, 6.0f)));
        // A vector crossed with itself is zero.
        assertTrue(new MlVector3(1.0f, 2.0f, 3.0f).cross(new MlVector3(1.0f, 2.0f, 3.0f)).isZero());
    }

    /**
     * Test the cross product is perpendicular to its operands.
     */
    public void testCrossIsPerpendicular()
    {
        MlVector3 a = new MlVector3(1.0f, 2.0f, 3.0f);
        MlVector3 b = new MlVector3(-2.0f, 0.5f, 4.0f);
        MlVector3 c = a.cross(b);
        assertEquals(0.0f, c.dot(a), EPSILON);
        assertEquals(0.0f, c.dot(b), EPSILON);
    }

    /**
     * Test the approximate length. It is within a few percent of the length.
     */
    public void testApproximateLength()
    {
        assertEquals(0.9375f, new MlVector3(1.0f, 0.0f, 0.0f).approximateLength(), EPSILON);
        assertEquals(0.9375f, new MlVector3(0.0f, -1.0f, 0.0f).approximateLength(), EPSILON);
        // The largest coordinate is weighted by 15/16, the other two by 3/8.
        assertEquals(4.875f, new MlVector3(3.0f, 4.0f, 0.0f).approximateLength(), EPSILON);
        assertEquals(0.0f, new MlVector3().approximateLength(), 0.0f);
        MlVector3 v = new MlVector3(1.0f, 2.0f, 2.0f);
        assertEquals(v.length(), v.approximateLength(), 0.1f * v.length());
    }

    /**
     * Test the approximate normalize. The approximate length is returned.
     */
    public void testApproximateNormalize()
    {
        MlVector3 v = new MlVector3(3.0f, 4.0f, 0.0f);
        assertEquals(4.875f, v.approximateNormalize(), EPSILON);
        assertVector(new float[] { 3.0f / 4.875f, 4.0f / 4.875f, 0.0f }, v);
        MlVector3 zero = new MlVector3();
        assertEquals(0.0f, zero.approximateNormalize(), 0.0f);
        assertTrue(zero.isZero());
    }

    /**
     * Test scaling a vector to a new length. The vector is changed and returned.
     */
    public void testScaleTo()
    {
        MlVector3 v = new MlVector3(0.0f, 3.0f, 0.0f);
        assertSame(v, v.scaleTo(6.0f));
        assertVector(new float[] { 0.0f, 6.0f, 0.0f }, v);
        MlVector3 w = new MlVector3(1.0f, 2.0f, 2.0f);
        w.scaleTo(9.0f);
        assertEquals(9.0f, w.length(), EPSILON);
        assertVector(new float[] { 3.0f, 6.0f, 6.0f }, w);
        // The zero vector has no direction, so it stays zero.
        assertTrue(new MlVector3().scaleTo(5.0f).isZero());
    }

    /**
     * Test finding the coordinate axis that is closest to a vector.
     */
    public void testGetClosestAxis()
    {
        assertVector(new float[] { 1.0f, 0.0f, 0.0f }, new MlVector3(2.0f, 0.1f, -0.3f).getClosestAxis());
        assertVector(new float[] { -1.0f, 0.0f, 0.0f }, new MlVector3(-2.0f, 0.1f, 0.3f).getClosestAxis());
        assertVector(new float[] { 0.0f, 1.0f, 0.0f }, new MlVector3(0.2f, 0.9f, 0.1f).getClosestAxis());
        assertVector(new float[] { 0.0f, -1.0f, 0.0f }, new MlVector3(0.2f, -0.9f, 0.1f).getClosestAxis());
        assertVector(new float[] { 0.0f, 0.0f, 1.0f }, new MlVector3(0.1f, 0.2f, 3.0f).getClosestAxis());
        assertVector(new float[] { 0.0f, 0.0f, -1.0f }, new MlVector3(0.1f, 0.2f, -3.0f).getClosestAxis());
    }

    /**
     * Test setting a vector from barycentric coordinates.
     */
    public void testSetValueFromBarycentric()
    {
        MlVector3 v0 = new MlVector3(2.0f, 0.0f, 0.0f);
        MlVector3 v1 = new MlVector3(0.0f, 4.0f, 0.0f);
        MlVector3 v2 = new MlVector3(0.0f, 0.0f, 8.0f);
        MlVector3 v = new MlVector3();
        assertSame(v, v.setValue(new MlVector3(0.5f, 0.25f, 0.25f), v0, v1, v2));
        assertVector(new float[] { 1.0f, 1.0f, 2.0f }, v);
        // A corner of the triangle.
        v.setValue(new MlVector3(0.0f, 1.0f, 0.0f), v0, v1, v2);
        assertVector(new float[] { 0.0f, 4.0f, 0.0f }, v);
    }

    /**
     * Test interpolating between two vectors.
     */
    public void testInterpolate()
    {
        MlVector3 v0 = new MlVector3(0.0f, 0.0f, 0.0f);
        MlVector3 v1 = new MlVector3(4.0f, 8.0f, 12.0f);
        MlVector3 result = new MlVector3();
        MlVector3.interpolate(0.25f, v0, v1, result);
        assertVector(new float[] { 1.0f, 2.0f, 3.0f }, result);
        MlVector3.interpolate(0.0f, v0, v1, result);
        assertVector(new float[] { 0.0f, 0.0f, 0.0f }, result);
        MlVector3.interpolate(1.0f, v0, v1, result);
        assertVector(new float[] { 4.0f, 8.0f, 12.0f }, result);
    }
}
