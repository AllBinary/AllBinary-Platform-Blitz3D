; jpackage org.allbinary.layer
; jclass SingleLayerLayerManager extends LayerManager
Global SingleLayerLayerManager__sinit% = 0
Function SingleLayerLayerManager__clinit%()
    If (SingleLayerLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    SingleLayerLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function SingleLayerLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function SingleLayerLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SingleLayerLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function SingleLayerLayerManager__new_0%()
    Local this%
    SingleLayerLayerManager__clinit()
    this = jnew(jcid_SingleLayerLayerManager, jsize_SingleLayerLayerManager)
    SingleLayerLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

