package com.example.task2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.task2.ui.theme.Task2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var gallery by remember { mutableStateOf(generateSamplePictures()) }
            var searchText by remember { mutableStateOf("") }
            var isGridLayout by remember { mutableStateOf(false) }
            val context = LocalContext.current
            Task2Theme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TextField(
                            value = searchText,
                            onValueChange = { newText ->
                                searchText = newText
                            },
                            placeholder = { Text(stringResource(R.string.search)) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 50.dp, end = 8.dp, start = 8.dp, bottom = 16.dp)
                            )
                    }
                ) { innerPadding ->
                    val filteredGallery = if (searchText.isBlank()) {
                        gallery
                    } else {
                        gallery.filter { picture ->
                            picture.author.contains(searchText, ignoreCase = true)
                        }
                    }

                    if(isGridLayout){
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3),
                            modifier = Modifier.padding(innerPadding),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(filteredGallery.size){ index ->
                                ShowItem(picture = filteredGallery[index],
                                    onPressed = { pressedItem ->
                                        gallery = gallery.filter { it.id != pressedItem.id }
                                    }
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.padding(innerPadding),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(filteredGallery.size){ index ->
                                ShowItem(picture = filteredGallery[index],
                                    onPressed = { pressedItem ->
                                        gallery = gallery.filter { it.id != pressedItem.id }
                                    }
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 16.dp, bottom = 64.dp),
                        horizontalAlignment = Alignment.End
                    ) {

                        Spacer(Modifier.height(146.dp))

                        Icon(
                            imageVector = if (isGridLayout) {
                                ImageVector.vectorResource(id = R.drawable.list_view)
                            } else {
                                ImageVector.vectorResource(id = R.drawable.module_view)
                            },
                            contentDescription = if (isGridLayout) stringResource(R.string.to_list) else stringResource(R.string.to_grid),
                            modifier = Modifier
                                .size(56.dp)
                                .clickable {
                                    isGridLayout = !isGridLayout
                                },
                            tint = Color.Unspecified
                        )

                        Spacer(Modifier.weight(1f))

                        val errorText = stringResource(R.string.image_exists)
                        Icon(
                            ImageVector.vectorResource(id = R.drawable.add_picture),
                            contentDescription = stringResource(R.string.add_picture),
                            tint = Color.Unspecified,
                            modifier = Modifier
                                .size(56.dp)
                                .clickable {
                                    val newImage = getNewImage()
                                    if (!gallery.any { it.url == newImage.url }) {
                                        gallery = gallery + newImage
                                    } else {
                                        Toast.makeText(
                                            context,
                                            errorText,
                                            Toast.LENGTH_SHORT
                                        ).show() // добавила простое уведомление, если картинка с таким url уже существует
                                    }
                                }
                        )

                        Spacer(Modifier.height(8.dp))

                        Icon(
                            ImageVector.vectorResource(id = R.drawable.delete),
                            contentDescription = stringResource(R.string.clear_gallery),
                            modifier = Modifier
                                .size(56.dp)
                                .clickable {
                                    gallery = emptyList()
                                },
                            tint = Color.Unspecified
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ShowItem(
    picture: Picture,
    onPressed: (Picture) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = { onPressed(picture) }),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GlideImage(
            model = picture.url,
            contentDescription = picture.author,
            contentScale = ContentScale.FillWidth
        ) {
            it.placeholder(R.drawable.default_photo)
                .error(R.drawable.default_photo)
        }

        Text(
            text = picture.author,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}
