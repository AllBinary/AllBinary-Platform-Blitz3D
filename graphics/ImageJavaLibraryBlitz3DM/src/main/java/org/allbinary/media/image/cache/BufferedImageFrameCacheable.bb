; jpackage org.allbinary.media.image.cache
; jclass BufferedImageFrameCacheable extends Object implements CacheableInterface
; jfield BufferedImageFrameCacheable frame bufferedImage
Global BufferedImageFrameCacheable__sinit% = 0
Function BufferedImageFrameCacheable__clinit%()
    If (BufferedImageFrameCacheable__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImageFrameCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__init_2%(this%, p_bufferedImage%, p_frame%)
    Local l_bufferedImage%, l_frame%
    l_bufferedImage = p_bufferedImage
    l_frame = p_frame
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedImageFrameCacheable__initFields(this)
    BufferedImageFrameCacheable__uset_frame(this, l_frame)
    jm_setBufferedImage_1__hO(this, l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__new_2%(p_bufferedImage%, p_frame%)
    Local this%
    BufferedImageFrameCacheable__clinit()
    this = jnew(jcid_BufferedImageFrameCacheable, jsize_BufferedImageFrameCacheable)
    BufferedImageFrameCacheable__init_2(this, p_bufferedImage, p_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImageFrameCacheable__m_getKey_0%(this%)
    Return BufferedImageFrameCacheable__uget_frame(this)
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__m_getBufferedImage_0%(this%)
    Return BufferedImageFrameCacheable__uget_bufferedImage(this)
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__m_setBufferedImage_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    BufferedImageFrameCacheable__uset_bufferedImage(this, l_bufferedImage)
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__m_getFrame_0%(this%)
    Return BufferedImageFrameCacheable__uget_frame(this)
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__m_setFrame_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    BufferedImageFrameCacheable__uset_frame(this, l_frame)
    Return 0
    Return 0
End Function
Function BufferedImageFrameCacheable__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_classNameOf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fcf7755a22a65754))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hO(l_stringBuffer, jm_getFrame_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_fcf7755a22a65754 " Frame: "

