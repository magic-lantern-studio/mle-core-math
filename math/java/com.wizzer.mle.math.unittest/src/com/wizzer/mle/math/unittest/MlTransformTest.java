/*
 * MlTransformTest.java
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

// Import standard Java packages.
import java.util.Random;

// Import JUnit classes.
import junit.framework.TestCase;

// Import Magic Lantern math classes.
import com.wizzer.mle.math.MlRotation;
import com.wizzer.mle.math.MlTransform;
import com.wizzer.mle.math.MlVector3;

/**
 * This class is a unit test for com.wizzer.mle.math.MlTransform.
 * <p>
 * A transform is a 4x3 matrix. Vectors are row vectors, so a point is
 * transformed by multiplying it on the left of the matrix. The first three rows
 * hold the rotation and scale, and the last row holds the translation.
 * </p>
 */
public class MlTransformTest extends TestCase
{
    private static final float EPSILON = 1.0e-4f;
    private static final float HALF_PI = (float)(Math.PI / 2);

    // Assert that the transform has the expected matrix.
    private void assertMatrix(float[][] expected, MlTransform t)
    {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 3; j++)
                assertEquals("m[" + i + "][" + j + "]", expected[i][j], t.m_matrix[i][j], EPSILON);
    }

    // Assert that a vector has the expected components.
    private void assertVec(float x, float y, float z, MlVector3 v)
    {
        assertEquals("x", x, v.m_vector[0], EPSILON);
        assertEquals("y", y, v.m_vector[1], EPSILON);
        assertEquals("z", z, v.m_vector[2], EPSILON);
    }

    // Make a translation.
    private MlTransform translation(float x, float y, float z)
    {
        MlTransform t = new MlTransform();
        t.setTranslation(new MlVector3(x, y, z));
        return t;
    }

    // Make a scale.
    private MlTransform scale(float x, float y, float z)
    {
        MlTransform t = new MlTransform();
        t.setScale(new MlVector3(x, y, z));
        return t;
    }

    // Make a rotation about the z axis, in radians.
    private MlTransform rotationZ(float radians)
    {
        MlTransform t = new MlTransform();
        new MlRotation().setValue(new MlVector3(0.0f, 0.0f, 1.0f), radians).getValue(t);
        return t;
    }

    // Transform a point.
    private MlVector3 transformPoint(MlTransform t, float x, float y, float z)
    {
        MlVector3 result = new MlVector3();
        t.mulVecMatrix(new MlVector3(x, y, z), result);
        return result;
    }

    // Make a random affine matrix that can be inverted.
    private MlTransform randomTransform(Random random)
    {
        while (true)
        {
            float[][] m = new float[4][3];
            for (int i = 0; i < 4; i++)
                for (int j = 0; j < 3; j++)
                    m[i][j] = random.nextFloat() * 4.0f - 2.0f;
            MlTransform t = new MlTransform(m);
            if (Math.abs(t.determinant()) > 0.3f)
                return t;
        }
    }

    /**
     * Test the default constructor. The matrix is all zeros.
     */
    public void testDefaultConstructor()
    {
        MlTransform t = new MlTransform();
        assertTrue(t.isZero());
        assertEquals(4, t.m_matrix.length);
        assertEquals(3, t.m_matrix[0].length);
    }

    /**
     * Test the constructor that takes the twelve matrix values.
     */
    public void testValueConstructor()
    {
        MlTransform t = new MlTransform(
            1.0f, 2.0f, 3.0f,
            4.0f, 5.0f, 6.0f,
            7.0f, 8.0f, 9.0f,
            10.0f, 11.0f, 12.0f);
        assertMatrix(new float[][] {
            { 1.0f, 2.0f, 3.0f }, { 4.0f, 5.0f, 6.0f },
            { 7.0f, 8.0f, 9.0f }, { 10.0f, 11.0f, 12.0f } }, t);
    }

    /**
     * Test the constructor that takes an array. The transform has its own copy
     * of the values.
     */
    public void testArrayConstructor()
    {
        float[][] m = { { 1.0f, 0.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 0.0f, 1.0f }, { 5.0f, 6.0f, 7.0f } };
        MlTransform t = new MlTransform(m);
        assertMatrix(m, t);
        m[3][0] = 99.0f;
        assertEquals(5.0f, t.m_matrix[3][0], 0.0f);
    }

    /**
     * Test making the identity matrix.
     */
    public void testMakeIdentity()
    {
        MlTransform t = new MlTransform(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f, 11.0f, 12.0f);
        assertFalse(t.isIdentity());
        t.makeIdentity();
        assertTrue(t.isIdentity());
        assertFalse(t.isZero());
        assertMatrix(new float[][] {
            { 1.0f, 0.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 0.0f, 1.0f }, { 0.0f, 0.0f, 0.0f } }, t);
    }

    /**
     * Test the identity transform.
     */
    public void testIdentity()
    {
        MlTransform identity = MlTransform.identity();
        assertTrue(identity.isIdentity());
        assertNotSame(identity, MlTransform.identity());
    }

    /**
     * Test zeroing the matrix.
     */
    public void testSetZero()
    {
        MlTransform t = MlTransform.identity();
        t.setZero();
        assertTrue(t.isZero());
        assertFalse(t.isIdentity());
    }

    /**
     * Test setting the value from another transform. The transform has its
     * own copy of the values.
     */
    public void testSetValueFromTransform()
    {
        MlTransform source = translation(1.0f, 2.0f, 3.0f);
        MlTransform t = new MlTransform();
        t.setValue(source);
        assertMatrix(source.m_matrix, t);
        source.m_matrix[3][0] = 99.0f;
        assertEquals(1.0f, t.m_matrix[3][0], 0.0f);
    }

    /**
     * Test setting the value from an array.
     */
    public void testSetValueFromArray()
    {
        float[][] m = { { 2.0f, 0.0f, 0.0f }, { 0.0f, 3.0f, 0.0f }, { 0.0f, 0.0f, 4.0f }, { 1.0f, 1.0f, 1.0f } };
        MlTransform t = new MlTransform();
        t.setValue(m);
        assertMatrix(m, t);
    }

    /**
     * Test getting the matrix values.
     */
    public void testGetValue()
    {
        MlTransform t = scale(2.0f, 3.0f, 4.0f);
        float[][] m = t.getValue();
        assertEquals(4, m.length);
        assertEquals(2.0f, m[0][0], 0.0f);
        assertEquals(3.0f, m[1][1], 0.0f);
        assertEquals(4.0f, m[2][2], 0.0f);
    }

    /**
     * Test the determinant.
     */
    public void testDeterminant()
    {
        assertEquals(1.0f, MlTransform.identity().determinant(), EPSILON);
        assertEquals(0.0f, new MlTransform().determinant(), EPSILON);
        assertEquals(24.0f, scale(2.0f, 3.0f, 4.0f).determinant(), EPSILON);
        assertEquals(1.0f, rotationZ(0.7f).determinant(), EPSILON);
        // A translation does not change the determinant.
        assertEquals(1.0f, translation(5.0f, 6.0f, 7.0f).determinant(), EPSILON);
        // A scale of zero makes the matrix singular.
        assertEquals(0.0f, scale(1.0f, 0.0f, 1.0f).determinant(), EPSILON);
        // A reflection has a negative determinant.
        assertEquals(-1.0f, scale(-1.0f, 1.0f, 1.0f).determinant(), EPSILON);
    }

    /**
     * Test the transpose. The translation is not part of the transpose.
     */
    public void testTranspose()
    {
        MlTransform t = new MlTransform(
            1.0f, 2.0f, 3.0f,
            4.0f, 5.0f, 6.0f,
            7.0f, 8.0f, 9.0f,
            10.0f, 11.0f, 12.0f);
        MlTransform transposed = t.transpose();
        assertNotSame(t, transposed);
        assertMatrix(new float[][] {
            { 1.0f, 4.0f, 7.0f }, { 2.0f, 5.0f, 8.0f },
            { 3.0f, 6.0f, 9.0f }, { 0.0f, 0.0f, 0.0f } }, transposed);
        // The original is not changed.
        assertEquals(2.0f, t.m_matrix[0][1], 0.0f);
    }

    /**
     * Test the inverse of simple transforms.
     */
    public void testInverseOfSimpleTransforms()
    {
        assertTrue(MlTransform.identity().inverse().isIdentity());
        assertMatrix(translation(-1.0f, -2.0f, -3.0f).m_matrix, translation(1.0f, 2.0f, 3.0f).inverse());
        assertMatrix(scale(0.5f, 0.25f, 0.2f).m_matrix, scale(2.0f, 4.0f, 5.0f).inverse());
        MlTransform rotation = rotationZ(0.6f);
        assertMatrix(rotation.transpose().m_matrix, rotation.inverse());
    }

    /**
     * Test that the inverse is a new transform and the original is not changed.
     */
    public void testInverseDoesNotChangeTheOriginal()
    {
        MlTransform t = scale(2.0f, 2.0f, 2.0f);
        MlTransform inverse = t.inverse();
        assertNotSame(t, inverse);
        assertEquals(2.0f, t.m_matrix[0][0], 0.0f);
    }

    /**
     * Test that a transform multiplied by its inverse is the identity.
     */
    public void testTransformTimesInverseIsIdentity()
    {
        Random random = new Random(42);
        for (int k = 0; k < 100; k++)
        {
            MlTransform t = randomTransform(random);
            MlTransform product = new MlTransform();
            product.setValue(t);
            product.mulRight(t.inverse());
            assertMatrix(MlTransform.identity().m_matrix, product);
            product.setValue(t);
            product.mulLeft(t.inverse());
            assertMatrix(MlTransform.identity().m_matrix, product);
        }
    }

    /**
     * Test the inverse of a singular transform. It can not be inverted, so a
     * copy of the transform is returned.
     */
    public void testInverseOfSingularTransform()
    {
        MlTransform singular = scale(1.0f, 0.0f, 1.0f);
        MlTransform result = singular.inverse();
        assertMatrix(singular.m_matrix, result);
    }

    /**
     * Test multiplying on the right: this = this * m. The point is moved by
     * the first transform, and then by the second.
     */
    public void testMulRight()
    {
        MlTransform t = translation(1.0f, 0.0f, 0.0f);
        assertSame(t, t.mulRight(scale(2.0f, 2.0f, 2.0f)));
        // Translate by one, and then scale by two.
        assertVec(2.0f, 0.0f, 0.0f, transformPoint(t, 0.0f, 0.0f, 0.0f));
    }

    /**
     * Test multiplying on the left: this = m * this. The point is moved by
     * the second transform, and then by the first.
     */
    public void testMulLeft()
    {
        MlTransform t = translation(1.0f, 0.0f, 0.0f);
        assertSame(t, t.mulLeft(scale(2.0f, 2.0f, 2.0f)));
        // Scale by two, and then translate by one.
        assertVec(1.0f, 0.0f, 0.0f, transformPoint(t, 0.0f, 0.0f, 0.0f));
        assertVec(3.0f, 0.0f, 0.0f, transformPoint(t, 1.0f, 0.0f, 0.0f));
    }

    /**
     * Test multiplying by the identity. The transform is not changed.
     */
    public void testMulByIdentity()
    {
        MlTransform t = translation(1.0f, 2.0f, 3.0f);
        t.mulRight(MlTransform.identity());
        assertMatrix(translation(1.0f, 2.0f, 3.0f).m_matrix, t);
        t.mulLeft(MlTransform.identity());
        assertMatrix(translation(1.0f, 2.0f, 3.0f).m_matrix, t);
        MlTransform i = MlTransform.identity();
        i.mulRight(t);
        assertMatrix(t.m_matrix, i);
    }

    /**
     * Test multiplying a rotation by a rotation. The angles are added.
     */
    public void testMulOfRotations()
    {
        MlTransform t = rotationZ(HALF_PI);
        t.mulRight(rotationZ(HALF_PI));
        assertMatrix(rotationZ((float)Math.PI).m_matrix, t);
    }

    /**
     * Test the mul method. It is the same as multiplying on the right.
     */
    public void testMul()
    {
        MlTransform a = translation(1.0f, 0.0f, 0.0f);
        MlTransform b = scale(2.0f, 2.0f, 2.0f);
        MlTransform c = translation(1.0f, 0.0f, 0.0f);
        c.mulRight(b);
        assertSame(a, a.mul(b));
        assertMatrix(c.m_matrix, a);
    }

    /**
     * Test multiplying two transforms into a new transform.
     */
    public void testMulTwoTransforms()
    {
        MlTransform a = translation(1.0f, 0.0f, 0.0f);
        MlTransform b = scale(2.0f, 2.0f, 2.0f);
        MlTransform product = MlTransform.mul(a, b);
        assertVec(2.0f, 0.0f, 0.0f, transformPoint(product, 0.0f, 0.0f, 0.0f));
        // The operands are not changed.
        assertMatrix(translation(1.0f, 0.0f, 0.0f).m_matrix, a);
        assertMatrix(scale(2.0f, 2.0f, 2.0f).m_matrix, b);
    }

    /**
     * Test multiplying a row vector by the matrix. The translation is added.
     */
    public void testMulVecMatrix()
    {
        assertVec(2.0f, 3.0f, 4.0f, transformPoint(translation(1.0f, 2.0f, 3.0f), 1.0f, 1.0f, 1.0f));
        assertVec(2.0f, 4.0f, 6.0f, transformPoint(scale(2.0f, 4.0f, 6.0f), 1.0f, 1.0f, 1.0f));
        assertVec(0.0f, 1.0f, 0.0f, transformPoint(rotationZ(HALF_PI), 1.0f, 0.0f, 0.0f));
    }

    /**
     * Test multiplying a direction by the matrix. The translation is ignored.
     */
    public void testMulDirMatrix()
    {
        MlTransform t = scale(2.0f, 2.0f, 2.0f);
        t.mulRight(translation(5.0f, 6.0f, 7.0f));
        MlVector3 result = new MlVector3();
        t.mulDirMatrix(new MlVector3(1.0f, 1.0f, 1.0f), result);
        assertVec(2.0f, 2.0f, 2.0f, result);
    }

    /**
     * Test multiplying the matrix by a column vector. The translation is
     * ignored, and the rotation is transposed.
     */
    public void testMulMatrixVec()
    {
        MlVector3 result = new MlVector3();
        translation(1.0f, 2.0f, 3.0f).mulMatrixVec(new MlVector3(1.0f, 1.0f, 1.0f), result);
        assertVec(1.0f, 1.0f, 1.0f, result);
        rotationZ(HALF_PI).mulMatrixVec(new MlVector3(1.0f, 0.0f, 0.0f), result);
        assertVec(0.0f, -1.0f, 0.0f, result);
    }

    /**
     * Test the equality of two transforms within a tolerance for each value.
     */
    public void testEqualsWithTolerance()
    {
        MlTransform a = translation(1.0f, 2.0f, 3.0f);
        MlTransform b = translation(1.0f, 2.0f, 3.0f);
        assertTrue(a.equals(b, 0.0f));
        b.m_matrix[3][1] += 0.01f;
        assertTrue(a.equals(b, 0.02f));
        assertFalse(a.equals(b, 0.001f));
    }

    /**
     * Test setting and getting the translation.
     */
    public void testSetAndGetTranslation()
    {
        MlTransform t = new MlTransform();
        t.setTranslation(new MlVector3(1.0f, 2.0f, 3.0f));
        assertMatrix(new float[][] {
            { 1.0f, 0.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 0.0f, 1.0f }, { 1.0f, 2.0f, 3.0f } }, t);
        MlVector3 v = new MlVector3();
        t.getTranslation(v);
        assertVec(1.0f, 2.0f, 3.0f, v);
        float[] a = new float[3];
        t.getTranslation(a);
        assertEquals(1.0f, a[0], 0.0f);
        assertEquals(2.0f, a[1], 0.0f);
        assertEquals(3.0f, a[2], 0.0f);
    }

    /**
     * Test setting only the translation. The other values are kept.
     */
    public void testSetTranslationOnly()
    {
        MlTransform t = scale(2.0f, 3.0f, 4.0f);
        t.setTranslationOnly(new MlVector3(5.0f, 6.0f, 7.0f));
        assertMatrix(new float[][] {
            { 2.0f, 0.0f, 0.0f }, { 0.0f, 3.0f, 0.0f }, { 0.0f, 0.0f, 4.0f }, { 5.0f, 6.0f, 7.0f } }, t);
    }

    /**
     * Test adding to the translation.
     */
    public void testApplyTranslation()
    {
        MlTransform t = translation(1.0f, 2.0f, 3.0f);
        t.applyTranslation(new MlVector3(10.0f, 20.0f, 30.0f));
        MlVector3 v = new MlVector3();
        t.getTranslation(v);
        assertVec(11.0f, 22.0f, 33.0f, v);
    }

    /**
     * Test setting the scale from a number and from a vector.
     */
    public void testSetScale()
    {
        MlTransform t = new MlTransform();
        t.setScale(3.0f);
        assertMatrix(new float[][] {
            { 3.0f, 0.0f, 0.0f }, { 0.0f, 3.0f, 0.0f }, { 0.0f, 0.0f, 3.0f }, { 0.0f, 0.0f, 0.0f } }, t);
        t.setScale(new MlVector3(2.0f, 3.0f, 4.0f));
        assertMatrix(new float[][] {
            { 2.0f, 0.0f, 0.0f }, { 0.0f, 3.0f, 0.0f }, { 0.0f, 0.0f, 4.0f }, { 0.0f, 0.0f, 0.0f } }, t);
    }

    /**
     * Test getting the scale. A rotation does not change the scale.
     */
    public void testGetScale()
    {
        MlVector3 s = new MlVector3();
        scale(2.0f, 3.0f, 4.0f).getScale(s);
        assertVec(2.0f, 3.0f, 4.0f, s);
        MlTransform t = scale(2.0f, 3.0f, 4.0f);
        t.mulRight(rotationZ(0.8f));
        t.getScale(s);
        assertVec(2.0f, 3.0f, 4.0f, s);
        MlTransform.identity().getScale(s);
        assertVec(1.0f, 1.0f, 1.0f, s);
    }

    /**
     * Test setting the scale and keeping the translation.
     */
    public void testSetScaleOnly()
    {
        MlTransform t = translation(1.0f, 2.0f, 3.0f);
        t.setScaleOnly(new MlVector3(2.0f, 3.0f, 4.0f));
        MlVector3 s = new MlVector3();
        t.getScale(s);
        assertVec(2.0f, 3.0f, 4.0f, s);
        MlVector3 v = new MlVector3();
        t.getTranslation(v);
        assertVec(1.0f, 2.0f, 3.0f, v);
    }

    /**
     * Test setting the scale and keeping the rotation and the translation.
     */
    public void testSetScaleOnlyKeepsTheRotation()
    {
        MlTransform t = new MlTransform();
        t.setTransform(new MlVector3(1.0f, 2.0f, 3.0f),
            new MlRotation().setValue(new MlVector3(0.0f, 0.0f, 1.0f), HALF_PI),
            new MlVector3(1.0f, 1.0f, 1.0f));
        t.setScaleOnly(new MlVector3(2.0f, 2.0f, 2.0f));
        // Scale by two, rotate by 90 degrees about z, and translate.
        assertVec(1.0f, 4.0f, 3.0f, transformPoint(t, 1.0f, 0.0f, 0.0f));
    }

    /**
     * Test composing a transform from a translation, a rotation and a scale.
     * The point is scaled, then rotated, and then translated.
     */
    public void testSetTransform()
    {
        MlTransform t = new MlTransform();
        t.setTransform(new MlVector3(1.0f, 2.0f, 3.0f),
            new MlRotation().setValue(new MlVector3(0.0f, 0.0f, 1.0f), HALF_PI),
            new MlVector3(2.0f, 2.0f, 2.0f));
        assertVec(1.0f, 4.0f, 3.0f, transformPoint(t, 1.0f, 0.0f, 0.0f));
        assertVec(1.0f, 2.0f, 3.0f, transformPoint(t, 0.0f, 0.0f, 0.0f));
        MlVector3 v = new MlVector3();
        t.getTranslation(v);
        assertVec(1.0f, 2.0f, 3.0f, v);
        t.getScale(v);
        assertVec(2.0f, 2.0f, 2.0f, v);
    }

    /**
     * Test composing a transform from a translation, rotation angles in
     * degrees and a scale.
     */
    public void testSetTransformWithAngles()
    {
        MlTransform t = new MlTransform();
        t.setTransform(new MlVector3(1.0f, 2.0f, 3.0f),
            new MlVector3(0.0f, 0.0f, 90.0f),
            new MlVector3(1.0f, 1.0f, 1.0f));
        assertVec(1.0f, 3.0f, 3.0f, transformPoint(t, 1.0f, 0.0f, 0.0f));
        assertVec(0.0f, 2.0f, 3.0f, transformPoint(t, 0.0f, 1.0f, 0.0f));
    }

    /**
     * Test composing a transform from a translation, rotation angles in
     * degrees, a scale and a uniform scale.
     */
    public void testSetTransformWithAnglesAndUniformScale()
    {
        MlTransform t = new MlTransform();
        t.setTransform(new MlVector3(1.0f, 2.0f, 3.0f),
            new MlVector3(0.0f, 0.0f, 90.0f),
            new MlVector3(1.0f, 2.0f, 3.0f), 2.0f);
        // Scale by (2, 4, 6), rotate by 90 degrees about z, and translate.
        assertVec(1.0f, 4.0f, 3.0f, transformPoint(t, 1.0f, 0.0f, 0.0f));
        assertVec(-3.0f, 2.0f, 9.0f, transformPoint(t, 0.0f, 1.0f, 1.0f));
    }

    /**
     * Test decomposing a transform into a translation, a rotation and a scale.
     */
    public void testGetTransform()
    {
        MlRotation rotation = new MlRotation().setValue(new MlVector3(0.0f, 0.0f, 1.0f), HALF_PI);
        MlTransform t = new MlTransform();
        t.setTransform(new MlVector3(1.0f, 2.0f, 3.0f), rotation, new MlVector3(2.0f, 2.0f, 2.0f));

        MlVector3 translation = new MlVector3();
        MlVector3 scale = new MlVector3();
        MlRotation resultRotation = new MlRotation();
        MlRotation scaleOrientation = new MlRotation();
        t.getTransform(translation, resultRotation, scale, scaleOrientation);
        assertVec(1.0f, 2.0f, 3.0f, translation);
        assertVec(2.0f, 2.0f, 2.0f, scale);
        MlVector3 axis = new MlVector3();
        float[] radians = new float[1];
        resultRotation.getValue(axis, radians);
        assertVec(0.0f, 0.0f, 1.0f, axis);
        assertEquals(HALF_PI, radians[0], EPSILON);
    }

    /**
     * Test that a transform can be decomposed and composed again, with scales
     * that are not the same in each direction.
     */
    public void testGetTransformAndSetTransformRoundTrip()
    {
        float[][] scales = { { 1.0f, 1.0f, 1.0f }, { 2.0f, 2.0f, 2.0f }, { 1.0f, 2.0f, 3.0f }, { 0.5f, 4.0f, 2.0f } };
        MlRotation rotation = new MlRotation().setValue(new MlVector3(1.0f, 1.0f, 0.0f), 0.9f);
        for (float[] s : scales)
        {
            MlTransform t = new MlTransform();
            t.setTransform(new MlVector3(-1.0f, 2.0f, 5.0f), rotation, new MlVector3(s[0], s[1], s[2]));

            MlVector3 translation = new MlVector3();
            MlVector3 scale = new MlVector3();
            MlRotation resultRotation = new MlRotation();
            MlRotation scaleOrientation = new MlRotation();
            t.getTransform(translation, resultRotation, scale, scaleOrientation);

            MlTransform back = new MlTransform();
            back.setTransform(translation, resultRotation, scale, scaleOrientation);
            assertTrue("scale " + s[0] + ", " + s[1] + ", " + s[2], back.equals(t, 1.0e-3f));
        }
    }

    /**
     * Test factoring a matrix into its parts, and that the parts multiply to
     * the matrix again: m = r s r^ u t.
     */
    public void testFactor()
    {
        Random random = new Random(7);
        for (int k = 0; k < 20; k++)
        {
            MlTransform m = randomTransform(random);
            if (m.determinant() < 0.0f)
                continue;
            MlTransform r = new MlTransform();
            MlTransform u = new MlTransform();
            MlTransform proj = new MlTransform();
            MlVector3 s = new MlVector3();
            MlVector3 t = new MlVector3();
            assertTrue(m.factor(r, s, u, t, proj));

            MlTransform scale = new MlTransform();
            scale.setScale(s);
            MlTransform translation = new MlTransform();
            translation.setTranslation(t);
            MlTransform product = MlTransform.mul(
                MlTransform.mul(MlTransform.mul(MlTransform.mul(r, scale), r.transpose()), u), translation);
            assertTrue("product " + k, product.equals(m, 1.0e-3f));
            // The translation part is the last row of the matrix.
            assertEquals(m.m_matrix[3][0], t.m_vector[0], EPSILON);
            assertEquals(m.m_matrix[3][1], t.m_vector[1], EPSILON);
            assertEquals(m.m_matrix[3][2], t.m_vector[2], EPSILON);
        }
    }

    /**
     * Test factoring a singular matrix. It can not be factored.
     */
    public void testFactorOfSingularMatrix()
    {
        MlTransform m = scale(1.0f, 0.0f, 1.0f);
        assertFalse(m.factor(new MlTransform(), new MlVector3(), new MlTransform(),
            new MlVector3(), new MlTransform()));
    }

    /**
     * Test getting the rotation angles, in degrees.
     */
    public void testGetRotation()
    {
        float[] r = new float[3];
        MlTransform.identity().getRotation(r);
        assertEquals(0.0f, r[0], EPSILON);
        assertEquals(0.0f, r[1], EPSILON);
        assertEquals(0.0f, r[2], EPSILON);

        rotationZ(HALF_PI).getRotation(r);
        assertEquals(0.0f, r[0], EPSILON);
        assertEquals(0.0f, r[1], EPSILON);
        assertEquals(90.0f, r[2], EPSILON);

        MlTransform x = new MlTransform();
        new MlRotation().setValue(new MlVector3(1.0f, 0.0f, 0.0f), HALF_PI).getValue(x);
        MlVector3 v = new MlVector3();
        x.getRotation(v);
        assertVec(90.0f, 0.0f, 0.0f, v);
    }

    /**
     * Test that the rotation angles are made positive.
     */
    public void testGetRotationIsPositive()
    {
        float[] r = new float[3];
        rotationZ(-HALF_PI).getRotation(r);
        assertEquals(270.0f, r[2], EPSILON);
    }

    /**
     * Test applying rotation angles, in degrees. The rotation is the same as
     * the rotation that is made from an axis and an angle.
     */
    public void testApplyRotation()
    {
        MlTransform t = MlTransform.identity();
        t.applyRotation(new MlVector3(0.0f, 0.0f, 90.0f));
        assertMatrix(rotationZ(HALF_PI).m_matrix, t);

        MlTransform x = MlTransform.identity();
        x.applyRotation(new float[] { 90.0f, 0.0f, 0.0f });
        MlTransform expected = new MlTransform();
        new MlRotation().setValue(new MlVector3(1.0f, 0.0f, 0.0f), HALF_PI).getValue(expected);
        assertMatrix(expected.m_matrix, x);

        MlTransform y = MlTransform.identity();
        y.applyRotation(new MlVector3(0.0f, 90.0f, 0.0f));
        new MlRotation().setValue(new MlVector3(0.0f, 1.0f, 0.0f), HALF_PI).getValue(expected);
        assertMatrix(expected.m_matrix, y);
    }

    /**
     * Test that rotation angles can be applied and then read back.
     */
    public void testRotationAnglesRoundTrip()
    {
        float[][] angles = { { 10.0f, 20.0f, 30.0f }, { 45.0f, 0.0f, 90.0f }, { 0.0f, 60.0f, 0.0f }, { 120.0f, 30.0f, 200.0f } };
        for (float[] a : angles)
        {
            MlTransform t = MlTransform.identity();
            t.applyRotation(a.clone());
            float[] r = new float[3];
            t.getRotation(r);
            MlTransform back = MlTransform.identity();
            back.applyRotation(r);
            assertTrue("angles " + a[0] + ", " + a[1] + ", " + a[2], back.equals(t, 1.0e-3f));
        }
    }
}
