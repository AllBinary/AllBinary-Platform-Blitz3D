; jpackage org.allbinary.input.automation.module
; jclass MotionRectangleConstraints extends Object implements MotionRectangleConstraintsInterface
; jfield MotionRectangleConstraints minDimension maxDimension maxMotionRectangles minArea
Global MotionRectangleConstraints__sinit% = 0
Function MotionRectangleConstraints__clinit%()
    If (MotionRectangleConstraints__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectangleConstraints__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectangleConstraints__initFields(this)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__new_0%()
    Local this%
    MotionRectangleConstraints__clinit()
    this = jnew(jcid_MotionRectangleConstraints, jsize_MotionRectangleConstraints)
    MotionRectangleConstraints__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectangleConstraints__m_getMinDimension_0%(this%)
    Return MotionRectangleConstraints__uget_minDimension(this)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_getMaxDimension_0%(this%)
    Return MotionRectangleConstraints__uget_maxDimension(this)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_isTooSmall_1__pO%(this%, p_rectangle%)
    Local l_rectangle%, jt_0%
    l_rectangle = p_rectangle
    jt_0 = (jgetf_width(l_rectangle) < jgetf_width(jm_getMinDimension_0(this)))
    If Not jt_0 Then
        jt_0 = (jgetf_height(l_rectangle) < jgetf_height(jm_getMinDimension_0(this)))
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_isAreaTooSmall_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    If ((jgetf_width(l_rectangle) * jgetf_height(l_rectangle)) < jm_getMinArea_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_isTooBig_1__pO%(this%, p_rectangle%)
    Local l_rectangle%, jt_0%
    l_rectangle = p_rectangle
    jt_0 = (jgetf_width(l_rectangle) > jgetf_width(jm_getMaxDimension_0(this)))
    If Not jt_0 Then
        jt_0 = (jgetf_height(l_rectangle) > jgetf_height(jm_getMaxDimension_0(this)))
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_isValid_3__pOOO%(this%, p_frame%, p_bufferedImage%, p_rectangle%)
    Local l_frame%, l_bufferedImage%, l_rectangle%
    l_frame = p_frame
    l_bufferedImage = p_bufferedImage
    l_rectangle = p_rectangle
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_setMinDimension_1__pO%(this%, p_minDimension%)
    Local l_minDimension%
    l_minDimension = p_minDimension
    MotionRectangleConstraints__uset_minDimension(this, l_minDimension)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_setMaxDimension_1__pO%(this%, p_maxDimension%)
    Local l_maxDimension%
    l_maxDimension = p_maxDimension
    MotionRectangleConstraints__uset_maxDimension(this, l_maxDimension)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_getMaxMotionRectangles_0%(this%)
    Return MotionRectangleConstraints__uget_maxMotionRectangles(this)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_setMaxMotionRectangles_1__pI%(this%, p_maxMotionRectangles%)
    Local l_maxMotionRectangles%
    l_maxMotionRectangles = p_maxMotionRectangles
    MotionRectangleConstraints__uset_maxMotionRectangles(this, l_maxMotionRectangles)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_getMinArea_0%(this%)
    Return MotionRectangleConstraints__uget_minArea(this)
    Return 0
    Return 0
End Function
Function MotionRectangleConstraints__m_setMinArea_1__pI%(this%, p_minArea%)
    Local l_minArea%
    l_minArea = p_minArea
    MotionRectangleConstraints__uset_minArea(this, l_minArea)
    Return 0
    Return 0
End Function

