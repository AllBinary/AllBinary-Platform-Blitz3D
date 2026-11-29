; jpackage org.allbinary.game.layer
; jclass RTSScrollSelectionFormFactory extends Object
Global RTSScrollSelectionFormFactory__sinit% = 0
Function RTSScrollSelectionFormFactory__clinit%()
    If (RTSScrollSelectionFormFactory__sinit <> 0) Then
        Return 0
    EndIf
    RTSScrollSelectionFormFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RTSScrollSelectionFormFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSScrollSelectionFormFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSScrollSelectionFormFactory__initFields(this)
    Return 0
End Function
Function RTSScrollSelectionFormFactory__new_0%()
    Local this%
    RTSScrollSelectionFormFactory__clinit()
    this = jnew(jcid_RTSScrollSelectionFormFactory, jsize_RTSScrollSelectionFormFactory)
    RTSScrollSelectionFormFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSScrollSelectionFormFactory__s_getInstance_2__pSA%(p_formLabel%, p_items%)
    Local l_formLabel%, l_items%, l_basicColorFactory%, l_touchButtonLocationHelper%, l_displayInfo%
    Local l_menuX%, l_width%, l_menuRectangle%
    RTSScrollSelectionFormFactory__clinit()
    l_formLabel = p_formLabel
    l_items = p_items
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonLocationHelper = TouchButtonLocationHelper__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_menuX = (jgetf_STANDARD_BUTTON_SIZE(CommonButtons__s_getInstance_0()) + jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = (jm_getLastWidth_0(l_displayInfo) - ((l_menuX * 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_menuRectangle = Rectangle__new_3(jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_menuX, 16), l_width, jgetf_STANDARD_BUTTON_SIZE(CommonButtons__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MultipleScrollSelectionHorizontalForm__s_createForm_7__hSAOUIUU(l_formLabel, l_items, l_menuRectangle, jgetf_HORIZONTAL_FORM(FormTypeFactory__s_getInstance_0()), 0, jgetf_BLACK(l_basicColorFactory), jgetf_WHITE(l_basicColorFactory))
    Return 0
    Return 0
End Function

