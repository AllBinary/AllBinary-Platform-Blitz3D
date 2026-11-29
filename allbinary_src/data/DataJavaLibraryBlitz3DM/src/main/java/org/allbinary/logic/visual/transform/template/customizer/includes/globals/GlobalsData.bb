; jpackage org.allbinary.logic.visual.transform.template.customizer.includes.globals
; jclass GlobalsData extends Object
Global GlobalsData__sinit% = 0
Global GlobalsData__sv_NAME% = 0
Function GlobalsData__sget_NAME%()
    GlobalsData__clinit()
    Return GlobalsData__sv_NAME
    Return 0
End Function
Function GlobalsData__sset_NAME%(v%)
    GlobalsData__clinit()
    GlobalsData__sv_NAME = v
    Return v
    Return 0
End Function
Function GlobalsData__clinit%()
    If (GlobalsData__sinit <> 0) Then
        Return 0
    EndIf
    GlobalsData__sinit = 1
    Object__clinit()
    GlobalsData__sv_NAME = jr_str(jls_35f21e02eaee746d)
    Return 0
    Return 0
End Function
Function GlobalsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GlobalsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GlobalsData__initFields(this)
    Return 0
    Return 0
End Function
Function GlobalsData__new_0%()
    Local this%
    GlobalsData__clinit()
    this = jnew(jcid_GlobalsData, jsize_GlobalsData)
    GlobalsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_35f21e02eaee746d "GLOBALS_NAME"

