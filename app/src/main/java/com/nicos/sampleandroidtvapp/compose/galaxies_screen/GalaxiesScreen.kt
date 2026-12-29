package com.nicos.sampleandroidtvapp.compose.galaxies_screen

import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Card
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import coil.size.Scale
import com.nicos.sampleandroidtvapp.R
import com.nicos.sampleandroidtvapp.compose.generic_compose_views.CustomToolbar
import com.nicos.sampleandroidtvapp.compose.generic_compose_views.ShowDialog
import com.nicos.sampleandroidtvapp.compose.generic_compose_views.StartDefaultLoader
import com.nicos.sampleandroidtvapp.data.galaxies_inner_list_data_model.GalaxiesInnerListDataModel
import com.nicos.sampleandroidtvapp.utils.extensions.getProgressDrawable
import com.nicos.sampleandroidtvapp.utils.screen_routes.Screens.GALAXY_DETAILS_SCREEN
import kotlinx.coroutines.Dispatchers

@Composable
internal fun GalaxiesScreen(navController: NavController) {
    val snackBarHostState = remember { SnackbarHostState() }
    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        contentColor = Color.Black,
        topBar = {
            CustomToolbar(R.string.list_of_galaxies)
        },
        content = { paddingValue ->
            ListOfGalaxies(navController = navController, paddingValues = paddingValue)
        })
}

@Composable
private fun ListOfGalaxies(
    navController: NavController,
    paddingValues: PaddingValues,
    galaxiesViewModel: GalaxiesViewModel = hiltViewModel()
) {
    val isLoading = galaxiesViewModel.loading.observeAsState(initial = false).value
    if (isLoading) StartDefaultLoader()
    val error = galaxiesViewModel.error.observeAsState(initial = "").value
    if (error != null && error.isNotEmpty()) ShowDialog(
        title = stringResource(id = R.string.error),
        message = error
    )
    val context = LocalContext.current
    val galaxiesDataModelList =
        galaxiesViewModel.galaxiesDataModelStateFlow.collectAsState(initial = mutableListOf()).value
    var isSelectIndexes by rememberSaveable { mutableStateOf(Pair(0, 0)) }
    val focusRequesters = remember { mutableMapOf<Pair<Int, Int>, FocusRequester>() }
    LazyColumn(modifier = Modifier.padding(paddingValues)) {
        itemsIndexed(galaxiesDataModelList) { indexColumn, it ->
            RowItemList(
                galaxiesInnerListDataModelList = it.galaxiesInnerListDataModelList,
                indexColumn = indexColumn,
                isSelectIndexes = isSelectIndexes,
                focusRequesters = focusRequesters,
                selectedItemListener = { selectedGalaxyDataValue ->
                    Toast.makeText(
                        context,
                        selectedGalaxyDataValue.galaxiesModel.name.toString(),
                        Toast.LENGTH_SHORT
                    ).show()
                    navController.navigate(GALAXY_DETAILS_SCREEN + "/${selectedGalaxyDataValue.galaxiesModel.id}")
                }, focusListener = { column, row ->
                    isSelectIndexes = Pair(column, row)
                })
        }
    }
}

@Composable
fun RowItemList(
    galaxiesInnerListDataModelList: MutableList<GalaxiesInnerListDataModel>,
    indexColumn: Int,
    isSelectIndexes: Pair<Int, Int>,
    focusRequesters: MutableMap<Pair<Int, Int>, FocusRequester>,
    focusListener: (Int, Int) -> Unit,
    selectedItemListener: (GalaxiesInnerListDataModel) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        itemsIndexed(galaxiesInnerListDataModelList) { index, galaxiesInnerListDataModel ->
            GalaxyItemCard(
                galaxiesInnerListDataModel = galaxiesInnerListDataModel,
                indexRow = index,
                indexColumn = indexColumn,
                isSelectIndexes = isSelectIndexes,
                focusRequesters = focusRequesters,
                focusListener = focusListener,
                selectedItemListener = selectedItemListener
            )
        }
    }
}

@Composable
fun GalaxyItemCard(
    galaxiesInnerListDataModel: GalaxiesInnerListDataModel,
    indexColumn: Int,
    indexRow: Int,
    isSelectIndexes: Pair<Int, Int>,
    focusRequesters: MutableMap<Pair<Int, Int>, FocusRequester>,
    focusListener: (Int, Int) -> Unit,
    selectedItemListener: (GalaxiesInnerListDataModel) -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    focusRequesters[Pair(indexColumn, indexRow)] = focusRequester
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .height(325.dp)
            .width(325.dp)
            .padding(top = 20.dp)
            .focusRequester(focusRequester)
            .onFocusChanged {
                if (it.hasFocus) focusListener(indexColumn, indexRow)

            }
            .focusable()
            .selectable(isSelected(isSelectIndexes, indexColumn, indexRow)) {
                selectedItemListener(galaxiesInnerListDataModel)
            }
            .border(
                if (isSelected(isSelectIndexes, indexColumn, indexRow)) 7.dp else 0.dp,
                if (isSelected(
                        isSelectIndexes,
                        indexColumn,
                        indexRow
                    )
                ) Color.White else Color.Transparent,
                shape = RoundedCornerShape(7.dp)
            )
    ) {
        Box(
            contentAlignment = Alignment.BottomCenter,
            modifier = Modifier
                .wrapContentWidth()
                .fillMaxHeight()
        ) {
            AsyncImage(
                model = ImageRequest.Builder(context = context).apply {
                    data(galaxiesInnerListDataModel.galaxiesModel.image)
                    scale(Scale.FIT)
                    placeholder(getProgressDrawable(context))
                    error(R.drawable.ic_baseline_image_24)
                    fallback(R.drawable.ic_baseline_image_24)
                    memoryCachePolicy(CachePolicy.ENABLED)
                    dispatcher(Dispatchers.Default)
                }.build(),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 50.dp)
            ) {
                Text(
                    galaxiesInnerListDataModel.galaxiesModel.name.toString(),
                    style = TextStyle(
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = Color.Green,
                )
                Text(
                    galaxiesInnerListDataModel.galaxiesModel.type.toString(),
                    style = TextStyle(
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = Color.Green,
                )
            }
        }
    }
    LaunchedEffect(Unit) {
        focusRequesters[isSelectIndexes]?.requestFocus()
    }
}

fun isSelected(isSelectIndex: Pair<Int, Int>, indexColumn: Int, indexRow: Int) =
    isSelectIndex.first == indexColumn && isSelectIndex.second == indexRow