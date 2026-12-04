package com.example.service

import android.app.admin.DeviceAdminReceiver

/**
 * Receiver used only when GameShield is provisioned as the device owner.
 * Enabling this receiver alone does not grant device-owner privileges.
 */
class GameShieldDeviceAdminReceiver : DeviceAdminReceiver()
