; jpackage org.allbinary.thread
; jclass ThreadObjectUtil extends Object
; jfield ThreadObjectUtil NULL_PRIORITY_RUNNABLE
Global ThreadObjectUtil__sinit% = 0
Global ThreadObjectUtil__sv_instance% = 0
Function ThreadObjectUtil__sget_instance%()
    ThreadObjectUtil__clinit()
    Return ThreadObjectUtil__sv_instance
    Return 0
End Function
Function ThreadObjectUtil__sset_instance%(v%)
    ThreadObjectUtil__clinit()
    ThreadObjectUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ThreadObjectUtil__clinit%()
    If (ThreadObjectUtil__sinit <> 0) Then
        Return 0
    EndIf
    ThreadObjectUtil__sinit = 1
    Object__clinit()
    ThreadObjectUtil__sv_instance = ThreadObjectUtil__new_0()
    Return 0
    Return 0
End Function
Function ThreadObjectUtil__initFields%(this%)
    ThreadObjectUtil__uset_NULL_PRIORITY_RUNNABLE(this, NullPriorityRunnable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadObjectUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThreadObjectUtil__initFields(this)
    Return 0
End Function
Function ThreadObjectUtil__new_0%()
    Local this%
    ThreadObjectUtil__clinit()
    this = jnew(jcid_ThreadObjectUtil, jsize_ThreadObjectUtil)
    ThreadObjectUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreadObjectUtil__s_getInstance_0%()
    ThreadObjectUtil__clinit()
    Return ThreadObjectUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ThreadObjectUtil__m_notifyObject_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_notify_0(l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadObjectUtil__m_waitObject_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_wait_0(l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadObjectUtil__m_waitObjectFor_2__pOL%(this%, p_anyType%, p_delay%)
    Local l_anyType%, l_delay%
    l_anyType = p_anyType
    l_delay = p_delay
    jm_waitFor_2__hOL__xAny_long(TsUtil__s_getInstance_0(), l_anyType, l_delay)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadObjectUtil__m_processThread_1__pO%(this%, p_runnable%)
    Local l_runnable%, l_thread%
    l_runnable = p_runnable
    l_thread = Thread__new_1(l_runnable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_start_0(l_thread)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

