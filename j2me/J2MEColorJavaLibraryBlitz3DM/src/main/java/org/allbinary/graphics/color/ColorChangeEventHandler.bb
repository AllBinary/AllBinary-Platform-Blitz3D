; jpackage org.allbinary.graphics.color
; jclass ColorChangeEventHandler extends BasicEventHandler
Global ColorChangeEventHandler__sinit% = 0
Global ColorChangeEventHandler__sv_eventHandler% = 0
Function ColorChangeEventHandler__sget_eventHandler%()
    ColorChangeEventHandler__clinit()
    Return ColorChangeEventHandler__sv_eventHandler
    Return 0
End Function
Function ColorChangeEventHandler__sset_eventHandler%(v%)
    ColorChangeEventHandler__clinit()
    ColorChangeEventHandler__sv_eventHandler = v
    Return v
    Return 0
End Function
Function ColorChangeEventHandler__clinit%()
    If (ColorChangeEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    ColorChangeEventHandler__sinit = 1
    BasicEventHandler__clinit()
    ColorChangeEventHandler__sv_eventHandler = ColorChangeEventHandler__new_0()
    Return 0
    Return 0
End Function
Function ColorChangeEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorChangeEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorChangeEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function ColorChangeEventHandler__new_0%()
    Local this%
    ColorChangeEventHandler__clinit()
    this = jnew(jcid_ColorChangeEventHandler, jsize_ColorChangeEventHandler)
    ColorChangeEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorChangeEventHandler__s_getInstance_0%()
    ColorChangeEventHandler__clinit()
    Return ColorChangeEventHandler__sget_eventHandler()
    Return 0
    Return 0
End Function

