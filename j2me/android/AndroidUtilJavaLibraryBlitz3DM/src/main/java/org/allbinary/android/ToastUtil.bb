; jpackage org.allbinary.android
; jclass ToastUtil extends Object
; jfield ToastUtil logUtil
Global ToastUtil__sinit% = 0
Global ToastUtil__sv_instance% = 0
Function ToastUtil__sget_instance%()
    ToastUtil__clinit()
    Return ToastUtil__sv_instance
    Return 0
End Function
Function ToastUtil__sset_instance%(v%)
    ToastUtil__clinit()
    ToastUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ToastUtil__clinit%()
    If (ToastUtil__sinit <> 0) Then
        Return 0
    EndIf
    ToastUtil__sinit = 1
    Object__clinit()
    ToastUtil__sv_instance = ToastUtil__new_0()
    Return 0
    Return 0
End Function
Function ToastUtil__initFields%(this%)
    ToastUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ToastUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ToastUtil__initFields(this)
    Return 0
End Function
Function ToastUtil__new_0%()
    Local this%
    ToastUtil__clinit()
    this = jnew(jcid_ToastUtil, jsize_ToastUtil)
    ToastUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ToastUtil__s_getInstance_0%()
    ToastUtil__clinit()
    Return ToastUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ToastUtil__m_makeToast_4__pOOSI%(this%, p_view%, p_context%, p_message%, p_time%)
    Local l_view%, l_context%, l_message%, l_time%
    l_view = p_view
    l_context = p_context
    l_message = p_message
    l_time = p_time
    jm_post_1__hO(l_view, MakeToast__new_3(l_context, l_message, l_time))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MakeToast extends Object implements Runnable
; jfield MakeToast context string time
; jouter MakeToast ToastUtil
Global MakeToast__sinit% = 0
Function MakeToast__clinit%()
    If (MakeToast__sinit <> 0) Then
        Return 0
    EndIf
    MakeToast__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MakeToast__initFields%(this%)
    Return 0
    Return 0
End Function
Function ToastUtil__init_3%(this%, p_context%, p_string%, p_time%)
    Local l_context%, l_string%, l_time%
    l_context = p_context
    l_string = p_string
    l_time = p_time
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ToastUtil__initFields(this)
    ToastUtil__uset_context(this, l_context)
    ToastUtil__uset_string(this, l_string)
    ToastUtil__uset_time(this, l_time)
    Return 0
    Return 0
End Function
Function ToastUtil__new_3%(p_context%, p_string%, p_time%)
    Local this%
    ToastUtil__clinit()
    this = jnew(jcid_ToastUtil, jsize_ToastUtil)
    ToastUtil__init_3(this, p_context, p_string, p_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ToastUtil__m_run_0%(this%)
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_show_0(Toast__s_makeText_3__hOSI(ToastUtil__uget_context(this), ToastUtil__uget_string(this), ToastUtil__uget_time(this)))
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

