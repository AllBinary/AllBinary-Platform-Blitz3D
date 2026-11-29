; jpackage org.allbinary.input.automation.module
; jclass ImageComparatorConstraints extends Object implements ImageComparatorConstraintsInterface
; jfield ImageComparatorConstraints logUtil avoidVector maxNonMatchingPixelDeltas doImageComparisonEveryNthFrame
Global ImageComparatorConstraints__sinit% = 0
Function ImageComparatorConstraints__clinit%()
    If (ImageComparatorConstraints__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparatorConstraints__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__initFields%(this%)
    ImageComparatorConstraints__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__init_1%(this%, p_doImageComparisonEveryNthFrame%)
    Local l_doImageComparisonEveryNthFrame%
    l_doImageComparisonEveryNthFrame = p_doImageComparisonEveryNthFrame
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparatorConstraints__initFields(this)
    ImageComparatorConstraints__uset_doImageComparisonEveryNthFrame(this, l_doImageComparisonEveryNthFrame)
    jm_setAvoidVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__new_1%(p_doImageComparisonEveryNthFrame%)
    Local this%
    ImageComparatorConstraints__clinit()
    this = jnew(jcid_ImageComparatorConstraints, jsize_ImageComparatorConstraints)
    ImageComparatorConstraints__init_1(this, p_doImageComparisonEveryNthFrame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparatorConstraints__m_getAvoidVector_0%(this%)
    Return ImageComparatorConstraints__uget_avoidVector(this)
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_isColorAllowed_3__pIOO%(this%, p_frame%, p_point%, p_color%)
    Local l_frame%, l_point%, l_color%
    l_frame = p_frame
    l_point = p_point
    l_color = p_color
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_isCollisionWithAvoidRectangles_1__pO%(this%, p_rectangle%)
    Local l_rectangle%, l_isCollsionWithAvoidRectangles%, l_avoidVector%, l_size%, l_index%
    Local jfirst_N69179%, l_avoidRectangle%
    l_rectangle = p_rectangle
    l_isCollsionWithAvoidRectangles = 0
    l_avoidVector = jm_getAvoidVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_avoidVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69179 = 1
    Repeat
        If (Not jfirst_N69179) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69179 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_avoidRectangle = jm_get_1__hI(l_avoidVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (RectangleCollisionUtil__s_isCollision_2__hOO(l_avoidRectangle, l_rectangle) <> 0) Then
            l_isCollsionWithAvoidRectangles = 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_isCollsionWithAvoidRectangles
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_isCollisionWithAvoidRectangles_1__pO%(this%, p_point%)
    Local l_point%, l_isCollsionWithAvoidRectangles%, l_avoidVector%, l_size%, l_index%, jfirst_N69566%
    Local l_avoidRectangle%
    l_point = p_point
    l_isCollsionWithAvoidRectangles = 0
    l_avoidVector = jm_getAvoidVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_avoidVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69566 = 1
    Repeat
        If (Not jfirst_N69566) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69566 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_avoidRectangle = jm_get_1__hI(l_avoidVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (RectangleCollisionUtil__s_isCollision_2__hOO(l_avoidRectangle, l_point) <> 0) Then
            l_isCollsionWithAvoidRectangles = 1
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_isCollsionWithAvoidRectangles
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_setAvoidVector_1__pO%(this%, p_avoidVector%)
    Local l_avoidVector%
    l_avoidVector = p_avoidVector
    ImageComparatorConstraints__uset_avoidVector(this, l_avoidVector)
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_getMaxNonMatchingPixelDeltas_0%(this%)
    Return ImageComparatorConstraints__uget_maxNonMatchingPixelDeltas(this)
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_setMaxNonMatchingPixelDeltas_1__pI%(this%, p_maxNonMatchingPixelDeltas%)
    Local l_maxNonMatchingPixelDeltas%
    l_maxNonMatchingPixelDeltas = p_maxNonMatchingPixelDeltas
    ImageComparatorConstraints__uset_maxNonMatchingPixelDeltas(this, l_maxNonMatchingPixelDeltas)
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_isFrameAllowed_1__pI%(this%, p_frame%)
    Local l_frame%, l_remainder%
    l_frame = p_frame
    l_remainder = (jirem(((l_frame + 1)), ImageComparatorConstraints__uget_doImageComparisonEveryNthFrame(this)))
    jm_putF_3__hSOS(ImageComparatorConstraints__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_fcf7755a22a65754), jr_strOfLong(l_frame)), jr_str(jls_5cf24eaa0f434e5c)), jr_strOfLong(l_remainder)), jr_str(jls_f54a69ebc369a9f6)), jr_strOfLong(ImageComparatorConstraints__uget_doImageComparisonEveryNthFrame(this))), this, jr_str(jls_9b2a0d13a86355e1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_remainder = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_isImageValid_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparatorConstraints__m_log_0%(this%)
    Local l_avoidVector%, l_size%, l_index%, jfirst_N70439%, l_avoidRectangle%
    l_avoidVector = jm_getAvoidVector_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_avoidVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70439 = 1
    Repeat
        If (Not jfirst_N70439) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70439 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_avoidRectangle = jm_get_1__hI(l_avoidVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageComparatorConstraints__uget_logUtil(this), jr_concat(jr_str(jls_c27698b15613d442), jr_strOf(l_avoidRectangle)), this, jr_str(jls_dc1d71bbb5c4d2a5))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5cf24eaa0f434e5c " remainder: "
; jstr jls_9b2a0d13a86355e1 "isCollisionWithAvoidRectangles"
; jstr jls_c27698b15613d442 "Avoid Rectangle: "
; jstr jls_dc1d71bbb5c4d2a5 "log"
; jstr jls_f54a69ebc369a9f6 " this.doImageComparisonEveryNthFrame: "
; jstr jls_fcf7755a22a65754 " Frame: "

