; jpackage org.allbinary.logic.communication.log
; jclass LogBuffer extends Object
; jfield LogBuffer logUtil logEntryVector
Global LogBuffer__sinit% = 0
Function LogBuffer__clinit%()
    If (LogBuffer__sinit <> 0) Then
        Return 0
    EndIf
    LogBuffer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogBuffer__initFields%(this%)
    LogBuffer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogBuffer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogBuffer__initFields(this)
    LogBuffer__uset_logEntryVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogBuffer__new_0%()
    Local this%
    LogBuffer__clinit()
    this = jnew(jcid_LogBuffer, jsize_LogBuffer)
    LogBuffer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogBuffer__m_add_1__pO%(this%, p_log%)
    Local l_log%
    l_log = p_log
    jm_add_1__hO(LogBuffer__uget_logEntryVector(this), l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogBuffer__m_logAll_0%(this%)
    Local l_size%, l_index%, jfirst_N68526%, l_log%
    l_size = jm_size_0(LogBuffer__uget_logEntryVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68526 = 1
    Repeat
        If (Not jfirst_N68526) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68526 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_log = jm_get_1__hI(LogBuffer__uget_logEntryVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putL_1__hO(LogBuffer__uget_logUtil(this), l_log)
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

