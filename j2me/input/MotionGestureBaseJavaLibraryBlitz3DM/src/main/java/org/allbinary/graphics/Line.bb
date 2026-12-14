; jpackage org.allbinary.graphics
; jclass Line extends Object
; jfield Line p1 p2 deltaX deltaY
Global Line__sinit% = 0
Function Line__clinit%()
    If (Line__sinit <> 0) Then
        Return 0
    EndIf
    Line__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Line__initFields%(this%)
    Return 0
    Return 0
End Function
Function Line__init_2%(this%, p_p1%, p_p2%)
    Local l_p1%, l_p2%
    l_p1 = p_p1
    l_p2 = p_p2
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Line__initFields(this)
    Line__uset_p1(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Line__uset_p2(this, Line__uget_p1(this))
    jm_setP1_1__hO__xGPoint(this, l_p1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setP2_1__hO__xGPoint(this, l_p2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Line__new_2%(p_p1%, p_p2%)
    Local this%
    Line__clinit()
    this = jnew(jcid_Line, jsize_Line)
    Line__init_2(this, p_p1, p_p2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Line__m_getGradient_0%(this%)
    Return jd((jf(jm_getDeltaY_0(this)) / jf(jm_getDeltaX_0(this))))
    Return 0
    Return 0
End Function
Function Line__m_update_0%(this%)
    Line__uset_deltaX(this, jd((jf(jl2d(jm_getX_0(jm_getP1_0(this)))) - jf(jl2d(jm_getX_0(jm_getP2_0(this)))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Line__uset_deltaY(this, jd((jf(jl2d(jm_getY_0(jm_getP1_0(this)))) - jf(jl2d(jm_getY_0(jm_getP2_0(this)))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Line__m_getDeltaX_0%(this%)
    Return Line__uget_deltaX(this)
    Return 0
    Return 0
End Function
Function Line__m_getDeltaY_0%(this%)
    Return Line__uget_deltaY(this)
    Return 0
    Return 0
End Function
Function Line__m_getP1_0%(this%)
    Return Line__uget_p1(this)
    Return 0
    Return 0
End Function
Function Line__m_getP2_0%(this%)
    Return Line__uget_p2(this)
    Return 0
    Return 0
End Function
Function Line__m_setP1_1__pO%(this%, p_p1%)
    Local l_p1%
    l_p1 = p_p1
    Line__uset_p1(this, l_p1)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Line__m_setP2_1__pO%(this%, p_p2%)
    Local l_p2%
    l_p2 = p_p2
    Line__uset_p2(this, l_p2)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

