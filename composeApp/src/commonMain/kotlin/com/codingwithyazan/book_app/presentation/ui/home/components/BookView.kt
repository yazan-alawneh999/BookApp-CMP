    package com.codingwithyazan.book_app.presentation.ui.home.components

    import androidx.compose.foundation.clickable
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.IntrinsicSize
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.Spacer
    import androidx.compose.foundation.layout.fillMaxHeight
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.heightIn
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.size
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.Text
    import androidx.compose.material3.minimumInteractiveComponentSize
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.draw.clip
    import androidx.compose.ui.layout.ContentScale
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextOverflow
    import androidx.compose.ui.unit.dp
    import com.codingwithyazan.book_app.domain.database.entities.BookEntity
    import com.skydoves.landscapist.ImageOptions
    import com.skydoves.landscapist.coil3.CoilImage

    @Composable
    fun BookView(
        book: BookEntity ,
        onClick: () -> Unit,
    ) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .padding(8.dp)
            .minimumInteractiveComponentSize()
            .clickable(onClick = onClick)
            ,
            verticalAlignment = Alignment.Top,
    //        horizontalArrangement = Arrangement.spacedBy(8.dp),

        ){
            CoilImage(
                imageModel = { book.image },
                modifier = Modifier
                    .size( 100.dp)
                    .clip(RoundedCornerShape(12.dp)),
                imageOptions = ImageOptions().copy(
                    contentScale = ContentScale.Crop,
                    contentDescription = null,

                )

            )
            Spacer(
                modifier = Modifier.size(8.dp)
            )
            Column(
                modifier = Modifier.fillMaxWidth()
                    .heightIn(max = 100.dp)
                    .weight(1f)
                   ,
                verticalArrangement = Arrangement.spacedBy(2.dp),
                horizontalAlignment = Alignment.Start,

            ) {
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = book.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines =5 , overflow = TextOverflow.Ellipsis,
                )
            }
        }

    }