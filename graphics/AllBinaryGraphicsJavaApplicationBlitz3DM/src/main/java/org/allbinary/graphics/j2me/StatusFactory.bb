; jpackage org.allbinary.graphics.j2me
; jclass StatusFactory extends Object
; jfield StatusFactory logUtil SETSTATUS STATUS_LABEL
Global StatusFactory__sinit% = 0
Global StatusFactory__sv_instance% = 0
Function StatusFactory__sget_instance%()
    StatusFactory__clinit()
    Return StatusFactory__sv_instance
    Return 0
End Function
Function StatusFactory__sset_instance%(v%)
    StatusFactory__clinit()
    StatusFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StatusFactory__clinit%()
    If (StatusFactory__sinit <> 0) Then
        Return 0
    EndIf
    StatusFactory__sinit = 1
    Object__clinit()
    StatusFactory__sv_instance = StatusFactory__new_0()
    Return 0
    Return 0
End Function
Function StatusFactory__initFields%(this%)
    StatusFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StatusFactory__uset_SETSTATUS(this, jr_str(jls_37bfbdde861cda1a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StatusFactory__uset_STATUS_LABEL(this, jr_str(jls_b61406688e4a1806))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StatusFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StatusFactory__initFields(this)
    Return 0
End Function
Function StatusFactory__new_0%()
    Local this%
    StatusFactory__clinit()
    this = jnew(jcid_StatusFactory, jsize_StatusFactory)
    StatusFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StatusFactory__s_getInstance_0%()
    StatusFactory__clinit()
    Return StatusFactory__sget_instance()
    Return 0
    Return 0
End Function
Function StatusFactory__m_setStatusNoLog_1__pS%(this%, p_status%)
    Local l_status%
    l_status = p_status
    jm_setText_1__hS(MyFrame__sget_statusJLabel(), l_status)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StatusFactory__m_setStatus_1__pS%(this%, p_status%)
    Local l_status%
    l_status = p_status
    jm_setStatusNoLog_1__hS(this, l_status)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(StatusFactory__uget_logUtil(this), jr_concat(StatusFactory__uget_STATUS_LABEL(this), l_status), this, StatusFactory__uget_SETSTATUS(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_37bfbdde861cda1a "setStatus"
; jstr jls_b61406688e4a1806 "Status: "

