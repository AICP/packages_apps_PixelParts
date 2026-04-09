/*
 * Copyright (C) 2023-2024 The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.aicp.pixelparts;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.aicp.pixelparts.autohbm.AutoHbmActivity;
import com.aicp.pixelparts.autohbm.AutoHbmFragment;
import com.aicp.pixelparts.autohbm.AutoHbmTileService;
import com.aicp.pixelparts.pixeltorch.PixelTorchActivity;
import com.aicp.pixelparts.pixeltorch.PixelTorchFragment;
import com.aicp.pixelparts.pixeltorch.PixelTorchButtonService;
import com.aicp.pixelparts.pixeltorch.PixelTorchTileService;
import com.aicp.pixelparts.saturation.SaturationFragment;
import com.aicp.pixelparts.utils.ComponentUtils;
import com.aicp.pixelparts.utils.FileUtils;

public class Startup extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        final String action = intent.getAction();

        // Auto hbm
        AutoHbmFragment.toggleAutoHbmService(context);

        ComponentUtils.toggleComponent(
                context,
                AutoHbmActivity.class,
                AutoHbmFragment.isHbmSupported(context)
        );

        ComponentUtils.toggleComponent(
                context,
                AutoHbmTileService.class,
                AutoHbmFragment.isHbmSupported(context)
        );

        // PixelTorch
        ComponentUtils.toggleComponent(
                context,
                PixelTorchActivity.class,
                PixelTorchFragment.hasTorch(context)
        );

        ComponentUtils.toggleComponent(
                context,
                PixelTorchButtonService.class,
                PixelTorchFragment.hasTorch(context)
        );

        ComponentUtils.toggleComponent(
                context,
                PixelTorchTileService.class,
                PixelTorchFragment.hasTorch(context)
        );

        // Saturation
        SaturationFragment saturationFragment = new SaturationFragment();
        saturationFragment.restoreSaturationSetting(context);
    }
}
