; jpackage org.allbinary.input.automation.module.generic
; jclass GenericProfileCaptureWorkerFactory extends Object
Global GenericProfileCaptureWorkerFactory__sinit% = 0
Function GenericProfileCaptureWorkerFactory__clinit%()
    If (GenericProfileCaptureWorkerFactory__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileCaptureWorkerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GenericProfileCaptureWorkerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileCaptureWorkerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileCaptureWorkerFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileCaptureWorkerFactory__new_0%()
    Local this%
    GenericProfileCaptureWorkerFactory__clinit()
    this = jnew(jcid_GenericProfileCaptureWorkerFactory, jsize_GenericProfileCaptureWorkerFactory)
    GenericProfileCaptureWorkerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileCaptureWorkerFactory__s_getInstance_1__pO%(p_genericProfile%)
    Local l_genericProfile%, l_vector%, l_size%, l_index%, jfirst_N68048%, l_genericProfileDataWorkerType%
    GenericProfileCaptureWorkerFactory__clinit()
    l_genericProfile = p_genericProfile
    l_vector = jm_getGenericProfileDataWorkerTypeVector_0(l_genericProfile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68048 = 1
    Repeat
        If (Not jfirst_N68048) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68048 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_genericProfileDataWorkerType = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_SCREEN_CAPTURE()) Then
            Return ScreenCaptureImagesWorker__new_0()
        ElseIf (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_SAVED_CAPTURE()) Then
            Return SavedCaptureImagesWorker__new_1(l_genericProfileDataWorkerType)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_str(jls_37b5eda8c818f19d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_37b5eda8c818f19d "No CaptureWorkerInterface specified in GenericProfile"

