package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi(
    onLaporClick: () -> Unit,
    onDetailClick: () -> Unit,
    onBatalClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            onClick = onLaporClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buat Laporan")
        }

        OutlinedButton(
            onClick = onDetailClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lihat Detail")
        }

        TextButton(
            onClick = onBatalClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Batal")
        }
    }
}