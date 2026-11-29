; jpackage org.allbinary.game.input
; jclass ABKeyEventWrapper extends Object
; jfield ABKeyEventWrapper VK_ENTER VK_BACK_SPACE VK_TAB VK_CANCEL VK_CLEAR VK_SHIFT VK_CONTROL VK_ALT VK_PAUSE VK_CAPS_LOCK VK_ESCAPE VK_SPACE VK_PAGE_UP VK_PAGE_DOWN VK_END VK_HOME VK_LEFT VK_UP VK_RIGHT VK_DOWN VK_COMMA VK_MINUS VK_PERIOD VK_SLASH VK_0 VK_1 VK_2 VK_3 VK_4 VK_5 VK_6 VK_7 VK_8 VK_9 VK_SEMICOLON VK_EQUALS VK_A VK_B VK_C VK_D VK_E VK_F VK_G VK_H VK_I VK_J VK_K VK_L VK_M VK_N VK_O VK_P VK_Q VK_R VK_S VK_T VK_U VK_V VK_W VK_X VK_Y VK_Z VK_OPEN_BRACKET VK_BACK_SLASH VK_CLOSE_BRACKET VK_NUMPAD0 VK_NUMPAD1 VK_NUMPAD2 VK_NUMPAD3 VK_NUMPAD4 VK_NUMPAD5 VK_NUMPAD6 VK_NUMPAD7 VK_NUMPAD8 VK_NUMPAD9 VK_MULTIPLY VK_ADD VK_SEPARATER VK_SEPARATOR VK_SUBTRACT VK_DECIMAL VK_DIVIDE VK_DELETE VK_NUM_LOCK VK_SCROLL_LOCK VK_F1 VK_F2 VK_F3 VK_F4 VK_F5 VK_F6 VK_F7 VK_F8 VK_F9 VK_F10 VK_F11 VK_F12 VK_F13 VK_F14 VK_F15 VK_F16 VK_F17 VK_F18 VK_F19 VK_F20 VK_F21 VK_F22 VK_F23 VK_F24 VK_PRINTSCREEN VK_INSERT VK_HELP VK_META VK_BACK_QUOTE VK_QUOTE VK_KP_UP VK_KP_DOWN VK_KP_LEFT VK_KP_RIGHT VK_DEAD_GRAVE VK_DEAD_ACUTE VK_DEAD_CIRCUMFLEX VK_DEAD_TILDE VK_DEAD_MACRON VK_DEAD_BREVE VK_DEAD_ABOVEDOT VK_DEAD_DIAERESIS VK_DEAD_ABOVERING VK_DEAD_DOUBLEACUTE VK_DEAD_CARON VK_DEAD_CEDILLA VK_DEAD_OGONEK VK_DEAD_IOTA VK_DEAD_VOICED_SOUND VK_DEAD_SEMIVOICED_SOUND VK_AMPERSAND VK_ASTERISK VK_QUOTEDBL VK_LESS VK_GREATER VK_BRACELEFT VK_BRACERIGHT VK_AT VK_COLON VK_CIRCUMFLEX VK_DOLLAR VK_EURO_SIGN VK_EXCLAMATION_MARK VK_INVERTED_EXCLAMATION_MARK VK_LEFT_PARENTHESIS VK_NUMBER_SIGN VK_PLUS VK_RIGHT_PARENTHESIS VK_UNDERSCORE VK_WINDOWS VK_CONTEXT_MENU VK_FINAL VK_CONVERT VK_NONCONVERT VK_ACCEPT VK_MODECHANGE VK_KANA VK_KANJI VK_ALPHANUMERIC VK_KATAKANA VK_HIRAGANA VK_FULL_WIDTH VK_HALF_WIDTH VK_ROMAN_CHARACTERS VK_ALL_CANDIDATES VK_PREVIOUS_CANDIDATE VK_CODE_INPUT VK_JAPANESE_KATAKANA VK_JAPANESE_HIRAGANA VK_JAPANESE_ROMAN VK_KANA_LOCK VK_INPUT_METHOD_ON_OFF VK_CUT VK_COPY VK_PASTE VK_UNDO VK_AGAIN VK_FIND VK_PROPS VK_STOP VK_COMPOSE VK_ALT_GRAPH VK_BEGIN VK_UNDEFINED
Global ABKeyEventWrapper__sinit% = 0
Global ABKeyEventWrapper__sv_instance% = 0
Function ABKeyEventWrapper__sget_instance%()
    ABKeyEventWrapper__clinit()
    Return ABKeyEventWrapper__sv_instance
    Return 0
End Function
Function ABKeyEventWrapper__sset_instance%(v%)
    ABKeyEventWrapper__clinit()
    ABKeyEventWrapper__sv_instance = v
    Return v
    Return 0
End Function
Function ABKeyEventWrapper__clinit%()
    If (ABKeyEventWrapper__sinit <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__sinit = 1
    Object__clinit()
    ABKeyEventWrapper__sv_instance = ABKeyEventWrapper__new_0()
    Return 0
    Return 0
End Function
Function ABKeyEventWrapper__initFields%(this%)
    ABKeyEventWrapper__uset_VK_ENTER(this, AwtKeyEvent__sget_VK_ENTER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_BACK_SPACE(this, AwtKeyEvent__sget_VK_BACK_SPACE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_TAB(this, AwtKeyEvent__sget_VK_TAB())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CANCEL(this, AwtKeyEvent__sget_VK_CANCEL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CLEAR(this, AwtKeyEvent__sget_VK_CLEAR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SHIFT(this, AwtKeyEvent__sget_VK_SHIFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CONTROL(this, AwtKeyEvent__sget_VK_CONTROL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ALT(this, AwtKeyEvent__sget_VK_ALT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PAUSE(this, AwtKeyEvent__sget_VK_PAUSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CAPS_LOCK(this, AwtKeyEvent__sget_VK_CAPS_LOCK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ESCAPE(this, AwtKeyEvent__sget_VK_ESCAPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SPACE(this, AwtKeyEvent__sget_VK_SPACE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PAGE_UP(this, AwtKeyEvent__sget_VK_PAGE_UP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PAGE_DOWN(this, AwtKeyEvent__sget_VK_PAGE_DOWN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_END(this, AwtKeyEvent__sget_VK_END())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_HOME(this, AwtKeyEvent__sget_VK_HOME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_LEFT(this, AwtKeyEvent__sget_VK_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_UP(this, AwtKeyEvent__sget_VK_UP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_RIGHT(this, AwtKeyEvent__sget_VK_RIGHT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DOWN(this, AwtKeyEvent__sget_VK_DOWN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_COMMA(this, AwtKeyEvent__sget_VK_COMMA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_MINUS(this, AwtKeyEvent__sget_VK_MINUS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PERIOD(this, AwtKeyEvent__sget_VK_PERIOD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SLASH(this, AwtKeyEvent__sget_VK_SLASH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_0(this, AwtKeyEvent__sget_VK_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_1(this, AwtKeyEvent__sget_VK_1())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_2(this, AwtKeyEvent__sget_VK_2())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_3(this, AwtKeyEvent__sget_VK_3())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_4(this, AwtKeyEvent__sget_VK_4())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_5(this, AwtKeyEvent__sget_VK_5())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_6(this, AwtKeyEvent__sget_VK_6())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_7(this, AwtKeyEvent__sget_VK_7())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_8(this, AwtKeyEvent__sget_VK_8())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_9(this, AwtKeyEvent__sget_VK_9())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SEMICOLON(this, AwtKeyEvent__sget_VK_SEMICOLON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_EQUALS(this, AwtKeyEvent__sget_VK_EQUALS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_A(this, AwtKeyEvent__sget_VK_A())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_B(this, AwtKeyEvent__sget_VK_B())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_C(this, AwtKeyEvent__sget_VK_C())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_D(this, AwtKeyEvent__sget_VK_D())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_E(this, AwtKeyEvent__sget_VK_E())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F(this, AwtKeyEvent__sget_VK_F())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_G(this, AwtKeyEvent__sget_VK_G())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_H(this, AwtKeyEvent__sget_VK_H())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_I(this, AwtKeyEvent__sget_VK_I())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_J(this, AwtKeyEvent__sget_VK_J())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_K(this, AwtKeyEvent__sget_VK_K())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_L(this, AwtKeyEvent__sget_VK_L())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_M(this, AwtKeyEvent__sget_VK_M())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_N(this, AwtKeyEvent__sget_VK_N())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_O(this, AwtKeyEvent__sget_VK_O())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_P(this, AwtKeyEvent__sget_VK_P())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_Q(this, AwtKeyEvent__sget_VK_Q())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_R(this, AwtKeyEvent__sget_VK_R())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_S(this, AwtKeyEvent__sget_VK_S())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_T(this, AwtKeyEvent__sget_VK_T())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_U(this, AwtKeyEvent__sget_VK_U())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_V(this, AwtKeyEvent__sget_VK_V())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_W(this, AwtKeyEvent__sget_VK_W())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_X(this, AwtKeyEvent__sget_VK_X())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_Y(this, AwtKeyEvent__sget_VK_Y())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_Z(this, AwtKeyEvent__sget_VK_Z())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_OPEN_BRACKET(this, AwtKeyEvent__sget_VK_OPEN_BRACKET())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_BACK_SLASH(this, AwtKeyEvent__sget_VK_BACK_SLASH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CLOSE_BRACKET(this, AwtKeyEvent__sget_VK_CLOSE_BRACKET())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD0(this, AwtKeyEvent__sget_VK_NUMPAD0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD1(this, AwtKeyEvent__sget_VK_NUMPAD1())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD2(this, AwtKeyEvent__sget_VK_NUMPAD2())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD3(this, AwtKeyEvent__sget_VK_NUMPAD3())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD4(this, AwtKeyEvent__sget_VK_NUMPAD4())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD5(this, AwtKeyEvent__sget_VK_NUMPAD5())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD6(this, AwtKeyEvent__sget_VK_NUMPAD6())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD7(this, AwtKeyEvent__sget_VK_NUMPAD7())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD8(this, AwtKeyEvent__sget_VK_NUMPAD8())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMPAD9(this, AwtKeyEvent__sget_VK_NUMPAD9())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_MULTIPLY(this, AwtKeyEvent__sget_VK_MULTIPLY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ADD(this, AwtKeyEvent__sget_VK_ADD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SEPARATER(this, AwtKeyEvent__sget_VK_SEPARATER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SEPARATOR(this, AwtKeyEvent__sget_VK_SEPARATOR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SUBTRACT(this, AwtKeyEvent__sget_VK_SUBTRACT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DECIMAL(this, AwtKeyEvent__sget_VK_DECIMAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DIVIDE(this, AwtKeyEvent__sget_VK_DIVIDE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DELETE(this, AwtKeyEvent__sget_VK_DELETE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUM_LOCK(this, AwtKeyEvent__sget_VK_NUM_LOCK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_SCROLL_LOCK(this, AwtKeyEvent__sget_VK_SCROLL_LOCK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F1(this, AwtKeyEvent__sget_VK_F1())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F2(this, AwtKeyEvent__sget_VK_F2())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F3(this, AwtKeyEvent__sget_VK_F3())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F4(this, AwtKeyEvent__sget_VK_F4())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F5(this, AwtKeyEvent__sget_VK_F5())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F6(this, AwtKeyEvent__sget_VK_F6())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F7(this, AwtKeyEvent__sget_VK_F7())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F8(this, AwtKeyEvent__sget_VK_F8())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F9(this, AwtKeyEvent__sget_VK_F9())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F10(this, AwtKeyEvent__sget_VK_F10())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F11(this, AwtKeyEvent__sget_VK_F11())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F12(this, AwtKeyEvent__sget_VK_F12())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F13(this, AwtKeyEvent__sget_VK_F13())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F14(this, AwtKeyEvent__sget_VK_F14())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F15(this, AwtKeyEvent__sget_VK_F15())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F16(this, AwtKeyEvent__sget_VK_F16())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F17(this, AwtKeyEvent__sget_VK_F17())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F18(this, AwtKeyEvent__sget_VK_F18())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F19(this, AwtKeyEvent__sget_VK_F19())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F20(this, AwtKeyEvent__sget_VK_F20())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F21(this, AwtKeyEvent__sget_VK_F21())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F22(this, AwtKeyEvent__sget_VK_F22())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F23(this, AwtKeyEvent__sget_VK_F23())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_F24(this, AwtKeyEvent__sget_VK_F24())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PRINTSCREEN(this, AwtKeyEvent__sget_VK_PRINTSCREEN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_INSERT(this, AwtKeyEvent__sget_VK_INSERT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_HELP(this, AwtKeyEvent__sget_VK_HELP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_META(this, AwtKeyEvent__sget_VK_META())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_BACK_QUOTE(this, AwtKeyEvent__sget_VK_BACK_QUOTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_QUOTE(this, AwtKeyEvent__sget_VK_QUOTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KP_UP(this, AwtKeyEvent__sget_VK_KP_UP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KP_DOWN(this, AwtKeyEvent__sget_VK_KP_DOWN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KP_LEFT(this, AwtKeyEvent__sget_VK_KP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KP_RIGHT(this, AwtKeyEvent__sget_VK_KP_RIGHT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_GRAVE(this, AwtKeyEvent__sget_VK_DEAD_GRAVE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_ACUTE(this, AwtKeyEvent__sget_VK_DEAD_ACUTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_CIRCUMFLEX(this, AwtKeyEvent__sget_VK_DEAD_CIRCUMFLEX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_TILDE(this, AwtKeyEvent__sget_VK_DEAD_TILDE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_MACRON(this, AwtKeyEvent__sget_VK_DEAD_MACRON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_BREVE(this, AwtKeyEvent__sget_VK_DEAD_BREVE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_ABOVEDOT(this, AwtKeyEvent__sget_VK_DEAD_ABOVEDOT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_DIAERESIS(this, AwtKeyEvent__sget_VK_DEAD_DIAERESIS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_ABOVERING(this, AwtKeyEvent__sget_VK_DEAD_ABOVERING())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_DOUBLEACUTE(this, AwtKeyEvent__sget_VK_DEAD_DOUBLEACUTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_CARON(this, AwtKeyEvent__sget_VK_DEAD_CARON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_CEDILLA(this, AwtKeyEvent__sget_VK_DEAD_CEDILLA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_OGONEK(this, AwtKeyEvent__sget_VK_DEAD_OGONEK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_IOTA(this, AwtKeyEvent__sget_VK_DEAD_IOTA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_VOICED_SOUND(this, AwtKeyEvent__sget_VK_DEAD_VOICED_SOUND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DEAD_SEMIVOICED_SOUND(this, AwtKeyEvent__sget_VK_DEAD_SEMIVOICED_SOUND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_AMPERSAND(this, AwtKeyEvent__sget_VK_AMPERSAND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ASTERISK(this, AwtKeyEvent__sget_VK_ASTERISK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_QUOTEDBL(this, AwtKeyEvent__sget_VK_QUOTEDBL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_LESS(this, AwtKeyEvent__sget_VK_LESS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_GREATER(this, AwtKeyEvent__sget_VK_GREATER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_BRACELEFT(this, AwtKeyEvent__sget_VK_BRACELEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_BRACERIGHT(this, AwtKeyEvent__sget_VK_BRACERIGHT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_AT(this, AwtKeyEvent__sget_VK_AT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_COLON(this, AwtKeyEvent__sget_VK_COLON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CIRCUMFLEX(this, AwtKeyEvent__sget_VK_CIRCUMFLEX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_DOLLAR(this, AwtKeyEvent__sget_VK_DOLLAR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_EURO_SIGN(this, AwtKeyEvent__sget_VK_EURO_SIGN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_EXCLAMATION_MARK(this, AwtKeyEvent__sget_VK_EXCLAMATION_MARK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_INVERTED_EXCLAMATION_MARK(this, AwtKeyEvent__sget_VK_INVERTED_EXCLAMATION_MARK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_LEFT_PARENTHESIS(this, AwtKeyEvent__sget_VK_LEFT_PARENTHESIS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NUMBER_SIGN(this, AwtKeyEvent__sget_VK_NUMBER_SIGN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PLUS(this, AwtKeyEvent__sget_VK_PLUS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_RIGHT_PARENTHESIS(this, AwtKeyEvent__sget_VK_RIGHT_PARENTHESIS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_UNDERSCORE(this, AwtKeyEvent__sget_VK_UNDERSCORE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_WINDOWS(this, AwtKeyEvent__sget_VK_WINDOWS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CONTEXT_MENU(this, AwtKeyEvent__sget_VK_CONTEXT_MENU())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_FINAL(this, AwtKeyEvent__sget_VK_FINAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CONVERT(this, AwtKeyEvent__sget_VK_CONVERT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_NONCONVERT(this, AwtKeyEvent__sget_VK_NONCONVERT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ACCEPT(this, AwtKeyEvent__sget_VK_ACCEPT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_MODECHANGE(this, AwtKeyEvent__sget_VK_MODECHANGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KANA(this, AwtKeyEvent__sget_VK_KANA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KANJI(this, AwtKeyEvent__sget_VK_KANJI())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ALPHANUMERIC(this, AwtKeyEvent__sget_VK_ALPHANUMERIC())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KATAKANA(this, AwtKeyEvent__sget_VK_KATAKANA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_HIRAGANA(this, AwtKeyEvent__sget_VK_HIRAGANA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_FULL_WIDTH(this, AwtKeyEvent__sget_VK_FULL_WIDTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_HALF_WIDTH(this, AwtKeyEvent__sget_VK_HALF_WIDTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ROMAN_CHARACTERS(this, AwtKeyEvent__sget_VK_ROMAN_CHARACTERS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ALL_CANDIDATES(this, AwtKeyEvent__sget_VK_ALL_CANDIDATES())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PREVIOUS_CANDIDATE(this, AwtKeyEvent__sget_VK_PREVIOUS_CANDIDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CODE_INPUT(this, AwtKeyEvent__sget_VK_CODE_INPUT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_JAPANESE_KATAKANA(this, AwtKeyEvent__sget_VK_JAPANESE_KATAKANA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_JAPANESE_HIRAGANA(this, AwtKeyEvent__sget_VK_JAPANESE_HIRAGANA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_JAPANESE_ROMAN(this, AwtKeyEvent__sget_VK_JAPANESE_ROMAN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_KANA_LOCK(this, AwtKeyEvent__sget_VK_KANA_LOCK())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_INPUT_METHOD_ON_OFF(this, AwtKeyEvent__sget_VK_INPUT_METHOD_ON_OFF())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_CUT(this, AwtKeyEvent__sget_VK_CUT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_COPY(this, AwtKeyEvent__sget_VK_COPY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PASTE(this, AwtKeyEvent__sget_VK_PASTE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_UNDO(this, AwtKeyEvent__sget_VK_UNDO())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_AGAIN(this, AwtKeyEvent__sget_VK_AGAIN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_FIND(this, AwtKeyEvent__sget_VK_FIND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_PROPS(this, AwtKeyEvent__sget_VK_PROPS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_STOP(this, AwtKeyEvent__sget_VK_STOP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_COMPOSE(this, AwtKeyEvent__sget_VK_COMPOSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_ALT_GRAPH(this, AwtKeyEvent__sget_VK_ALT_GRAPH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_BEGIN(this, AwtKeyEvent__sget_VK_BEGIN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABKeyEventWrapper__uset_VK_UNDEFINED(this, AwtKeyEvent__sget_VK_UNDEFINED())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABKeyEventWrapper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABKeyEventWrapper__initFields(this)
    Return 0
End Function
Function ABKeyEventWrapper__new_0%()
    Local this%
    ABKeyEventWrapper__clinit()
    this = jnew(jcid_ABKeyEventWrapper, jsize_ABKeyEventWrapper)
    ABKeyEventWrapper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABKeyEventWrapper__s_getInstance_0%()
    ABKeyEventWrapper__clinit()
    Return ABKeyEventWrapper__sget_instance()
    Return 0
    Return 0
End Function

