package org.firstinspires.ftc.teamcode.util.control;

import java.util.function.DoubleSupplier;

// Dynamic Complementary Filter Implementation
public class OdoFilter {
    private final double baseAlpha;
    private final double maxAcceleration;
    private double lastPinpointPos, lastOTOSPos;
    private double position;
    private long lastTime;

    public OdoFilter(double alpha, double position, double maxAccel) {
        this.baseAlpha = alpha;
        this.maxAcceleration = maxAccel;

        this.position = position;
        this.lastPinpointPos = position;
        this.lastOTOSPos = position;

        this.lastTime = System.nanoTime();
    }

    public void setPosition(double position) {
        this.position = position;
        this.lastPinpointPos = position;
        this.lastOTOSPos = position;
    }

    public double run(double nextPinpointPos, double pinpointAccel, double nextOTOSPos) {
        long currentTime = System.nanoTime();

        double dt = (currentTime - lastTime) / (10e9);

        // Changes in position for each sensor
        double delta_pinpoint = nextPinpointPos - lastPinpointPos;
        double delta_otos =     nextOTOSPos - lastOTOSPos;

        // Dynamic Alpha: More acceleration -> Less reliance on pinpoint readings due to wheel slippage
        double alpha = Math.min(baseAlpha, Math.max(0.1, pinpointAccel/maxAcceleration));

        double delta_fused = (alpha * delta_pinpoint) + ((1.0d - alpha) * delta_otos); // Fuse changes in sensor positions

        position += delta_fused; // Add fused change in position

        lastTime = currentTime;

        return position;
    }
}
