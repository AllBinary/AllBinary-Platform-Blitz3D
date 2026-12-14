; jpackage org.allbinary.game.displayable.canvas
; jclass InGameMenuBehavior extends BaseMenuBehavior
Global InGameMenuBehavior__sinit% = 0
Global InGameMenuBehavior__sv_instanceC% = 0
Function InGameMenuBehavior__sget_instanceC%()
    InGameMenuBehavior__clinit()
    Return InGameMenuBehavior__sv_instanceC
    Return 0
End Function
Function InGameMenuBehavior__sset_instanceC%(v%)
    InGameMenuBehavior__clinit()
    InGameMenuBehavior__sv_instanceC = v
    Return v
    Return 0
End Function
Function InGameMenuBehavior__clinit%()
    If (InGameMenuBehavior__sinit <> 0) Then
        Return 0
    EndIf
    InGameMenuBehavior__sinit = 1
    BaseMenuBehavior__clinit()
    InGameMenuBehavior__sv_instanceC = InGameMenuBehavior__new_0()
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__init_0%(this%)
    BaseMenuBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InGameMenuBehavior__initFields(this)
    Return 0
End Function
Function InGameMenuBehavior__new_0%()
    Local this%
    InGameMenuBehavior__clinit()
    this = jnew(jcid_InGameMenuBehavior, jsize_InGameMenuBehavior)
    InGameMenuBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InGameMenuBehavior__s_getInstance_0%()
    InGameMenuBehavior__clinit()
    Return InGameMenuBehavior__sget_instanceC()
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__m_onDisplayChangeEvent_2__pOO%(this%, p_allBinaryGameCanvas%, p_displayChangeEvent%)
    Local l_allBinaryGameCanvas%, l_displayChangeEvent%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    l_displayChangeEvent = p_displayChangeEvent
    jm_updateMenuFromEvent_1__hO__xDisplayChangeEvent(l_allBinaryGameCanvas, l_displayChangeEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__m_initSpecialPaint_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_setNonBotPaintableP_1__hO__xGameCanvasNonBotPaintable(l_allBinaryGameCanvas, GameCanvasNonBotPaintable__new_1(l_allBinaryGameCanvas))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__m_initMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_initMenu2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__m_updateMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_initMenu2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__m_popupMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_popupMenu2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameMenuBehavior__m_closeMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_closeMenu2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

