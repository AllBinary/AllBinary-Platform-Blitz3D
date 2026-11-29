; jpackage org.allbinary.layer
; jclass LayerManagerNoDebug extends LayerManagerLoggingBase
Global LayerManagerNoDebug__sinit% = 0
Global LayerManagerNoDebug__sv_instance% = 0
Function LayerManagerNoDebug__sget_instance%()
    LayerManagerNoDebug__clinit()
    Return LayerManagerNoDebug__sv_instance
    Return 0
End Function
Function LayerManagerNoDebug__sset_instance%(v%)
    LayerManagerNoDebug__clinit()
    LayerManagerNoDebug__sv_instance = v
    Return v
    Return 0
End Function
Function LayerManagerNoDebug__clinit%()
    If (LayerManagerNoDebug__sinit <> 0) Then
        Return 0
    EndIf
    LayerManagerNoDebug__sinit = 1
    LayerManagerLoggingBase__clinit()
    LayerManagerNoDebug__sv_instance = LayerManagerNoDebug__new_0()
    Return 0
    Return 0
End Function
Function LayerManagerNoDebug__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerManagerNoDebug__init_0%(this%)
    LayerManagerLoggingBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerManagerNoDebug__initFields(this)
    Return 0
End Function
Function LayerManagerNoDebug__new_0%()
    Local this%
    LayerManagerNoDebug__clinit()
    this = jnew(jcid_LayerManagerNoDebug, jsize_LayerManagerNoDebug)
    LayerManagerNoDebug__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerManagerNoDebug__s_getInstance_0%()
    LayerManagerNoDebug__clinit()
    Return LayerManagerNoDebug__sget_instance()
    Return 0
    Return 0
End Function

