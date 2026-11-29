; jpackage org.allbinary.logic.util.cache
; jclass ImageCacheable extends Object
; jfield ImageCacheable name
Global ImageCacheable__sinit% = 0
Function ImageCacheable__clinit%()
    If (ImageCacheable__sinit <> 0) Then
        Return 0
    EndIf
    ImageCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageCacheable__initFields%(this%)
    ImageCacheable__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCacheable__init_2%(this%, p_name%, p_anyType%)
    Local l_name%, l_anyType%
    l_name = p_name
    l_anyType = p_anyType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheable__initFields(this)
    Return 0
    Return 0
End Function
Function ImageCacheable__new_2%(p_name%, p_anyType%)
    Local this%
    ImageCacheable__clinit()
    this = jnew(jcid_ImageCacheable, jsize_ImageCacheable)
    ImageCacheable__init_2(this, p_name, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCacheable__m_getKey_0%(this%)
    Return ImageCacheable__uget_name(this)
    Return 0
    Return 0
End Function
Function ImageCacheable__m_toString_0%(this%)
    Return ImageCacheable__uget_name(this)
    Return 0
    Return 0
End Function

