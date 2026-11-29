; jpackage org.allbinary.media.image.comparison
; jclass ImageComparator extends Object
; jfield ImageComparator imageComparatorConstraintsInterface
Global ImageComparator__sinit% = 0
Function ImageComparator__clinit%()
    If (ImageComparator__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageComparator__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageComparator__init_1%(this%, p_imageComparatorConstraintsInterface%)
    Local l_imageComparatorConstraintsInterface%
    l_imageComparatorConstraintsInterface = p_imageComparatorConstraintsInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparator__initFields(this)
    ImageComparator__uset_imageComparatorConstraintsInterface(this, l_imageComparatorConstraintsInterface)
    Return 0
    Return 0
End Function
Function ImageComparator__new_1%(p_imageComparatorConstraintsInterface%)
    Local this%
    ImageComparator__clinit()
    this = jnew(jcid_ImageComparator, jsize_ImageComparator)
    ImageComparator__init_1(this, p_imageComparatorConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparator__m_process_2__pOO%(this%, p_imageComparisonInfo%, p_point%)
    Local l_imageComparisonInfo%, l_point%, l_isCollsionWithAvoidRectangles%, l_rgb1%, l_rgb2%
    Local l_automaticCacheInterface%, l_colorInteger%, l_colorCacheable%, l_color%, l_colorInteger2%
    Local l_colorCacheable2%, l_color2%, jt_0%
    l_imageComparisonInfo = p_imageComparisonInfo
    l_point = p_point
    l_isCollsionWithAvoidRectangles = jm_isCollisionWithAvoidRectangles_1__hO(ImageComparator__uget_imageComparatorConstraintsInterface(this), l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isCollsionWithAvoidRectangles = 0) Then
        l_rgb1 = jm_getRGB_2__hII(jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 0), jm_getX_0(l_point), jm_getY_0(l_point))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rgb2 = jm_getRGB_2__hII(jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 1), jm_getX_0(l_point), jm_getY_0(l_point))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_automaticCacheInterface = ColorCacheFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_colorInteger = Integer__s_valueOf_1__hI(l_rgb1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_colorCacheable = jm_get_1__hO(l_automaticCacheInterface, l_colorInteger)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_color = jm_getColor_0(l_colorCacheable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_colorInteger2 = Integer__s_valueOf_1__hI(l_rgb2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_colorCacheable2 = jm_get_1__hO(l_automaticCacheInterface, l_colorInteger)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_color2 = jm_getColor_0(l_colorCacheable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_isColorAllowed_3__hIOO(ImageComparator__uget_imageComparatorConstraintsInterface(this), 0, l_point, l_color) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_isColorAllowed_3__hIOO(ImageComparator__uget_imageComparatorConstraintsInterface(this), 1, l_point, l_color2) <> 0)
        EndIf
        If jt_0 Then
            If (jr_iabs((l_rgb1 - l_rgb2)) <= jm_getTolerance_0(l_imageComparisonInfo)) Then
                jsetf_pixelsThatMatch(l_imageComparisonInfo, (jgetf_pixelsThatMatch(l_imageComparisonInfo) + 1))
            Else
                jm_add_1__hU(l_imageComparisonInfo, PixelDeltaFactory__s_getInstance_4__hIIII(jm_getX_0(l_point), jm_getY_0(l_point), l_rgb1, l_rgb2))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    Else
        jsetf_pixelsIgnored(l_imageComparisonInfo, (jgetf_pixelsIgnored(l_imageComparisonInfo) + 1))
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparator__m_compare_5__pOOOOI%(this%, p_bufferedImage1%, p_bufferedImage2%, p_frameOne%, p_frameTwo%, p_tolerance%)
    Local l_bufferedImage1%, l_bufferedImage2%, l_frameOne%, l_frameTwo%, l_tolerance%
    l_bufferedImage1 = p_bufferedImage1
    l_bufferedImage2 = p_bufferedImage2
    l_frameOne = p_frameOne
    l_frameTwo = p_frameTwo
    l_tolerance = p_tolerance
    Return jm_compare_6__hOOOOIS(this, l_bufferedImage1, l_bufferedImage2, l_frameOne, l_frameTwo, l_tolerance, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function ImageComparator__m_compare_6__pOOOOIS%(this%, p_bufferedImage1%, p_bufferedImage2%, p_frameOne%, p_frameTwo%, p_tolerance%, p_name%)
    Local l_bufferedImage1%, l_bufferedImage2%, l_frameOne%, l_frameTwo%, l_tolerance%, l_name%
    Local l_imageComparisonInfo%, l_indexY%, jfirst_N70214%, l_indexX%, jfirst_N70222%
    l_bufferedImage1 = p_bufferedImage1
    l_bufferedImage2 = p_bufferedImage2
    l_frameOne = p_frameOne
    l_frameTwo = p_frameTwo
    l_tolerance = p_tolerance
    l_name = p_name
    If ((l_bufferedImage1 = 0) Or (l_bufferedImage2 = 0)) Then
        jthrow(Exception__new_1(jr_str(jls_9cb8fb0b969e57f2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_imageComparisonInfo = ImageComparisonResult__new_6(l_name, l_bufferedImage1, l_bufferedImage2, l_frameOne, l_frameTwo, l_tolerance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_indexY = 0
    jfirst_N70214 = 1
    Repeat
        If (Not jfirst_N70214) Then
            l_indexY = (l_indexY + 1)
        EndIf
        jfirst_N70214 = 0
        If (Not (l_indexY < jgetf_imageHeight(l_imageComparisonInfo))) Then
            Exit
        EndIf
        l_indexX = 0
        jfirst_N70222 = 1
        Repeat
            If (Not jfirst_N70222) Then
                l_indexX = (l_indexX + 1)
            EndIf
            jfirst_N70222 = 0
            If (Not (l_indexX < jgetf_imageWidth(l_imageComparisonInfo))) Then
                Exit
            EndIf
            jm_process_2__hOU(this, l_imageComparisonInfo, jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_indexX, l_indexY))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_size_0(jm_getNonMatchingPixelVector_0(l_imageComparisonInfo)) > jm_getMaxNonMatchingPixelDeltas_0(ImageComparator__uget_imageComparatorConstraintsInterface(this))) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageComparisonInfo
    Return 0
    Return 0
End Function
; jstr jls_9cb8fb0b969e57f2 "Input images must not be null."

