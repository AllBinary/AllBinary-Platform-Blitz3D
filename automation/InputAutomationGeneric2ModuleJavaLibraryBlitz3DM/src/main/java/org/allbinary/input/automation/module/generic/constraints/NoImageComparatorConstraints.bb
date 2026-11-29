; jpackage org.allbinary.input.automation.module.generic.constraints
; jclass NoImageComparatorConstraints extends ImageComparatorConstraints
Global NoImageComparatorConstraints__sinit% = 0
Function NoImageComparatorConstraints__clinit%()
    If (NoImageComparatorConstraints__sinit <> 0) Then
        Return 0
    EndIf
    NoImageComparatorConstraints__sinit = 1
    ImageComparatorConstraints__clinit()
    Return 0
    Return 0
End Function
Function NoImageComparatorConstraints__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoImageComparatorConstraints__init_0%(this%)
    ImageComparatorConstraints__init_1(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoImageComparatorConstraints__initFields(this)
    jm_setMaxNonMatchingPixelDeltas_1__hI(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoImageComparatorConstraints__new_0%()
    Local this%
    NoImageComparatorConstraints__clinit()
    this = jnew(jcid_NoImageComparatorConstraints, jsize_NoImageComparatorConstraints)
    NoImageComparatorConstraints__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoImageComparatorConstraints__m_isColorAllowed_3__pIOO%(this%, p_frame%, p_point%, p_color%)
    Local l_frame%, l_point%, l_color%
    l_frame = p_frame
    l_point = p_point
    l_color = p_color
    Return 1
    Return 0
    Return 0
End Function
Function NoImageComparatorConstraints__m_isImageValid_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    Return 1
    Return 0
    Return 0
End Function

