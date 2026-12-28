/*
 * MlVector2Test.java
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
import com.wizzer.mle.math.MlVector2;

/**
 * This class is a unit test for com.wizzer.mle.math.MlVector2.
 */
public class MlVector2Test extends TestCase
{
    private static final float EPSILON = 1.0e-5f;

    // Assert that the vector has the expected components.
    private void assertVector(float[] expected, MlVector2 v)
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
        MlVector2 v = new MlVector2();
        assertVector(new float[] { 0.0f, 0.0f }, v);
    }

    /**
     * Test the array constructor. The vector has its own copy of the values.
     */
    public void testArrayConstructor()
    {
        float[] values = new float[] { 3.0f, 4.0f };
        MlVector2 v = new MlVector2(values);
        assertVector(new float[] { 3.0f, 4.0f }, v);
        values[0] = 99.0f;
        assertEquals(3.0f, v.m_vector[0], 0.0f);
    }

    /**
     * Test the constructor that takes the individual components.
     */
    public void testComponentConstructor()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        assertVector(new float[] { 3.0f, 4.0f }, v);
    }

    /**
     * Test the copy constructor. The new vector is independent of the original.
     */
    public void testCopyConstructor()
    {
        MlVector2 original = new MlVector2(3.0f, 4.0f);
        MlVector2 copy = new MlVector2(original);
        assertVector(new float[] { 3.0f, 4.0f }, copy);
        original.m_vector[0] = 99.0f;
        assertEquals(3.0f, copy.m_vector[0], 0.0f);
    }

    /**
     * Test determining if a vector is zero.
     */
    public void testIsZero()
    {
        assertTrue(new MlVector2().isZero());
        assertTrue(new MlVector2(0f, 0f).isZero());
        assertFalse(new MlVector2(3.0f, 4.0f).isZero());
        MlVector2 v = new MlVector2();
        v.m_vector[1] = 0.5f;
        assertFalse(v.isZero());
    }

    /**
     * Test the dot product.
     */
    public void testDot()
    {
        MlVector2 a = new MlVector2(3.0f, 4.0f);
        MlVector2 b = new MlVector2(1.0f, 2.0f);
        assertEquals(11.0f, a.dot(b), EPSILON);
        assertEquals(b.dot(a), a.dot(b), EPSILON);
        assertEquals(25.0f, a.dot(a), EPSILON);
        assertEquals(0.0f, a.dot(new MlVector2()), EPSILON);
    }

    /**
     * Test getting the components into an array.
     */
    public void testGetValue()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        float[] values = new float[2];
        v.getValue(values);
        for (int i = 0; i < 2; i++)
            assertEquals(v.m_vector[i], values[i], 0.0f);
    }

    /**
     * Test setting the value from an array.
     */
    public void testSetValueFromArray()
    {
        MlVector2 v = new MlVector2();
        assertSame(v, v.setValue(new float[] { 3.0f, 4.0f }));
        assertVector(new float[] { 3.0f, 4.0f }, v);
    }

    /**
     * Test setting the value from another vector.
     */
    public void testSetValueFromVector()
    {
        MlVector2 v = new MlVector2();
        MlVector2 other = new MlVector2(1.0f, 2.0f);
        assertSame(v, v.setValue(other));
        assertVector(new float[] { 1.0f, 2.0f }, v);
        other.m_vector[0] = 99.0f;
        assertEquals(1.0f, v.m_vector[0], 0.0f);
    }

    /**
     * Test setting the value from the individual components.
     */
    public void testSetValueFromComponents()
    {
        MlVector2 v = new MlVector2();
        assertSame(v, v.setValue(1.0f, 2.0f));
        assertVector(new float[] { 1.0f, 2.0f }, v);
    }

    /**
     * Test the length of a vector.
     */
    public void testLength()
    {
        assertEquals(5.0f, new MlVector2(3.0f, 4.0f).length(), EPSILON);
        assertEquals(0.0f, new MlVector2().length(), 0.0f);
    }

    /**
     * Test normalizing a vector. The original length is returned.
     */
    public void testNormalize()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        assertEquals(5.0f, v.normalize(), EPSILON);
        assertVector(new float[] { 0.6f, 0.8f }, v);
        assertEquals(1.0f, v.length(), EPSILON);
    }

    /**
     * Test normalizing the zero vector. It stays zero and the length is zero.
     */
    public void testNormalizeZeroVector()
    {
        MlVector2 v = new MlVector2();
        assertEquals(0.0f, v.normalize(), 0.0f);
        assertTrue(v.isZero());
    }

    /**
     * Test negating a vector in place.
     */
    public void testNegate()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        v.negate();
        assertVector(new float[] { -3.0f, -4.0f }, v);
    }

    /**
     * Test the unary negate. A new vector is returned and the original is not changed.
     */
    public void testUnaryNegate()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        MlVector2 negative = v.unaryNegate();
        assertNotSame(v, negative);
        assertVector(new float[] { -3.0f, -4.0f }, negative);
        assertVector(new float[] { 3.0f, 4.0f }, v);
    }

    /**
     * Test getting the scale. A vector is not scaled, so the scales are one.
     */
    public void testGetScale()
    {
        float[] scale = new float[1];
        float[] recip = new float[1];
        new MlVector2(3.0f, 4.0f).getScale(scale, recip);
        assertEquals(1.0f, scale[0], 0.0f);
        assertEquals(1.0f, recip[0], 0.0f);
    }

    /**
     * Test exact equality.
     */
    public void testEquals()
    {
        MlVector2 a = new MlVector2(3.0f, 4.0f);
        assertTrue(a.equals(new MlVector2(3.0f, 4.0f)));
        assertFalse(a.equals(new MlVector2(1.0f, 2.0f)));
        MlVector2 nearly = new MlVector2(a);
        nearly.m_vector[0] += 0.001f;
        assertFalse(a.equals(nearly));
    }

    /**
     * Test equality within a tolerance. The tolerance is compared with the
     * squared distance between the vectors.
     */
    public void testEqualsWithTolerance()
    {
        MlVector2 a = new MlVector2(3.0f, 4.0f);
        MlVector2 b = new MlVector2(a);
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
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        assertSame(v, v.mul(2.0f));
        assertVector(new float[] { 6.0f, 8.0f }, v);
    }

    /**
     * Test multiplying another vector by a scalar. A new vector is returned.
     */
    public void testMulVectorAndScalar()
    {
        MlVector2 b = new MlVector2(1.0f, 2.0f);
        MlVector2 result = new MlVector2().mul(b, 3.0f);
        assertVector(new float[] { 3.0f, 6.0f }, result);
        assertVector(new float[] { 1.0f, 2.0f }, b);
    }

    /**
     * Test dividing by a scalar. The vector is changed and returned.
     */
    public void testDiv()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        assertSame(v, v.div(2.0f));
        assertVector(new float[] { 1.5f, 2.0f }, v);
    }

    /**
     * Test adding a vector. The vector is changed and returned.
     */
    public void testAdd()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        MlVector2 b = new MlVector2(1.0f, 2.0f);
        assertSame(v, v.add(b));
        assertVector(new float[] { 4.0f, 6.0f }, v);
        assertVector(new float[] { 1.0f, 2.0f }, b);
    }

    /**
     * Test adding two vectors. A new vector is returned.
     */
    public void testAddTwoVectors()
    {
        MlVector2 a = new MlVector2(3.0f, 4.0f);
        MlVector2 b = new MlVector2(1.0f, 2.0f);
        MlVector2 result = new MlVector2().add(a, b);
        assertVector(new float[] { 4.0f, 6.0f }, result);
        assertVector(new float[] { 3.0f, 4.0f }, a);
        assertVector(new float[] { 1.0f, 2.0f }, b);
    }

    /**
     * Test subtracting a vector. The vector is changed and returned.
     */
    public void testSub()
    {
        MlVector2 v = new MlVector2(3.0f, 4.0f);
        MlVector2 b = new MlVector2(1.0f, 2.0f);
        assertSame(v, v.sub(b));
        assertVector(new float[] { 2.0f, 2.0f }, v);
        assertVector(new float[] { 1.0f, 2.0f }, b);
    }

    /**
     * Test subtracting two vectors. A new vector is returned.
     */
    public void testSubTwoVectors()
    {
        MlVector2 a = new MlVector2(3.0f, 4.0f);
        MlVector2 b = new MlVector2(1.0f, 2.0f);
        MlVector2 result = new MlVector2().sub(a, b);
        assertVector(new float[] { 2.0f, 2.0f }, result);
        assertVector(new float[] { 3.0f, 4.0f }, a);
        assertVector(new float[] { 1.0f, 2.0f }, b);
    }
}
