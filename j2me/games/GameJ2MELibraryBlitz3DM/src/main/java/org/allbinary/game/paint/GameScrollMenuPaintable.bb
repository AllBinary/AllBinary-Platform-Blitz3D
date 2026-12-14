; jpackage org.allbinary.game.paint
; jclass GameScrollMenuPaintable extends BasicGameDemoPaintable implements ColorChangeListener
Global GameScrollMenuPaintable__sinit% = 0
Function GameScrollMenuPaintable__clinit%()
    If (GameScrollMenuPaintable__sinit <> 0) Then
        Return 0
    EndIf
    GameScrollMenuPaintable__sinit = 1
    BasicGameDemoPaintable__clinit()
    Return 0
    Return 0
End Function
Function GameScrollMenuPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameScrollMenuPaintable__init_4%(this%, p_mainDemoStatePaintable%, p_ownershipPaintable%, p_helpPaintableInterface%, p_basicColor%)
    Local l_mainDemoStatePaintable%, l_ownershipPaintable%, l_helpPaintableInterface%, l_basicColor%
    l_mainDemoStatePaintable = p_mainDemoStatePaintable
    l_ownershipPaintable = p_ownershipPaintable
    l_helpPaintableInterface = p_helpPaintableInterface
    l_basicColor = p_basicColor
    BasicGameDemoPaintable__init_3(this, l_mainDemoStatePaintable, l_ownershipPaintable, l_helpPaintableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameScrollMenuPaintable__initFields(this)
    jm_setColor_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(ColorChangeEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameScrollMenuPaintable__new_4%(p_mainDemoStatePaintable%, p_ownershipPaintable%, p_helpPaintableInterface%, p_basicColor%)
    Local this%
    GameScrollMenuPaintable__clinit()
    this = jnew(jcid_GameScrollMenuPaintable, jsize_GameScrollMenuPaintable)
    GameScrollMenuPaintable__init_4(this, p_mainDemoStatePaintable, p_ownershipPaintable, p_helpPaintableInterface, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameScrollMenuPaintable__m_setState_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    jm_setCurrentStatePaintable_1__hU(this, jm_getMainDemoStatePaintable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameScrollMenuPaintable__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    Return 0
    Return 0
End Function
Function GameScrollMenuPaintable__m_setColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_mainGameDemoStatePaintable%, l_formPaintable%, l_scrollSelectionForm%
    Local l_item%, l_stringComponent%, l_index%, jfirst_N74595%
    l_basicColor = p_basicColor
    l_mainGameDemoStatePaintable = jm_getMainDemoStatePaintable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formPaintable = jm_getMenuPaintableInterface_0(l_mainGameDemoStatePaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = jm_getForm_0(l_formPaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO__xBasicColor(jm_getOwnershipPaintableInterface_0(l_mainGameDemoStatePaintable), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setButtonBasicColor_1__hO__xBasicColor(l_scrollSelectionForm, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_item = 0
    l_stringComponent = 0
    l_index = (jm_size_0(l_scrollSelectionForm) - 1)
    jfirst_N74595 = 1
    Repeat
        If (Not jfirst_N74595) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N74595 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_item = jm_get_1__hI(l_scrollSelectionForm, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringComponent = jm_getLabelStringComponent_0(l_item)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_stringComponent <> 0) Then
            jm_setForegroundBasicColor_1__hO__xBasicColor(l_stringComponent, l_basicColor)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

