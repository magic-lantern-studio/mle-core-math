/*
 * MlScalarTest.java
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
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

// Import JUnit classes.
import junit.framework.TestCase;

// Import Magic Lantern math classes.
import com.wizzer.mle.math.MlScalar;

/**
 * This class is a unit test for com.wizzer.mle.math.MlScalar.
 */
public class MlScalarTest extends TestCase
{
    private static final float EPSILON = 1.0e-6f;

    /**
     * Test the simple scalar constants.
     */
    public void testBasicConstants()
    {
        assertEquals(0.0f, MlScalar.ML_SCALAR_ZERO, 0.0f);
        assertEquals(0.5f, MlScalar.ML_SCALAR_HALF, 0.0f);
        assertEquals(1.0f, MlScalar.ML_SCALAR_ONE, 0.0f);
        assertEquals(2.0f, MlScalar.ML_SCALAR_TWO, 0.0f);
    }

    /**
     * Test the values of the constants that are based on pi.
     */
    public void testPiConstants()
    {
        assertEquals((float)Math.PI, MlScalar.ML_SCALAR_PI, EPSILON);
        assertEquals((float)(Math.PI / 2), MlScalar.ML_SCALAR_PI_HALF, EPSILON);
        assertEquals((float)(Math.PI / 4), MlScalar.ML_SCALAR_PI_FOURTH, EPSILON);
        assertEquals((float)(2 * Math.PI), MlScalar.ML_SCALAR_TWO_PI, EPSILON);
    }

    /**
     * Test the relationships between the constants that are based on pi.
     */
    public void testPiRelationships()
    {
        assertEquals(MlScalar.ML_SCALAR_PI, 2 * MlScalar.ML_SCALAR_PI_HALF, EPSILON);
        assertEquals(MlScalar.ML_SCALAR_PI_HALF, 2 * MlScalar.ML_SCALAR_PI_FOURTH, EPSILON);
        assertEquals(MlScalar.ML_SCALAR_TWO_PI, 2 * MlScalar.ML_SCALAR_PI, EPSILON);
    }

    /**
     * Test the epsilon and maximum values.
     */
    public void testEpsilonAndMax()
    {
        assertTrue(MlScalar.ML_SCALAR_EPSILON > 0.0f);
        assertTrue(MlScalar.ML_SCALAR_EPSILON < 1.0e-3f);
        assertTrue(MlScalar.ML_SCALAR_MAX > 1.0e30f);
        assertTrue(MlScalar.ML_SCALAR_MAX < Float.MAX_VALUE);
    }

    /**
     * Test that the class can not be instantiated.
     */
    public void testCanNotBeInstantiated()
    {
        Constructor<?>[] constructors = MlScalar.class.getDeclaredConstructors();
        assertTrue(constructors.length > 0);
        for (Constructor<?> c : constructors)
            assertTrue(Modifier.isPrivate(c.getModifiers()));
    }
}
