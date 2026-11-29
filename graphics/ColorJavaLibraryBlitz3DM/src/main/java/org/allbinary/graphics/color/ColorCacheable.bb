; jpackage org.allbinary.graphics.color
; jclass ColorCacheable extends Object implements CacheableInterface
; jfield ColorCacheable key color
Global ColorCacheable__sinit% = 0
Function ColorCacheable__clinit%()
    If (ColorCacheable__sinit <> 0) Then
        Return 0
    EndIf
    ColorCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ColorCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorCacheable__init_1%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorCacheable__initFields(this)
    ColorCacheable__uset_key(this, l_key)
    ColorCacheable__uset_color(this, Color__new_1(jm_intValue_0((l_key))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorCacheable__new_1%(p_key%)
    Local this%
    ColorCacheable__clinit()
    this = jnew(jcid_ColorCacheable, jsize_ColorCacheable)
    ColorCacheable__init_1(this, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorCacheable__m_getKey_0%(this%)
    Return ColorCacheable__uget_key(this)
    Return 0
    Return 0
End Function
Function ColorCacheable__m_getColor_0%(this%)
    Return ColorCacheable__uget_color(this)
    Return 0
    Return 0
End Function
Function ColorCacheable__m_setColor_1__pO%(this%, p_color%)
    Local l_color%
    l_color = p_color
    ColorCacheable__uset_color(this, l_color)
    Return 0
    Return 0
End Function

