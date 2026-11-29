; jpackage org.allbinary.thread
; jclass ThreadPoolStrings extends Object
; jfield ThreadPoolStrings ADD_TASK START_TASK COMPLETE_TASK
Global ThreadPoolStrings__sinit% = 0
Global ThreadPoolStrings__sv_instance% = 0
Function ThreadPoolStrings__sget_instance%()
    ThreadPoolStrings__clinit()
    Return ThreadPoolStrings__sv_instance
    Return 0
End Function
Function ThreadPoolStrings__sset_instance%(v%)
    ThreadPoolStrings__clinit()
    ThreadPoolStrings__sv_instance = v
    Return v
    Return 0
End Function
Function ThreadPoolStrings__clinit%()
    If (ThreadPoolStrings__sinit <> 0) Then
        Return 0
    EndIf
    ThreadPoolStrings__sinit = 1
    Object__clinit()
    ThreadPoolStrings__sv_instance = ThreadPoolStrings__new_0()
    Return 0
    Return 0
End Function
Function ThreadPoolStrings__initFields%(this%)
    ThreadPoolStrings__uset_ADD_TASK(this, jr_str(jls_15fbd33f59ea96a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPoolStrings__uset_START_TASK(this, jr_str(jls_28e8bcad77e33b02))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPoolStrings__uset_COMPLETE_TASK(this, jr_str(jls_9d63d2cdaf72b247))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPoolStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThreadPoolStrings__initFields(this)
    Return 0
End Function
Function ThreadPoolStrings__new_0%()
    Local this%
    ThreadPoolStrings__clinit()
    this = jnew(jcid_ThreadPoolStrings, jsize_ThreadPoolStrings)
    ThreadPoolStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreadPoolStrings__s_getInstance_0%()
    ThreadPoolStrings__clinit()
    Return ThreadPoolStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_15fbd33f59ea96a0 "addTask"
; jstr jls_28e8bcad77e33b02 "Started Task: "
; jstr jls_9d63d2cdaf72b247 "Completed Task: "

