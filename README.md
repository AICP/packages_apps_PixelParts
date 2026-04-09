![example](https://raw.githubusercontent.com/AICP/packages_apps_PixelParts/w16.2/readme_resources/PixelParts.png)

## Current features

| Category | Feature | Description | QS Tile | Required kernel changes |
| --- | --- | --- | --- | --- |
| **Display** | `Automatic high brightness mode (HBM)` | Enable peak luminance based on sunlight | Yes | N/A |
|  | `Saturation` | Control the saturation level of the display | Yes | N/A |
| **Leds** | `Pixel torch` | Adjust the brightness of the PixelParts flashlight QS-Tile | PixelParts Flashlight QS | N/A |

## Including PixelParts

- Clone this repository to packages/apps/PixelParts directory in your AOSP build tree:

```
croot && git clone https://github.com/AICP/packages_apps_PixelParts packages/apps/PixelParts
```

- Include the app during compilation by adding the following to device-*.mk:

[Commit 1/1 (device tree)](https://github.com/AICP/device_google_shusky/commit/d877d61232101669e435695ead18454fa318b8b9)

```
# PixelParts app
PRODUCT_PACKAGES += \
    PixelParts

# PixelParts init rc
PRODUCT_PACKAGES += \
    init.pixelparts.rc

# PixelParts sepolicy
BOARD_SEPOLICY_DIRS += packages/apps/PixelParts/sepolicy
```

## Testing changes

- When testing new changes, it is much faster to compile the application standalone and update it manually rather than running a full AOSP build. Please note that some changes may require you to chmod 0666 sysfs nodes and set selinux to permissive. When compiling a full AOSP build, this is not needed assuming the init cmds and sepolicies have been properly configured.

Lunch your device and run the following cmd:

```
m PixelParts
```
- This also assumes you are already running an AOSP build including PixelParts as a priv-app in /system_ext.

## Credits

| Work                                                        | Author                                                                      |
| ----------------------------------------------------------- | --------------------------------------------------------------------------- |
| CustomSeekBar preference                                    | [Neobuddy89](https://forum.xda-developers.com/m/neobuddy89.3795148/)        |
| Original AutoHBMService                                     | [Hikari no Tenshi](https://forum.xda-developers.com/m/hikari-no-tenshi.4337348/) & [maxwen](https://forum.xda-developers.com/m/maxwen.4683552/) |
