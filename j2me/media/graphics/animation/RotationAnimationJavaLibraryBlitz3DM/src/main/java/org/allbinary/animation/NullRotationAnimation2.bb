; jpackage org.allbinary.animation
; jclass NullRotationAnimation2 extends NullRotationAnimation
Global NullRotationAnimation2__sinit% = 0
Function NullRotationAnimation2__clinit%()
    If (NullRotationAnimation2__sinit <> 0) Then
        Return 0
    EndIf
    NullRotationAnimation2__sinit = 1
    NullRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function NullRotationAnimation2__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRotationAnimation2__init_0%(this%)
    NullRotationAnimation__init_3(this, AngleInfo__s_getInstance_1__hI(jgetf_QUARTER_TOTAL_ANGLE(AngleFactory__s_getInstance_0())), CircularIndexUtil__s_createInstance_1__hI(4), IndexedAnimationBehavior__new_2(1, 250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullRotationAnimation2__initFields(this)
    Return 0
    Return 0
End Function
Function NullRotationAnimation2__new_0%()
    Local this%
    NullRotationAnimation2__clinit()
    this = jnew(jcid_NullRotationAnimation2, jsize_NullRotationAnimation2)
    NullRotationAnimation2__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRotationAnimation2__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

