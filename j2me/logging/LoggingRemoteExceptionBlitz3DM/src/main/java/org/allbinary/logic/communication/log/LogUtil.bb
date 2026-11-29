; jpackage org.allbinary.logic.communication.log
; jclass LogUtil extends Object
; jfield LogUtil MESSAGE isFirstException timeDelayHelper abeClientInformation stringBuffer
Global LogUtil__sinit% = 0
Global LogUtil__sv_instance% = 0
Function LogUtil__sget_instance%()
    LogUtil__clinit()
    Return LogUtil__sv_instance
    Return 0
End Function
Function LogUtil__sset_instance%(v%)
    LogUtil__clinit()
    LogUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LogUtil__clinit%()
    If (LogUtil__sinit <> 0) Then
        Return 0
    EndIf
    LogUtil__sinit = 1
    Object__clinit()
    LogUtil__sv_instance = LogUtil__new_0()
    Return 0
    Return 0
End Function
Function LogUtil__initFields%(this%)
    LogUtil__uset_MESSAGE(this, jr_str(jls_78e731027d8fd50e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_isFirstException(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_timeDelayHelper(this, TimeDelayHelper__new_1(200000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_stringBuffer(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__s_getInstance_0%()
    LogUtil__clinit()
    Return LogUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LogUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__initFields(this)
    Return 0
    Return 0
End Function
Function LogUtil__new_0%()
    Local this%
    LogUtil__clinit()
    this = jnew(jcid_LogUtil, jsize_LogUtil)
    LogUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogUtil__m_putL_1__pO%(this%, p_log%)
    Local l_log%, l_specialMessage%, l_anyType%, l_functionName%, l_exception%
    l_log = p_log
    If (l_log = 0) Then
        Return 0
    EndIf
    l_specialMessage = jm_getSpecialMessage_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_anyType = jm_getObject_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_functionName = jm_getFunctionName_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_exception = jm_getThrowable_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_4__hSOSO(this, l_specialMessage, l_anyType, l_functionName, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_putF_3__pSOS%(this%, p_specialMessage%, p_anyType%, p_functionName%)
    Local l_specialMessage%, l_anyType%, l_functionName%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    Return 0
    Return 0
End Function
Function LogUtil__m_putFS_3__pSSS%(this%, p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    Return 0
    Return 0
End Function
Function LogUtil__m_put_4__pSOSO%(this%, p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, jt_0%, l_className%
    Local jt_1%, l_message%, l_hashtable%, jt_2%, l_e%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    If (l_exception <> 0) Then
        If (jm_compareTo_1__hS(jr_classNameOf(l_exception), jm_getName_0(jr_str(jls_2e97dbf00f5b9826))) = 0) Then
            Return 0
        EndIf
        If (jm_compareTo_1__hS(jr_classNameOf(l_exception), jm_getName_0(jr_str(jls_be3bf3cb01e0cae1))) = 0) Then
            Return 0
        EndIf
        jt_0 = (LogUtil__uget_isFirstException(this) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_isTimeTNT_0(LogUtil__uget_timeDelayHelper(this)) <> 0)
        EndIf
        If jt_0 Then
            l_className = jgetf_EMPTY(CommonStrings__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            LogUtil__uset_isFirstException(this, 0)
            jt_1 = (l_anyType <> 0)
            If jt_1 Then
                jt_1 = (jr_classNameOf(l_anyType) <> 0)
            EndIf
            If jt_1 Then
                l_className = jr_newString1(jr_classNameOf(l_anyType))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            l_message = jm_get_4__hSSSO(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Repeat
                jr_println(jr_str(jls_c2fe6c27f15e0adb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (LogUtil__uget_abeClientInformation(this) = 0) Then
                    jthrow(RuntimeException__new_0())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                l_hashtable = jm_toHashtable_0(LogUtil__uget_abeClientInformation(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_delete_2__hII(LogUtil__uget_stringBuffer(this), 0, jm_length_0(LogUtil__uget_stringBuffer(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(LogUtil__uget_stringBuffer(this), l_message)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(LogUtil__uget_stringBuffer(this), jgetf_SPACE(CommonSeps__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(LogUtil__uget_stringBuffer(this), jm_get_0(SpecialMessageUtil__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_hashtable, LogUtil__uget_MESSAGE(this), jm_toString_0(LogUtil__uget_stringBuffer(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_get_1__hO(XmlRpcRemoteLogClient__new_1(LogUtil__uget_abeClientInformation(this)), l_hashtable)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            Forever
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Throwable))
            EndIf
            If jt_2 Then
                l_e = jexc
                jexc = 0
                jr_println(jr_str(jls_b0d4998a26f5b574))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_printStackTrace_0(l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2e97dbf00f5b9826 "XmlRpcException"
; jstr jls_78e731027d8fd50e "message"
; jstr jls_b0d4998a26f5b574 "Exception"
; jstr jls_be3bf3cb01e0cae1 "IOException"
; jstr jls_c2fe6c27f15e0adb "Eeeek"

