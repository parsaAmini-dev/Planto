package ir.androidir.todoapp.domain.permission.model

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import ir.androidir.todoapp.utils.ext.errorLog

class ChineseManufacturerPermission {
    operator fun invoke(context: Context) =
        try {
            val intent = Intent()
            val manufacturer = Build.MANUFACTURER
            when {
                manufacturer.equals("xiaomi", ignoreCase = true) -> {
                    intent.setComponent(
                        ComponentName(
                            "com.miui.securitycenter",
                            "com.miui.permcenter.autostart.AutoStartManagementActivity"
                        )
                    )
                }

                manufacturer.equals("oppo", ignoreCase = true) -> {
                    intent.setComponent(
                        ComponentName(
                            "com.coloros.safecenter",
                            "com.coloros.safecenter.permission.startup.StartupAppListActivity"
                        )
                    )
                }

                manufacturer.equals("vivo", ignoreCase = true) -> {
                    intent.setComponent(
                        ComponentName(
                            "com.vivo.permissionmanager",
                            "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"
                        )
                    )
                }

                manufacturer.equals("huawei", ignoreCase = true) -> {
                    intent.setComponent(
                        ComponentName(
                            "com.huawei.systemmanager",
                            "com.huawei.systemmanager.optimize.process.ProtectActivity"
                        )
                    )
                }
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            errorLog(e)
        }
}