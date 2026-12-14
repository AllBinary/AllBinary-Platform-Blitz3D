; jpackage org.allbinary.animation.text
; jclass CustomTextAnimation extends TextAnimation implements TextInterface
; jfield CustomTextAnimation fontDebugFactory fontSize font lastText hasChanged textWidth
Global CustomTextAnimation__sinit% = 0
Function CustomTextAnimation__clinit%()
    If (CustomTextAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CustomTextAnimation__sinit = 1
    TextAnimation__clinit()
    Return 0
    Return 0
End Function
Function CustomTextAnimation__initFields%(this%)
    CustomTextAnimation__uset_fontDebugFactory(this, FontDebugFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimation__uset_lastText(this, jgetf_INIT_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimation__uset_hasChanged(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimation__init_3%(this%, p_text%, p_fontSize%, p_animationBehavior%)
    Local l_text%, l_fontSize%, l_animationBehavior%
    l_text = p_text
    l_fontSize = p_fontSize
    l_animationBehavior = p_animationBehavior
    TextAnimation__init_2(this, l_text, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimation__initFields(this)
    CustomTextAnimation__uset_fontSize(this, l_fontSize)
    CustomTextAnimation__uset_font(this, Font__s_getFont_3__hIII(Font__sget_FACE_SYSTEM(), Font__sget_STYLE_PLAIN(), l_fontSize))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimation__new_3%(p_text%, p_fontSize%, p_animationBehavior%)
    Local this%
    CustomTextAnimation__clinit()
    this = jnew(jcid_CustomTextAnimation, jsize_CustomTextAnimation)
    CustomTextAnimation__init_3(this, p_text, p_fontSize, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomTextAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_existingFont%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(CustomTextAnimation__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_existingFont = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_2__hOO(CustomTextAnimation__uget_fontDebugFactory(this), CustomTextAnimation__uget_font(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextAnimation__m_paintXYNoUpdate_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_2__hOO__xFont_Graphics(CustomTextAnimation__uget_fontDebugFactory(this), l_existingFont, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimation__m_setScale_2__pDD%(this%, p_scaleX%, p_scaleY%)
    Local l_scaleX%, l_scaleY%
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    If (jf(l_scaleX) <> jf(l_scaleY)) Then
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    CustomTextAnimation__uset_hasChanged(this, 1)
    CustomTextAnimation__uset_font(this, Font__s_getFont_3__hIII(Font__sget_FACE_SYSTEM(), Font__sget_STYLE_PLAIN(), jr_d2i((jd((jf(jl2d(CustomTextAnimation__uget_fontSize(this))) * jf(l_scaleX)))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimation__m_setTextWithOnMeasure_2__pSO%(this%, p_text%, p_textChangeListener%)
    Local l_text%, l_textChangeListener%
    l_text = p_text
    l_textChangeListener = p_textChangeListener
    TextAnimation__m_setTextWithOnMeasure_2__hSO__xString_TextChangeListener(this, l_text, l_textChangeListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimation__m_setText_1__pS%(this%, p_text%)
    Local l_text%
    l_text = p_text
    If (CustomTextAnimation__uget_lastText(this) <> l_text) Then
        CustomTextAnimation__uset_hasChanged(this, 1)
        CustomTextAnimation__uset_lastText(this, l_text)
        TextAnimation__m_setText_1__hS(this, l_text)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimation__m_getText_0%(this%)
    Return CustomTextAnimation__uget_lastText(this)
    Return 0
    Return 0
End Function
Function CustomTextAnimation__m_getWidth_0%(this%)
    If (CustomTextAnimation__uget_hasChanged(this) <> 0) Then
        CustomTextAnimation__uset_textWidth(this, jm_stringWidth_1__hU(CustomTextAnimation__uget_font(this), jr_aget(CustomTextAnimation__uget_textArrayP(this), 0)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        CustomTextAnimation__uset_hasChanged(this, 0)
    EndIf
    Return CustomTextAnimation__uget_textWidth(this)
    Return 0
    Return 0
End Function
Function CustomTextAnimation__m_getFontHeight_0%(this%)
    Return jm_getHeight_0(CustomTextAnimation__uget_font(this))
    Return 0
    Return 0
End Function

