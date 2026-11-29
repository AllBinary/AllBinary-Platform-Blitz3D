; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass MouseActionScriptInputData extends Object
Global MouseActionScriptInputData__sinit% = 0
Global MouseActionScriptInputData__sv_NAME% = 0
Function MouseActionScriptInputData__sget_NAME%()
    MouseActionScriptInputData__clinit()
    Return MouseActionScriptInputData__sv_NAME
    Return 0
End Function
Function MouseActionScriptInputData__sset_NAME%(v%)
    MouseActionScriptInputData__clinit()
    MouseActionScriptInputData__sv_NAME = v
    Return v
    Return 0
End Function
Global MouseActionScriptInputData__sv_BUTTONS% = 0
Function MouseActionScriptInputData__sget_BUTTONS%()
    MouseActionScriptInputData__clinit()
    Return MouseActionScriptInputData__sv_BUTTONS
    Return 0
End Function
Function MouseActionScriptInputData__sset_BUTTONS%(v%)
    MouseActionScriptInputData__clinit()
    MouseActionScriptInputData__sv_BUTTONS = v
    Return v
    Return 0
End Function
Global MouseActionScriptInputData__sv_MOVE% = 0
Function MouseActionScriptInputData__sget_MOVE%()
    MouseActionScriptInputData__clinit()
    Return MouseActionScriptInputData__sv_MOVE
    Return 0
End Function
Function MouseActionScriptInputData__sset_MOVE%(v%)
    MouseActionScriptInputData__clinit()
    MouseActionScriptInputData__sv_MOVE = v
    Return v
    Return 0
End Function
Global MouseActionScriptInputData__sv_MOVE_X% = 0
Function MouseActionScriptInputData__sget_MOVE_X%()
    MouseActionScriptInputData__clinit()
    Return MouseActionScriptInputData__sv_MOVE_X
    Return 0
End Function
Function MouseActionScriptInputData__sset_MOVE_X%(v%)
    MouseActionScriptInputData__clinit()
    MouseActionScriptInputData__sv_MOVE_X = v
    Return v
    Return 0
End Function
Global MouseActionScriptInputData__sv_MOVE_Y% = 0
Function MouseActionScriptInputData__sget_MOVE_Y%()
    MouseActionScriptInputData__clinit()
    Return MouseActionScriptInputData__sv_MOVE_Y
    Return 0
End Function
Function MouseActionScriptInputData__sset_MOVE_Y%(v%)
    MouseActionScriptInputData__clinit()
    MouseActionScriptInputData__sv_MOVE_Y = v
    Return v
    Return 0
End Function
Function MouseActionScriptInputData__clinit%()
    If (MouseActionScriptInputData__sinit <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputData__sinit = 1
    Object__clinit()
    MouseActionScriptInputData__sv_NAME = jr_str(jls_9a3e2cd692a6f9e7)
    MouseActionScriptInputData__sv_BUTTONS = jr_str(jls_190f517f19fd2192)
    MouseActionScriptInputData__sv_MOVE = jr_str(jls_c2c91d6ed1643877)
    MouseActionScriptInputData__sv_MOVE_X = jr_str(jls_a2d52c814fe481cd)
    MouseActionScriptInputData__sv_MOVE_Y = jr_str(jls_5554b75aafc865b8)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputData__initFields%(this%)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputData__initFields(this)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputData__new_0%()
    Local this%
    MouseActionScriptInputData__clinit()
    this = jnew(jcid_MouseActionScriptInputData, jsize_MouseActionScriptInputData)
    MouseActionScriptInputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_190f517f19fd2192 "MOUSE_ACTION_INPUT_BUTTONS"
; jstr jls_5554b75aafc865b8 "MOUSE_ACTION_INPUT_MOVE_Y"
; jstr jls_9a3e2cd692a6f9e7 "MOUSE_ACTION_INPUT_NAME"
; jstr jls_a2d52c814fe481cd "MOUSE_ACTION_INPUT_MOVE_X"
; jstr jls_c2c91d6ed1643877 "MOUSE_ACTION_INPUT_MOVE"

