@file:OptIn(ExperimentalMaterialApi::class, ExperimentalFoundationApi::class)

package com.coderkube.composeuicomponents

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.coderkube.composeuicomponents.theme.contentPadding
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.coderkube.composeuicomponents.androidviews.AndroidViews
import com.coderkube.composeuicomponents.animation.AnimationActivity
import com.coderkube.composeuicomponents.appbar.TopAppBarActivity
import com.coderkube.composeuicomponents.bottomnav.BottomNavigationActivity
import com.coderkube.composeuicomponents.button.ButtonActivity
import com.coderkube.composeuicomponents.canvas.CanvasActivity
import com.coderkube.composeuicomponents.checkbox.CheckBoxActivity
import com.coderkube.composeuicomponents.constraintlayout.ConstraintLayoutActivity
import com.coderkube.composeuicomponents.datepicker.DatePickerActivity
import com.coderkube.composeuicomponents.demosamples.SampleUIActivity
import com.coderkube.composeuicomponents.dialog.DialogActivity
import com.coderkube.composeuicomponents.dropdownmenu.DropDownMenuActivity
import com.coderkube.composeuicomponents.floatingactionbutton.FloatingActionButtonActivity
import com.coderkube.composeuicomponents.imagepicker.ImagePickerActivity
import com.coderkube.composeuicomponents.list.LazyListActivity
import com.coderkube.composeuicomponents.magnifierview.MagnifierViewActivity
import com.coderkube.composeuicomponents.maps.GoogleMapsActivity
import com.coderkube.composeuicomponents.model.Component
import com.coderkube.composeuicomponents.navigationdrawer.NavigationDrawerTypesActivity
import com.coderkube.composeuicomponents.parallaxeffect.ParallaxEffectActivity
import com.coderkube.composeuicomponents.pulltorefresh.PullToRefreshActivity
import com.coderkube.composeuicomponents.radiobutton.RadioButtonActivity
import com.coderkube.composeuicomponents.slider.SliderActivity
import com.coderkube.composeuicomponents.snackbar.SnackBarActivity
import com.coderkube.composeuicomponents.swipetodelete.SwipeToDeleteListActivity
import com.coderkube.composeuicomponents.switch.SwitchActivity
import com.coderkube.composeuicomponents.tabarlayout.TabBarLayoutActivity
import com.coderkube.composeuicomponents.textfield.TextFieldActivity
import com.coderkube.composeuicomponents.textstyle.SimpleTextActivity
import com.coderkube.composeuicomponents.theme.AppThemeState
import com.coderkube.composeuicomponents.theme.BaseView
import com.coderkube.composeuicomponents.theme.SystemUiController
import com.coderkube.composeuicomponents.theme.ThemeActivity
import com.coderkube.composeuicomponents.timepicker.TimePickerActivity
import com.coderkube.composeuicomponents.viewpager.ViewPagerActivity
import com.coderkube.composeuicomponents.xmls.ComposeInXmlViews
import com.coderkube.composeuicomponents.zoomview.ZoomViewActivity
import okhttp3.internal.platform.PlatformRegistry.applicationContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold() {
                Column(modifier = Modifier.padding(contentPadding(it))) {
                    val systemUiController = remember { SystemUiController(window) }
                    val appTheme = remember { mutableStateOf(AppThemeState()) }
                    BaseView(appTheme.value, systemUiController) {
                        MainScreen()
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun MainScreen() {
    Column(Modifier.background(MaterialTheme.colors.background)) {
        TopAppBar(
            title = {
                androidx.compose.material.Text(
                    text = "ComposeCookBook",
                    color = Color.White
                )
            },
        )
        LazyColumn {
            items(getComponents()) {
                ButtonComponent(it.componentName, it.className)
            }
        }
    }
}

@Composable
fun ButtonComponent(buttonText: String, className: Class<*>) {
    val context = LocalContext.current
    OutlinedButton(
        onClick = {
            context.startActivity(Intent(applicationContext, className))
        },
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = MaterialTheme.colors.primary.copy(
                0.04f
            )
        ),
        border = BorderStroke(2.dp, MaterialTheme.colors.primary.copy(0.5f)),
    ) {
        androidx.compose.material.Text(
            modifier = Modifier
                .padding(8.dp),
            text = buttonText,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colors.primary
        )
    }
}

@OptIn(ExperimentalComposeUiApi::class)
private fun getComponents() = listOf(
    Component("Android Views (Xml in Compose View)", AndroidViews::class.java),
    Component("Animation", AnimationActivity::class.java),
    Component("App Bar", TopAppBarActivity::class.java),
    Component("Bottom Navigation", BottomNavigationActivity::class.java),
    Component("Button", ButtonActivity::class.java),
    Component("Canvas", CanvasActivity::class.java),
    Component("Checkbox", CheckBoxActivity::class.java),
    Component("Constraint Layout", ConstraintLayoutActivity::class.java),
    Component("Compose In Xml Views", ComposeInXmlViews::class.java),
    Component("DatePicker", DatePickerActivity::class.java),
    Component("Dialog", DialogActivity::class.java),
    Component("Dropdown menu", DropDownMenuActivity::class.java),
    Component("Floating Action Buttons", FloatingActionButtonActivity::class.java),
    Component("Google Maps", GoogleMapsActivity::class.java),
    Component("ImagePicker", ImagePickerActivity::class.java),
    Component("List", LazyListActivity::class.java),
    Component("Navigation Drawer", NavigationDrawerTypesActivity::class.java),
    Component("MagnifierView", MagnifierViewActivity::class.java),
    Component("Parallax effect", ParallaxEffectActivity::class.java),
    Component("Pull To Refresh", PullToRefreshActivity::class.java),
    Component("Radio Button", RadioButtonActivity::class.java),
    Component("Sample UI", SampleUIActivity::class.java),
    Component("Slider", SliderActivity::class.java),
    Component("Snackbar", SnackBarActivity::class.java),
    Component("Swipe To Delete", SwipeToDeleteListActivity::class.java),
    Component("Switch", SwitchActivity::class.java),
    Component("Tab Bar", TabBarLayoutActivity::class.java),
    Component("Text", SimpleTextActivity::class.java),
    Component("TextField", TextFieldActivity::class.java),
    Component("Theme", ThemeActivity::class.java),
    Component("TimePicker", TimePickerActivity::class.java),
    Component("ZoomView", ZoomViewActivity::class.java),
    Component("View Pager", ViewPagerActivity::class.java)
)