; jpackage org.allbinary.game.paint
; jclass BasicGameDemoPaintable extends StatePaintable
; jfield BasicGameDemoPaintable mainDemoStatePaintable ownershipPaintable helpPaintableInterface currentStatePaintable
Global BasicGameDemoPaintable__sinit% = 0
Function BasicGameDemoPaintable__clinit%()
    If (BasicGameDemoPaintable__sinit <> 0) Then
        Return 0
    EndIf
    BasicGameDemoPaintable__sinit = 1
    StatePaintable__clinit()
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__initFields%(this%)
    BasicGameDemoPaintable__uset_currentStatePaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__init_3%(this%, p_mainDemoStatePaintable%, p_ownershipPaintable%, p_helpPaintableInterface%)
    Local l_mainDemoStatePaintable%, l_ownershipPaintable%, l_helpPaintableInterface%
    l_mainDemoStatePaintable = p_mainDemoStatePaintable
    l_ownershipPaintable = p_ownershipPaintable
    l_helpPaintableInterface = p_helpPaintableInterface
    StatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameDemoPaintable__initFields(this)
    BasicGameDemoPaintable__uset_mainDemoStatePaintable(this, l_mainDemoStatePaintable)
    jm_setCurrentStatePaintable_1__hU(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameDemoPaintable__uset_ownershipPaintable(this, l_ownershipPaintable)
    BasicGameDemoPaintable__uset_helpPaintableInterface(this, l_helpPaintableInterface)
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__new_3%(p_mainDemoStatePaintable%, p_ownershipPaintable%, p_helpPaintableInterface%)
    Local this%
    BasicGameDemoPaintable__clinit()
    this = jnew(jcid_BasicGameDemoPaintable, jsize_BasicGameDemoPaintable)
    BasicGameDemoPaintable__init_3(this, p_mainDemoStatePaintable, p_ownershipPaintable, p_helpPaintableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGameDemoPaintable__m_setState_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    If (l_state = 0) Then
        jm_setCurrentStatePaintable_1__hO(this, jm_getMainDemoStatePaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_state = 1) Then
        jm_setCurrentStatePaintable_1__hO(this, BasicGameDemoPaintable__uget_helpPaintableInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setCurrentStatePaintable_1__hO(this, BasicGameDemoPaintable__uget_ownershipPaintable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(jm_getCurrentStatePaintable_0(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__m_getHelpPaintableInterface_0%(this%)
    Return BasicGameDemoPaintable__uget_helpPaintableInterface(this)
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__m_setCurrentStatePaintable_1__pO%(this%, p_currentStatePaintable%)
    Local l_currentStatePaintable%
    l_currentStatePaintable = p_currentStatePaintable
    BasicGameDemoPaintable__uset_currentStatePaintable(this, l_currentStatePaintable)
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__m_getCurrentStatePaintable_0%(this%)
    Return BasicGameDemoPaintable__uget_currentStatePaintable(this)
    Return 0
    Return 0
End Function
Function BasicGameDemoPaintable__m_getMainDemoStatePaintable_0%(this%)
    Return BasicGameDemoPaintable__uget_mainDemoStatePaintable(this)
    Return 0
    Return 0
End Function

