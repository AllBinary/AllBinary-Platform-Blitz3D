; jpackage org.allbinary.game.layer.geological.resources
; jclass GeologicalResourceInfoHudPaintableSingleton extends Object
Global GeologicalResourceInfoHudPaintableSingleton__sinit% = 0
Global GeologicalResourceInfoHudPaintableSingleton__sv_instance% = 0
Function GeologicalResourceInfoHudPaintableSingleton__sget_instance%()
    GeologicalResourceInfoHudPaintableSingleton__clinit()
    Return GeologicalResourceInfoHudPaintableSingleton__sv_instance
    Return 0
End Function
Function GeologicalResourceInfoHudPaintableSingleton__sset_instance%(v%)
    GeologicalResourceInfoHudPaintableSingleton__clinit()
    GeologicalResourceInfoHudPaintableSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function GeologicalResourceInfoHudPaintableSingleton__clinit%()
    If (GeologicalResourceInfoHudPaintableSingleton__sinit <> 0) Then
        Return 0
    EndIf
    GeologicalResourceInfoHudPaintableSingleton__sinit = 1
    Object__clinit()
    GeologicalResourceInfoHudPaintableSingleton__sv_instance = GeologicalResourceInfoHudPaintable__new_0()
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintableSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintableSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeologicalResourceInfoHudPaintableSingleton__initFields(this)
    Return 0
End Function
Function GeologicalResourceInfoHudPaintableSingleton__new_0%()
    Local this%
    GeologicalResourceInfoHudPaintableSingleton__clinit()
    this = jnew(jcid_GeologicalResourceInfoHudPaintableSingleton, jsize_GeologicalResourceInfoHudPaintableSingleton)
    GeologicalResourceInfoHudPaintableSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeologicalResourceInfoHudPaintableSingleton__s_getInstance_0%()
    GeologicalResourceInfoHudPaintableSingleton__clinit()
    Return GeologicalResourceInfoHudPaintableSingleton__sget_instance()
    Return 0
    Return 0
End Function

