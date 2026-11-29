; jpackage org.allbinary.game.layer.capital
; jclass Capital extends Object
; jfield Capital value
Global Capital__sinit% = 0
Function Capital__clinit%()
    If (Capital__sinit <> 0) Then
        Return 0
    EndIf
    Capital__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Capital__initFields%(this%)
    Return 0
    Return 0
End Function
Function Capital__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Capital__initFields(this)
    Return 0
    Return 0
End Function
Function Capital__new_0%()
    Local this%
    Capital__clinit()
    this = jnew(jcid_Capital, jsize_Capital)
    Capital__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Capital__m_getTotalMoney_0%(this%)
    Return Capital__uget_value(this)
    Return 0
    Return 0
End Function
Function Capital__m_removeMoney_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Capital__uset_value(this, (Capital__uget_value(this) - l_points))
    Return 0
    Return 0
End Function
Function Capital__m_addMoney_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Capital__uset_value(this, (Capital__uget_value(this) + l_points))
    Return 0
    Return 0
End Function

