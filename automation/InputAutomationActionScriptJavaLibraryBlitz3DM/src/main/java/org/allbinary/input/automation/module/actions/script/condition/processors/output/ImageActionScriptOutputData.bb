; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass ImageActionScriptOutputData extends Object
Global ImageActionScriptOutputData__sinit% = 0
Global ImageActionScriptOutputData__sv_NAME% = 0
Function ImageActionScriptOutputData__sget_NAME%()
    ImageActionScriptOutputData__clinit()
    Return ImageActionScriptOutputData__sv_NAME
    Return 0
End Function
Function ImageActionScriptOutputData__sset_NAME%(v%)
    ImageActionScriptOutputData__clinit()
    ImageActionScriptOutputData__sv_NAME = v
    Return v
    Return 0
End Function
Global ImageActionScriptOutputData__sv_SAVE% = 0
Function ImageActionScriptOutputData__sget_SAVE%()
    ImageActionScriptOutputData__clinit()
    Return ImageActionScriptOutputData__sv_SAVE
    Return 0
End Function
Function ImageActionScriptOutputData__sset_SAVE%(v%)
    ImageActionScriptOutputData__clinit()
    ImageActionScriptOutputData__sv_SAVE = v
    Return v
    Return 0
End Function
Global ImageActionScriptOutputData__sv_DISPLAY% = 0
Function ImageActionScriptOutputData__sget_DISPLAY%()
    ImageActionScriptOutputData__clinit()
    Return ImageActionScriptOutputData__sv_DISPLAY
    Return 0
End Function
Function ImageActionScriptOutputData__sset_DISPLAY%(v%)
    ImageActionScriptOutputData__clinit()
    ImageActionScriptOutputData__sv_DISPLAY = v
    Return v
    Return 0
End Function
Global ImageActionScriptOutputData__sv_TYPE% = 0
Function ImageActionScriptOutputData__sget_TYPE%()
    ImageActionScriptOutputData__clinit()
    Return ImageActionScriptOutputData__sv_TYPE
    Return 0
End Function
Function ImageActionScriptOutputData__sset_TYPE%(v%)
    ImageActionScriptOutputData__clinit()
    ImageActionScriptOutputData__sv_TYPE = v
    Return v
    Return 0
End Function
Global ImageActionScriptOutputData__sv_TYPES% = 0
Function ImageActionScriptOutputData__sget_TYPES%()
    ImageActionScriptOutputData__clinit()
    Return ImageActionScriptOutputData__sv_TYPES
    Return 0
End Function
Function ImageActionScriptOutputData__sset_TYPES%(v%)
    ImageActionScriptOutputData__clinit()
    ImageActionScriptOutputData__sv_TYPES = v
    Return v
    Return 0
End Function
Function ImageActionScriptOutputData__clinit%()
    If (ImageActionScriptOutputData__sinit <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputData__sinit = 1
    Object__clinit()
    ImageActionScriptOutputData__sv_NAME = jr_str(jls_d4f3be1b25b28aef)
    ImageActionScriptOutputData__sv_SAVE = jr_str(jls_28b9bf3ede3865cb)
    ImageActionScriptOutputData__sv_DISPLAY = jr_str(jls_05e62cb5f97eb02f)
    ImageActionScriptOutputData__sv_TYPE = jr_str(jls_cf36e62afe277a16)
    ImageActionScriptOutputData__sv_TYPES = jr_str(jls_c406f082702c7e30)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputData__initFields(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputData__new_0%()
    Local this%
    ImageActionScriptOutputData__clinit()
    this = jnew(jcid_ImageActionScriptOutputData, jsize_ImageActionScriptOutputData)
    ImageActionScriptOutputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_05e62cb5f97eb02f "DISPLAY_IMAGE_ACTION_OUTPUT_NAME"
; jstr jls_28b9bf3ede3865cb "SAVE_IMAGE_ACTION_OUTPUT_NAME"
; jstr jls_c406f082702c7e30 "TYPES_IMAGE_ACTION_OUTPUT_NAME"
; jstr jls_cf36e62afe277a16 "TYPE_IMAGE_ACTION_OUTPUT_NAME"
; jstr jls_d4f3be1b25b28aef "IMAGE_ACTION_OUTPUT_NAME"

