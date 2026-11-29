; jpackage org.allbinary.input.automation.module.generic.constraints
; jclass NoMotionRectangleConstraints extends MotionRectangleConstraints
Global NoMotionRectangleConstraints__sinit% = 0
Function NoMotionRectangleConstraints__clinit%()
    If (NoMotionRectangleConstraints__sinit <> 0) Then
        Return 0
    EndIf
    NoMotionRectangleConstraints__sinit = 1
    MotionRectangleConstraints__clinit()
    Return 0
    Return 0
End Function
Function NoMotionRectangleConstraints__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoMotionRectangleConstraints__init_0%(this%)
    MotionRectangleConstraints__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoMotionRectangleConstraints__initFields(this)
    jm_setMinDimension_1__hO(this, Dimension__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinArea_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxDimension_1__hO(this, Dimension__new_2(Integer__sget_MAX_VALUE(), Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxMotionRectangles_1__hI(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoMotionRectangleConstraints__new_0%()
    Local this%
    NoMotionRectangleConstraints__clinit()
    this = jnew(jcid_NoMotionRectangleConstraints, jsize_NoMotionRectangleConstraints)
    NoMotionRectangleConstraints__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoMotionRectangleConstraints__m_isValid_3__pOOO%(this%, p_frame%, p_bufferedImage%, p_rectangle%)
    Local l_frame%, l_bufferedImage%, l_rectangle%
    l_frame = p_frame
    l_bufferedImage = p_bufferedImage
    l_rectangle = p_rectangle
    Return 1
    Return 0
    Return 0
End Function

