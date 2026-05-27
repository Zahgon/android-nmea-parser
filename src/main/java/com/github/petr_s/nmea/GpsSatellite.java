package com.github.petr_s.nmea;

public class GpsSatellite {

    boolean mHasEphemeris;

    boolean mHasAlmanac;

    boolean mUsedInFix;

    int mPrn;

    float mSnr;

    float mElevation;

    float mAzimuth;

    public GpsSatellite(int prn) {
        mPrn = prn;
    }

    public void setHasEphemeris(boolean hasEphemeris) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasAlmanac(boolean hasAlmanac) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUsedInFix(boolean usedInFix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the PRN (pseudo-random number) for the satellite.
     *
     * @return PRN number
     */
    public int getPrn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the signal to noise ratio for the satellite.
     *
     * @return the signal to noise ratio
     */
    public float getSnr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSnr(float snr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the elevation of the satellite in degrees.
     * The elevation can vary between 0 and 90.
     *
     * @return the elevation in degrees
     */
    public float getElevation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setElevation(float elevation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the azimuth of the satellite in degrees.
     * The azimuth can vary between 0 and 360.
     *
     * @return the azimuth in degrees
     */
    public float getAzimuth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAzimuth(float azimuth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the GPS engine has ephemeris data for the satellite.
     *
     * @return true if the satellite has ephemeris data
     */
    public boolean hasEphemeris() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the GPS engine has almanac data for the satellite.
     *
     * @return true if the satellite has almanac data
     */
    public boolean hasAlmanac() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the satellite was used by the GPS engine when
     * calculating the most recent GPS fix.
     *
     * @return true if the satellite was used to compute the most recent fix.
     */
    public boolean usedInFix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
