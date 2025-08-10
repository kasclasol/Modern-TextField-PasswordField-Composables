/**
 * @author Kasey Claramonte Soler - kasclasol@proton.me
 * Date: 10/08/2025
 * @since 1.0.0
 */

package com.kcs.main.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.kcs.main.resources.roundedCornerDp
import org.jetbrains.compose.resources.painterResource
import passwordmanager.composeapp.generated.resources.Res
import passwordmanager.composeapp.generated.resources.eye_off_outline
import passwordmanager.composeapp.generated.resources.eye_outline


/**
 * A styled text field composable with modern aesthetics, customizable features,
 * and optional password visibility toggle.
 *
 * This text field provides a dark background, configurable border (color changes on focus),
 * rounded corners, and placeholder text. It also supports maximum character limits
 * and an option to clear the field when it loses focus and is empty.
 * For username/email usage, it includes an optional eye icon to toggle text visibility.
 *
 * @param value The current text to be displayed in the text field.
 * @param onValueChange Callback that is triggered when the input service updates the text.
 *                      The new text value is provided as a String.
 * @param modifier Optional [Modifier] for this text field.
 * @param width The width of the text field in Dp. Defaults to 350.dp.
 * @param height The height of the text field in Dp. Defaults to 40.dp.
 * @param fontSize The font size for the text within the field in Sp. Defaults to 18.sp.
 * @param maxChars The maximum number of characters allowed in the text field. Defaults to 30.
 * @param roundedCorners Whether the text field should have rounded corners. Defaults to true.
 * @param clearWhenEmpty If true, the text field will be cleared when it loses focus
 *                       and its content is blank. Defaults to true.
 * @param passwordVisibilityButton If true, an icon button is displayed to toggle
 *                                 the visibility of the text (for password fields).
 *                                 Defaults to true. Note: This also sets the keyboard type
 *                                 to [KeyboardType.Password] and applies visual transformation.
 * @param placeholderText Text to be displayed when the text field is empty and not focused.
 *                        Defaults to an empty string (no placeholder).
 */
@Composable
fun ModernTextField(
    value: String,
    width: Int = 350,
    height: Int = 40,
    fontSize: Int = 18,
    maxChars: Int = 30,
    roundedCorners: Boolean = true,
    clearWhenEmpty: Boolean = true,
    passwordVisibilityButton: Boolean = true,
    placeholderText: String = "",
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val borderColor = if (isFocused) Color.Yellow else Color.White
    val borderWidth = if (isFocused) 1.5.dp else 1.dp

    val backgroundColor = Color.DarkGray
    val textFieldBorderShape =
        if (roundedCorners) RoundedCornerShape(roundedCornerDp) else RectangleShape

    var passwordVisibility by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .background(color = backgroundColor, shape = textFieldBorderShape)
            .border(width = borderWidth, color = borderColor, shape = textFieldBorderShape)
            .clip(textFieldBorderShape)
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .width(width.dp)
            .height(height.dp),
        contentAlignment = Alignment.Center
    ) {
        BasicTextField(
            value = value,
            onValueChange = { newValue ->
                if (newValue.length <= maxChars) {
                    onValueChange(newValue)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { currentFocusState ->
                    if (clearWhenEmpty) {
                        if (!currentFocusState.isFocused) {
                            if (value.isBlank()) {
                                onValueChange("")
                            }
                        }
                    }
                },
            textStyle = TextStyle(
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = fontSize.sp,
                fontFamily = FontFamily.Monospace
            ),
            cursorBrush = SolidColor(Color.White),
            interactionSource = interactionSource,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (passwordVisibility) PasswordVisualTransformation() else VisualTransformation.None,
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    innerTextField()
                }
            }
        )

        // Interaction source for the IconButton
        val iconButtonInteractionSource = remember { MutableInteractionSource() }
        val isIconButtonFocused by iconButtonInteractionSource.collectIsFocusedAsState()

        // Conditionally display the toggle button
        if (passwordVisibilityButton) {
            IconButton(
                onClick = { passwordVisibility = !passwordVisibility },
                modifier = Modifier.size((height - 10).dp).align(Alignment.CenterEnd),
                interactionSource = iconButtonInteractionSource
            ) {
                val iconTint = if (isIconButtonFocused) Color.Yellow else Color.White

                Icon(
                    painter = painterResource(if (passwordVisibility) Res.drawable.eye_off_outline else Res.drawable.eye_outline),
                    contentDescription = if (passwordVisibility) "Hide password" else "Show password",
                    tint = iconTint
                )
            }
        }

        // Placeholder text
        if (value.isEmpty() && !isFocused && placeholderText.isNotEmpty()) {
            Text(
                text = placeholderText,
                style = TextStyle(
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    fontSize = fontSize.sp,
                    fontFamily = FontFamily.Monospace
                ),
            )
        }
    }
}


/**
 * A styled password field composable with modern aesthetics, customizable features,
 * and an optional password visibility toggle.
 *
 * This field is specifically designed for password input, providing a dark background,
 * configurable border (color changes on focus), rounded corners, and placeholder text.
 * It supports maximum character limits and an option to clear the field when it loses
 * focus and is empty. The keyboard is set to [KeyboardType.Password] and text is
 * visually masked by default.
 *
 * @param value The current password text to be displayed/managed by the field.
 * @param onValueChange Callback that is triggered when the input service updates the text.
 *                      The new text value is provided as a String.
 * @param modifier Optional [Modifier] for this password field.
 * @param width The width of the password field in Dp. Defaults to 350.dp.
 * @param height The height of the password field in Dp. Defaults to 40.dp.
 * @param fontSize The font size for the text within the field in Sp. Defaults to 18.sp.
 * @param maxChars The maximum number of characters allowed in the password field. Defaults to 30.
 * @param roundedCorners Whether the password field should have rounded corners. Defaults to true.
 * @param clearWhenEmpty If true, the password field will be cleared when it loses focus
 *                       and its content is blank. Defaults to true.
 * @param passwordVisibilityButton If true, an icon button is displayed to toggle
 *                                 the visibility of the password text. Defaults to true.
 * @param placeholderText Text to be displayed when the password field is empty and not focused.
 *                        Defaults to an empty string (no placeholder).
 */
@Composable
fun ModernPasswordField(
    value: String,
    width: Int = 350,
    height: Int = 40,
    fontSize: Int = 18,
    maxChars: Int = 30,
    roundedCorners: Boolean = true,
    clearWhenEmpty: Boolean = true,
    passwordVisibilityButton: Boolean = true,
    placeholderText: String = "",
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val borderColor = if (isFocused) Color.Yellow else Color.White
    val borderWidth = if (isFocused) 1.5.dp else 1.dp

    val backgroundColor = Color.DarkGray
    val textFieldBorderShape =
        if (roundedCorners) RoundedCornerShape(roundedCornerDp) else RectangleShape

    var passwordVisibility by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .background(color = backgroundColor, shape = textFieldBorderShape)
            .border(width = borderWidth, color = borderColor, shape = textFieldBorderShape)
            .clip(textFieldBorderShape)
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .width(width.dp)
            .height(height.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
        ) {
            BasicTextField(
                value = value,
                onValueChange = { newValue ->
                    if (newValue.length <= maxChars) {
                        onValueChange(newValue)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { currentFocusState ->
                        if (clearWhenEmpty) {
                            if (!currentFocusState.isFocused) {
                                if (value.isBlank()) {
                                    onValueChange("")
                                }
                            }
                        }
                    },
                textStyle = TextStyle(
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontSize = fontSize.sp,
                    fontFamily = FontFamily.Monospace
                ),
                cursorBrush = SolidColor(Color.White),
                interactionSource = interactionSource,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = if (!passwordVisibility) PasswordVisualTransformation() else VisualTransformation.None,
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        innerTextField()
                    }
                }
            )
        }

        // Interaction source for the IconButton
        val iconButtonInteractionSource = remember { MutableInteractionSource() }
        val isIconButtonFocused by iconButtonInteractionSource.collectIsFocusedAsState()

        // Conditionally display the toggle button
        if (passwordVisibilityButton) {
            IconButton(
                onClick = { passwordVisibility = !passwordVisibility },
                modifier = Modifier
                    .size((height - 10).dp)
                    .align(Alignment.CenterEnd),
                interactionSource = iconButtonInteractionSource
            ) {
                val iconTint = if (isIconButtonFocused) Color.Yellow else Color.White

                Icon(
                    painter = painterResource(if (passwordVisibility) Res.drawable.eye_outline else Res.drawable.eye_off_outline),
                    contentDescription = if (passwordVisibility) "Hide password" else "Show password",
                    tint = iconTint
                )
            }
        }

        // Placeholder text
        if (value.isEmpty() && !isFocused && placeholderText.isNotEmpty()) {
            Text(
                text = placeholderText,
                style = TextStyle(
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    fontSize = fontSize.sp,
                    fontFamily = FontFamily.Monospace
                ),
            )
        }
    }
}