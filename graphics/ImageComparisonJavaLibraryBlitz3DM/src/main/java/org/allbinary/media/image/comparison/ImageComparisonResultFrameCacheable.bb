; jpackage org.allbinary.media.image.comparison
; jclass ImageComparisonResultFrameCacheable extends Object implements CacheableInterface
; jfield ImageComparisonResultFrameCacheable frame imageComparisonResult
Global ImageComparisonResultFrameCacheable__sinit% = 0
Function ImageComparisonResultFrameCacheable__clinit%()
    If (ImageComparisonResultFrameCacheable__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonResultFrameCacheable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__init_2%(this%, p_imageComparisonResult%, p_frame%)
    Local l_imageComparisonResult%, l_frame%
    l_imageComparisonResult = p_imageComparisonResult
    l_frame = p_frame
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResultFrameCacheable__initFields(this)
    jm_setImageComparisonResult_1__hO(this, l_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResultFrameCacheable__uset_frame(this, l_frame)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__new_2%(p_imageComparisonResult%, p_frame%)
    Local this%
    ImageComparisonResultFrameCacheable__clinit()
    this = jnew(jcid_ImageComparisonResultFrameCacheable, jsize_ImageComparisonResultFrameCacheable)
    ImageComparisonResultFrameCacheable__init_2(this, p_imageComparisonResult, p_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__m_getKey_0%(this%)
    Return ImageComparisonResultFrameCacheable__uget_frame(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__m_getFrame_0%(this%)
    Return ImageComparisonResultFrameCacheable__uget_frame(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__m_setFrame_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    ImageComparisonResultFrameCacheable__uset_frame(this, l_frame)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__m_getImageComparisonResult_0%(this%)
    Return ImageComparisonResultFrameCacheable__uget_imageComparisonResult(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__m_setImageComparisonResult_1__pO%(this%, p_imageComparisonResult%)
    Local l_imageComparisonResult%
    l_imageComparisonResult = p_imageComparisonResult
    ImageComparisonResultFrameCacheable__uset_imageComparisonResult(this, l_imageComparisonResult)
    Return 0
    Return 0
End Function
Function ImageComparisonResultFrameCacheable__m_toString_0%(this%)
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

