/*
 * Copyright (C) 2026 The PenguinOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.systemui.qs.composefragment

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import com.android.systemui.qs.shared.style.glassBlurRegion

@Composable
fun Modifier.cosGlass(shape: Shape, active: Boolean = false): Modifier =
    clip(shape)
        .glassBlurRegion(
            shape,
            material = (if (active) 2 else 1) + if (isSystemInDarkTheme()) 0 else 2,
        )
