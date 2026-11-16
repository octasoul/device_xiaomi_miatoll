/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.bypass;

import android.graphics.drawable.Icon;
import android.os.SystemProperties;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;

public class BypassTileService extends TileService {

    private static final String TAG = "BypassTileService";
    private static final String PROP_BYPASS = "sys.battery.bypass";

    @Override
    public void onTileAdded() {
        super.onTileAdded();
        updateTile(SystemProperties.getBoolean(PROP_BYPASS, false));
    }

    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTile(SystemProperties.getBoolean(PROP_BYPASS, false));
    }

    @Override
    public void onClick() {
        super.onClick();
        boolean isEnabled = SystemProperties.getBoolean(PROP_BYPASS, false);
        boolean newState = !isEnabled;
        try {
            SystemProperties.set(PROP_BYPASS, newState ? "1" : "0");
        } catch (Exception e) {
            Log.e(TAG, "Failed to set property " + PROP_BYPASS, e);
        }
        updateTile(newState);
    }

    private void updateTile(boolean isEnabled) {
        Tile tile = getQsTile();
        if (tile == null) {
            return;
        }

        tile.setIcon(Icon.createWithResource(this, R.drawable.ic_bypass_charging));
        tile.setLabel(getString(R.string.bypass_charging_tile_title));
        tile.setState(isEnabled ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setSubtitle(getString(isEnabled ? R.string.bypass_charging_active : R.string.bypass_charging_disabled));
        tile.updateTile();
    }
}
