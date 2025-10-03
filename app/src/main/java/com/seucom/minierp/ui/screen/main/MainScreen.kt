package com.seucom.minierp.ui.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.seucom.minierp.R
import com.seucom.minierp.core.domain.model.MenuModel
import com.seucom.minierp.ui.components.itemlist.MenuListItem
import com.seucom.minierp.ui.navigation.HilangBarangList
import com.seucom.minierp.ui.theme.MiniERPTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    val listMenu = listOf(
        MenuModel(
            id = 1,
            title = stringResource(id = R.string.goods_lost)
        ),
        MenuModel(
            id = 2,
            title = stringResource(id = R.string.coming_soon)
        ),
        MenuModel(
            id = 3,
            title = stringResource(id = R.string.coming_soon)
        ),
        MenuModel(
            id = 4,
            title = stringResource(id = R.string.coming_soon)
        ),
        MenuModel(
            id = 5,
            title = stringResource(id = R.string.coming_soon)
        ),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) }
            )
        }
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(listMenu, key = { it.id }) { menu ->
                MenuListItem(
                    menu = menu,
                    onClicked = {
                        if (menu.id == 1) {
                            navController.navigate(HilangBarangList.route)
                        }
                    }
                )
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun MainScreenPreview() {
    MiniERPTheme {
        // Preview does not support navigation, so pass a dummy controller
        MainScreen(navController = androidx.navigation.compose.rememberNavController())
    }
}