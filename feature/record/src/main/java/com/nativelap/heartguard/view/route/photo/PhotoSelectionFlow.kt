package com.nativelap.heartguard.view.route.photo

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.nativelap.heartguard.core.component.camera.PhotoCameraCaptureResult
import com.nativelap.heartguard.core.component.camera.rememberPhotoCameraCapture
import com.nativelap.heartguard.core.util.deleteCaptureFile
import com.nativelap.heartguard.core.util.releasePhoto
import com.nativelap.heartguard.domain.record.model.MAX_RECORD_PHOTO_COUNT
import com.nativelap.heartguard.feature.record.R
import com.nativelap.heartguard.view.component.photo.PhotoSourceBottomSheet
import com.nativelap.heartguard.designsystem.R as DesignSystemR

/** 사진 유형별 ViewModel 목록에 앨범 사진을 추가하고 카메라 화면 진입을 제공한다. */
@Composable
internal fun PhotoSelectionFlow(
    captureOwnerKey: String,
    selectedPhotoUris: List<Uri>,
    onPhotoAdded: (Uri) -> Boolean,
    onRemovePhoto: (Uri) -> Unit,
    onClearPhotos: () -> Unit,
    content: @Composable (
        selectedPhotoUris: List<Uri>,
        isSavingCapture: Boolean,
        isCaptureSaving: () -> Boolean,
        onAddPhotoClick: () -> Unit,
        onRemovePhoto: (Uri) -> Unit,
        onClearPhotos: () -> Unit,
    ) -> Unit,
) {
    val context = LocalContext.current
    var isSourceSheetVisible by rememberSaveable {
        mutableStateOf(false)
    }
    var errorMessageResourceId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    fun closePhotoSourceSheet() {
        // 닫을 때 지워야 다음 열기에 이전 실패 문구가 남지 않는다. 카메라 요청 실패 경로에서는 시트를 닫은 뒤 메시지와 시트를 다시 설정한다.
        isSourceSheetVisible = false
        errorMessageResourceId = null
    }

    val photoCapture =
        rememberPhotoCameraCapture(
            captureOwnerKey = captureOwnerKey,
            isSourceSheetVisible = isSourceSheetVisible,
            onCaptureResult = { captureResult ->
                when (captureResult) {
                    PhotoCameraCaptureResult.Cancelled -> {
                        Unit
                    }

                    PhotoCameraCaptureResult.EmptyCapture -> {
                        errorMessageResourceId = DesignSystemR.string.photo_camera_capture_failed
                        isSourceSheetVisible = true
                    }

                    PhotoCameraCaptureResult.LaunchFailed -> {
                        errorMessageResourceId = R.string.photo_camera_unavailable
                        isSourceSheetVisible = true
                    }

                    is PhotoCameraCaptureResult.Captured -> {
                        val captureUri = captureResult.captureUri
                        if (selectedPhotoUris.size < MAX_RECORD_PHOTO_COUNT &&
                            captureUri !in selectedPhotoUris &&
                            onPhotoAdded(captureUri)
                        ) {
                            errorMessageResourceId = null
                        } else {
                            deleteCaptureFile(context, captureUri)
                            errorMessageResourceId = R.string.photo_camera_limit_reached
                            isSourceSheetVisible = true
                        }
                    }
                }
            },
        )

    val pickPhotoLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia(),
        ) { selectedUri ->
            if (selectedUri != null &&
                selectedPhotoUris.size < MAX_RECORD_PHOTO_COUNT &&
                selectedUri !in selectedPhotoUris
            ) {
                try {
                    context.contentResolver.takePersistableUriPermission(
                        selectedUri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION,
                    )
                } catch (_: SecurityException) {
                    // 일부 Photo Picker 제공자는 앱 프로세스 수명 동안만 읽기 권한을 제공한다.
                }

                if (!onPhotoAdded(selectedUri)) {
                    releasePhoto(context, selectedUri)
                }
            }
        }

    content(
        selectedPhotoUris,
        photoCapture.isSavingCapture,
        { photoCapture.isSavingCapture },
        {
            if (!photoCapture.hasPendingCapture && selectedPhotoUris.size < MAX_RECORD_PHOTO_COUNT) {
                isSourceSheetVisible = true
            }
        },
        { uri ->
            if (!photoCapture.isSavingCapture) {
                onRemovePhoto(uri)
            }
        },
        {
            if (!photoCapture.isSavingCapture) {
                onClearPhotos()
            }
        },
    )

    if (isSourceSheetVisible) {
        PhotoSourceBottomSheet(
            onDismissRequest = { closePhotoSourceSheet() },
            onCameraClick = {
                if (photoCapture.hasPendingCapture) {
                    return@PhotoSourceBottomSheet
                }

                closePhotoSourceSheet()
                if (!photoCapture.requestCapture()) {
                    errorMessageResourceId = R.string.photo_camera_file_unavailable
                    isSourceSheetVisible = true
                }
            },
            onGalleryClick = {
                closePhotoSourceSheet()
                pickPhotoLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                )
            },
            errorMessage = errorMessageResourceId?.let { stringResource(it) },
        )
    }
}
