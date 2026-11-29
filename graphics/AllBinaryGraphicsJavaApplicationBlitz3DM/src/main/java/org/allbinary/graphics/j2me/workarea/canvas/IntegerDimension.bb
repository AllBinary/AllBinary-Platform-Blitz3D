; jpackage org.allbinary.graphics.j2me.workarea.canvas
; jclass IntegerDimension extends Object
; jfield IntegerDimension width height
Global IntegerDimension__sinit% = 0
Function IntegerDimension__clinit%()
    If (IntegerDimension__sinit <> 0) Then
        Return 0
    EndIf
    IntegerDimension__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IntegerDimension__initFields%(this%)
    Return 0
    Return 0
End Function
Function IntegerDimension__init_2%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IntegerDimension__initFields(this)
    jm_setWidth_1__hI(this, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHeight_1__hI(this, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IntegerDimension__new_2%(p_width%, p_height%)
    Local this%
    IntegerDimension__clinit()
    this = jnew(jcid_IntegerDimension, jsize_IntegerDimension)
    IntegerDimension__init_2(this, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IntegerDimension__m_getWidth_0%(this%)
    Return IntegerDimension__uget_width(this)
    Return 0
    Return 0
End Function
Function IntegerDimension__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    IntegerDimension__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function IntegerDimension__m_getHeight_0%(this%)
    Return IntegerDimension__uget_height(this)
    Return 0
    Return 0
End Function
Function IntegerDimension__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    IntegerDimension__uset_height(this, l_height)
    Return 0
    Return 0
End Function

