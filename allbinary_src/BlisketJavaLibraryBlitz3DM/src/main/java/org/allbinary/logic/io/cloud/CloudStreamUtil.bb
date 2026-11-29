; jpackage org.allbinary.logic.io
; jclass CloudStreamUtil extends Object
; jfield CloudStreamUtil logUtil
Global CloudStreamUtil__sinit% = 0
Global CloudStreamUtil__sv_instance% = 0
Function CloudStreamUtil__sget_instance%()
    CloudStreamUtil__clinit()
    Return CloudStreamUtil__sv_instance
    Return 0
End Function
Function CloudStreamUtil__sset_instance%(v%)
    CloudStreamUtil__clinit()
    CloudStreamUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CloudStreamUtil__clinit%()
    If (CloudStreamUtil__sinit <> 0) Then
        Return 0
    EndIf
    CloudStreamUtil__sinit = 1
    Object__clinit()
    CloudStreamUtil__sv_instance = CloudStreamUtil__new_0()
    Return 0
    Return 0
End Function
Function CloudStreamUtil__initFields%(this%)
    CloudStreamUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CloudStreamUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CloudStreamUtil__initFields(this)
    Return 0
End Function
Function CloudStreamUtil__new_0%()
    Local this%
    CloudStreamUtil__clinit()
    this = jnew(jcid_CloudStreamUtil, jsize_CloudStreamUtil)
    CloudStreamUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CloudStreamUtil__s_getInstance_0%()
    CloudStreamUtil__clinit()
    Return CloudStreamUtil__sget_instance()
    Return 0
    Return 0
End Function
Function CloudStreamUtil__m_getFile_1__pO%(this%, p_file%)
    Local l_file%, l_inputStream%, l_available%
    l_file = p_file
    l_inputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_available = jm_available_0(l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_available > 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CloudStreamUtil__uget_logUtil(this), jr_concat(jr_str(jls_82079be6ac0959e8), jr_strOfLong(l_available)), this, jr_str(jls_b01a53067920eb75))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
Function CloudStreamUtil__m_getFileAnyWhere_1__pO%(this%, p_file%)
    Local l_file%, l_inputStream%, l_available%
    l_file = p_file
    l_inputStream = AbFileLocalInputStream__new_1(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_available = jm_available_0(l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_available > 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CloudStreamUtil__uget_logUtil(this), jr_concat(jr_str(jls_a1d91d53e2b16268), jr_strOfLong(l_available)), this, jr_str(jls_b01a53067920eb75))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        l_inputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_available = jm_available_0(l_inputStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_available > 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(CloudStreamUtil__uget_logUtil(this), jr_concat(jr_str(jls_82079be6ac0959e8), jr_strOfLong(l_available)), this, jr_str(jls_b01a53067920eb75))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
Function CloudStreamUtil__m_getFileLocal_1__pO%(this%, p_file%)
    Local l_file%, l_inputStream%, l_available%
    l_file = p_file
    l_inputStream = AbFileLocalInputStream__new_1(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_available = jm_available_0(l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_available > 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CloudStreamUtil__uget_logUtil(this), jr_concat(jr_str(jls_a1d91d53e2b16268), jr_strOfLong(l_available)), this, jr_str(jls_b01a53067920eb75))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_inputStream
    Return 0
    Return 0
End Function
; jstr jls_82079be6ac0959e8 "Cloud File Bytes: "
; jstr jls_a1d91d53e2b16268 "Local File Bytes: "
; jstr jls_b01a53067920eb75 "processRequest()"

