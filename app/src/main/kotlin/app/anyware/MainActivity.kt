package app.anyware

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import app.anyware.ui.AnyWareTheme
import app.anyware.ui.AppRoot

class MainActivity : ComponentActivity() {

    private val vm: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vpnPermission = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {
                vm.onPermissionResult(it.resultCode == RESULT_OK)
            }
            LaunchedEffect(vm.permissionRequest) { vm.permissionRequest?.let { vpnPermission.launch(it) } }
            BackHandler(enabled = vm.launchSeq != null || vm.screen != Screen.Home) {
                if (vm.launchSeq != null) vm.cancelLaunch() else vm.back()
            }
            AnyWareTheme { AppRoot(vm) }
        }
    }

    override fun dispatchKeyEvent(event: android.view.KeyEvent): Boolean {
        android.util.Log.d("AnyWareKeys", "key ${event.keyCode} ${android.view.KeyEvent.keyCodeToString(event.keyCode)} action=${event.action} repeat=${event.repeatCount}")
        when (event.keyCode) {
            android.view.KeyEvent.KEYCODE_SEARCH, android.view.KeyEvent.KEYCODE_VOICE_ASSIST, android.view.KeyEvent.KEYCODE_ASSIST -> {
                if (event.action == android.view.KeyEvent.ACTION_DOWN && event.repeatCount == 0) vm.onVoiceKey()
                return true
            }
        }
        return super.dispatchKeyEvent(event)
    }

    override fun onPause() {
        super.onPause()
        vm.onActivityPaused()
    }

    override fun onResume() {
        super.onResume()
        vm.refreshInstalled()
        vm.onActivityResumed()
    }
}
