; jpackage org.allbinary.logic.communication.log
; jclass GuiLog extends Object
; jfield GuiLog logFormatUtil commonStrings
Global GuiLog__sinit% = 0
Global GuiLog__sv_instance% = 0
Function GuiLog__sget_instance%()
    GuiLog__clinit()
    Return GuiLog__sv_instance
    Return 0
End Function
Function GuiLog__sset_instance%(v%)
    GuiLog__clinit()
    GuiLog__sv_instance = v
    Return v
    Return 0
End Function
Function GuiLog__clinit%()
    If (GuiLog__sinit <> 0) Then
        Return 0
    EndIf
    GuiLog__sinit = 1
    Object__clinit()
    GuiLog__sv_instance = GuiLog__new_0()
    Return 0
    Return 0
End Function
Function GuiLog__initFields%(this%)
    GuiLog__uset_logFormatUtil(this, LogFormatUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GuiLog__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GuiLog__s_getInstance_0%()
    GuiLog__clinit()
    Return GuiLog__sget_instance()
    Return 0
    Return 0
End Function
Function GuiLog__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GuiLog__initFields(this)
    Return 0
    Return 0
End Function
Function GuiLog__new_0%()
    Local this%
    GuiLog__clinit()
    this = jnew(jcid_GuiLog, jsize_GuiLog)
    GuiLog__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GuiLog__m_showDialog_1__pS%(this%, p_msg%)
    Local l_msg%, l_error%, l_size%, l_x%, l_y%
    l_msg = p_msg
    l_error = JDialog__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = (jm_length_0(l_msg) * 9)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = l_size
    If (l_x > 550) Then
        l_x = 550
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(l_error), GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 255) Then
        l_y = 550
        jm_setSize_2__hII(l_error, l_x, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(jm_getContentPane_0(l_error), JScrollPane__new_1(JTextArea__new_1(l_msg)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_size > 0) Then
        l_y = 50
        jm_setSize_2__hII(l_error, l_x, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(jm_getContentPane_0(l_error), JScrollPane__new_1(JLabel__new_1(l_msg)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_show_0(l_error)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GuiLog__m_put_3__pSOS%(this%, p_specialMessage%, p_anyType%, p_functionName%)
    Local l_specialMessage%, l_anyType%, l_functionName%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    Return jm_put_4__hSOSN(this, l_specialMessage, l_anyType, l_functionName, 0)
    Return 0
    Return 0
End Function
Function GuiLog__m_put_4__pSOSO%(this%, p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, l_data%, jt_0%, l_e%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    Repeat
        l_data = jm_get_4__hSSSO(GuiLog__uget_logFormatUtil(this), l_specialMessage, jr_classNameOf(l_anyType), l_functionName, l_exception)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_showDialog_1__hS(this, l_data)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(l_data)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_data
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(GuiLog__uget_commonStrings(this)), this, jr_str(jls_8e13ffc9fd9d6a67), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jr_str(jls_1cdb61286858f343)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GuiLog__m_put_3__pSSS%(this%, p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    Return jm_put_4__hSSSN(this, l_specialMessage, l_className, l_functionName, 0)
    Return 0
    Return 0
End Function
Function GuiLog__m_put_4__pSSSO%(this%, p_specialMessage%, p_className%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_className%, l_functionName%, l_exception%, l_data%, jt_0%, l_e%
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_exception = p_exception
    Repeat
        l_data = jm_get_4__hSSSO(GuiLog__uget_logFormatUtil(this), l_specialMessage, l_className, l_functionName, l_exception)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_showDialog_1__hS(this, l_data)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(l_data)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_data
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(GuiLog__uget_commonStrings(this)), this, jr_str(jls_8e13ffc9fd9d6a67), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jr_str(jls_1cdb61286858f343)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1cdb61286858f343 "Logging Error"
; jstr jls_8e13ffc9fd9d6a67 "put"

