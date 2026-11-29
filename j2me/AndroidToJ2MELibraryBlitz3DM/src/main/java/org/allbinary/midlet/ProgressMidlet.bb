; jpackage org.allbinary.midlet
; jclass ProgressMidlet extends AllBinaryMidlet
; jfield ProgressMidlet abeClientInformation
Global ProgressMidlet__sinit% = 0
Function ProgressMidlet__clinit%()
    If (ProgressMidlet__sinit <> 0) Then
        Return 0
    EndIf
    ProgressMidlet__sinit = 1
    AllBinaryMidlet__clinit()
    Return 0
    Return 0
End Function
Function ProgressMidlet__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProgressMidlet__init_1%(this%, p_clientInformationFactory%)
    Local l_clientInformationFactory%
    l_clientInformationFactory = p_clientInformationFactory
    AllBinaryMidlet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProgressMidlet__initFields(this)
    jm_init_2__hUS(Globals__s_getInstance_0(), jm_getClassClassLoader_1__hO(TsUtil__s_getInstance_0(), this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_preInit_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProgressMidlet__uset_abeClientInformation(this, jm_getInstance_0(l_clientInformationFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProgressMidlet__new_1%(p_clientInformationFactory%)
    Local this%
    ProgressMidlet__clinit()
    this = jnew(jcid_ProgressMidlet, jsize_ProgressMidlet)
    ProgressMidlet__init_1(this, p_clientInformationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProgressMidlet__m_preInit_0%(this%)
    Return 0
    Return 0
End Function
Function ProgressMidlet__m_exitProgress_1__pZ%(this%, p_isProgress%)
    Local l_isProgress%, l_processor%, l_primaryThreadPool%, l_runnable%, jt_0%, l_e%, jt_1%
    Local l_e2%
    l_isProgress = p_isProgress
    l_processor = jm_getExitInstance_1__hO(MidletExitProcessorFactory__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_primaryThreadPool = PrimaryThreadPool__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_runnable = ExitRunnable__new_3(this, l_processor, l_isProgress)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runTask_1__hO(l_primaryThreadPool, l_runnable)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ProgressMidlet__uget_logUtil(this), jgetf_EXCEPTION(ProgressMidlet__uget_commonStrings(this)), this, jr_str(jls_f24f62eeb789199b), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Repeat
            jm_process_0(l_processor)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e2 = jexc
            jexc = 0
            jm_put_4__hSOSU(ProgressMidlet__uget_logUtil(this), jgetf_EXCEPTION(ProgressMidlet__uget_commonStrings(this)), this, jr_str(jls_f24f62eeb789199b), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_f24f62eeb789199b "exit"

