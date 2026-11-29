; jpackage org.allbinary.game.layer.capital
; jclass HudCapital extends Capital
; jfield HudCapital capitalGraphic
Global HudCapital__sinit% = 0
Function HudCapital__clinit%()
    If (HudCapital__sinit <> 0) Then
        Return 0
    EndIf
    HudCapital__sinit = 1
    Capital__clinit()
    Return 0
    Return 0
End Function
Function HudCapital__initFields%(this%)
    Return 0
    Return 0
End Function
Function HudCapital__init_1%(this%, p_moneyGraphic%)
    Local l_moneyGraphic%
    l_moneyGraphic = p_moneyGraphic
    Capital__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudCapital__initFields(this)
    HudCapital__uset_capitalGraphic(this, l_moneyGraphic)
    Return 0
    Return 0
End Function
Function HudCapital__new_1%(p_moneyGraphic%)
    Local this%
    HudCapital__clinit()
    this = jnew(jcid_HudCapital, jsize_HudCapital)
    HudCapital__init_1(this, p_moneyGraphic)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HudCapital__m_removeMoney_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Capital__m_removeMoney_1__hI(this, l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_reduce_1__hI(HudCapital__uget_capitalGraphic(this), l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HudCapital__m_getTotalMoney_0%(this%)
    Return jm_get_0(HudCapital__uget_capitalGraphic(this))
    Return 0
    Return 0
End Function
Function HudCapital__m_addMoney_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Capital__m_addMoney_1__hI(this, l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hI(HudCapital__uget_capitalGraphic(this), l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

