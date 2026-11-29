; jpackage org.allbinary.media.audio
; jclass BuildingSound extends CompositeSound
Global BuildingSound__sinit% = 0
Global BuildingSound__sv_soundInterface% = 0
Function BuildingSound__sget_soundInterface%()
    BuildingSound__clinit()
    Return BuildingSound__sv_soundInterface
    Return 0
End Function
Function BuildingSound__sset_soundInterface%(v%)
    BuildingSound__clinit()
    BuildingSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function BuildingSound__clinit%()
    If (BuildingSound__sinit <> 0) Then
        Return 0
    EndIf
    BuildingSound__sinit = 1
    CompositeSound__clinit()
    BuildingSound__sv_soundInterface = BuildingSound__new_0()
    Return 0
    Return 0
End Function
Function BuildingSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function BuildingSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_ca0d88a83ee81951))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingSound__initFields(this)
    Return 0
    Return 0
End Function
Function BuildingSound__new_0%()
    Local this%
    BuildingSound__clinit()
    this = jnew(jcid_BuildingSound, jsize_BuildingSound)
    BuildingSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingSound__s_getInstance_0%()
    BuildingSound__clinit()
    Return BuildingSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_ca0d88a83ee81951 "resource:/wav/building.wav"

