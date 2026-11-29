; jpackage org.allbinary.graphics
; jclass Rectangle extends Object
; jfield Rectangle point width height
Global Rectangle__sinit% = 0
Function Rectangle__clinit%()
    If (Rectangle__sinit <> 0) Then
        Return 0
    EndIf
    Rectangle__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Rectangle__initFields%(this%)
    Return 0
    Return 0
End Function
Function Rectangle__init_3%(this%, p_point%, p_width%, p_height%)
    Local l_point%, l_width%, l_height%
    l_point = p_point
    l_width = p_width
    l_height = p_height
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Rectangle__initFields(this)
    Rectangle__uset_point(this, l_point)
    Rectangle__uset_width(this, l_width)
    Rectangle__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function Rectangle__new_3%(p_point%, p_width%, p_height%)
    Local this%
    Rectangle__clinit()
    this = jnew(jcid_Rectangle, jsize_Rectangle)
    Rectangle__init_3(this, p_point, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Rectangle__m_getPoint_0%(this%)
    Return Rectangle__uget_point(this)
    Return 0
    Return 0
End Function
Function Rectangle__m_setPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    Rectangle__uset_point(this, l_point)
    Return 0
    Return 0
End Function
Function Rectangle__m_getMaxX_0%(this%)
    Return (jm_getX_0(Rectangle__uget_point(this)) + Rectangle__uget_width(this))
    Return 0
    Return 0
End Function
Function Rectangle__m_getMaxY_0%(this%)
    Return (jm_getY_0(Rectangle__uget_point(this)) + Rectangle__uget_height(this))
    Return 0
    Return 0
End Function
Function Rectangle__m_getWidth_0%(this%)
    Return Rectangle__uget_width(this)
    Return 0
    Return 0
End Function
Function Rectangle__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    Rectangle__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function Rectangle__m_getHeight_0%(this%)
    Return Rectangle__uget_height(this)
    Return 0
    Return 0
End Function
Function Rectangle__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    Rectangle__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function Rectangle__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getPoint_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getWidth_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_904008a1fdad4363))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMaxX_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_87c253b91e692cbf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getMaxY_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_87c253b91e692cbf " MaxY: "
; jstr jls_904008a1fdad4363 " MaxX: "

