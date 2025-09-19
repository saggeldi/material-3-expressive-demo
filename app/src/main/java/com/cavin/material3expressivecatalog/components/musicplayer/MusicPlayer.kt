package com.cavin.material3expressivecatalog.components.musicplayer

import android.media.MediaPlayer
import android.os.Build.VERSION.SDK_INT
import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Coffee
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Work
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onFirstVisible
import androidx.compose.ui.layout.onVisibilityChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.decode.BitmapFactoryDecoder
import coil3.gif.AnimatedImageDecoder
import coil3.gif.GifDecoder
import com.cavin.material3expressivecatalog.R
import com.cavin.material3expressivecatalog.ui.theme.Material3ExpressiveCatalogTheme


data class Song(
    val id: Int,
    val title: String,
    val name: String,
    val genre: String,
    val author: String,
    val image: Int,
    val originalMusic: Int,
    val turkmenTitle: String,
    val turkmenName: String,
    val turkmenGenre: String,
    val turkmenAuthor: String,
    val turkmenImage: Int,
    val turkmenMusic: Int
)

@Composable
fun MusicPlayer(song: Song, mediaPlayer: MediaPlayer?) {
    val context = LocalContext.current
    val options = listOf("Orginal", "Turkmen")
    val unCheckedIcons =
        listOf(Icons.Outlined.MusicNote, Icons.Outlined.Translate)
    val checkedIcons = listOf(Icons.Filled.MusicNote, Icons.Filled.Translate)
    var selectedIndex by remember { mutableIntStateOf(0) }
    
    var isPlaying by remember { mutableStateOf(false) }
    var currentPosition by remember { mutableLongStateOf(0L) }
    var duration by remember { mutableLongStateOf(0L) }
    var progress by remember { mutableFloatStateOf(0.5f) }
    

    
    LaunchedEffect(selectedIndex) {
        val currentPos = if (mediaPlayer?.isPlaying == true) {
            mediaPlayer.currentPosition.toLong()
        } else {
            currentPosition
        }
        
        mediaPlayer?.stop()
        mediaPlayer?.reset()
        
        val musicResource = if (selectedIndex == 0) song.originalMusic else song.turkmenMusic
        val uri = android.net.Uri.parse("android.resource://${context.packageName}/$musicResource")
        mediaPlayer?.setDataSource(context, uri)
        mediaPlayer?.prepare()
        
        duration = mediaPlayer?.duration?.toLong()?:0L
        
        if (currentPos > 0 && currentPos < duration) {
            mediaPlayer?.seekTo(currentPos.toInt())
            currentPosition = currentPos
        }
        
        if (isPlaying) {
            mediaPlayer?.start()
        }
    }
    
    LaunchedEffect(mediaPlayer, isPlaying) {
        while (isPlaying && mediaPlayer?.isPlaying == true) {
            currentPosition = mediaPlayer.currentPosition.toLong()
            progress = if (duration > 0) currentPosition.toFloat() / duration else 0f
            delay(1000)
        }
    }
    
    DisposableEffect(mediaPlayer) {
        onDispose {
            mediaPlayer?.release()
        }
    }
    
    val togglePlayPause = {
        if (isPlaying) {
            mediaPlayer?.pause()
            isPlaying = false
        } else {
            mediaPlayer?.start()
            isPlaying = true
        }
    }
    
    val currentTitle = if (selectedIndex == 0) song.title else song.turkmenTitle
    val currentName = if (selectedIndex == 0) song.name else song.turkmenName
    val currentGenre = if (selectedIndex == 0) song.genre else song.turkmenGenre
    val currentImage = if (selectedIndex == 0) song.image else song.turkmenImage
    Box(
        Modifier
            .fillMaxSize()
            .background(
                color = Color.Black
            )
    ) {
        val imageLoader = ImageLoader.Builder(context)
            .components {
                if (SDK_INT >= 28) {
                    add(AnimatedImageDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            }
            .build()
        AsyncImage(
            model = currentImage,
            imageLoader = imageLoader,
            contentDescription = "image",
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .drawWithCache {
                    val gradient = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black),
                        startY = size.height / 3,
                        endY = size.height
                    )
                    onDrawWithContent {
                        drawContent()
                        drawRect(gradient, blendMode = BlendMode.Multiply)
                    }
                },
            contentScale = ContentScale.Crop
        )

        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            ),
            navigationIcon = {
                IconButton( // TODO show new shapes and IconButtons
                    onClick = {

                    },
                    shape = MaterialShapes.Square.toShape()
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "back",
                        tint = Color.White
                    )
                }
            },
            title = {
                Text(
                    currentName,
                    color = Color.White,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            actions = {
                IconButton(
                    onClick = {

                    }
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.PlaylistAdd,
                        contentDescription = "add playlist",
                        tint = Color.White
                    )
                }
            }
        )




        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
                .padding(12.dp)
        ) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
            ) {

                val modifiers = listOf(
                    Modifier.weight(1f),
                    Modifier.weight(1f),
                )


                options.forEachIndexed { index, label ->
                    ToggleButton(
                        checked = selectedIndex == index,
                        onCheckedChange = { selectedIndex = index },
                        modifier = modifiers[index].semantics { role = Role.RadioButton },
                        shapes =
                            when (index) {
                                0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                            },
                    ) {
                        Icon(
                            if (selectedIndex == index) checkedIcons[index] else unCheckedIcons[index],
                            contentDescription = "Localized description",
                        )
                        Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                        Text(label)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        currentTitle,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            letterSpacing = .99.sp,
                            fontSize = 30.sp
                        ),
                        color = Color.White
                    )
                    Text(
                        currentGenre,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = 14.sp,
                        ),
                        color = Color.White
                    )
                }

                OutlinedIconButton(
                    onClick = {

                    },
                    border = BorderStroke(
                        width = 1.dp,
                        color = Color.White
                    ),
                    shapes = IconButtonDefaults.shapes(),
                    colors = IconButtonDefaults.outlinedIconButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        Icons.Default.FavoriteBorder,
                        contentDescription = "favorite"
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            LinearWavyProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                progress = {
                    progress
                }
            )

            Spacer(Modifier.height(22.dp))

            ButtonGroup(
                overflowIndicator = { menuState ->
                    FilledIconButton(
                        onClick = {
                            if (menuState.isExpanded) {
                                menuState.dismiss()
                            } else {
                                menuState.show()
                            }
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Localized description",
                        )
                    }
                },
                Modifier.fillMaxWidth(),
                expandedRatio = 0.65f,
                content = {
                    customItem(
                        buttonGroupContent = {
                            FilledIconButton(
                                modifier = Modifier
                                    .fillMaxHeight(0.7f)
                                    .weight(60f),
                                onClick = togglePlayPause,
                                shapes = IconButtonDefaults.shapes(),
                                colors = IconButtonDefaults.filledTonalIconButtonColors()
                            ) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = if (isPlaying) "Pause" else "Play",
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        },
                        menuContent = {}
                    )

                    customItem(
                        buttonGroupContent = {
                            FilledIconButton(
                                modifier = Modifier
                                    .fillMaxHeight(0.69f)
                                    .weight(20f),
                                onClick = {

                                },
                                shapes = IconButtonDefaults.shapes(),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SkipPrevious,
                                    contentDescription = "Localized description",
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        },
                        menuContent = {}
                    )

                    customItem(
                        buttonGroupContent = {
                            FilledIconButton(
                                modifier = Modifier
                                    .fillMaxHeight(0.69f)
                                    .weight(20f),
                                onClick = {

                                },
                                shapes = IconButtonDefaults.shapes(),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SkipNext,
                                    contentDescription = "Localized description",
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        },
                        menuContent = {}
                    )

                })
        }


    }
}

val songs = listOf<Song>(
    Song(
        id = 1,
        title = "Calm down",
        name = "Rema and Selena Gomez",
        genre = "Pop",
        author = "Rema and Selena Gomez",
        image = R.drawable.calmdown,
        originalMusic = R.raw.calm_down,
        turkmenTitle = "Dam Dam",
        turkmenName = "Ahmet Dam Dam",
        turkmenGenre = "Toy aydymlary",
        turkmenAuthor = "Ahmet",
        turkmenImage = R.drawable.damdam,
        turkmenMusic = R.raw.damdam
    ),
    Song(
        id = 2,
        title = "Calm down 2",
        name = "Rema and Selena Gomez",
        genre = "Pop",
        author = "Rema and Selena Gomez",
        image = R.drawable.calmdown,
        originalMusic = R.raw.calm_down,
        turkmenTitle = "Dam Dam 2",
        turkmenName = "Ahmet Dam Dam",
        turkmenGenre = "Toy aydymlary",
        turkmenAuthor = "Ahmet",
        turkmenImage = R.drawable.three,
        turkmenMusic = R.raw.damdam
    ),
    Song(
        id = 1,
        title = "Calm down",
        name = "Rema and Selena Gomez",
        genre = "Pop",
        author = "Rema and Selena Gomez",
        image = R.drawable.calmdown,
        originalMusic = R.raw.calm_down,
        turkmenTitle = "Dam Dam",
        turkmenName = "Ahmet Dam Dam",
        turkmenGenre = "Toy aydymlary",
        turkmenAuthor = "Ahmet",
        turkmenImage = R.drawable.three,
        turkmenMusic = R.raw.damdam
    ),
    Song(
        id = 2,
        title = "Calm down 2",
        name = "Rema and Selena Gomez",
        genre = "Pop",
        author = "Rema and Selena Gomez",
        image = R.drawable.calmdown,
        originalMusic = R.raw.calm_down,
        turkmenTitle = "Dam Dam 2",
        turkmenName = "Ahmet Dam Dam",
        turkmenGenre = "Toy aydymlary",
        turkmenAuthor = "Ahmet",
        turkmenImage = R.drawable.three,
        turkmenMusic = R.raw.damdam
    )
)

@Composable
fun MusicItemCard(
    song: Song,
    isVisible: Boolean,
    isMostVisible: Boolean,
    onVisibilityChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    
    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                add(AnimatedImageDecoder.Factory())
                add(GifDecoder.Factory())
            }
            .build()
    }
    
    val staticImageLoader = remember {
        ImageLoader.Builder(context)
        .components {
            add(BitmapFactoryDecoder.Factory())
        }.build()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(vertical = 8.dp)
            .onVisibilityChanged(
                minDurationMs = 500,
                minFractionVisible = 0.6f,
                callback = onVisibilityChanged
            )
            .onFirstVisible(
                minDurationMs = 600,
                minFractionVisible = 0.6f,
                callback = {
                    sendToServerSongIsRead(song)
                }
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
                .background(Color.Black, RoundedCornerShape(12.dp))
        ) {
            AsyncImage(
                model = song.image,
                imageLoader = if (isVisible && isMostVisible) imageLoader else staticImageLoader,
                contentDescription = song.title,
                modifier = Modifier
                    .fillMaxSize()
                    .drawWithCache {
                        val gradient = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                            startY = size.height * 0.6f,
                            endY = size.height
                        )
                        onDrawWithContent {
                            drawContent()
                            drawRect(gradient)
                        }
                    },
                contentScale = ContentScale.Crop
            )
            
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = song.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = song.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledIconButton(
                            onClick = { },
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = if (isMostVisible) MaterialTheme.colorScheme.primary 
                                               else Color.White.copy(alpha = 0.2f)
                            ),
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                if (isMostVisible) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = if (isMostVisible) "Playing" else "Play",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Text(
                            text = song.genre,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.7f),
                            modifier = Modifier
                                .background(
                                    Color.White.copy(alpha = 0.1f),
                                    RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    
                    IconButton(
                        onClick = { }
                    ) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = "Like",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(1.dp).background(Color.Gray.copy(alpha = 0.2f)))
    }
}

fun sendToServerSongIsRead(song: Song) {
    Log.d("Song is visible", song.title)
}

@Composable
fun MusicList() {
    val visibleItems = remember { mutableStateOf(setOf<Int>()) }
    val mostVisibleItem = remember { mutableIntStateOf(-1) }

    Scaffold(
        contentWindowInsets = WindowInsets.navigationBars,
        containerColor = Color.Black
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .consumeWindowInsets(paddingValues)
                .imePadding()
                .fillMaxSize()
                .background(Color.Black),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(songs.size) { index ->
                val song = songs[index]
                MusicItemCard(
                    song = song,
                    isVisible = visibleItems.value.contains(song.id),
                    isMostVisible = mostVisibleItem.intValue == song.id,
                    onVisibilityChanged = { visible ->
                        visibleItems.value = if (visible) {
                            visibleItems.value + song.id
                        } else {
                            visibleItems.value - song.id
                        }

                        // Determine most visible item (first visible item becomes most visible)
                        if (visible && mostVisibleItem.intValue == -1) {
                            mostVisibleItem.intValue = song.id
                        } else if (!visible && mostVisibleItem.intValue == song.id) {
                            // If current most visible item becomes not visible,
                            // pick the first remaining visible item
                            mostVisibleItem.intValue = visibleItems.value.firstOrNull() ?: -1
                        }
                    }
                )
            }
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun MusicPlayerPreview() {
    Material3ExpressiveCatalogTheme {
        MusicPlayer(songs.first().copy(
            image = R.drawable.demo
        ), null)
    }
}

@Preview(showSystemUi = true)
@Composable
fun MusicListPreview() {
    Material3ExpressiveCatalogTheme {
        MusicList()
    }
}