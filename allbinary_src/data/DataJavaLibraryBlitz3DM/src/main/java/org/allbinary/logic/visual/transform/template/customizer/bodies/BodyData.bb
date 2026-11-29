; jpackage org.allbinary.logic.visual.transform.template.customizer.bodies
; jclass BodyData extends Object
; jfield BodyData NAME VIEWNAMEKEY MIN
Global BodyData__sinit% = 0
Global BodyData__sv_instance% = 0
Function BodyData__sget_instance%()
    BodyData__clinit()
    Return BodyData__sv_instance
    Return 0
End Function
Function BodyData__sset_instance%(v%)
    BodyData__clinit()
    BodyData__sv_instance = v
    Return v
    Return 0
End Function
Function BodyData__clinit%()
    If (BodyData__sinit <> 0) Then
        Return 0
    EndIf
    BodyData__sinit = 1
    Object__clinit()
    BodyData__sv_instance = BodyData__new_0()
    Return 0
    Return 0
End Function
Function BodyData__initFields%(this%)
    BodyData__uset_NAME(this, jr_str(jls_f13b1734b924e9f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BodyData__uset_VIEWNAMEKEY(this, jr_str(jls_ac101b32dda4448c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BodyData__uset_MIN(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BodyData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BodyData__initFields(this)
    Return 0
    Return 0
End Function
Function BodyData__new_0%()
    Local this%
    BodyData__clinit()
    this = jnew(jcid_BodyData, jsize_BodyData)
    BodyData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BodyData__s_getInstance_0%()
    BodyData__clinit()
    Return BodyData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_ac101b32dda4448c "Body"
; jstr jls_f13b1734b924e9f5 "BODY_NAME"

