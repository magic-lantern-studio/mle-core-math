/*
 * MlAngleTest.java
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
import com.wizzer.mle.math.MlAngle;

/**
 * This class is a unit test for com.wizzer.mle.math.MlAngle.
 * <p>
 * An angle is measured in turns, so a full circle is 1.
 * </p>
 */
public class MlAngleTest extends TestCase
{
    private static final float EPSILON = 1.0e-5f;

    /**
     * Test the angle constants.
     */
    public void testConstants()
    {
        assertEquals(0.0f, MlAngle.ML_ANGLE_ZERO, 0.0f);
        assertEquals(1.0f, MlAngle.ML_ANGLE_TWO_PI, 0.0f);
        assertEquals(0.5f, MlAngle.ML_ANGLE_PI, 0.0f);
        assertEquals(0.25f, MlAngle.ML_ANGLE_PI_HALF, 0.0f);
        assertEquals(0.125f, MlAngle.ML_ANGLE_PI_FOURTH, 0.0f);
    }

    /**
     * Test converting an angle to degrees.
     */
    public void testAngleToDegrees()
    {
        assertEquals(0.0f, MlAngle.angleToDegrees(MlAngle.ML_ANGLE_ZERO), EPSILON);
        assertEquals(45.0f, MlAngle.angleToDegrees(MlAngle.ML_ANGLE_PI_FOURTH), EPSILON);
        assertEquals(90.0f, MlAngle.angleToDegrees(MlAngle.ML_ANGLE_PI_HALF), EPSILON);
        assertEquals(180.0f, MlAngle.angleToDegrees(MlAngle.ML_ANGLE_PI), EPSILON);
        assertEquals(360.0f, MlAngle.angleToDegrees(MlAngle.ML_ANGLE_TWO_PI), EPSILON);
        assertEquals(-90.0f, MlAngle.angleToDegrees(-0.25f), EPSILON);
    }

    /**
     * Test converting an angle to radians.
     */
    public void testAngleToRadians()
    {
        assertEquals(0.0f, MlAngle.angleToRadians(MlAngle.ML_ANGLE_ZERO), EPSILON);
        assertEquals((float)(Math.PI / 4), MlAngle.angleToRadians(MlAngle.ML_ANGLE_PI_FOURTH), EPSILON);
        assertEquals((float)(Math.PI / 2), MlAngle.angleToRadians(MlAngle.ML_ANGLE_PI_HALF), EPSILON);
        assertEquals((float)Math.PI, MlAngle.angleToRadians(MlAngle.ML_ANGLE_PI), EPSILON);
        assertEquals((float)(2 * Math.PI), MlAngle.angleToRadians(MlAngle.ML_ANGLE_TWO_PI), EPSILON);
    }

    /**
     * Test converting degrees to an angle.
     */
    public void testDegreesToAngle()
    {
        assertEquals(0.0f, MlAngle.degreesToAngle(0.0f), EPSILON);
        assertEquals(0.125f, MlAngle.degreesToAngle(45.0f), EPSILON);
        assertEquals(0.25f, MlAngle.degreesToAngle(90.0f), EPSILON);
        assertEquals(0.5f, MlAngle.degreesToAngle(180.0f), EPSILON);
        assertEquals(1.0f, MlAngle.degreesToAngle(360.0f), EPSILON);
        assertEquals(-0.25f, MlAngle.degreesToAngle(-90.0f), EPSILON);
    }

    /**
     * Test converting radians to an angle.
     */
    public void testRadiansToAngle()
    {
        assertEquals(0.0f, MlAngle.radiansToAngle(0.0f), EPSILON);
        assertEquals(0.125f, MlAngle.radiansToAngle((float)(Math.PI / 4)), EPSILON);
        assertEquals(0.25f, MlAngle.radiansToAngle((float)(Math.PI / 2)), EPSILON);
        assertEquals(0.5f, MlAngle.radiansToAngle((float)Math.PI), EPSILON);
        assertEquals(1.0f, MlAngle.radiansToAngle((float)(2 * Math.PI)), EPSILON);
    }

    /**
     * Test that converting back and forth gives the original value.
     */
    public void testRoundTrips()
    {
        float[] angles = { -1.5f, -0.3f, 0.0f, 0.1f, 0.75f, 2.0f };
        for (float a : angles)
        {
            assertEquals(a, MlAngle.degreesToAngle(MlAngle.angleToDegrees(a)), EPSILON);
            assertEquals(a, MlAngle.radiansToAngle(MlAngle.angleToRadians(a)), EPSILON);
        }
    }

    /**
     * Test that the class can not be instantiated.
     */
    public void testCanNotBeInstantiated()
    {
        Constructor<?>[] constructors = MlAngle.class.getDeclaredConstructors();
        assertTrue(constructors.length > 0);
        for (Constructor<?> c : constructors)
            assertTrue(Modifier.isPrivate(c.getModifiers()));
    }
}
