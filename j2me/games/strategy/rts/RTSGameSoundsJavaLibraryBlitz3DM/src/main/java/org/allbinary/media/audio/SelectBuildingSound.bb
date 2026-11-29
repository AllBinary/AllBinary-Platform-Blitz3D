; jpackage org.allbinary.media.audio
; jclass SelectBuildingSound extends CompositeSound
Global SelectBuildingSound__sinit% = 0
Global SelectBuildingSound__sv_soundInterface% = 0
Function SelectBuildingSound__sget_soundInterface%()
    SelectBuildingSound__clinit()
    Return SelectBuildingSound__sv_soundInterface
    Return 0
End Function
Function SelectBuildingSound__sset_soundInterface%(v%)
    SelectBuildingSound__clinit()
    SelectBuildingSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function SelectBuildingSound__clinit%()
    If (SelectBuildingSound__sinit <> 0) Then
        Return 0
    EndIf
    SelectBuildingSound__sinit = 1
    CompositeSound__clinit()
    SelectBuildingSound__sv_soundInterface = SelectBuildingSound__new_0()
    Return 0
    Return 0
End Function
Function SelectBuildingSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectBuildingSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_056711e338d23b41))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectBuildingSound__initFields(this)
    Return 0
    Return 0
End Function
Function SelectBuildingSound__new_0%()
    Local this%
    SelectBuildingSound__clinit()
    this = jnew(jcid_SelectBuildingSound, jsize_SelectBuildingSound)
    SelectBuildingSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectBuildingSound__s_getInstance_0%()
    SelectBuildingSound__clinit()
    Return SelectBuildingSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_056711e338d23b41 "resource:/wav/select_building.wav"

