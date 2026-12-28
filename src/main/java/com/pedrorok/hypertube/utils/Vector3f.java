package com.pedrorok.hypertube.utils;

import net.minecraft.util.Mth;

/**
 * Small stand-in for the parts of {@code org.joml.Vector3f} the tube renderers use. JOML only ships
 * with Minecraft since 1.19.3, and the vector in {@code com.mojang.math} has no chainable operations.
 */
public class Vector3f {

    public float x;
    public float y;
    public float z;

    public Vector3f() {
    }

    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3f(Vector3f other) {
        this(other.x, other.y, other.z);
    }

    public Vector3f set(Vector3f other) {
        x = other.x;
        y = other.y;
        z = other.z;
        return this;
    }

    public Vector3f sub(Vector3f other) {
        x -= other.x;
        y -= other.y;
        z -= other.z;
        return this;
    }

    public Vector3f mul(float scalar) {
        x *= scalar;
        y *= scalar;
        z *= scalar;
        return this;
    }

    public Vector3f negate() {
        return mul(-1);
    }

    public Vector3f normalize() {
        return mul(1 / Mth.sqrt(dot(this)));
    }

    public float dot(Vector3f other) {
        return x * other.x + y * other.y + z * other.z;
    }

    /**
     * Stores the cross product of this vector and {@code other} in {@code dest}.
     */
    public Vector3f cross(Vector3f other, Vector3f dest) {
        float cx = y * other.z - z * other.y;
        float cy = z * other.x - x * other.z;
        float cz = x * other.y - y * other.x;
        dest.x = cx;
        dest.y = cy;
        dest.z = cz;
        return dest;
    }
}
