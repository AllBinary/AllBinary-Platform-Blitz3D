; jpackage org.allbinary.media.image.comparison
; jclass ImageComparisonResult extends Object
; jfield ImageComparisonResult logUtil commonStrings bufferedImages name isSameHeight isSameWidth imageHeight imageWidth nonMatchingPixelVector frameOne frameTwo pixelsThatMatch pixelsIgnored tolerance matchingPercent
Global ImageComparisonResult__sinit% = 0
Function ImageComparisonResult__clinit%()
    If (ImageComparisonResult__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonResult__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonResult__initFields%(this%)
    ImageComparisonResult__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResult__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResult__uset_bufferedImages(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResult__uset_matchingPercent(this, jl2d(($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonResult__init_6%(this%, p_name%, p_bufferedImage%, p_bufferedImage2%, p_frameOne%, p_frameTwo%, p_tolerance%)
    Local l_name%, l_bufferedImage%, l_bufferedImage2%, l_frameOne%, l_frameTwo%, l_tolerance%
    Local l_imageHeight%, l_imageWidth%, jt_0%, l_imageUtil%
    l_name = p_name
    l_bufferedImage = p_bufferedImage
    l_bufferedImage2 = p_bufferedImage2
    l_frameOne = p_frameOne
    l_frameTwo = p_frameTwo
    l_tolerance = p_tolerance
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResult__initFields(this)
    ImageComparisonResult__uset_name(this, l_name)
    ImageComparisonResult__uset_nonMatchingPixelVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(ImageComparisonResult__uget_bufferedImages(this), 0, l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(ImageComparisonResult__uget_bufferedImages(this), 1, l_bufferedImage2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonResult__uset_frameOne(this, l_frameOne)
    ImageComparisonResult__uset_frameTwo(this, l_frameTwo)
    jm_setTolerance_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageHeight = jm_getHeight_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageWidth = jm_getWidth_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getHeight_0(l_bufferedImage) <> jm_getHeight_0(l_bufferedImage2)) Then
        ImageComparisonResult__uset_isSameHeight(this, 0)
        If (l_imageHeight > jm_getHeight_0(l_bufferedImage2)) Then
            l_imageHeight = jm_getHeight_0(l_bufferedImage2)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        ImageComparisonResult__uset_isSameHeight(this, 1)
    EndIf
    If (jm_getWidth_0(l_bufferedImage) <> jm_getWidth_0(l_bufferedImage2)) Then
        ImageComparisonResult__uset_isSameWidth(this, 0)
        If (l_imageWidth > jm_getWidth_0(l_bufferedImage2)) Then
            l_imageWidth = jm_getWidth_0(l_bufferedImage2)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        ImageComparisonResult__uset_isSameWidth(this, 1)
    EndIf
    ImageComparisonResult__uset_imageWidth(this, l_imageWidth)
    ImageComparisonResult__uset_imageHeight(this, l_imageHeight)
    jt_0 = (ImageComparisonResult__uget_isSameWidth(this) = 0)
    If Not jt_0 Then
        jt_0 = (ImageComparisonResult__uget_isSameHeight(this) = 0)
    EndIf
    If jt_0 Then
        l_imageUtil = ImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImageComparisonResult__uget_logUtil(this), jr_str(jls_af1adc671771a485), this, jgetf_CONSTRUCTOR(ImageComparisonResult__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImageComparisonResult__uget_logUtil(this), jr_concat(jr_str(jls_67346dcc279a8dfa), jm_toString_1__hO(l_imageUtil, l_bufferedImage)), this, jgetf_CONSTRUCTOR(ImageComparisonResult__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImageComparisonResult__uget_logUtil(this), jr_concat(jr_str(jls_7b874c4cf36924b6), jm_toString_1__hO(l_imageUtil, l_bufferedImage2)), this, jgetf_CONSTRUCTOR(ImageComparisonResult__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonResult__new_6%(p_name%, p_bufferedImage%, p_bufferedImage2%, p_frameOne%, p_frameTwo%, p_tolerance%)
    Local this%
    ImageComparisonResult__clinit()
    this = jnew(jcid_ImageComparisonResult, jsize_ImageComparisonResult)
    ImageComparisonResult__init_6(this, p_name, p_bufferedImage, p_bufferedImage2, p_frameOne, p_frameTwo, p_tolerance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonResult__m_getMatchingPercent_0%(this%)
    If (jf(ImageComparisonResult__uget_matchingPercent(this)) = jf(jl2d(($FFFFFFFF)))) Then
        ImageComparisonResult__uset_matchingPercent(this, jd((jf(jl2d(ImageComparisonResult__uget_pixelsThatMatch(this))) / jf(jl2d(((ImageComparisonResult__uget_imageWidth(this) * ImageComparisonResult__uget_imageHeight(this))))))))
    EndIf
    Return ImageComparisonResult__uget_matchingPercent(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_add_1__pO%(this%, p_pixel%)
    Local l_pixel%
    l_pixel = p_pixel
    jm_add_1__hO(ImageComparisonResult__uget_nonMatchingPixelVector(this), l_pixel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_getNonMatchingPixelVector_0%(this%)
    Return ImageComparisonResult__uget_nonMatchingPixelVector(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_toString_0%(this%)
    Return jm_toString_0(jm_appendfloat_1__hD(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b9d79a0f17fb1846)), ImageComparisonResult__uget_name(this)), jr_str(jls_99a84794d0f98c0b)), ImageComparisonResult__uget_pixelsThatMatch(this)), jr_str(jls_427a893201c9ac76)), jm_size_0(jm_getNonMatchingPixelVector_0(this))), jr_str(jls_c4f18b6698e0772e)), ImageComparisonResult__uget_pixelsIgnored(this)), jr_str(jls_f9a7efe68a639117)), jm_getMatchingPercent_0(this)))
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_getBufferedImages_0%(this%)
    Return ImageComparisonResult__uget_bufferedImages(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_getTolerance_0%(this%)
    Return ImageComparisonResult__uget_tolerance(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_setTolerance_1__pI%(this%, p_tolerance%)
    Local l_tolerance%
    l_tolerance = p_tolerance
    ImageComparisonResult__uset_tolerance(this, l_tolerance)
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_getFrameOne_0%(this%)
    Return ImageComparisonResult__uget_frameOne(this)
    Return 0
    Return 0
End Function
Function ImageComparisonResult__m_getFrameTwo_0%(this%)
    Return ImageComparisonResult__uget_frameTwo(this)
    Return 0
    Return 0
End Function
; jstr jls_427a893201c9ac76 "~000ANumber Of Non-Matching Pixels: "
; jstr jls_67346dcc279a8dfa "1: "
; jstr jls_7b874c4cf36924b6 "2: "
; jstr jls_99a84794d0f98c0b " Number Of Matching Pixels: "
; jstr jls_af1adc671771a485 "Images were not the same size? Most likely a resolution change."
; jstr jls_b9d79a0f17fb1846 "ImageComparisonInfo: "
; jstr jls_c4f18b6698e0772e "~000ANumber Of Pixels Ignored: "
; jstr jls_f9a7efe68a639117 "~000AMatching Percentage: "

