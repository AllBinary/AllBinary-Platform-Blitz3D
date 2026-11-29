; jpackage org.allbinary.media.image.comparison.motion
; jclass MotionRectangles extends Object
; jfield MotionRectangles name rectangleVector imageComparisonResult MAX_PIXEL_DISTANCE_THRESHOLD
Global MotionRectangles__sinit% = 0
Function MotionRectangles__clinit%()
    If (MotionRectangles__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectangles__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionRectangles__initFields%(this%)
    MotionRectangles__uset_MAX_PIXEL_DISTANCE_THRESHOLD(this, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangles__init_2%(this%, p_name%, p_imageComparisonResult%)
    Local l_name%, l_imageComparisonResult%
    l_name = p_name
    l_imageComparisonResult = p_imageComparisonResult
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectangles__initFields(this)
    MotionRectangles__uset_name(this, l_name)
    jm_setImageComparisonResult_1__hO(this, l_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVector_1__hO(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangles__new_2%(p_name%, p_imageComparisonResult%)
    Local this%
    MotionRectangles__clinit()
    this = jnew(jcid_MotionRectangles, jsize_MotionRectangles)
    MotionRectangles__init_2(this, p_name, p_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectangles__m_getVector_0%(this%)
    Return MotionRectangles__uget_rectangleVector(this)
    Return 0
    Return 0
End Function
Function MotionRectangles__m_setVector_1__pO%(this%, p_rectangleVector%)
    Local l_rectangleVector%
    l_rectangleVector = p_rectangleVector
    MotionRectangles__uset_rectangleVector(this, l_rectangleVector)
    Return 0
    Return 0
End Function
Function MotionRectangles__m_getName_0%(this%)
    Return MotionRectangles__uget_name(this)
    Return 0
    Return 0
End Function
Function MotionRectangles__m_getImageComparisonResult_0%(this%)
    Return MotionRectangles__uget_imageComparisonResult(this)
    Return 0
    Return 0
End Function
Function MotionRectangles__m_setImageComparisonResult_1__pO%(this%, p_imageComparisonResult%)
    Local l_imageComparisonResult%
    l_imageComparisonResult = p_imageComparisonResult
    MotionRectangles__uset_imageComparisonResult(this, l_imageComparisonResult)
    Return 0
    Return 0
End Function

