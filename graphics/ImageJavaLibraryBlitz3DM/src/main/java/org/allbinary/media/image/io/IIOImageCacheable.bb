; jpackage org.allbinary.media.image.io
; jclass IIOImageCacheable extends Object implements CacheableInterface
; jfield IIOImageCacheable key iioImage
Global IIOImageCacheable__sinit% = 0
Function IIOImageCacheable__clinit%()
    If (IIOImageCacheable__sinit <> 0) Then
        Return 0
    EndIf
    IIOImageCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IIOImageCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function IIOImageCacheable__init_1%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IIOImageCacheable__initFields(this)
    IIOImageCacheable__uset_key(this, l_key)
    Return 0
    Return 0
End Function
Function IIOImageCacheable__new_1%(p_key%)
    Local this%
    IIOImageCacheable__clinit()
    this = jnew(jcid_IIOImageCacheable, jsize_IIOImageCacheable)
    IIOImageCacheable__init_1(this, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IIOImageCacheable__m_getKey_0%(this%)
    Return IIOImageCacheable__uget_key(this)
    Return 0
    Return 0
End Function
Function IIOImageCacheable__m_setBufferedImage_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    jm_setIioImage_1__hO(this, IIOImage__new_3(l_bufferedImage, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IIOImageCacheable__m_getIioImage_0%(this%)
    Return IIOImageCacheable__uget_iioImage(this)
    Return 0
    Return 0
End Function
Function IIOImageCacheable__m_setIioImage_1__pO%(this%, p_iioImage%)
    Local l_iioImage%
    l_iioImage = p_iioImage
    IIOImageCacheable__uset_iioImage(this, l_iioImage)
    Return 0
    Return 0
End Function
Function IIOImageCacheable__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_classNameOf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2f021fe08dc730e1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2f021fe08dc730e1 " Reusable IIOImage"

