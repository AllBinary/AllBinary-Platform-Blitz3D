; jpackage org.allbinary.animation.vector
; jclass ARectangleFilledAnimation extends RectangleFilledAnimation
; jfield ARectangleFilledAnimation x y
Global ARectangleFilledAnimation__sinit% = 0
Function ARectangleFilledAnimation__clinit%()
    If (ARectangleFilledAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ARectangleFilledAnimation__sinit = 1
    RectangleFilledAnimation__clinit()
    Return 0
    Return 0
End Function
Function ARectangleFilledAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function ARectangleFilledAnimation__init_0%(this%)
    RectangleFilledAnimation__init_3(this, 0, 0, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ARectangleFilledAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function ARectangleFilledAnimation__new_0%()
    Local this%
    ARectangleFilledAnimation__clinit()
    this = jnew(jcid_ARectangleFilledAnimation, jsize_ARectangleFilledAnimation)
    ARectangleFilledAnimation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ARectangleFilledAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function ARectangleFilledAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_unusedX%, p_unusedY%)
    Local l_graphics%, l_unusedX%, l_unusedY%
    l_graphics = p_graphics
    l_unusedX = p_unusedX
    l_unusedY = p_unusedY
    RectangleFilledAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, ARectangleFilledAnimation__uget_x(this), ARectangleFilledAnimation__uget_y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

