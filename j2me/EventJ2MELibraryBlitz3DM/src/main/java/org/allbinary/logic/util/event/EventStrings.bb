; jpackage org.allbinary.logic.util.event
; jclass EventStrings extends Object
; jfield EventStrings PERFORMANCE_MESSAGE TOTAL_LISTENERS LISTENER_LABEL FIRE_EVENT
Global EventStrings__sinit% = 0
Global EventStrings__sv_instance% = 0
Function EventStrings__sget_instance%()
    EventStrings__clinit()
    Return EventStrings__sv_instance
    Return 0
End Function
Function EventStrings__sset_instance%(v%)
    EventStrings__clinit()
    EventStrings__sv_instance = v
    Return v
    Return 0
End Function
Function EventStrings__clinit%()
    If (EventStrings__sinit <> 0) Then
        Return 0
    EndIf
    EventStrings__sinit = 1
    Object__clinit()
    EventStrings__sv_instance = EventStrings__new_0()
    Return 0
    Return 0
End Function
Function EventStrings__initFields%(this%)
    EventStrings__uset_PERFORMANCE_MESSAGE(this, jr_str(jls_24e6e0ff3988abad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EventStrings__uset_TOTAL_LISTENERS(this, jr_str(jls_f4ad4d160800ff58))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EventStrings__uset_LISTENER_LABEL(this, jr_str(jls_fa7c998954452c4d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EventStrings__uset_FIRE_EVENT(this, jr_str(jls_0796617b15f2e371))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EventStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return EventStrings__initFields(this)
    Return 0
End Function
Function EventStrings__new_0%()
    Local this%
    EventStrings__clinit()
    this = jnew(jcid_EventStrings, jsize_EventStrings)
    EventStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EventStrings__s_getInstance_0%()
    EventStrings__clinit()
    Return EventStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0796617b15f2e371 "fireEvent"
; jstr jls_24e6e0ff3988abad "Use Custom onEvent Methods for needed optimization"
; jstr jls_f4ad4d160800ff58 "Total Listeners: "
; jstr jls_fa7c998954452c4d " Listener: "

