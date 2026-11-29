; jpackage org.allbinary.graphics.displayable
; jclass BaseScalable extends Object implements ScalableListener
Global BaseScalable__sinit% = 0
Function BaseScalable__clinit%()
    If (BaseScalable__sinit <> 0) Then
        Return 0
    EndIf
    BaseScalable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseScalable__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseScalable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseScalable__initFields(this)
    Return 0
End Function
Function BaseScalable__new_0%()
    Local this%
    BaseScalable__clinit()
    this = jnew(jcid_BaseScalable, jsize_BaseScalable)
    BaseScalable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseScalable__m_getRatio_1__pD%(this%, p_ratio%)
    Local l_ratio%
    l_ratio = p_ratio
    Return 1065353216
    Return 0
    Return 0
End Function
Function BaseScalable__m_getLeft_1__pI%(this%, p_xOffset%)
    Local l_xOffset%
    l_xOffset = p_xOffset
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function BaseScalable__m_getTop_1__pI%(this%, p_yOffset%)
    Local l_yOffset%
    l_yOffset = p_yOffset
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function BaseScalable__m_scale_1__pD%(this%, p_ratio%)
    Local l_ratio%
    l_ratio = p_ratio
    Return 0
    Return 0
End Function

