package org.firstinspires.ftc.teamcode.config.lib;

import com.pedropathing.math.Pose;

/**
 * Represents a circular shooting arc centered at a field target.
 *
 * <p>Projects any robot pose onto the closest valid point along the arc
 * within {@code +/- arcSpanDegrees / 2} of the reference shoot angle,
 * keeping the robot heading oriented so the shooter faces the center.</p>
 */
public class LaunchArc {
    private static final double TWO_PI = 2.0 * Math.PI;

    private final double centerX;
    private final double centerY;
    private final double radius;
    private final double centerAngleRad;

    /**
     * Constructs a LaunchArc from a center coordinate and a reference shooting pose on the circle.
     *
     * @param centerX            X coordinate of the arc center (inches).
     * @param centerY            Y coordinate of the arc center (inches).
     * @param referenceShootPose Reference shooting pose defining both radius and center angle.
     */
    public LaunchArc(double centerX, double centerY, Pose referenceShootPose) {
        this.centerX = centerX;
        this.centerY = centerY;
        double dx = referenceShootPose.x() - centerX;
        double dy = referenceShootPose.y() - centerY;
        this.radius = Math.hypot(dx, dy);
        this.centerAngleRad = Math.atan2(dy, dx);
    }

    /**
     * Returns the closest pose on this arc to {@code currentPose}, clamped within
     * {@code +/- arcSpanDegrees / 2} of the center angle.
     *
     * @param currentPose    Current robot pose.
     * @param arcSpanDegrees Total angular span of the arc in degrees (e.g., 120.0 for +/- 60 deg).
     * @return Closest {@link Pose} on the arc with heading facing the center.
     */
    public Pose closestPoseOnArc(Pose currentPose, double arcSpanDegrees) {
        double halfArcRad = Math.toRadians(arcSpanDegrees / 2.0);
        double theta = Math.atan2(currentPose.y() - centerY, currentPose.x() - centerX);
        double delta = wrapAngle(theta - centerAngleRad);
        double clampedDelta = Math.max(-halfArcRad, Math.min(halfArcRad, delta));
        double targetTheta = normalizePositive(centerAngleRad + clampedDelta);

        return new Pose(
                centerX + radius * Math.cos(targetTheta),
                centerY + radius * Math.sin(targetTheta),
                targetTheta
        );
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public double getRadius() {
        return radius;
    }

    public double getCenterAngleRad() {
        return centerAngleRad;
    }

    private static double wrapAngle(double radians) {
        double wrapped = (radians + Math.PI) % TWO_PI;
        if (wrapped < 0) {
            wrapped += TWO_PI;
        }
        return wrapped - Math.PI;
    }

    private static double normalizePositive(double radians) {
        double normalized = radians % TWO_PI;
        if (normalized < 0) {
            normalized += TWO_PI;
        }
        return normalized;
    }
}
