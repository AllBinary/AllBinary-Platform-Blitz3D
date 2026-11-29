; jpackage org.allbinary.media.image
; jclass ImageArrayRotationUtil extends Object
; jfield ImageArrayRotationUtil logUtil commonStrings TOTAL_ANGLE
Global ImageArrayRotationUtil__sinit% = 0
Global ImageArrayRotationUtil__sv_instance% = 0
Function ImageArrayRotationUtil__sget_instance%()
    ImageArrayRotationUtil__clinit()
    Return ImageArrayRotationUtil__sv_instance
    Return 0
End Function
Function ImageArrayRotationUtil__sset_instance%(v%)
    ImageArrayRotationUtil__clinit()
    ImageArrayRotationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageArrayRotationUtil__clinit%()
    If (ImageArrayRotationUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationUtil__sinit = 1
    Object__clinit()
    ImageArrayRotationUtil__sv_instance = ImageArrayRotationUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageArrayRotationUtil__initFields%(this%)
    ImageArrayRotationUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationUtil__uset_TOTAL_ANGLE(this, jr_str(jls_6f5700946b0fd7b6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayRotationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageArrayRotationUtil__initFields(this)
    Return 0
End Function
Function ImageArrayRotationUtil__new_0%()
    Local this%
    ImageArrayRotationUtil__clinit()
    this = jnew(jcid_ImageArrayRotationUtil, jsize_ImageArrayRotationUtil)
    ImageArrayRotationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayRotationUtil__s_getInstance_0%()
    ImageArrayRotationUtil__clinit()
    Return ImageArrayRotationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageArrayRotationUtil__m_process_3__pOSO%(this%, p_imageProcessorInput%, p_input%, p_visitor%)
    Local l_imageProcessorInput%, l_input%, l_visitor%, l_totalAngle%, l_generatedBufferedImage%
    Local l_bufferedImageArray%, l_index%, jfirst_N68476%
    l_imageProcessorInput = p_imageProcessorInput
    l_input = p_input
    l_visitor = p_visitor
    l_totalAngle = 0
    If (l_input = jgetf_UP(ImageArrayRotationUtil__uget_commonStrings(this))) Then
        l_totalAngle = Integer__s_valueOf_1__hI(($FFFFFFA6))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_input = jgetf_DOWN(ImageArrayRotationUtil__uget_commonStrings(this))) Then
        l_totalAngle = Integer__s_valueOf_1__hI(90)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_totalAngle = Integer__s_valueOfString_1(l_input)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_generatedBufferedImage = 0
    l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68476 = 1
    Repeat
        If (Not jfirst_N68476) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68476 = 0
        If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageArrayRotationUtil__uget_logUtil(this), jr_concat(ImageArrayRotationUtil__uget_TOTAL_ANGLE(this), jr_strOf(l_totalAngle)), this, jgetf_RUN(ImageArrayRotationUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_generatedBufferedImage = jm_getRotatedImage_2__hOI(ImageJ2SERotationUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, l_index), jm_intValue_0(l_totalAngle))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_visit_3__hOSI(l_visitor, l_generatedBufferedImage, l_input, l_index)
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
; jstr jls_6f5700946b0fd7b6 "totalAngle: "

