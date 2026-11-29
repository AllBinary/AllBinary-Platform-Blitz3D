; jpackage org.allbinary.game.displayable.canvas
; jclass BaseMenuBehavior extends Object
Global BaseMenuBehavior__sinit% = 0
Global BaseMenuBehavior__sv_instance% = 0
Function BaseMenuBehavior__sget_instance%()
    BaseMenuBehavior__clinit()
    Return BaseMenuBehavior__sv_instance
    Return 0
End Function
Function BaseMenuBehavior__sset_instance%(v%)
    BaseMenuBehavior__clinit()
    BaseMenuBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function BaseMenuBehavior__clinit%()
    If (BaseMenuBehavior__sinit <> 0) Then
        Return 0
    EndIf
    BaseMenuBehavior__sinit = 1
    Object__clinit()
    BaseMenuBehavior__sv_instance = BaseMenuBehavior__new_0()
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseMenuBehavior__initFields(this)
    Return 0
End Function
Function BaseMenuBehavior__new_0%()
    Local this%
    BaseMenuBehavior__clinit()
    this = jnew(jcid_BaseMenuBehavior, jsize_BaseMenuBehavior)
    BaseMenuBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseMenuBehavior__s_getInstance_0%()
    BaseMenuBehavior__clinit()
    Return BaseMenuBehavior__sget_instance()
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__m_onDisplayChangeEvent_2__pOO%(this%, p_allBinaryGameCanvas%, p_displayChangeEvent%)
    Local l_allBinaryGameCanvas%, l_displayChangeEvent%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    l_displayChangeEvent = p_displayChangeEvent
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__m_initSpecialPaint_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_setNonBotPaintableP_1__hU(l_allBinaryGameCanvas, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__m_initMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__m_updateMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__m_popupMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function
Function BaseMenuBehavior__m_closeMenu_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    Return 0
    Return 0
End Function

