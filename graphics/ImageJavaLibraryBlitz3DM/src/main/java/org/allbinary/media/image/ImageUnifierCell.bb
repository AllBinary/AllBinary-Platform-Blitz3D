; jpackage org.allbinary.media.image
; jclass ImageUnifierCell extends Object
; jfield ImageUnifierCell width height
Global ImageUnifierCell__sinit% = 0
Function ImageUnifierCell__clinit%()
    If (ImageUnifierCell__sinit <> 0) Then
        Return 0
    EndIf
    ImageUnifierCell__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageUnifierCell__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierCell__init_2%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierCell__initFields(this)
    jm_setWidth_1__hO(this, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHeight_1__hO(this, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierCell__new_2%(p_width%, p_height%)
    Local this%
    ImageUnifierCell__clinit()
    this = jnew(jcid_ImageUnifierCell, jsize_ImageUnifierCell)
    ImageUnifierCell__init_2(this, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierCell__m_getWidth_0%(this%)
    Return ImageUnifierCell__uget_width(this)
    Return 0
    Return 0
End Function
Function ImageUnifierCell__m_setWidth_1__pO%(this%, p_width%)
    Local l_width%
    l_width = p_width
    ImageUnifierCell__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function ImageUnifierCell__m_getHeight_0%(this%)
    Return ImageUnifierCell__uget_height(this)
    Return 0
    Return 0
End Function
Function ImageUnifierCell__m_setHeight_1__pO%(this%, p_height%)
    Local l_height%
    l_height = p_height
    ImageUnifierCell__uset_height(this, l_height)
    Return 0
    Return 0
End Function

