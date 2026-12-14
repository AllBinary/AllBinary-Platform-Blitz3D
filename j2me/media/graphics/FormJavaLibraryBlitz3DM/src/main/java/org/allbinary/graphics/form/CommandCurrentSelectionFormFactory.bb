; jpackage org.allbinary.graphics.form
; jclass CommandCurrentSelectionFormFactory extends Object
Global CommandCurrentSelectionFormFactory__sinit% = 0
Function CommandCurrentSelectionFormFactory__clinit%()
    If (CommandCurrentSelectionFormFactory__sinit <> 0) Then
        Return 0
    EndIf
    CommandCurrentSelectionFormFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionFormFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CommandCurrentSelectionFormFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommandCurrentSelectionFormFactory__initFields(this)
    Return 0
End Function
Function CommandCurrentSelectionFormFactory__new_0%()
    Local this%
    CommandCurrentSelectionFormFactory__clinit()
    this = jnew(jcid_CommandCurrentSelectionFormFactory, jsize_CommandCurrentSelectionFormFactory)
    CommandCurrentSelectionFormFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandCurrentSelectionFormFactory__s_getInstance_8__pSAOOIZOO%(p_title%, p_items%, p_rectangle%, p_formType%, p_border%, p_moveForSmallScreen%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_rectangle%, l_formType%, l_border%, l_moveForSmallScreen%, l_backgroundBasicColor%
    Local l_foregroundBasicColor%, l_scrollSelectionForm%
    CommandCurrentSelectionFormFactory__clinit()
    l_title = p_title
    l_items = p_items
    l_rectangle = p_rectangle
    l_formType = p_formType
    l_border = p_border
    l_moveForSmallScreen = p_moveForSmallScreen
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_TOUCH_ENABLED(TouchFeatureFactory__s_getInstance_0())) <> 0) Then
        l_scrollSelectionForm = CommandCurrentSelectionForm__new_6(l_title, l_items, l_border, l_moveForSmallScreen, l_backgroundBasicColor, l_foregroundBasicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_2__hOO__xRectangle_FormType(l_scrollSelectionForm, l_rectangle, l_formType)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_scrollSelectionForm
    Else
        Return ScrollSelectionFormNoneFactory__s_getInstance_0()
    EndIf
    Return 0
    Return 0
End Function

