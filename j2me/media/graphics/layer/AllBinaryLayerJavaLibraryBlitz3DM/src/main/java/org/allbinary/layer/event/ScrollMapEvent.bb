; jpackage org.allbinary.layer.event
; jclass ScrollMapEvent extends AllBinaryEventObject
; jfield ScrollMapEvent dx dy
Global ScrollMapEvent__sinit% = 0
Function ScrollMapEvent__clinit%()
    If (ScrollMapEvent__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapEvent__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollMapEvent__new_1%(p_anyType%)
    Local this%
    ScrollMapEvent__clinit()
    this = jnew(jcid_ScrollMapEvent, jsize_ScrollMapEvent)
    ScrollMapEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapEvent__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    ScrollMapEvent__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function ScrollMapEvent__m_getDx_0%(this%)
    Return ScrollMapEvent__uget_dx(this)
    Return 0
    Return 0
End Function
Function ScrollMapEvent__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    ScrollMapEvent__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function ScrollMapEvent__m_getDy_0%(this%)
    Return ScrollMapEvent__uget_dy(this)
    Return 0
    Return 0
End Function
Function ScrollMapEvent__m_setDxDy_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    ScrollMapEvent__uset_dx(this, l_dx)
    ScrollMapEvent__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function

