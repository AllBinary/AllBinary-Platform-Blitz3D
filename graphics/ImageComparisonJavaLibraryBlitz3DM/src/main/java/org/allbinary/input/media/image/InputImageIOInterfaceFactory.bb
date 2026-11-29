; jpackage org.allbinary.input.media.image
; jclass InputImageIOInterfaceFactory extends Object
Global InputImageIOInterfaceFactory__sinit% = 0
Function InputImageIOInterfaceFactory__clinit%()
    If (InputImageIOInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputImageIOInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputImageIOInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputImageIOInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputImageIOInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InputImageIOInterfaceFactory__new_0%()
    Local this%
    InputImageIOInterfaceFactory__clinit()
    this = jnew(jcid_InputImageIOInterfaceFactory, jsize_InputImageIOInterfaceFactory)
    InputImageIOInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputImageIOInterfaceFactory__s_getInstance_1__pO%(p_imageType%)
    Local l_imageType%
    InputImageIOInterfaceFactory__clinit()
    l_imageType = p_imageType
    If (l_imageType = InputImageType__sget_CAPTURE()) Then
        Return CapturedImageInputOutput__new_0()
    ElseIf (l_imageType = InputImageType__sget_COMPARISON()) Then
        Return ComparisonImageInputOutput__new_0()
    ElseIf (l_imageType = InputImageType__sget_MOTION()) Then
        Return MotionRectanglesImageInputOutput__new_0()
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_b8deb8879cad8808), jm_toString_0(l_imageType))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b8deb8879cad8808 "No ImageIOInterface for: "

