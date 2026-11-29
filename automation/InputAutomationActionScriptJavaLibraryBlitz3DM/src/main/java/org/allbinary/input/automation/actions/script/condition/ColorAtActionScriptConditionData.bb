; jpackage org.allbinary.input.automation.actions.script.condition
; jclass ColorAtActionScriptConditionData extends Object
Global ColorAtActionScriptConditionData__sinit% = 0
Global ColorAtActionScriptConditionData__sv_NAME% = 0
Function ColorAtActionScriptConditionData__sget_NAME%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_NAME
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_NAME%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_NAME = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_LOCATION_X% = 0
Function ColorAtActionScriptConditionData__sget_LOCATION_X%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_LOCATION_X
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_LOCATION_X%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_LOCATION_X = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_LOCATION_Y% = 0
Function ColorAtActionScriptConditionData__sget_LOCATION_Y%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_LOCATION_Y
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_LOCATION_Y%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_LOCATION_Y = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_MIN_RED% = 0
Function ColorAtActionScriptConditionData__sget_MIN_RED%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_MIN_RED
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_MIN_RED%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_MIN_RED = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_MAX_RED% = 0
Function ColorAtActionScriptConditionData__sget_MAX_RED%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_MAX_RED
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_MAX_RED%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_MAX_RED = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_MIN_GREEN% = 0
Function ColorAtActionScriptConditionData__sget_MIN_GREEN%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_MIN_GREEN
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_MIN_GREEN%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_MIN_GREEN = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_MAX_GREEN% = 0
Function ColorAtActionScriptConditionData__sget_MAX_GREEN%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_MAX_GREEN
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_MAX_GREEN%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_MAX_GREEN = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_MIN_BLUE% = 0
Function ColorAtActionScriptConditionData__sget_MIN_BLUE%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_MIN_BLUE
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_MIN_BLUE%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_MIN_BLUE = v
    Return v
    Return 0
End Function
Global ColorAtActionScriptConditionData__sv_MAX_BLUE% = 0
Function ColorAtActionScriptConditionData__sget_MAX_BLUE%()
    ColorAtActionScriptConditionData__clinit()
    Return ColorAtActionScriptConditionData__sv_MAX_BLUE
    Return 0
End Function
Function ColorAtActionScriptConditionData__sset_MAX_BLUE%(v%)
    ColorAtActionScriptConditionData__clinit()
    ColorAtActionScriptConditionData__sv_MAX_BLUE = v
    Return v
    Return 0
End Function
Function ColorAtActionScriptConditionData__clinit%()
    If (ColorAtActionScriptConditionData__sinit <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionData__sinit = 1
    Object__clinit()
    ColorAtActionScriptConditionData__sv_NAME = jr_str(jls_6e24476a12657bdd)
    ColorAtActionScriptConditionData__sv_LOCATION_X = jr_str(jls_a4c896428f088770)
    ColorAtActionScriptConditionData__sv_LOCATION_Y = jr_str(jls_1f839ecd86deffb5)
    ColorAtActionScriptConditionData__sv_MIN_RED = jr_str(jls_799454e39b7768cb)
    ColorAtActionScriptConditionData__sv_MAX_RED = jr_str(jls_5a276cf67cbd6e66)
    ColorAtActionScriptConditionData__sv_MIN_GREEN = jr_str(jls_ca881cb4a4201aa5)
    ColorAtActionScriptConditionData__sv_MAX_GREEN = jr_str(jls_43c1ca834dce135d)
    ColorAtActionScriptConditionData__sv_MIN_BLUE = jr_str(jls_3804bfc084f0e4d0)
    ColorAtActionScriptConditionData__sv_MAX_BLUE = jr_str(jls_fdf62fa256c8d055)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionData__initFields(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionData__new_0%()
    Local this%
    ColorAtActionScriptConditionData__clinit()
    this = jnew(jcid_ColorAtActionScriptConditionData, jsize_ColorAtActionScriptConditionData)
    ColorAtActionScriptConditionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1f839ecd86deffb5 "COLOR_AT_ACTION_CONDITION_LOCATION_Y"
; jstr jls_3804bfc084f0e4d0 "COLOR_AT_ACTION_CONDITION_MIN_BLUE"
; jstr jls_43c1ca834dce135d "COLOR_AT_ACTION_CONDITION_MAX_GREEN"
; jstr jls_5a276cf67cbd6e66 "COLOR_AT_ACTION_CONDITION_MAX_RED"
; jstr jls_6e24476a12657bdd "COLOR_AT_ACTION_CONDITION_NAME"
; jstr jls_799454e39b7768cb "COLOR_AT_ACTION_CONDITION_MIN_RED"
; jstr jls_a4c896428f088770 "COLOR_AT_ACTION_CONDITION_LOCATION_X"
; jstr jls_ca881cb4a4201aa5 "COLOR_AT_ACTION_CONDITION_MIN_GREEN"
; jstr jls_fdf62fa256c8d055 "COLOR_AT_ACTION_CONDITION_MAX_BLUE"

