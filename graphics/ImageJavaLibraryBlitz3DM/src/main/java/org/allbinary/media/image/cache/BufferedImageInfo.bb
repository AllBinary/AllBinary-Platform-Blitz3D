; jpackage org.allbinary.media.image.cache
; jclass BufferedImageInfo extends Object
; jfield BufferedImageInfo width height type
Global BufferedImageInfo__sinit% = 0
Function BufferedImageInfo__clinit%()
    If (BufferedImageInfo__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImageInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BufferedImageInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__init_3%(this%, p_width%, p_height%, p_type%)
    Local l_width%, l_height%, l_type%
    l_width = p_width
    l_height = p_height
    l_type = p_type
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedImageInfo__initFields(this)
    BufferedImageInfo__uset_width(this, l_width)
    BufferedImageInfo__uset_height(this, l_height)
    BufferedImageInfo__uset_type(this, l_type)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__new_3%(p_width%, p_height%, p_type%)
    Local this%
    BufferedImageInfo__clinit()
    this = jnew(jcid_BufferedImageInfo, jsize_BufferedImageInfo)
    BufferedImageInfo__init_3(this, p_width, p_height, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImageInfo__m_getWidth_0%(this%)
    Return BufferedImageInfo__uget_width(this)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    BufferedImageInfo__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__m_getHeight_0%(this%)
    Return BufferedImageInfo__uget_height(this)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    BufferedImageInfo__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__m_getType_0%(this%)
    Return BufferedImageInfo__uget_type(this)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__m_setType_1__pI%(this%, p_type%)
    Local l_type%
    l_type = p_type
    BufferedImageInfo__uset_type(this, l_type)
    Return 0
    Return 0
End Function
Function BufferedImageInfo__m_toString_0%(this%)
    Local l_commonLabels%, l_stringBuffer%
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_072581a0366c7ca4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getWidth_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_88e2548255c473af))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getType_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_072581a0366c7ca4 "BufferedImageInfo -"
; jstr jls_88e2548255c473af " Type: "

