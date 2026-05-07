package com.example.lemonadeiljavolinskis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonadeiljavolinskis.ui.theme.LemonadeIljaVolinskisTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeIljaVolinskisTheme {
                LemonApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonApp() {
    var currentStep by remember { mutableIntStateOf(1) }
    var squeezeLeft by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    org.w3c.dom.Text(
                        text = stringResource(R.string.lemonade_text)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
            when (currentStep) {
                1 -> {
                    LemonTextImage(
                        textResourceId = R.string.lemon_select,
                        imageResourceId = R.drawable.lemon_tree,
                        contentDescriptionResourceId = R.string.lemon_tree_content_description,
                        onImageClick = {
                            currentStep = 2
                            squeezeLeft = (2..5).random()
                        },
                        modifier = Modifier
                    )
                }

                2 -> {
                    LemonTextImage(
                        textResourceId = R.string.lemon_squeeze_text,
                        imageResourceId = R.drawable.lemon_squeeze,
                        contentDescriptionResourceId = R.string.lemon_content_description,
                        onImageClick = {
                            if (squeezeLeft <= 0) {
                                currentStep = 3
                            }
                            squeezeLeft--
                        },
                        modifier = Modifier
                    )
                }

                3 -> {
                    LemonTextImage(
                        textResourceId = R.string.lemon_drink_text,
                        imageResourceId = R.drawable.lemon_drink,
                        contentDescriptionResourceId = R.string.lemon_drink_content_description,
                        onImageClick = {
                            currentStep = 4
                        },
                        modifier = Modifier
                    )
                }

                4 -> {
                    LemonTextImage(
                        textResourceId = R.string.lemon_empty_glass_text,
                        imageResourceId = R.drawable.lemon_restart,
                        contentDescriptionResourceId = R.string.lemon_empty_glass_content_description,
                        onImageClick = {
                            currentStep = 1
                        },
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun LemonTextImage(
    textResourceId: Int,
    imageResourceId: Int,
    contentDescriptionResourceId: Int,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ){
        Spacer(modifier = modifier.height(32.dp))
        Image(
            painter = painterResource(imageResourceId),
            contentDescription = stringResource(contentDescriptionResourceId),
            modifier = modifier
                .wrapContentSize()
                .clickable(onClick = onImageClick)
                .clip(RoundedCornerShape(10.dp))
        )
        Text(text = stringResource(textResourceId))
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    LemonadeIljaVolinskisTheme {
        LemonApp()
    }
}