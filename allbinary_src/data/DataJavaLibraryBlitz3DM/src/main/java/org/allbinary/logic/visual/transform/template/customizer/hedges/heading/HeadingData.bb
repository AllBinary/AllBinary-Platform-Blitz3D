; jpackage org.allbinary.logic.visual.transform.template.customizer.hedges.heading
; jclass HeadingData extends Object
Global HeadingData__sinit% = 0
Global HeadingData__sv_NAME% = 0
Function HeadingData__sget_NAME%()
    HeadingData__clinit()
    Return HeadingData__sv_NAME
    Return 0
End Function
Function HeadingData__sset_NAME%(v%)
    HeadingData__clinit()
    HeadingData__sv_NAME = v
    Return v
    Return 0
End Function
Function HeadingData__clinit%()
    If (HeadingData__sinit <> 0) Then
        Return 0
    EndIf
    HeadingData__sinit = 1
    Object__clinit()
    HeadingData__sv_NAME = jr_str(jls_9ad2985098a2c2c8)
    Return 0
    Return 0
End Function
Function HeadingData__initFields%(this%)
    Return 0
    Return 0
End Function
Function HeadingData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingData__initFields(this)
    Return 0
    Return 0
End Function
Function HeadingData__new_0%()
    Local this%
    HeadingData__clinit()
    this = jnew(jcid_HeadingData, jsize_HeadingData)
    HeadingData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_9ad2985098a2c2c8 "HEADER_NAME"

