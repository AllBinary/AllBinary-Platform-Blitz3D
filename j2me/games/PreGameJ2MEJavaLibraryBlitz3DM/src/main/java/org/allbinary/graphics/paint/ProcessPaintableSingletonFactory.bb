; jpackage org.allbinary.graphics.paint
; jclass ProcessPaintableSingletonFactory extends Object
Global ProcessPaintableSingletonFactory__sinit% = 0
Global ProcessPaintableSingletonFactory__sv_SINGLETON% = 0
Function ProcessPaintableSingletonFactory__sget_SINGLETON%()
    ProcessPaintableSingletonFactory__clinit()
    Return ProcessPaintableSingletonFactory__sv_SINGLETON
    Return 0
End Function
Function ProcessPaintableSingletonFactory__sset_SINGLETON%(v%)
    ProcessPaintableSingletonFactory__clinit()
    ProcessPaintableSingletonFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function ProcessPaintableSingletonFactory__clinit%()
    If (ProcessPaintableSingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProcessPaintableSingletonFactory__sinit = 1
    Object__clinit()
    ProcessPaintableSingletonFactory__sv_SINGLETON = ProcessPaintable__new_0()
    Return 0
    Return 0
End Function
Function ProcessPaintableSingletonFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProcessPaintableSingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProcessPaintableSingletonFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProcessPaintableSingletonFactory__new_0%()
    Local this%
    ProcessPaintableSingletonFactory__clinit()
    this = jnew(jcid_ProcessPaintableSingletonFactory, jsize_ProcessPaintableSingletonFactory)
    ProcessPaintableSingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProcessPaintableSingletonFactory__s_getInstance_0%()
    ProcessPaintableSingletonFactory__clinit()
    Return ProcessPaintableSingletonFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function

