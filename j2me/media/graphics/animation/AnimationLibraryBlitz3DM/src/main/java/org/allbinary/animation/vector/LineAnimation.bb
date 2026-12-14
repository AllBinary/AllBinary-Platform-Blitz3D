; jpackage org.allbinary.animation.vector
; jclass LineAnimation extends Animation implements ColorCompositeInterface PositionInterface
; jfield LineAnimation newLine tempLine line
Global LineAnimation__sinit% = 0
Function LineAnimation__clinit%()
    If (LineAnimation__sinit <> 0) Then
        Return 0
    EndIf
    LineAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function LineAnimation__initFields%(this%)
    LineAnimation__uset_newLine(this, jr_newArray2(2, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineAnimation__uset_tempLine(this, jgetf_NULL_INT_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineAnimation__uset_line(this, jr_newArray2(2, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LineAnimation__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineAnimation__initFields(this)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LineAnimation__new_1%(p_basicColor%)
    Local this%
    LineAnimation__clinit()
    this = jnew(jcid_LineAnimation, jsize_LineAnimation)
    LineAnimation__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LineAnimation__m_init_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 0), 0, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 0), 1, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 1), 0, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 1), 1, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineAnimation__uset_tempLine(this, LineAnimation__uget_line(this))
    LineAnimation__uset_line(this, LineAnimation__uget_newLine(this))
    LineAnimation__uset_newLine(this, LineAnimation__uget_tempLine(this))
    Return 0
    Return 0
End Function
Function LineAnimation__m_setPosition_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 0), 0, jr_aget(jr_aget(LineAnimation__uget_line(this), 1), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 0), 1, jr_aget(jr_aget(LineAnimation__uget_line(this), 1), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 1), 0, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(LineAnimation__uget_newLine(this), 1), 1, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineAnimation__uset_tempLine(this, LineAnimation__uget_line(this))
    LineAnimation__uset_line(this, LineAnimation__uget_newLine(this))
    LineAnimation__uset_newLine(this, LineAnimation__uget_tempLine(this))
    Return 0
    Return 0
End Function
Function LineAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_currentLine%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_currentLine = LineAnimation__uget_line(this)
    jm_setBasicColorP3_3__hOOI(LineAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawLine_4__hUUUU(l_graphics, jr_aget(jr_aget(l_currentLine, 0), 0), jr_aget(jr_aget(l_currentLine, 0), 1), jr_aget(jr_aget(l_currentLine, 1), 0), jr_aget(jr_aget(l_currentLine, 1), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LineAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function LineAnimation__m_getBasicColorP_0%(this%)
    Return Animation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function LineAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

