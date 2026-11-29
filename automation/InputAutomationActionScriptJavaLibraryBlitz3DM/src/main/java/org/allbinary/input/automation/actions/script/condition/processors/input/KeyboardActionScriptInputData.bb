; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass KeyboardActionScriptInputData extends Object
Global KeyboardActionScriptInputData__sinit% = 0
Global KeyboardActionScriptInputData__sv_NAME% = 0
Function KeyboardActionScriptInputData__sget_NAME%()
    KeyboardActionScriptInputData__clinit()
    Return KeyboardActionScriptInputData__sv_NAME
    Return 0
End Function
Function KeyboardActionScriptInputData__sset_NAME%(v%)
    KeyboardActionScriptInputData__clinit()
    KeyboardActionScriptInputData__sv_NAME = v
    Return v
    Return 0
End Function
Global KeyboardActionScriptInputData__sv_KEY% = 0
Function KeyboardActionScriptInputData__sget_KEY%()
    KeyboardActionScriptInputData__clinit()
    Return KeyboardActionScriptInputData__sv_KEY
    Return 0
End Function
Function KeyboardActionScriptInputData__sset_KEY%(v%)
    KeyboardActionScriptInputData__clinit()
    KeyboardActionScriptInputData__sv_KEY = v
    Return v
    Return 0
End Function
Global KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS% = 0
Function KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS%()
    KeyboardActionScriptInputData__clinit()
    Return KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS
    Return 0
End Function
Function KeyboardActionScriptInputData__sset_DELAY_BETWEEN_KEYS%(v%)
    KeyboardActionScriptInputData__clinit()
    KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS = v
    Return v
    Return 0
End Function
Global KeyboardActionScriptInputData__sv_PRESS% = 0
Function KeyboardActionScriptInputData__sget_PRESS%()
    KeyboardActionScriptInputData__clinit()
    Return KeyboardActionScriptInputData__sv_PRESS
    Return 0
End Function
Function KeyboardActionScriptInputData__sset_PRESS%(v%)
    KeyboardActionScriptInputData__clinit()
    KeyboardActionScriptInputData__sv_PRESS = v
    Return v
    Return 0
End Function
Global KeyboardActionScriptInputData__sv_RELEASE% = 0
Function KeyboardActionScriptInputData__sget_RELEASE%()
    KeyboardActionScriptInputData__clinit()
    Return KeyboardActionScriptInputData__sv_RELEASE
    Return 0
End Function
Function KeyboardActionScriptInputData__sset_RELEASE%(v%)
    KeyboardActionScriptInputData__clinit()
    KeyboardActionScriptInputData__sv_RELEASE = v
    Return v
    Return 0
End Function
Function KeyboardActionScriptInputData__clinit%()
    If (KeyboardActionScriptInputData__sinit <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputData__sinit = 1
    Object__clinit()
    KeyboardActionScriptInputData__sv_NAME = jr_str(jls_981c272b32bf0ad2)
    KeyboardActionScriptInputData__sv_KEY = jr_str(jls_f481a5c31e6ff1f8)
    KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS = jr_str(jls_09e1e03aa5e586fc)
    KeyboardActionScriptInputData__sv_PRESS = jr_str(jls_abbdc32df3f4d6f6)
    KeyboardActionScriptInputData__sv_RELEASE = jr_str(jls_f8064ff58adfd336)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputData__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputData__initFields(this)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputData__new_0%()
    Local this%
    KeyboardActionScriptInputData__clinit()
    this = jnew(jcid_KeyboardActionScriptInputData, jsize_KeyboardActionScriptInputData)
    KeyboardActionScriptInputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_09e1e03aa5e586fc "KEY_ACTION_INPUT_DELAY_BETWEEN_KEYS"
; jstr jls_981c272b32bf0ad2 "KEY_ACTION_INPUT_NAME"
; jstr jls_abbdc32df3f4d6f6 "KEY_ACTION_INPUT_PRESS"
; jstr jls_f481a5c31e6ff1f8 "KEY_ACTION_INPUT_KEY"
; jstr jls_f8064ff58adfd336 "KEY_ACTION_INPUT_RELEASE"

