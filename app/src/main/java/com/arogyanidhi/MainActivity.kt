package com.arogyanidhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.arogyanidhi.presentation.navigation.ArogyaNidhiNavGraph
import com.arogyanidhi.presentation.theme.ArogyaNidhiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as ArogyaNidhiApp).container
        setContent {
            ArogyaNidhiTheme {
                ArogyaNidhiNavGraph(container = container)
            }
        }
    }
}
