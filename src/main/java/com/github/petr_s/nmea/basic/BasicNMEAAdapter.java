package com.github.petr_s.nmea.basic;

import java.util.Set;

public class BasicNMEAAdapter implements BasicNMEAHandler {

    @Override
    public void onStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onRMC(long date, long time, double latitude, double longitude, float speed, float direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onGGA(long time, double latitude, double longitude, float altitude, FixQuality quality, int satellites, float hdop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onGSV(int satellites, int index, int prn, float elevation, float azimuth, int snr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onGSA(FixType type, Set<Integer> prns, float pdop, float hdop, float vdop) {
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
    public void onFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
