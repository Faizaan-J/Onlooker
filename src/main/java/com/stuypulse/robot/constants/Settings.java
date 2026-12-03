/************************ PROJECT PHIL ************************/
/* Copyright (c) 2024 StuyPulse Robotics. All rights reserved.*/
/* This work is licensed under the terms of the MIT license.  */
/**************************************************************/

package com.stuypulse.robot.constants;

import edu.wpi.first.math.util.Units;

/*-
 * File containing tunable settings for every subsystem on the robot.
 *
 * We use DogLog's tunables in order to have tunable
 * values that we can edit on Shuffleboard.
 */
public interface Settings {
    public interface Swerve {
        public final double MODULE_VELOCITY_DEADBAND_M_PER_S = 0.1;
        public final double ROTATIONAL_DEADBAND_RAD_PER_S = 0.1;
        public interface Constraints {
            public final double MAX_VELOCITY_M_PER_S = 4.16;
            public final double MAX_VELOCITY_SOTM_M_PER_S = 1.75;
            public final double MAX_VELOCITY_FOTM_M_PER_S = 4.16;

            public final double MAX_ANGULAR_VEL_RAD_PER_S = Units.degreesToRadians(300.0);
            public final double MAX_ANGULAR_VEL_SOTM_RAD_PER_S = Units.degreesToRadians(75.0);
            public final double MAX_ANGULAR_VEL_FOTM_RAD_PER_S = Units.degreesToRadians(150.0);

            public final double MAX_ACCEL_M_PER_S_SQUARED = 15.0;
            public final double MAX_ACCEL_M_PER_S_SQUARED_SOTM = 4.0;
            public final double MAX_ACCEL_M_PER_S_SQUARED_FOTM = 15.0;
            public final double MAX_ANGULAR_ACCEL_RAD_PER_S_SQUARED = Units.degreesToRadians(900.0);
        }
    }
}
