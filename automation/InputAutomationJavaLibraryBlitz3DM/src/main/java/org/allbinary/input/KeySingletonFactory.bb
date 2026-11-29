; jpackage org.allbinary.input
; jclass KeySingletonFactory extends Object
; jfield KeySingletonFactory logUtil
Global KeySingletonFactory__sinit% = 0
Global KeySingletonFactory__sv_keyStringHashtable% = 0
Function KeySingletonFactory__sget_keyStringHashtable%()
    KeySingletonFactory__clinit()
    Return KeySingletonFactory__sv_keyStringHashtable
    Return 0
End Function
Function KeySingletonFactory__sset_keyStringHashtable%(v%)
    KeySingletonFactory__clinit()
    KeySingletonFactory__sv_keyStringHashtable = v
    Return v
    Return 0
End Function
Global KeySingletonFactory__sv_keyArray% = 0
Function KeySingletonFactory__sget_keyArray%()
    KeySingletonFactory__clinit()
    Return KeySingletonFactory__sv_keyArray
    Return 0
End Function
Function KeySingletonFactory__sset_keyArray%(v%)
    KeySingletonFactory__clinit()
    KeySingletonFactory__sv_keyArray = v
    Return v
    Return 0
End Function
Function KeySingletonFactory__clinit%()
    Local jt_0%, l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_index%, jfirst_N72130%, l_keyAsString%
    Local jt_1%, l_e%
    If (KeySingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeySingletonFactory__sinit = 1
    Object__clinit()
    KeySingletonFactory__sv_keyStringHashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    jt_0 = jr_newArray(187)
    jr_aput(jt_0, 0, AwtKeyEvent__sget_VK_0())
    jr_aput(jt_0, 1, AwtKeyEvent__sget_VK_1())
    jr_aput(jt_0, 2, AwtKeyEvent__sget_VK_2())
    jr_aput(jt_0, 3, AwtKeyEvent__sget_VK_3())
    jr_aput(jt_0, 4, AwtKeyEvent__sget_VK_4())
    jr_aput(jt_0, 5, AwtKeyEvent__sget_VK_5())
    jr_aput(jt_0, 6, AwtKeyEvent__sget_VK_6())
    jr_aput(jt_0, 7, AwtKeyEvent__sget_VK_7())
    jr_aput(jt_0, 8, AwtKeyEvent__sget_VK_8())
    jr_aput(jt_0, 9, AwtKeyEvent__sget_VK_9())
    jr_aput(jt_0, 10, AwtKeyEvent__sget_VK_A())
    jr_aput(jt_0, 11, AwtKeyEvent__sget_VK_B())
    jr_aput(jt_0, 12, AwtKeyEvent__sget_VK_C())
    jr_aput(jt_0, 13, AwtKeyEvent__sget_VK_D())
    jr_aput(jt_0, 14, AwtKeyEvent__sget_VK_E())
    jr_aput(jt_0, 15, AwtKeyEvent__sget_VK_F())
    jr_aput(jt_0, 16, AwtKeyEvent__sget_VK_G())
    jr_aput(jt_0, 17, AwtKeyEvent__sget_VK_H())
    jr_aput(jt_0, 18, AwtKeyEvent__sget_VK_I())
    jr_aput(jt_0, 19, AwtKeyEvent__sget_VK_J())
    jr_aput(jt_0, 20, AwtKeyEvent__sget_VK_K())
    jr_aput(jt_0, 21, AwtKeyEvent__sget_VK_L())
    jr_aput(jt_0, 22, AwtKeyEvent__sget_VK_M())
    jr_aput(jt_0, 23, AwtKeyEvent__sget_VK_N())
    jr_aput(jt_0, 24, AwtKeyEvent__sget_VK_O())
    jr_aput(jt_0, 25, AwtKeyEvent__sget_VK_Q())
    jr_aput(jt_0, 26, AwtKeyEvent__sget_VK_R())
    jr_aput(jt_0, 27, AwtKeyEvent__sget_VK_S())
    jr_aput(jt_0, 28, AwtKeyEvent__sget_VK_T())
    jr_aput(jt_0, 29, AwtKeyEvent__sget_VK_U())
    jr_aput(jt_0, 30, AwtKeyEvent__sget_VK_V())
    jr_aput(jt_0, 31, AwtKeyEvent__sget_VK_W())
    jr_aput(jt_0, 32, AwtKeyEvent__sget_VK_X())
    jr_aput(jt_0, 33, AwtKeyEvent__sget_VK_Y())
    jr_aput(jt_0, 34, AwtKeyEvent__sget_VK_Z())
    jr_aput(jt_0, 35, AwtKeyEvent__sget_VK_NUMPAD0())
    jr_aput(jt_0, 36, AwtKeyEvent__sget_VK_NUMPAD1())
    jr_aput(jt_0, 37, AwtKeyEvent__sget_VK_NUMPAD2())
    jr_aput(jt_0, 38, AwtKeyEvent__sget_VK_NUMPAD3())
    jr_aput(jt_0, 39, AwtKeyEvent__sget_VK_NUMPAD4())
    jr_aput(jt_0, 40, AwtKeyEvent__sget_VK_NUMPAD5())
    jr_aput(jt_0, 41, AwtKeyEvent__sget_VK_NUMPAD6())
    jr_aput(jt_0, 42, AwtKeyEvent__sget_VK_NUMPAD7())
    jr_aput(jt_0, 43, AwtKeyEvent__sget_VK_NUMPAD8())
    jr_aput(jt_0, 44, AwtKeyEvent__sget_VK_NUMPAD9())
    jr_aput(jt_0, 45, AwtKeyEvent__sget_VK_NUM_LOCK())
    jr_aput(jt_0, 46, AwtKeyEvent__sget_VK_F1())
    jr_aput(jt_0, 47, AwtKeyEvent__sget_VK_F2())
    jr_aput(jt_0, 48, AwtKeyEvent__sget_VK_F3())
    jr_aput(jt_0, 49, AwtKeyEvent__sget_VK_F4())
    jr_aput(jt_0, 50, AwtKeyEvent__sget_VK_F5())
    jr_aput(jt_0, 51, AwtKeyEvent__sget_VK_F6())
    jr_aput(jt_0, 52, AwtKeyEvent__sget_VK_F7())
    jr_aput(jt_0, 53, AwtKeyEvent__sget_VK_F8())
    jr_aput(jt_0, 54, AwtKeyEvent__sget_VK_F9())
    jr_aput(jt_0, 55, AwtKeyEvent__sget_VK_F10())
    jr_aput(jt_0, 56, AwtKeyEvent__sget_VK_F11())
    jr_aput(jt_0, 57, AwtKeyEvent__sget_VK_F12())
    jr_aput(jt_0, 58, AwtKeyEvent__sget_VK_F13())
    jr_aput(jt_0, 59, AwtKeyEvent__sget_VK_F14())
    jr_aput(jt_0, 60, AwtKeyEvent__sget_VK_F15())
    jr_aput(jt_0, 61, AwtKeyEvent__sget_VK_F16())
    jr_aput(jt_0, 62, AwtKeyEvent__sget_VK_F17())
    jr_aput(jt_0, 63, AwtKeyEvent__sget_VK_F18())
    jr_aput(jt_0, 64, AwtKeyEvent__sget_VK_F19())
    jr_aput(jt_0, 65, AwtKeyEvent__sget_VK_F20())
    jr_aput(jt_0, 66, AwtKeyEvent__sget_VK_F21())
    jr_aput(jt_0, 67, AwtKeyEvent__sget_VK_F22())
    jr_aput(jt_0, 68, AwtKeyEvent__sget_VK_F23())
    jr_aput(jt_0, 69, AwtKeyEvent__sget_VK_F24())
    jr_aput(jt_0, 70, AwtKeyEvent__sget_VK_ACCEPT())
    jr_aput(jt_0, 71, AwtKeyEvent__sget_VK_ADD())
    jr_aput(jt_0, 72, AwtKeyEvent__sget_VK_AGAIN())
    jr_aput(jt_0, 73, AwtKeyEvent__sget_VK_ALL_CANDIDATES())
    jr_aput(jt_0, 74, AwtKeyEvent__sget_VK_ALPHANUMERIC())
    jr_aput(jt_0, 75, AwtKeyEvent__sget_VK_ALT())
    jr_aput(jt_0, 76, AwtKeyEvent__sget_VK_ALT_GRAPH())
    jr_aput(jt_0, 77, AwtKeyEvent__sget_VK_AMPERSAND())
    jr_aput(jt_0, 78, AwtKeyEvent__sget_VK_ASTERISK())
    jr_aput(jt_0, 79, AwtKeyEvent__sget_VK_AT())
    jr_aput(jt_0, 80, AwtKeyEvent__sget_VK_BACK_QUOTE())
    jr_aput(jt_0, 81, AwtKeyEvent__sget_VK_BACK_SLASH())
    jr_aput(jt_0, 82, AwtKeyEvent__sget_VK_BACK_SPACE())
    jr_aput(jt_0, 83, AwtKeyEvent__sget_VK_BEGIN())
    jr_aput(jt_0, 84, AwtKeyEvent__sget_VK_BRACELEFT())
    jr_aput(jt_0, 85, AwtKeyEvent__sget_VK_BRACERIGHT())
    jr_aput(jt_0, 86, AwtKeyEvent__sget_VK_CANCEL())
    jr_aput(jt_0, 87, AwtKeyEvent__sget_VK_CAPS_LOCK())
    jr_aput(jt_0, 88, AwtKeyEvent__sget_VK_CIRCUMFLEX())
    jr_aput(jt_0, 89, AwtKeyEvent__sget_VK_CLEAR())
    jr_aput(jt_0, 90, AwtKeyEvent__sget_VK_CLOSE_BRACKET())
    jr_aput(jt_0, 91, AwtKeyEvent__sget_VK_CODE_INPUT())
    jr_aput(jt_0, 92, AwtKeyEvent__sget_VK_COLON())
    jr_aput(jt_0, 93, AwtKeyEvent__sget_VK_COMMA())
    jr_aput(jt_0, 94, AwtKeyEvent__sget_VK_COMPOSE())
    jr_aput(jt_0, 95, AwtKeyEvent__sget_VK_CONTEXT_MENU())
    jr_aput(jt_0, 96, AwtKeyEvent__sget_VK_CONTROL())
    jr_aput(jt_0, 97, AwtKeyEvent__sget_VK_CONVERT())
    jr_aput(jt_0, 98, AwtKeyEvent__sget_VK_COPY())
    jr_aput(jt_0, 99, AwtKeyEvent__sget_VK_CUT())
    jr_aput(jt_0, 100, AwtKeyEvent__sget_VK_DEAD_ABOVEDOT())
    jr_aput(jt_0, 101, AwtKeyEvent__sget_VK_DEAD_ABOVERING())
    jr_aput(jt_0, 102, AwtKeyEvent__sget_VK_DEAD_ACUTE())
    jr_aput(jt_0, 103, AwtKeyEvent__sget_VK_DEAD_BREVE())
    jr_aput(jt_0, 104, AwtKeyEvent__sget_VK_DEAD_CARON())
    jr_aput(jt_0, 105, AwtKeyEvent__sget_VK_DEAD_CEDILLA())
    jr_aput(jt_0, 106, AwtKeyEvent__sget_VK_DEAD_CIRCUMFLEX())
    jr_aput(jt_0, 107, AwtKeyEvent__sget_VK_DEAD_DIAERESIS())
    jr_aput(jt_0, 108, AwtKeyEvent__sget_VK_DEAD_DOUBLEACUTE())
    jr_aput(jt_0, 109, AwtKeyEvent__sget_VK_DEAD_GRAVE())
    jr_aput(jt_0, 110, AwtKeyEvent__sget_VK_DEAD_IOTA())
    jr_aput(jt_0, 111, AwtKeyEvent__sget_VK_DEAD_MACRON())
    jr_aput(jt_0, 112, AwtKeyEvent__sget_VK_DEAD_OGONEK())
    jr_aput(jt_0, 113, AwtKeyEvent__sget_VK_DEAD_SEMIVOICED_SOUND())
    jr_aput(jt_0, 114, AwtKeyEvent__sget_VK_DEAD_TILDE())
    jr_aput(jt_0, 115, AwtKeyEvent__sget_VK_DEAD_VOICED_SOUND())
    jr_aput(jt_0, 116, AwtKeyEvent__sget_VK_DECIMAL())
    jr_aput(jt_0, 117, AwtKeyEvent__sget_VK_DELETE())
    jr_aput(jt_0, 118, AwtKeyEvent__sget_VK_DIVIDE())
    jr_aput(jt_0, 119, AwtKeyEvent__sget_VK_DOLLAR())
    jr_aput(jt_0, 120, AwtKeyEvent__sget_VK_DOWN())
    jr_aput(jt_0, 121, AwtKeyEvent__sget_VK_END())
    jr_aput(jt_0, 122, AwtKeyEvent__sget_VK_ENTER())
    jr_aput(jt_0, 123, AwtKeyEvent__sget_VK_EQUALS())
    jr_aput(jt_0, 124, AwtKeyEvent__sget_VK_ESCAPE())
    jr_aput(jt_0, 125, AwtKeyEvent__sget_VK_EURO_SIGN())
    jr_aput(jt_0, 126, AwtKeyEvent__sget_VK_EXCLAMATION_MARK())
    jr_aput(jt_0, 127, AwtKeyEvent__sget_VK_FINAL())
    jr_aput(jt_0, 128, AwtKeyEvent__sget_VK_FIND())
    jr_aput(jt_0, 129, AwtKeyEvent__sget_VK_FULL_WIDTH())
    jr_aput(jt_0, 130, AwtKeyEvent__sget_VK_GREATER())
    jr_aput(jt_0, 131, AwtKeyEvent__sget_VK_HALF_WIDTH())
    jr_aput(jt_0, 132, AwtKeyEvent__sget_VK_HELP())
    jr_aput(jt_0, 133, AwtKeyEvent__sget_VK_HIRAGANA())
    jr_aput(jt_0, 134, AwtKeyEvent__sget_VK_HOME())
    jr_aput(jt_0, 135, AwtKeyEvent__sget_VK_INPUT_METHOD_ON_OFF())
    jr_aput(jt_0, 136, AwtKeyEvent__sget_VK_INSERT())
    jr_aput(jt_0, 137, AwtKeyEvent__sget_VK_INVERTED_EXCLAMATION_MARK())
    jr_aput(jt_0, 138, AwtKeyEvent__sget_VK_JAPANESE_HIRAGANA())
    jr_aput(jt_0, 139, AwtKeyEvent__sget_VK_JAPANESE_KATAKANA())
    jr_aput(jt_0, 140, AwtKeyEvent__sget_VK_JAPANESE_ROMAN())
    jr_aput(jt_0, 141, AwtKeyEvent__sget_VK_KANA())
    jr_aput(jt_0, 142, AwtKeyEvent__sget_VK_KANA_LOCK())
    jr_aput(jt_0, 143, AwtKeyEvent__sget_VK_KANJI())
    jr_aput(jt_0, 144, AwtKeyEvent__sget_VK_KATAKANA())
    jr_aput(jt_0, 145, AwtKeyEvent__sget_VK_KP_DOWN())
    jr_aput(jt_0, 146, AwtKeyEvent__sget_VK_KP_LEFT())
    jr_aput(jt_0, 147, AwtKeyEvent__sget_VK_KP_RIGHT())
    jr_aput(jt_0, 148, AwtKeyEvent__sget_VK_KP_UP())
    jr_aput(jt_0, 149, AwtKeyEvent__sget_VK_LEFT())
    jr_aput(jt_0, 150, AwtKeyEvent__sget_VK_LEFT_PARENTHESIS())
    jr_aput(jt_0, 151, AwtKeyEvent__sget_VK_LESS())
    jr_aput(jt_0, 152, AwtKeyEvent__sget_VK_META())
    jr_aput(jt_0, 153, AwtKeyEvent__sget_VK_MINUS())
    jr_aput(jt_0, 154, AwtKeyEvent__sget_VK_MODECHANGE())
    jr_aput(jt_0, 155, AwtKeyEvent__sget_VK_MULTIPLY())
    jr_aput(jt_0, 156, AwtKeyEvent__sget_VK_NONCONVERT())
    jr_aput(jt_0, 157, AwtKeyEvent__sget_VK_NUMBER_SIGN())
    jr_aput(jt_0, 158, AwtKeyEvent__sget_VK_OPEN_BRACKET())
    jr_aput(jt_0, 159, AwtKeyEvent__sget_VK_PAGE_DOWN())
    jr_aput(jt_0, 160, AwtKeyEvent__sget_VK_PAGE_UP())
    jr_aput(jt_0, 161, AwtKeyEvent__sget_VK_PASTE())
    jr_aput(jt_0, 162, AwtKeyEvent__sget_VK_PAUSE())
    jr_aput(jt_0, 163, AwtKeyEvent__sget_VK_PERIOD())
    jr_aput(jt_0, 164, AwtKeyEvent__sget_VK_PLUS())
    jr_aput(jt_0, 165, AwtKeyEvent__sget_VK_PREVIOUS_CANDIDATE())
    jr_aput(jt_0, 166, AwtKeyEvent__sget_VK_PRINTSCREEN())
    jr_aput(jt_0, 167, AwtKeyEvent__sget_VK_PROPS())
    jr_aput(jt_0, 168, AwtKeyEvent__sget_VK_QUOTE())
    jr_aput(jt_0, 169, AwtKeyEvent__sget_VK_QUOTEDBL())
    jr_aput(jt_0, 170, AwtKeyEvent__sget_VK_RIGHT())
    jr_aput(jt_0, 171, AwtKeyEvent__sget_VK_RIGHT_PARENTHESIS())
    jr_aput(jt_0, 172, AwtKeyEvent__sget_VK_SCROLL_LOCK())
    jr_aput(jt_0, 173, AwtKeyEvent__sget_VK_SEMICOLON())
    jr_aput(jt_0, 174, AwtKeyEvent__sget_VK_SEPARATER())
    jr_aput(jt_0, 175, AwtKeyEvent__sget_VK_SEPARATOR())
    jr_aput(jt_0, 176, AwtKeyEvent__sget_VK_SHIFT())
    jr_aput(jt_0, 177, AwtKeyEvent__sget_VK_SLASH())
    jr_aput(jt_0, 178, AwtKeyEvent__sget_VK_SPACE())
    jr_aput(jt_0, 179, AwtKeyEvent__sget_VK_STOP())
    jr_aput(jt_0, 180, AwtKeyEvent__sget_VK_SUBTRACT())
    jr_aput(jt_0, 181, AwtKeyEvent__sget_VK_TAB())
    jr_aput(jt_0, 182, AwtKeyEvent__sget_VK_UNDEFINED())
    jr_aput(jt_0, 183, AwtKeyEvent__sget_VK_UNDERSCORE())
    jr_aput(jt_0, 184, AwtKeyEvent__sget_VK_UNDO())
    jr_aput(jt_0, 185, AwtKeyEvent__sget_VK_UP())
    jr_aput(jt_0, 186, AwtKeyEvent__sget_VK_WINDOWS())
    KeySingletonFactory__sv_keyArray = jt_0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    Repeat
        l_index = 0
        jfirst_N72130 = 1
        Repeat
            If (Not jfirst_N72130) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72130 = 0
            If (Not (l_index < jr_alen(KeySingletonFactory__uget_keyArray(0)))) Then
                Exit
            EndIf
            l_keyAsString = AwtKeyEvent__s_getKeyText_1__hO(jr_aget(KeySingletonFactory__uget_keyArray(0), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSO(KeySingletonFactory__sget_keyStringHashtable(), l_keyAsString, jr_aget(KeySingletonFactory__uget_keyArray(0), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_f69dfa450e9d7cec), l_STATIC_BLOCK, l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeySingletonFactory__initFields%(this%)
    KeySingletonFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeySingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeySingletonFactory__initFields(this)
    Return 0
    Return 0
End Function
Function KeySingletonFactory__new_0%()
    Local this%
    KeySingletonFactory__clinit()
    this = jnew(jcid_KeySingletonFactory, jsize_KeySingletonFactory)
    KeySingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeySingletonFactory__s_getHashtable_0%()
    KeySingletonFactory__clinit()
    Return KeySingletonFactory__sget_keyStringHashtable()
    Return 0
    Return 0
End Function
Function KeySingletonFactory__s_getInstance_1__pI%(p_index%)
    Local l_index%
    KeySingletonFactory__clinit()
    l_index = p_index
    Return Integer__s_valueOf_1__hI(l_index)
    Return 0
    Return 0
End Function
Function KeySingletonFactory__s_getArray_0%()
    KeySingletonFactory__clinit()
    Return KeySingletonFactory__sget_keyArray()
    Return 0
    Return 0
End Function
; jstr jls_8573e08734022cd1 "Static Block"
; jstr jls_f69dfa450e9d7cec "KeySingleFactory"

