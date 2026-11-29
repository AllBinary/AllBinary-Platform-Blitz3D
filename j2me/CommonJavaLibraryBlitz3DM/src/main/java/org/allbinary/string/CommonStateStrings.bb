; jpackage org.allbinary.string
; jclass CommonStateStrings extends Object
; jfield CommonStateStrings CONTEXT FINISH CREATE START RESTART RESUME PAUSE STOP DESTROY BIND ON_SAVE_INSTANCE_STATE ON_START_COMMAND
Global CommonStateStrings__sinit% = 0
Global CommonStateStrings__sv_instance% = 0
Function CommonStateStrings__sget_instance%()
    CommonStateStrings__clinit()
    Return CommonStateStrings__sv_instance
    Return 0
End Function
Function CommonStateStrings__sset_instance%(v%)
    CommonStateStrings__clinit()
    CommonStateStrings__sv_instance = v
    Return v
    Return 0
End Function
Function CommonStateStrings__clinit%()
    If (CommonStateStrings__sinit <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__sinit = 1
    Object__clinit()
    CommonStateStrings__sv_instance = CommonStateStrings__new_0()
    Return 0
    Return 0
End Function
Function CommonStateStrings__initFields%(this%)
    CommonStateStrings__uset_CONTEXT(this, jr_str(jls_aff4b95a6d3ef0ea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_FINISH(this, jr_str(jls_3248bc7547ce97b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_CREATE(this, jr_str(jls_482302d6ece95c8f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_START(this, jr_str(jls_5f371ea73e408fec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_RESTART(this, jr_str(jls_32dbbf058fc01105))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_RESUME(this, jr_str(jls_e0087a2e5a3411b1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_PAUSE(this, jr_str(jls_c29547226e199941))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_STOP(this, jr_str(jls_38d707a22b9c4811))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_DESTROY(this, jr_str(jls_2e3543c959da9582))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_BIND(this, jr_str(jls_1b47f8e70786fdaf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_ON_SAVE_INSTANCE_STATE(this, jr_str(jls_ac848e2ef4b7879f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonStateStrings__uset_ON_START_COMMAND(this, jr_str(jls_e1d2b5d398297f98))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonStateStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommonStateStrings__initFields(this)
    Return 0
End Function
Function CommonStateStrings__new_0%()
    Local this%
    CommonStateStrings__clinit()
    this = jnew(jcid_CommonStateStrings, jsize_CommonStateStrings)
    CommonStateStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommonStateStrings__s_getInstance_0%()
    CommonStateStrings__clinit()
    Return CommonStateStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_1b47f8e70786fdaf "onBind"
; jstr jls_2e3543c959da9582 "onDestroy"
; jstr jls_3248bc7547ce97b2 "finish"
; jstr jls_32dbbf058fc01105 "onRestart"
; jstr jls_38d707a22b9c4811 "onStop"
; jstr jls_482302d6ece95c8f "onCreate"
; jstr jls_5f371ea73e408fec "onStart"
; jstr jls_ac848e2ef4b7879f "onSaveInstanceState"
; jstr jls_aff4b95a6d3ef0ea "Context: "
; jstr jls_c29547226e199941 "onPause"
; jstr jls_e0087a2e5a3411b1 "onResume"
; jstr jls_e1d2b5d398297f98 "onStartCommand"

