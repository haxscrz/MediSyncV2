package com.medisync.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

object PermissionHelper {
    
    val REQUIRED_PERMISSIONS = arrayOf(
        Manifest.permission.INTERNET,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.CAMERA,
        Manifest.permission.POST_NOTIFICATIONS
    )

    fun hasPermission(context: Context, permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun hasAllPermissions(context: Context): Boolean {
        return REQUIRED_PERMISSIONS.all { hasPermission(context, it) }
    }

    fun getMissingPermissions(context: Context): Array<String> {
        return REQUIRED_PERMISSIONS.filter { !hasPermission(context, it) }.toTypedArray()
    }

    fun getPermissionDescription(permission: String): String {
        return when (permission) {
            Manifest.permission.INTERNET -> "Internet access to fetch data"
            Manifest.permission.CAMERA -> "Camera access for QR code scanning"
            Manifest.permission.ACCESS_FINE_LOCATION -> "Location access for pharmacy finder"
            Manifest.permission.ACCESS_COARSE_LOCATION -> "Coarse location access"
            Manifest.permission.POST_NOTIFICATIONS -> "Notifications for medicine reminders"
            else -> "Required permission"
        }
    }
}
