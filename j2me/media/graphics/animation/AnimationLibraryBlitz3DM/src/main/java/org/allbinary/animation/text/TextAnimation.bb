; jpackage org.allbinary.animation.text
; jclass TextAnimation extends IndexedAnimation implements UpdateMyFontInterface
; jfield TextAnimation updateMyFontProcessor myFontProcessor textArrayP anchor fontHeight offsetY textChangeListener
Global TextAnimation__sinit% = 0
Function TextAnimation__clinit%()
    If (TextAnimation__sinit <> 0) Then
        Return 0
    EndIf
    TextAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function TextAnimation__initFields%(this%)
    TextAnimation__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_myFontProcessor(this, TextAnimation__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_textArrayP(this, jgetf_ONE_EMPTY_STRING_ARRAY(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_offsetY(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_textChangeListener(this, TextChangeListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextAnimation__init_2%(this%, p_text%, p_animationBehavior%)
    Local l_text%, l_animationBehavior%
    l_text = p_text
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__initFields(this)
    jm_setText_1__hS(this, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextAnimation__new_2%(p_text%, p_animationBehavior%)
    Local this%
    TextAnimation__clinit()
    this = jnew(jcid_TextAnimation, jsize_TextAnimation)
    TextAnimation__init_2(this, p_text, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextAnimation__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_adjustedFontHeight%, jt_0%, jt_1%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adjustedFontHeight = jr_d2i(jd((0.0 - jf((jd((jf(jl2d(TextAnimation__uget_fontHeight(this))) * jf(1073741824))))))))
    jt_1 = this
    If (jm_isJOGL_0(SWTJOGLProcessor__s_getInstance_0()) <> 0) Then
        jt_0 = l_adjustedFontHeight
    Else
        jt_0 = 0
    EndIf
    TextAnimation__uset_offsetY(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onMeasure_0(TextAnimation__uget_textChangeListener(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_textChangeListener(this, TextChangeListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function TextAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(TextAnimation__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXYNoUpdate_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextAnimation__m_paintXYNoUpdate_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_size%, l_index%, jfirst_N77363%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOUI(TextAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(TextAnimation__uget_textArrayP(this))
    l_index = 0
    jfirst_N77363 = 1
    Repeat
        If (Not jfirst_N77363) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77363 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jr_aget(TextAnimation__uget_textArrayP(this), l_index), l_x, ((l_y + TextAnimation__uget_offsetY(this)) + ((l_index * TextAnimation__uget_fontHeight(this)))), TextAnimation__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextAnimation__m_setTextWithOnMeasure_2__pSO%(this%, p_text%, p_textChangeListener%)
    Local l_text%, l_textChangeListener%
    l_text = p_text
    l_textChangeListener = p_textChangeListener
    jm_setText_1__hS(this, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__uset_textChangeListener(this, l_textChangeListener)
    Return 0
    Return 0
End Function
Function TextAnimation__m_setText_1__pS%(this%, p_text%)
    Local l_text%, l_list%, l_index%, l_startIndex%, l_endIndex%, l_textArray%, l_size%, jfirst_N78436%
    l_text = p_text
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_length_0(l_text) > 0) Then
        l_index = 0
        l_startIndex = 0
        l_endIndex = 0
        While (l_index >= 0)
            l_startIndex = l_index
            l_index = String__m_indexOfChar_2(l_text, 10, l_startIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_endIndex = l_index
            If (l_index < 0) Then
                l_endIndex = jm_length_0(l_text)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hS(l_list, jm_substring_2__hII(l_text, l_startIndex, l_endIndex))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index < 0) Then
                Exit
            EndIf
            l_index = (l_index + 1)
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_size_0(l_list) > 0) Then
        l_textArray = jr_newArray(jm_size_0(l_list))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jm_size_0(l_list)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N78436 = 1
        Repeat
            If (Not jfirst_N78436) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N78436 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jr_aset(l_textArray, l_index, jm_get_1__hI(l_list, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        TextAnimation__uset_textArrayP(this, l_textArray)
    Else
        TextAnimation__uset_textArrayP(this, jgetf_ONE_EMPTY_STRING_ARRAY(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    TextAnimation__uset_myFontProcessor(this, TextAnimation__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function TextAnimation__m_getTextArray_0%(this%)
    Return TextAnimation__uget_textArrayP(this)
    Return 0
    Return 0
End Function
Function TextAnimation__m_getFontHeight_0%(this%)
    Return TextAnimation__uget_fontHeight(this)
    Return 0
    Return 0
End Function

