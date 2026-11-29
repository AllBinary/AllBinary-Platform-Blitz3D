; jpackage org.allbinary.input.automation.module.generic
; jclass CaptureWorkerUtil extends Object
; jfield CaptureWorkerUtil logUtil
Global CaptureWorkerUtil__sinit% = 0
Function CaptureWorkerUtil__clinit%()
    If (CaptureWorkerUtil__sinit <> 0) Then
        Return 0
    EndIf
    CaptureWorkerUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CaptureWorkerUtil__initFields%(this%)
    CaptureWorkerUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CaptureWorkerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CaptureWorkerUtil__initFields(this)
    Return 0
    Return 0
End Function
Function CaptureWorkerUtil__new_0%()
    Local this%
    CaptureWorkerUtil__clinit()
    this = jnew(jcid_CaptureWorkerUtil, jsize_CaptureWorkerUtil)
    CaptureWorkerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CaptureWorkerUtil__s_processProfileActionConditions_2__pOO%(p_vector%, p_frame%)
    Local l_vector%, l_frame%, l_logUtil%, l_commonStrings%, l_size%, l_index%, jfirst_N68287%
    Local l_profileActionConditionInterface%
    CaptureWorkerUtil__clinit()
    l_vector = p_vector
    l_frame = p_frame
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonStrings), jr_str(jls_3b31db39ff6ff39e), jr_str(jls_65651c74eaffb70f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68287 = 1
    Repeat
        If (Not jfirst_N68287) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68287 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_profileActionConditionInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_shouldProcess_1__hO(l_profileActionConditionInterface, l_frame) <> 0) Then
            jm_process_1__hO(l_profileActionConditionInterface, l_frame)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3b31db39ff6ff39e "CaptureWorkerUtil"
; jstr jls_65651c74eaffb70f "processProfileActionConditions"

