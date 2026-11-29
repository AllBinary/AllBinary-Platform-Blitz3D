; jpackage org.allbinary.media.image.search
; jclass ImageComparisonSearch extends Object
; jfield ImageComparisonSearch logUtil commonStrings isSameHeight isSameWidth pixelsThatMatch pixelsIgnored imageHeight imageWidth tolerance nonMatchingPixelVector bufferedImages matchingPercent
Global ImageComparisonSearch__sinit% = 0
Function ImageComparisonSearch__clinit%()
    If (ImageComparisonSearch__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearch__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__initFields%(this%)
    ImageComparisonSearch__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearch__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearch__uset_matchingPercent(this, jl2d(($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__init_3%(this%, p_bufferedImage%, p_bufferedImage2%, p_tolerance%)
    Local l_bufferedImage%, l_bufferedImage2%, l_tolerance%, jt_0%, l_imageUtil%
    l_bufferedImage = p_bufferedImage
    l_bufferedImage2 = p_bufferedImage2
    l_tolerance = p_tolerance
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearch__initFields(this)
    ImageComparisonSearch__uset_nonMatchingPixelVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBufferedImages_1__hA(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jm_getBufferedImages_0(this), 0, l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jm_getBufferedImages_0(this), 1, l_bufferedImage2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearch__uset_imageHeight(this, jm_getHeight_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearch__uset_imageWidth(this, jm_getWidth_0(l_bufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getHeight_0(l_bufferedImage) <> jm_getHeight_0(l_bufferedImage2)) Then
        ImageComparisonSearch__uset_isSameHeight(this, 0)
        If (ImageComparisonSearch__uget_imageHeight(this) > jm_getHeight_0(l_bufferedImage2)) Then
            ImageComparisonSearch__uset_imageHeight(this, jm_getHeight_0(l_bufferedImage2))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        ImageComparisonSearch__uset_isSameHeight(this, 1)
    EndIf
    If (jm_getWidth_0(l_bufferedImage) <> jm_getWidth_0(l_bufferedImage2)) Then
        ImageComparisonSearch__uset_isSameWidth(this, 0)
        If (ImageComparisonSearch__uget_imageWidth(this) > jm_getWidth_0(l_bufferedImage2)) Then
            ImageComparisonSearch__uset_imageWidth(this, jm_getWidth_0(l_bufferedImage2))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        ImageComparisonSearch__uset_isSameWidth(this, 1)
    EndIf
    jt_0 = (ImageComparisonSearch__uget_isSameWidth(this) = 0)
    If Not jt_0 Then
        jt_0 = (ImageComparisonSearch__uget_isSameHeight(this) = 0)
    EndIf
    If jt_0 Then
        l_imageUtil = ImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImageComparisonSearch__uget_logUtil(this), jr_str(jls_af1adc671771a485), this, jgetf_CONSTRUCTOR(ImageComparisonSearch__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImageComparisonSearch__uget_logUtil(this), jr_concat(jr_str(jls_67346dcc279a8dfa), jm_toString_1__hO(l_imageUtil, l_bufferedImage)), this, jgetf_CONSTRUCTOR(ImageComparisonSearch__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(ImageComparisonSearch__uget_logUtil(this), jr_concat(jr_str(jls_7b874c4cf36924b6), jm_toString_1__hO(l_imageUtil, l_bufferedImage2)), this, jgetf_CONSTRUCTOR(ImageComparisonSearch__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__new_3%(p_bufferedImage%, p_bufferedImage2%, p_tolerance%)
    Local this%
    ImageComparisonSearch__clinit()
    this = jnew(jcid_ImageComparisonSearch, jsize_ImageComparisonSearch)
    ImageComparisonSearch__init_3(this, p_bufferedImage, p_bufferedImage2, p_tolerance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonSearch__m_getMatchingPercent_0%(this%)
    If (jf(ImageComparisonSearch__uget_matchingPercent(this)) = jf(jl2d(($FFFFFFFF)))) Then
        ImageComparisonSearch__uset_matchingPercent(this, jd((jf(jl2d(ImageComparisonSearch__uget_pixelsThatMatch(this))) / jf(jl2d(((ImageComparisonSearch__uget_imageWidth(this) * ImageComparisonSearch__uget_imageHeight(this))))))))
    EndIf
    Return ImageComparisonSearch__uget_matchingPercent(this)
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_add_1__pO%(this%, p_pixel%)
    Local l_pixel%
    l_pixel = p_pixel
    jm_add_1__hO(ImageComparisonSearch__uget_nonMatchingPixelVector(this), l_pixel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_getNonMatchingPixelVector_0%(this%)
    Return ImageComparisonSearch__uget_nonMatchingPixelVector(this)
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_toString_0%(this%)
    Return jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_b9d79a0f17fb1846), jr_str(jls_99a84794d0f98c0b)), jr_strOfLong(ImageComparisonSearch__uget_pixelsThatMatch(this))), jr_str(jls_427a893201c9ac76)), jr_strOfLong(jm_size_0(jm_getNonMatchingPixelVector_0(this)))), jr_str(jls_c4f18b6698e0772e)), jr_strOfLong(ImageComparisonSearch__uget_pixelsIgnored(this))), jr_str(jls_f9a7efe68a639117)), jr_strOfFloat(jm_getMatchingPercent_0(this)))
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_getBufferedImages_0%(this%)
    Return ImageComparisonSearch__uget_bufferedImages(this)
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_setBufferedImages_1__pA%(this%, p_bufferedImages%)
    Local l_bufferedImages%
    l_bufferedImages = p_bufferedImages
    ImageComparisonSearch__uset_bufferedImages(this, l_bufferedImages)
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_getTolerance_0%(this%)
    Return ImageComparisonSearch__uget_tolerance(this)
    Return 0
    Return 0
End Function
Function ImageComparisonSearch__m_setTolerance_1__pI%(this%, p_tolerance%)
    Local l_tolerance%
    l_tolerance = p_tolerance
    ImageComparisonSearch__uset_tolerance(this, l_tolerance)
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

