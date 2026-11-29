; jpackage org.allbinary.game.canvas
; jclass ABToGBUtil extends Object
; jfield ABToGBUtil abCanvas allBinaryGameLayerManager
Global ABToGBUtil__sinit% = 0
Global ABToGBUtil__sv_instance% = 0
Function ABToGBUtil__sget_instance%()
    ABToGBUtil__clinit()
    Return ABToGBUtil__sv_instance
    Return 0
End Function
Function ABToGBUtil__sset_instance%(v%)
    ABToGBUtil__clinit()
    ABToGBUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ABToGBUtil__clinit%()
    If (ABToGBUtil__sinit <> 0) Then
        Return 0
    EndIf
    ABToGBUtil__sinit = 1
    Object__clinit()
    ABToGBUtil__sv_instance = ABToGBUtil__new_0()
    Return 0
    Return 0
End Function
Function ABToGBUtil__initFields%(this%)
    ABToGBUtil__uset_abCanvas(this, NullCanvas__sget_NULL_CANVAS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABToGBUtil__uset_allBinaryGameLayerManager(this, AllBinaryGameLayerManager__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABToGBUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABToGBUtil__initFields(this)
    Return 0
End Function
Function ABToGBUtil__new_0%()
    Local this%
    ABToGBUtil__clinit()
    this = jnew(jcid_ABToGBUtil, jsize_ABToGBUtil)
    ABToGBUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABToGBUtil__s_getInstance_0%()
    ABToGBUtil__clinit()
    Return ABToGBUtil__sget_instance()
    Return 0
    Return 0
End Function

