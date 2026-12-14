; jpackage org.allbinary.graphics.form.item
; jclass CustomTextBox extends GameCommandCanvas implements RawKeyEventListener
; jfield CustomTextBox textFieldItem inputFactory
Global CustomTextBox__sinit% = 0
Function CustomTextBox__clinit%()
    If (CustomTextBox__sinit <> 0) Then
        Return 0
    EndIf
    CustomTextBox__sinit = 1
    GameCommandCanvas__clinit()
    Return 0
    Return 0
End Function
Function CustomTextBox__initFields%(this%)
    CustomTextBox__uset_inputFactory(this, InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__init_8%(this%, p_cmdListener%, p_label%, p_text%, p_maxSize%, p_constraints%, p_font%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_cmdListener%, l_label%, l_text%, l_maxSize%, l_constraints%, l_font%, l_backgroundBasicColor%
    Local l_foregroundBasicColor%, l_stringUtil%, l_textFieldItem%
    l_cmdListener = p_cmdListener
    l_label = p_label
    l_text = p_text
    l_maxSize = p_maxSize
    l_constraints = p_constraints
    l_font = p_font
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    GameCommandCanvas__init_4(this, l_cmdListener, l_label, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__initFields(this)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textFieldItem = ABTextFieldItem__new_10(this, TextItemVisitor__new_0(), jgetf_EMPTY_STRING(l_stringUtil), jgetf_EMPTY_STRING(l_stringUtil), l_maxSize, 0, jgetf_EMPTY_STRING(l_stringUtil), l_font, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setString_1__hS(l_textFieldItem, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox__uset_textFieldItem(this, l_textFieldItem)
    jm_setTitle_1__hS(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__new_8%(p_cmdListener%, p_label%, p_text%, p_maxSize%, p_constraints%, p_font%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    CustomTextBox__clinit()
    this = jnew(jcid_CustomTextBox, jsize_CustomTextBox)
    CustomTextBox__init_8(this, p_cmdListener, p_label, p_text, p_maxSize, p_constraints, p_font, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomTextBox__m_submit_0%(this%)
    Return 0
    Return 0
End Function
Function CustomTextBox__m_onEventRaw_3__pIIZ%(this%, p_keyCode%, p_deviceId%, p_repeated%)
    Local l_keyCode%, l_deviceId%, l_repeated%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    l_repeated = p_repeated
    jm_putF_3__hSOS(CustomTextBox__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_START(CustomTextBox__uget_commonStrings(this))), l_keyCode)), this, jr_str(jls_ab428135c2c08fa9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_keyPressedByDevice_2__hII(this, l_keyCode, l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__m_keyPressed_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyPressedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__m_keyReleased_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyReleasedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__m_keyRepeated_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyRepeatedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%, l_platformKeyFactory%, l_input%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Repeat
        jm_putF_3__hSOU(CustomTextBox__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_SPACE(CommonSeps__s_getInstance_0())), l_keyCode)), this, jgetf_KEY_PRESSED(CustomTextBox__uget_gameInputStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_platformKeyFactory = PlatformKeyFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_input = jm_getInstanceById_1__hI(CustomTextBox__uget_inputFactory(this), l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isSubmission_1__hO__xInput(l_platformKeyFactory, l_input) <> 0) Then
            jm_submit_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_keyPressed_1__hI(CustomTextBox__uget_textFieldItem(this), l_keyCode)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOUU(CustomTextBox__uget_logUtil(this), jgetf_EXCEPTION(CustomTextBox__uget_commonStrings(this)), this, jgetf_KEY_PRESSED(CustomTextBox__uget_gameInputStrings(this)), l_e)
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
Function CustomTextBox__m_keyReleasedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Return 0
    Return 0
End Function
Function CustomTextBox__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setColor_1__hU(l_graphics, CustomTextBox__uget_backgroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hIIII(l_graphics, 0, 0, jm_getLastWidth_0(CustomTextBox__uget_displayInfo(this)), jm_getLastHeight_0(CustomTextBox__uget_displayInfo(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hU(l_graphics, CustomTextBox__uget_foregroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (J2MEUtil__s_isJ2ME_0() = 0) Then
        jm_drawString_4__hUIII(l_graphics, jm_getTitle_0(this), 8, 1, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, 8, (jm_getHeight_0(jm_getFont_0(l_graphics)) + 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCommandCanvas__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(CustomTextBox__uget_textFieldItem(this), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox__m_getTextFieldItem_0%(this%)
    Return CustomTextBox__uget_textFieldItem(this)
    Return 0
    Return 0
End Function
; jstr jls_ab428135c2c08fa9 "onEvent"

