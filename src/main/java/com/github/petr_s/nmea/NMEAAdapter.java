package com.github.petr_s.nmea;

import android.location.Location;
import java.util.List;

public class NMEAAdapter implements NMEAHandler {

    @Override
    public void onStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onLocation(Location location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSatellites(List<GpsSatellite> satellites) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onUnrecognized(String sentence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onBadChecksum(int expected, int actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onException(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFinish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
