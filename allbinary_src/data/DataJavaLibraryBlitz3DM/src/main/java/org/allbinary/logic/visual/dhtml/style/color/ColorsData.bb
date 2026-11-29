; jpackage org.allbinary.logic.visual.dhtml.style.color
; jclass ColorsData extends Object
; jfield ColorsData NAME
Global ColorsData__sinit% = 0
Global ColorsData__sv_instance% = 0
Function ColorsData__sget_instance%()
    ColorsData__clinit()
    Return ColorsData__sv_instance
    Return 0
End Function
Function ColorsData__sset_instance%(v%)
    ColorsData__clinit()
    ColorsData__sv_instance = v
    Return v
    Return 0
End Function
Function ColorsData__clinit%()
    If (ColorsData__sinit <> 0) Then
        Return 0
    EndIf
    ColorsData__sinit = 1
    Object__clinit()
    ColorsData__sv_instance = ColorsData__new_0()
    Return 0
    Return 0
End Function
Function ColorsData__initFields%(this%)
    ColorsData__uset_NAME(this, jr_str(jls_db825e9bc27ac632))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorsData__s_getInstance_0%()
    ColorsData__clinit()
    Return ColorsData__sget_instance()
    Return 0
    Return 0
End Function
Function ColorsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorsData__initFields(this)
    Return 0
    Return 0
End Function
Function ColorsData__new_0%()
    Local this%
    ColorsData__clinit()
    this = jnew(jcid_ColorsData, jsize_ColorsData)
    ColorsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_db825e9bc27ac632 "COLORS_NAME"

