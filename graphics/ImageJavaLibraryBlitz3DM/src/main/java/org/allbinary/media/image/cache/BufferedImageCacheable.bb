; jpackage org.allbinary.media.image.cache
; jclass BufferedImageCacheable extends Object implements CacheableInterface
; jfield BufferedImageCacheable key bufferedImage
Global BufferedImageCacheable__sinit% = 0
Function BufferedImageCacheable__clinit%()
    If (BufferedImageCacheable__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImageCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BufferedImageCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedImageCacheable__init_1%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedImageCacheable__initFields(this)
    BufferedImageCacheable__uset_key(this, l_key)
    jm_setBufferedImage_1__hO(this, BufferedImage__new_3(jm_getWidth_0(l_key), jm_getHeight_0(l_key), jm_getType_0(l_key)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedImageCacheable__new_1%(p_key%)
    Local this%
    BufferedImageCacheable__clinit()
    this = jnew(jcid_BufferedImageCacheable, jsize_BufferedImageCacheable)
    BufferedImageCacheable__init_1(this, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImageCacheable__m_getKey_0%(this%)
    Return BufferedImageCacheable__uget_key(this)
    Return 0
    Return 0
End Function
Function BufferedImageCacheable__m_getBufferedImage_0%(this%)
    Return BufferedImageCacheable__uget_bufferedImage(this)
    Return 0
    Return 0
End Function
Function BufferedImageCacheable__m_setBufferedImage_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    BufferedImageCacheable__uset_bufferedImage(this, l_bufferedImage)
    Return 0
    Return 0
End Function
Function BufferedImageCacheable__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_classNameOf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7215ee9c7d9dc229))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getKey_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_7215ee9c7d9dc229 " "

