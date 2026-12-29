package com.ezstats.snapshot;

import com.github.blade.hvac.api.ClimateUnitView;
import com.google.gson.JsonObject;

/**
 * What EZvac API 1.15 (EZVac-NEXT) added to the views: ovens. Kept in a class of its own for the same reason as
 * {@link Api113}: {@link DeviceJson} only touches it when the running EZvac has these methods and types.
 */
final class Api115 {
    private Api115() {}

    /** An oven's food and door. Its inside and setpoint are the unit's own {@code insideF} and {@code setpoint}. */
    static void unit(JsonObject out, ClimateUnitView view) {
        view.oven().ifPresent(oven -> {
            JsonObject o = new JsonObject();
            o.addProperty("baking", oven.baking());
            if (Double.isFinite(oven.progress())) o.addProperty("progress", oven.progress());
            o.addProperty("doorOpen", oven.doorOpen());
            out.add("oven", o);
        });
    }
}
