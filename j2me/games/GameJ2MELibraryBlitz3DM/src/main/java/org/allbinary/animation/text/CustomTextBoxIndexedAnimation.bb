; jpackage org.allbinary.animation.text
; jclass CustomTextBoxIndexedAnimation extends IndexedAnimation implements RawKeyEventListener UpdateMyFontInterface TextInterface
; jfield CustomTextBoxIndexedAnimation customTextBox lastText hasChanged textChangeListener
Global CustomTextBoxIndexedAnimation__sinit% = 0
Function CustomTextBoxIndexedAnimation__clinit%()
    If (CustomTextBoxIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__initFields%(this%)
    CustomTextBoxIndexedAnimation__uset_lastText(this, jgetf_INIT_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimation__uset_hasChanged(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimation__uset_textChangeListener(this, TextChangeListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__init_1%(this%, p_customTextBox%)
    Local l_customTextBox%
    l_customTextBox = p_customTextBox
    IndexedAnimation__init_1(this, AnimationBehavior__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimation__initFields(this)
    CustomTextBoxIndexedAnimation__uset_customTextBox(this, l_customTextBox)
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__new_1%(p_customTextBox%)
    Local this%
    CustomTextBoxIndexedAnimation__clinit()
    this = jnew(jcid_CustomTextBoxIndexedAnimation, jsize_CustomTextBoxIndexedAnimation)
    CustomTextBoxIndexedAnimation__init_1(this, p_customTextBox)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    jm_setForegroundBasicColorP_1__hO__xBasicColor(jm_getTextFieldItem_0(CustomTextBoxIndexedAnimation__uget_customTextBox(this)), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_setBackgroundBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    jm_setBackgroundBasicColorP_1__hO__xBasicColor(jm_getTextFieldItem_0(CustomTextBoxIndexedAnimation__uget_customTextBox(this)), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_setTextWithOnMeasure_2__pSO%(this%, p_text%, p_textChangeListener%)
    Local l_text%, l_textChangeListener%
    l_text = p_text
    l_textChangeListener = p_textChangeListener
    jm_setText_1__hS(this, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimation__uset_textChangeListener(this, l_textChangeListener)
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onMeasure_0(CustomTextBoxIndexedAnimation__uget_textChangeListener(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimation__uset_textChangeListener(this, TextChangeListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_setText_1__pS%(this%, p_text%)
    Local l_text%
    l_text = p_text
    If (CustomTextBoxIndexedAnimation__uget_lastText(this) <> l_text) Then
        CustomTextBoxIndexedAnimation__uset_hasChanged(this, 1)
        CustomTextBoxIndexedAnimation__uset_lastText(this, l_text)
        jm_setString_1__hS(jm_getTextFieldItem_0(CustomTextBoxIndexedAnimation__uget_customTextBox(this)), l_text)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_getText_0%(this%)
    Return jm_getString_0(jm_getTextFieldItem_0(CustomTextBoxIndexedAnimation__uget_customTextBox(this)))
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_onEventRaw_3__pIIZ%(this%, p_keyCode%, p_deviceId%, p_repeated%)
    Local l_keyCode%, l_deviceId%, l_repeated%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    l_repeated = p_repeated
    jm_onEventRaw_3__hIIZ(CustomTextBoxIndexedAnimation__uget_customTextBox(this), l_keyCode, l_deviceId, l_repeated)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_getFontHeight_0%(this%)
    Return jm_getFontHeight_0(jm_getTextFieldItem_0(CustomTextBoxIndexedAnimation__uget_customTextBox(this)))
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(CustomTextBoxIndexedAnimation__uget_customTextBox(this), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimation__m_getWidth_0%(this%)
    Return IndexedAnimation__m_getWidth_0(this)
    Return 0
    Return 0
End Function

